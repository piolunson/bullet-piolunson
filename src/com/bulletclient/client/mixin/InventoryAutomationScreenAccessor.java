package com.bulletclient.client.mixin;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_465.class})
public interface InventoryAutomationScreenAccessor {
   @Accessor("field_2787")
   class_1735 inventoryAutomation$hoveredSlot();
}
