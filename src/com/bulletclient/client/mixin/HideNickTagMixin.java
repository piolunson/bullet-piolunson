package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.misc.brtrqdjaojhkiehriqq;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_897.class})
public class HideNickTagMixin {
   @Inject(
      method = {"method_62426"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bullet$hideNick(class_1297 entity, CallbackInfoReturnable<class_2561> cir) {
      if (brtrqdjaojhkiehriqq.bsmblroutyoznjudlzt()) {
         class_2561 name = (class_2561)cir.getReturnValue();
         if (name != null) {
            class_2561 masked = brtrqdjaojhkiehriqq.btktsyzjpevueiiqpxe(name);
            if (masked != name) {
               cir.setReturnValue(masked);
            }
         }
      }
   }
}
