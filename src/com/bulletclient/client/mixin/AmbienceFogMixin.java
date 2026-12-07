package com.bulletclient.client.mixin;

import com.bulletclient.client.util.sky.brtrqdjaojhkiehriqq;
import net.minecraft.class_310;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class AmbienceFogMixin {
   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void bullet$fullViewFog(class_9779 deltaTracker, boolean renderWorld, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      if (client.method_53466() && renderWorld && client.field_1687 != null && client.field_1724 != null) {
         brtrqdjaojhkiehriqq.bcykchaeyjxijdunrin();
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void bullet$releaseFog(CallbackInfo ci) {
      brtrqdjaojhkiehriqq.bbyhdztlmiwdakfggsi();
   }
}
