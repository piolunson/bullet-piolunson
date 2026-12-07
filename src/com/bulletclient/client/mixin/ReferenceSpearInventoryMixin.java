package com.bulletclient.client.mixin;

import com.bulletclient.client.util.spear.bkctflqpmnptkckehdv;
import com.mojang.datafixers.util.Pair;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_2739;
import net.minecraft.class_2744;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_9835;
import net.minecraft.class_2945.class_7834;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class ReferenceSpearInventoryMixin {
   private boolean referenceSpear$current() {
      class_310 mc = class_310.method_1551();
      return mc.method_18854() && mc.field_1724 != null && mc.method_1562() == this;
   }

   @Inject(
      method = {"method_11153"},
      at = {@At("TAIL")}
   )
   private void referenceSpear$content(class_2649 packet, CallbackInfo callback) {
      class_310 mc = class_310.method_1551();
      if (this.referenceSpear$current() && packet.comp_3837() == mc.field_1724.field_7498.field_7763 && packet.comp_3839().size() > 6) {
         bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(this, (class_1799)packet.comp_3839().get(6));
      }
   }

   @Inject(
      method = {"method_11109"},
      at = {@At("TAIL")}
   )
   private void referenceSpear$slot(class_2653 packet, CallbackInfo callback) {
      class_310 mc = class_310.method_1551();
      if (this.referenceSpear$current()
         && (
            packet.method_11452() == mc.field_1724.field_7498.field_7763 && packet.method_11450() == 6
               || packet.method_11452() == -2 && packet.method_11450() == 38
         )) {
         bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(this, packet.method_11449());
      }
   }

   @Inject(
      method = {"method_61188"},
      at = {@At("TAIL")}
   )
   private void referenceSpear$inventory(class_9835 packet, CallbackInfo callback) {
      if (this.referenceSpear$current() && packet.comp_2891() == 38) {
         bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(this, packet.comp_2892());
      }
   }

   @Inject(
      method = {"method_11151"},
      at = {@At("TAIL")}
   )
   private void referenceSpear$equipment(class_2744 packet, CallbackInfo callback) {
      if (this.referenceSpear$current() && packet.method_11820() == class_310.method_1551().field_1724.method_5628()) {
         for (Pair<class_1304, class_1799> entry : packet.method_30145()) {
            if (entry.getFirst() == class_1304.field_6174) {
               bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(this, (class_1799)entry.getSecond());
            }
         }
      }
   }

   @Inject(
      method = {"method_11093"},
      at = {@At("TAIL")}
   )
   private void referenceSpear$flight(class_2739 packet, CallbackInfo callback) {
      if (this.referenceSpear$current() && packet.comp_1127() == class_310.method_1551().field_1724.method_5628()) {
         int sharedFlags = ReferenceSpearEntityFlagsAccessor.bullet$sharedFlagsId().comp_2327();

         for (class_7834<?> value : packet.comp_1128()) {
            if (value.comp_1115() == sharedFlags && value.comp_1117() instanceof Byte flags && (flags & 128) == 0) {
               bkctflqpmnptkckehdv.beheuaxlkpyhciqcmqx(this);
            }
         }
      }
   }
}
