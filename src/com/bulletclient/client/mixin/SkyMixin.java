package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv;
import com.bulletclient.client.module.modules.render.bssjifcbliuubueddkh;
import com.bulletclient.client.ui.StreamProofOverlay;
import net.minecraft.class_12076;
import net.minecraft.class_12131;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_9975;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9975.class})
public class SkyMixin {
   @Inject(
      method = {"method_62310"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$deleteStars(float brightness, class_4587 pose, CallbackInfo ci) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn() && bkctflqpmnptkckehdv.bmuuvbhlaslomsdeyks()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_62304"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$deleteMoon(class_12131 phase, float brightness, class_4587 pose, CallbackInfo ci) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn() && bkctflqpmnptkckehdv.bplmfjlkzuytppxyczu()) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_74926"},
      at = {@At("RETURN")}
   )
   private void bullet$ambienceSky(class_638 level, float partialTick, class_4184 camera, class_12076 state, CallbackInfo ci) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(state);
      }
   }

   @Inject(
      method = {"method_62307"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$skybox(
      class_4587 pose, float sunAngle, float moonAngle, float starAngle, class_12131 phase, float brightness, float starBrightness, CallbackInfo ci
   ) {
      if (StreamProofOverlay.bgzxtxglarkaevurudn()) {
         bssjifcbliuubueddkh.bkctflqpmnptkckehdv(pose, starBrightness);
         if (bkctflqpmnptkckehdv.bvkcrrnfldfzjjxzesp()) {
            ci.cancel();
         }
      }
   }
}
