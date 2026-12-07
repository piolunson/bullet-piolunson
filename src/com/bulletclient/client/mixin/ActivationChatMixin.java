package com.bulletclient.client.mixin;

import com.bulletclient.client.Client;
import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_408.class})
public abstract class ActivationChatMixin {
   @Inject(
      method = {"method_44056"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bullet$activateWithoutRecording(String text, boolean addToHistory, CallbackInfo callback) {
      if (Client.handleActivateCommand(text)) {
         callback.cancel();
      }
   }
}
