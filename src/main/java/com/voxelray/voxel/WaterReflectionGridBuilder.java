package com.voxelray.voxel;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL21;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Scans a 96x32x96 block window around the player for:
 *  - Still (non-moving) water source blocks -> encoded with A = 128 (0.50)
 *  - Metallic / glossy reflector blocks (iron, gold, copper, diamond, emerald, netherite, quartz, amethyst, etc.)
 *    -> encoded with RGB albedo + A = 192 (0.75)
 *  - Solid/foliage reflector blocks (forests, terrain, structures, lava) -> encoded with rich RGB albedo + A = 255 (1.0)
 *  - Air & moving/flowing water -> encoded with 0 (A = 0.0)
 *
 * Zero-cost fast paths: tracks hasStillWater and hasMetallicBlocks independently so GPU passes skip when none exist.
 */
public final class WaterReflectionGridBuilder {
    public static final int SIZE_X = 64;
    public static final int SIZE_Y = 32;
    public static final int SIZE_Z = 64;
    public static final int TEX_WIDTH = 2048;
    private static final int TOTAL_BLOCKS = SIZE_X * SIZE_Y * SIZE_Z; // 131072
    private static final int TEX_HEIGHT = (TOTAL_BLOCKS + TEX_WIDTH - 1) / TEX_WIDTH; // 64 rows

    private final int[] packedGrid = new int[TOTAL_BLOCKS];
    private int minX = Integer.MIN_VALUE;
    private int minY = Integer.MIN_VALUE;
    private int minZ = Integer.MIN_VALUE;
    private boolean hasStillWater = false;
    private boolean hasMetallicBlocks = false;

    private int glTextureId = 0;
    private boolean allocated = false;
    private boolean dirty = true;
    private int tickCounter = 0;

    public void markDirty() {
        dirty = true;
    }

    public void update(ClientLevel level, int playerBlockX, int playerBlockY, int playerBlockZ, double lookX, double lookZ) {
        // Shift the 4x4 chunk (64x64 block) square forward in front of the player's look direction (~4 chunks ahead!)
        double lenXZ = Math.hypot(lookX, lookZ);
        double fx = (lenXZ > 1e-4) ? (lookX / lenXZ) : 0.0;
        double fz = (lenXZ > 1e-4) ? (lookZ / lenXZ) : 1.0;
        int centerX = playerBlockX + (int) Math.round(fx * 26.0);
        int centerZ = playerBlockZ + (int) Math.round(fz * 26.0);

        int targetMinX = centerX - (SIZE_X / 2);
        int targetMinY = playerBlockY - (SIZE_Y / 2) + 4;
        int targetMinZ = centerZ - (SIZE_Z / 2);

        boolean moved = Math.abs(targetMinX - minX) >= 4
                || Math.abs(targetMinY - minY) >= 3
                || Math.abs(targetMinZ - minZ) >= 4;

        if (!moved && !dirty && (++tickCounter % 6 != 0)) {
            return;
        }

        minX = targetMinX;
        minY = targetMinY;
        minZ = targetMinZ;

        boolean foundWater = false;
        boolean foundMetal = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int idx = 0;
        for (int dy = 0; dy < SIZE_Y; dy++) {
            int wy = minY + dy;
            for (int dz = 0; dz < SIZE_Z; dz++) {
                int wz = minZ + dz;
                for (int dx = 0; dx < SIZE_X; dx++) {
                    pos.set(minX + dx, wy, wz);
                    BlockState state = level.getBlockState(pos);
                    int rgba = encodeBlock(state);
                    packedGrid[idx++] = rgba;
                    int a = (rgba >>> 24) & 0xFF;
                    if (a >= 100 && a <= 155) {
                        foundWater = true;
                    } else if (a >= 165 && a <= 220) {
                        foundMetal = true;
                    }
                }
            }
        }
        hasStillWater = foundWater;
        hasMetallicBlocks = foundMetal;
        dirty = true;
    }

    private static boolean isMetallicOrGlossy(Block b, String path) {
        return b == Blocks.IRON_BLOCK
                || b == Blocks.RAW_IRON_BLOCK
                || b == Blocks.GOLD_BLOCK
                || b == Blocks.RAW_GOLD_BLOCK
                || b == Blocks.DIAMOND_BLOCK
                || b == Blocks.EMERALD_BLOCK
                || b == Blocks.NETHERITE_BLOCK
                || b == Blocks.AMETHYST_BLOCK
                || b == Blocks.BUDDING_AMETHYST
                || b == Blocks.BEACON
                || b == Blocks.LODESTONE
                || b == Blocks.GILDED_BLACKSTONE
                || b == Blocks.HEAVY_CORE
                || b == Blocks.ANVIL
                || b == Blocks.CHIPPED_ANVIL
                || b == Blocks.DAMAGED_ANVIL
                || b == Blocks.CAULDRON
                || b == Blocks.WATER_CAULDRON
                || b == Blocks.IRON_BARS
                || b == Blocks.IRON_DOOR
                || b == Blocks.IRON_TRAPDOOR
                || b == Blocks.CHAIN
                || path.contains("copper_block")
                || path.contains("cut_copper")
                || path.contains("chiseled_copper")
                || path.contains("copper_bulb")
                || path.contains("copper_grate")
                || path.contains("copper_door")
                || path.contains("copper_trapdoor")
                || path.contains("quartz_block")
                || path.contains("smooth_quartz")
                || path.contains("amethyst_cluster");
    }

    private static int encodeBlock(BlockState state) {
        if (state.isAir()) return 0;

        FluidState fs = state.getFluidState();
        if (!fs.isEmpty()) {
            // ONLY still (non-moving) water source blocks get water reflections!
            if (fs.is(FluidTags.WATER) && fs.isSource() && !state.canOcclude()) {
                return (128 << 24);
            }
            if (fs.is(FluidTags.LAVA)) {
                return packRgb(255, 118, 28, 255);
            }
            if (!state.canOcclude()) return 0;
        }

        Block b = state.getBlock();
        String path = BuiltInRegistries.BLOCK.getKey(b).getPath();

        if (isMetallicOrGlossy(b, path)) {
            if (b == Blocks.GOLD_BLOCK || b == Blocks.RAW_GOLD_BLOCK) return packRgb(248, 214, 78, 192);
            if (b == Blocks.IRON_BLOCK || b == Blocks.RAW_IRON_BLOCK) return packRgb(226, 232, 238, 192);
            if (b == Blocks.DIAMOND_BLOCK) return packRgb(108, 238, 232, 192);
            if (b == Blocks.EMERALD_BLOCK) return packRgb(74, 224, 116, 192);
            if (b == Blocks.NETHERITE_BLOCK) return packRgb(112, 102, 116, 192);
            if (path.contains("copper")) return packRgb(214, 134, 96, 192);
            if (path.contains("amethyst")) return packRgb(186, 128, 236, 192);
            int col = state.getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO).col;
            int r = Math.max(80, (col >> 16) & 0xFF);
            int g = Math.max(80, (col >> 8) & 0xFF);
            int bl = Math.max(80, col & 0xFF);
            return packRgb(r, g, bl, 192);
        }

        if (state.is(BlockTags.LEAVES)) {
            if (path.contains("cherry")) return packRgb(235, 165, 195, 255);
            if (path.contains("spruce")) return packRgb(42, 78, 48, 255);
            if (path.contains("birch")) return packRgb(92, 138, 62, 255);
            return packRgb(56, 118, 44, 255);
        }
        if (!state.canOcclude()) {
            return 0;
        }

        if (b == Blocks.GRASS_BLOCK) return packRgb(88, 146, 62, 255);
        if (b == Blocks.SAND || b == Blocks.SANDSTONE) return packRgb(218, 204, 152, 255);
        if (b == Blocks.SNOW_BLOCK || b == Blocks.POWDER_SNOW) return packRgb(236, 242, 248, 255);
        if (state.is(BlockTags.LOGS)) return packRgb(108, 78, 48, 255);
        if (state.is(BlockTags.PLANKS)) return packRgb(166, 128, 76, 255);

        int col = state.getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO).col;
        int r = Math.max(28, (col >> 16) & 0xFF);
        int g = Math.max(28, (col >> 8) & 0xFF);
        int bl = Math.max(28, col & 0xFF);
        return packRgb(r, g, bl, 255);
    }

    private static int packRgb(int r, int g, int b, int a) {
        return (r & 0xFF) | ((g & 0xFF) << 8) | ((b & 0xFF) << 16) | ((a & 0xFF) << 24);
    }

    public int uploadIfDirty() {
        if (glTextureId == 0) {
            int prevAct = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
            GL13.glActiveTexture(GL13.GL_TEXTURE0);
            int prevT0 = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
            glTextureId = GL11.glGenTextures();
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, glTextureId);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
            GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
            GL11.glBindTexture(GL11.GL_TEXTURE_2D, prevT0);
            GL13.glActiveTexture(prevAct);
        }
        if (!dirty && allocated) {
            return glTextureId;
        }

        ByteBuffer buf = MemoryUtil.memAlloc(TEX_HEIGHT * TEX_WIDTH * 4);
        buf.order(ByteOrder.LITTLE_ENDIAN);
        try {
            for (int i = 0; i < TOTAL_BLOCKS; i++) {
                buf.putInt(packedGrid[i]);
            }
            while (buf.hasRemaining()) {
                buf.put((byte) 0);
            }
            buf.flip();

            int prevPbo = GL11.glGetInteger(GL21.GL_PIXEL_UNPACK_BUFFER_BINDING);
            int prevRowLen = GL11.glGetInteger(GL11.GL_UNPACK_ROW_LENGTH);
            int prevSkipRows = GL11.glGetInteger(GL11.GL_UNPACK_SKIP_ROWS);
            int prevSkipPixels = GL11.glGetInteger(GL11.GL_UNPACK_SKIP_PIXELS);
            int prevAlign = GL11.glGetInteger(GL11.GL_UNPACK_ALIGNMENT);
            int prevActiveTex = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
            GL13.glActiveTexture(GL13.GL_TEXTURE0);
            int prevTex0 = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
            try {
                GL15.glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, 0);
                GL11.glPixelStorei(GL11.GL_UNPACK_ROW_LENGTH, 0);
                GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, 0);
                GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_PIXELS, 0);
                GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 4);

                GL11.glBindTexture(GL11.GL_TEXTURE_2D, glTextureId);
                if (!allocated) {
                    GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8,
                            TEX_WIDTH, TEX_HEIGHT, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buf);
                    allocated = true;
                } else {
                    GL11.glTexSubImage2D(GL11.GL_TEXTURE_2D, 0, 0, 0,
                            TEX_WIDTH, TEX_HEIGHT, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buf);
                }
            } finally {
                GL11.glBindTexture(GL11.GL_TEXTURE_2D, prevTex0);
                GL11.glPixelStorei(GL11.GL_UNPACK_ROW_LENGTH, prevRowLen);
                GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_ROWS, prevSkipRows);
                GL11.glPixelStorei(GL11.GL_UNPACK_SKIP_PIXELS, prevSkipPixels);
                GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, prevAlign);
                GL15.glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, prevPbo);
                GL13.glActiveTexture(prevActiveTex);
            }
            dirty = false;
        } finally {
            MemoryUtil.memFree(buf);
        }
        return glTextureId;
    }

    public int getMinX() { return minX; }
    public int getMinY() { return minY; }
    public int getMinZ() { return minZ; }
    public boolean hasStillWater() { return hasStillWater && minX != Integer.MIN_VALUE; }
    public boolean hasMetallicBlocks() { return hasMetallicBlocks && minX != Integer.MIN_VALUE; }

    public void destroy() {
        if (glTextureId != 0) {
            GL11.glDeleteTextures(glTextureId);
            glTextureId = 0;
        }
        allocated = false;
        dirty = true;
        hasStillWater = false;
        hasMetallicBlocks = false;
        minX = minY = minZ = Integer.MIN_VALUE;
    }
}
