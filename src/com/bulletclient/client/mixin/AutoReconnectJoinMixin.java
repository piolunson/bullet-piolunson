package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bxhalziuoxdqhqptgba;
import net.minecraft.class_2678;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class AutoReconnectJoinMixin {
   @Inject(
      method = {"method_11120"},
      at = {@At("TAIL")}
   )
   private void bullet$autoReconnectSuccessfulJoin(class_2678 packet, CallbackInfo ci) {
      bxhalziuoxdqhqptgba.bfxqezogxjgsojjjzvw((class_634)this);
   }
}
