package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.bgqurtxjxahwllrsdlj;
import com.bulletclient.client.ui.bhxqotgssmnhsolyerz;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_10366;
import net.minecraft.class_11239;
import net.minecraft.class_11246;
import net.minecraft.class_11252;
import net.minecraft.class_11256;
import net.minecraft.class_11278;
import net.minecraft.class_11279;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11239.class})
public class AnimationPictureInPictureMixin {
   @Shadow
   private GpuTextureView field_60572;
   @Shadow
   private GpuTextureView field_60573;
   @Unique
   private bgqurtxjxahwllrsdlj bullet$handPreviewEffect;
   @Unique
   private boolean bullet$firstPersonPreview;
   @Unique
   private class_11279 bullet$firstPersonProjection;
   @Unique
   private int bullet$firstPersonWidth;
   @Unique
   private int bullet$firstPersonHeight;

   @WrapMethod(
      method = {"method_70913(Lnet/minecraft/class_11256;Lnet/minecraft/class_11246;I)V"}
   )
   private void bullet$scopeFirstPerson(class_11256 state, class_11246 gui, int scale, Operation<Void> original) {
      boolean previous = this.bullet$firstPersonPreview;
      int previousWidth = this.bullet$firstPersonWidth;
      int previousHeight = this.bullet$firstPersonHeight;
      GpuBufferSlice previousBuffer = RenderSystem.getProjectionMatrixBuffer();
      class_10366 previousType = RenderSystem.getProjectionType();
      this.bullet$firstPersonPreview = state instanceof class_11252 entity && entity.comp_4134() instanceof bhxqotgssmnhsolyerz;
      boolean restoreProjection = previous || this.bullet$firstPersonPreview;

      try {
         original.call(new Object[]{state, gui, scale});
      } finally {
         this.bullet$firstPersonPreview = previous;
         this.bullet$firstPersonWidth = previousWidth;
         this.bullet$firstPersonHeight = previousHeight;
         if (previous && this.bullet$firstPersonProjection != null && previousWidth > 0 && previousHeight > 0) {
            this.bullet$firstPersonProjection.method_71095(previousWidth, previousHeight, 70.0F);
         }

         if (restoreProjection) {
            RenderSystem.setProjectionMatrix(previousBuffer, previousType);
         }
      }
   }

   @WrapOperation(
      method = {"method_70914"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11278;method_71092(FF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )}
   )
   private GpuBufferSlice bullet$firstPersonProjection(class_11278 nativeBuffer, float width, float height, Operation<GpuBufferSlice> original) {
      if (!this.bullet$firstPersonPreview) {
         return (GpuBufferSlice)original.call(new Object[]{nativeBuffer, width, height});
      } else {
         this.bullet$firstPersonWidth = Math.max(1, (int)width);
         this.bullet$firstPersonHeight = Math.max(1, (int)height);
         if (this.bullet$firstPersonProjection == null) {
            this.bullet$firstPersonProjection = new class_11279("Bullet first-person preview", 0.05F, 100.0F);
         }

         return this.bullet$firstPersonProjection.method_71095(this.bullet$firstPersonWidth, this.bullet$firstPersonHeight, 70.0F);
      }
   }

   @ModifyExpressionValue(
      method = {"method_70914"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_10366;field_54954:Lnet/minecraft/class_10366;"
      )}
   )
   private class_10366 bullet$firstPersonProjectionType(class_10366 nativeType) {
      return this.bullet$firstPersonPreview ? class_10366.field_54953 : nativeType;
   }

   @ModifyArg(
      method = {"method_70914"},
      at = @At(
         value = "INVOKE",
         ordinal = 1,
         target = "Lcom/mojang/blaze3d/systems/GpuDevice;createTexture(Ljava/util/function/Supplier;ILcom/mojang/blaze3d/textures/TextureFormat;IIII)Lcom/mojang/blaze3d/textures/GpuTexture;"
      ),
      index = 1
   )
   private int bullet$previewDepthUsage(int usage) {
      return usage | 4;
   }

   @Inject(
      method = {"method_70913(Lnet/minecraft/class_11256;Lnet/minecraft/class_11246;I)V"},
      at = {@At(
         value = "INVOKE",
         shift = Shift.AFTER,
         target = "Lnet/minecraft/class_4597$class_4598;method_22993()V"
      )}
   )
   private void bullet$drawHandPreviewEffect(class_11256 state, class_11246 gui, int scale, CallbackInfo ci) {
      if (state instanceof class_11252 entity
         && entity.comp_4134() instanceof bhxqotgssmnhsolyerz preview
         && preview.bifgduwnxntdxfbljnn() != null
         && preview.bifgduwnxntdxfbljnn().active()) {
         if (this.bullet$handPreviewEffect == null) {
            this.bullet$handPreviewEffect = new bgqurtxjxahwllrsdlj();
         }

         this.bullet$handPreviewEffect.bkctflqpmnptkckehdv(this.field_60572, this.field_60573, preview);
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void bullet$closeHandPreviewEffect(CallbackInfo ci) {
      if (this.bullet$handPreviewEffect != null) {
         this.bullet$handPreviewEffect.close();
         this.bullet$handPreviewEffect = null;
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void bullet$closeFirstPersonProjection(CallbackInfo ci) {
      class_11279 buffer = this.bullet$firstPersonProjection;
      this.bullet$firstPersonProjection = null;
      if (buffer != null) {
         buffer.close();
      }
   }
}
