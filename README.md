# LOTRDL Skin Compat

Two small, independent fixes for **The Lord of the Rings Mod** (1.21.1 port), each toggleable in a config file:

1. **Skin de-override** — hides LOTR's racial player model so your Mojang skin (or any other skin mod's override) renders instead. The race itself is untouched: stats, gameplay, and all LOTR data still apply. Only the *rendering* is skipped.
2. **Fast travel disable** — blocks the LOTR map's fast-travel feature on both new and existing worlds, regardless of the `lotrEnableFastTravel` gamerule.

Both features default to **on**. Both can be turned off independently in `config/lotrdl_skin_compat-common.toml`.

## Requirements

| | |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.267 (verified; other 21.1.x likely fine) |
| LOTR | 0.47.3-preview |
| Side | **Client and Server** (see *Side notes* below) |

## Features

### Skin de-override

Hooks `lotr.modern.client.CharacterClient` — the class LOTR uses to draw the racial player model — and cancels its `render` (third-person) and `arm` (first-person) handlers. The player is then drawn by the vanilla `PlayerRenderer`, which resolves your Mojang skin or any other skin mod's texture.

No model replacement, no texture transformation, no skin data is modified.

**Fail-safe:** if a future LOTR update renames these methods, the mod doesn't crash. The racial model renders as usual, and a one-time chat message appears after joining:

> `[Skin Compat] LOTR racial-skin de-override did not apply. LOTR may have updated - check for a new version of this mod.`

### Fast travel disable

Hooks `lotr.modern.travel.TravelRules.z(MinecraftServer)` — the single boolean gate that LOTR checks before allowing a teleport — and forces it to return `false`. Travel attempts abort with LOTR's existing message:

> `Fast travel is disabled on this server`

This bypasses the `lotrEnableFastTravel` gamerule entirely, so it applies to **new and existing worlds** without needing to edit `level.dat`. Setting the config flag to `false` returns control to the gamerule.

The map's waypoint list and world-map UI still work; only the travel action is blocked.

## Configuration

On first launch, the mod creates `config/lotrdl_skin_compat-common.toml`:

```toml
[general]
    # When true, LOTR's racial player model is hidden and the vanilla / other-mod skin renders.
    # When false, LOTR's racial model renders as normal (this feature is off).
    disableRacialSkin = true```

    # When true, fast travel is disabled on both new and existing worlds.
    # This overrides the LOTR lotrEnableFastTravel gamerule. Set false to respect the gamerule.
    disableFastTravel = true

> **This is a fork of [Alexlemex/lotr-epicfight-minecraft-submod](https://github.com/Alexlemex/lotr-epicfight-minecraft-submod).**
> The parent mod is a full LOTR × Epic Fight compatibility layer. This fork removes all of that and keeps only two independent fixes (see [Relationship to the parent mod](#relationship-to-the-parent-mod)).

**Attribution policy:** This must always reference the parent mod. If you fork this fork, keep the reference to [Alexlemex/lotr-epicfight-minecraft-submod](https://github.com/Alexlemex/lotr-epicfight-minecraft-submod) — GPL-3.0 requires preserving attribution.
