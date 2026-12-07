package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.render.bhvdvppnlbjgaonttre;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_1140.class_11518;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1140.class})
public class SoundManagerMixin {
   @Inject(
      method = {"method_4854(Lnet/minecraft/class_1113;)Lnet/minecraft/class_1140$class_11518;"},
      at = {@At("HEAD")}
   )
   private void bullet$soundEsp(class_1113 sound, CallbackInfoReturnable<class_11518> cir) {
      bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv(sound);
   }
}
