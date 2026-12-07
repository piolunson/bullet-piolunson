package com.bulletclient.client.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_310.class})
public interface MinecraftUseAccessor {
   @Accessor("field_1752")
   int bullet$getRightClickDelay();

   @Accessor("field_1752")
   void bullet$setRightClickDelay(int var1);
}
