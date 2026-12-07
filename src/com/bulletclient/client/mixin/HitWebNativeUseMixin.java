package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.befdkyxdvwlsgqbwruu;
import com.bulletclient.client.util.beoczkrztkeqinsydnn;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_310.class},
   priority = 500
)
public abstract class HitWebNativeUseMixin {
   @Shadow
   private int field_1752;

   @Inject(
      method = {"method_1508"},
      at = {@At("TAIL")}
   )
   private void hitweb$nativeUseFrame(CallbackInfo ci) {
      befdkyxdvwlsgqbwruu module = befdkyxdvwlsgqbwruu.bskxqpzieiaitnjkjgn();
      if (module != null) {
         long before = module.bvddehsunpkfmcwchlq();

         try {
            module.bpsbszsfilaibrjmqxe(this.field_1752);
         } finally {
            this.field_1752 = beoczkrztkeqinsydnn.bxdqzobyltkxlokvcvp(this.field_1752, module.bvddehsunpkfmcwchlq() != before);
         }
      }
   }
}
