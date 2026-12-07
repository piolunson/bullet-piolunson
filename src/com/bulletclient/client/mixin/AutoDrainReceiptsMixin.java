package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.donutsmp.bvvjsfohvxmiundfxqx;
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
public abstract class AutoDrainReceiptsMixin {
   @Unique
   private bvvjsfohvxmiundfxqx autoDrain$current() {
      class_310 client = class_310.method_1551();
      return client.method_18854() && client.method_1562() == this ? bvvjsfohvxmiundfxqx.bcdbmwljwetuvaxhkho() : null;
   }

   @Inject(
      method = {"method_11117"},
      at = {@At("HEAD")}
   )
   private void autoDrain$respawn(class_2724 packet, CallbackInfo callback) {
      if (this.autoDrain$current() != null) {
         bvvjsfohvxmiundfxqx.btewvctgzwuxdhjclwb();
      }
   }

   @Inject(
      method = {"method_11109"},
      at = {@At("TAIL")}
   )
   private void autoDrain$slot(class_2653 packet, CallbackInfo callback) {
      bvvjsfohvxmiundfxqx module = this.autoDrain$current();
      if (module != null) {
         module.bkctflqpmnptkckehdv(this, packet.method_11452(), packet.method_11450(), packet.method_11449());
      }
   }

   @Inject(
      method = {"method_61188"},
      at = {@At("TAIL")}
   )
   private void autoDrain$playerSlot(class_9835 packet, CallbackInfo callback) {
      bvvjsfohvxmiundfxqx module = this.autoDrain$current();
      if (module != null) {
         module.benumylyzzmtucdkghr(this, packet.comp_2891(), packet.comp_2892());
      }
   }

   @Inject(
      method = {"method_11153"},
      at = {@At("TAIL")}
   )
   private void autoDrain$content(class_2649 packet, CallbackInfo callback) {
      bvvjsfohvxmiundfxqx module = this.autoDrain$current();
      if (module != null) {
         module.bkctflqpmnptkckehdv(this, packet.comp_3837(), packet.comp_3839());
      }
   }
}
