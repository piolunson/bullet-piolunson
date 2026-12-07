package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.misc.brtrqdjaojhkiehriqq;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import net.minecraft.class_2561;
import net.minecraft.class_338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_338.class})
public class HideNickChatMixin {
   @ModifyVariable(
      method = {"method_44811(Lnet/minecraft/class_2561;Lnet/minecraft/class_7469;Lnet/minecraft/class_7591;)V"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private class_2561 bullet$hideNick(class_2561 message) {
      bbcajhubpjjjivgrnqs.bhxqotgssmnhsolyerz(message);
      return brtrqdjaojhkiehriqq.bpqnqpznrivyxutnemv() ? brtrqdjaojhkiehriqq.btktsyzjpevueiiqpxe(message) : message;
   }
}
