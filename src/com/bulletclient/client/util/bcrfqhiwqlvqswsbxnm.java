package com.bulletclient.client.util;

public final class bcrfqhiwqlvqswsbxnm {
   private double birdjamjglzkfhnqcfz;
   private double btyqvgjwxjxjredhiec;
   private double bwcyqpjbpjxhcwrwarz;
   private long bvsgcrkzdiuulsikgqe;

   public double bxldzqwlgygsxocffbz() {
      return this.birdjamjglzkfhnqcfz;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.birdjamjglzkfhnqcfz = this.btyqvgjwxjxjredhiec = this.bwcyqpjbpjxhcwrwarz = 0.0;
      this.bvsgcrkzdiuulsikgqe = 0L;
   }

   public double bkctflqpmnptkckehdv(double var1, long var3, double var5, boolean var7) {
      if (var1 != this.bwcyqpjbpjxhcwrwarz) {
         this.btyqvgjwxjxjredhiec = this.birdjamjglzkfhnqcfz;
         this.bwcyqpjbpjxhcwrwarz = var1;
         this.bvsgcrkzdiuulsikgqe = var3;
      }

      double var8 = this.bvsgcrkzdiuulsikgqe == 0L ? 1.0 : Math.clamp((var3 - this.bvsgcrkzdiuulsikgqe) / Math.max(1.0, var5), 0.0, 1.0);
      double var10 = var7 ? (var8 < 0.5 ? 4.0 * var8 * var8 * var8 : 1.0 - Math.pow(-2.0 * var8 + 2.0, 3.0) * 0.5) : var8;
      return this.birdjamjglzkfhnqcfz = this.btyqvgjwxjxjredhiec + (this.bwcyqpjbpjxhcwrwarz - this.btyqvgjwxjxjredhiec) * var10;
   }
}
