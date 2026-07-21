package me.imbanana.furigana.mixin;

import me.imbanana.furigana.util.ICustomInstance;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BakedSheetGlyph.EffectInstance.class)
public abstract class EffectInstanceMixin implements ICustomInstance {
    @Unique
    private float fontScale = 1f;

    @Unique
    private float spaceBetween = 0f;

    @Override
    public float getFontScale() {
        return this.fontScale;
    }

    @Override
    public void setFontScale(float scale) {
        this.fontScale = scale;
    }

    @Override
    public float getSpaceBetween() {
        return spaceBetween;
    }

    @Override
    public void setSpaceBetween(float spaceBetween) {
        this.spaceBetween = spaceBetween;
    }
}
