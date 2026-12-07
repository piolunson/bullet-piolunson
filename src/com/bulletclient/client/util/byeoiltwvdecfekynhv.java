package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.IntFunction;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class byeoiltwvdecfekynhv {
   public static final int bbfetdbgcgaywhrytap = 5;
   private static final double bnwgwvjdlenumjqieve = 1.5;
   private static final double boipdahsnwkpgomqaqg = 0.03;
   private static final double bxryefdpdrnuetcuiov = 0.99F;
   private static final double bcbtjpiqklsmhltznpr = 0.01;
   private static final int bwxkwriiqsdmfevemod = 64;

   private byeoiltwvdecfekynhv() {
   }

   public static byeoiltwvdecfekynhv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_243 var0, class_243 var1, class_238 var2, class_243 var3, BiPredicate<class_243, class_243> var4
   ) {
      class_243 var5 = var2.method_1005();
      byeoiltwvdecfekynhv.bkctflqpmnptkckehdv var6 = null;

      for (class_243 var8 : bkctflqpmnptkckehdv(var0, var1, var2x -> var5.method_1019(var3.method_1021(var2x)), 64)) {
         int var9 = bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var8);
         if (var9 == 5) {
            return new byeoiltwvdecfekynhv.bkctflqpmnptkckehdv(var8, var9);
         }

         if (var9 > 0 && (var6 == null || var9 > var6.samplesHit())) {
            var6 = new byeoiltwvdecfekynhv.bkctflqpmnptkckehdv(var8, var9);
         }
      }

      return var6;
   }

   public static List<class_243> bkctflqpmnptkckehdv(class_243 var0, class_243 var1, IntFunction<class_243> var2, int var3) {
      class_243 var4 = ((class_243)var2.apply(0)).method_1020(var0);
      double var5 = var4.method_1033();
      double var7 = 1.0;
      double var9 = 0.0;
      double var11 = 0.0;
      double var13 = 0.0;
      ArrayList var15 = new ArrayList(2);

      for (int var16 = 1; var16 <= var3; var16++) {
         var7 *= 0.99F;
         var9 += var7;
         var11 = (var11 + 0.03) * 0.99F;
         var13 += var11;
         class_243 var17 = ((class_243)var2.apply(var16)).method_1020(var0).method_1020(var1.method_1021(var9)).method_1031(0.0, var13, 0.0);
         double var18 = var17.method_1033() - var9 * 1.5;
         if (var5 > 0.0 != var18 > 0.0) {
            double var20 = var5 / (var5 - var18);
            class_243 var22 = var4.method_35590(var17, var20).method_1029();
            if (var22.method_1027() > 0.0) {
               var15.add(var22);
            }
         }

         var4 = var17;
         var5 = var18;
      }

      return var15;
   }

   private static int bkctflqpmnptkckehdv(
      class_243 var0, class_243 var1, class_238 var2, class_243 var3, BiPredicate<class_243, class_243> var4, class_243 var5
   ) {
      if (!benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5)) {
         return 0;
      } else {
         class_243 var6 = new class_243(-var5.field_1350, 0.0, var5.field_1352).method_1029();
         if (var6.method_1027() == 0.0) {
            var6 = new class_243(1.0, 0.0, 0.0);
         }

         class_243 var7 = var6.method_1021(0.01);
         class_243 var8 = var6.method_1036(var5).method_1021(0.01);
         int var9 = 1;

         for (class_243 var13 : new class_243[]{var7, var7.method_1021(-1.0), var8, var8.method_1021(-1.0)}) {
            if (benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5.method_1019(var13).method_1029())) {
               var9++;
            }
         }

         return var9;
      }
   }

   private static boolean benumylyzzmtucdkghr(
      class_243 var0, class_243 var1, class_238 var2, class_243 var3, BiPredicate<class_243, class_243> var4, class_243 var5
   ) {
      class_243 var6 = var0;
      class_243 var7 = var5.method_1021(1.5).method_1019(var1);

      for (int var8 = 1; var8 <= 64; var8++) {
         var7 = var7.method_1031(0.0, -0.03, 0.0).method_1021(0.99F);
         class_243 var9 = var6.method_1019(var7);
         class_243 var10 = var6.method_1020(var3.method_1021(var8 - 1));
         class_243 var11 = var9.method_1020(var3.method_1021(var8));
         class_238 var12 = var2.method_1014(brdgezmvynkdlztcttg.bizixshlkorxgnejxrv(var8));
         if (var12.method_1006(var10)) {
            return true;
         }

         Optional var13 = var12.method_992(var10, var11);
         if (var13.isPresent()) {
            double var14 = var10.method_1022((class_243)var13.get()) / var10.method_1022(var11);
            return !var4.test(var6, var6.method_35590(var9, var14));
         }

         if (var4.test(var6, var9)) {
            return false;
         }

         var6 = var9;
      }

      return false;
   }

   public record bkctflqpmnptkckehdv(class_243 direction, int samplesHit) {
   }
}
