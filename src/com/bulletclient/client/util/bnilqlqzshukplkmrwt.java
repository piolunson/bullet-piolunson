package com.bulletclient.client.util;

public final class bnilqlqzshukplkmrwt {
   public static final double bmwftuzcbmqflrxrlqs = 0.6;

   private bnilqlqzshukplkmrwt() {
   }

   public static double bmwotcneisoiblmrzis(double var0) {
      return Double.isFinite(var0) && !(var0 <= 0.0) ? Math.min(var0, 0.6) : 0.0;
   }

   public static bnilqlqzshukplkmrwt.bkctflqpmnptkckehdv bvvjsfohvxmiundfxqx(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12
   ) {
      return bfxqezogxjgsojjjzvw(var0, var0, var2, var4, var6, var8, var10, var12);
   }

   public static bnilqlqzshukplkmrwt.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14
   ) {
      if (!brtrqdjaojhkiehriqq(var4, var6, var8, var10, var12, var14)) {
         return null;
      } else {
         double var16 = bmwotcneisoiblmrzis(var0);
         double var18 = bmwotcneisoiblmrzis(var2);
         double var20 = var4 - var16;
         double var22 = var6 - var18;
         double var24 = var8 - var16;
         double var26 = var10 + var16;
         double var28 = var12 + var18;
         double var30 = var14 + var16;
         return !brtrqdjaojhkiehriqq(var20, var22, var24, var26, var28, var30)
            ? null
            : new bnilqlqzshukplkmrwt.bkctflqpmnptkckehdv(var20, var22, var24, var26, var28, var30);
      }
   }

   public static boolean brtrqdjaojhkiehriqq(double var0, double var2, double var4, double var6, double var8, double var10) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10)
         && var0 <= var6
         && var2 <= var8
         && var4 <= var10;
   }

   public record bkctflqpmnptkckehdv(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
   }
}
