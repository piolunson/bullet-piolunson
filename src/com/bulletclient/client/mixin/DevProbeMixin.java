package com.bulletclient.client.mixin;

import com.bulletclient.client.util.btugstcvpxyabfnqala;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public class DevProbeMixin {
   @Inject(
      method = {"method_1574()V"},
      at = {@At("HEAD")}
   )
   private void bullet$devProbeTick(CallbackInfo ci) {
      btugstcvpxyabfnqala.bhqlegnsmdmcsitwauk();
      btugstcvpxyabfnqala.bryrhwnrjyciyljqfqb("head");
   }
}
