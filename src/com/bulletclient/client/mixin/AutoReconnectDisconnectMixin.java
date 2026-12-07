package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bxhalziuoxdqhqptgba;
import net.minecraft.class_2535;
import net.minecraft.class_642;
import net.minecraft.class_8673;
import net.minecraft.class_9812;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_8673.class})
public abstract class AutoReconnectDisconnectMixin {
   @Shadow
   @Final
   protected class_2535 field_45589;
   @Shadow
   @Final
   protected class_642 field_45590;

   @Inject(
      method = {"method_10839"},
      at = {@At("HEAD")}
   )
   private void bullet$autoReconnectBegin(class_9812 details, CallbackInfo ci) {
      bxhalziuoxdqhqptgba.bgwhwihbukxgcmfkmlw(this.field_45589);
   }

   @Inject(
      method = {"method_10839"},
      at = {@At("TAIL")}
   )
   private void bullet$autoReconnectEnd(class_9812 details, CallbackInfo ci) {
      bxhalziuoxdqhqptgba.bkctflqpmnptkckehdv(this.field_45589, this.field_45590, details);
   }
}
