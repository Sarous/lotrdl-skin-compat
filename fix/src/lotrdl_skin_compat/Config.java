package lotrdl_skin_compat;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue DISABLE_FAST_TRAVEL;
    public static final ModConfigSpec.BooleanValue DISABLE_RACIAL_SKIN;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        DISABLE_RACIAL_SKIN = builder
            .comment("When true, LOTR's racial player model is hidden and the vanilla / other-mod skin renders.",
                     "When false, LOTR's racial model renders as normal (this feature is off).")
            .define("disableRacialSkin", true);
        DISABLE_FAST_TRAVEL = builder
            .comment("When true, fast travel is disabled on both new and existing worlds.",
                     "This overrides the LOTR lotrEnableFastTravel gamerule. Set false to respect the gamerule.")
            .define("disableFastTravel", true);
        SPEC = builder.build();
    }

    private Config() {}
}