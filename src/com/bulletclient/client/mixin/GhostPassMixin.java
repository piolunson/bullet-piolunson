package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.bulletclient.client.util.bxjghkznnnepmfnhrcp;
import net.minecraft.class_10042;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public class GhostPassMixin {
   @Inject(
      method = {"method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      at = {@At("TAIL")}
   )
   private void bullet$ghostPass(class_10042 state, class_4587 poseStack, class_11659 collector, class_12075 camera, CallbackInfo ci) {
      if (!bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr()) {
         bobizisocmaoizclpec tagged = (bobizisocmaoizclpec)state;
         int core = tagged.bullet$getGhostColor();
         int rim = tagged.bullet$getRimColor();
         int halo = tagged.bullet$getHaloColor();
         int haloLayers = tagged.bullet$getHaloLayers();
         if (core != 0 || rim != 0 || halo != 0 && haloLayers > 0) {
            boolean solidRim = tagged.bullet$isRimSolid();
            float rimScale = tagged.bullet$getRimScale();
            boolean solidFill = tagged.bullet$isGhostSolid();
            boolean occludedPass = tagged.bullet$isGhostStamp();
            if (core != 0) {
               this.bullet$submitGhost(state, poseStack, collector, camera, core, false, solidFill, false, 1.012F);
               if (occludedPass) {
                  int dim = bullet$scaleAlpha(core, tagged.bullet$getGhostOccluded());
                  if (dim != 0) {
                     this.bullet$submitGhost(state, poseStack, collector, camera, dim, false, solidFill, true, 1.012F);
                  }
               }
            }

            if (rim != 0 && !solidRim) {
               this.bullet$submitGhost(state, poseStack, collector, camera, rim, true, false, false, rimScale);
            }

            if (halo != 0 && haloLayers > 0) {
               this.bullet$submitHalo(state, poseStack, collector, camera, halo, haloLayers, tagged.bullet$getHaloScale());
            }

            if (rim != 0 && solidRim) {
               this.bullet$submitGhost(state, poseStack, collector, camera, rim, true, true, false, rimScale);
            }
         }
      }
   }

   @Unique
   private void bullet$submitHalo(class_10042 state, class_4587 poseStack, class_11659 collector, class_12075 camera, int argb, int layers, float outerScale) {
      float reach = outerScale - 1.0F;

      for (int i = layers - 1; i >= 0; i--) {
         float w = 1.0F - (float)i / layers;
         float scale = 1.0F + reach * (i + 1) / layers;
         int tint = bullet$scaleAlpha(bullet$towardsWhite(argb, 0.3F * w), w * w);
         if (tint != 0) {
            this.bullet$submitGhost(state, poseStack, collector, camera, tint, true, false, false, scale);
         }
      }
   }

   @Unique
   private static int bullet$scaleAlpha(int argb, float factor) {
      int a = Math.round((argb >>> 24 & 0xFF) * factor);
      return a <= 1 ? 0 : Math.min(a, 255) << 24 | argb & 16777215;
   }

   @Unique
   private static int bullet$towardsWhite(int argb, float t) {
      int r = argb >> 16 & 0xFF;
      int g = argb >> 8 & 0xFF;
      int b = argb & 0xFF;
      r = Math.round(r + (255 - r) * t);
      g = Math.round(g + (255 - g) * t);
      b = Math.round(b + (255 - b) * t);
      return argb & 0xFF000000 | r << 16 | g << 8 | b;
   }

   @Unique
   private void bullet$submitGhost(
      class_10042 state, class_4587 poseStack, class_11659 collector, class_12075 camera, int argb, boolean rim, boolean solid, boolean stamp, float scale
   ) {
      bxjghkznnnepmfnhrcp.bkctflqpmnptkckehdv(argb, rim, solid, stamp);
      poseStack.method_22903();

      try {
         float mid = state.field_53330 * 0.5F;
         poseStack.method_46416(0.0F, mid, 0.0F);
         if (rim) {
            poseStack.method_22907(class_7833.field_40716.rotationDegrees(-state.field_53446));
            poseStack.method_22905(-scale, scale, scale);
            poseStack.method_22907(class_7833.field_40716.rotationDegrees(state.field_53446));
         } else {
            poseStack.method_22905(scale, scale, scale);
         }

         poseStack.method_46416(0.0F, -mid, 0.0F);
         ((class_922)this).method_4054(state, poseStack, collector, camera);
      } finally {
         poseStack.method_22909();
         bxjghkznnnepmfnhrcp.bgouqhcggbvykbsyhaa();
      }
   }

   @Inject(
      method = {"method_62483(Lnet/minecraft/class_10042;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$noLayersOnGhost(class_10042 state, CallbackInfoReturnable<Boolean> cir) {
      if (bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr()) {
         cir.setReturnValue(false);
      }
   }
}
