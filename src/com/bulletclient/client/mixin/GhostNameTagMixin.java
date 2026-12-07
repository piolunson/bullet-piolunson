package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bxjghkznnnepmfnhrcp;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_897.class})
public class GhostNameTagMixin {
   @Inject(
      method = {"method_3936(Lnet/minecraft/class_10017;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$skipDecorationsOnGhost(class_10017 state, class_4587 poseStack, class_11659 collector, class_12075 camera, CallbackInfo ci) {
      if (bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr()) {
         ci.cancel();
      }
   }
}
