package lotr_epicfight;

import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Mod entry point. Required by NeoForge so this jar loads as a javafml mod.
 */
@Mod("lotr_epicfight")
public final class LotrEpicFight {
    public LotrEpicFight() {
        try {
            // Client-only detection: this class exists only on the client.
            Class.forName("net.minecraft.client.Minecraft");
            NeoForge.EVENT_BUS.register(SkinOverrideNotifier.class);
        } catch (ClassNotFoundException e) {
            // Dedicated server: no client-side notifier to register.
        }
    }
}