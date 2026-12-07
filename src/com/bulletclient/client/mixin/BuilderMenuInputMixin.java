package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjjgvjuycdfylyejgkz;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class BuilderMenuInputMixin {
   @Inject(
      method = {"method_2906"},
      at = {@At("HEAD")}
   )
   private void bullet$builderExternalClick(int menu, int slot, int button, class_1713 input, class_1657 player, CallbackInfo ci) {
      if (!bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         bjjgvjuycdfylyejgkz.becvrsyrjjifqodwoha();
      }
   }

   @Inject(
      method = {"method_54634"},
      at = {@At("HEAD")}
   )
   private void bullet$builderExternalCrafter(int slot, int menu, boolean enabled, CallbackInfo ci) {
      if (!bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         bjjgvjuycdfylyejgkz.becvrsyrjjifqodwoha();
      }
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void bullet$builderExternalBlockUse(CallbackInfoReturnable<class_1269> cir) {
      if (!bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         bjjgvjuycdfylyejgkz.byfceqoildjgtrmqfmy();
      }
   }

   @Inject(
      method = {"method_2905"},
      at = {@At("HEAD")}
   )
   private void bullet$builderExternalEntityUse(CallbackInfoReturnable<class_1269> cir) {
      if (!bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         bjjgvjuycdfylyejgkz.byfceqoildjgtrmqfmy();
      }
   }

   @Inject(
      method = {"method_2917"},
      at = {@At("HEAD")}
   )
   private void bullet$builderExternalEntityAtUse(CallbackInfoReturnable<class_1269> cir) {
      if (!bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         bjjgvjuycdfylyejgkz.byfceqoildjgtrmqfmy();
      }
   }
}
