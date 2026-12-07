package com.bulletclient.client.mixin;

import com.bulletclient.client.util.sky.bssjifcbliuubueddkh;
import net.minecraft.class_1297;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public class ReferenceEntityLightMixin {
   @Inject(
      method = {"method_23839"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bullet$caveLight(class_1297 entity, float partialTick, CallbackInfoReturnable<Integer> cir) {
      cir.setReturnValue(bssjifcbliuubueddkh.benumylyzzmtucdkghr(entity.method_24515(), cir.getReturnValueI()));
   }
}
