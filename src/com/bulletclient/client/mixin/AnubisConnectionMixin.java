package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.bridge.bkctflqpmnptkckehdv;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_2535.class},
   priority = 1050
)
public abstract class AnubisConnectionMixin {
   @Inject(
      method = {"method_10764(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void rankmc$anubisOutgoing(class_2596<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo ci) {
      if (bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(packet, this)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_10770(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/class_2596;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void rankmc$anubisIncoming(ChannelHandlerContext context, class_2596<?> packet, CallbackInfo ci) {
      if (bkctflqpmnptkckehdv.benumylyzzmtucdkghr(packet, this)) {
         ci.cancel();
      }
   }
}
