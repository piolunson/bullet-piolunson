package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv;
import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public class WorldClockMixin {
   @Inject(
      method = {"method_8532"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bullet$clock(CallbackInfoReturnable<Long> cir) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         class_638 level = class_310.method_1551().field_1687;
         if (level != null && this == level && level.method_27983() == class_1937.field_25179) {
            long vanilla = (Long)cir.getReturnValue();
            long forced = bkctflqpmnptkckehdv.bghnyqmsipbfbcztnyh(vanilla);
            if (forced != vanilla) {
               cir.setReturnValue(forced);
            }
         }
      }
   }
}
