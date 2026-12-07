package com.bulletclient.client.util;

import java.util.function.Function;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_5542;

public final class bimobfjadcpavqmkrgb {
   private bimobfjadcpavqmkrgb() {
   }

   public static int[] bkctflqpmnptkckehdv(class_2338 var0, Function<class_2338, class_2680> var1) {
      int[] var2 = new int[6];

      for (class_2350 var6 : class_2350.values()) {
         var2[var6.ordinal()] = bkctflqpmnptkckehdv((class_2680)var1.apply(var0.method_10093(var6)), var6);
      }

      return var2;
   }

   public static int bkctflqpmnptkckehdv(class_2680 var0, class_2350 var1) {
      if (var0 == null) {
         return -1;
      } else {
         byte var2;
         if (var0.method_27852(class_2246.field_27164)) {
            var2 = 1;
         } else if (var0.method_27852(class_2246.field_27163)) {
            var2 = 2;
         } else if (var0.method_27852(class_2246.field_27162)) {
            var2 = 3;
         } else {
            if (!var0.method_27852(class_2246.field_27161)) {
               return 0;
            }

            var2 = 4;
         }

         return var0.method_11654(class_5542.field_27087) == var1 ? var2 : 0;
      }
   }
}
