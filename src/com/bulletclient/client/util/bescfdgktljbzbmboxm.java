package com.bulletclient.client.util;

public record bescfdgktljbzbmboxm(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
   public static bescfdgktljbzbmboxm of(bngkmnybykltjerwmep var0) {
      int var1 = Integer.MAX_VALUE;
      int var2 = var1;
      int var3 = var1;
      int var4 = Integer.MIN_VALUE;
      int var5 = var4;
      int var6 = var4;

      for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var8 : var0.cells()) {
         var1 = Math.min(var1, var8.x());
         var2 = Math.min(var2, var8.y());
         var3 = Math.min(var3, var8.z());
         var4 = Math.max(var4, var8.x());
         var5 = Math.max(var5, var8.y());
         var6 = Math.max(var6, var8.z());
      }

      return new bescfdgktljbzbmboxm(var1, var2, var3, var4, var5, var6);
   }

   public boolean containsHorizontal(int var1, int var2) {
      return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minZ && var2 <= this.maxZ;
   }

   public int navigationTop(int var1, int var2) {
      return Math.max(var2 + 2, var1 + this.maxY + 5);
   }
}
