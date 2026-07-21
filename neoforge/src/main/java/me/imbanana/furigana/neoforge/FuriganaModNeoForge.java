package me.imbanana.furigana.neoforge;

import me.imbanana.furigana.FuriganaMod;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = FuriganaMod.MOD_ID, dist = Dist.CLIENT)
public final class FuriganaModNeoForge {
    public FuriganaModNeoForge(IEventBus bus) {
        // Run our common setup.
        FuriganaMod.init();

        NeoForge.EVENT_BUS.addListener(this::onClientTick);
    }

    private void onClientTick(ClientTickEvent.Post event) {
        FuriganaMod.onClientTick(Minecraft.getInstance());
    }
}
