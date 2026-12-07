package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bqvdvpmbaqjnapcphxm;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public abstract class GameRendererNoHurtCamMixin {
   @ModifyExpressionValue(
      method = {"method_3198"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3532;method_15374(D)F"
      )},
      require = 1,
      expect = 1
   )
   private float bullet$reduceHurtTilt(float original) {
      return bqvdvpmbaqjnapcphxm.bhvdvppnlbjgaonttre(original);
   }
}
