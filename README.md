# TurtleBlur

TurtleBlur is a lightweight client-side Fabric mod that adds a temporal motion blur effect to Minecraft. Adjust its strength in-game with `/turtleblur <percent>` (0–100); the default is 50%.

## Supported Minecraft versions

The Stonecutter build is configured for Fabric on Minecraft **1.21.1, 1.21.4, 1.21.11, 26.2, and 26.3**. Build all configured targets with `./gradlew build`, or build one target with `./gradlew :1.21.11:build` (replace the version as needed).

## Build requirements

- Java 21 for Minecraft 1.21.x targets; Java 25 for 26.x targets
- Gradle wrapper (Gradle 9.7.1)

The project is licensed under GPL-3.0. The initial implementation was inspired by [Noryea's motionblur-fabric](https://github.com/Noryea/motionblur-fabric/); TurtleBlur is maintained by Endiq.
