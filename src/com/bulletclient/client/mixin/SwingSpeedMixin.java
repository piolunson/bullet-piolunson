package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1309.class})
public class SwingSpeedMixin {
   @Inject(
      method = {"method_6028"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bullet$swingDuration(CallbackInfoReturnable<Integer> cir) {
      cir.setReturnValue(benumylyzzmtucdkghr.bsxubcxqdnuuobulofm((class_1309)this, (Integer)cir.getReturnValue()));
   }
}
