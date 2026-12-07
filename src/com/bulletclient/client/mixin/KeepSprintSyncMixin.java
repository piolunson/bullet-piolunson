package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.combat.bimobfjadcpavqmkrgb;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class KeepSprintSyncMixin {
   @Shadow
   private boolean field_3919;

   @Inject(
      method = {"method_46742()V"},
      at = {@At("RETURN")},
      require = 1
   )
   private void bullet$observeNativeSprintSync(CallbackInfo ci) {
      bimobfjadcpavqmkrgb keepSprint = bimobfjadcpavqmkrgb.blbcgyapiuyhvtglila();
      if (keepSprint != null && keepSprint.blnkycjhotsdbmeggss()) {
         keepSprint.benumylyzzmtucdkghr(this, this.field_3919);
      }
   }
}
