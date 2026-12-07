package com.bulletclient.client.mixin;

import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_746.class})
public interface LocalPlayerRotationAccessor {
   @Accessor("field_3941")
   void bullet$setYRotLast(float var1);

   @Accessor("field_3925")
   void bullet$setXRotLast(float var1);
}
