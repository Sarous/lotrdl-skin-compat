package lotrdl_skin_compat.mixin;

import lotrdl_skin_compat.Config;
import lotrdl_skin_compat.SkinCompatState;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Turns off LOTR's race model for the player (lotr.modern.client.CharacterClient event handlers),
 * so the player is drawn by the vanilla PlayerRenderer and any other skin override can take effect.
 * Controlled by the disableRacialSkin config flag (default true).
 *
 * 'applied' is set whenever this injection is reached (even if config is off), so the notifier can
 * distinguish "feature disabled by config" from "LOTR renamed the method and the mixin never fired".
 *
 * require = 0 means: if a future LOTR update renames these methods, the mixin silently does nothing
 * instead of crashing.
 */
@Pseudo
@Mixin(targets = "lotr.modern.client.CharacterClient", remap = false)
public abstract class CharacterClientMixin {
    @Inject(method = "render(Lnet/neoforged/neoforge/client/event/RenderPlayerEvent$Pre;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private static void lotrdlSkinCompat$vanillaPlayerModel(RenderPlayerEvent.Pre event, CallbackInfo ci) {
        SkinCompatState.applied = true;
        if (Config.DISABLE_RACIAL_SKIN.get()) {
            ci.cancel();
        }
    }

    @Inject(method = "arm(Lnet/neoforged/neoforge/client/event/RenderArmEvent;)V", at = @At("HEAD"), cancellable = true, require = 0)
    private static void lotrdlSkinCompat$vanillaPlayerArm(RenderArmEvent event, CallbackInfo ci) {
        SkinCompatState.applied = true;
        if (Config.DISABLE_RACIAL_SKIN.get()) {
            ci.cancel();
        }
    }
}