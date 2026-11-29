# Lossless Shaders (NeoForge 1.21.1) — BETA

Beta builds of Lossless Shaders: standalone native 1/9th-resolution, 64-tree ray-traced shadows, sub-voxel detail, and ACES color grading for NeoForge on Minecraft 1.21.1. Compatible with Sodium.

This repo holds the **beta** line. For the stable build use the main `LosslessShaders-neoforge` repo.

Current beta version: **1.2.2** — re-added Fancy Water and a much larger, strip-free reflection grid.

## What's new in 1.2.2

- **Fancy Water** is back: smooth distance-damped ripples, sunlit glints, richer tint (off in Potato, on in Fancy/Cinematic)
- Water reflection grid widened from 64×64 to **96×96** blocks with an edge fade, so reflections no longer cut off in hard strips
- Reflections only render when looking downward, and the ray is intersected with the true water surface plane (fixes deep lakes breaking into bands)
- Water grid rescans every 8 ticks and only re-centers after a 6-block move
- Settings screen Fancy tab regrouped for the new toggle

## Install

1. Install **NeoForge 21.1.248** for Minecraft **1.21.1**.
2. (Optional but recommended) Install **Sodium** for 1.21.1.
3. Put the **Lossless Shaders 1.2.2** JAR in your `mods` folder.
4. Launch and tune in **Options → Lossless Shaders**.

## Build from source

Requires JDK 21.

```bash
gradle build --no-daemon
```

Output: `build/libs/`.

## License

MIT.
