package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.util.bhapaoucoksdlnuxexu;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_1675.class})
public class ProjectileUtilHitboxesMixin {
   @WrapOperation(
      method = {"method_18075(Lnet/minecraft/class_1297;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_238;Ljava/util/function/Predicate;D)Lnet/minecraft/class_3966;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5829()Lnet/minecraft/class_238;"
      )},
      require = 1,
      expect = 1,
      allow = 1
   )
   private static class_238 bullet$ordinarySelectionBox(class_1297 target, Operation<class_238> original) {
      return bullet$selectionBox(target, (class_238)original.call(new Object[]{target}));
   }

   @WrapOperation(
      method = {"method_75215(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_238;Ljava/util/function/Predicate;FLnet/minecraft/class_3959$class_3960;Z)Ljava/util/Collection;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1297;method_5829()Lnet/minecraft/class_238;"
      )},
      require = 2,
      expect = 2,
      allow = 2
   )
   private static class_238 bullet$componentSelectionBox(class_1297 target, Operation<class_238> original) {
      return bullet$selectionBox(target, (class_238)original.call(new Object[]{target}));
   }

   private static class_238 bullet$selectionBox(class_1297 target, class_238 original) {
      if (!bhapaoucoksdlnuxexu.bzczwtgioeqvyxrgpkr()) {
         return original;
      } else {
         class_238 selected = batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(target, original);
         if (selected != original) {
            bhapaoucoksdlnuxexu.bcbqlqxprgilaoyqcgq(target);
         }

         return selected;
      }
   }
}
