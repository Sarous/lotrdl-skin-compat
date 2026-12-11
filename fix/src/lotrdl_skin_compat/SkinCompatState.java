package lotrdl_skin_compat;

/** Shared state between the mixin and the client notifier. Plain class - not a mixin. */
public final class SkinCompatState {
    /** True once either CharacterClient injection has fired. */
    public static volatile boolean applied = false;

    private SkinCompatState() {}
}