package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw;
import com.bulletclient.client.util.bxjghkznnnepmfnhrcp;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_2960;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1007.class})
public class AvatarRendererMixin {
   @Unique
   private static final class_2960 BULLET$FLAT_SKIN = class_2960.method_60655("bullet-client", "textures/white.png");

   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      at = {@At("TAIL")}
   )
   private void bullet$replaceGameNameplate(class_11890 avatar, class_10055 state, float partialTick, CallbackInfo ci) {
      if (avatar instanceof class_742 player) {
         bprnrggxkjavxdbroxw esp = bprnrggxkjavxdbroxw.bvazrrsbjmxoignupan();
         if (esp != null && esp.bwyhhlsrdzkmlsrmhws() && esp.befdkyxdvwlsgqbwruu(player)) {
            state.field_53337 = null;
            state.field_53525 = null;
            state.field_53338 = null;
         }
      }
   }

   @Inject(
      method = {"method_4216(Lnet/minecraft/class_10055;)Lnet/minecraft/class_2960;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$flatSkin(class_10055 state, CallbackInfoReturnable<class_2960> cir) {
      if (bxjghkznnnepmfnhrcp.bzczwtgioeqvyxrgpkr()) {
         cir.setReturnValue(BULLET$FLAT_SKIN);
      }
   }
}
