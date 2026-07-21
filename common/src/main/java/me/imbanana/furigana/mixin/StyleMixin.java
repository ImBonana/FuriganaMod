package me.imbanana.furigana.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import me.imbanana.furigana.util.IStyle;
import net.minecraft.network.chat.*;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Objects;

@Mixin(Style.class)
public abstract class StyleMixin implements IStyle {
    @Shadow
    private static <T> Style checkEmptyAfterChange(Style newStyle, @Nullable T previous, @Nullable T next) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    @Final
    private @Nullable TextColor color;
    @Shadow
    @Final
    private @Nullable Integer shadowColor;
    @Shadow
    @Final
    private @Nullable Boolean bold;
    @Shadow
    @Final
    private @Nullable Boolean italic;
    @Shadow
    @Final
    private @Nullable Boolean underlined;
    @Shadow
    @Final
    private @Nullable Boolean strikethrough;
    @Shadow
    @Final
    private @Nullable Boolean obfuscated;
    @Shadow
    @Final
    private @Nullable ClickEvent clickEvent;
    @Shadow
    @Final
    private @Nullable HoverEvent hoverEvent;
    @Shadow
    @Final
    private @Nullable String insertion;
    @Shadow
    @Final
    private @Nullable FontDescription font;

    @Unique
    private Component furigana = null;

    @Unique
    private Float spaceBetween = 0f;

    @Unique
    private Float scale = 1f;

    @Override
    public Style withFurigana(Component furigana) {
        return Objects.equals(this.furigana, furigana)
                ? (Style) (Object) this
                : checkEmptyAfterChange(
                    this.constructStyle(
                        this.color,
                        this.shadowColor,
                        this.bold,
                        this.italic,
                        this.underlined,
                        this.strikethrough,
                        this.obfuscated,
                        this.clickEvent,
                        this.hoverEvent,
                        this.insertion,
                        this.font,
                        furigana,
                        this.spaceBetween,
                        this.scale
                    ),
                    this.furigana,
                    furigana
                );
    }

    @Override
    public boolean hasFurigana() {
        return furigana != null;
    }

    @Override
    public Component getFurigana() {
        return this.furigana != null ? this.furigana : CommonComponents.EMPTY.copy();
    }

    @Override
    public Component getRawFurigana() {
        return this.furigana;
    }

    @Override
    public void setFurigana(Component furigana) {
        this.furigana = furigana;
    }

    @Override
    public Style withSpaceBetween(Float space) {
        return Objects.equals(this.spaceBetween, space)
                ? (Style) (Object) this
                : checkEmptyAfterChange(
                this.constructStyle(
                        this.color,
                        this.shadowColor,
                        this.bold,
                        this.italic,
                        this.underlined,
                        this.strikethrough,
                        this.obfuscated,
                        this.clickEvent,
                        this.hoverEvent,
                        this.insertion,
                        this.font,
                        this.furigana,
                        space,
                        this.scale
                ),
                this.spaceBetween,
                space
        );
    }

    @Override
    public void setSpaceBetween(Float space) {
        this.spaceBetween = space;
    }

    @Override
    public float getSpaceBetween() {
        return this.spaceBetween != null ? this.spaceBetween : 0f;
    }

    @Override
    public Float getRawSpaceBetween() {
        return this.spaceBetween;
    }

    @Override
    public Style withScale(Float scale) {
        return Objects.equals(this.scale, scale)
                ? (Style) (Object) this
                : checkEmptyAfterChange(
                this.constructStyle(
                        this.color,
                        this.shadowColor,
                        this.bold,
                        this.italic,
                        this.underlined,
                        this.strikethrough,
                        this.obfuscated,
                        this.clickEvent,
                        this.hoverEvent,
                        this.insertion,
                        this.font,
                        this.furigana,
                        this.spaceBetween,
                        scale
                ),
                this.scale,
                scale
        );
    }

    @Override
    public void setScale(Float scale) {
        this.scale = scale;
    }

    @Override
    public float getScale() {
        return this.scale != null ? this.scale : 1f;
    }

    @Override
    public Float getRawScale() {
        return this.scale;
    }

    @Unique
    private Style constructStyle(final @Nullable TextColor color,
                                 final @Nullable Integer shadowColor,
                                 final @Nullable Boolean bold,
                                 final @Nullable Boolean italic,
                                 final @Nullable Boolean underlined,
                                 final @Nullable Boolean strikethrough,
                                 final @Nullable Boolean obfuscated,
                                 final @Nullable ClickEvent clickEvent,
                                 final @Nullable HoverEvent hoverEvent,
                                 final @Nullable String insertion,
                                 final @Nullable FontDescription font,
                                 final @Nullable Component furigana,
                                 final @Nullable Float spaceBetween,
                                 final @Nullable Float scale) {
        Style style = StyleAccessor.construct(color, shadowColor, bold, italic, underlined, strikethrough, obfuscated, clickEvent, hoverEvent, insertion, font);

        IStyle iStyle = (IStyle) (Object) style;
        iStyle.setFurigana(furigana);
        iStyle.setSpaceBetween(spaceBetween);
        iStyle.setScale(scale);

        return style;
    }

    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void injectConstructor(TextColor color, Integer shadowColor, Boolean bold, Boolean italic, Boolean underlined, Boolean strikethrough, Boolean obfuscated, ClickEvent clickEvent, HoverEvent hoverEvent, String insertion, FontDescription font, CallbackInfo ci) {
        this.furigana = null;
        this.scale = null;
        this.spaceBetween = null;
    }

    @ModifyReturnValue(
            method = "equals",
            at = @At(value = "RETURN", ordinal = 1)
    )
    private boolean modifyEqual(boolean original, @Local(argsOnly = true) Object o) {
        if (!original) {
            return false;
        }

        IStyle iStyle = (IStyle) o;

        return Objects.equals(this.furigana, iStyle.getRawFurigana())
                && Objects.equals(this.spaceBetween, iStyle.getRawSpaceBetween())
                && Objects.equals(this.scale, iStyle.getRawScale());
    }

    @WrapOperation(
            method = "hashCode",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Objects;hash([Ljava/lang/Object;)I"
            )
    )
    private int modifyHash(Object[] values, Operation<Integer> original) {
        int newObjectCount = 3;

        Object[] newValues = new Object[values.length + newObjectCount];

        System.arraycopy(values, 0, newValues, newObjectCount, values.length);

        newValues[0] = this.furigana;
        newValues[1] = this.spaceBetween;
        newValues[2] = this.scale;

        return original.call((Object) newValues);
    }
}
