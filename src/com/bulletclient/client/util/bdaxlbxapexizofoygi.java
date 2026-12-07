package com.bulletclient.client.util;

public final class bdaxlbxapexizofoygi {
   private bdaxlbxapexizofoygi() {
   }

   public static bdaxlbxapexizofoygi.bkctflqpmnptkckehdv bssjifcbliuubueddkh(int var0, int var1, int var2, int var3, int var4) {
      bvidwzvsauziwhiqtoa(var2);
      return new bdaxlbxapexizofoygi.bkctflqpmnptkckehdv(Math.floorDiv((long)var0 - var3, var2), Math.floorDiv((long)var1 - var4, var2));
   }

   public static long brtrqdjaojhkiehriqq(long var0, int var2, int var3) {
      bvidwzvsauziwhiqtoa(var2);
      return Math.addExact(Math.multiplyExact(var0, var2), var3);
   }

   public static bdaxlbxapexizofoygi.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      double var0, double var2, bdaxlbxapexizofoygi.bkctflqpmnptkckehdv var4, int var5, int var6, int var7, int var8, int var9
   ) {
      bvidwzvsauziwhiqtoa(var6);
      if (var4 != null && var5 >= 0 && var5 <= 16 && var9 >= 1 && Double.isFinite(var0) && Double.isFinite(var2)) {
         double var10 = (var0 - var7) / var6 - var4.x + var5;
         double var12 = (var2 - var8) / var6 - var4.z + var5;
         int var14 = 2 * var5 + 1;
         return var10 >= 0.0 && var12 >= 0.0 && var10 < var14 && var12 < var14 ? new bdaxlbxapexizofoygi.benumylyzzmtucdkghr(var10 * var9, var12 * var9) : null;
      } else {
         return null;
      }
   }

   private static void bvidwzvsauziwhiqtoa(int var0) {
      if (var0 < 1 || var0 > 30000000) {
         throw new IllegalArgumentException("Invalid grid cell size");
      }
   }

   public record benumylyzzmtucdkghr(double x, double z) {
   }

   public record bkctflqpmnptkckehdv(long x, long z) {
   }
}
