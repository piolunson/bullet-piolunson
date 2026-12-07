package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bvhjllzgioxfpsmuskk;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.System.Logger.Level;
import java.util.Locale;
import net.minecraft.class_1041;
import net.minecraft.class_11231;
import net.minecraft.class_11243;
import net.minecraft.class_11767;
import net.minecraft.class_276;
import net.minecraft.class_310;
import org.joml.Matrix3x2fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11243.class})
public abstract class ReferenceGlyphSamplingMixin {
   @Shadow
   public abstract class_11767 comp_4637();

   @Shadow
   public abstract Matrix3x2fc comp_4077();

   @Inject(
      method = {"comp_4056"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$smoothReferenceGlyph(CallbackInfoReturnable<class_11231> ci) {
      GpuTextureView view = this.comp_4637().comp_4629();
      if (bvhjllzgioxfpsmuskk.baujssbvnzajnkdgfwt(view)) {
         ci.setReturnValue(class_11231.method_70902(view, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)));
         if (bvhjllzgioxfpsmuskk.bpmttenayiymwfiiwol()) {
            class_310 client = class_310.method_1551();
            class_1041 window = client.method_22683();
            class_276 target = client.method_1522();
            double density = Math.hypot(this.comp_4077().m00(), this.comp_4077().m01()) * window.method_4495();
            System.getLogger("Bullet")
               .log(
                  Level.INFO,
                  String.format(
                     Locale.ROOT,
                     "[HUD Sampling] LINEAR active; atlas=%s; density=%.2f; window=%dx%d; target=%dx%d; guiScale=%d",
                     bvhjllzgioxfpsmuskk.bdibcdiylgblhqvgqrd(view),
                     density,
                     window.method_4489(),
                     window.method_4506(),
                     target.field_1482,
                     target.field_1481,
                     window.method_4495()
                  )
               );
         }
      }
   }
}
