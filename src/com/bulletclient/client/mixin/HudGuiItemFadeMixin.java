package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.bowcxqfcmiqxuqqpbbc;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_11228;
import net.minecraft.class_11245;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11228.class})
public abstract class HudGuiItemFadeMixin {
   @ModifyArg(
      method = {"method_70887"},
      index = 11,
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11241;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_11231;Lorg/joml/Matrix3x2f;IIIIFFFFILnet/minecraft/class_8030;Lnet/minecraft/class_8030;)V"
      )
   )
   private int bullet$fadeHudItemQuad(int color, @Local(argsOnly = true) class_11245 state) {
      return bowcxqfcmiqxuqqpbbc.bgwhwihbukxgcmfkmlw(state, color);
   }

   @Inject(
      method = {"method_70892"},
      at = {@At("RETURN")}
   )
   private void bullet$releaseHudItemOpacities(CallbackInfo ci) {
      bowcxqfcmiqxuqqpbbc.bbiwmykazfvjobvykke();
   }
}
