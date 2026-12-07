package com.bulletclient.client.mixin;

import com.bulletclient.client.ui.bowcxqfcmiqxuqqpbbc;
import net.minecraft.class_11245;
import net.minecraft.class_11246;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_11246.class})
public abstract class HudGuiItemCaptureMixin {
   @Inject(
      method = {"method_70920"},
      at = {@At("HEAD")}
   )
   private void bullet$captureHudItemOpacity(class_11245 state, CallbackInfo ci) {
      bowcxqfcmiqxuqqpbbc.biwzzcptwarlwsbpttu(state);
   }
}
