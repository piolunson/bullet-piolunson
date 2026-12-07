package com.bulletclient.client.mixin;

import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_304.class})
public interface AnubisFoodKeyMappingAccessor {
   @Accessor("field_1661")
   int anubis$foodClickCount();
}
