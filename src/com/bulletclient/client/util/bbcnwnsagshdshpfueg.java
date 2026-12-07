package com.bulletclient.client.util;

public final class bbcnwnsagshdshpfueg {
   public static final double bqxesuuvdfqjpqikleh = 0.99;
   public static final double blzxaxqbmliduhvursr = 0.05;
   public static final int blzzhsgpfbkdfuigvec = 80;
   private static final double buhwhsigythhcccaobc = 0.25;

   private bbcnwnsagshdshpfueg() {
   }

   public static double bqkqvgrdkneczhplnqo(int var0) {
      double var1 = Math.max(0, var0) / 20.0;
      return Math.min(1.0, (var1 * var1 + 2.0 * var1) / 3.0);
   }

   public static bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var0,
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var1,
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var2,
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var3,
      double var4,
      double var6
   ) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var0.finite()
         && var1.finite()
         && var2.finite()
         && var3.finite()
         && Double.isFinite(var4)
         && !(var4 <= 0.0)
         && Double.isFinite(var6)
         && !(var6 < 0.0)) {
         bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var8 = var1.subtract(var0);
         if (var8.lengthSquared() < 1.0E-8) {
            return null;
         } else {
            bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var9 = var2.scale(var6);
            double var10 = 1.0E-5;
            if (bkctflqpmnptkckehdv(var8, var9, var3, var4, var10) <= 0.0) {
               return null;
            } else {
               for (double var12 = 0.25; var12 <= 80.0; var12 += 0.25) {
                  if (bkctflqpmnptkckehdv(var8, var9, var3, var4, var12) <= 0.0) {
                     double var14 = var10;
                     double var16 = var12;

                     for (int var18 = 0; var18 < 36; var18++) {
                        double var19 = (var14 + var16) * 0.5;
                        if (bkctflqpmnptkckehdv(var8, var9, var3, var4, var19) > 0.0) {
                           var14 = var19;
                        } else {
                           var16 = var19;
                        }
                     }

                     double var25 = (var14 + var16) * 0.5;
                     bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var20 = bkctflqpmnptkckehdv(var8, var9, var3, var25);
                     double var21 = Math.sqrt(var20.lengthSquared());
                     if (Double.isFinite(var21) && !(var21 <= 0.0)) {
                        var20 = var20.scale(var4 / var21);
                        float var23 = (float)(Math.toDegrees(Math.atan2(var20.z, var20.x)) - 90.0);
                        float var24 = (float)(-Math.toDegrees(Math.atan2(var20.y, Math.hypot(var20.x, var20.z))));
                        return new bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv(var23, var24, var25, var20.add(var3));
                     }

                     return null;
                  }

                  var10 = var12;
               }

               return null;
            }
         }
      } else {
         return null;
      }
   }

   public static bbcnwnsagshdshpfueg.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var0, bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var1, double var2
   ) {
      if (!(var2 < 0.0) && Double.isFinite(var2)) {
         double var4 = bcifyccxyqvmcodcekh(var2);
         double var6 = 0.05 * (var2 - var4) / 0.010000000000000009;
         return var0.add(var1.scale(var4)).add(new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(0.0, -var6, 0.0));
      } else {
         throw new IllegalArgumentException("Invalid flight time");
      }
   }

   private static double bcifyccxyqvmcodcekh(double var0) {
      int var2 = (int)Math.floor(var0);
      double var3 = Math.pow(0.99, var2);
      return (1.0 - var3) / 0.010000000000000009 + (var0 - var2) * var3;
   }

   private static bbcnwnsagshdshpfueg.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var0, bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var1, bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var2, double var3
   ) {
      double var5 = bcifyccxyqvmcodcekh(var3);
      double var7 = 0.05 * (var3 - var5) / 0.010000000000000009;
      return var0.add(var1.scale(var3)).add(new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(0.0, var7, 0.0)).scale(1.0 / var5).subtract(var2);
   }

   private static double bkctflqpmnptkckehdv(
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var0,
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var1,
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var2,
      double var3,
      double var5
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var5).lengthSquared() - var3 * var3;
   }

   public record benumylyzzmtucdkghr(double x, double y, double z) {
      public bbcnwnsagshdshpfueg.benumylyzzmtucdkghr add(bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var1) {
         return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public bbcnwnsagshdshpfueg.benumylyzzmtucdkghr subtract(bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var1) {
         return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      public bbcnwnsagshdshpfueg.benumylyzzmtucdkghr scale(double var1) {
         return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(this.x * var1, this.y * var1, this.z * var1);
      }

      public double lengthSquared() {
         return this.x * this.x + this.y * this.y + this.z * this.z;
      }

      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch, double flightTicks, bbcnwnsagshdshpfueg.benumylyzzmtucdkghr launchVelocity) {
   }
}
