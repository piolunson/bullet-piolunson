package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.brjmflnnuwtobramjjj;
import java.util.List;
import net.minecraft.class_10889;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_778;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_778.class})
public abstract class ModelBlockRendererMixin {
   @Unique
   private static final ThreadLocal<Integer> BULLET_XRAY_ALPHA = ThreadLocal.withInitial(() -> -1);

   @Inject(
      method = {"method_3374"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$xrayTesselate(
      class_1920 level,
      List<class_10889> parts,
      class_2680 state,
      class_2338 pos,
      class_4587 poses,
      class_4588 output,
      boolean checkSides,
      int overlay,
      CallbackInfo ci
   ) {
      BULLET_XRAY_ALPHA.set(-1);
      brjmflnnuwtobramjjj xray = brjmflnnuwtobramjjj.bveqewouumgwhktgftm();
      if (xray != null && xray.blnkycjhotsdbmeggss() && !xray.bvgzgwrclrwtmyyzdmz(state.method_26204())) {
         int opacity = xray.bajhojjupvjvtwzyjgk();
         if (opacity <= 0) {
            ci.cancel();
         } else {
            BULLET_XRAY_ALPHA.set(opacity);
         }
      }
   }

   @Inject(
      method = {"method_3374"},
      at = {@At("RETURN")}
   )
   private void bullet$releaseXrayAlpha(CallbackInfo ci) {
      BULLET_XRAY_ALPHA.remove();
   }

   @ModifyArg(
      method = {"method_23073"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4588;method_22920(Lnet/minecraft/class_4587$class_4665;Lnet/minecraft/class_777;[FFFFF[II)V"
      ),
      index = 6
   )
   private float bullet$xrayAlpha(float vanilla) {
      int alpha = (Integer)BULLET_XRAY_ALPHA.get();
      return alpha < 0 ? vanilla : vanilla * alpha / 255.0F;
   }

   @Inject(
      method = {"method_68826"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void bullet$xrayShouldRenderFace(
      class_1920 level, class_2680 state, boolean checkSides, class_2350 direction, class_2338 neighborPos, CallbackInfoReturnable<Boolean> cir
   ) {
      if (!(Boolean)cir.getReturnValue()) {
         brjmflnnuwtobramjjj xray = brjmflnnuwtobramjjj.bveqewouumgwhktgftm();
         if (xray != null && xray.blnkycjhotsdbmeggss() && (xray.bvgzgwrclrwtmyyzdmz(state.method_26204()) || xray.bajhojjupvjvtwzyjgk() > 0)) {
            cir.setReturnValue(true);
         }
      }
   }
}
