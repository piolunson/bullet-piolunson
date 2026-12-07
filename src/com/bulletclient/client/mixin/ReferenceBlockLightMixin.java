package com.bulletclient.client.mixin;

import com.bulletclient.client.util.sky.bssjifcbliuubueddkh;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_761;
import net.minecraft.class_761.class_10948;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_761.class})
public class ReferenceBlockLightMixin {
   @Inject(
      method = {"method_23793(Lnet/minecraft/class_761$class_10948;Lnet/minecraft/class_1920;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;)I"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void bullet$caveLight(class_10948 brightness, class_1920 world, class_2680 state, class_2338 pos, CallbackInfoReturnable<Integer> cir) {
      cir.setReturnValue(bssjifcbliuubueddkh.benumylyzzmtucdkghr(pos, cir.getReturnValueI()));
   }
}
