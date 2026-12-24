# Passable Leaves

Passable leaves for Minecraft 1.7.10.

Players and mobs walk through leaves. Leaves slow movement, cushion falls so there is no fall damage, and play the grass footstep sound. Flying players and spectators of Et Futurum Requiem are not slowed. A single snow layer on leaves does not stop anyone either; thicker snow stays solid. Implemented as small Mixins on `Block` and `BlockSnow`.

## Leather boots

Leather boots carry their wearer on top of leaves. The way through stays open:

- sneak to sink in;
- fall from more than 2.5 blocks to plunge in, without fall damage;
- walk in from the side or jump in from below;
- hold jump inside to climb to the top.

## Trailblazer

Trailblazer is a chestplate enchantment with three levels. Each level removes a quarter of the slowdown in leaves and powder snow. It comes from the enchanting table, enchanted books and anvils. Snowfall adds the same enchantment for powder snow; with both mods installed there is only one, and `trailblazerEnchantmentId` of Passable Leaves counts.

Both features have an option in the configuration screen. The enchantment id must be the same on the server and its clients.

## Requirements

Passable Leaves runs on Minecraft 1.7.10 with Forge 10.13.4.1614. Every entry below is mandatory.

| Dependency | Minimum version | Manual download |
| --- | --- | --- |
| Minecraft Forge | 10.13.4.1614 | [Forge 1.7.10 downloads](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.7.10.html) |
| UniMixins | 0.3.2 | [GitHub releases](https://github.com/LegacyModdingMC/UniMixins/releases) |
| MBUI | 2.1.0 | [GitHub releases](https://github.com/MarryBye/MBUI-1.7.10-GMRS/releases) |

UniMixins provides Mixin. MBUI provides the in-game configuration screen and declares its own runtime library dependency. Gradle resolves that dependency transitively.

## Compatible mods

Passable Leaves has no known conflicts with Forge 1.7.10 mods. The Mixin targets leaf-material blocks only. Tested with MBUI 2.1.0.

## Installation

### From a release

1. Download `PassableLeaves-<version>-1.7.10-GMRS.jar` from [Releases](https://github.com/MarryBye/PassableLeaves-1.7.10-GMRS/releases). The plain jar is the playable one. The `-dev` and `-sources` jars are not playable.
2. Put it in the `mods/` folder of the instance.
3. Add every dependency from the table above to the same `mods/` folder. Install the dependencies listed on the MBUI release page as well.
4. Start the game with Forge 1.7.10.

### From source

1. Install JDK 25. The build pins it in `.java-version` and `gradle/gradle-daemon-jvm.properties`.
2. Build the mod:

   ```bash
   ./gradlew build
   ```

3. The playable jar is written to `build/libs/` as `PassableLeaves-<version>-1.7.10-GMRS.jar`. Gradle resolves the dependencies from `dependencies.gradle`; assets are part of the repository, so the build downloads nothing else. Do not place dependency jars in `libs/`.
4. `./gradlew runClient` starts a development client with the dependencies on the classpath.

## License

MIT. See [LICENSE](LICENSE).
