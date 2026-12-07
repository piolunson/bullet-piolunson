package com.bulletclient.client.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_746.class})
public interface LocalPlayerSentStateAccessor {
   @Accessor("field_54156")
   class_10185 bullet$getLastSentInput();

   @Accessor("field_3919")
   boolean bullet$getWasSprinting();

   @Accessor("field_3920")
   boolean bullet$getLastOnGround();
}
