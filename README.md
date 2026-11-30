# Lossless Shaders (NeoForge 1.21.1) — BETA

Beta builds of Lossless Shaders: standalone native 1/9th-resolution, 64-tree ray-traced shadows, sub-voxel detail, and ACES color grading for NeoForge on Minecraft 1.21.1. Compatible with Sodium.

This repo holds the **beta** line. For the stable build use the main `LosslessShaders-neoforge` repo.

Current beta version: **1.3.0** — realistic metal reflections, Lightning Rod glow, and a held-item shadow that follows the first-person pose.

## What's new in 1.3

- **Metal Reflections** (beta): iron/gold/copper/netherite blocks reflect sky, sun, terrain color and highlights, gated by a `metalReflectivity` slider (default 35%)
- **Lightning Rods** are dynamic-light emitters when powered, with a faint electric-blue glow on the rod
- Held-item shadow now follows the first-person walk-bob and swing, and uses the real vanilla held-item model via an item-output framebuffer
- Water reflections sample half-res 8×8 grid at 384×192; ray origin pulled toward the camera with a 6-step open-water search
- Dynamic lights gained a per-source occlusion check (no more torches glowing through walls) and a 0.15 minimum-distance fade
- Config/UI: new Metal Reflectivity slider, Fancy Water tooltip, 1.3 labels

## Install

1. Install **NeoForge 21.1.248** for Minecraft **1.21.1**.
2. (Optional but recommended) Install **Sodium** for 1.21.1.
3. Put the **Lossless Shaders 1.3** JAR in your `mods` folder.
4. Launch and tune in **Options → Lossless Shaders**.

## Build from source

Requires JDK 21.

```bash
gradle build --no-daemon
```

Output: `build/libs/`.

## License

MIT.
