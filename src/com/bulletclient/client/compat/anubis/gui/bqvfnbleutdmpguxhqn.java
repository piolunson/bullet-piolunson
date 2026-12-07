package com.bulletclient.client.compat.anubis.gui;

import java.util.List;

public final class bqvfnbleutdmpguxhqn {
   public static final int briqjsvflebwnawlima = 2;
   public static final int bxespupezflugvkonkt = 11;

   private bqvfnbleutdmpguxhqn() {
   }

   public static bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(int var0, int var1, int var2) {
      int var3 = Math.max(var0, Math.max(var1, var2));
      int var4 = Math.max(5, Math.min(4096, var3) + 5);
      int var5 = 1 + (var1 >= 0 ? 1 : 0) + (var2 >= 0 ? 1 : 0);
      return new bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw(var4, var5);
   }

   public static float benumylyzzmtucdkghr(double var0) {
      if (!Double.isFinite(var0)) {
         return 0.45F;
      } else {
         double var2 = Math.max(0.0, Math.min(1.0, var0 / 160.0));
         return (float)(1.0 - 0.55 * var2 * var2 * (3.0 - 2.0 * var2));
      }
   }

   public static float bkctflqpmnptkckehdv(double var0, float var2, boolean var3) {
      if (!Double.isFinite(var0)) {
         return 0.0F;
      } else {
         return !var3 && !(var2 <= 0.0F) ? (float)Math.max(0.0, Math.min(1.0, (var0 - var2) / 4.0)) : 1.0F;
      }
   }

   public static bqvfnbleutdmpguxhqn.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(double var0, double var2, int var4, int var5) {
      float var6 = var4 * 0.5F;
      float var7 = var5 * 0.5F;
      double var8 = Math.hypot(var0, var2);
      if (Double.isFinite(var8) && !(var8 < 1.0E-6)) {
         double var10 = Math.min(var4, var5) * 0.5;
         return new bqvfnbleutdmpguxhqn.bvvjsfohvxmiundfxqx(var6 + (float)(var0 / var8 * var10), var7 + (float)(var2 / var8 * var10));
      } else {
         return new bqvfnbleutdmpguxhqn.bvvjsfohvxmiundfxqx(var6, var7);
      }
   }

   public static float bkctflqpmnptkckehdv(double var0, float var2, int var3, int var4, bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw var5) {
      float var6 = Float.isFinite(var2) ? Math.max(0.1F, Math.min(4.0F, var2)) : 1.0F;
      float var7 = 0.68F * var6 * benumylyzzmtucdkghr(var0);
      float var8 = (float)Math.max(1, var3 - 16) / Math.max(20, var5.width());
      float var9 = (float)Math.max(1, var4 - 16) / Math.max(1, var5.bottom() + 12);
      return Math.max(0.001F, Math.min(var7, Math.min(var8, var9)));
   }

   public static bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      float var0, float var1, boolean var2, int var3, int var4, bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw var5, float var6
   ) {
      float var7 = var3 * 0.5F;
      float var8 = var4 * 0.5F;
      float var9 = Float.isFinite(var0) ? var0 - var7 : 0.0F;
      float var10 = Float.isFinite(var1) ? var1 - var8 : 1.0F;
      if (!var2) {
         var9 = -var9;
         var10 = -var10;
      }

      if (Math.abs(var9) + Math.abs(var10) < 0.001F) {
         var10 = 1.0F;
      }

      float var11 = 8.0F + Math.max(20, var5.width()) * var6 * 0.5F;
      float var12 = var3 - var11;
      float var13 = 8.0F + 12.0F * var6;
      float var14 = var4 - 8 - var5.bottom() * var6;
      boolean var15 = !var2 || !Float.isFinite(var0) || !Float.isFinite(var1) || var0 < var11 || var0 > var12 || var1 < var13 || var1 > var14;
      if (!var15) {
         return new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var0, var1, false, (float)Math.atan2(var10, var9));
      } else {
         float var16 = Float.POSITIVE_INFINITY;
         if (var9 > 0.0F) {
            var16 = Math.min(var16, Math.max(0.0F, var12 - var7) / var9);
         } else if (var9 < 0.0F) {
            var16 = Math.min(var16, Math.max(0.0F, var7 - var11) / -var9);
         }

         if (var10 > 0.0F) {
            var16 = Math.min(var16, Math.max(0.0F, var14 - var8) / var10);
         } else if (var10 < 0.0F) {
            var16 = Math.min(var16, Math.max(0.0F, var8 - var13) / -var10);
         }

         if (!Float.isFinite(var16)) {
            var16 = 0.0F;
         }

         return new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
            Math.max(var11, Math.min(var12, var7 + var9 * var16)), Math.max(var13, Math.min(var14, var8 + var10 * var16)), true, (float)Math.atan2(var10, var9)
         );
      }
   }

   public static bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var0, bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw var1, float var2
   ) {
      float var3 = var1.width() * var2 * 0.5F;
      return new bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(var0.x() - var3, var0.y() + 2.0F * var2, var0.x() + var3, var0.y() + var1.bottom() * var2);
   }

   public static boolean[] bkctflqpmnptkckehdv(List<bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr> var0, float var1, float var2) {
      return bkctflqpmnptkckehdv(var0, var0, var1, var2);
   }

   public static boolean[] bkctflqpmnptkckehdv(
      List<bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr> var0, List<bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr> var1, float var2, float var3
   ) {
      if (var0.size() != var1.size()) {
         throw new IllegalArgumentException("Caption and aim-zone counts differ");
      } else {
         boolean[] var4 = new boolean[var0.size()];

         for (int var5 = 0; var5 < var0.size(); var5++) {
            bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var6 = (bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr)var0.get(var5);
            boolean var7 = false;

            for (int var8 = 0; var8 < var0.size(); var8++) {
               if (var5 != var8 && var6.intersects((bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr)var0.get(var8), 2.0F)) {
                  var7 = true;
                  break;
               }
            }

            if (!var7) {
               var4[var5] = true;
            } else if (((bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr)var1.get(var5)).contains(var2, var3, 6.0F)) {
               boolean var10 = false;

               for (int var9 = 0; var9 < var5; var9++) {
                  if (var4[var9] && var6.intersects((bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr)var0.get(var9), 2.0F)) {
                     var10 = true;
                     break;
                  }
               }

               var4[var5] = !var10;
            }
         }

         return var4;
      }
   }

   public record benumylyzzmtucdkghr(float left, float top, float right, float bottom) {
      public boolean intersects(bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var1, float var2) {
         return this.left < var1.right + var2 && this.right + var2 > var1.left && this.top < var1.bottom + var2 && this.bottom + var2 > var1.top;
      }

      public boolean contains(float var1, float var2, float var3) {
         return var1 >= this.left - var3 && var1 <= this.right + var3 && var2 >= this.top - var3 && var2 <= this.bottom + var3;
      }
   }

   public record bfxqezogxjgsojjjzvw(int width, int lines) {
      public int bottom() {
         return 2 + this.lines * 11;
      }
   }

   public record bkctflqpmnptkckehdv(float x, float y, boolean edge, float direction) {
   }

   public record bvvjsfohvxmiundfxqx(float x, float y) {
   }
}
