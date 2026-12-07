package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bjsgadaoxdgypzjgjtj;
import com.bulletclient.client.util.bmcblrgjpntwwfbjydt;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_11239;
import net.minecraft.class_11246;
import net.minecraft.class_11252;
import net.minecraft.class_11256;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11239.class})
public class ChamsPictureInPictureMixin {
   @Unique
   private bjribsytoelitunvykw.bsxubcxqdnuuobulofm bullet$previewScope;

   @WrapMethod(
      method = {"method_70913(Lnet/minecraft/class_11256;Lnet/minecraft/class_11246;I)V"}
   )
   private void bullet$preserveNativeContext(class_11256 state, class_11246 gui, int guiScale, Operation<Void> original) {
      bjribsytoelitunvykw.bsxubcxqdnuuobulofm previous = this.bullet$previewScope;
      this.bullet$previewScope = null;

      try (bjribsytoelitunvykw.benumylyzzmtucdkghr ignored = bjribsytoelitunvykw.bgbjwvtqnbjnpkxqrjx()) {
         try {
            bjsgadaoxdgypzjgjtj.bkctflqpmnptkckehdv(
               () -> RenderSystem.outputColorTextureOverride,
               () -> RenderSystem.outputDepthTextureOverride,
               value -> RenderSystem.outputColorTextureOverride = value,
               value -> RenderSystem.outputDepthTextureOverride = value,
               () -> original.call(new Object[]{state, gui, guiScale})
            );
         } finally {
            bjribsytoelitunvykw.bsxubcxqdnuuobulofm pending = this.bullet$previewScope;
            this.bullet$previewScope = null;
            if (pending != null) {
               pending.bcdvtkhbrcfutlhnfvj();
               pending.close();
            }
         }
      } finally {
         this.bullet$previewScope = previous;
      }
   }

   @WrapOperation(
      method = {"method_70913(Lnet/minecraft/class_11256;Lnet/minecraft/class_11246;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11239;method_70905(Lnet/minecraft/class_11256;Lnet/minecraft/class_4587;)V"
      )}
   )
   private void bullet$startMarkedPreview(class_11239<?> renderer, class_11256 raw, class_4587 pose, Operation<Void> original) {
      if (raw instanceof class_11252 entity && entity.comp_4134() instanceof bobizisocmaoizclpec effects) {
         bmcblrgjpntwwfbjydt request = effects.bullet$getChamsRenderSnapshot();
         if (request != null && request.isPreviewRequest() && effects.bullet$getChamsAppearance() != null) {
            GpuTextureView color = RenderSystem.outputColorTextureOverride;
            GpuTextureView depth = RenderSystem.outputDepthTextureOverride;
            int width = color == null ? 0 : color.texture().getWidth(0);
            int height = color == null ? 0 : color.texture().getHeight(0);
            this.bullet$previewScope = bjribsytoelitunvykw.bkctflqpmnptkckehdv(color, depth, width, height, 1.0F, 1.0F, effects.bullet$getChamsAppearance());
         }
      }

      original.call(new Object[]{renderer, raw, pose});
   }

   @Inject(
      method = {"method_70913(Lnet/minecraft/class_11256;Lnet/minecraft/class_11246;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11239;method_72114(Lnet/minecraft/class_11256;Lnet/minecraft/class_11246;)V"
      )}
   )
   private void bullet$composeBeforeGuiBlit(class_11256 state, class_11246 gui, int guiScale, CallbackInfo ci) {
      bjribsytoelitunvykw.bsxubcxqdnuuobulofm scope = this.bullet$previewScope;
      this.bullet$previewScope = null;
      if (scope != null) {
         scope.close();
      }
   }
}
