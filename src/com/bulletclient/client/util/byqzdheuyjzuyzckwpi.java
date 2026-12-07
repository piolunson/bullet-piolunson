package com.bulletclient.client.util;

import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7924;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_6880.class_6883;

public final class byqzdheuyjzuyzckwpi {
   private static final class_1304[] beyzlkkkbjyiltwcmvm = new class_1304[]{
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166
   };

   private byqzdheuyjzuyzckwpi() {
   }

   public static double bkctflqpmnptkckehdv(class_1799 var0, class_1304 var1, class_6880<class_1320> var2) {
      if (var0 != null && !var0.method_7960()) {
         double[] var3 = new double[]{0.0};
         var0.method_57354(var1, (var2x, var3x) -> {
            if (var2x == var2) {
               if (var3x.comp_2450() == class_1323.field_6328) {
                  var3[0] += var3x.comp_2449();
               }
            }
         });
         return var3[0];
      } else {
         return 0.0;
      }
   }

   public static int bkctflqpmnptkckehdv(class_1799 var0, class_5321<class_1887> var1, class_1937 var2) {
      if (var0 != null && !var0.method_7960() && var2 != null) {
         try {
            class_6883 var3 = var2.method_30349().method_30530(class_7924.field_41265).method_46747(var1);
            return class_1890.method_8225(var3, var0);
         } catch (Throwable var4) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public static float bkctflqpmnptkckehdv(class_1799 var0, class_1937 var1) {
      int var2 = bkctflqpmnptkckehdv(var0, class_1893.field_9118, var1);
      return var2 <= 0 ? 0.0F : 0.5F * var2 + 0.5F;
   }

   public static float benumylyzzmtucdkghr(class_1799 var0, class_1937 var1) {
      return -0.15F * bkctflqpmnptkckehdv(var0, class_1893.field_50158, var1);
   }

   public static float bhvdvppnlbjgaonttre(class_1309 var0) {
      return bkctflqpmnptkckehdv(var0, class_5134.field_23724);
   }

   public static float bylqppvrivjcegolaag(class_1309 var0) {
      return bkctflqpmnptkckehdv(var0, class_5134.field_23725);
   }

   private static float bkctflqpmnptkckehdv(class_1309 var0, class_6880<class_1320> var1) {
      if (var0 == null) {
         return 0.0F;
      } else {
         double var2 = 0.0;

         for (class_1304 var7 : beyzlkkkbjyiltwcmvm) {
            var2 += bkctflqpmnptkckehdv(var0.method_6118(var7), var7, var1);
         }

         double var9 = 0.0;

         try {
            var9 = var0.method_45325(var1);
         } catch (Throwable var8) {
         }

         return (float)Math.max(var2, var9);
      }
   }

   public static float bkctflqpmnptkckehdv(class_1309 var0, class_1799 var1, class_1937 var2) {
      if (var0 == null || var1 == null || !var1.method_31574(class_1802.field_49814)) {
         return 0.0F;
      } else if (var0.method_6128()) {
         return 0.0F;
      } else {
         double var3 = var0.field_6017;
         if (var3 <= 1.5) {
            return 0.0F;
         } else {
            double var5;
            if (var3 <= 3.0) {
               var5 = 4.0 * var3;
            } else if (var3 <= 8.0) {
               var5 = 12.0 + 2.0 * (var3 - 3.0);
            } else {
               var5 = 22.0 + (var3 - 8.0);
            }

            int var7 = bkctflqpmnptkckehdv(var1, class_1893.field_50157, var2);
            return (float)(var5 + 0.5 * var7 * var3);
         }
      }
   }

   public static float bsxubcxqdnuuobulofm(float var0, float var1, float var2, float var3) {
      if (var0 <= 0.0F) {
         return 0.0F;
      } else {
         float var4 = 2.0F + var2 / 4.0F;
         float var5 = class_3532.method_15363(var1 - var0 / var4, var1 * 0.2F, 20.0F);
         float var6 = class_3532.method_15363(var5 / 25.0F + var3, 0.0F, 1.0F);
         return var0 * (1.0F - var6);
      }
   }

   public static float bkctflqpmnptkckehdv(float var0, float var1, boolean var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = var1 * var3;
      float var9 = var0 * (0.2F + var1 * var1 * 0.8F);
      var9 += var4;
      if (var2) {
         var9 *= 1.5F;
      }

      return bsxubcxqdnuuobulofm(var9 + var8, var5, var6, var7);
   }
}
