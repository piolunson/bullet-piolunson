package com.bulletclient.client.mixin;

import com.bulletclient.client.util.cart.bdyoawrbljahdmcyqqi;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class ReferenceCartInputMixin {
   @Inject(
      method = {"method_1508"},
      at = {@At("TAIL")},
      require = 1
   )
   private void bullet$referenceCartNativeInput(CallbackInfo ci) {
      bdyoawrbljahdmcyqqi.blmwbvaypessfybache();
   }
}
