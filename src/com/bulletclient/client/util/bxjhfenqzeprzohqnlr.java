package com.bulletclient.client.util;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public final class bxjhfenqzeprzohqnlr {
   public static final int bfjrmloomefdgszwgbg = 32;
   public static final long bomutofzgbywlyjltxa = TimeUnit.MILLISECONDS.toNanos(500L);
   private static final double[] bqzfrtmdwlzyqjxcnhw = new double[32];
   private final double[] bczjggzhzcrrrabjbji = new double[32];
   private long bpwzdcruzbvwmflizif;

   public void bupjcdexpmkvgzzrtxp() {
      Arrays.fill(this.bczjggzhzcrrrabjbji, 0.0);
      this.bpwzdcruzbvwmflizif = 0L;
   }

   public void bkctflqpmnptkckehdv(bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv var1, boolean var2, long var3) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, 1.0);
   }

   public void bkctflqpmnptkckehdv(bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv var1, boolean var2, long var3, double var5) {
      double var7 = this.bpwzdcruzbvwmflizif == 0L ? 0.016666666666666666 : Math.max(0.0, Math.min(0.25, (var3 - this.bpwzdcruzbvwmflizif) / 1.0E9));
      this.bpwzdcruzbvwmflizif = var3;
      boolean var9 = var2 && var1.bjvqnojiszkxaonlyjy(var3);
      double var10 = Double.isFinite(var5) ? Math.max(0.5, Math.min(8.0, var5)) : 1.0;

      for (int var12 = 0; var12 < 32; var12++) {
         double var13 = var9 ? var1.bspmfqgmspmbgjdultg(var12) : 0.0;
         double var15 = var13 > 1.0E-5 ? 20.0 * Math.log10(var13 * var10) + bqzfrtmdwlzyqjxcnhw[var12] : -240.0;
         double var17 = Math.max(0.0, Math.min(1.0, (var15 + 90.0) / 84.0));
         double var19 = var17 > this.bczjggzhzcrrrabjbji[var12] ? 0.035 : 0.16;
         this.bczjggzhzcrrrabjbji[var12] = this.bczjggzhzcrrrabjbji[var12] + (var17 - this.bczjggzhzcrrrabjbji[var12]) * (1.0 - Math.exp(-var7 / var19));
         if (this.bczjggzhzcrrrabjbji[var12] < 1.0E-4) {
            this.bczjggzhzcrrrabjbji[var12] = 0.0;
         }
      }
   }

   public double bxjhsnyjtpyjapqaewa(double var1) {
      double var3 = Math.max(0.0, Math.min(1.0, var1)) * 31.0;
      int var5 = (int)var3;
      int var6 = Math.min(31, var5 + 1);
      return this.bczjggzhzcrrrabjbji[var5] + (this.bczjggzhzcrrrabjbji[var6] - this.bczjggzhzcrrrabjbji[var5]) * (var3 - var5);
   }

   public static float bunsbqrjerpffpbsjyq(int var0, int var1) {
      return (var0 - var1) * 0.5F;
   }

   static {
      for (int var0 = 0; var0 < 32; var0++) {
         double var1 = 50.0 * Math.pow(320.0, (var0 + 0.5) / 32.0);
         bqzfrtmdwlzyqjxcnhw[var0] = 3.0 * Math.log(var1 / 500.0) / Math.log(2.0);
      }
   }

   public static final class bkctflqpmnptkckehdv {
      public static final bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv bvwnepjmdkywdvysulz = new bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv(new double[32], 0L);
      private final double[] bpzfzgwuvggamkcdznh;
      private final long bmkdrlwzbbehkwzddgd;

      public bkctflqpmnptkckehdv(double[] var1, long var2) {
         if (var1.length != 32) {
            throw new IllegalArgumentException("Expected 32 measured audio bands");
         } else {
            this.bpzfzgwuvggamkcdznh = (double[])var1.clone();

            for (int var4 = 0; var4 < 32; var4++) {
               this.bpzfzgwuvggamkcdznh[var4] = Double.isFinite(this.bpzfzgwuvggamkcdznh[var4])
                  ? Math.max(0.0, Math.min(1.0, this.bpzfzgwuvggamkcdznh[var4]))
                  : 0.0;
            }

            this.bmkdrlwzbbehkwzddgd = var2;
         }
      }

      public double bspmfqgmspmbgjdultg(int var1) {
         return this.bpzfzgwuvggamkcdznh[var1];
      }

      public boolean bjvqnojiszkxaonlyjy(long var1) {
         long var3 = var1 - this.bmkdrlwzbbehkwzddgd;
         return this.bmkdrlwzbbehkwzddgd != 0L && var3 >= 0L && var3 <= bxjhfenqzeprzohqnlr.bomutofzgbywlyjltxa;
      }
   }
}
