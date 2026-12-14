# Colored Lanterns

I maintain Colored Lanterns, a fork of [Lantern Mod](https://github.com/rainbowpython/Lantern-Mod), originally created by **Rainbowython** and **DragonOfShadows**.

I started this fork to learn Java and Minecraft modding, update the original mod for newer Minecraft versions, and experiment with new features.

Updated it to v26.3 and added copper lanterns that oxidize and can be waxed. I also reworked how the mod generates recipes, models, and other resources using Fabric's data generation APIs.

## Features

| Lantern family | Variants | Light level |
| --- | ---: | ---: |
| Colored lanterns | 16 | 15 |
| Tinted lanterns | 16 | 12 |
| Colored copper lanterns | 64 | 15 |
| Tinted copper lanterns | 64 | 12 |
| Waxed colored copper lanterns | 64 | 15 |
| Waxed tinted copper lanterns | 64 | 12 |
| **Total** | **288** | |

## Crafting

<!-- ![Lantern crafting recipes]() -->

| Lantern | Ingredients |
| --- | --- |
| Colored | Soul lantern + 4 stained glass blocks of one color |
| Colored copper | Unwaxed copper lantern + 4 stained glass blocks of one color |
| Tinted | Colored lantern + 4 tinted glass blocks |
| Tinted copper | Unwaxed colored copper lantern + 4 tinted glass blocks |

## Installation

1. Install Java 25 or newer and [Fabric Loader](https://fabricmc.net/use/installer/) for Minecraft 26.3.
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) for Minecraft 26.3 and the Colored Lanterns JAR from this repository's releases.
3. Place **both JAR files** in the `mods` folder of your Minecraft installation. Create the folder if needed.
4. Launch Minecraft using the Fabric profile.

## Dependencies
- Minecraft 26.3
- Java 25 or newer
- Fabric Loader 0.20.1 or newer
- Fabric API 0.169.0+26.3 or a newer release for Minecraft 26.3
