package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bsxubcxqdnuuobulofm;
import com.bulletclient.client.util.bceidagvmxdbokscogo;
import com.bulletclient.client.util.bzjtgsqmhfsoakmwffy;
import net.minecraft.class_2535;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_4463;
import net.minecraft.class_634;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class AnchorPredictionReceiptMixin {
   @Inject(
      method = {"method_11136"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedAnchorState(class_2626 packet, CallbackInfo ci) {
      class_634 handler = (class_634)this;
      bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(handler.method_2890(), handler.method_48296(), packet.method_11309(), packet.method_11308());
      bceidagvmxdbokscogo.bkctflqpmnptkckehdv(handler.method_2890(), packet.method_11309(), packet.method_11308());
   }

   @Inject(
      method = {"method_11100"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedAnchorSection(class_2637 packet, CallbackInfo ci) {
      class_634 handler = (class_634)this;
      class_638 world = handler.method_2890();
      class_2535 connection = handler.method_48296();
      packet.method_30621((pos, state) -> {
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(world, connection, pos, state);
         bceidagvmxdbokscogo.bkctflqpmnptkckehdv(world, pos, state);
      });
   }

   @Inject(
      method = {"method_21707"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedAnchorSequence(class_4463 packet, CallbackInfo ci) {
      class_634 handler = (class_634)this;
      bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(handler.method_2890(), handler.method_48296(), packet.comp_633());
      bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(handler.method_2890(), handler.method_48296(), packet.comp_633());
   }

   @Inject(
      method = {"method_11128"},
      at = {@At("TAIL")}
   )
   private void bullet$receivedAnchorChunk(class_2672 packet, CallbackInfo ci) {
      class_634 handler = (class_634)this;
      bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(handler.method_2890(), handler.method_48296(), packet.method_11523(), packet.method_11524());
   }
}
