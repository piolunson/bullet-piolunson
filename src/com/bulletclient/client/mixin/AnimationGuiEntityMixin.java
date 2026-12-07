package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.bhxqotgssmnhsolyerz;
import com.bulletclient.client.ui.bzkstwxwvmfnbzwwxya;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_10017;
import net.minecraft.class_11235;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11235.class})
public class AnimationGuiEntityMixin {
   @WrapOperation(
      method = {"method_70909(Lnet/minecraft/class_11252;Lnet/minecraft/class_4587;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_898;method_72976(Lnet/minecraft/class_10017;Lnet/minecraft/class_12075;DDDLnet/minecraft/class_4587;Lnet/minecraft/class_11659;)V"
      )}
   )
   private void bullet$submitFirstPerson(
      class_898 dispatcher,
      class_10017 state,
      class_12075 camera,
      double x,
      double y,
      double z,
      class_4587 pose,
      class_11659 collector,
      Operation<Void> original
   ) {
      if (state instanceof bhxqotgssmnhsolyerz preview) {
         bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(preview, collector);
      } else {
         original.call(new Object[]{dispatcher, state, camera, x, y, z, pose, collector});
      }
   }
}
