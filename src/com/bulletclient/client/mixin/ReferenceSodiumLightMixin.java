package com.bulletclient.client.mixin;

import com.bulletclient.client.util.sky.bssjifcbliuubueddkh;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/world/LevelSlice"},
   remap = false
)
public class ReferenceSodiumLightMixin {
   @Inject(
      method = {"method_8314", "method_8314"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0,
      remap = false
   )
   private void bullet$caveLight(class_1944 layer, class_2338 pos, CallbackInfoReturnable<Integer> cir) {
      if (layer == class_1944.field_9282) {
         cir.setReturnValue(bssjifcbliuubueddkh.bfxqezogxjgsojjjzvw(pos, cir.getReturnValueI()));
      }
   }
}
