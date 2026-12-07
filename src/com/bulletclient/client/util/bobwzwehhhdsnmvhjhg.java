package com.bulletclient.client.util;

public final class bobwzwehhhdsnmvhjhg {
   private static final double befbrtsaiznoczpfdlz = 0.05;
   private double yaw;
   private double pitch;
   private double bsputaxmjyagdseoaui;
   private double bdnzphkzorfqpgxepln;
   private double btlggtqpuywerwklkdi;
   private double bjevvcsiwiqaxslpedz;

   public void bobwzwehhhdsnmvhjhg() {
      this.yaw = this.pitch = this.bsputaxmjyagdseoaui = this.bdnzphkzorfqpgxepln = this.btlggtqpuywerwklkdi = this.bjevvcsiwiqaxslpedz = 0.0;
   }

   public double yaw() {
      return this.yaw;
   }

   public double pitch() {
      return this.pitch;
   }

   public double bxdnxwfscvgjepfnylv() {
      return this.bsputaxmjyagdseoaui;
   }

   public double bpiholkhsnpjbdeklos() {
      return this.bdnzphkzorfqpgxepln;
   }

   public static double benumylyzzmtucdkghr(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6)) {
         double var8 = buildzptucejjuytrjl((Math.max(0.0, var0) - Math.max(1.0, var2)) / Math.max(1.0, var2));
         var8 = var8 * var8 * (3.0 - 2.0 * var8);
         return Math.min(180.0, Math.max(0.0, var6 + (var4 - var6) * var8) * 0.05);
      } else {
         return 0.0;
      }
   }

   public static double benumylyzzmtucdkghr(boolean var0, double var1) {
      if (var0 || var1 <= 0.0) {
         return 1.0;
      } else {
         return !Double.isFinite(var1) ? 0.0 : -Math.expm1(-50.0 / var1);
      }
   }

   public void bkctflqpmnptkckehdv(
      double var1,
      double var3,
      double var5,
      double var7,
      boolean var9,
      double var10,
      double var12,
      double var14,
      double var16,
      double var18,
      double var20,
      double var22
   ) {
      if (Double.isFinite(var1)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var10)
         && Double.isFinite(var12)
         && Double.isFinite(var14)
         && Double.isFinite(var16)
         && Double.isFinite(var18)
         && Double.isFinite(var20)
         && Double.isFinite(var22)) {
         double var24 = buildzptucejjuytrjl(var14);
         double var26 = Math.min(180.0, Math.max(0.0, var16)) * var24;
         double var28 = buildzptucejjuytrjl(var20);
         double var30 = buildzptucejjuytrjl(var22);
         double var32 = benumylyzzmtucdkghr(var9, var10) * buildzptucejjuytrjl(var12);
         double var34 = var1 + var5 * var28;
         double var36 = (var3 + var7 * var28) * var30;
         this.bsputaxmjyagdseoaui = Math.abs(var34) * var24;
         this.bdnzphkzorfqpgxepln = Math.abs(var36) * var24;
         double var38 = btaomodwytqnozbssan((var5 * var28 + var32 * var1) * var24, var34 * var24);
         double var40 = btaomodwytqnozbssan((var7 * var28 + var32 * var3) * var24 * var30, var36 * var24);
         double var42 = Math.hypot(var38, var40);
         if (var42 > var26 && var42 > 0.0) {
            var38 *= var26 / var42;
            var40 *= var26 / var42;
         }

         double var44 = Math.max(0.0, var18) * 0.05 * 0.05;
         this.yaw = bhxqotgssmnhsolyerz(this.btlggtqpuywerwklkdi, var38, var44);
         this.pitch = bhxqotgssmnhsolyerz(this.bjevvcsiwiqaxslpedz, var40, var44);
         var42 = Math.hypot(this.yaw, this.pitch);
         if (var42 > var26 && var42 > 0.0) {
            this.yaw *= var26 / var42;
            this.pitch *= var26 / var42;
         }

         this.btlggtqpuywerwklkdi = this.yaw;
         this.bjevvcsiwiqaxslpedz = this.pitch;
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private static double bhxqotgssmnhsolyerz(double var0, double var2, double var4) {
      if (!(var4 <= 0.0) && var2 != 0.0) {
         if (var0 * var2 <= 0.0) {
            var0 = 0.0;
         }

         return Math.abs(var2) <= Math.abs(var0) ? var2 : Math.copySign(Math.min(Math.abs(var2), Math.abs(var0) + var4), var2);
      } else {
         return var2;
      }
   }

   private static double btaomodwytqnozbssan(double var0, double var2) {
      return var2 >= 0.0 ? Math.max(0.0, Math.min(var0, var2)) : Math.min(0.0, Math.max(var0, var2));
   }

   private static double buildzptucejjuytrjl(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }
}
