package me.imbanana.furigana.mixin;

import net.minecraft.network.chat.*;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Style.class)
public interface StyleAccessor {
    @Invoker("<init>")
    static Style construct(final @Nullable TextColor color,
                           final @Nullable Integer shadowColor,
                           final @Nullable Boolean bold,
                           final @Nullable Boolean italic,
                           final @Nullable Boolean underlined,
                           final @Nullable Boolean strikethrough,
                           final @Nullable Boolean obfuscated,
                           final @Nullable ClickEvent clickEvent,
                           final @Nullable HoverEvent hoverEvent,
                           final @Nullable String insertion,
                           final @Nullable FontDescription font) {
        return null;
    }
}
