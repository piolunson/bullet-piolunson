package com.bulletclient.client.mixin.accessor;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_465.class})
public interface ContainerScreenAccessor {
   @Invoker("method_64240")
   class_1735 bullet$getHoveredSlot(double var1, double var3);
}
