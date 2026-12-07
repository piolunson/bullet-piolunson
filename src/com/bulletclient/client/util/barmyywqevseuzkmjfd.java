package com.bulletclient.client.util;

public final class barmyywqevseuzkmjfd {
   public static final double bgeyxiiypjdjutjvtdd = 2.0;
   private double bnsdjwptacsmrhnopjn;
   private double bmuspkjmbgwgzznhlgv;
   private double yaw;
   private double pitch;

   public double yaw() {
      return this.yaw;
   }

   public double pitch() {
      return this.pitch;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bnsdjwptacsmrhnopjn = 0.0;
      this.bmuspkjmbgwgzznhlgv = 0.0;
      this.yaw = 0.0;
      this.pitch = 0.0;
   }

   public static double boywqhgueiwfaisthrc(double var0) {
      double var2 = var0 * 0.6 + 0.2;
      return var2 * var2 * var2 * 8.0 * 0.15;
   }

   public static double barmyywqevseuzkmjfd(double var0, double var2) {
      return var2 <= 0.0 ? 1.0 : buildzptucejjuytrjl((var0 - var2) / var2);
   }

   public static double bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6) {
      return buildzptucejjuytrjl(var0 * (var2 / 0.25) * var4 * var6);
   }

   public void bgqurtxjxahwllrsdlj(double var1, double var3) {
      this.bnsdjwptacsmrhnopjn = this.yaw = var1;
      this.bmuspkjmbgwgzznhlgv = this.pitch = var3;
   }

   public void benumylyzzmtucdkghr(double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      double var15 = (var5 + var9 * var1) * var11;
      double var17 = (var7 + var9 * var3) * var11;
      double var19 = Math.sqrt(var15 * var15 + var17 * var17);
      if (var19 > var13) {
         var15 *= var13 / var19;
         var17 *= var13 / var19;
      }

      double var21 = Math.max(2.0, var13 * 0.5);
      this.bnsdjwptacsmrhnopjn = this.yaw = btewvctgzwuxdhjclwb(this.bnsdjwptacsmrhnopjn, var15, var21);
      this.bmuspkjmbgwgzznhlgv = this.pitch = btewvctgzwuxdhjclwb(this.bmuspkjmbgwgzznhlgv, var17, var21);
   }

   public static double btewvctgzwuxdhjclwb(double var0, double var2, double var4) {
      if (var0 * var2 <= 0.0) {
         return Math.signum(var2) * Math.min(Math.abs(var2), var4);
      } else {
         return Math.abs(var2) <= Math.abs(var0) ? var2 : Math.signum(var2) * Math.min(Math.abs(var2), Math.abs(var0) + var4);
      }
   }

   public static double bobwzwehhhdsnmvhjhg(double var0, double var2) {
      if (var2 <= 0.0) {
         return var0;
      } else {
         double var4 = Math.round(var0 / var2) * var2;
         if (Math.abs(var4) > Math.abs(var0)) {
            var4 = Math.floor(Math.abs(var0) / var2) * var2 * Math.signum(var0);
         }

         return var4;
      }
   }

   private static double buildzptucejjuytrjl(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }
}
