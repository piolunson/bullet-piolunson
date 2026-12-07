package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw;
import com.bulletclient.client.module.modules.render.brdmrfeixepxqautxdi;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public class LivingEntityRendererMixin {
   @Inject(
      method = {"method_4055(Lnet/minecraft/class_1309;D)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$hideVanillaName(class_1309 entity, double distanceSq, CallbackInfoReturnable<Boolean> cir) {
      if (entity instanceof class_1657 player) {
         brdmrfeixepxqautxdi nt = brdmrfeixepxqautxdi.bhngdqnrfdocvdcxepc();
         bprnrggxkjavxdbroxw esp = bprnrggxkjavxdbroxw.bvazrrsbjmxoignupan();
         if (nt != null && nt.blnkycjhotsdbmeggss() && nt.btaomodwytqnozbssan(player)
            || esp != null && !esp.bwyhhlsrdzkmlsrmhws() && esp.befdkyxdvwlsgqbwruu(player)) {
            cir.setReturnValue(false);
         }
      }
   }
}
