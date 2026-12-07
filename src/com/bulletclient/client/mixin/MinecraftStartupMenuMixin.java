package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.btqrcmqinkfxbqptkfu;
import net.minecraft.class_310;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class MinecraftStartupMenuMixin {
   @Inject(
      method = {"method_53528"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1507(Lnet/minecraft/class_437;)V",
         shift = Shift.AFTER
      )},
      require = 0
   )
   private void bullet$armActualStartupMenu(CallbackInfo ci) {
      btqrcmqinkfxbqptkfu.bssjifcbliuubueddkh(((class_310)this).field_1755);
   }

   @Inject(
      method = {"method_1507"},
      at = {@At("TAIL")}
   )
   private void bullet$observeStartupMenuReplacement(class_437 requestedScreen, CallbackInfo ci) {
      btqrcmqinkfxbqptkfu.bhchzcpptyvoksmewkr(((class_310)this).field_1755);
   }
}
