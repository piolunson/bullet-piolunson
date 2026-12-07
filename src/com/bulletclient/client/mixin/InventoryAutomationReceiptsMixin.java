package com.bulletclient.client.mixin;

import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import net.minecraft.class_2645;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_310;
import net.minecraft.class_3944;
import net.minecraft.class_634;
import net.minecraft.class_9834;
import net.minecraft.class_9835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class InventoryAutomationReceiptsMixin {
   @Unique
   private boolean inventoryAutomation$currentListener() {
      class_310 mc = class_310.method_1551();
      return mc != null && mc.method_18854() && mc.method_1562() == this;
   }

   @Inject(
      method = {"method_17587"},
      at = {@At("TAIL")}
   )
   private void inventoryAutomation$open(class_3944 packet, CallbackInfo callback) {
      if (this.inventoryAutomation$currentListener()) {
         brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, packet.method_17592(), packet.method_17593());
      }
   }

   @Inject(
      method = {"method_11153"},
      at = {@At("TAIL")}
   )
   private void inventoryAutomation$content(class_2649 packet, CallbackInfo callback) {
      if (this.inventoryAutomation$currentListener()) {
         brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, packet.comp_3837(), packet.comp_3839(), packet.comp_3840());
      }
   }

   @Inject(
      method = {"method_11109"},
      at = {@At("TAIL")}
   )
   private void inventoryAutomation$slot(class_2653 packet, CallbackInfo callback) {
      if (this.inventoryAutomation$currentListener()) {
         brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, packet.method_11452(), packet.method_37439(), packet.method_11450(), packet.method_11449());
      }
   }

   @Inject(
      method = {"method_61187"},
      at = {@At("TAIL")}
   )
   private void inventoryAutomation$cursor(class_9834 packet, CallbackInfo callback) {
      if (this.inventoryAutomation$currentListener()) {
         brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, packet.comp_2890());
      }
   }

   @Inject(
      method = {"method_61188"},
      at = {@At("TAIL")}
   )
   private void inventoryAutomation$playerSlot(class_9835 packet, CallbackInfo callback) {
      if (this.inventoryAutomation$currentListener()) {
         brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, packet.comp_2891(), packet.comp_2892());
      }
   }

   @Inject(
      method = {"method_11102"},
      at = {@At("HEAD")}
   )
   private void inventoryAutomation$close(class_2645 packet, CallbackInfo callback) {
      if (this.inventoryAutomation$currentListener()) {
         brrfswgehnjyvsidgjf.bsuhueidnuktzayauev();
      }
   }
}
