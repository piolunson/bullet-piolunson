package com.bulletclient.client.util;

public record bcejmfqorgdenoemocy(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
   public static final int SUPPLY_RADIUS_XZ = 12;
   public static final int SUPPLY_RADIUS_Y = 4;
   public static final int CONTACT_MARGIN = 3;
   public static final int MAX_RESUME_DISTANCE = 128;

   public static bcejmfqorgdenoemocy of(
      bescfdgktljbzbmboxm var0,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var2,
      bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var3
   ) {
      byte var4 = 15;
      byte var5 = 6;
      return new bcejmfqorgdenoemocy(
         Math.min(Math.min(var2.x() - var4, var1.x() + var0.minX() - 16), var3.x() - 2),
         Math.min(Math.min(var2.y() - var5, var1.y() + var0.minY() - 2), var3.y() - 2),
         Math.min(Math.min(var2.z() - var4, var1.z() + var0.minZ() - 16), var3.z() - 2),
         Math.max(Math.max(var2.x() + var4, var1.x() + var0.maxX() + 17), var3.x() + 2),
         Math.max(Math.max(var2.y() + var5, var1.y() + var0.maxY() + 5), var3.y() + 2),
         Math.max(Math.max(var2.z() + var4, var1.z() + var0.maxZ() + 17), var3.z() + 2)
      );
   }

   public boolean contains(int var1, int var2, int var3) {
      return var1 >= this.minX && var1 <= this.maxX && var2 >= this.minY && var2 <= this.maxY && var3 >= this.minZ && var3 <= this.maxZ;
   }

   public boolean permitsResume(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
      long var2 = Math.max(0L, Math.max((long)this.minX - var1.x(), (long)var1.x() - this.maxX));
      long var4 = Math.max(0L, Math.max((long)this.minY - var1.y(), (long)var1.y() - this.maxY));
      long var6 = Math.max(0L, Math.max((long)this.minZ - var1.z(), (long)var1.z() - this.maxZ));
      return var2 <= 128L && var4 <= 128L && var6 <= 128L && var2 * var2 + var4 * var4 + var6 * var6 <= 16384L;
   }
}
