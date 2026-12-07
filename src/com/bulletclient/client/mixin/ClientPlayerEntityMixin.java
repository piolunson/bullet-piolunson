package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class ClientPlayerEntityMixin {
   @Inject(
      method = {"method_6007"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$freecamFreeze(CallbackInfo ci) {
      bzkstwxwvmfnbzwwxya freecam = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      if (freecam != null && freecam.blnkycjhotsdbmeggss()) {
         class_746 self = (class_746)this;
         self.field_6212 = 0.0F;
         self.field_6250 = 0.0F;
         self.method_18800(0.0, 0.0, 0.0);
         self.field_6017 = 0.0;
         self.method_5728(false);
         ci.cancel();
      }
   }
}
