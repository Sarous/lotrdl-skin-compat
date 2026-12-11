package lotrdl_skin_compat;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Mod entry point. Required by NeoForge so this jar loads as a javafml mod.
 */
@Mod("lotrdl_skin_compat")
public final class LotrDLSkinCompat {
    public LotrDLSkinCompat(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        try {
            Class.forName("net.minecraft.client.Minecraft");
            NeoForge.EVENT_BUS.register(SkinOverrideNotifier.class);
        } catch (ClassNotFoundException e) {
            // Dedicated server: no client-side notifier to register.
        }
    }
}