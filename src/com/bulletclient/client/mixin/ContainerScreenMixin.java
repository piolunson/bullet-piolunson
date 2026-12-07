package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw;
import net.minecraft.class_10185;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_490;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_465.class})
public class ContainerScreenMixin {
   @Inject(
      method = {"method_25419"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$invMoveDeferClose(CallbackInfo ci) {
      bfxqezogxjgsojjjzvw m = bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
      if (m != null && m.blnkycjhotsdbmeggss() && !m.bqsnigicpxetdqmcice()) {
         class_310 mc = class_310.method_1551();
         if (mc.field_1724 != null && mc.field_1755 != null) {
            boolean allowed = m.beeqnmbxmvobylximjp() ? mc.field_1755 instanceof class_490 : mc.field_1755 instanceof class_465;
            if (allowed) {
               if (m.bekojfbgwtaepmklxhk(mc.field_1724)) {
                  mc.field_1724.field_3913.field_54155 = class_10185.field_54098;
                  mc.field_1724.method_5728(false);
                  m.bhaezwwgjixmepyyxiy();
                  ci.cancel();
               }
            }
         }
      }
   }
}
