package com.bulletclient.client.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_746.class})
public interface LocalPlayerPickInvoker {
   @Invoker("method_76763")
   static class_239 bullet$pick(class_1297 camera, double blockRange, double entityRange, float partial) {
      throw new AssertionError("Mixin invoker was not applied");
   }

   @Invoker("method_76764")
   static class_239 bullet$filterHitResult(class_239 hit, class_243 eye, double blockRange) {
      throw new AssertionError("Mixin invoker was not applied");
   }
}
