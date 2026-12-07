package com.bulletclient.client.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2940;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1297.class})
public interface ReferenceSpearEntityFlagsAccessor {
   @Accessor("field_5990")
   static class_2940<Byte> bullet$sharedFlagsId() {
      throw new AssertionError("Mixin accessor");
   }
}
