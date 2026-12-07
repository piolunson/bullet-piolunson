package com.bulletclient.client.mixin;

import com.bulletclient.client.module.modules.donutsmp.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.util.bzymntlblsnqldtneim;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class AutoDrainUseMixin implements bzymntlblsnqldtneim {
   @Accessor("field_1752")
   @Override
   public abstract int autoDrain$rightClickDelay();

   @Accessor("field_1752")
   @Override
   public abstract void autoDrain$rightClickDelay(int var1);

   @Invoker("method_1583")
   @Override
   public abstract void autoDrain$startUseItem();

   @Inject(
      method = {"method_1508"},
      at = {@At("TAIL")}
   )
   private void bullet$autoDrainNativeUse(CallbackInfo callback) {
      bvvjsfohvxmiundfxqx module = bvvjsfohvxmiundfxqx.bcdbmwljwetuvaxhkho();
      if (module != null) {
         module.bhdgvqetsdzqplrfmnx();
      }
   }
}
