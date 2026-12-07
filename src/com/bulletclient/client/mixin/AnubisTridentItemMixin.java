package com.bulletclient.client.mixin;

import com.bulletclient.client.compat.anubis.module.impl.misc.bhxqotgssmnhsolyerz;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1835;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Environment(EnvType.CLIENT)
@Mixin({class_1835.class})
public abstract class AnubisTridentItemMixin {
   @ModifyExpressionValue(
      method = {"method_7836", "method_7840"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1657;method_5721()Z"
      )}
   )
   private boolean anubis$allowOutOfWater(boolean original) {
      return original || bhxqotgssmnhsolyerz.bpvzbdghigryjwcqbms();
   }

   @ModifyExpressionValue(
      method = {"method_7840"},
      at = {@At(
         value = "CONSTANT",
         args = {"intValue=10"}
      )}
   )
   private int anubis$scaleMinCharge(int original) {
      return bhxqotgssmnhsolyerz.bhvdvppnlbjgaonttre(original);
   }
}
