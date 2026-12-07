package com.bulletclient.client.util;

public final class bgqurtxjxahwllrsdlj {
   private boolean bldwwogwyvcktgzdxid;
   private boolean bovbgtvjbziukvxgyer;
   private int bqrakgkkriwbicxczxl;
   private int baakfbtijlzaxvvqvdv;
   private double bfohbwvyecykoggyrai;
   private double bjxdqckuiesknxsfats;
   private double bucesqkqtpivjgfahau;
   private double bkfsdskuewpnvervzkx;
   private double bvijsleotdoicpqrlak;
   private double bzzndeitzzpanvmgens;
   private double confidence = 1.0;

   public void bkctflqpmnptkckehdv(int var1, double var2, double var4, double var6) {
      this.bldwwogwyvcktgzdxid = bdyoawrbljahdmcyqqi(var2, var4, var6);
      this.bovbgtvjbziukvxgyer = false;
      this.bqrakgkkriwbicxczxl = this.baakfbtijlzaxvvqvdv = var1;
      this.bfohbwvyecykoggyrai = var2;
      this.bjxdqckuiesknxsfats = var4;
      this.bucesqkqtpivjgfahau = var6;
      this.bkfsdskuewpnvervzkx = this.bvijsleotdoicpqrlak = this.bzzndeitzzpanvmgens = 0.0;
      this.confidence = this.bldwwogwyvcktgzdxid ? 1.0 : 0.0;
   }

   public void benumylyzzmtucdkghr(int var1, double var2, double var4, double var6) {
      this.bkctflqpmnptkckehdv(var1, var2, var4, var6);
      this.confidence = 0.0;
   }

   public void bfxqezogxjgsojjjzvw(int var1, double var2, double var4, double var6) {
      if (!this.bldwwogwyvcktgzdxid || !bdyoawrbljahdmcyqqi(var2, var4, var6) || var1 < this.bqrakgkkriwbicxczxl || (long)var1 - this.bqrakgkkriwbicxczxl > 2L) {
         this.bkctflqpmnptkckehdv(var1, var2, var4, var6);
      } else if (var1 != this.bqrakgkkriwbicxczxl) {
         this.bqrakgkkriwbicxczxl = var1;
         double var8 = var2 - this.bfohbwvyecykoggyrai;
         double var10 = var4 - this.bjxdqckuiesknxsfats;
         double var12 = var6 - this.bucesqkqtpivjgfahau;
         if (!bdyoawrbljahdmcyqqi(var8, var10, var12)) {
            this.bkctflqpmnptkckehdv(var1, var2, var4, var6);
            this.confidence = 0.0;
         } else if (var8 != 0.0 || var10 != 0.0 || var12 != 0.0) {
            long var14 = Math.max(1L, (long)var1 - this.baakfbtijlzaxvvqvdv);
            this.bfohbwvyecykoggyrai = var2;
            this.bjxdqckuiesknxsfats = var4;
            this.bucesqkqtpivjgfahau = var6;
            this.baakfbtijlzaxvvqvdv = var1;
            double var16 = var8 / var14;
            double var18 = var10 / var14;
            double var20 = var12 / var14;
            if (!(var8 * var8 + var10 * var10 + var12 * var12 > 9.0) && var14 <= 6L) {
               if (this.bovbgtvjbziukvxgyer) {
                  double var22 = Math.max(
                     0.05,
                     Math.max(
                        bzkstwxwvmfnbzwwxya(this.bkfsdskuewpnvervzkx, this.bvijsleotdoicpqrlak, this.bzzndeitzzpanvmgens),
                        bzkstwxwvmfnbzwwxya(var16, var18, var20)
                     )
                  );
                  double var24 = bzkstwxwvmfnbzwwxya(var16 - this.bkfsdskuewpnvervzkx, var18 - this.bvijsleotdoicpqrlak, var20 - this.bzzndeitzzpanvmgens)
                     / var22;
                  double var26 = 1.0 - 0.8 * Math.clamp((var24 - 0.25) / 0.9, 0.0, 1.0);
                  this.confidence = var26 < this.confidence ? var26 : Math.min(var26, this.confidence + 0.12);
               } else if (this.confidence < 1.0) {
                  this.confidence = Math.min(1.0, this.confidence + 0.2);
               }

               this.bkfsdskuewpnvervzkx = var16;
               this.bvijsleotdoicpqrlak = var18;
               this.bzzndeitzzpanvmgens = var20;
               this.bovbgtvjbziukvxgyer = true;
            } else {
               this.confidence = 0.0;
               this.bovbgtvjbziukvxgyer = false;
               this.bkfsdskuewpnvervzkx = this.bvijsleotdoicpqrlak = this.bzzndeitzzpanvmgens = 0.0;
            }
         }
      }
   }

   public double bnsscseeihlhsaogcxy(int var1) {
      if (this.bldwwogwyvcktgzdxid && var1 >= this.bqrakgkkriwbicxczxl) {
         long var2 = Math.max(0L, (long)var1 - this.baakfbtijlzaxvvqvdv);
         double var4 = var2 <= 3L ? 1.0 : Math.max(0.0, 1.0 - (var2 - 3L) / 5.0);
         return Math.clamp(this.confidence * var4, 0.0, 1.0);
      } else {
         return 0.0;
      }
   }

   private static boolean bdyoawrbljahdmcyqqi(double var0, double var2, double var4) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4);
   }

   private static double bzkstwxwvmfnbzwwxya(double var0, double var2, double var4) {
      return Math.sqrt(var0 * var0 + var2 * var2 + var4 * var4);
   }
}
