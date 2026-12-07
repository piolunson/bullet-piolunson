package com.bulletclient.client.mixin;

import java.util.concurrent.CompletableFuture;
import net.minecraft.class_8647;
import net.minecraft.class_8647.class_8648;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_8647.class})
public interface RealmsAvailabilityAccountAccessor {
   @Accessor("field_45183")
   static CompletableFuture<class_8648> bullet$accountCurrent() {
      throw new AssertionError();
   }

   @Accessor("field_45183")
   static void bullet$accountReset(CompletableFuture<class_8648> value) {
      throw new AssertionError();
   }
}
