package com.bulletclient.client.util;

import java.util.Random;

public final class bjfeadwndaahcirjqwv {
   private boolean bgbiomoqupjqcdwippy;
   private long bifaetlriikvxyryxka;
   private double bxyqenjcetdhfbqsurt = 0.5;

   public void bupjcdexpmkvgzzrtxp() {
      this.bgbiomoqupjqcdwippy = false;
      this.bxyqenjcetdhfbqsurt = 0.5;
   }

   public void bkctflqpmnptkckehdv(long var1, boolean var3, double var4, double var6, boolean var8, boolean var9, double var10, Random var12) {
      double var13 = blklinadntqrwjehngz(Math.min(var4, var6));
      double var15 = blklinadntqrwjehngz(Math.max(var4, var6));
      double var17 = var3 && var8 ? var13 + (var15 - var13) * this.bkctflqpmnptkckehdv(var9, var10, var12) : var15;
      long var19 = var3 ? Math.max(50000000L, (long)Math.ceil(1.0E9 / var17)) : 0L;
      long var21 = var1 - this.bifaetlriikvxyryxka;
      long var23 = var3 && this.bgbiomoqupjqcdwippy && var21 >= 0L && var21 < 50000000L ? this.bifaetlriikvxyryxka : var1;
      this.bifaetlriikvxyryxka = var23 + var19;
      this.bgbiomoqupjqcdwippy = true;
   }

   public boolean bpskbznkvmhcbkdfnsl(long var1) {
      return !this.bgbiomoqupjqcdwippy || var1 - this.bifaetlriikvxyryxka >= 0L;
   }

   public boolean bssjifcbliuubueddkh(long var1, int var3) {
      return !this.bgbiomoqupjqcdwippy || this.bifaetlriikvxyryxka - var1 <= Math.max(0L, var3) * 50000000L;
   }

   public int bkctflqpmnptkckehdv(int var1, boolean var2, boolean var3, double var4, Random var6) {
      return var2 && var1 > 0 ? (int)Math.round(Math.min(200, var1) * this.bkctflqpmnptkckehdv(var3, var4, var6)) : 0;
   }

   private double bkctflqpmnptkckehdv(boolean var1, double var2, Random var4) {
      double var5 = var4.nextDouble();
      if (var1) {
         this.bxyqenjcetdhfbqsurt = this.bxyqenjcetdhfbqsurt * 0.72 + var5 * 0.28;
         var5 = this.bxyqenjcetdhfbqsurt;
      }

      double var7 = Double.isFinite(var2) ? Math.max(0.0, Math.min(1.0, var2)) : 0.0;
      return 0.5 + (var5 - 0.5) * var7;
   }

   private static double blklinadntqrwjehngz(double var0) {
      return Double.isFinite(var0) ? Math.max(1.0, Math.min(20.0, var0)) : 1.0;
   }
}
