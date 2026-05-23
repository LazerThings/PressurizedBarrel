# Pressurized Barrel

A NeoForge mod that adds a **Pressurized Barrel** — identical to a vanilla barrel in every way except it holds **54 slots** (double chest size) in a single block.

Supported Minecraft versions: **1.21.1** and **26.1.2** (full feature parity).

## Recipe

```
P s P
S   r
P s P
```

- `P` = any wooden plank (`#minecraft:planks`)
- `s` = any wooden slab (`#minecraft:wooden_slabs`)
- `S` = cobblestone (`#c:cobblestones`)
- `r` = redstone dust (`#c:dusts/redstone`)

## Building

This is a multi-module Gradle build with one subproject per Minecraft version.

| Subproject  | MC version | JDK | NeoForge        |
| ----------- | ---------- | --- | --------------- |
| `mc-1.21.1` | 1.21.1     | 21  | 21.1.95         |
| `mc-26.1`   | 26.1.2     | 25  | 26.1.2.64-beta  |

Both JDKs need to be installed (Temurin 21 + Temurin 25). The Gradle toolchain picks the right one per subproject.

```sh
# build everything (both jars)
./gradlew build

# build just one
./gradlew :mc-1.21.1:build
./gradlew :mc-26.1:build
```

Output jars:
- `1.21.1/build/libs/prbarrel-1.0.0.jar`
- `26.1/build/libs/prbarrel-26.1.2-1.0.0.jar`

Both are upload-ready for Modrinth.

## Dev runs

```sh
./gradlew :mc-1.21.1:runClient
./gradlew :mc-26.1:runClient
```

## Mod metadata you may want to fill in

Optional fields in each `src/main/templates/META-INF/neoforge.mods.toml` are commented out — uncomment and edit as needed:

- **`logoFile="icon.png"`** — drop a 256×256 PNG at `src/main/resources/icon.png` in each subproject (or both). Surfaces next to the mod entry in the in-game Mods menu. Not the same as the Modrinth/CurseForge page icon (those are uploaded separately on the platform).
- **`displayURL`** — link shown on the in-game mod entry (typically the Modrinth or GitHub page).
- **`issueTrackerURL`** — link to issues (GitHub issues, etc.).
- **`credits`** — free-form credit string.

For Modrinth uploads specifically, the mod's logo, gallery images, and long description are managed on the Modrinth side — the jar's `mods.toml` only controls what shows inside Minecraft itself.
