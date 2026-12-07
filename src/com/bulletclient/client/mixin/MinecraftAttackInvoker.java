package com.bulletclient.client.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface MinecraftAttackInvoker {
   @Invoker("method_1536")
   boolean bullet$invokeStartAttack();

   @Invoker("method_1583")
   void bullet$invokeStartUseItem();
}
