package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv;
import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_243;
import net.minecraft.class_4063;
import net.minecraft.class_9955;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9955.class})
public class CloudMixin {
   @ModifyVariable(
      method = {"method_62168"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private int bullet$cloudTint(int color) {
      return StreamProofOverlay.bgzxtxglarkaevurudn() ? bkctflqpmnptkckehdv.bympmmfejkiupmgcybq(color) : color;
   }

   @Inject(
      method = {"method_62168"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$noClouds(int cloudColor, class_4063 cloudStatus, float height, class_243 cameraPosition, long ticks, float partialTick, CallbackInfo ci) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn() && bkctflqpmnptkckehdv.biltuxdmsxvijqyoxan()) {
         ci.cancel();
      }
   }
}
