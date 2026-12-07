package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bcowusaehrwlnnsyvyr;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_638.class})
public abstract class BaseFinderBlockUpdateMixin {
   @Unique
   private class_2680 bullet$previousBaseState;

   @Inject(
      method = {"method_30092(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;II)Z"},
      at = {@At("RETURN")}
   )
   private void bullet$receivedPredictedBaseBlock(class_2338 position, class_2680 state, int flags, int depth, CallbackInfoReturnable<Boolean> ci) {
      if (ci.getReturnValueZ()) {
         bcowusaehrwlnnsyvyr.benumylyzzmtucdkghr(this, position.method_10263() >> 4, position.method_10260() >> 4);
      }
   }

   @Inject(
      method = {"method_41928"},
      at = {@At("HEAD")}
   )
   private void bullet$rememberBaseBlock(class_2338 position, class_2680 state, int flags, CallbackInfo ci) {
      class_638 world = (class_638)this;
      class_2818 chunk = world.method_2935().method_2857(position.method_10263() >> 4, position.method_10260() >> 4, class_2806.field_12803, false);
      this.bullet$previousBaseState = chunk == null ? null : chunk.method_8320(position);
   }

   @Inject(
      method = {"method_41928"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedBaseBlock(class_2338 position, class_2680 state, int flags, CallbackInfo ci) {
      class_2680 previous = this.bullet$previousBaseState;
      this.bullet$previousBaseState = null;
      if (previous == null || previous.method_26204() != state.method_26204()) {
         bcowusaehrwlnnsyvyr.benumylyzzmtucdkghr(this, position.method_10263() >> 4, position.method_10260() >> 4);
      }
   }
}
