package com.bulletclient.client.util;

public final class bdyoawrbljahdmcyqqi {
   private static final double booeopqkiztcmvrdbcl = 8.0;
   private static final double baxuostsrlaqivycjwx = 0.15;
   private final bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv brdgyuvystqviqvnppb = new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv();
   private final bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv bzxgfdfhgtuasfyhgeh = new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv();
   private boolean bbddbjsdejmpxqyokhn;
   private long bxkxowsuodiikhrzlek;
   private double byqsruheltqwesmomco = Double.NaN;
   private double bfviiljldxwkgldylhf;

   public bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      long var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var17,
      boolean var18
   ) {
      double var19 = this.blyosljivckuietwish(var1);
      if (bkctflqpmnptkckehdv(var3, var5, var7, var9, var11, var13, var15) && !(var15 <= 0.0) && var17 != null) {
         if (Double.compare(this.byqsruheltqwesmomco, var15) != 0) {
            this.berjbywpyfxessjvuew();
            this.byqsruheltqwesmomco = var15;
         }

         var3 = btaykxshdwqketntxcm(var3);
         var5 = bvgzgwrclrwtmyyzdmz(var5, -180.0, 180.0);
         if (var18 && Math.hypot(var7, var9) > 1.0E-5 && var7 * var3 + var9 * var5 < -1.0E-8) {
            this.brdgyuvystqviqvnppb.bobwzwehhhdsnmvhjhg();
            this.bzxgfdfhgtuasfyhgeh.bobwzwehhhdsnmvhjhg();
            this.bfviiljldxwkgldylhf = 0.15;
         }

         if (this.bfviiljldxwkgldylhf > 0.0) {
            this.bfviiljldxwkgldylhf = Math.max(0.0, this.bfviiljldxwkgldylhf - var19);
            return new bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw(0.0, 0.0, var19, true);
         } else {
            return var19 <= 0.0
               ? new bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0, false)
               : new bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw(
                  this.brdgyuvystqviqvnppb.bkctflqpmnptkckehdv(var3, var11, var19, var15, var17),
                  this.bzxgfdfhgtuasfyhgeh.bkctflqpmnptkckehdv(var5, var13, var19, var15, var17),
                  var19,
                  false
               );
         }
      } else {
         this.berjbywpyfxessjvuew();
         return new bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw(0.0, 0.0, var19, false);
      }
   }

   private double blyosljivckuietwish(long var1) {
      if (!this.bbddbjsdejmpxqyokhn) {
         this.bbddbjsdejmpxqyokhn = true;
         this.bxkxowsuodiikhrzlek = var1;
         return 0.0;
      } else {
         long var3 = var1 - this.bxkxowsuodiikhrzlek;
         this.bxkxowsuodiikhrzlek = var1;
         if (var3 > 0L && var3 <= 250000000L) {
            return var3 * 1.0E-9;
         } else {
            this.berjbywpyfxessjvuew();
            return 0.0;
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbddbjsdejmpxqyokhn = false;
      this.bxkxowsuodiikhrzlek = 0L;
      this.byqsruheltqwesmomco = Double.NaN;
      this.berjbywpyfxessjvuew();
   }

   private void berjbywpyfxessjvuew() {
      this.brdgyuvystqviqvnppb.bobwzwehhhdsnmvhjhg();
      this.bzxgfdfhgtuasfyhgeh.bobwzwehhhdsnmvhjhg();
      this.bfviiljldxwkgldylhf = 0.0;
   }

   public static double btaykxshdwqketntxcm(double var0) {
      double var2 = var0 % 360.0;
      if (var2 >= 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return var2;
   }

   private static boolean bkctflqpmnptkckehdv(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var0, var4));
   }

   public static enum benumylyzzmtucdkghr {
      SMOOTH,
      LINEAR;
   }

   public record bfxqezogxjgsojjjzvw(double yaw, double pitch, double seconds, boolean yielding) {
   }

   private static final class bkctflqpmnptkckehdv {
      private double bymgvkrcaldthpxymwk;
      private double bnvewvhoejrucbcqcei;

      double bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr var9) {
         if (!(var3 <= 0.0) && !(Math.abs(var1) < var7)) {
            double var10 = Math.signum(var1);
            if (var10 != this.bnvewvhoejrucbcqcei) {
               this.bobwzwehhhdsnmvhjhg();
            }

            this.bnvewvhoejrucbcqcei = var10;
            double var12 = var9 == bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr.SMOOTH ? Math.abs(var1) * -Math.expm1(-8.0 * var5) : Math.abs(var1);
            double var14 = Math.min(var12, Math.min(var3, 720.0) * var5);
            double var16 = var14 + this.bymgvkrcaldthpxymwk;
            double var18 = Math.floor((Math.min(var16, Math.abs(var1)) + 1.0E-10) / var7) * var7;
            var18 = Math.min(var18, Math.floor((Math.abs(var1) + 1.0E-10) / var7) * var7);
            this.bymgvkrcaldthpxymwk = bdyoawrbljahdmcyqqi.bvgzgwrclrwtmyyzdmz(var16 - var18, 0.0, var7);
            return var10 * var18;
         } else {
            this.bobwzwehhhdsnmvhjhg();
            return 0.0;
         }
      }

      void bobwzwehhhdsnmvhjhg() {
         this.bymgvkrcaldthpxymwk = this.bnvewvhoejrucbcqcei = 0.0;
      }
   }
}
