package com.bulletclient.client.ui;

import java.util.EnumMap;
import java.util.Map;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

final class bibtpzeosqcslbgzcnv {
   private static final Map<com.bulletclient.client.module.bkctflqpmnptkckehdv, class_1799> bilevvsdrbigfsohugo = new EnumMap(
      com.bulletclient.client.module.bkctflqpmnptkckehdv.class
   );
   private static final class_1799 bhiucczutebryupamxf = new class_1799(class_1802.field_8857);

   private bibtpzeosqcslbgzcnv() {
   }

   static void benumylyzzmtucdkghr(class_332 var0, com.bulletclient.client.module.bkctflqpmnptkckehdv var1, int var2, int var3, int var4) {
      if (var4 >= 1) {
         class_1799 var5 = var1 == null ? bhiucczutebryupamxf : (class_1799)bilevvsdrbigfsohugo.get(var1);
         if (var5 != null) {
            Matrix3x2fStack var6 = var0.method_51448();
            var6.pushMatrix();

            try {
               var6.translate(var2, var3);
               var6.scale(var4 / 16.0F, var4 / 16.0F);
               var0.method_51445(var5, 0, 0);
            } finally {
               var6.popMatrix();
            }
         }
      }
   }

   static {
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT, new class_1799(class_1802.field_8465));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL, new class_1799(class_1802.field_8301));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE, new class_1799(class_1802.field_49814));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT, new class_1799(class_1802.field_8802));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.CART, new class_1799(class_1802.field_8069));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.MOVEMENT, new class_1799(class_1802.field_8833));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS, new class_1799(class_1802.field_28410));
      bilevvsdrbigfsohugo.put(com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP, new class_1799(class_1802.field_8449));
   }
}
