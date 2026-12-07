package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx;
import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_304.class})
public abstract class KeyMappingMixin {
   @Shadow
   private int field_1661;

   @Inject(
      method = {"method_23481"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemSetDown(boolean down, CallbackInfo ci) {
      class_304 mapping = (class_304)this;
      if (down && bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(mapping) && !bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx(mapping)) {
         ci.cancel();
      }
   }

   @Inject(
      method = {"method_1436"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$totemConsumeClick(CallbackInfoReturnable<Boolean> cir) {
      if (bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm((class_304)this)) {
         this.field_1661 = 0;
         cir.setReturnValue(false);
      }
   }
}
