package com.bulletclient.client.mixin;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1309.class})
public interface LivingEntityAccessor {
   @Accessor("field_6273")
   int bullet$getAttackStrengthTicker();

   @Invoker("method_6106")
   float bullet$getJumpPower();

   @Invoker("method_6043")
   void bullet$jumpFromGround();
}
