package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.util.StreamProofLevelRendererAccess;
import com.bulletclient.client.util.bdnwnysefysqdbujakw;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_11658;
import net.minecraft.class_3568;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_761;
import net.minecraft.class_9909;
import net.minecraft.class_9922;
import net.minecraft.class_9960;
import net.minecraft.class_9909.class_9912;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_761.class})
public class StreamProofLevelRendererMixin implements StreamProofLevelRendererAccess {
   @Shadow
   @Final
   private class_11658 field_61737;
   @Shadow
   @Final
   private class_9960 field_53081;
   @Unique
   private Matrix4fStack bullet$privateModelView;

   @WrapOperation(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4fStack;pushMatrix()Lorg/joml/Matrix4fStack;"
      )}
   )
   private Matrix4fStack bullet$trackPrivatePush(Matrix4fStack stack, Operation<Matrix4fStack> original) {
      Matrix4fStack result = (Matrix4fStack)original.call(new Object[]{stack});
      if (StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         this.bullet$privateModelView = stack;
      }

      return result;
   }

   @WrapOperation(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/joml/Matrix4fStack;popMatrix()Lorg/joml/Matrix4fStack;"
      )}
   )
   private Matrix4fStack bullet$trackPrivatePop(Matrix4fStack stack, Operation<Matrix4fStack> original) {
      Matrix4fStack result = (Matrix4fStack)original.call(new Object[]{stack});
      if (this.bullet$privateModelView == stack) {
         this.bullet$privateModelView = null;
      }

      return result;
   }

   @Override
   public void bullet$clearPrivateFrame() {
      if (this.bullet$privateModelView != null) {
         this.bullet$privateModelView.popMatrix();
         this.bullet$privateModelView = null;
      }

      this.field_53081.method_62223();
      this.field_61737.method_72913();
   }

   @WrapOperation(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_9909;method_61910(Lnet/minecraft/class_9922;Lnet/minecraft/class_9909$class_9912;)V"
      )}
   )
   private void bullet$releasePrivateGraph(class_9909 graph, class_9922 allocator, class_9912 inspector, Operation<Void> original) {
      if (!StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         original.call(new Object[]{graph, allocator, inspector});
      } else {
         try (bdnwnysefysqdbujakw resources = new bdnwnysefysqdbujakw(allocator)) {
            original.call(new Object[]{graph, resources, inspector});
         }
      }
   }

   @WrapOperation(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_638;method_38534()V"
      )}
   )
   private void bullet$pollLightsOnce(class_638 level, Operation<Void> original) {
      if (!StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         original.call(new Object[]{level});
      }
   }

   @WrapOperation(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3568;method_15516()I"
      )}
   )
   private int bullet$updateLightsOnce(class_3568 engine, Operation<Integer> original) {
      return StreamProofOverlay.burxgnnbjxvqlsgnfix() ? 0 : (Integer)original.call(new Object[]{engine});
   }

   @WrapOperation(
      method = {"method_22710"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_3269(Lnet/minecraft/class_4184;)V"
      )}
   )
   private void bullet$compileSectionsOnce(class_761 renderer, class_4184 camera, Operation<Void> original) {
      if (!StreamProofOverlay.burxgnnbjxvqlsgnfix()) {
         original.call(new Object[]{renderer, camera});
      }
   }
}
