package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bsxubcxqdnuuobulofm;
import net.minecraft.class_3944;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class ChestStealAuraReceiptMixin {
   @Inject(
      method = {"method_17587"},
      at = {@At("TAIL")}
   )
   private void bullet$chestAuraMenu(class_3944 packet, CallbackInfo callback) {
      bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(this, packet.method_17592());
   }
}
