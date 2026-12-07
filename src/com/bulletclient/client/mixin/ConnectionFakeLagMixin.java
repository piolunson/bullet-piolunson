package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_2535.class})
public class ConnectionFakeLagMixin {
   @Inject(
      method = {"method_10764(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = {@At("TAIL")}
   )
   private void bullet$acceptOffhandTransport(class_2596<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo ci) {
      bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr((class_2535)this, packet);
   }

   @Inject(
      method = {"method_10764(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$fakeLag(class_2596<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo ci) {
      if (bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv((class_2535)this, packet, listener, flush)) {
         bbcajhubpjjjivgrnqs.bvvjsfohvxmiundfxqx((class_2535)this, packet);
         ci.cancel();
      } else {
         bdouxrpiozhfqfxdiem.bqvfnbleutdmpguxhqn((class_2535)this, packet);
         bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm((class_2535)this, packet);
      }
   }
}
