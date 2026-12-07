package com.bulletclient.client.mixin;

import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_765.class})
public interface StreamProofLightTextureAccessor {
   @Accessor("field_21528")
   float bullet$getTorchFlicker();

   @Accessor("field_21528")
   void bullet$setTorchFlicker(float var1);
}
