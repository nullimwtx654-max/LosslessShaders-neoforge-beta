# Lossless Shaders (NeoForge 1.21.1) — BETA

Beta builds of Lossless Shaders: standalone native 1/9th-resolution, 64-tree ray-traced shadows, sub-voxel detail, and ACES color grading for NeoForge on Minecraft 1.21.1. Compatible with Sodium.

This repo holds the **beta** line. For the stable build use the main `LosslessShaders-neoforge` repo.

Current beta version: **1.3.3** — large open-water reflections and a single "Water Reflect" control.

## What's new in 1.3.3

- Water reflection grid widened to **128×128** blocks (8×8 chunks) with a 12-block central hole and a 20-block edge fade, so open water reflects the sky properly
- Water grid only re-centers after a 24-block move; still refreshes on a 6-tick cadence
- Reflection ray now starts from the camera and steps 0.55 blocks up to 160 steps, with a 10-step open-water clearance search
- Fancy Water and Water Reflect merged into one **Water Reflect** toggle (off in Potato, on elsewhere); `enableFancyWater` removed
- Settings screen rebuilt with a shared `toggle()`/`slider()` helper, non-blocking preset chips, and a hover-tooltip card in the Feel tab

## Install

1. Install **NeoForge 21.1.248** for Minecraft **1.21.1**.
2. (Optional but recommended) Install **Sodium** for 1.21.1.
3. Put the **Lossless Shaders 1.3.3** JAR in your `mods` folder.
4. Launch and tune in **Options → Lossless Shaders**.

## Build from source

Requires JDK 21.

```bash
gradle build --no-daemon
```

Output: `build/libs/`.

## License

MIT.
