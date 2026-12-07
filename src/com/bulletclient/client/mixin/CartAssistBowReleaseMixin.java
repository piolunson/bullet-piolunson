package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bqvfnbleutdmpguxhqn;
import net.minecraft.class_1309;
import net.minecraft.class_1753;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1753.class})
public abstract class CartAssistBowReleaseMixin {
   @Inject(
      method = {"method_7840(Lnet/minecraft/class_1799;Lnet/minecraft/class_1937;Lnet/minecraft/class_1309;I)Z"},
      at = {@At("HEAD")},
      require = 1
   )
   private void bullet$observeCartAssistBowRelease(
      class_1799 stack, class_1937 world, class_1309 actor, int remainingUseTicks, CallbackInfoReturnable<Boolean> callback
   ) {
      bqvfnbleutdmpguxhqn owner = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
      if (owner != null) {
         owner.bkctflqpmnptkckehdv(stack, world, actor, remainingUseTicks);
      }
   }
}
