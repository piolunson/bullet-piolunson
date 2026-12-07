package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.befdkyxdvwlsgqbwruu;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2596;
import net.minecraft.class_634;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_636.class})
public abstract class HitWebAttackMixin {
   @WrapOperation(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"
      )}
   )
   private void hitweb$nativeAttack(
      class_634 handler, class_2596<?> packet, Operation<Void> original, @Local(argsOnly = true) class_1657 actor, @Local(argsOnly = true) class_1297 target
   ) {
      befdkyxdvwlsgqbwruu module = befdkyxdvwlsgqbwruu.bskxqpzieiaitnjkjgn();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv ticket = module != null && module.blnkycjhotsdbmeggss() ? bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg() : null;
      original.call(new Object[]{handler, packet});
      if (ticket != null && bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(ticket)) {
         befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(handler, actor, target);
      }
   }
}
