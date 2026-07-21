package me.imbanana.furigana.fabric;

import me.imbanana.furigana.FuriganaMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class FuriganaModFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.

        FuriganaMod.init();

        ClientTickEvents.END_CLIENT_TICK.register(FuriganaMod::onClientTick);
    }
}
