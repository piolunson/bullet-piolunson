package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class MinecraftSpearUseMixin {
   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$holdUseDuringSpearFollowthrough(CallbackInfo ci) {
      if (bvgzgwrclrwtmyyzdmz.bcbpcrdkufjlpgyyclp()) {
         ci.cancel();
      }
   }
}
