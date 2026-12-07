package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.befdkyxdvwlsgqbwruu;
import net.minecraft.class_2743;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class HitWebMotionMixin {
   @Inject(
      method = {"method_11132"},
      at = {@At("TAIL")}
   )
   private void hitweb$receivedMotion(class_2743 packet, CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      if (mc.method_18854() && this == mc.method_1562()) {
         befdkyxdvwlsgqbwruu.bvvjsfohvxmiundfxqx(this, packet.method_11818());
      }
   }
}
