package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.donutsmp.bjbuqboszjjecjhwvtr;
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
   priority = 1100
)
public abstract class PacketLogConnectionMixin {
   @Inject(
      method = {"method_10764(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = {@At("HEAD")}
   )
   private void bullet$packetLogOutgoing(class_2596<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo callback) {
      bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv((class_2535)this, packet, false);
   }

   @Inject(
      method = {"method_10770(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/class_2596;)V"},
      at = {@At("HEAD")}
   )
   private void bullet$packetLogIncoming(ChannelHandlerContext context, class_2596<?> packet, CallbackInfo callback) {
      bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv((class_2535)this, packet, true);
   }
}
