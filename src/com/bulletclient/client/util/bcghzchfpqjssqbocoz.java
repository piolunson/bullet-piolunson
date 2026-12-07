package com.bulletclient.client.util;

public final class bcghzchfpqjssqbocoz {
   private bcghzchfpqjssqbocoz() {
   }

   public static bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0,
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var1,
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var2,
      bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var3,
      int var4,
      boolean var5
   ) {
      boolean var6 = bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var0, var1, var2, var4);
      boolean var7 = var5 && bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var0, var1, var3, var4);
      if (var6) {
         return var7 ? bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.BOTH : bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.PEARL_FIRST;
      } else {
         return var7 ? bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.WIND_FIRST : bcghzchfpqjssqbocoz.bkctflqpmnptkckehdv.NONE;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0, bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var1, double var2) {
      if (bkctflqpmnptkckehdv(var0) && bkctflqpmnptkckehdv(var1) && Double.isFinite(var2) && !(var2 <= 0.0)) {
         double var4 = var2 * var2;
         if (Double.isFinite(var4) && !(var4 <= 0.0)) {
            double var6 = var0.x() - var1.x();
            double var8 = var0.y() - var1.y();
            double var10 = var0.z() - var1.z();
            double var12 = var6 * var6 + var8 * var8 + var10 * var10;
            return Double.isFinite(var12) && var12 < var4;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var0) {
      return var0 != null && Double.isFinite(var0.x()) && Double.isFinite(var0.y()) && Double.isFinite(var0.z());
   }

   public static enum bkctflqpmnptkckehdv {
      NONE,
      PEARL_FIRST,
      WIND_FIRST,
      BOTH;
   }
}
