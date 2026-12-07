package com.bulletclient.client.mixin;

import net.minecraft.class_2625;
import net.minecraft.class_7743;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_7743.class})
public interface BuilderSignEditAccessor {
   @Accessor("field_40424")
   class_2625 bullet$getBuilderSign();

   @Accessor("field_40425")
   String[] bullet$getBuilderSignMessages();
}
