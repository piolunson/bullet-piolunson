package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.brjmflnnuwtobramjjj;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11515;
import net.minecraft.class_2680;
import net.minecraft.class_9810;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_9810.class})
public abstract class XraySectionCompilerMixin {
   @WrapOperation(
      method = {"method_60904"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4696;method_23679(Lnet/minecraft/class_2680;)Lnet/minecraft/class_11515;"
      )}
   )
   private class_11515 bullet$xrayLayer(class_2680 state, Operation<class_11515> original) {
      class_11515 nativeLayer = (class_11515)original.call(new Object[]{state});
      brjmflnnuwtobramjjj xray = brjmflnnuwtobramjjj.bveqewouumgwhktgftm();
      if (xray != null && xray.blnkycjhotsdbmeggss() && !xray.bvgzgwrclrwtmyyzdmz(state.method_26204())) {
         int opacity = xray.bajhojjupvjvtwzyjgk();
         return opacity > 0 && opacity < 255 ? class_11515.field_60926 : nativeLayer;
      } else {
         return nativeLayer;
      }
   }

   @WrapOperation(
      method = {"method_60904"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2680;method_26216()Z"
      )}
   )
   private boolean bullet$xraySectionVisibility(class_2680 state, Operation<Boolean> original) {
      brjmflnnuwtobramjjj xray = brjmflnnuwtobramjjj.bveqewouumgwhktgftm();
      return (xray == null || !xray.blnkycjhotsdbmeggss()) && (Boolean)original.call(new Object[]{state});
   }
}
