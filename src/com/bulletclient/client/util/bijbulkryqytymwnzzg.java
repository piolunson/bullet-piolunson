package com.bulletclient.client.util;

import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class bijbulkryqytymwnzzg {
   private bijbulkryqytymwnzzg() {
   }

   public static class_243 bkctflqpmnptkckehdv(class_310 var0, class_243 var1) {
      class_746 var2 = var0.field_1724;
      class_638 var3 = var0.field_1687;
      if (var1 != null
         && var2 != null
         && var3 != null
         && var2.method_18376() == class_4050.field_18076
         && !var2.method_24828()
         && !var2.method_6128()
         && !var2.method_5799()
         && !var2.method_5771()
         && !var2.method_5681()
         && !var2.method_5765()
         && !var2.method_6101()
         && !var2.method_6123()
         && !var2.field_5960
         && !var2.method_31549().field_7479) {
         class_243 var4 = bhlyshbexvcyigjdcjy.btktsyzjpevueiiqpxe(var1, var2.method_18798());
         if (var4 == null) {
            return null;
         } else {
            class_238 var5 = var2.method_5829().method_18804(var4.method_1020(var1));
            return var3.method_22343(
                     class_2338.method_49637(var5.field_1323, var5.field_1322, var5.field_1321),
                     class_2338.method_49637(var5.field_1320, var5.field_1325, var5.field_1324)
                  )
                  && var3.method_8587(var2, var5)
               ? var4
               : null;
         }
      } else {
         return null;
      }
   }

   public static boolean benumylyzzmtucdkghr(class_1297 var0, class_243 var1, double var2) {
      return var0 != null
         && var1 != null
         && Double.isFinite(var1.field_1352)
         && Double.isFinite(var1.field_1351)
         && Double.isFinite(var1.field_1350)
         && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(Math.sqrt(bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var0).method_49271(var1)), var2)
         && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(Math.sqrt(var0.method_5829().method_49271(var1)), var2);
   }
}
