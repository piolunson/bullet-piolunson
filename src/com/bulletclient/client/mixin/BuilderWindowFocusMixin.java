package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr;
import com.bulletclient.client.util.budzcmqzxpmvwvnqgqv;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1041.class})
public final class BuilderWindowFocusMixin {
   @Inject(
      method = {"method_4494"},
      at = {@At("HEAD")}
   )
   private void bullet$builderFocus(long window, boolean focused, CallbackInfo ci) {
      budzcmqzxpmvwvnqgqv.bsxubcxqdnuuobulofm(window, focused);
   }

   @Inject(
      method = {"method_4494"},
      at = {@At("TAIL")}
   )
   private void bullet$builderBackground(long window, boolean focused, CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      if (mc.method_22683() != null && mc.method_22683().method_4490() == window) {
         benumylyzzmtucdkghr.bduixqxhqwyqnnluftg();
      }
   }
}
