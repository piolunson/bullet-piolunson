package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bimobfjadcpavqmkrgb;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1657.class})
public class PlayerEntityMixin {
   @Inject(
      method = {"method_75122(Lnet/minecraft/class_1297;FLnet/minecraft/class_243;)V"},
      at = {@At("HEAD")},
      require = 1
   )
   private void bullet$rememberNativeSprint(class_1297 target, float knockbackAmount, class_243 hurtDir, CallbackInfo ci) {
      bimobfjadcpavqmkrgb keepSprint = bimobfjadcpavqmkrgb.blbcgyapiuyhvtglila();
      if (keepSprint != null && keepSprint.blnkycjhotsdbmeggss()) {
         keepSprint.bduerghvnfxovuowvek(this);
      }
   }

   @Inject(
      method = {"method_75122(Lnet/minecraft/class_1297;FLnet/minecraft/class_243;)V"},
      at = {@At("RETURN")},
      require = 1
   )
   private void bullet$noteNativeSprintStop(class_1297 target, float knockbackAmount, class_243 hurtDir, CallbackInfo ci) {
      bimobfjadcpavqmkrgb keepSprint = bimobfjadcpavqmkrgb.blbcgyapiuyhvtglila();
      if (keepSprint != null && keepSprint.blnkycjhotsdbmeggss()) {
         keepSprint.barmyywqevseuzkmjfd(this);
      }
   }
}
