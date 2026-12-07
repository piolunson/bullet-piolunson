package com.bulletclient.client.mixin;

import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_636.class})
public abstract class InventoryAutomationInputMixin {
   @Inject(
      method = {"method_2906"},
      at = {@At("HEAD")}
   )
   private void inventoryAutomation$input(int container, int slot, int button, class_1713 type, class_1657 player, CallbackInfo callback) {
      brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(container, slot, button, type.name());
   }

   @Inject(
      method = {"method_2896"},
      at = {@At("HEAD")}
   )
   private void inventoryAutomation$block(class_746 player, class_1268 hand, class_3965 hit, CallbackInfoReturnable<class_1269> callback) {
      brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(hit, hand);
   }

   @Inject(
      method = {"method_2919", "method_2905", "method_2917"},
      at = {@At("HEAD")}
   )
   private void inventoryAutomation$otherUse(CallbackInfoReturnable<class_1269> callback) {
      brrfswgehnjyvsidgjf.bqqbhchtoracerogkaj();
   }

   @Inject(
      method = {"method_2918"},
      at = {@At("HEAD")}
   )
   private void inventoryAutomation$attack(CallbackInfo callback) {
      brrfswgehnjyvsidgjf.bqqbhchtoracerogkaj();
   }
}
