package com.bulletclient.client.mixin;

import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1747.class})
public interface BlockItemPlacementAccessor {
   @Invoker("method_7707")
   class_2680 bullet$nativePlacementState(class_1750 var1);
}
