package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bmgwuanjoyyjunrgrbg;
import com.bulletclient.client.util.brtrqdjaojhkiehriqq;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import net.minecraft.class_1684;
import net.minecraft.class_2604;
import net.minecraft.class_2708;
import net.minecraft.class_2716;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class PearlEvidenceMixin {
   @Inject(
      method = {"method_11112"},
      at = {@At("TAIL")}
   )
   private void bullet$pearlAdded(class_2604 packet, CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      if (mc.method_18854() && mc.field_1724 != null && mc.field_1687 != null && this == mc.method_1562()) {
         if (mc.field_1687.method_8469(packet.method_11167()) instanceof class_1684 pearl
            && (pearl.method_24921() == mc.field_1724 || packet.method_11166() != 0 && packet.method_11166() == mc.field_1724.method_5628())) {
            bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd
               .bkctflqpmnptkckehdv(
                  mc.field_1724,
                  mc.field_1687,
                  pearl.method_5628(),
                  new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(pearl.method_23317(), pearl.method_23318(), pearl.method_23321()),
                  false,
                  mc.field_1724.field_6012
               );
         }
      }
   }

   @Inject(
      method = {"method_11095"},
      at = {@At("HEAD")}
   )
   private void bullet$pearlRemoved(class_2716 packet, CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      if (mc.method_18854() && mc.field_1724 != null && mc.field_1687 != null && this == mc.method_1562()) {
         IntListIterator var4 = packet.method_36548().iterator();

         while (var4.hasNext()) {
            int id = (Integer)var4.next();
            if (mc.field_1687.method_8469(id) instanceof class_1684 pearl
               && (pearl.method_24921() == mc.field_1724 || bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd.btktsyzjpevueiiqpxe(mc.field_1724, mc.field_1687, id))) {
               bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd
                  .bkctflqpmnptkckehdv(
                     mc.field_1724,
                     mc.field_1687,
                     id,
                     new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(pearl.method_23317(), pearl.method_23318(), pearl.method_23321()),
                     true,
                     mc.field_1724.field_6012
                  );
            }
         }
      }
   }

   @Inject(
      method = {"method_11157"},
      at = {@At("TAIL")}
   )
   private void bullet$pearlPosition(class_2708 packet, CallbackInfo ci) {
      class_310 mc = class_310.method_1551();
      if (mc.method_18854() && mc.field_1724 != null && mc.field_1687 != null && this == mc.method_1562() && !mc.field_1724.method_5765()) {
         bmgwuanjoyyjunrgrbg.blcudhkgkfvnwanfbrd
            .bkctflqpmnptkckehdv(
               mc.field_1724,
               mc.field_1687,
               mc.field_1724.field_6012,
               new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321())
            );
      }
   }
}
