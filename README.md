# Galospheric Delight for Minecraft 1.19.2

An unofficial Forge 1.19.2 port of [Galospheric Delight](https://www.curseforge.com/minecraft/mc-mods/galospheric-delight) 6.42 (made for 1.20.1), an add-on that connects [Galosphere](https://modrinth.com/mod/galosphere) with [Farmer's Delight](https://modrinth.com/mod/farmers-delight).

All credit for the mod, its ideas and its textures goes to **Nub5s, Cucuber and Rofoo**. The original has no public source code, so this port was rebuilt from the released 1.20.1 jar, which is under the MIT License. Please report problems with this port here, not to them.

![Blocks and items](images/items.png)

## Requirements

- Minecraft 1.19.2, Forge 43 or newer
- Galosphere 1.19.2-1.3.0
- Farmer's Delight 1.19.2-1.2.3 or newer

The mod is needed on both the client and the server.

## Differences from the 1.20.1 version

Galosphere for 1.19.2 has no pink salt, cured membrane or Astral effect:

- Pink Salt Dust is made from four salt dusts (`forge:dusts/salt`) and pink dye, or from calcite and pink dye when no mod adds salt.
- Membranburger uses a phantom membrane and gives Slow Falling.
- Salted caramel bricks sound like calcite.

Also changed:

- One shard gives one dust instead of two, because other mods can turn a dust back into a shard.
- Azalea leaves keep their state when you cut petals from them with shears.
- Recipes for Alex's Caves, Spelunkery and Vintage Delight are gone, because those mods are not on 1.19.2.
- Added silver, allurite and lumiere knives with new textures. Silver deals 4 extra damage to creepers. Allurite has a 25% chance to weaken the target for 5 seconds, lumiere to make it glow for 10 seconds.

## Worlds with Galosphere Delight

When you replace the older add-on *Galosphere Delight* with this mod, its 19 items and blocks in the world turn into the closest counterparts. Remove the old mod first and back up the world. This port contains no code or textures from that add-on.

## Building

With JDK 17: `./gradlew build`. The jar is written to `build/libs`.

GitHub Actions builds every push. To publish a release, change `version` in `build.gradle` and push to `main`: a version without a release gets one automatically.

## License

[MIT](LICENSE), the same as the original.
