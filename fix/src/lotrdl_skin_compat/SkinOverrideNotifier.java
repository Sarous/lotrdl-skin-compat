package lotrdl_skin_compat;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * Client-side notifier. Registered from LotrDLSkinCompat only on a client.
 * If the disableRacialSkin config flag is on but the mixin did not fire (for example, a LOTR update
 * renamed the methods it targets), tell the player once in chat instead of failing silently.
 * If the config flag is off, no message is shown — the feature is intentionally inactive.
 */
public final class SkinOverrideNotifier {
    private static int ticksRemaining = -1;

    @SubscribeEvent
    public static void onLogin(ClientPlayerNetworkEvent.LoggingIn event) {
        ticksRemaining = 100;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (ticksRemaining < 0) return;
        if (!Config.DISABLE_RACIAL_SKIN.get()) {
            ticksRemaining = -1; // feature off by config, no warning needed
            return;
        }
        if (SkinCompatState.applied) {
            ticksRemaining = -1;
            return;
        }
        if (--ticksRemaining == 0) {
            ticksRemaining = -1;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                mc.player.displayClientMessage(
                    Component.literal("[Skin Compat] LOTR racial-skin de-override did not apply. "
                        + "LOTR may have updated - check for a new version of this mod."),
                    false);
            }
        }
    }
}