package com.voxelray.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public final class VoxelRayConfig {
    public static final Client CLIENT;
    public static final ModConfigSpec CLIENT_SPEC;

    static {
        Pair<Client, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(Client::new);
        CLIENT = pair.getLeft();
        CLIENT_SPEC = pair.getRight();
    }

    private VoxelRayConfig() {
    }

    public static boolean isActive() {
        return CLIENT_SPEC.isLoaded() && CLIENT.enabled.get();
    }

    public static boolean applyPreset(String name) {
        switch (name.toLowerCase()) {
            case "potato" -> {
                CLIENT.downscaleFactor.set(4);
                CLIENT.maxRaySteps.set(24);
                CLIENT.softShadowEdgeBlur.set(false);
                CLIENT.enableGodRays.set(false);
                CLIENT.enableContactAo.set(false);
                CLIENT.enableBloom.set(false);
                CLIENT.enableAtmoHaze.set(false);
                CLIENT.enableWetSheen.set(false);
                CLIENT.enableSubtleDof.set(false);
                CLIENT.enableVignette.set(false);
                CLIENT.enableWaterReflections.set(false);
                CLIENT.enableFancyWater.set(false);
                CLIENT.enableReflectedLighting.set(false);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enablePlayerTargetedRays.set(false);
                CLIENT.enableEntityTargetedRays.set(false);
                CLIENT.enableSubBlockVoxels.set(false);
                CLIENT.enableDynamicLights.set(false);
            }
            case "less_potato", "lesspotato" -> {
                CLIENT.downscaleFactor.set(3);
                CLIENT.maxRaySteps.set(36);
                CLIENT.softShadowEdgeBlur.set(false);
                CLIENT.enableGodRays.set(false);
                CLIENT.enableContactAo.set(true);
                CLIENT.enableBloom.set(false);
                CLIENT.enableAtmoHaze.set(true);
                CLIENT.enableWetSheen.set(true);
                CLIENT.enableSubtleDof.set(false);
                CLIENT.enableVignette.set(false);
                CLIENT.enableWaterReflections.set(false);
                CLIENT.enableFancyWater.set(true);
                CLIENT.enableReflectedLighting.set(false);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enablePlayerTargetedRays.set(false);
                CLIENT.enableEntityTargetedRays.set(false);
                CLIENT.enableSubBlockVoxels.set(false);
            }
            case "optimized" -> {
                CLIENT.downscaleFactor.set(3);
                CLIENT.maxRaySteps.set(48);
                CLIENT.softShadowEdgeBlur.set(false);
                CLIENT.enableGodRays.set(true);
                CLIENT.enableContactAo.set(true);
                CLIENT.enableBloom.set(true);
                CLIENT.enableAtmoHaze.set(true);
                CLIENT.enableWetSheen.set(true);
                CLIENT.enableSubtleDof.set(false);
                CLIENT.enableVignette.set(false);
                CLIENT.enableWaterReflections.set(true);
                CLIENT.enableFancyWater.set(true);
                CLIENT.enableReflectedLighting.set(true);
                CLIENT.enableAcesTonemap.set(true);
            }
            case "least_potato", "leastpotato" -> {
                CLIENT.downscaleFactor.set(1);
                CLIENT.maxRaySteps.set(64);
                CLIENT.softShadowEdgeBlur.set(true);
                CLIENT.enableGodRays.set(true);
                CLIENT.enableContactAo.set(true);
                CLIENT.enableBloom.set(true);
                CLIENT.enableAtmoHaze.set(true);
                CLIENT.enableWetSheen.set(true);
                CLIENT.enableSubtleDof.set(true);
                CLIENT.enableVignette.set(true);
                CLIENT.enableWaterReflections.set(true);
                CLIENT.enableFancyWater.set(true);
                CLIENT.enableReflectedLighting.set(true);
                CLIENT.enableAcesTonemap.set(true);
            }
            default -> {
                return false;
            }
        }
        CLIENT_SPEC.save();
        return true;
    }

    public static boolean applyFeelPreset(String name) {
        String id = name.toLowerCase();
        CLIENT.feelPreset.set(id);
        switch (id) {
            case "original" -> {
                CLIENT.shadowStrength.set(0.44);
                CLIENT.dynamicTintIntensity.set(1.0);
                CLIENT.ambientBrightness.set(1.00);
                CLIENT.sunlitBrightness.set(1.08);
                CLIENT.exposure.set(1.05);
                CLIENT.contrast.set(1.04);
                CLIENT.saturation.set(1.08);
                CLIENT.vibrance.set(0.16);
                CLIENT.colorWarmth.set(0.00);
                CLIENT.enableBloom.set(true);
                CLIENT.enableVignette.set(false);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enableSubtleDof.set(false);
            }
            case "realistic" -> {
                CLIENT.shadowStrength.set(0.48);
                CLIENT.dynamicTintIntensity.set(0.55);
                CLIENT.ambientBrightness.set(0.98);
                CLIENT.sunlitBrightness.set(1.04);
                CLIENT.exposure.set(1.02);
                CLIENT.contrast.set(1.08);
                CLIENT.saturation.set(0.96);
                CLIENT.vibrance.set(0.08);
                CLIENT.colorWarmth.set(-0.04);
                CLIENT.enableBloom.set(false);
                CLIENT.enableVignette.set(false);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enableSubtleDof.set(false);
            }
            case "horror" -> {
                CLIENT.shadowStrength.set(0.68);
                CLIENT.dynamicTintIntensity.set(0.85);
                CLIENT.ambientBrightness.set(0.76);
                CLIENT.sunlitBrightness.set(0.92);
                CLIENT.exposure.set(0.90);
                CLIENT.contrast.set(1.24);
                CLIENT.saturation.set(0.62);
                CLIENT.vibrance.set(0.00);
                CLIENT.colorWarmth.set(-0.24);
                CLIENT.enableBloom.set(false);
                CLIENT.enableVignette.set(true);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enableSubtleDof.set(false);
            }
            case "vibrant" -> {
                CLIENT.shadowStrength.set(0.40);
                CLIENT.dynamicTintIntensity.set(1.25);
                CLIENT.ambientBrightness.set(1.05);
                CLIENT.sunlitBrightness.set(1.15);
                CLIENT.exposure.set(1.06);
                CLIENT.contrast.set(1.10);
                CLIENT.saturation.set(1.32);
                CLIENT.vibrance.set(0.38);
                CLIENT.colorWarmth.set(0.12);
                CLIENT.enableBloom.set(true);
                CLIENT.enableVignette.set(false);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enableSubtleDof.set(false);
            }
            case "cinematic" -> {
                CLIENT.shadowStrength.set(0.56);
                CLIENT.dynamicTintIntensity.set(1.10);
                CLIENT.ambientBrightness.set(0.94);
                CLIENT.sunlitBrightness.set(1.10);
                CLIENT.exposure.set(1.02);
                CLIENT.contrast.set(1.16);
                CLIENT.saturation.set(1.04);
                CLIENT.vibrance.set(0.16);
                CLIENT.colorWarmth.set(0.06);
                CLIENT.enableBloom.set(true);
                CLIENT.enableVignette.set(true);
                CLIENT.enableAcesTonemap.set(true);
                CLIENT.enableSubtleDof.set(true);
            }
            case "dreamy" -> {
                CLIENT.shadowStrength.set(0.30);
                CLIENT.dynamicTintIntensity.set(1.15);
                CLIENT.ambientBrightness.set(1.12);
                CLIENT.sunlitBrightness.set(1.16);
                CLIENT.exposure.set(1.08);
                CLIENT.contrast.set(0.95);
                CLIENT.saturation.set(1.18);
                CLIENT.vibrance.set(0.28);
                CLIENT.colorWarmth.set(0.18);
                CLIENT.enableBloom.set(true);
                CLIENT.enableVignette.set(false);
                CLIENT.enableAcesTonemap.set(false);
                CLIENT.enableSubtleDof.set(true);
            }
            default -> {
                return false;
            }
        }
        CLIENT_SPEC.save();
        return true;
    }

    public static final class Client {
        // Core raytracing
        public final ModConfigSpec.BooleanValue enabled;
        public final ModConfigSpec.IntValue voxelChunkRadius;
        public final ModConfigSpec.IntValue downscaleFactor;
        public final ModConfigSpec.IntValue maxRaySteps;
        public final ModConfigSpec.BooleanValue perAreaSun;
        public final ModConfigSpec.BooleanValue softShadowEdgeBlur;

        // Experimental / Beta features
        public final ModConfigSpec.BooleanValue enablePlayerTargetedRays;
        public final ModConfigSpec.BooleanValue enableEntityTargetedRays;
        public final ModConfigSpec.IntValue entityRayAccuracy;
        public final ModConfigSpec.IntValue entityRayChunkRadius;
        public final ModConfigSpec.BooleanValue includeModdedEntities;
        public final ModConfigSpec.BooleanValue enableSubBlockVoxels;
        public final ModConfigSpec.BooleanValue enableDynamicLights;
        public final ModConfigSpec.IntValue dynamicLightChunkRadius;
        public final ModConfigSpec.BooleanValue earlyRayStop;
        public final ModConfigSpec.BooleanValue debugVoxelView;

        // Fancy shader & water effects
        public final ModConfigSpec.BooleanValue enableGodRays;
        public final ModConfigSpec.BooleanValue enableContactAo;
        public final ModConfigSpec.BooleanValue enableBloom;
        public final ModConfigSpec.BooleanValue enableDistanceFog;
        public final ModConfigSpec.IntValue fogDistanceChunks;
        public final ModConfigSpec.BooleanValue enableAtmoHaze;
        public final ModConfigSpec.BooleanValue enableWetSheen;
        public final ModConfigSpec.BooleanValue enableSubtleDof;
        public final ModConfigSpec.BooleanValue enableVignette;
        public final ModConfigSpec.BooleanValue enableColoredLight;
        public final ModConfigSpec.BooleanValue enableWaterReflections;
        public final ModConfigSpec.BooleanValue enableFancyWater;
        public final ModConfigSpec.BooleanValue enableReflectedLighting;

        // Feel & color tuning
        public final ModConfigSpec.DoubleValue shadowStrength;
        public final ModConfigSpec.DoubleValue dynamicTintIntensity;
        public final ModConfigSpec.BooleanValue enableAcesTonemap;
        public final ModConfigSpec.DoubleValue ambientBrightness;
        public final ModConfigSpec.DoubleValue exposure;
        public final ModConfigSpec.DoubleValue contrast;
        public final ModConfigSpec.DoubleValue saturation;
        public final ModConfigSpec.DoubleValue vibrance;
        public final ModConfigSpec.ConfigValue<String> feelPreset;
        public final ModConfigSpec.DoubleValue sunlitBrightness;
        public final ModConfigSpec.DoubleValue colorWarmth;

        Client(ModConfigSpec.Builder builder) {
            builder.push("raytracing");
            enabled = builder
                    .comment("Master switch for Lossless Shaders.")
                    .define("enabled", true);
            voxelChunkRadius = builder
                    .comment("Chunk radius around the player indexed into the 64-tree (default 6 = 13x13 chunks).")
                    .defineInRange("voxelChunkRadius", 6, 3, 10);
            downscaleFactor = builder
                    .comment("Pixels per ray: 1 = 1x1 (native), 2 = 2x2 (1/4), 3 = 3x3 (1/9), 4 = 4x4 (1/16).")
                    .defineInRange("downscaleFactor", 3, 1, 4);
            maxRaySteps = builder
                    .comment("Maximum 64-tree DDA steps per sun ray.")
                    .defineInRange("maxRaySteps", 48, 16, 96);
            perAreaSun = builder
                    .comment("Anchor sun direction per 512x512 world area instead of parallel global rays.")
                    .define("perAreaSun", true);
            softShadowEdgeBlur = builder
                    .comment("Softly blur only the boundary where shadow and sunlight meet.")
                    .define("softShadowEdgeBlur", false);
            builder.pop();

            builder.push("experimental_unrecommended");
            enablePlayerTargetedRays = builder
                    .comment("[EXP] Cast 3D posed limb and held-item shadows for the player.")
                    .define("enablePlayerTargetedRays", false);
            enableEntityTargetedRays = builder
                    .comment("[EXP] Cast 3D posed limb and held-item shadows for nearby mobs.")
                    .define("enableEntityTargetedRays", false);
            entityRayAccuracy = builder
                    .comment("3D entity shadow detail: 0 = Low (2 parts), 1 = Med (4 parts), 2 = High (6 limbs).")
                    .defineInRange("entityRayAccuracy", 1, 0, 2);
            entityRayChunkRadius = builder
                    .comment("Chunk radius around the player to trace entity shadows (1-6 chunks).")
                    .defineInRange("entityRayChunkRadius", 2, 1, 6);
            includeModdedEntities = builder
                    .comment("Include non-vanilla modded entities in 3D entity shadow tracing.")
                    .define("includeModdedEntities", false);
            enableSubBlockVoxels = builder
                    .comment("[EXP] Subdivide nearby blocks into 4x4x4 micro-voxels for exact fence, stair, slab, and door shadows.")
                    .define("enableSubBlockVoxels", false);
            enableDynamicLights = builder
                    .comment("[BETA] Raytraced stackable colored dynamic lights for torches, lanterns, lava, and held light items.")
                    .define("enableDynamicLights", false);
            dynamicLightChunkRadius = builder
                    .comment("Chunk area (N x N chunks) scanned for Beta Dynamic Lights (default 4 = 4x4 chunks).")
                    .defineInRange("dynamicLightChunkRadius", 4, 2, 8);
            earlyRayStop = builder
                    .comment("[BETA] Stop rays immediately on the first solid voxel hit for maximum speed.")
                    .define("earlyRayStop", true);
            debugVoxelView = builder
                    .comment("[DEBUG] Overlay the 64-tree voxelization and 4x4x4 micro-voxel grid in world space.")
                    .define("debugVoxelView", false);
            builder.pop();

            builder.push("fancy_effects");
            enableGodRays = builder
                    .comment("Volumetric screen-space sun shafts streaming past trees and overhangs.")
                    .define("enableGodRays", true);
            enableContactAo = builder
                    .comment("Subtle ambient occlusion darkening in block corners and crevices.")
                    .define("enableContactAo", true);
            enableBloom = builder
                    .comment("Soft warm golden bloom on sunlit highlights.")
                    .define("enableBloom", true);
            enableDistanceFog = builder
                    .comment("Native sky-matched distance fog to hide far shadow aliasing (ON by default at 7 chunks).")
                    .define("enableDistanceFog", true);
            fogDistanceChunks = builder
                    .comment("Distance in chunks where distance fog reaches full blend (default 7 chunks).")
                    .defineInRange("fogDistanceChunks", 7, 3, 16);
            enableAtmoHaze = builder
                    .comment("Subtle far-horizon atmospheric tinting.")
                    .define("enableAtmoHaze", true);
            enableWetSheen = builder
                    .comment("Sky-reflection sheen on upward-facing ground surfaces during rain.")
                    .define("enableWetSheen", true);
            enableSubtleDof = builder
                    .comment("Gentle cinematic softening of distant horizon geometry.")
                    .define("enableSubtleDof", false);
            enableVignette = builder
                    .comment("Subtle cinematic screen-edge vignette.")
                    .define("enableVignette", false);
            enableColoredLight = builder
                    .comment("Tint and softly dim sunlight passing through stained glass, slime, and honey within 4 chunks.")
                    .define("enableColoredLight", false);
            enableWaterReflections = builder
                    .comment("Faint high-res voxel-bounced sky and textured forest reflections on still (non-moving) water.")
                    .define("enableWaterReflections", true);
            enableFancyWater = builder
                    .comment("Enhanced still-water look with calm shimmer ripples, depth tinting, and sun sparkle.")
                    .define("enableFancyWater", true);
            enableReflectedLighting = builder
                    .comment("Trace secondary sunlight shadows onto non-sky blocks inside water reflections.")
                    .define("enableReflectedLighting", true);
            builder.pop();

            builder.push("color_tuning");
            shadowStrength = builder
                    .comment("Non-stackable shadow darkening strength (default 0.44 = 44%).")
                    .defineInRange("shadowStrength", 0.44, 0.0, 0.85);
            dynamicTintIntensity = builder
                    .comment("Intensity of dynamic biome, weather, and time-of-day atmospheric tinting.")
                    .defineInRange("dynamicTintIntensity", 1.0, 0.0, 1.5);
            enableAcesTonemap = builder
                    .comment("Apply ACES filmic tone mapping.")
                    .define("enableAcesTonemap", true);
            ambientBrightness = builder
                    .comment("Overall ambient brightness multiplier (50% to 180%).")
                    .defineInRange("ambientBrightness", 1.00, 0.50, 1.80);
            exposure = builder.defineInRange("exposure", 1.05, 0.5, 2.0);
            contrast = builder.defineInRange("contrast", 1.04, 0.7, 1.5);
            saturation = builder.defineInRange("saturation", 1.08, 0.5, 1.6);
            vibrance = builder.defineInRange("vibrance", 0.16, 0.0, 0.8);
            feelPreset = builder
                    .comment("Visual Feel mood preset: original, realistic, horror, vibrant, cinematic, dreamy.")
                    .define("feelPreset", "original");
            sunlitBrightness = builder
                    .comment("Brightness boost on sunlit surfaces (80% to 140%).")
                    .defineInRange("sunlitBrightness", 1.08, 0.80, 1.40);
            colorWarmth = builder
                    .comment("Color temperature shift (-40% cool to +40% warm).")
                    .defineInRange("colorWarmth", 0.00, -0.40, 0.40);
            builder.pop();
        }
    }
}
