package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.bridge.bkctflqpmnptkckehdv;
import net.minecraft.class_11406;
import net.minecraft.class_11407;
import net.minecraft.class_2661;
import net.minecraft.class_8673;
import net.minecraft.class_9151;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_8673.class})
public abstract class AnubisClientCommonPacketListenerMixin {
   @Inject(
      method = {"method_71666(Lnet/minecraft/class_11407;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundShowDialogPacket(class_11407 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_71665(Lnet/minecraft/class_11406;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundClearDialogPacket(class_11406 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_56150(Lnet/minecraft/class_9151;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundTransferPacket(class_9151 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }

   @Inject(
      method = {"method_52781(Lnet/minecraft/class_2661;)V"},
      at = {@At("TAIL")}
   )
   private void rankmc$afterClientboundDisconnectPacket(class_2661 packet, CallbackInfo ci) {
      bkctflqpmnptkckehdv.bvvjsfohvxmiundfxqx(packet, this);
   }
}
