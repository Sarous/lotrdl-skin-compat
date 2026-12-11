# LOTRDL Skin Compat

A standalone mod that disables **The Lord of the Rings Mod**'s racial player model, so your
Mojang skin (or any other skin mod's override) renders instead.

The race itself is untouched — stats, gameplay, and all LOTR data still apply. Only the
racial *rendering* is skipped.

## Requirements

| | |
|---|---|
| Minecraft | 1.21.1 |
| NeoForge | 21.1.267 (verified; other 21.1.x likely fine) |
| LOTR | 0.47.3-preview |
| Side | Client only (safe on servers, does nothing there) |
| Epic Fight | **Not required** |

## What it does

Hooks `lotr.modern.client.CharacterClient` — the class LOTR uses to draw the racial player
model — and cancels its `render` (third-person) and `arm` (first-person) handlers. The
player is then drawn by the vanilla `PlayerRenderer`, which resolves your Mojang skin or
any other skin mod's texture.

Two Mixin injections, each at `HEAD` of the target method with `cancellable = true`. No
model replacement, no texture transformation, no skin data is modified.

## Fail-safe behavior

Both injections use `require = 0`, so a future LOTR update that renames these methods will
**not crash the game**. Instead:

- The racial model renders as usual for that session (recoverable — no permanent change)
- A one-time chat message appears after joining a world:
  `[Skin Compat] LOTR racial-skin de-override did not apply. LOTR may have updated - check for a new version of this mod.`

If you see that message, check for an updated build of this mod.

## Relationship to the parent mod

This is a fork of
[Alexlemex/lotr-epicfight-minecraft-submod](https://github.com/Alexlemex/lotr-epicfight-minecraft-submod).

The parent mod is a full LOTR × Epic Fight compatibility layer: weapon movesets, NPC combat
AI, Olog-hai animations, finishers, dodges, parries, and much more. This fork removes
**all** of that and keeps only the player-skin de-override.

**If you use Epic Fight, use the parent mod instead.** This fork contains no Epic Fight
integration and is likely incompatible with it — the two mods share the same mixin target
and are not designed to run together.

| | Parent mod | This fork |
|---|---|---|
| LOTR weapon movesets | ✅ | ❌ |
| NPC combat AI | ✅ | ❌ |
| Olog-hai support | ✅ | ❌ |
| Finishers / dodges / parries | ✅ | ❌ |
| Racial skin de-override | ✅ | ✅ |
| Requires Epic Fight | ✅ | ❌ |
| Mod ID | `lotr_epicfight` | `lotrdl_skin_compat` |

## Installation

1. Install NeoForge 21.1.267 for Minecraft 1.21.1
2. Install LOTR DL (
3. Drop `lotrdl_skin_compat-1.0.0.jar` into your `mods/` folder
4. **Do not install Epic Fight** — if you want Epic Fight, use the parent mod
5. Launch

## Compatibility notes

- Known to work with: NeoForge 21.1.267

## Credits & license

- Original mod and mixin: [Alexlemex](https://github.com/Alexlemex/lotr-epicfight-minecraft-submod)
- This fork: trimmed to a single-purpose skin de-override
- License: GPL-3.0-only (inherited from the parent mod)

## Source

[github.com/Sarous/lotrdl-skin-compat](https://github.com/Sarous/lotrdl-skin-compat)
