package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import net.minecraft.class_10042;
import net.minecraft.class_11235;
import net.minecraft.class_11252;
import net.minecraft.class_4587;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11235.class})
public class ChamsGuiEntityMixin {
   @Inject(
      method = {"method_70909(Lnet/minecraft/class_11252;Lnet/minecraft/class_4587;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_898;method_72976(Lnet/minecraft/class_10017;Lnet/minecraft/class_12075;DDDLnet/minecraft/class_4587;Lnet/minecraft/class_11659;)V"
      )}
   )
   private void bullet$projectPreviewAnchors(class_11252 gui, class_4587 pose, CallbackInfo ci) {
      if (gui.comp_4134() instanceof class_10042 living && living instanceof bobizisocmaoizclpec effects) {
         bjribsytoelitunvykw.bkctflqpmnptkckehdv(effects, living, pose.method_23760().method_23761());
      }
   }
}
