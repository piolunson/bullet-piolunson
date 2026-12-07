package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class StreamProofPresentationMixin {
   @Inject(
      method = {"method_1523"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1041;method_15998(Lnet/minecraft/class_10219;)V",
         shift = Shift.AFTER
      )}
   )
   private void bullet$presentAfterHost(boolean renderLevel, CallbackInfo ci) {
      StreamProofOverlay.buildzptucejjuytrjl((class_310)this);
   }
}
