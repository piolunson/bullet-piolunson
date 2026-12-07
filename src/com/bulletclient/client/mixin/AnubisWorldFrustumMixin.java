package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.bridge.bvvjsfohvxmiundfxqx;
import net.minecraft.class_4184;
import net.minecraft.class_4604;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public abstract class AnubisWorldFrustumMixin {
   @Inject(
      method = {"method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"},
      at = {@At("HEAD")}
   )
   private void bullet$anubisFrustum(class_4184 camera, class_4604 frustum, boolean spectator, CallbackInfo ci) {
      bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(this, frustum);
   }
}
