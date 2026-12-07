package com.bulletclient.client.util;

public record bgkpnddqulluguzvmfg(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
   public static final int MAX_AXIS = 64;
   public static final int MAX_BLOCKS = 32768;
   public static final int WORLD_EDGE = 29999984;

   public bgkpnddqulluguzvmfg(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
      long var7 = (long)maxX - minX + 1L;
      long var9 = (long)maxY - minY + 1L;
      long var11 = (long)maxZ - minZ + 1L;
      if (minX >= -29999984
         && maxX <= 29999984
         && minZ >= -29999984
         && maxZ <= 29999984
         && var7 >= 1L
         && var9 >= 1L
         && var11 >= 1L
         && var7 <= 64L
         && var9 <= 64L
         && var11 <= 64L
         && var7 * var9 * var11 <= 32768L) {
         this.minX = minX;
         this.minY = minY;
         this.minZ = minZ;
         this.maxX = maxX;
         this.maxY = maxY;
         this.maxZ = maxZ;
      } else {
         throw new IllegalArgumentException("Select at most 64 blocks per axis and 32768 blocks total");
      }
   }

   public static bgkpnddqulluguzvmfg corners(bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var0, bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var1, int var2, int var3) {
      if (var0 != null && var1 != null && var3 > var2) {
         bgkpnddqulluguzvmfg var4 = new bgkpnddqulluguzvmfg(
            Math.min(var0.x, var1.x),
            Math.min(var0.y, var1.y),
            Math.min(var0.z, var1.z),
            Math.max(var0.x, var1.x),
            Math.max(var0.y, var1.y),
            Math.max(var0.z, var1.z)
         );
         if (var4.minY >= var2 && var4.maxY < var3) {
            return var4;
         } else {
            throw new IllegalArgumentException("The volume exceeds this world's build height");
         }
      } else {
         throw new IllegalArgumentException("Set both corners in the current world");
      }
   }

   public static bgkpnddqulluguzvmfg size(bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var0 != null && var1 >= 1 && var2 >= 1 && var3 >= 1 && var1 <= 64 && var2 <= 64 && var3 <= 64 && Math.abs(var4) + Math.abs(var5) == 1) {
         long var8 = var0.x - (long)var5 * (var1 - 1) + (long)var4 * (var3 - 1);
         long var10 = (long)var0.y - var2 + 1L;
         long var12 = var0.z + (long)var4 * (var1 - 1) + (long)var5 * (var3 - 1);
         if (var8 >= -2147483648L && var8 <= 2147483647L && var10 >= -2147483648L && var10 <= 2147483647L && var12 >= -2147483648L && var12 <= 2147483647L) {
            return corners(var0, new bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv((int)var8, (int)var10, (int)var12), var6, var7);
         } else {
            throw new IllegalArgumentException("The volume exceeds coordinate limits");
         }
      } else {
         throw new IllegalArgumentException("Choose positive dimensions and a horizontal direction");
      }
   }

   public int width() {
      return this.maxX - this.minX + 1;
   }

   public int height() {
      return this.maxY - this.minY + 1;
   }

   public int depth() {
      return this.maxZ - this.minZ + 1;
   }

   public int size() {
      return this.width() * this.height() * this.depth();
   }

   public boolean contains(bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var1) {
      return var1 != null
         && var1.x >= this.minX
         && var1.x <= this.maxX
         && var1.y >= this.minY
         && var1.y <= this.maxY
         && var1.z >= this.minZ
         && var1.z <= this.maxZ;
   }

   public bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv cell(int var1) {
      if (var1 >= 0 && var1 < this.size()) {
         int var2 = var1 / this.width();
         int var3 = var1 % this.width();
         int var4 = var2 % this.depth();
         int var5 = this.maxY - var2 / this.depth();
         return new bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv(this.minX + ((var2 & 1) == 0 ? var3 : this.width() - var3 - 1), var5, this.minZ + var4);
      } else {
         throw new IndexOutOfBoundsException(var1);
      }
   }

   public int index(bgkpnddqulluguzvmfg.bkctflqpmnptkckehdv var1) {
      if (!this.contains(var1)) {
         return -1;
      } else {
         int var2 = (this.maxY - var1.y) * this.depth() + var1.z - this.minZ;
         int var3 = var1.x - this.minX;
         return var2 * this.width() + ((var2 & 1) == 0 ? var3 : this.width() - var3 - 1);
      }
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z) {
   }
}
