package com.bulletclient.client.util.exploration;

public final class bgwhwihbukxgcmfkmlw {
   private double bfohbwvyecykoggyrai;
   private double bucesqkqtpivjgfahau;
   private double scale = 1.0;

   public double x() {
      return this.bfohbwvyecykoggyrai;
   }

   public double z() {
      return this.bucesqkqtpivjgfahau;
   }

   public double scale() {
      return this.scale;
   }

   public void bxqaqxbggecehklvviz(double var1, double var3) {
      if (Double.isFinite(var1) && Double.isFinite(var3)) {
         this.bfohbwvyecykoggyrai = bvgzgwrclrwtmyyzdmz(var1, -3.0E7, 3.0E7);
         this.bucesqkqtpivjgfahau = bvgzgwrclrwtmyyzdmz(var3, -3.0E7, 3.0E7);
      }
   }

   public double bdlydnnwswcginrljsp(double var1) {
      return this.bfohbwvyecykoggyrai + var1 / this.scale;
   }

   public double bpoprtrqzpqessmnhjs(double var1) {
      return this.bucesqkqtpivjgfahau + var1 / this.scale;
   }

   public double bdfnjbzvbabjyfsolbg(double var1) {
      return (var1 - this.bfohbwvyecykoggyrai) * this.scale;
   }

   public double beheuaxlkpyhciqcmqx(double var1) {
      return (var1 - this.bucesqkqtpivjgfahau) * this.scale;
   }

   public void bzymntlblsnqldtneim(double var1, double var3) {
      if (Double.isFinite(var1) && Double.isFinite(var3)) {
         this.bxqaqxbggecehklvviz(this.bfohbwvyecykoggyrai - var1 / this.scale, this.bucesqkqtpivjgfahau - var3 / this.scale);
      }
   }

   public void bygcbzhhqfasvdhrspw(double var1, double var3, double var5) {
      if (Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5)) {
         double var7 = this.bdlydnnwswcginrljsp(var3);
         double var9 = this.bpoprtrqzpqessmnhjs(var5);
         this.scale = bvgzgwrclrwtmyyzdmz(this.scale * Math.pow(1.25, bvgzgwrclrwtmyyzdmz(var1, -8.0, 8.0)), 0.0025, 12.0);
         this.bxqaqxbggecehklvviz(var7 - var3 / this.scale, var9 - var5 / this.scale);
      }
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
