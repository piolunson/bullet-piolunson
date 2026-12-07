package com.bulletclient.client.util;

public final class bhchzcpptyvoksmewkr {
   private final bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv bnycqnvktvgqqsxgcty = new bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv();
   private final bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv boesxmkxiudxwtufdla = new bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv();
   private Object bdsciqtqgzqcygrvnsw;
   private Object booqgceubyqzpxoebnt;
   private double bszkahihejoyntxgksm;
   private double bejcuwyrkifxwztsien;
   private bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx bjykpyfvgdkpgxzoxsx;
   private boolean bnsrnqebngpfbphinoi;

   public void bobwzwehhhdsnmvhjhg() {
      this.bdsciqtqgzqcygrvnsw = this.booqgceubyqzpxoebnt = null;
      this.bjykpyfvgdkpgxzoxsx = null;
      this.bszkahihejoyntxgksm = this.bejcuwyrkifxwztsien = 0.0;
      this.bnycqnvktvgqqsxgcty.bobwzwehhhdsnmvhjhg();
      this.boesxmkxiudxwtufdla.bobwzwehhhdsnmvhjhg();
   }

   public bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      Object var1,
      Object var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var17,
      bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx var18,
      boolean var19,
      boolean var20
   ) {
      if (var1 != null
         && var2 != null
         && var17 != null
         && var18 != null
         && bkctflqpmnptkckehdv(var3, var5, var7, var9, var11, var13, var15)
         && bkctflqpmnptkckehdv(
            var17.strength(),
            var17.friction(),
            var17.yawRate(),
            var17.pitchRate(),
            var17.acceleration(),
            var17.adjustmentRatio(),
            var17.deadzone(),
            var17.responseSeconds(),
            var17.driveRate()
         )
         && !(var13 <= 0.0)
         && !(var13 > 0.25)
         && !(var15 <= 0.0)
         && !(var17.strength() <= 0.0)
         && !(var17.adjustmentRatio() <= 0.0)
         && !(var11 <= 0.0)) {
         if (var1 != this.bdsciqtqgzqcygrvnsw
            || var2 != this.booqgceubyqzpxoebnt
            || var15 != this.bszkahihejoyntxgksm
            || var18 != this.bjykpyfvgdkpgxzoxsx
            || var19 != this.bnsrnqebngpfbphinoi) {
            this.bobwzwehhhdsnmvhjhg();
            this.bdsciqtqgzqcygrvnsw = var1;
            this.booqgceubyqzpxoebnt = var2;
            this.bszkahihejoyntxgksm = var15;
            this.bjykpyfvgdkpgxzoxsx = var18;
            this.bnsrnqebngpfbphinoi = var19;
         }

         if (!var19 && Math.hypot(var3, var5) <= 1.0E-9) {
            this.bejcuwyrkifxwztsien = 0.0;
            return new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(0.0, 0.0);
         } else {
            double var21 = Math.hypot(var3, var5);
            double var23 = var18 == bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx.GENTLE ? 0.65 : 1.0;
            if (var18 == bhchzcpptyvoksmewkr.bvvjsfohvxmiundfxqx.LEGACY && !var19) {
               var23 *= bvgzgwrclrwtmyyzdmz(var21 / var13 / Math.max(1.0, var17.driveRate()), 0.0, 1.0);
            }

            double var25 = bvgzgwrclrwtmyyzdmz(var17.strength(), 0.0, 1.0) * bvgzgwrclrwtmyyzdmz(var11, 0.0, 1.0) * var23;
            if (var19) {
               var25 *= bvgzgwrclrwtmyyzdmz(var17.adjustmentRatio(), 0.0, 2.0);
            }

            var25 = bvgzgwrclrwtmyyzdmz(var25, 0.0, 1.0);
            this.bejcuwyrkifxwztsien = var25;
            double var27 = this.bnycqnvktvgqqsxgcty.bkctflqpmnptkckehdv(var3, var7, var25, var13, var15, Math.max(0.0, var17.yawRate()), var17, var19, var20);
            double var29 = this.boesxmkxiudxwtufdla.bkctflqpmnptkckehdv(var5, var9, var25, var13, var15, Math.max(0.0, var17.pitchRate()), var17, var19, var20);
            return new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var27, var29);
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(0.0, 0.0);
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
      return Math.max(var2, Math.min(var4, var0));
   }

   public record benumylyzzmtucdkghr(
      double strength,
      double friction,
      double yawRate,
      double pitchRate,
      double acceleration,
      double adjustmentRatio,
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
      private double bojrkgtcjrpsffaqruz;

      private void bobwzwehhhdsnmvhjhg() {
         this.bynxqmqnymjozlvbyvf = this.bymgvkrcaldthpxymwk = this.bojrkgtcjrpsffaqruz = 0.0;
      }

      private double bkctflqpmnptkckehdv(
         double var1,
         double var3,
         double var5,
         double var7,
         double var9,
         double var11,
         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var13,
         boolean var14,
         boolean var15
      ) {
         double var16 = Math.max(0.0, var13.deadzone());
         double var18 = var3 + var1;
         boolean var20 = var1 * var18 < 0.0 && Math.abs(var18) > var16;
         boolean var21 = var1 * var18 > 0.0 && Math.abs(var1) > Math.abs(var18) + var16;
         this.bojrkgtcjrpsffaqruz = Math.max(0.0, this.bojrkgtcjrpsffaqruz - var7);
         if (var13.yieldAway() && (var20 || var21)) {
            this.bojrkgtcjrpsffaqruz = 0.12;
         }

         if (!(var11 <= 0.0) && !(var5 <= 0.0) && (!var13.yieldAway() || !(this.bojrkgtcjrpsffaqruz > 0.0))) {
            double var22 = var15 ? var1 * bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var13.friction(), 0.0, 0.9) * var5 : 0.0;
            var22 = Math.copySign(Math.min(Math.abs(var22), var11 * var7), var22);
            if (!var14) {
               var22 = Math.copySign(
                  Math.min(Math.abs(var22), Math.abs(var1) * bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var13.adjustmentRatio(), 0.0, 2.0)), var22
               );
            }

            double var24 = var3 + var22;
            if (Math.abs(var24) <= var16) {
               this.bynxqmqnymjozlvbyvf = this.bymgvkrcaldthpxymwk = 0.0;
               return -var22;
            } else {
               double var26 = var7;
               double var28 = 0.0;
               double var30 = var11 * Math.min(1.0, var5);
               this.bynxqmqnymjozlvbyvf = bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(this.bynxqmqnymjozlvbyvf, -var30, var30);

               while (var26 > 1.0E-9) {
                  double var32 = Math.min(var26, 0.008333333333333333);
                  double var34 = Math.max(0.0, Math.abs(var24 - var28) - var16);
                  double var36 = Math.copySign(Math.min(var30, var34 * 24.0 * var5), var24);
                  double var38 = bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var13.responseSeconds(), 0.001, 1.0);
                  double var40 = this.bynxqmqnymjozlvbyvf;
                  double var42 = var36 + (var40 - var36) * Math.exp(-var32 / var38);
                  double var44;
                  if (var13.acceleration() > 0.0 && Math.abs(var42 - var40) > var13.acceleration() * var32) {
                     var42 = var40 + Math.copySign(var13.acceleration() * var32, var42 - var40);
                     var44 = (var40 + var42) * 0.5 * var32;
                  } else {
                     var44 = var36 * var32 + (var40 - var36) * var38 * -Math.expm1(-var32 / var38);
                  }

                  this.bynxqmqnymjozlvbyvf = bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var42, -var30, var30);
                  if (var44 * var24 > 0.0) {
                     var28 += Math.copySign(Math.min(Math.abs(var44), var34), var24);
                  }

                  var26 -= var32;
               }

               if (!var14) {
                  double var47 = Math.abs(var1) * bhchzcpptyvoksmewkr.bvgzgwrclrwtmyyzdmz(var13.adjustmentRatio(), 0.0, 2.0);
                  var28 = Math.copySign(Math.min(Math.abs(var28), Math.max(0.0, var47 - Math.abs(var22))), var28);
               }

               if (var28 * var22 < 0.0) {
                  var28 = Math.copySign(Math.min(Math.abs(var28), Math.max(0.0, var11 * var7 - Math.abs(var22))), var28);
               }

               if (var28 == 0.0) {
                  this.bymgvkrcaldthpxymwk = 0.0;
               } else {
                  if (this.bymgvkrcaldthpxymwk * var28 < 0.0) {
                     this.bymgvkrcaldthpxymwk = 0.0;
                  }

                  double var48 = var28 + this.bymgvkrcaldthpxymwk;
                  double var49 = Math.copySign(Math.floor(Math.abs(var48) / var9 + 1.0E-10) * var9, var48);
                  double var51 = Math.max(0.0, Math.abs(var24) - var16);
                  var49 = Math.copySign(Math.min(Math.abs(var49), Math.floor(var51 / var9 + 1.0E-10) * var9), var49);
                  if (var1 * var49 < 0.0) {
                     var49 = Math.copySign(Math.min(Math.abs(var49), Math.max(0.0, Math.abs(var1) - Math.abs(var22))), var49);
                  }

                  this.bymgvkrcaldthpxymwk = var48 - var49;
                  if (Math.abs(this.bymgvkrcaldthpxymwk) > var9) {
                     this.bymgvkrcaldthpxymwk = Math.copySign(var9, this.bymgvkrcaldthpxymwk);
                  }

                  var28 = var49;
               }

               return var28 - var22;
            }
         } else {
            this.bynxqmqnymjozlvbyvf = this.bymgvkrcaldthpxymwk = 0.0;
            return 0.0;
         }
      }
   }

   public static enum bvvjsfohvxmiundfxqx {
      TRACKING,
      GENTLE,
      LEGACY;
   }
}
