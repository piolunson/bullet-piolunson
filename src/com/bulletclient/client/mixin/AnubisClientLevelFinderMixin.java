package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.bridge.bkctflqpmnptkckehdv;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class AnubisClientLevelFinderMixin {
   @Inject(
      method = {"method_53875(Lnet/minecraft/class_1297;)V"},
      at = {@At("HEAD")}
   )
   private void bclient$anubisEntityAdded(class_1297 entity, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, entity);
   }

   @Inject(
      method = {"method_8413(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;I)V"},
      at = {@At("HEAD")}
   )
   private void bclient$anubisBlockUpdated(class_2338 pos, class_2680 oldState, class_2680 newState, int flags, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, pos, oldState, newState);
   }
}
