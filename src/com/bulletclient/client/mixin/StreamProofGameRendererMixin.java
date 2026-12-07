package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.util.StreamProofLevelRendererAccess;
import com.bulletclient.client.util.bdnwnysefysqdbujakw;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_10366;
import net.minecraft.class_11228;
import net.minecraft.class_279;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_757;
import net.minecraft.class_758;
import net.minecraft.class_765;
import net.minecraft.class_9779;
import net.minecraft.class_9920;
import net.minecraft.class_9960;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public class StreamProofGameRendererMixin {
   @Shadow
   @Final
   private class_9920 field_53066;
   @Shadow
   private class_2960 field_53898;
   @Shadow
   private boolean field_4013;
   @Unique
   private class_9779 bullet$privateWorldDelta;
   @Unique
   private class_765 bullet$privateLight;
   @Unique
   private class_758 bullet$privateFog;

   @Inject(
      method = {"method_3192"},
      at = {@At("HEAD")}
   )
   private void bullet$beginFrame(class_9779 delta, boolean renderLevel, CallbackInfo ci) {
      this.bullet$privateWorldDelta = null;
      StreamProofOverlay.bpzotoruksazpirqayu(class_310.method_1551());
   }

   @WrapOperation(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3188(Lnet/minecraft/class_9779;)V"
      )}
   )
   private void bullet$renderPublicWorld(class_757 renderer, class_9779 delta, Operation<Void> original) {
      if (StreamProofOverlay.bucoluonrhhcgfjnzzy(class_310.method_1551())) {
         this.bullet$privateWorldDelta = delta;
      }

      original.call(new Object[]{renderer, delta});
   }

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_308;method_71034(Lnet/minecraft/class_308$class_11274;)V"
      )}
   )
   private void bullet$renderPrivateWorld(class_9779 delta, boolean renderLevel, CallbackInfo ci) {
      class_9779 pending = this.bullet$privateWorldDelta;
      this.bullet$privateWorldDelta = null;
      if (pending != null) {
         class_310 client = class_310.method_1551();
         class_757 game = (class_757)this;
         GpuBufferSlice projection = RenderSystem.getProjectionMatrixBuffer();
         class_10366 projectionType = RenderSystem.getProjectionType();
         GpuBufferSlice worldFog = RenderSystem.getShaderFog();
         GpuTextureView color = RenderSystem.outputColorTextureOverride;
         GpuTextureView depth = RenderSystem.outputDepthTextureOverride;
         StreamProofOverlay.bkctflqpmnptkckehdv(client, (Runnable)(() -> {
            boolean complete = false;

            try {
               game.method_3188(pending);
               client.field_1769.method_3254();
               if (this.field_4013 && this.field_53898 != null) {
                  class_279 post = client.method_62887().method_62941(this.field_53898, class_9960.field_53902);
                  if (post != null) {
                     try (bdnwnysefysqdbujakw resources = new bdnwnysefysqdbujakw(this.field_53066)) {
                        post.method_1258(client.method_1522(), resources);
                     }
                  }
               }

               complete = true;
            } finally {
               try {
                  if (!complete) {
                     ((StreamProofLevelRendererAccess)client.field_1769).bullet$clearPrivateFrame();
                     game.method_72910().method_72953();
                  }

                  if (this.bullet$privateFog != null) {
                     this.bullet$privateFog.method_71108();
                  }
               } finally {
                  if (projection != null) {
                     RenderSystem.setProjectionMatrix(projection, projectionType);
                  }

                  RenderSystem.setShaderFog(worldFog);
                  RenderSystem.outputColorTextureOverride = color;
                  RenderSystem.outputDepthTextureOverride = depth;
               }
            }
         }));
      }
   }

   @WrapOperation(
      method = {"method_3188"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3190(F)V"
      )}
   )
   private void bullet$pickOnce(class_757 renderer, float delta, Operation<Void> original) {
      if (!StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         original.call(new Object[]{renderer, delta});
      }
   }

   @ModifyExpressionValue(
      method = {"method_3188"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_757;field_4028:Lnet/minecraft/class_765;"
      )}
   )
   private class_765 bullet$privateLight(class_765 original) {
      if (!StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         return original;
      } else {
         if (this.bullet$privateLight == null) {
            this.bullet$privateLight = new class_765((class_757)this, class_310.method_1551());
         }

         ((StreamProofLightTextureAccessor)this.bullet$privateLight)
            .bullet$setTorchFlicker(((StreamProofLightTextureAccessor)original).bullet$getTorchFlicker());
         return this.bullet$privateLight;
      }
   }

   @ModifyExpressionValue(
      method = {"method_22974"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_757;field_4028:Lnet/minecraft/class_765;"
      )}
   )
   private class_765 bullet$lightForPrivateDraws(class_765 original) {
      return StreamProofOverlay.burxgnnbjxvqlsgnfix() && this.bullet$privateLight != null ? this.bullet$privateLight : original;
   }

   @ModifyExpressionValue(
      method = {"method_3188"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_757;field_60793:Lnet/minecraft/class_758;"
      )}
   )
   private class_758 bullet$privateFog(class_758 original) {
      if (!StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         return original;
      } else {
         if (this.bullet$privateFog == null) {
            this.bullet$privateFog = new class_758();
         }

         return this.bullet$privateFog;
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void bullet$releasePrivateWorld(CallbackInfo ci) {
      if (this.bullet$privateLight != null) {
         this.bullet$privateLight.close();
      }

      if (this.bullet$privateFog != null) {
         this.bullet$privateFog.close();
      }
   }

   @WrapOperation(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_47413(Lnet/minecraft/class_332;IIF)V"
      )}
   )
   private void bullet$routeScreen(class_437 screen, class_332 main, int mouseX, int mouseY, float delta, Operation<Void> original) {
      class_310 client = class_310.method_1551();
      class_332 routed = StreamProofOverlay.bkctflqpmnptkckehdv(client, screen, main, mouseX, mouseY);
      if (routed == null) {
         StreamProofOverlay.benumylyzzmtucdkghr(client, main);
      } else {
         original.call(new Object[]{screen, routed, mouseX, mouseY, delta});
      }
   }

   @WrapOperation(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void bullet$presentOverlay(class_11228 renderer, GpuBufferSlice fog, Operation<Void> original) {
      original.call(new Object[]{renderer, fog});
      StreamProofOverlay.bkctflqpmnptkckehdv(class_310.method_1551(), fog);
   }
}
