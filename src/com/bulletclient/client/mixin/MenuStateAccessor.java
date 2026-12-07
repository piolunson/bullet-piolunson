package com.bulletclient.client.mixin;

import java.util.List;
import net.minecraft.class_11246;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_11246.class})
public interface MenuStateAccessor {
   @Accessor("field_60043")
   List<?> bullet$menuStrata();
}
