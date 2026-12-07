package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_276;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public class StreamProofMinecraftMixin {
   @Inject(
      method = {"method_1522"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$privateSceneTarget(CallbackInfoReturnable<class_276> cir) {
      class_276 scene = StreamProofOverlay.bocejapzrmlzkmfqyzn();
      if (scene != null) {
         cir.setReturnValue(scene);
      }
   }
}
