package com.bulletclient.client.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_636.class})
public interface MultiPlayerGameModeAccessor {
   @Invoker("method_2911")
   void bullet$ensureHasSentCarriedItem();

   @Accessor("field_3721")
   int bullet$getCarriedIndex();

   @Accessor("field_3714")
   class_2338 bullet$getDestroyBlockPos();
}
