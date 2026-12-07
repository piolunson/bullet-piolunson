package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bxncoqjatpdqxpxgouc;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class CrossbowCartBlockReceiptMixin {
   @Inject(
      method = {"method_11136"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedCartBlock(class_2626 packet, CallbackInfo ci) {
      bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv((class_634)this, packet.method_11309(), packet.method_11308());
   }

   @Inject(
      method = {"method_11100"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedCartSection(class_2637 packet, CallbackInfo ci) {
      packet.method_30621((pos, state) -> bxncoqjatpdqxpxgouc.bkctflqpmnptkckehdv((class_634)this, pos, state));
   }
}
