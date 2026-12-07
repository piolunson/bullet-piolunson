package com.bulletclient.client.util;

import java.util.Locale;

public final class bhnyobjszccctklbxfm {
   private bhnyobjszccctklbxfm() {
   }

   public static int bxmscqsqtifqreiblga(int var0) {
      return switch (Math.max(0, Math.min(3, var0))) {
         case 1 -> -1719690;
         case 2 -> -9057294;
         case 3 -> -3499013;
         default -> -4339242;
      };
   }

   public static int bsxubcxqdnuuobulofm(int var0, float var1) {
      if (!Float.isFinite(var1)) {
         var1 = 0.0F;
      }

      return Math.round(Math.max(0.0F, Math.min(1.0F, var1)) * (var0 >>> 24)) << 24 | var0 & 16777215;
   }

   public static String bcyeaqzclempixplgps(long var0) {
      if (var0 < 1L) {
         return "0";
      } else if (var0 < 1000L) {
         return Long.toString(var0);
      } else if (var0 < 1000000L) {
         return bfxqezogxjgsojjjzvw(var0, 1000L, "k");
      } else {
         return var0 < 1000000000L ? bfxqezogxjgsojjjzvw(var0, 1000000L, "m") : bfxqezogxjgsojjjzvw(var0, 1000000000L, "b");
      }
   }

   private static String bfxqezogxjgsojjjzvw(long var0, long var2, String var4) {
      long var5 = var0 / (var2 / 10L);
      return var5 % 10L == 0L ? var5 / 10L + var4 : var5 / 10L + "." + var5 % 10L + var4;
   }

   public static String brtrqdjaojhkiehriqq(double var0) {
      if (!Double.isFinite(var0) || var0 < 0.0) {
         return "?m";
      } else {
         return var0 >= 100.0 ? Math.round(var0) + "m" : String.format(Locale.ROOT, "%.1fm", var0);
      }
   }
}
