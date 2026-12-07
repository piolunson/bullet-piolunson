package com.bulletclient.client.util;

public final class bxlrbwggitbjmynjyzm {
   private bxlrbwggitbjmynjyzm() {
   }

   public static boolean bsxubcxqdnuuobulofm(boolean var0, boolean var1, boolean var2) {
      return !var2 && (var0 || var1);
   }

   public static boolean bfxqezogxjgsojjjzvw(boolean var0, boolean var1, boolean var2, boolean var3) {
      return var0 && !var1 && !var2 && var3;
   }

   public static boolean bvvjsfohvxmiundfxqx(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return (!var0 || var1) && !var2 && !var3 && !var4;
   }

   public static boolean bssjifcbliuubueddkh(boolean var0, boolean var1) {
      return var0 && var1;
   }

   public static boolean bqvfnbleutdmpguxhqn(int var0, boolean var1) {
      return var0 < 0 || var0 > (var1 ? 80 : 40);
   }

   public static boolean bvgzgwrclrwtmyyzdmz(int var0, boolean var1) {
      return var0 > 0 && !var1;
   }

   public static double bprnrggxkjavxdbroxw(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && !(var2 <= 0.0) ? Math.max(-var2, Math.min(var2, var0)) : 0.0;
   }

   public static double bdmvtagzavpyabgrtov(double var0, double var2) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && !(var2 <= 0.0)) {
         return Math.abs(var0) <= 0.8 ? bprnrggxkjavxdbroxw(var0, var2) : bprnrggxkjavxdbroxw(var0 * 0.65, var2);
      } else {
         return 0.0;
      }
   }

   public static boolean bvdpwmeksstpuskuqac(double var0, double var2) {
      return !Double.isFinite(var0) || !Double.isFinite(var2) || Math.abs(var0) > 0.25 || Math.abs(var2) > 0.25;
   }

   public static boolean bsxubcxqdnuuobulofm(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return var0 && var1 && var2 && (var3 || var4);
   }

   public static boolean bsxubcxqdnuuobulofm(double var0, double var2, double var4, double var6, double var8) {
      return Double.isFinite(var0)
            && Double.isFinite(var2)
            && Double.isFinite(var4)
            && Double.isFinite(var6)
            && Double.isFinite(var8)
            && !(var8 < 0.0)
            && !(var0 > -0.08)
            && !(var4 < var6 - 1.0E-5)
         ? Math.max(0.0, var2) + Math.max(0.0, var4 - var6) >= var8
         : false;
   }

   public static boolean bkctflqpmnptkckehdv(int var0, int var1, int var2, double var3, double var5, double var7) {
      return Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && var0 == Math.floor(var3)
         && var1 == Math.floor(var5 - 1.0E-4)
         && var2 == Math.floor(var7);
   }
}
