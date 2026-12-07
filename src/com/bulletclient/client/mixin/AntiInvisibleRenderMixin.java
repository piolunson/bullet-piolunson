package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bfxqezogxjgsojjjzvw;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_922.class})
public abstract class AntiInvisibleRenderMixin {
   @Inject(
      method = {"method_62355(Lnet/minecraft/class_1309;Lnet/minecraft/class_10042;F)V"},
      at = {@At("TAIL")}
   )
   private void bullet$revealModel(class_1309 entity, class_10042 state, float tickDelta, CallbackInfo info) {
      if (state.field_53333 && bfxqezogxjgsojjjzvw.bfpuhhiitgqiidvfpgt() != 0) {
         state.field_53461 = false;
      }
   }

   @ModifyExpressionValue(
      method = {"method_4054"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=654311423"}
      )}
   )
   private int bullet$invisibleModelOpacity(int vanilla) {
      int alpha = bfxqezogxjgsojjjzvw.bfpuhhiitgqiidvfpgt();
      return alpha == 0 ? vanilla : alpha << 24 | 16777215;
   }
}
