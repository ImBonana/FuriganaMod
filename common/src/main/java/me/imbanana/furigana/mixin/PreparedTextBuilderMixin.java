package me.imbanana.furigana.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import me.imbanana.furigana.util.ICustomInstance;
import me.imbanana.furigana.util.IStyle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.font.glyphs.BakedGlyph;
import net.minecraft.client.gui.font.glyphs.EffectGlyph;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.CommonColors;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(targets = "net/minecraft/client/gui/Font$PreparedTextBuilder")
public abstract class PreparedTextBuilderMixin implements Font.PreparedText, FormattedCharSink {
    @Shadow
    private float y;

    @Shadow
    private float x;
    @Unique
    private final FuriganaEffectBuilder furiganaEffectBuilder = new FuriganaEffectBuilder();

    @Inject(
            method = "accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Font$PreparedTextBuilder;markBackground(FFF)V",
                    shift = At.Shift.AFTER
            )
    )
    private void injectTextEffect(int position, Style style, BakedGlyph glyph, CallbackInfoReturnable<Boolean> cir, @Local(ordinal = 1) float effectX0, @Local TextRenderable.Styled instance, @Local(ordinal = 0) float advance) {
        IStyle iStyle = (IStyle) (Object) style;

        this.furiganaEffectBuilder.accept(position == 0 ? effectX0 + 1.0F : effectX0, this.y - 5, iStyle, advance);

        if (instance instanceof ICustomInstance glyphInstance) {
            glyphInstance.setFontScale(iStyle.getScale());
            glyphInstance.setSpaceBetween((iStyle.getSpaceBetween() - advance * (1 - iStyle.getScale())) * position);
        }
    }

    @WrapOperation(
            method = "accept(ILnet/minecraft/network/chat/Style;Lnet/minecraft/client/gui/font/glyphs/BakedGlyph;)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/font/glyphs/EffectGlyph;createEffect(FFFFFIIF)Lnet/minecraft/client/gui/font/TextRenderable;"
            )
    )
    private TextRenderable injectEffectStyle(EffectGlyph instance, float x0, float y0, float x1, float y1, float depth, int color, int shadowColor, float shadowOffset, Operation<TextRenderable> original, @Local(argsOnly = true) int position, @Local(argsOnly = true) Style style, @Local(ordinal = 0) float advance) {
        IStyle iStyle = (IStyle) (Object) style;

        TextRenderable textRenderable = original.call(instance, this.x, y0 - 5, this.x + advance * iStyle.getScale(), y1 - 5, depth, color, shadowColor, shadowOffset);

        if (textRenderable instanceof ICustomInstance glyphInstance) {
            glyphInstance.setFontScale(iStyle.getScale());
            glyphInstance.setSpaceBetween((iStyle.getSpaceBetween() - advance * (1 - iStyle.getScale())) * position);
        }

        return textRenderable;
    }

    @Inject(
            method = "visit",
            at = @At("TAIL")
    )
    private void injectVisit(Font.GlyphVisitor visitor, CallbackInfo ci) {
        this.furiganaEffectBuilder.getText().ifPresent(preparedText -> preparedText.visit(visitor));
    }

    private static class FuriganaEffectBuilder {
        private static final float SCALE = 0.5f;

        private float startX;
        private float endX;
        private float y;

        private boolean started;

        private Font.PreparedText text;

        protected void accept(float effectX, float effectY, IStyle style, float advance) {
            boolean hasEffect = style.hasFurigana();

            if (hasEffect) {

                if (!this.started) {
                    this.startX = effectX;
                    this.started = true;
                }

                this.y = effectY;
                this.text = this.createText(style, advance);
            }

            if (this.started) {
                this.endX = effectX + advance;

                if (!hasEffect) {
                    this.started = false;
                }
            }
        }

        private Font.PreparedText createText(IStyle style, float advance) {
            Font font = Minecraft.getInstance().font;

            MutableComponent mutableComponent = style.getFurigana().copy();

            float textWidth = endX - startX;
            float furiganaWidth = font.width(mutableComponent) * SCALE;
            float spaceLeft = textWidth - furiganaWidth;

            float length = mutableComponent.getString().length();
            //                                  space calc                  adding back the default char spacing
            float space = length > 1 ? Math.max((spaceLeft / (length - 1)) + advance * (1 - SCALE), 0f) : 0f;
            float xOffset = spaceLeft < 0 ? spaceLeft / 2f : 0f;

            FormattedCharSequence formattedCharSequence = mutableComponent.withStyle(
                    style1 ->
                            ((IStyle) (Object) (
                                    (IStyle) (Object) style1).withSpaceBetween(space)
                            ).withScale(SCALE)
            ).getVisualOrderText();

            return font.prepareText(formattedCharSequence, this.startX + xOffset + 2, this.y, CommonColors.WHITE, true, true, 0);
        }

        public Optional<Font.PreparedText> getText() {
            return text == null ? Optional.empty() : Optional.of(text);
        }
    }
}
