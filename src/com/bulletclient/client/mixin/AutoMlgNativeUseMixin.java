package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_310.class},
   priority = 500
)
public abstract class AutoMlgNativeUseMixin {
   @Inject(
      method = {"method_1508"},
      at = {@At("TAIL")}
   )
   private void autoMlg$nativeUse(CallbackInfo callback) {
      bkctflqpmnptkckehdv module = bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      if (module != null) {
         MinecraftUseAccessor input = (MinecraftUseAccessor)this;
         long before = module.bvddehsunpkfmcwchlq();

         try {
            module.bpsbszsfilaibrjmqxe(input.bullet$getRightClickDelay());
         } finally {
            if (module.bvddehsunpkfmcwchlq() != before) {
               input.bullet$setRightClickDelay(4);
            }
         }
      }
   }
}
