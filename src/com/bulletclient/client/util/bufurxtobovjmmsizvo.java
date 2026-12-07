package com.bulletclient.client.util;

public final class bufurxtobovjmmsizvo {
   private bufurxtobovjmmsizvo() {
   }

   public static int bcelhfldkdfsqcoxrsm(boolean var0) {
      return var0 ? 36 : 27;
   }

   public static int bfxqezogxjgsojjjzvw(boolean var0, int var1) {
      int var2 = Math.max(3, Math.min(9, var1));
      return (bcelhfldkdfsqcoxrsm(var0) + var2 - 1) / var2;
   }

   public static int brtrqdjaojhkiehriqq(int var0, boolean var1, boolean var2) {
      if (var0 < 0 || var0 >= bcelhfldkdfsqcoxrsm(var1)) {
         throw new IndexOutOfBoundsException(var0);
      } else if (var1 && var2) {
         return var0;
      } else {
         return var0 < 27 ? var0 + 9 : var0 - 27;
      }
   }

   public static int bcudvbdttacvnqiwvuu(int var0, int var1, int var2) {
      if (var0 > 0 && var2 > 0) {
         long var3 = Math.max(0L, Math.min(var0, (long)var0 - var1));
         return (int)Math.min(var2, (var3 * var2 + var0 / 2L) / var0);
      } else {
         return 0;
      }
   }
}
