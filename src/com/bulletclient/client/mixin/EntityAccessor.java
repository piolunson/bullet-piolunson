package com.bulletclient.client.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1297.class})
public interface EntityAccessor {
   @Accessor("field_22467")
   class_243 bullet$getPosition();

   @Accessor("field_22467")
   void bullet$setPosition(class_243 var1);

   @Accessor("field_6005")
   class_238 bullet$getBoundingBox();

   @Accessor("field_6005")
   void bullet$setBoundingBox(class_238 var1);

   @Invoker("method_31482")
   void bullet$unsetRemoved();
}
