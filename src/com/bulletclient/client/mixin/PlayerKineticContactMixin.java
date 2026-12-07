package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1657.class})
public abstract class PlayerKineticContactMixin {
   @Inject(
      method = {"method_75123"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_64420(Lnet/minecraft/class_1282;F)Z"
      )}
   )
   private void bullet$observeKineticContact(
      class_1304 slot, class_1297 target, float damage, boolean dealsDamage, boolean dealsKnockback, boolean dismounts, CallbackInfoReturnable<Boolean> cir
   ) {
      bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(this, target, slot, damage, dealsDamage, true);
   }
}
