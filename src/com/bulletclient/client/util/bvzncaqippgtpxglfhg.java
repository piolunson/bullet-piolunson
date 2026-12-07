package com.bulletclient.client.util;

import java.util.TreeMap;
import net.minecraft.class_2470;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_7923;

public final class bvzncaqippgtpxglfhg {
   private bvzncaqippgtpxglfhg() {
   }

   public static bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var0, int var1) {
      return bblkobqyldmotsdsxjm.bkctflqpmnptkckehdv(var0, var1, bvzncaqippgtpxglfhg::bdyoawrbljahdmcyqqi);
   }

   private static String bdyoawrbljahdmcyqqi(String var0, int var1) {
      class_2680 var2 = bmsiagvvqmtpsklemjm.bvkoqxjmaylrctwytgg(var0);

      for (int var3 = 0; var3 < var1; var3++) {
         var2 = var2.method_26186(class_2470.field_11463);
      }

      TreeMap var6 = new TreeMap();

      for (class_2769 var5 : var2.method_28501()) {
         var6.put(var5.method_11899(), bkctflqpmnptkckehdv(var2, var5));
      }

      String var7 = class_7923.field_41175.method_10221(var2.method_26204()).toString();
      return var6.isEmpty()
         ? var7
         : var7 + "[" + String.join(",", var6.entrySet().stream().map(var0x -> (String)var0x.getKey() + "=" + (String)var0x.getValue()).toList()) + "]";
   }

   private static <T extends Comparable<T>> String bkctflqpmnptkckehdv(class_2680 var0, class_2769<T> var1) {
      return var1.method_11901(var0.method_11654(var1));
   }
}
