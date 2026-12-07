package com.bulletclient.client.util;

import net.minecraft.class_10185;

public final class bdfzwhievrfwaznlkmt {
   private bdfzwhievrfwaznlkmt() {
   }

   public static class_10185 bkctflqpmnptkckehdv(class_10185 var0, double var1, double var3, double var5) {
      btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv var7 = btaeezyvjthnyopwyhc.benumylyzzmtucdkghr(
         var1, var3, var0.comp_3159(), var0.comp_3160(), var0.comp_3161(), var0.comp_3162()
      );
      return new class_10185(var7.forward(), var7.backward(), var7.left(), var7.right(), var0.comp_3163(), var0.comp_3164(), var0.comp_3165());
   }

   public static boolean bprnrggxkjavxdbroxw(double var0, double var2, double var4) {
      if (Double.isFinite(var0 + var2 + var4) && !(var4 <= 0.0)) {
         double var6 = bxqaqxbggecehklvviz(var2 - var0);
         return Math.abs(var6 - Math.rint(var6 / 45.0) * 45.0) <= Math.max(0.001, var4 * 1.001 + 1.0E-4);
      } else {
         return false;
      }
   }

   public static bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var0, double var2, double var4, int var6, int var7, int var8, int var9, int var10, int var11, double var12, double var14, int var16, boolean var17
   ) {
      if (Double.isFinite(var0 + var2 + var4 + var12 + var14) && Math.abs(var9) + Math.abs(var10) + Math.abs(var11) == 1) {
         bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv var18 = null;
         double var19 = Double.POSITIVE_INFINITY;

         for (int var21 = 0; var21 < 8; var21++) {
            bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv var22 = benumylyzzmtucdkghr(
               var0, var2, var4, var6, var7, var8, var9, var10, var11, var12, var14, var21, var17
            );
            if (var22 != null) {
               if (var21 == var16) {
                  return var22;
               }

               double var23 = Math.abs(bxqaqxbggecehklvviz(var22.yaw() - var14));
               if (var23 < var19) {
                  var19 = var23;
                  var18 = var22;
               }
            }
         }

         return var18;
      } else {
         return null;
      }
   }

   public static bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv benumylyzzmtucdkghr(
      double var0, double var2, double var4, int var6, int var7, int var8, int var9, int var10, int var11, double var12, double var14, int var16, boolean var17
   ) {
      if (var16 >= 0 && var16 < 8 && Double.isFinite(var0 + var2 + var4 + var12 + var14) && Math.abs(var9) + Math.abs(var10) + Math.abs(var11) == 1) {
         double var18 = var14 + bxqaqxbggecehklvviz(var12 + var16 * 45 - var14);
         double var20 = -Math.sin(Math.toRadians(var18));
         double var22 = Math.cos(Math.toRadians(var18));
         double var24;
         if (var10 == 1) {
            double var40 = var2 - (var7 + 1);
            if (var40 <= 0.0) {
               return null;
            }

            var24 = var17 ? 75.6 : 90.0;
            double var41 = var17 ? var40 / Math.tan(Math.toRadians(var24)) : 0.0;
            double var42 = var0 + var20 * var41;
            double var43 = var4 + var22 * var41;
            if (var42 < var6 + 0.02 || var42 > var6 + 0.98 || var43 < var8 + 0.02 || var43 > var8 + 0.98) {
               return null;
            }
         } else {
            if (var10 != 0) {
               return null;
            }

            double var26 = var9 > 0 ? Math.max(var0, var6 + 1.001) : (var9 < 0 ? Math.min(var0, var6 - 0.001) : var0);
            double var28 = var11 > 0 ? Math.max(var4, var8 + 1.001) : (var11 < 0 ? Math.min(var4, var8 - 0.001) : var4);
            double var30 = var20 * var9 + var22 * var11;
            if (var30 >= -1.0E-8) {
               return null;
            }

            double var32 = ((var6 + 0.5 + var9 * 0.5 - var26) * var9 + (var8 + 0.5 + var11 * 0.5 - var28) * var11) / var30;
            if (var32 <= 0.0) {
               return null;
            }

            double var34 = var26 + var20 * var32;
            double var36 = var28 + var22 * var32;
            if (var9 == 0 && (var34 < var6 - 0.001 || var34 > var6 + 1.001) || var11 == 0 && (var36 < var8 - 0.001 || var36 > var8 + 1.001)) {
               return null;
            }

            var24 = var17 ? 75.6 : Math.toDegrees(Math.atan2(var2 - var7 - 0.5, var32));
            double var38 = ((var6 + 0.5 + var9 * 0.5 - var0) * var9 + (var8 + 0.5 + var11 * 0.5 - var4) * var11) / var30;
            if (var17
               && var38 > 0.0
               && (var2 - Math.tan(Math.toRadians(var24)) * var38 < var7 + 0.08 || var2 - Math.tan(Math.toRadians(var24)) * var38 > var7 + 0.92)) {
               var24 = Math.toDegrees(Math.atan2(var2 - var7 - 0.5, var38));
            }

            if (var24 <= 0.0 || var24 > 90.0) {
               return null;
            }
         }

         return new bdfzwhievrfwaznlkmt.bkctflqpmnptkckehdv(var18, var24, var16);
      } else {
         return null;
      }
   }

   public static double bxqaqxbggecehklvviz(double var0) {
      return var0 - Math.floor((var0 + 180.0) / 360.0) * 360.0;
   }

   public record bkctflqpmnptkckehdv(double yaw, double pitch, int offset) {
   }
}
