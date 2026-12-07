package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_2724;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_9835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class AutoMlgReceiptsMixin {
   @Unique
   private bkctflqpmnptkckehdv autoMlg$current() {
      class_310 mc = class_310.method_1551();
      return mc != null && mc.method_18854() && mc.method_1562() == this ? bkctflqpmnptkckehdv.bowsysslbojelijzbkj() : null;
   }

   @Inject(
      method = {"method_11117"},
      at = {@At("HEAD")}
   )
   private void autoMlg$respawn(class_2724 packet, CallbackInfo callback) {
      if (this.autoMlg$current() != null) {
         bkctflqpmnptkckehdv.btewvctgzwuxdhjclwb();
      }
   }

   @Inject(
      method = {"method_11136"},
      at = {@At("TAIL")}
   )
   private void autoMlg$block(class_2626 packet, CallbackInfo callback) {
      bkctflqpmnptkckehdv module = this.autoMlg$current();
      if (module != null) {
         module.bkctflqpmnptkckehdv(this, packet.method_11309(), packet.method_11308());
      }
   }

   @Inject(
      method = {"method_11100"},
      at = {@At("TAIL")}
   )
   private void autoMlg$section(class_2637 packet, CallbackInfo callback) {
      bkctflqpmnptkckehdv module = this.autoMlg$current();
      if (module != null) {
         packet.method_30621((pos, state) -> module.bkctflqpmnptkckehdv(this, pos, state));
      }
   }

   @Inject(
      method = {"method_11109"},
      at = {@At("TAIL")}
   )
   private void autoMlg$slot(class_2653 packet, CallbackInfo callback) {
      bkctflqpmnptkckehdv module = this.autoMlg$current();
      if (module != null) {
         module.bkctflqpmnptkckehdv(this, packet.method_11452(), packet.method_11450(), packet.method_11449());
      }
   }

   @Inject(
      method = {"method_61188"},
      at = {@At("TAIL")}
   )
   private void autoMlg$playerSlot(class_9835 packet, CallbackInfo callback) {
      bkctflqpmnptkckehdv module = this.autoMlg$current();
      if (module != null) {
         module.benumylyzzmtucdkghr(this, packet.comp_2891(), packet.comp_2892());
      }
   }

   @Inject(
      method = {"method_11153"},
      at = {@At("TAIL")}
   )
   private void autoMlg$content(class_2649 packet, CallbackInfo callback) {
      bkctflqpmnptkckehdv module = this.autoMlg$current();
      if (module != null) {
         module.bkctflqpmnptkckehdv(this, packet.comp_3837(), packet.comp_3839());
      }
   }
}
