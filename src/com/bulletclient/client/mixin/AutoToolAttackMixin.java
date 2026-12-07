package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bfxqezogxjgsojjjzvw;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class AutoToolAttackMixin {
   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void bullet$autoToolWeapon(CallbackInfoReturnable<Boolean> callback) {
      bfxqezogxjgsojjjzvw.bhylbnkjcnijistflnl();
   }
}
