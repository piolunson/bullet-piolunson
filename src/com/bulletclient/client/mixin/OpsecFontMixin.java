package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.donutsmp.bhxqotgssmnhsolyerz;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_327.class})
public abstract class OpsecFontMixin {
   @ModifyVariable(
      method = {"method_27521(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)V", "method_71796(Ljava/lang/String;FFIZI)Lnet/minecraft/class_327$class_11465;"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private String bullet$opsecString(String text) {
      return bhxqotgssmnhsolyerz.bwneuuknicpsalbtyhj(text);
   }

   @ModifyVariable(
      method = {"method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)V"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_2561 bullet$opsecComponent(class_2561 text) {
      return bhxqotgssmnhsolyerz.bhchzcpptyvoksmewkr(text);
   }

   @ModifyVariable(
      method = {"method_22942(Lnet/minecraft/class_5481;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)V", "method_37296(Lnet/minecraft/class_5481;FFIILorg/joml/Matrix4f;Lnet/minecraft/class_4597;I)V", "method_71795(Lnet/minecraft/class_5481;FFIZZI)Lnet/minecraft/class_327$class_11465;"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_5481 bullet$opsecSequence(class_5481 text) {
      return bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(text);
   }
}
