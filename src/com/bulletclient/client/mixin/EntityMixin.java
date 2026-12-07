package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1297.class})
public class EntityMixin {
   @Inject(
      method = {"method_5872"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$mouseTurnBefore(double yawDelta, double pitchDelta, CallbackInfo ci) {
      if (this == class_310.method_1551().field_1724) {
         bkctflqpmnptkckehdv assist = bkctflqpmnptkckehdv.bjcrziyjvlrbrxhqnou();
         bzkstwxwvmfnbzwwxya freecam = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         if (freecam != null && freecam.bvgzgwrclrwtmyyzdmz(yawDelta, pitchDelta)) {
            if (assist != null) {
               assist.bcejmfqorgdenoemocy("Blocked: Freecam");
            }

            ci.cancel();
         } else {
            bdyoawrbljahdmcyqqi look = bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
            if (look != null && look.bvgzgwrclrwtmyyzdmz(yawDelta, pitchDelta)) {
               if (assist != null) {
                  assist.bcejmfqorgdenoemocy("Blocked: FreeLook");
               }

               ci.cancel();
            } else if (assist != null) {
               class_1297 self = (class_1297)this;
               assist.bsxubcxqdnuuobulofm(self.method_36454(), self.method_36455());
            }
         }
      }
   }

   @Inject(
      method = {"method_5872"},
      at = {@At("RETURN")}
   )
   private void bullet$aimAssistAfter(CallbackInfo ci) {
      bkctflqpmnptkckehdv assist = bkctflqpmnptkckehdv.bjcrziyjvlrbrxhqnou();
      if (assist != null) {
         if (this == class_310.method_1551().field_1724) {
            class_1297 self = (class_1297)this;
            assist.bgwhwihbukxgcmfkmlw(self.method_36454(), self.method_36455());
         }
      }
   }
}
