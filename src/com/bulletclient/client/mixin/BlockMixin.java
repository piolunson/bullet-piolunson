package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.brjmflnnuwtobramjjj;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2248.class})
public class BlockMixin {
   @Inject(
      method = {"method_9607"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void bullet$xray(class_2680 state, class_2680 neighbor, class_2350 direction, CallbackInfoReturnable<Boolean> cir) {
      brjmflnnuwtobramjjj xray = brjmflnnuwtobramjjj.bveqewouumgwhktgftm();
      if (xray != null && xray.blnkycjhotsdbmeggss()) {
         if (xray.bvgzgwrclrwtmyyzdmz(state.method_26204()) || xray.bajhojjupvjvtwzyjgk() > 0) {
            cir.setReturnValue(true);
         }
      }
   }
}
