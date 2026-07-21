package me.imbanana.furigana.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import me.imbanana.furigana.util.ICustomInstance;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BakedSheetGlyph.class)
public abstract class BakedSheetGlyphMixin {

    @WrapOperation(
            method = "renderChar",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph;render(ZFFFLorg/joml/Matrix4fc;Lcom/mojang/blaze3d/vertex/VertexConsumer;IZI)V"
            )
    )
    private void scaleText(BakedSheetGlyph instance, boolean italic, float x, float y, float z, Matrix4fc pose, VertexConsumer builder, int color, boolean bold, int packedLightCoords, Operation<Void> original, @Local(argsOnly = true, ordinal = 0) BakedSheetGlyph.GlyphInstance glyphInstance) {

        ICustomInstance iCustomInstance = (ICustomInstance) (Object) glyphInstance;
        float scale = iCustomInstance.getFontScale();
        float spaceBetween = iCustomInstance.getSpaceBetween();

        original.call(instance, italic, x / scale + spaceBetween / scale, y / scale, z, new Matrix4f(pose).scale(scale, scale, 1f), builder, color, bold, packedLightCoords);
    }

    @WrapOperation(
            method = "buildEffect",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4fc;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
            )
    )
    private VertexConsumer scaleText(VertexConsumer instance, Matrix4fc pose, float x, float y, float z, Operation<VertexConsumer> original, @Local(argsOnly = true, ordinal = 0) BakedSheetGlyph.EffectInstance effectInstance) {
        ICustomInstance iCustomInstance = (ICustomInstance) (Object) effectInstance;
        float scale = iCustomInstance.getFontScale();
        float spaceBetween = iCustomInstance.getSpaceBetween();

//        original.call(instance, italic, x / scale + spaceBetween / scale, y / scale, z, new Matrix4f(pose).scale(scale, scale, 1f), builder, color, bold, packedLightCoords);
//        return original.call(instance, new Matrix4f(pose).scale(scale, scale, 1f), x / scale + spaceBetween, y / scale, z);
        return original.call(instance, new Matrix4f(pose).scale(scale, scale, 1f), (x + spaceBetween) / scale, y - 9 * scale, z);
    }
}
