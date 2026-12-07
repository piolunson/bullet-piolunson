package com.bulletclient.client.util;

public final class bjfehufeduurmcsjjrz {
   private long bwrltzlpqxpygukstep;
   private double btlggtqpuywerwklkdi;
   private double bjevvcsiwiqaxslpedz;

   public void bobwzwehhhdsnmvhjhg() {
      this.bwrltzlpqxpygukstep = 0L;
   }

   public bjfehufeduurmcsjjrz.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      long var1, double var3, double var5, double var7, int var9, int var10, double var11, double var13, double var15
   ) {
      long var17 = var1 - this.bwrltzlpqxpygukstep;
      double var19 = Math.IEEEremainder(var3 - this.btlggtqpuywerwklkdi, 360.0);
      double var21 = var5 - this.bjevvcsiwiqaxslpedz;
      boolean var23 = this.bwrltzlpqxpygukstep != 0L;
      this.bwrltzlpqxpygukstep = var1;
      this.btlggtqpuywerwklkdi = var3;
      this.bjevvcsiwiqaxslpedz = var5;
      if (var23
         && var17 > 0L
         && var17 <= 100000000L
         && Double.isFinite(var19)
         && Double.isFinite(var21)
         && Double.isFinite(var7)
         && !(var7 < 10.0)
         && !(var7 > 175.0)
         && var9 > 0
         && var10 > 0
         && Double.isFinite(var11)
         && Double.isFinite(var13)
         && Double.isFinite(var15)
         && !(var11 <= 0.0)
         && !(var13 <= 0.0)
         && !(var15 <= 0.0)
         && !(Math.abs(var19) > 45.0)
         && !(Math.abs(var21) > 45.0)) {
         double var24 = Math.min(var11, 32.0) * 1000000.0 / var17 * var13;
         double var26 = 1.0 / (2.0 * Math.tan(Math.toRadians(var7) / 2.0));
         double var28 = Math.toRadians(var19) * var26 * var10 / var9 * var24;
         double var30 = Math.toRadians(var21) * var26 * var24;
         double var32 = Math.hypot(var28 * var9, var30 * var10);
         if (var32 < 0.08) {
            return bjfehufeduurmcsjjrz.bkctflqpmnptkckehdv.STILL;
         } else {
            double var34 = Math.min(var15, 96.0);
            double var36 = var32 > var34 ? var34 / var32 : 1.0;
            return new bjfehufeduurmcsjjrz.bkctflqpmnptkckehdv((float)(var28 * var36), (float)(var30 * var36));
         }
      } else {
         return bjfehufeduurmcsjjrz.bkctflqpmnptkckehdv.STILL;
      }
   }

   public record bkctflqpmnptkckehdv(float x, float y) {
      public static final bjfehufeduurmcsjjrz.bkctflqpmnptkckehdv STILL = new bjfehufeduurmcsjjrz.bkctflqpmnptkckehdv(0.0F, 0.0F);

      public boolean visible() {
         return this.x != 0.0F || this.y != 0.0F;
      }
   }
}
