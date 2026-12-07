package com.bulletclient.client.mixin;

import net.minecraft.class_1676;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1676.class})
public interface ProjectileTrajectoryAccessor {
   @Accessor("field_23740")
   boolean bullet$leftOwner();
}
