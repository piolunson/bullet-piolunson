package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bxhalziuoxdqhqptgba;
import net.minecraft.class_412;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_412.class})
public abstract class AutoReconnectConnectMixin {
   @Inject(
      method = {"method_36877"},
      at = {@At("HEAD")}
   )
   private static void bullet$autoReconnectManualSession(CallbackInfo ci) {
      bxhalziuoxdqhqptgba.bsxroeysevekjqispwy();
   }
}
