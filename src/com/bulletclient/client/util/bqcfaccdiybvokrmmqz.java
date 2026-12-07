package com.bulletclient.client.util;

import java.util.TreeSet;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class bqcfaccdiybvokrmmqz {
   private static final double bbgnzemwbekeyntluaf = 30.0;
   private static final double bueucijpfafrpadqpxf = 10.0;
   private static final int bxajilvefkzgkyupjxc = 4096;

   private bqcfaccdiybvokrmmqz() {
   }

   public static bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bqyxddazzmwxujpdztu var0, class_238 var1, class_243 var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15
   ) {
      if (var0 == null
         || var1 == null
         || var2 == null
         || var15 <= 0
         || var15 > 3
         || !bdgfbgsckizzhdrrhrw.bdratrbhkavtflktchi(var3)
         || !bnilqlqzshukplkmrwt.brtrqdjaojhkiehriqq(var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1324)
         || !Double.isFinite(var2.field_1352)
         || !Double.isFinite(var2.field_1351)
         || !Double.isFinite(var2.field_1350)
         || !bdluwaykotlusfilabl.btktsyzjpevueiiqpxe(var3, var5, var7, var9)
         || !Float.isFinite((float)var5)
         || (float)var5 <= 0.0F
         || !Float.isFinite((float)var7)
         || !Float.isFinite((float)var9)
         || !Float.isFinite((float)var11)
         || !Float.isFinite((float)var13)
         || var9 < -90.0
         || var9 > 90.0
         || var13 < -90.0
         || var13 > 90.0
         || !Double.isFinite(180.0 / var5)
         || !bvvjsfohvxmiundfxqx(var1, var2, var3, var11, var13)) {
         return null;
      } else if (bvvjsfohvxmiundfxqx(var1, var2, var3, var7, var9)) {
         return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr((float)var7, (float)var9);
      } else {
         double var16 = 6.0;
         if (bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var16, "Natural")) {
            return bkctflqpmnptkckehdv(var0, var7, var9, var11, var13, var16, var5, "Natural");
         } else {
            TreeSet var18 = new TreeSet();
            if (var5 <= var16 * 3.0 && bkctflqpmnptkckehdv(var18, var5, 1.0) && bkctflqpmnptkckehdv(var18, var5, 0.18)) {
               var18.add(10.0);

               for (double var20 : var18) {
                  if (bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var20, "Natural")) {
                     return bkctflqpmnptkckehdv(var0, var7, var9, var11, var13, var20, var5, "Natural");
                  }
               }
            }

            double var26 = Math.floor(30.0 / var5 + 1.0E-9);
            if (!(var5 > 30.0) && Double.isFinite(var26) && !(var26 > 4096.0)) {
               for (int var21 = 1; var21 <= (int)var26; var21++) {
                  double var22 = Math.min(30.0, var21 * var5);
                  double var24 = Math.min(1.6666666666666667, Math.nextUp(var22 / 18.0));
                  if (bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var7, var9, var11, var13, var15, var24, "Blatant")) {
                     return bkctflqpmnptkckehdv(var0, var7, var9, var11, var13, var24, var5, "Blatant");
                  }
               }

               return null;
            } else {
               return null;
            }
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(TreeSet<Double> var0, double var1, double var3) {
      double var5 = Math.floor(18.0 * var3 / var1) + 1.0;
      double var7 = Math.floor(30.0 * var3 / var1 + 1.0E-9);
      if (Double.isFinite(var5) && Double.isFinite(var7) && !(var7 - var5 + 1.0 > 4096.0)) {
         for (double var9 = var5; var9 <= var7; var9++) {
            double var11 = Math.min(10.0, Math.nextUp((var9 - 1.0E-9) * var1 / var3 / 3.0));
            if (var11 > 6.0) {
               var0.add(var11);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      bqyxddazzmwxujpdztu var0,
      class_238 var1,
      class_243 var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      int var15,
      double var16,
      String var18
   ) {
      bqyxddazzmwxujpdztu var19 = var0.bjkmpkumihhcmjvyqmd();
      double var20 = var7;
      double var22 = var9;

      for (int var24 = 0; var24 < var15; var24++) {
         bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var25 = var19.bkctflqpmnptkckehdv(var20, var22, var11, var13, var16, var16, var5, var18);
         bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var26 = bkctflqpmnptkckehdv(var20, var22, var25, var5);
         if (!Double.isFinite(var26.yaw())
            || !Double.isFinite(var26.pitch())
            || Math.abs(bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var26.yaw() - (float)var20)) > 30.0
            || Math.abs(var26.pitch() - (float)var22) > 30.0
            || !benumylyzzmtucdkghr(var20, var26.yaw(), var11, true)
            || !benumylyzzmtucdkghr(var22, var26.pitch(), var13, false)) {
            return false;
         }

         var20 = var26.yaw();
         var22 = var26.pitch();
         if (bvvjsfohvxmiundfxqx(var1, var2, var3, var20, var22)) {
            return true;
         }
      }

      return false;
   }

   private static bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bqyxddazzmwxujpdztu var0, double var1, double var3, double var5, double var7, double var9, double var11, String var13
   ) {
      return bkctflqpmnptkckehdv(var1, var3, var0.bkctflqpmnptkckehdv(var1, var3, var5, var7, var9, var9, var11, var13), var11);
   }

   private static bqyxddazzmwxujpdztu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      double var0, double var2, bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var4, double var5
   ) {
      if (Double.isFinite(var4.yaw()) && Double.isFinite(var4.pitch())) {
         bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var7 = benumylyzzmtucdkghr(var0, var2, var4, var5);
         return var7.equals(benumylyzzmtucdkghr(var0, var2, var7, var5)) ? var7 : new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(Double.NaN, Double.NaN);
      } else {
         return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(Double.NaN, Double.NaN);
      }
   }

   private static bqyxddazzmwxujpdztu.benumylyzzmtucdkghr benumylyzzmtucdkghr(
      double var0, double var2, bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var4, double var5
   ) {
      float var7 = (float)var0;
      float var8 = (float)var2;
      float var9 = (float)var5;
      float var10 = var7 + Math.round(class_3532.method_15393((float)var4.yaw() - var7) / var9) * var9;
      float var11 = class_3532.method_15363(var8 + Math.round(((float)var4.pitch() - var8) / var9) * var9, -90.0F, 90.0F);
      return new bqyxddazzmwxujpdztu.benumylyzzmtucdkghr(var10, var11);
   }

   private static boolean benumylyzzmtucdkghr(double var0, double var2, double var4, boolean var6) {
      double var7 = var6 ? bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var2 - var0) : var2 - var0;
      double var9 = var6 ? bqyxddazzmwxujpdztu.bxqaqxbggecehklvviz(var4 - var0) : var4 - var0;
      double var11 = Math.max(Math.ulp((float)var0), Math.ulp((float)var4));
      return var7 >= Math.min(0.0, var9) - var11 && var7 <= Math.max(0.0, var9) + var11;
   }

   private static boolean bvvjsfohvxmiundfxqx(class_238 var0, class_243 var1, double var2, double var4, double var6) {
      return var0.method_1006(var1) || var0.method_992(var1, var1.method_1019(class_243.method_1030((float)var6, (float)var4).method_1021(var2))).isPresent();
   }
}
