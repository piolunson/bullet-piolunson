package com.bulletclient.client.mixin;

import com.bulletclient.client.util.blhnfaxcigroisqupvr;
import net.minecraft.class_11684;
import net.minecraft.class_4599;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_757.class})
public abstract class HandShadersFrameMixin {
   @Shadow
   @Final
   private class_4599 field_20948;

   @Shadow
   public abstract class_11684 method_72911();

   @Inject(
      method = {"method_3188"},
      at = {@At("HEAD")}
   )
   private void bullet$projectionEpoch(CallbackInfo ci) {
      blhnfaxcigroisqupvr.bfolkmlmaswzhopkuyo();
   }

   @ModifyArgs(
      method = {"method_3188"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11279;method_71095(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      ),
      require = 1,
      expect = 1
   )
   private void bullet$handProjection(Args args) {
      blhnfaxcigroisqupvr.bqvfnbleutdmpguxhqn((Integer)args.get(0), (Integer)args.get(1), (Float)args.get(2));
   }

   @Inject(
      method = {"method_3172"},
      at = {@At("HEAD")}
   )
   private void bullet$prepareHands(CallbackInfo ci) {
      blhnfaxcigroisqupvr.btkcgykkrdvacqewbvj();
   }

   @Inject(
      method = {"method_3172"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4597$class_4598;method_22993()V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$captureBeforeHands(CallbackInfo ci) {
      blhnfaxcigroisqupvr.bbupygbcxfsdtbvfgdn();
   }

   @Inject(
      method = {"method_3172"},
      at = {@At("RETURN")}
   )
   private void bullet$composeHands(CallbackInfo ci) {
      try {
         if (blhnfaxcigroisqupvr.bekucnyettjfcaftlsb()) {
            this.method_72911().method_73002();
            this.field_20948.method_23000().method_22993();
            blhnfaxcigroisqupvr.bxwtabnilkrvlnaayia();
            return;
         }
      } finally {
         blhnfaxcigroisqupvr.bdhdpgrbgfntwequghh();
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void bullet$releaseHandEffect(CallbackInfo ci) {
      blhnfaxcigroisqupvr.bekojfbgwtaepmklxhk();
   }
}
