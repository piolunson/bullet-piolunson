package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_12202;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4184.class})
public class StreamProofCameraMixin {
   @Inject(
      method = {"method_75756"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$privateAttributes(CallbackInfoReturnable<class_12202> cir) {
      class_12202 attributes = StreamProofOverlay.bguobeyygejiogttmui();
      if (attributes != null && this == class_310.method_1551().field_1773.method_19418()) {
         cir.setReturnValue(attributes);
      }
   }
}
