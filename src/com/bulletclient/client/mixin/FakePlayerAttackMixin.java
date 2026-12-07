package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bgwhwihbukxgcmfkmlw;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_636.class},
   priority = 1100
)
public abstract class FakePlayerAttackMixin {
   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$practiceAttack(class_1657 player, class_1297 target, CallbackInfo info) {
      if (bgwhwihbukxgcmfkmlw.bxlraztmllphwtpnrkh(target)) {
         info.cancel();
      }
   }

   @Inject(
      method = {"method_2905"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$practiceInteract(class_1657 player, class_1297 target, class_1268 hand, CallbackInfoReturnable<class_1269> info) {
      if (bgwhwihbukxgcmfkmlw.bvadtgpruvqrxlsqmkd(target)) {
         info.setReturnValue(class_1269.field_5811);
      }
   }

   @Inject(
      method = {"method_2917"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$practiceInteractAt(class_1657 player, class_1297 target, class_3966 hit, class_1268 hand, CallbackInfoReturnable<class_1269> info) {
      if (bgwhwihbukxgcmfkmlw.bvadtgpruvqrxlsqmkd(target)) {
         info.setReturnValue(class_1269.field_5811);
      }
   }
}
