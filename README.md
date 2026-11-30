# Lossless Shaders (NeoForge 1.21.1) — BETA

Beta builds of Lossless Shaders: standalone native 1/9th-resolution, 64-tree ray-traced shadows, sub-voxel detail, and ACES color grading for NeoForge on Minecraft 1.21.1. Compatible with Sodium.

This repo holds the **beta** line. For the stable build use the main `LosslessShaders-neoforge` repo.

Current beta version: **1.3.2** — neutral "Feels Like" presets and cleaner water/metal reflections.

## What's new in 1.3.2

- Presets renamed to **Feels Like**: Original / Realish / Hazy Horror / Lively / Not So Cinematic / Dreamy
- Dynamic-light brightness is now driven by `sunlitBrightness` and the sun tint by `colorTemp` from the Feel page, so presets affect torch light too
- Water reflections rescan every 4 ticks with a 6×6 sub-grid, fade with distance from the player, and skip the underside of the surface
- Metal reflections use a fixed 256×128 buffer, gate per-pixel on `metalReflectivity`, and only tint strongly reflective metals
- Ripple normal strength and reflection strength retuned down for a calmer look

## Install

1. Install **NeoForge 21.1.248** for Minecraft **1.21.1**.
2. (Optional but recommended) Install **Sodium** for 1.21.1.
3. Put the **Lossless Shaders 1.3.2** JAR in your `mods` folder.
4. Launch and tune in **Options → Lossless Shaders**.

## Build from source

Requires JDK 21.

```bash
gradle build --no-daemon
```

Output: `build/libs/`.

## License

MIT.
