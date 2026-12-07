package com.bulletclient.client.util;

public final class buwpkpwkomhfqyhgzns {
   private buwpkpwkomhfqyhgzns() {
   }

   public static buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr bszckwcugsbsuzhekpq(double var0, double var2, double var4) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4)) {
         double var6 = Math.hypot(var0, var2);
         double var8 = Math.hypot(var6, var4);
         if (var8 < 1.0E-9) {
            return null;
         } else if (var6 <= var8 * 1.0E-6) {
            return var4 < 0.0 ? new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(0.0, -1.0) : null;
         } else {
            return new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(var0 / var6, var2 / var6);
         }
      } else {
         return null;
      }
   }

   public static buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var0, double var1, double var3, double var5, double var7
   ) {
      if (var0 != null
         && Double.isFinite(var0.x())
         && Double.isFinite(var0.y())
         && Double.isFinite(var1)
         && !(var1 < 0.0)
         && Double.isFinite(var3)
         && !(var3 <= 0.0)
         && Double.isFinite(var5)
         && !(var5 <= 0.0)
         && Double.isFinite(var7)
         && !(var7 <= 0.0)) {
         double var9 = Math.hypot(var0.x(), var0.y());
         if (var9 < 1.0E-9) {
            return null;
         } else {
            double var11 = var0.x() / var9;
            double var13 = var0.y() / var9;
            buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var15 = new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(var11 * (var1 + var3), var13 * (var1 + var3));
            buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var16 = new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(
               var11 * var1 - var13 * var3 * 0.55, var13 * var1 + var11 * var3 * 0.55
            );
            buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var17 = new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(
               var11 * var1 + var13 * var3 * 0.55, var13 * var1 - var11 * var3 * 0.55
            );
            double var18 = Math.max(Math.abs(var15.x()), Math.max(Math.abs(var16.x()), Math.abs(var17.x())));
            double var20 = Math.max(Math.abs(var15.y()), Math.max(Math.abs(var16.y()), Math.abs(var17.y())));
            double var22 = Math.min(1.0, Math.min(var18 > 0.0 ? var5 / var18 : 1.0, var20 > 0.0 ? var7 / var20 : 1.0));
            return new buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv(
               bkctflqpmnptkckehdv(var15, var22), bkctflqpmnptkckehdv(var16, var22), bkctflqpmnptkckehdv(var17, var22)
            );
         }
      } else {
         return null;
      }
   }

   public static buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      double var0, double var2, double var4, buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var6
   ) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && var4 < 0.0
         && Math.hypot(var0, var2) <= Math.hypot(Math.hypot(var0, var2), var4) * 1.0E-4
         && var6 != null
         && Double.isFinite(var6.x)
         && Double.isFinite(var6.y)) {
         double var7 = Math.hypot(var6.x, var6.y);
         if (var7 > 1.0E-9) {
            return new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(var6.x / var7, var6.y / var7);
         }
      }

      return bszckwcugsbsuzhekpq(var0, var2, var4);
   }

   public static buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var0, double var1, double var3, double var5, double var7, double var9
   ) {
      if (var0 != null
         && Double.isFinite(var1)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var9)
         && Double.isFinite(var7)
         && !(var1 <= 0.0)
         && !(var3 <= 0.0)
         && !(var5 < 0.0)
         && !(var9 < 0.0)
         && !(var7 <= 0.0)) {
         double var11 = var1 * 0.5 - var5 - var9 * 0.5;
         double var13 = var3 * 0.5 - var5 - var9 * 0.5;
         if (!(var11 <= 0.0) && !(var13 <= 0.0)) {
            double var15 = Math.hypot(var0.x, var0.y);
            if (Double.isFinite(var15) && !(var15 < 1.0E-9)) {
               double var17 = var0.x / var15;
               double var19 = var0.y / var15;
               double var21 = 1.0 / Math.sqrt(var17 * var17 / (var11 * var11) + var19 * var19 / (var13 * var13));
               return bkctflqpmnptkckehdv(new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(var17, var19), Math.max(0.0, var21 - var7), var7, var11, var13);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr bkctflqpmnptkckehdv(buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var0, double var1) {
      return new buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr(var0.x() * var1, var0.y() * var1);
   }

   public record benumylyzzmtucdkghr(double x, double y) {
   }

   public record bkctflqpmnptkckehdv(
      buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr tip, buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr left, buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr right
   ) {
   }
}
