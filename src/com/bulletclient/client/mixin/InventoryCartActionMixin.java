package com.bulletclient.client.mixin;

import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bujndhomzbyysvfroeu;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import net.minecraft.class_1661;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1661.class})
public abstract class InventoryCartActionMixin {
   @Inject(
      method = {"method_61496"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$cartOwnsSelectedSlot(int slot, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_18854() && client.field_1724 != null && this == client.field_1724.method_31548()) {
         boolean blocked = briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh();
         bujndhomzbyysvfroeu.bkctflqpmnptkckehdv(slot, byulykeufmoxkldhaiw.owner(), blocked);
         if (blocked) {
            ci.cancel();
         }
      }
   }
}
