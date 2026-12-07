package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.util.bhapaoucoksdlnuxexu;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public class MinecraftHitboxesPickMixin {
   @WrapOperation(
      method = {"method_3190(F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_76762(FLnet/minecraft/class_1297;)Lnet/minecraft/class_239;"
      )},
      require = 1,
      expect = 1,
      allow = 1
   )
   private class_239 bullet$scopedHitboxPick(class_746 player, float partialTicks, class_1297 camera, Operation<class_239> original) {
      class_310 client = class_310.method_1551();
      bhapaoucoksdlnuxexu.bmbuiwatpyugcusuodv();

      class_239 var12;
      try (bhapaoucoksdlnuxexu scope = bhapaoucoksdlnuxexu.bgrqgbkhmrpwblhebmo()) {
         class_239 result = (class_239)original.call(new Object[]{player, partialTicks, camera});
         class_1297 target = result instanceof class_3966 entityHit ? entityHit.method_17782() : null;
         bhapaoucoksdlnuxexu.bkctflqpmnptkckehdv(player, client.field_1687, camera, target, target != null && scope.bwhkeubfxxvlrrnioru(target));
         batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(player, camera, target, target != null && scope.bwhkeubfxxvlrrnioru(target));
         var12 = result;
      }

      return var12;
   }
}
