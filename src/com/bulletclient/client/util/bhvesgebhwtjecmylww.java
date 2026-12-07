package com.bulletclient.client.util;

import java.util.Collections;
import java.util.LinkedHashSet;

public final class bhvesgebhwtjecmylww {
   private bhvesgebhwtjecmylww() {
   }

   public static boolean bceshbgawqaxmizvrdy(String var0) {
      return "Block Hit".equals(var0) || "Bonk".equals(var0) || "Rotate 360".equals(var0) || "From Me".equals(var0);
   }

   public static String[] bcrjzecsrhrdfmjliwi(boolean var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      if (var0) {
         var1.add("Inherit");
      }

      var1.add("Block Hit");
      var1.add("Bonk");
      var1.add("Rotate 360");
      var1.add("From Me");
      Collections.addAll(var1, bxlyeezbsydcuukqdck.burjkqbbxldtwgcjfcg());
      return (String[])var1.toArray(String[]::new);
   }

   public static bhvesgebhwtjecmylww.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(String var0, double var1, double var3) {
      return bkctflqpmnptkckehdv(var0, var1, var3, true);
   }

   private static bhvesgebhwtjecmylww.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(String var0, double var1, double var3, boolean var5) {
      double var6 = Double.isFinite(var1) ? Math.clamp(var1, 0.0, 1.0) : 0.0;
      boolean var12 = true;
      double var8;
      bhvesgebhwtjecmylww.bkctflqpmnptkckehdv var10;
      bhvesgebhwtjecmylww.bkctflqpmnptkckehdv var11;
      switch (var0) {
         case "Bonk":
            var10 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, -0.4, -0.65000004, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
            var11 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, -0.4, -0.65000004, 0.0, 0.0, 0.0, -45.0, 0.0, 0.0);
            var8 = var5 ? bvgzgwrclrwtmyyzdmz(var6, 0.40131578, 0.46456695, 0.0, 1.24409449) : var6;
            break;
         case "Rotate 360":
            var10 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, -0.4, -0.65000004, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
            var11 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, -0.4, -0.65000004, 0.0, 0.0, 0.0, -360.0, 0.0, 0.0);
            var8 = var5 ? bvgzgwrclrwtmyyzdmz(var6, 0.43421054, 0.38582677, 0.04605263, 1.26771653) : var6;
            var12 = false;
            break;
         case "From Me":
            var10 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, 0.0, -1.1, 0.2, 0.0, -0.1, -135.0, 45.0, 60.0);
            var11 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, 0.0, -1.1, 0.2, 0.0, -0.3, -180.0, 45.0, 60.0);
            var8 = var5 ? bvgzgwrclrwtmyyzdmz(var6, 0.42105263, 0.12598425, 0.3881579, 1.4566929) : var6;
            break;
         default:
            var10 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, -0.05, -0.7, 1.0500001, -0.7, -1.1, -120.0, -135.0, -60.0);
            var11 = new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(0.0, -0.05, -0.7, 1.0500001, -0.7, -1.1, -120.0, -180.0, -60.0);
            var8 = var5 ? bvgzgwrclrwtmyyzdmz(var6, 0.5, 0.0, 0.5, 1.0) : var6;
      }

      if (var12) {
         var8 = Math.sin(Math.sqrt(Math.max(0.0, var8)) * Math.PI);
      }

      double var13 = var3 < 0.0 ? -1.0 : 1.0;
      return new bhvesgebhwtjecmylww.bkctflqpmnptkckehdv(
         btaomodwytqnozbssan(var10.ax, var11.ax, var8) * var13,
         btaomodwytqnozbssan(var10.ay, var11.ay, var8),
         btaomodwytqnozbssan(var10.az, var11.az, var8),
         btaomodwytqnozbssan(var10.x, var11.x, var8) * var13,
         btaomodwytqnozbssan(var10.y, var11.y, var8),
         btaomodwytqnozbssan(var10.z, var11.z, var8),
         btaomodwytqnozbssan(var10.rx, var11.rx, var8),
         btaomodwytqnozbssan(var10.ry, var11.ry, var8) * var13,
         btaomodwytqnozbssan(var10.rz, var11.rz, var8) * var13
      );
   }

   public static byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv benumylyzzmtucdkghr(
      String var0, double var1, double var3, bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv var5
   ) {
      double var6 = var5.reverse() ? 1.0 - var1 : var1;
      boolean var8 = "Style Default".equals(var5.easing());
      if (!var8) {
         var6 = byjelzpbojcrbjcccwc.bfxqezogxjgsojjjzvw(var5.easing(), var6);
      }

      bhvesgebhwtjecmylww.bkctflqpmnptkckehdv var9 = bkctflqpmnptkckehdv(var0, var6, var3, var8);
      double var10 = var5.strength();
      double var12 = var9.rx * var5.rotation() * var10 + var5.pitch();
      double var14 = var9.ry * var5.rotation() * var10 + var5.yaw() * var3;
      double var16 = var9.rz * var5.rotation() * var10 + var5.roll() * var3;
      double var18 = Math.cos(Math.toRadians(var12));
      double var20 = Math.sin(Math.toRadians(var12));
      double var22 = Math.cos(Math.toRadians(var14));
      double var24 = Math.sin(Math.toRadians(var14));
      double var26 = Math.cos(Math.toRadians(var16));
      double var28 = Math.sin(Math.toRadians(var16));
      double var30 = var26 * var9.ax - var28 * var9.ay;
      double var32 = var28 * var9.ax + var26 * var9.ay;
      double var34 = var22 * var30 + var24 * var9.az;
      double var36 = -var24 * var30 + var22 * var9.az;
      double var38 = var18 * var32 - var20 * var36;
      double var40 = var20 * var32 + var18 * var36;
      double var42 = var5.pulse() * Math.sin(Math.PI * Math.clamp(var1, 0.0, 1.0));
      return new byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv(
         var9.ax + var9.x * var5.travel() * var10 - var34 + var5.x() * var3,
         var9.ay + var9.y * var5.travel() * var10 - var38 + var5.y(),
         var9.az + var9.z * var5.travel() * var10 - var40 + var5.z(),
         var12,
         var14,
         var16,
         Math.clamp(var5.size() * (1.0 + var42), 0.1, 4.0)
      );
   }

   public static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4, double var6, double var8) {
      if (var0 <= 0.0) {
         return 0.0;
      } else if (var0 >= 1.0) {
         return 1.0;
      } else {
         double var10 = 0.0;
         double var12 = 1.0;
         double var14 = var0;

         for (int var16 = 0; var16 < 32; var16++) {
            var14 = (var10 + var12) * 0.5;
            if (bhchzcpptyvoksmewkr(var14, var2, var6) < var0) {
               var10 = var14;
            } else {
               var12 = var14;
            }
         }

         return bhchzcpptyvoksmewkr(var14, var4, var8);
      }
   }

   private static double bhchzcpptyvoksmewkr(double var0, double var2, double var4) {
      double var6 = 1.0 - var0;
      return 3.0 * var6 * var6 * var0 * var2 + 3.0 * var6 * var0 * var0 * var4 + var0 * var0 * var0;
   }

   private static double btaomodwytqnozbssan(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public record bkctflqpmnptkckehdv(double ax, double ay, double az, double x, double y, double z, double rx, double ry, double rz) {
   }
}
