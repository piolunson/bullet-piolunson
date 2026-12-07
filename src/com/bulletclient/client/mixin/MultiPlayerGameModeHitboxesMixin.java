package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.batqmzqcbmuzfjtbnmu;
import com.bulletclient.client.util.bhapaoucoksdlnuxexu;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_636.class},
   priority = 2000
)
public class MultiPlayerGameModeHitboxesMixin {
   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      at = {@At("HEAD")},
      cancellable = true,
      order = 100,
      require = 1,
      expect = 1,
      allow = 1
   )
   private void bullet$nativeHitboxAttack(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (bullet$needsValidation(player, target) && bullet$nativePick(target, true) == null) {
         ci.cancel();
      }
   }

   @WrapMethod(
      method = {"method_2917(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;Lnet/minecraft/class_3966;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"},
      order = 1500,
      require = 1,
      expect = 1,
      allow = 1
   )
   private class_1269 bullet$nativeHitboxInteraction(class_1657 player, class_1297 target, class_3966 hit, class_1268 hand, Operation<class_1269> original) {
      if (!bullet$needsValidation(player, target)) {
         return (class_1269)original.call(new Object[]{player, target, hit, hand});
      } else if (hit != null && hit.method_17782() == target) {
         class_3966 nativeHit = bullet$nativePick(target, false);
         return (class_1269)(nativeHit == null ? class_1269.field_5811 : (class_1269)original.call(new Object[]{player, target, nativeHit, hand}));
      } else {
         return class_1269.field_5811;
      }
   }

   @Unique
   private static boolean bullet$needsValidation(class_1657 player, class_1297 target) {
      class_310 client = class_310.method_1551();
      if (player != null && player == client.field_1724 && target != null) {
         boolean cached = bhapaoucoksdlnuxexu.benumylyzzmtucdkghr(player, client.field_1687, client.method_1560(), target);
         return cached || batqmzqcbmuzfjtbnmu.bzasaihdbjxonxhsoky(target);
      } else {
         return false;
      }
   }

   @Unique
   private static class_3966 bullet$nativePick(class_1297 target, boolean attack) {
      class_310 client = class_310.method_1551();
      if (client.field_1724 != null && client.field_1687 != null && target.method_73183() == client.field_1687) {
         class_3966 var8;
         try (bhapaoucoksdlnuxexu ignored = bhapaoucoksdlnuxexu.bqzfakbbmxmobqdhbtk()) {
            var8 = (
                     attack
                        ? bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(client.field_1724, client.field_1724.method_6047())
                           .method_76733(client.field_1724, 1.0F, candidate -> !candidate.method_7325() && candidate.method_5863())
                        : client.field_1724.method_76762(1.0F, client.field_1724)
                  ) instanceof class_3966 hit
                  && hit.method_17782() == target
               ? hit
               : null;
         }

         return var8;
      } else {
         return null;
      }
   }
}
