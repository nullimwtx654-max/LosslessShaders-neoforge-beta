# Lossless Shaders (NeoForge 1.21.1) — BETA

Beta builds of Lossless Shaders: standalone native 1/9th-resolution, 64-tree ray-traced shadows, sub-voxel detail, and ACES color grading for NeoForge on Minecraft 1.21.1. Compatible with Sodium.

This repo holds the **beta** line. For the stable build use the main `LosslessShaders-neoforge` repo.

Current beta version: **1.1.0** — adds faint voxel-bounced water reflections.

## Install

1. Install **NeoForge 21.1.248** for Minecraft **1.21.1**.
2. (Optional but recommended) Install **Sodium** for 1.21.1.
3. Put the **Lossless Shaders 1.1** JAR in your `mods` folder.
4. Launch and tune in **Options → Lossless Shaders** (Water Reflect toggle on the Effects tab).

## Build from source

Requires JDK 21.

```bash
gradle build --no-daemon
```

Output: `build/libs/`.

## License

MIT.
