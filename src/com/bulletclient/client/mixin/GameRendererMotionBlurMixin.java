package com.bulletclient.client.mixin;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.module.modules.render.bimobfjadcpavqmkrgb;
import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class GameRendererMotionBlurMixin {
   @Inject(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$blurWorld(class_9779 delta, CallbackInfo ci) {
      if (!StreamProofOverlay.bavhimnlfcrmflefsyc()) {
         if (bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("MotionBlur") instanceof bimobfjadcpavqmkrgb blur) {
            blur.brkwxcdpesihpzixbgg();
         }
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void bullet$releaseBlur(CallbackInfo ci) {
      bimobfjadcpavqmkrgb.bwgxbwumvrtziiufqyd();
   }
}
