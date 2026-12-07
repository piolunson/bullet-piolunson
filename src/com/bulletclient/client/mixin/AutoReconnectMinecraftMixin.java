package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bxhalziuoxdqhqptgba;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class AutoReconnectMinecraftMixin {
   @Inject(
      method = {"method_1574"},
      at = {@At("HEAD")}
   )
   private void bullet$autoReconnectTick(CallbackInfo ci) {
      bxhalziuoxdqhqptgba.tick();
   }

   @Inject(
      method = {"method_1507"},
      at = {@At("HEAD")}
   )
   private void bullet$autoReconnectNavigation(class_437 next, CallbackInfo ci) {
      bxhalziuoxdqhqptgba.bjbuqboszjjecjhwvtr(next);
   }

   @Inject(
      method = {"method_76795(Lnet/minecraft/class_437;Z)V", "method_18096(Lnet/minecraft/class_437;ZZ)V"},
      at = {@At("HEAD")}
   )
   private void bullet$autoReconnectIntent(CallbackInfo ci) {
      bxhalziuoxdqhqptgba.bzgufiybidzwfpeknbq();
   }
}
