package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bqkqvgrdkneczhplnqo;
import com.bulletclient.client.util.bwfofvpjxbqqmpugjvy;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_636.class},
   priority = 1500
)
public abstract class CrystalNativeClickMixin {
   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"
      )},
      cancellable = true
   )
   private void bullet$crystalNativeAttack(class_1657 player, class_1297 target, CallbackInfo ci) {
      if (!bqkqvgrdkneczhplnqo.bvvjsfohvxmiundfxqx(player, target)) {
         ci.cancel();
      }
   }

   @WrapMethod(
      method = {"method_2896(Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;"}
   )
   private class_1269 bullet$crystalNativeBlockUse(class_746 player, class_1268 hand, class_3965 hit, Operation<class_1269> original) {
      bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv decision = bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(player, hand, hit);
      if (decision == null) {
         return (class_1269)original.call(new Object[]{player, hand, hit});
      } else if (decision == bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.SKIP_HAND) {
         return class_1269.field_5811;
      } else if (decision == bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.DENY) {
         return class_1269.field_5814;
      } else {
         class_1269 result = (class_1269)original.call(new Object[]{player, hand, hit});
         bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr(result);
         return (class_1269)(result.method_23665() ? result : class_1269.field_5814);
      }
   }

   @WrapMethod(
      method = {"method_2919(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"}
   )
   private class_1269 bullet$crystalNativeAirUse(class_1657 player, class_1268 hand, Operation<class_1269> original) {
      return (class_1269)(bqkqvgrdkneczhplnqo.baoowhteskuatyxixkp() ? class_1269.field_5811 : (class_1269)original.call(new Object[]{player, hand}));
   }
}
