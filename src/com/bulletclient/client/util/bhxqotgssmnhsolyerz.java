package com.bulletclient.client.util;

public final class bhxqotgssmnhsolyerz {
   private Object bdsciqtqgzqcygrvnsw;
   private Object booqgceubyqzpxoebnt;
   private double bszkahihejoyntxgksm;
   private bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx bbedkycvoipfcuwddql;
   private double bejcuwyrkifxwztsien;
   private final bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv bnawgphqvcnbkidmhpt = new bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv();
   private final bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv betbucadxrudozukxvg = new bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv();

   public void bobwzwehhhdsnmvhjhg() {
      this.bdsciqtqgzqcygrvnsw = null;
      this.booqgceubyqzpxoebnt = null;
      this.bszkahihejoyntxgksm = 0.0;
      this.bbedkycvoipfcuwddql = null;
      this.bejcuwyrkifxwztsien = 0.0;
      this.bnawgphqvcnbkidmhpt.bobwzwehhhdsnmvhjhg();
      this.betbucadxrudozukxvg.bobwzwehhhdsnmvhjhg();
   }

   public bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      Object var1,
      Object var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var17
   ) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var5, var7, var9, var11, var13, var15, var17, bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY, false);
   }

   public bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      Object var1,
      Object var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var17,
      bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx var18,
      boolean var19
   ) {
      if (var18 == null) {
         var18 = bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY;
      }

      if (var17 == null
         || var1 == null
         || var2 == null
         || !bkctflqpmnptkckehdv(var3, var5, var7, var9, var11, var13, var15)
         || var13 <= 0.0
         || var13 > 0.1
         || var15 <= 0.0
         || !bkctflqpmnptkckehdv(
            var17.strength(),
            var17.friction(),
            var17.yawRate(),
            var17.pitchRate(),
            var17.acceleration(),
            var17.handRatio(),
            var17.deadzone(),
            var17.responseSeconds(),
            var17.driveRate()
         )
         || var17.strength() <= 0.0
         || var17.handRatio() <= 0.0
         || var11 <= 0.0) {
         this.bobwzwehhhdsnmvhjhg();
         return new bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(Double.isFinite(var3) ? var3 : 0.0, Double.isFinite(var5) ? var5 : 0.0);
      } else if (Math.hypot(var3, var5) <= 1.0E-9) {
         if (var18 == bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY
            || this.bdsciqtqgzqcygrvnsw != var1
            || this.booqgceubyqzpxoebnt != var2
            || this.bszkahihejoyntxgksm != var15
            || this.bbedkycvoipfcuwddql != var18) {
            this.bobwzwehhhdsnmvhjhg();
         }

         this.bejcuwyrkifxwztsien = 0.0;
         return new bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(var3, var5);
      } else {
         if (this.bdsciqtqgzqcygrvnsw != var1 || this.booqgceubyqzpxoebnt != var2 || this.bszkahihejoyntxgksm != var15 || this.bbedkycvoipfcuwddql != var18) {
            this.bobwzwehhhdsnmvhjhg();
            this.bdsciqtqgzqcygrvnsw = var1;
            this.booqgceubyqzpxoebnt = var2;
            this.bszkahihejoyntxgksm = var15;
            this.bbedkycvoipfcuwddql = var18;
         }

         double var20 = Math.hypot(var3, var5);
         double var22 = var18 == bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY
            ? bvgzgwrclrwtmyyzdmz(var20 / var13 / Math.max(1.0, var17.driveRate()), 0.0, 1.0)
            : (var18 == bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.GENTLE ? 0.65 : 1.0);
         double var24 = bvgzgwrclrwtmyyzdmz(var17.strength(), 0.0, 1.0) * bvgzgwrclrwtmyyzdmz(var11, 0.0, 1.0) * var22;
         this.bejcuwyrkifxwztsien = var24;
         boolean var26 = var18 != bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY && var19;
         double var27 = this.bnawgphqvcnbkidmhpt
            .bkctflqpmnptkckehdv(
               var3, var7, var24, var13, Math.max(0.0, var17.yawRate()), var17, var18 != bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY, var26
            );
         double var29 = this.betbucadxrudozukxvg
            .bkctflqpmnptkckehdv(
               var5, var9, var24, var13, Math.max(0.0, var17.pitchRate()), var17, var18 != bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx.LEGACY, var26
            );
         double var31 = Math.hypot(var27, var29);
         double var33 = var20 * bvgzgwrclrwtmyyzdmz(var17.handRatio(), 0.0, 2.0);
         if (var31 > var33 && var31 > 0.0) {
            double var35 = var33 / var31;
            var27 *= var35;
            var29 *= var35;
            this.bnawgphqvcnbkidmhpt.bynxqmqnymjozlvbyvf *= var35;
            this.betbucadxrudozukxvg.bynxqmqnymjozlvbyvf *= var35;
         }

         return new bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(
            var3 + this.bnawgphqvcnbkidmhpt.bkctflqpmnptkckehdv(var27, var3, var7, this.bszkahihejoyntxgksm, var17, var26),
            var5 + this.betbucadxrudozukxvg.bkctflqpmnptkckehdv(var29, var5, var9, this.bszkahihejoyntxgksm, var17, var26)
         );
      }
   }

   public double bblopnmrlkitflxzhvo() {
      return this.bejcuwyrkifxwztsien;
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

   public record benumylyzzmtucdkghr(
      double strength,
      double friction,
      double yawRate,
      double pitchRate,
      double acceleration,
      double handRatio,
      double deadzone,
      double responseSeconds,
      double driveRate,
      boolean yieldAway
   ) {
   }

   public record bfxqezogxjgsojjjzvw(double yaw, double pitch) {
   }

   private static final class bkctflqpmnptkckehdv {
      private double bynxqmqnymjozlvbyvf;
      private double bymgvkrcaldthpxymwk;

      private void bobwzwehhhdsnmvhjhg() {
         this.bynxqmqnymjozlvbyvf = 0.0;
         this.bymgvkrcaldthpxymwk = 0.0;
      }

      private double bkctflqpmnptkckehdv(
         double var1, double var3, double var5, double var7, double var9, bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var11, boolean var12, boolean var13
      ) {
         double var14 = Math.max(0.0, var11.deadzone());
         boolean var16 = var1 != 0.0 && Math.signum(var1) != Math.signum(var3);
         boolean var17 = var1 * var3 > 0.0 && Math.abs(var1) >= Math.abs(var3) - var14;
         if (!var13 || !(var9 > 0.0) || !(var5 > 0.0) || !(Math.abs(var3) <= var14) && !var17 || var11.yieldAway() && var16 && Math.abs(var3) > var14) {
            if (!(var9 <= 0.0) && !(var5 <= 0.0) && !(Math.abs(var3) <= var14) && !var17 && (!var11.yieldAway() || !var16)) {
               double var18 = var1 * bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(var11.friction(), 0.0, 0.9) * var5;
               double var20 = var3 - (var1 - var18);
               double var22 = Math.copySign(Math.max(0.0, Math.abs(var20) - var14), var20);
               double var24 = var12 ? Math.copySign(Math.max(0.0, Math.abs(var3) - var14), var3) : var22;
               double var26 = bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(var24 * 18.0 * var5, -var9, var9);
               if (Math.signum(var26) != Math.signum(this.bynxqmqnymjozlvbyvf)) {
                  this.bynxqmqnymjozlvbyvf = 0.0;
               }

               double var28 = this.bynxqmqnymjozlvbyvf;
               double var30 = bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(var11.responseSeconds(), 0.001, 1.0);
               double var32 = this.bynxqmqnymjozlvbyvf + (var26 - this.bynxqmqnymjozlvbyvf) * -Math.expm1(-var7 / var30);
               if (var11.acceleration() <= 0.0) {
                  this.bynxqmqnymjozlvbyvf = var32;
               } else {
                  double var34 = var11.acceleration() * var7;
                  this.bynxqmqnymjozlvbyvf = this.bynxqmqnymjozlvbyvf
                     + bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(var32 - this.bynxqmqnymjozlvbyvf, -var34, var34);
               }

               double var40 = (var12 ? (var28 + this.bynxqmqnymjozlvbyvf) * 0.5 : this.bynxqmqnymjozlvbyvf) * var7;
               double var36 = Math.copySign(Math.min(Math.abs(var40), Math.abs(var22)), var22);
               double var38 = var36 - var18;
               return bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(var38, -var9 * var7, var9 * var7);
            } else {
               this.bobwzwehhhdsnmvhjhg();
               return 0.0;
            }
         } else {
            this.bynxqmqnymjozlvbyvf = 0.0;
            return bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(
               -var1 * bhxqotgssmnhsolyerz.bvgzgwrclrwtmyyzdmz(var11.friction(), 0.0, 0.9) * var5, -var9 * var7, var9 * var7
            );
         }
      }

      private double bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, bhxqotgssmnhsolyerz.benumylyzzmtucdkghr var9, boolean var10) {
         if (var1 == 0.0) {
            this.bymgvkrcaldthpxymwk = 0.0;
            return 0.0;
         } else {
            if (this.bymgvkrcaldthpxymwk != 0.0 && Math.signum(this.bymgvkrcaldthpxymwk) != Math.signum(var1)) {
               this.bymgvkrcaldthpxymwk = 0.0;
            }

            double var11 = var1 + this.bymgvkrcaldthpxymwk;
            double var13 = Math.copySign(Math.floor(Math.abs(var11) / var7 + 1.0E-10) * var7, var11);
            double var15 = Double.POSITIVE_INFINITY;
            if (var3 != 0.0 && Math.signum(var13) != Math.signum(var3)) {
               var15 = Math.abs(var3);
            }

            double var17 = var5 - var3;
            boolean var19 = var3 != 0.0 && Math.signum(var13) != Math.signum(var3);
            if (Math.signum(var13) == Math.signum(var17) && (!var10 || !var19)) {
               var15 = Math.min(var15, Math.max(0.0, Math.abs(var17) - Math.max(0.0, var9.deadzone())));
            }

            if (Math.abs(var13) > var15) {
               var13 = Math.copySign(Math.floor(var15 / var7 + 1.0E-10) * var7, var13);
               this.bymgvkrcaldthpxymwk = 0.0;
            } else {
               this.bymgvkrcaldthpxymwk = var11 - var13;
            }

            return var13;
         }
      }
   }

   public static enum bvvjsfohvxmiundfxqx {
      TRACKING,
      GENTLE,
      LEGACY;
   }
}
