package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_11683;
import net.minecraft.class_1921;
import net.minecraft.class_4588;
import net.minecraft.class_11661.class_11670;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_11683.class})
public class ChamsModelFeatureMixin {
   @ModifyVariable(
      method = {"method_73000(Lnet/minecraft/class_11661$class_11670;Lnet/minecraft/class_1921;Lnet/minecraft/class_4588;Lnet/minecraft/class_4618;Lnet/minecraft/class_4597$class_4598;)V"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_4588 bullet$gradientBuffer(class_4588 buffer, @Local(argsOnly = true) class_11670<?> submit, @Local(argsOnly = true) class_1921 renderType) {
      return submit.comp_4506() instanceof bobizisocmaoizclpec state ? bjribsytoelitunvykw.bkctflqpmnptkckehdv(renderType, buffer, state) : buffer;
   }
}
