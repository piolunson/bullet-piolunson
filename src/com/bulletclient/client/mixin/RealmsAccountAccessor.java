package com.bulletclient.client.mixin;

import net.minecraft.class_4341;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_4341.class})
public interface RealmsAccountAccessor {
   @Accessor("field_57916")
   static class_4341 bullet$accountCurrent() {
      throw new AssertionError();
   }

   @Accessor("field_57916")
   static void bullet$accountReset(class_4341 value) {
      throw new AssertionError();
   }
}
