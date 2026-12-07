package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjjgvjuycdfylyejgkz;
import com.bulletclient.client.util.bxdxhihvtwqgjhczqsu;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class BuilderMenuCloseMixin {
   @Inject(
      method = {"method_7346"},
      at = {@At("HEAD")}
   )
   private void bullet$builderBeforeExternalClose(CallbackInfo ci) {
      if (!bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()) {
         bxdxhihvtwqgjhczqsu.bynteyvwwqyblwoeokh();
         bjjgvjuycdfylyejgkz.becvrsyrjjifqodwoha();
      }
   }
}
