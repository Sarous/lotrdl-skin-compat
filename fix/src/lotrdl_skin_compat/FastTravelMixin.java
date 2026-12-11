package lotrdl_skin_compat.mixin;

import lotrdl_skin_compat.Config;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Disables LOTR fast travel. TravelRules.z(MinecraftServer) reads the lotrEnableFastTravel gamerule
 * (default true); returning false here makes every travel request abort with the existing
 * chat.lotr.ftDisabled message. Behavior controlled by the disableFastTravel config flag.
 *
 * require = 0: if a future LOTR update renames z, this mixin silently stops applying instead of crashing.
 */
@Pseudo
@Mixin(targets = "lotr.modern.travel.TravelRules", remap = false)
public abstract class FastTravelMixin {
    @Inject(
        method = "z(Lnet/minecraft/server/MinecraftServer;)Z",
        at = @At("HEAD"), cancellable = true, require = 0
    )
    private static void lotrdlSkinCompat$fastTravelGate(MinecraftServer server, CallbackInfoReturnable<Boolean> cir) {
        if (Config.DISABLE_FAST_TRAVEL.get()) {
            cir.setReturnValue(false);
        }
    }
}