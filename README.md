> **This is a fork of [Alexlemex/lotr-epicfight-minecraft-submod](https://github.com/Alexlemex/lotr-epicfight-minecraft-submod).**
> The parent mod is a full LOTR × Epic Fight compatibility layer. This fork removes all of that and keeps only two independent fixes (see [Relationship to the parent mod](#relationship-to-the-parent-mod)).

# LOTRDL Skin Compat

Two small, independent fixes for **The Lord of the Rings Mod** (1.21.1 port), each toggleable in a config file:

1. **Skin de-override** — hides LOTR's racial player model so your Mojang skin (or any other skin mod's override) renders instead. The race itself is untouched: stats, gameplay, and all LOTR data still apply. Only the *rendering* is skipped.
2. **Fast travel disable** — blocks the LOTR map's fast-travel feature on both new and existing worlds, regardless of the `lotrEnableFastTravel` gamerule.

Both features default to **on**. Both can be turned off independently in `config/lotrdl_skin_compat-common.toml`.