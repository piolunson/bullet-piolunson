package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class WindChargeAiStepMixin {
   @Inject(
      method = {"method_6007"},
      at = {@At("HEAD")}
   )
   private void bullet$windChargeHop(CallbackInfo ci) {
      brtrqdjaojhkiehriqq m = brtrqdjaojhkiehriqq.blhftfkoyvpmlpiwwnd();
      if (m != null && m.blnkycjhotsdbmeggss()) {
         class_746 self = (class_746)this;
         if (self == class_310.method_1551().field_1724) {
            if (m.btyorqtqmaknxpxhbyd()) {
               if (self.method_24828() && !self.method_5799() && !self.method_6101() && self.method_18798().field_1351 <= 0.0) {
                  m.bewbmnbtsaohduqnjet();
               }
            }
         }
      }
   }
}
