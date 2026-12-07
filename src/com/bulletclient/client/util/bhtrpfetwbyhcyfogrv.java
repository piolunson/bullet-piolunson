package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bhtrpfetwbyhcyfogrv {
   public static final double bccoligxlrrjuejhsjw = 3.15;
   private static final double bdzkmsanazpsmzwdche = 0.054266625;
   private static final bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw brwapivbbzrsksicnyp = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0);

   private bhtrpfetwbyhcyfogrv() {
   }

   public static bhtrpfetwbyhcyfogrv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var1
   ) {
      return var0 != null && var1 != null && benumylyzzmtucdkghr(var0) && benumylyzzmtucdkghr(var1.min()) && benumylyzzmtucdkghr(var1.max())
         ? bkctflqpmnptkckehdv(var0, var1.center())
         : null;
   }

   public static bhtrpfetwbyhcyfogrv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1
   ) {
      if (var0 != null && var1 != null && benumylyzzmtucdkghr(var0) && benumylyzzmtucdkghr(var1)) {
         double var2 = 0.01;
         double var4 = 8.0;
         if (benumylyzzmtucdkghr(var0, var1, var4).length() > 3.15) {
            return null;
         } else {
            for (int var6 = 0; var6 < 48; var6++) {
               double var7 = (var2 + var4) * 0.5;
               if (benumylyzzmtucdkghr(var0, var1, var7).length() > 3.15) {
                  var2 = var7;
               } else {
                  var4 = var7;
               }
            }

            double var9 = (var2 + var4) * 0.5;
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var8 = benumylyzzmtucdkghr(var0, var1, var9);
            return new bhtrpfetwbyhcyfogrv.bkctflqpmnptkckehdv(
               (float)Math.toDegrees(Math.atan2(-var8.x(), var8.z())), (float)(-Math.toDegrees(Math.atan2(var8.y(), Math.hypot(var8.x(), var8.z())))), var9
            );
         }
      } else {
         return null;
      }
   }

   public static List<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw> benumylyzzmtucdkghr(bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0.center());
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2 = var0.max().subtract(var0.min());

      for (double var6 : new double[]{0.25, 0.5, 0.75}) {
         for (double var11 : new double[]{0.25, 0.5, 0.75}) {
            for (double var16 : new double[]{0.38, 0.5, 0.62}) {
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var18 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
                  var0.min().x() + var6 * var2.x(), var0.min().y() + var16 * var2.y(), var0.min().z() + var11 * var2.z()
               );
               if (!var18.equals(var0.center())) {
                  var1.add(var18);
               }
            }
         }
      }

      return List.copyOf(var1);
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bqvdvpmbaqjnapcphxm(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      return new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
         -Math.sin(var2) * Math.cos(var4) * 3.15, -Math.sin(var4) * 3.15, Math.cos(var2) * Math.cos(var4) * 3.15
      );
   }

   public static double bebkbgiicfwcoxzhjvh(double var0) {
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
         brwapivbbzrsksicnyp, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(1.0, 0.0, 0.0), var0
      );
      return var2.x() * 0.054266625 + 0.015;
   }

   public static boolean bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0,
      float var1,
      float var2,
      double var3,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var5,
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var6
   ) {
      if (var0 != null
         && benumylyzzmtucdkghr(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Double.isFinite(var3)
         && !(var3 <= 0.0)
         && !(var3 > 2.0)
         && var5 != null
         && var6 != null) {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var7 = bqvdvpmbaqjnapcphxm(var1, var2);
         double var8 = bebkbgiicfwcoxzhjvh(var3);
         if (!bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var7, var3), var6, var8)) {
            return false;
         } else {
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var10 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var8, var8, var8);
            bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var11 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var6.min().subtract(var10), var6.max().add(var10));
            double var12 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var7, var11, 2);
            bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var14 = new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
               var5.min().subtract(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.2499, 0.4999, 0.2499)),
               var5.max().add(new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.2499, -1.0E-4, 0.2499))
            );

            for (double var15 = 0.0; var15 < var12 - 1.0E-5; var15 += 0.01) {
               if (bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var7, var15), var14, bebkbgiicfwcoxzhjvh(var15))) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, int var1, boolean var2, boolean var3, boolean var4) {
      return var0 && var1 == 1 && var2 && !var3 && !var4;
   }

   public static boolean bftfkmpvfddwgqekpzz(int var0) {
      return var0 >= 1 && var0 <= 511 && (var0 & 1) == 1;
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, int var1, boolean var2) {
      return var0 && var2 && bftfkmpvfddwgqekpzz(var1);
   }

   public static float bsxubcxqdnuuobulofm(int var0, int var1, float var2) {
      if (!bftfkmpvfddwgqekpzz(var1) || var0 < 0 || var0 >= var1 || !Float.isFinite(var2)) {
         return Float.NaN;
      } else if (var1 == 1) {
         return 0.0F;
      } else {
         float var3 = 2.0F * var2 / (var1 - 1);
         return (var0 % 2 == 0 ? 1.0F : -1.0F) * ((var0 + 1) / 2) * var3;
      }
   }

   public static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, float var2
   ) {
      if (var0 != null && var1 != null && benumylyzzmtucdkghr(var0) && benumylyzzmtucdkghr(var1) && Float.isFinite(var2)) {
         double var3 = var2 * (float) (Math.PI / 180.0);
         double var5 = Math.sin(var3);
         double var7 = Math.cos(var3);
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var9 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
            var1.y() * var0.z() - var1.z() * var0.y(), var1.z() * var0.x() - var1.x() * var0.z(), var1.x() * var0.y() - var1.y() * var0.x()
         );
         double var10 = var1.x() * var0.x() + var1.y() * var0.y() + var1.z() * var0.z();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var12 = var0.scale(var7).add(var9.scale(var5)).add(var1.scale(var10 * (1.0 - var7)));
         double var13 = var12.length();
         return Double.isFinite(var13) && var13 > 1.0E-8 ? var12.scale(3.15 / var13) : null;
      } else {
         return null;
      }
   }

   public static boolean bekojfbgwtaepmklxhk(double var0, double var2) {
      if (!Double.isFinite(var0) || var0 <= 0.0 || var0 > 2.0 || Double.isNaN(var2) || var2 < 0.0) {
         return false;
      } else if (var2 == Double.POSITIVE_INFINITY) {
         return true;
      } else if (!Double.isFinite(var2)) {
         return false;
      } else {
         double var4 = Math.ceil(var0 + 1.0E-7);
         double var6 = Math.max(1.0, Math.ceil(Math.max(0.0, var2 - 1.0E-7)));
         return var6 >= var4;
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, float var1, float var2, double var3, bhtrpfetwbyhcyfogrv.benumylyzzmtucdkghr var5
   ) {
      return var5 == null ? false : bkctflqpmnptkckehdv(var0, var1, var2, var3, (var1x, var2x, var3x) -> {
         double var5x = bebkbgiicfwcoxzhjvh(var3x);
         double var7 = 0.25 + var5x;
         int var9 = (int)Math.floor(Math.min(var1x.x(), var2x.x()) - var7);
         int var10 = (int)Math.floor(Math.min(var1x.y(), var2x.y()) - var5x);
         int var11 = (int)Math.floor(Math.min(var1x.z(), var2x.z()) - var7);
         int var12 = (int)Math.floor(Math.max(var1x.x(), var2x.x()) + var7);
         int var13 = (int)Math.floor(Math.max(var1x.y(), var2x.y()) + 0.5 + var5x);
         int var14 = (int)Math.floor(Math.max(var1x.z(), var2x.z()) + var7);

         for (int var15 = var9; var15 <= var12; var15++) {
            for (int var16 = var10; var16 <= var13; var16++) {
               for (int var17 = var11; var17 <= var14; var17++) {
                  if (!var5.btaykxshdwqketntxcm(var15, var16, var17)) {
                     return false;
                  }
               }
            }
         }

         return true;
      });
   }

   public static boolean bkctflqpmnptkckehdv(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, float var1, float var2, double var3, bhtrpfetwbyhcyfogrv.bfxqezogxjgsojjjzvw var5
   ) {
      if (var0 != null
         && benumylyzzmtucdkghr(var0)
         && Float.isFinite(var1)
         && Float.isFinite(var2)
         && Double.isFinite(var3)
         && !(var3 <= 0.0)
         && !(var3 > 8.0)
         && var5 != null) {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var6 = bqvdvpmbaqjnapcphxm(var1, var2);
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var7 = var0;

         for (int var8 = 0; var8 < Math.ceil(var3); var8++) {
            double var9 = Math.min(var8 + 1, var3);

            for (int var11 = 1; var11 <= 16; var11++) {
               double var12 = var8 + (var9 - var8) * var11 / 16.0;
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var14 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(var0, var6, var12);
               if (!var5.test(var7, var14, var12)) {
                  return false;
               }

               var7 = var14;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var1, double var2) {
      return benumylyzzmtucdkghr(var0)
         && var2 >= 0.0
         && var0.x() - var2 >= var1.min().x()
         && var0.y() - var2 >= var1.min().y()
         && var0.z() - var2 >= var1.min().z()
         && var0.x() + var2 <= var1.max().x()
         && var0.y() + var2 <= var1.max().y()
         && var0.z() + var2 <= var1.max().z();
   }

   private static bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, double var2
   ) {
      bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(brwapivbbzrsksicnyp, brwapivbbzrsksicnyp, var2);
      double var5 = bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(brwapivbbzrsksicnyp, new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(1.0, 0.0, 0.0), var2).x();
      return var1.subtract(var0).subtract(var4).scale(1.0 / var5);
   }

   private static boolean benumylyzzmtucdkghr(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var0) {
      return Double.isFinite(var0.x()) && Double.isFinite(var0.y()) && Double.isFinite(var0.z());
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr {
      boolean btaykxshdwqketntxcm(int var1, int var2, int var3);
   }

   @FunctionalInterface
   public interface bfxqezogxjgsojjjzvw {
      boolean test(bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var1, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2, double var3);
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch, double centerTick) {
   }
}
