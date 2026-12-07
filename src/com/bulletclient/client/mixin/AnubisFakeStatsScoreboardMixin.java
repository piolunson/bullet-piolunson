package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.module.impl.misc.bvgzgwrclrwtmyyzdmz;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_8646;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin({class_269.class})
public abstract class AnubisFakeStatsScoreboardMixin {
   @Inject(
      method = {"method_1158"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void anubis$fakeSidebar(class_8646 slot, class_266 objective, CallbackInfo ci) {
      if (bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv((class_269)this, slot, objective)) {
         ci.cancel();
      }
   }
}
