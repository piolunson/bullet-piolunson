package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bplqzitsvjxtbyiqjgk;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_332.class})
public abstract class MenuTextGuiGraphicsMixin {
   @Inject(
      method = {"method_51433(Lnet/minecraft/class_327;Ljava/lang/String;IIIZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$pixelField(class_327 font, String text, int x, int y, int color, boolean shadow, CallbackInfo ci) {
      if (bplqzitsvjxtbyiqjgk.beuqaqueupjtqyqplpu() && bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv((class_332)this, font, text, (float)x, (float)y, color, shadow)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_51430(Lnet/minecraft/class_327;Lnet/minecraft/class_5481;IIIZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$pixelStyledField(class_327 font, class_5481 text, int x, int y, int color, boolean shadow, CallbackInfo ci) {
      if (bplqzitsvjxtbyiqjgk.beuqaqueupjtqyqplpu() && bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv((class_332)this, font, text, (float)x, (float)y, color, shadow)) {
         ci.cancel();
      }
   }
}
