package me.imbanana.furigana;

import me.imbanana.furigana.util.IStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FuriganaMod {
    public static final String MOD_ID = "furigana";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {

    }

    public static void onClientTick(Minecraft minecraft) {
        if (minecraft.player != null) {
            minecraft.player.sendOverlayMessage(Component.literal("菊").withStyle(style -> ((IStyle) (Object) style).withFurigana(Component.literal("きく"))));
        }
    }
}
