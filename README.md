# Lossless Shaders (NeoForge 1.21.1) — BETA

Beta builds of Lossless Shaders: standalone native 1/9th-resolution, 64-tree ray-traced shadows, sub-voxel detail, and ACES color grading for NeoForge on Minecraft 1.21.1. Compatible with Sodium.

This repo holds the **beta** line. For the stable build use the main `LosslessShaders-neoforge` repo.

Current beta version: **1.2.1** — accurate Steve-shaped player shadows and per-item held-item shadow shapes.

## What's new in 1.2.1

- Player shadow uses exact Steve proportions (1.80 m standing / 1.50 m crouching) with flush-attached limbs and a crouch lean
- Held items use per-item-type 3D collision shapes (`HeldItemShadowShapes`) instead of a generic box
- Model-part budget raised to 80 parts
- Fancy Water toggle removed; water reflections are now a single high-res (384×192) pass with optional reflected lighting
- Settings screen and config comments reworded for 1.2.1

## Install

1. Install **NeoForge 21.1.248** for Minecraft **1.21.1**.
2. (Optional but recommended) Install **Sodium** for 1.21.1.
3. Put the **Lossless Shaders 1.2.1** JAR in your `mods` folder.
4. Launch and tune in **Options → Lossless Shaders**.

## Build from source

Requires JDK 21.

```bash
gradle build --no-daemon
```

Output: `build/libs/`.

## License

MIT.
