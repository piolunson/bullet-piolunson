package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.botfyukitwjxupepajb;
import com.bulletclient.client.ui.btqrcmqinkfxbqptkfu;
import net.minecraft.class_11246;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class GameRendererStartupEntranceMixin {
   @Shadow
   @Final
   private class_11246 field_59966;

   @Inject(
      method = {"method_3192"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void bullet$appendStartupEntrance(class_9779 deltaTracker, boolean advanceGameTime, CallbackInfo ci) {
      class_310 client = class_310.method_1551();
      class_437 screen = client.field_1755;
      if (screen != null) {
         btqrcmqinkfxbqptkfu.btktsyzjpevueiiqpxe(screen);
         if (btqrcmqinkfxbqptkfu.btewvctgzwuxdhjclwb(screen)) {
            class_332 graphics = new class_332(
               client, this.field_59966, (int)client.field_1729.method_68879(client.method_22683()), (int)client.field_1729.method_68883(client.method_22683())
            );
            botfyukitwjxupepajb.bkctflqpmnptkckehdv(graphics, screen);
         }
      }
   }
}
