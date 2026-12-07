package com.bulletclient.client.util;

public final class bdaqgxhimwticjgcrii {
   private bdaqgxhimwticjgcrii() {
   }

   public static boolean bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.benumylyzzmtucdkghr var0, bcvjlemkkbiiycfguep.benumylyzzmtucdkghr var1, double var2, double var4
   ) {
      if (bkctflqpmnptkckehdv(var0) && bkctflqpmnptkckehdv(var1) && Double.isFinite(var2) && !(var2 <= 0.0) && Double.isFinite(var4) && !(var4 <= 0.0)) {
         double var6 = bdyoawrbljahdmcyqqi(var0.minX(), var0.maxX(), var1.minX(), var1.maxX());
         double var8 = bdyoawrbljahdmcyqqi(var0.minZ(), var0.maxZ(), var1.minZ(), var1.maxZ());
         double var10 = var6 * var6 + var8 * var8;
         return Double.isFinite(var10) && var10 <= var2 * var2 && var1.maxY() >= var0.minY() - var2 && var1.minY() <= var0.maxY() + var4;
      } else {
         return false;
      }
   }

   private static double bdyoawrbljahdmcyqqi(double var0, double var2, double var4, double var6) {
      return Math.max(0.0, Math.max(var4 - var2, var0 - var6));
   }

   private static boolean bkctflqpmnptkckehdv(bcvjlemkkbiiycfguep.benumylyzzmtucdkghr var0) {
      return var0 != null
         && Double.isFinite(var0.minX())
         && Double.isFinite(var0.minY())
         && Double.isFinite(var0.minZ())
         && Double.isFinite(var0.maxX())
         && Double.isFinite(var0.maxY())
         && Double.isFinite(var0.maxZ())
         && var0.minX() < var0.maxX()
         && var0.minY() < var0.maxY()
         && var0.minZ() < var0.maxZ();
   }
}
