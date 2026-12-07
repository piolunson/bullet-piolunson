package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1921;
import net.minecraft.class_9801;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({class_1921.class})
public class ChamsRenderTypeMixin {
   @WrapMethod(
      method = {"method_60895(Lnet/minecraft/class_9801;)V"}
   )
   private void bullet$isolatedTarget(class_9801 mesh, Operation<Void> original) {
      class_1921 type = (class_1921)this;
      if (!bjribsytoelitunvykw.bkctflqpmnptkckehdv(type)) {
         original.call(new Object[]{mesh});
      } else {
         bjribsytoelitunvykw.bkctflqpmnptkckehdv(type, mesh, () -> original.call(new Object[]{mesh}));
      }
   }
}
