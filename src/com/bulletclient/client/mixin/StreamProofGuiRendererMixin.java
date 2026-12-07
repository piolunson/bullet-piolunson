package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_11228;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11228.class})
public class StreamProofGuiRendererMixin {
   @WrapOperation(
      method = {"method_70890"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_71291(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void bullet$drawBothViews(class_11228 renderer, GpuBufferSlice fog, Operation<Void> original) {
      original.call(new Object[]{renderer, fog});
      StreamProofOverlay.bxncoqjatpdqxpxgouc(() -> original.call(new Object[]{renderer, fog}));
   }

   @WrapOperation(
      method = {"method_71291"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1522()Lnet/minecraft/class_276;"
      )}
   )
   private class_276 bullet$overlayTarget(class_310 client, Operation<class_276> original) {
      class_276 target = StreamProofOverlay.btmbhaajxbltcdrejal();
      return target == null ? (class_276)original.call(new Object[]{client}) : target;
   }

   @WrapOperation(
      method = {"method_71291"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_57796()V"
      )}
   )
   private void bullet$overlayBlur(class_757 renderer, Operation<Void> original) {
      if (StreamProofOverlay.btmbhaajxbltcdrejal() == null) {
         original.call(new Object[]{renderer});
      }
   }
}
