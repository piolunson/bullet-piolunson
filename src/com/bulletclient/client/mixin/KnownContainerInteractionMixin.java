package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bytteyvhngibwugnnoe;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class KnownContainerInteractionMixin {
   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void bullet$rememberNormalContainerUse(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> callback) {
      bytteyvhngibwugnnoe.benumylyzzmtucdkghr(player, hand, hit);
   }

   @Inject(
      method = {"method_2919", "method_2905"},
      at = {@At("HEAD")}
   )
   private void bullet$discardUnrelatedUse(CallbackInfoReturnable<class_1269> callback) {
      bytteyvhngibwugnnoe.bvihasdfavzrquznzvy();
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")}
   )
   private void bullet$discardAttack(CallbackInfo callback) {
      bytteyvhngibwugnnoe.bvihasdfavzrquznzvy();
   }
}
