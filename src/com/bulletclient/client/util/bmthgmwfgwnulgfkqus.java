package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class bmthgmwfgwnulgfkqus {
   private bmthgmwfgwnulgfkqus() {
   }

   public static double benumylyzzmtucdkghr(double var0, boolean var2) {
      if (Double.isFinite(var0) && !(var0 < 0.0)) {
         return var2 ? 11.5 : 4.0 + 1.5 * Math.min(var0, 5.0);
      } else {
         return Double.NaN;
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, double var6, boolean var8, double var9
   ) {
      return var0 && !var1 && (!var3 || !var2) && Double.isFinite(var6) && var6 >= 0.0 && (var4 || var5 || var8 && var6 >= var9);
   }

   public static boolean bkctflqpmnptkckehdv(double var0, double var2, double var4, double var6, double var8, boolean var10, boolean var11) {
      if (!Double.isFinite(var0)
         || !Double.isFinite(var2)
         || !Double.isFinite(var4)
         || var4 <= 0.0
         || var0 < 0.0
         || var2 < 0.0
         || var2 > var0
         || var0 < var6
         || var0 - var2 < var8) {
         return false;
      } else {
         return var10 && var0 < var4 ? false : !var11 || var2 < var4;
      }
   }

   public static List<bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(
      bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr var0, bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr var1
   ) {
      if (var0 != null && var1 != null && var0.finite() && var1.finite()) {
         double var2 = var1.x - var0.x;
         double var4 = var1.z - var0.z;
         double var6 = Math.hypot(var2, var4);
         if (!(var6 < 0.5) && !(Math.abs(var0.x) > 3.0E7) && !(Math.abs(var0.z) > 3.0E7) && !(Math.abs(var0.y) > 3.0E7)) {
            int var8 = (int)Math.floor(var0.x);
            int var9 = (int)Math.floor(var0.y);
            int var10 = (int)Math.floor(var0.z);
            ArrayList var11 = new ArrayList();

            for (int var12 = -2; var12 <= 2; var12++) {
               for (int var13 = -2; var13 <= 2; var13++) {
                  if (var12 != 0 || var13 != 0) {
                     double var14 = var8 + var12 + 0.5 - var0.x;
                     double var16 = var10 + var13 + 0.5 - var0.z;
                     double var18 = (var14 * var2 + var16 * var4) / var6;
                     if (!(var18 <= 0.0) && !(var18 >= var6)) {
                        var11.add(new bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(var8 + var12, var9, var10 + var13));
                        var11.add(new bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(var8 + var12, var9 + 1, var10 + var13));
                     }
                  }
               }
            }

            var11.sort(Comparator.comparingDouble(var8x -> {
               double var9x = var8x.x + 0.5 - var0.x;
               double var11x = var8x.z + 0.5 - var0.z;
               double var13x = Math.abs(var9x * var4 - var11x * var2) / var6;
               return var13x * 4.0 + Math.hypot(var9x, var11x) + (var8x.y - var9) * 0.1;
            }));
            return List.copyOf(var11);
         } else {
            return List.of();
         }
      } else {
         return List.of();
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv var0, bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr var1, bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr var2
   ) {
      if (var0 != null && var1 != null && var2 != null && var1.finite() && var2.finite()) {
         double[] var3 = new double[]{var1.x, var1.y, var1.z};
         double[] var4 = new double[]{var2.x, var2.y, var2.z};
         double[] var5 = new double[]{var0.x, var0.y, var0.z};
         double var6 = 0.0;
         double var8 = 1.0;

         for (int var10 = 0; var10 < 3; var10++) {
            double var11 = var4[var10] - var3[var10];
            if (Math.abs(var11) < 1.0E-12) {
               if (var3[var10] < var5[var10] || var3[var10] > var5[var10] + 1.0) {
                  return false;
               }
            } else {
               double var13 = (var5[var10] - var3[var10]) / var11;
               double var15 = (var5[var10] + 1.0 - var3[var10]) / var11;
               var6 = Math.max(var6, Math.min(var13, var15));
               var8 = Math.min(var8, Math.max(var13, var15));
               if (var6 > var8) {
                  return false;
               }
            }
         }

         return var8 >= 0.0 && var6 <= 1.0;
      } else {
         return false;
      }
   }

   public record benumylyzzmtucdkghr(double x, double y, double z) {
      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public record bfxqezogxjgsojjjzvw(Object player, Object world, Object connection, long generation) {
      public boolean same(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1) {
         return var1 != null
            && this.player != null
            && this.world != null
            && this.connection != null
            && this.player == var1.player
            && this.world == var1.world
            && this.connection == var1.connection
            && this.generation == var1.generation;
      }
   }

   public record bkctflqpmnptkckehdv(int x, int y, int z) {
   }

   public static final class bvvjsfohvxmiundfxqx {
      private volatile bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bpqzjhfngotcdeqnhww;

      public void bkctflqpmnptkckehdv(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, int var2, int var3, long var4) {
         if (var1 != null && var1.same(var1) && var2 >= 0 && var2 <= 8 && var3 >= 0 && var3 <= 8) {
            this.bpqzjhfngotcdeqnhww = var2 == var3 ? null : new bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var1, var2, var3, var4);
         } else {
            throw new IllegalArgumentException("Invalid defensive hotbar lease");
         }
      }

      public boolean owned() {
         return this.bpqzjhfngotcdeqnhww != null;
      }

      public boolean bkctflqpmnptkckehdv(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, int var2, long var3) {
         bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var5 = this.bpqzjhfngotcdeqnhww;
         return var5 != null && var5.scene.same(var1) && var5.selected == var2 && var5.inputEpoch == var3;
      }

      public int bkctflqpmnptkckehdv(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, int var2, long var3, boolean var5) {
         bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var6 = this.bpqzjhfngotcdeqnhww;
         if (var6 == null) {
            return -1;
         } else if (!this.bkctflqpmnptkckehdv(var1, var2, var3)) {
            this.bupjcdexpmkvgzzrtxp();
            return -1;
         } else if (!var5) {
            return -1;
         } else {
            this.bpqzjhfngotcdeqnhww = null;
            return var6.original;
         }
      }

      public int benumylyzzmtucdkghr(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw var1, int var2, long var3) {
         bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var5 = this.bpqzjhfngotcdeqnhww;
         int var6 = var5 != null && this.bkctflqpmnptkckehdv(var1, var2, var3) ? var5.original : var2;
         this.bpqzjhfngotcdeqnhww = null;
         return var6;
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bpqzjhfngotcdeqnhww = null;
      }

      private record bkctflqpmnptkckehdv(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw scene, int original, int selected, long inputEpoch) {
      }
   }
}
