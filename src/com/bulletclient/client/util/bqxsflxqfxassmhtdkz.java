package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bqxsflxqfxassmhtdkz {
   private static final double bwtqsxubjibhtvmohjf = 1.0E-7;

   private bqxsflxqfxassmhtdkz() {
   }

   public static bqxsflxqfxassmhtdkz.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var0,
      bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx var1,
      int var2,
      double var3,
      bqxsflxqfxassmhtdkz.benumylyzzmtucdkghr var5
   ) {
      if (bkctflqpmnptkckehdv(var1) && Double.isFinite(var3) && !(var3 < 0.0) && !(var3 > 1.0) && var2 > 0) {
         bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var6 = var0;
         bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx var7 = var1;

         for (int var8 = 1; var8 <= var2; var8++) {
            ArrayList var9 = new ArrayList();

            for (bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var11 : var5.colliders(var6.swept(var7))) {
               var9.add(var11);
            }

            double var24 = bkctflqpmnptkckehdv(var6, var9, 1, var7.y);
            bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var12 = var6.move(0.0, var24, 0.0);
            double var14;
            double var16;
            bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var25;
            if (Math.abs(var7.x) < Math.abs(var7.z)) {
               var16 = bkctflqpmnptkckehdv(var12, var9, 2, var7.z);
               var25 = var12.move(0.0, 0.0, var16);
               var14 = bkctflqpmnptkckehdv(var25, var9, 0, var7.x);
               var25 = var25.move(var14, 0.0, 0.0);
            } else {
               var14 = bkctflqpmnptkckehdv(var12, var9, 0, var7.x);
               var25 = var12.move(var14, 0.0, 0.0);
               var16 = bkctflqpmnptkckehdv(var25, var9, 2, var7.z);
               var25 = var25.move(0.0, 0.0, var16);
            }

            if (var7.y < 0.0 && var24 > var7.y + 1.0E-7) {
               bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx var27 = bkctflqpmnptkckehdv(var25, var9);
               if (var27 == null) {
                  var27 = bkctflqpmnptkckehdv(var12, var9);
               }

               return var27 == null ? null : new bqxsflxqfxassmhtdkz.bfxqezogxjgsojjjzvw(var27, var8);
            }

            var6 = var25;
            double var18 = Math.abs(var14 - var7.x) > 1.0E-7 ? 0.0 : var7.x * var3;
            double var20 = Math.abs(var16 - var7.z) > 1.0E-7 ? 0.0 : var7.z * var3;
            double var22 = Math.abs(var24 - var7.y) > 1.0E-7 ? 0.0 : var7.y;
            var7 = new bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx(var18, (var22 - 0.08) * 0.98, var20);
         }

         return null;
      } else {
         return null;
      }
   }

   private static double bkctflqpmnptkckehdv(
      bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var0, List<bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv> var1, int var2, double var3
   ) {
      if (Math.abs(var3) < 1.0E-7) {
         return var3;
      } else {
         int var5 = (var2 + 1) % 3;
         int var6 = (var2 + 2) % 3;

         for (bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var8 : var1) {
            if (btewvctgzwuxdhjclwb(var0.min(var5), var0.max(var5), var8.min(var5), var8.max(var5))
               && btewvctgzwuxdhjclwb(var0.min(var6), var0.max(var6), var8.min(var6), var8.max(var6))) {
               if (var3 > 0.0 && var0.max(var2) <= var8.min(var2) + 1.0E-7) {
                  var3 = Math.min(var3, Math.max(0.0, var8.min(var2) - var0.max(var2)));
               } else if (var3 < 0.0 && var0.min(var2) >= var8.max(var2) - 1.0E-7) {
                  var3 = Math.max(var3, Math.min(0.0, var8.max(var2) - var0.min(var2)));
               }
            }
         }

         return var3;
      }
   }

   private static bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var0, List<bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv> var1
   ) {
      bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx var2 = null;
      double var3 = 0.0;

      for (bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var6 : var1) {
         if (!(Math.abs(var0.minY - var6.maxY) > 1.0E-7)) {
            double var7 = Math.max(var0.minX, var6.minX);
            double var9 = Math.min(var0.maxX, var6.maxX);
            double var11 = Math.max(var0.minZ, var6.minZ);
            double var13 = Math.min(var0.maxZ, var6.maxZ);
            if (!(var9 - var7 <= 1.0E-7) && !(var13 - var11 <= 1.0E-7)) {
               double var15 = (var9 - var7) * (var13 - var11);
               if (var15 > var3) {
                  var3 = var15;
                  var2 = new bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx((var7 + var9) * 0.5, var6.maxY, (var11 + var13) * 0.5);
               }
            }
         }
      }

      return var2;
   }

   private static boolean btewvctgzwuxdhjclwb(double var0, double var2, double var4, double var6) {
      return var2 > var4 + 1.0E-7 && var0 < var6 - 1.0E-7;
   }

   private static boolean bkctflqpmnptkckehdv(bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx var0) {
      return Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z);
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr {
      Iterable<bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv> colliders(bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv var1);
   }

   public record bfxqezogxjgsojjjzvw(bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx aim, int tick) {
   }

   public record bkctflqpmnptkckehdv(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      private bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv move(double var1, double var3, double var5) {
         return new bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv(
            this.minX + var1, this.minY + var3, this.minZ + var5, this.maxX + var1, this.maxY + var3, this.maxZ + var5
         );
      }

      private bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv swept(bqxsflxqfxassmhtdkz.bvvjsfohvxmiundfxqx var1) {
         return new bqxsflxqfxassmhtdkz.bkctflqpmnptkckehdv(
            this.minX + Math.min(0.0, var1.x),
            this.minY + Math.min(0.0, var1.y),
            this.minZ + Math.min(0.0, var1.z),
            this.maxX + Math.max(0.0, var1.x),
            this.maxY + Math.max(0.0, var1.y),
            this.maxZ + Math.max(0.0, var1.z)
         );
      }

      private double min(int var1) {
         return var1 == 0 ? this.minX : (var1 == 1 ? this.minY : this.minZ);
      }

      private double max(int var1) {
         return var1 == 0 ? this.maxX : (var1 == 1 ? this.maxY : this.maxZ);
      }
   }

   public record bvvjsfohvxmiundfxqx(double x, double y, double z) {
   }
}
