package fr.tfot.playerskinhead;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(PlayerSkinHeadMod.ID)
public final class PlayerSkinHeadMod {
    public static final String ID = "playerskinhead";

    public PlayerSkinHeadMod() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            FMLJavaModLoadingContext.get().getModEventBus().addListener(ClientRegistration::setup);
        }
    }

    private static final class ClientRegistration {
        private static void setup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                de.keksuccino.fancymenu.customization.element.ElementRegistry.register(new PlayerHeadBuilder());
                MinecraftForge.EVENT_BUS.addListener(ClientSkinCache::onClientTick);
            });
        }
    }
}
