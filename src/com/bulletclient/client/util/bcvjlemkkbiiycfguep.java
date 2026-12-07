package com.bulletclient.client.util;

public final class bcvjlemkkbiiycfguep {
   public static final long bljfcopxcmooabjtbio = 100000000L;
   public static final long bknobbdqqzljhxzcfra = 200000000L;
   private static final double baiwgedynmtjoqjjwha = 5.0E7;

   private bcvjlemkkbiiycfguep() {
   }

   public static boolean benumylyzzmtucdkghr(boolean var0, long var1, long var3) {
      return !var0 || var1 - var3 >= 100000000L;
   }

   public static boolean bjvqnojiszkxaonlyjy(long var0) {
      return var0 >= 0L && var0 <= 200000000L;
   }

   public static boolean bkctflqpmnptkckehdv(bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw var0, bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw var1) {
      if (var0 != null && var1 != null && var0.finite() && var1.finite()) {
         double var2 = var0.x - var1.x;
         double var4 = var0.y - var1.y;
         double var6 = var0.z - var1.z;
         return var2 * var2 + var4 * var4 + var6 * var6 <= 2.25;
      } else {
         return false;
      }
   }

   public static boolean bsxubcxqdnuuobulofm(long var0, long var2, long var4) {
      long var6 = var0 - var2;
      return var6 >= 0L && (var4 == 0L || var6 < var4);
   }

   public static boolean bgwhwihbukxgcmfkmlw(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      return var0 && var1 && var4;
   }

   public static double bkctflqpmnptkckehdv(bcvjlemkkbiiycfguep.bkctflqpmnptkckehdv var0) {
      if (var0 != null
         && var0.eye != null
         && var0.motion != null
         && var0.target != null
         && var0.targetMotion != null
         && var0.eye.finite()
         && var0.motion.finite()
         && var0.targetMotion.finite()
         && var0.target.valid()
         && Double.isFinite(var0.feetY)
         && Double.isFinite(var0.leadTicks)
         && !(var0.leadTicks < 3.0)
         && !(var0.leadTicks > 10.0)
         && bjvqnojiszkxaonlyjy(var0.sampleAgeNanos)
         && !(var0.motion.y >= -0.05)) {
         double var1 = var0.sampleAgeNanos / 5.0E7;
         double var3 = var0.targetMotion.x * var1;
         double var5 = var0.targetMotion.y * var1;
         double var7 = var0.targetMotion.z * var1;
         double var9 = var0.motion.x - var0.targetMotion.x;
         double var11 = var0.motion.y - var0.targetMotion.y;
         double var13 = var0.motion.z - var0.targetMotion.z;
         if (!(var11 >= -0.05) && !(var0.feetY - (var0.target.maxY + var5) < 2.25)) {
            double var15 = bvgzgwrclrwtmyyzdmz(var0.eye.x, var0.target.minX + var3, var0.target.maxX + var3) - var0.eye.x;
            double var17 = bvgzgwrclrwtmyyzdmz(var0.eye.y, var0.target.minY + var5, var0.target.maxY + var5) - var0.eye.y;
            double var19 = bvgzgwrclrwtmyyzdmz(var0.eye.z, var0.target.minZ + var7, var0.target.maxZ + var7) - var0.eye.z;
            double var21 = var9 * var9 + var11 * var11 + var13 * var13;
            double var23 = var15 * var9 + var17 * var11 + var19 * var13;
            if (!(var21 < 0.0025) && !(var23 <= 0.0)) {
               double var25 = var23 / var21;
               if (!(var25 < 2.0) && !(var25 > var0.leadTicks)) {
                  double var27 = var0.eye.x + var0.motion.x * var25;
                  double var29 = var0.eye.y + var0.motion.y * var25;
                  double var31 = var0.eye.z + var0.motion.z * var25;
                  var3 += var0.targetMotion.x * var25;
                  var5 += var0.targetMotion.y * var25;
                  var7 += var0.targetMotion.z * var25;
                  double var33 = bvgzgwrclrwtmyyzdmz(var27, var0.target.minX + var3, var0.target.maxX + var3) - var27;
                  double var35 = bvgzgwrclrwtmyyzdmz(var29, var0.target.minY + var5, var0.target.maxY + var5) - var29;
                  double var37 = bvgzgwrclrwtmyyzdmz(var31, var0.target.minZ + var7, var0.target.maxZ + var7) - var31;
                  return var33 * var33 + var35 * var35 + var37 * var37 <= 5.0625 ? var25 : Double.POSITIVE_INFINITY;
               } else {
                  return Double.POSITIVE_INFINITY;
               }
            } else {
               return Double.POSITIVE_INFINITY;
            }
         } else {
            return Double.POSITIVE_INFINITY;
         }
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   public record benumylyzzmtucdkghr(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      boolean valid() {
         return new bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw(this.minX, this.minY, this.minZ).finite()
            && new bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw(this.maxX, this.maxY, this.maxZ).finite()
            && this.minX <= this.maxX
            && this.minY <= this.maxY
            && this.minZ <= this.maxZ;
      }
   }

   public record bfxqezogxjgsojjjzvw(double x, double y, double z) {
      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public record bkctflqpmnptkckehdv(
      bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw eye,
      bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw motion,
      double feetY,
      bcvjlemkkbiiycfguep.benumylyzzmtucdkghr target,
      bcvjlemkkbiiycfguep.bfxqezogxjgsojjjzvw targetMotion,
      long sampleAgeNanos,
      double leadTicks
   ) {
   }
}
