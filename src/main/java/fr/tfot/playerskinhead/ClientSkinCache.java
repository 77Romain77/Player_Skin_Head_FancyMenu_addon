package fr.tfot.playerskinhead;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraftforge.event.TickEvent;

/**
 * Shared by every head element. Only stores the texture identifier and Hat preference.
 * Both the client tick and GUI rendering run on the Minecraft client thread.
 */
final class ClientSkinCache {
    private static ResourceLocation skin = DefaultPlayerSkin.getDefaultSkin();
    private static boolean hatEnabled = true;

    private ClientSkinCache() {}

    static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        skin = player != null ? player.getSkinTextureLocation() : DefaultPlayerSkin.getDefaultSkin();
        hatEnabled = mc.options.isModelPartEnabled(PlayerModelPart.HAT);
    }

    static ResourceLocation getSkin() {
        return skin;
    }

    static boolean isHatEnabled() {
        return hatEnabled;
    }
}
