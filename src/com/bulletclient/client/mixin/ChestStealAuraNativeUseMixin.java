package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bsxubcxqdnuuobulofm;
import com.bulletclient.client.util.bhuxhnxxrbwerwqeisb;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_310.class},
   priority = 500
)
public abstract class ChestStealAuraNativeUseMixin {
   @Shadow
   private int field_1752;

   @Inject(
      method = {"method_1508"},
      at = {@At("TAIL")}
   )
   private void bullet$chestAuraUse(CallbackInfo callback) {
      bsxubcxqdnuuobulofm module = bsxubcxqdnuuobulofm.babzxohpdrxekpgtdsx();
      if (module != null) {
         long before = module.bvddehsunpkfmcwchlq();

         try {
            module.bpsbszsfilaibrjmqxe(this.field_1752);
         } finally {
            this.field_1752 = bhuxhnxxrbwerwqeisb.bhchzcpptyvoksmewkr(this.field_1752, module.bvddehsunpkfmcwchlq() != before);
         }
      }
   }

   @Inject(
      method = {"method_1583"},
      at = {@At("HEAD")}
   )
   private void bullet$chestAuraManualUse(CallbackInfo callback) {
      bsxubcxqdnuuobulofm.brjxdrjsopstoohpybn();
   }

   @Inject(
      method = {"method_1536"},
      at = {@At("HEAD")}
   )
   private void bullet$chestAuraManualAttack(CallbackInfoReturnable<Boolean> callback) {
      bsxubcxqdnuuobulofm.brjxdrjsopstoohpybn();
   }
}
