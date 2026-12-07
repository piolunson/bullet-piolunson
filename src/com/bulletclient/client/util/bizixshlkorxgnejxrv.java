package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bizixshlkorxgnejxrv {
   public static final int bfyyiahujsvcmzzmzbh = 16;
   public static final int bvizdadloxpantolhag = 64;
   public static final int baoupbvqjqmclimsrlq = 256;
   public static final int blbqwdfwnpoyvhpowba = 48;
   private static final double bjymyrjksfnejacgtuc = Math.PI * 2;

   private bizixshlkorxgnejxrv() {
   }

   public static double bgwhwihbukxgcmfkmlw(double var0, double var2, double var4, double var6) {
      double var8 = Double.isFinite(var0) ? var0 : var6;
      return Math.max(var2, Math.min(var4, var8));
   }

   public static double benumylyzzmtucdkghr(long var0, long var2, double var4) {
      if (!Double.isFinite(var4) || var4 <= 0.0) {
         return 1.0;
      } else if (var0 <= var2) {
         return 0.0;
      } else {
         long var6 = var0 - var2;
         return var6 < 0L ? 1.0 : bgwhwihbukxgcmfkmlw(var6 / var4, 0.0, 1.0, 1.0);
      }
   }

   public static double bwhkeubfxxvlrrnioru(double var0) {
      double var2 = bgwhwihbukxgcmfkmlw(var0, 0.0, 1.0, 0.0);
      return 1.0 - Math.pow(1.0 - var2, 3.0);
   }

   public static double bvvjsfohvxmiundfxqx(String var0, double var1) {
      double var3 = bgwhwihbukxgcmfkmlw(var1, 0.0, 1.0, 1.0);

      return switch (var0) {
         case "Ease Out" -> 1.0 - bwhkeubfxxvlrrnioru(var3);
         case "Smooth" -> 1.0 - var3 * var3 * (3.0 - 2.0 * var3);
         case "Late" -> Math.min(1.0, (1.0 - var3) / 0.35);
         default -> 1.0 - var3;
      };
   }

   public static double bsxubcxqdnuuobulofm(String var0, double var1) {
      double var3 = bgwhwihbukxgcmfkmlw(var1, 0.0, 1.0, 0.0);

      return switch (var0) {
         case "Contract" -> 1.0 - 0.75 * bwhkeubfxxvlrrnioru(var3);
         case "Pulse" -> 0.55 + 0.45 * Math.sin(Math.PI * var3);
         case "Static" -> 1.0;
         default -> 0.25 + 0.75 * bwhkeubfxxvlrrnioru(var3);
      };
   }

   public static int bxxahpbipmllcftmlok(int var0, int var1, int var2) {
      int var3 = Math.max(0, Math.max(0, Math.min(256, var1)) - Math.max(0, var2));
      return Math.min(Math.max(0, Math.min(48, var0)), var3);
   }

   public static int bvgzgwrclrwtmyyzdmz(int var0, double var1) {
      int var3 = (int)Math.round(bgwhwihbukxgcmfkmlw(var1, 0.0, 1.0, 0.0) * 255.0);
      return var3 << 24 | var0 & 16777215;
   }

   public static int bkctflqpmnptkckehdv(
      String var0, int var1, int var2, double var3, double var5, int var7, double var8, double var10, double var12, double var14
   ) {
      double var16 = bgwhwihbukxgcmfkmlw(var3, 0.0, 60.0, 0.0);
      double var18 = bgwhwihbukxgcmfkmlw(var8, 0.05, 8.0, 0.5);
      double var20 = bgwhwihbukxgcmfkmlw(var10, 0.0, 1.0, 1.0);
      double var22 = bgwhwihbukxgcmfkmlw(var14, 0.0, 1.0, 0.0);

      return switch (var0) {
         case "Gradient" -> blend(var1, var2, 0.5 - 0.5 * Math.cos((var16 * var18 + var22) * (Math.PI * 2)));
         case "Rainbow" -> bimobfjadcpavqmkrgb(var16 * var18 + var22, var20, 1.0);
         case "Health" -> bimobfjadcpavqmkrgb(bgwhwihbukxgcmfkmlw(var5, 0.0, 1.0, 1.0) / 3.0, var20, 1.0);
         case "Combo" -> bimobfjadcpavqmkrgb(
            bvpngsizhknutdzafhd(var1) + Math.min(64, Math.max(0, var7)) * bgwhwihbukxgcmfkmlw(var12, 0.0, 120.0, 18.0) / 360.0 + var22 * 0.12, var20, 1.0
         );
         default -> 0xFF000000 | var1 & 16777215;
      };
   }

   private static int blend(int var0, int var1, double var2) {
      double var4 = bgwhwihbukxgcmfkmlw(var2, 0.0, 1.0, 0.0);
      int var6 = (int)Math.round((var0 >> 16 & 0xFF) * (1.0 - var4) + (var1 >> 16 & 0xFF) * var4);
      int var7 = (int)Math.round((var0 >> 8 & 0xFF) * (1.0 - var4) + (var1 >> 8 & 0xFF) * var4);
      int var8 = (int)Math.round((var0 & 0xFF) * (1.0 - var4) + (var1 & 0xFF) * var4);
      return 0xFF000000 | var6 << 16 | var7 << 8 | var8;
   }

   private static double bvpngsizhknutdzafhd(int var0) {
      double var1 = (var0 >> 16 & 0xFF) / 255.0;
      double var3 = (var0 >> 8 & 0xFF) / 255.0;
      double var5 = (var0 & 0xFF) / 255.0;
      double var7 = Math.max(var1, Math.max(var3, var5));
      double var9 = Math.min(var1, Math.min(var3, var5));
      double var11 = var7 - var9;
      if (var11 == 0.0) {
         return 0.0;
      } else {
         double var13 = var7 == var1 ? (var3 - var5) / var11 : (var7 == var3 ? (var5 - var1) / var11 + 2.0 : (var1 - var3) / var11 + 4.0);
         return var13 / 6.0;
      }
   }

   private static int bimobfjadcpavqmkrgb(double var0, double var2, double var4) {
      double var6 = var0 - Math.floor(var0);
      double var8 = var4 * var2;
      double var10 = var8 * (1.0 - Math.abs(var6 * 6.0 % 2.0 - 1.0));
      double var12 = var4 - var8;
      double var14;
      double var16;
      double var18;
      switch ((int)(var6 * 6.0)) {
         case 0:
            var14 = var8;
            var16 = var10;
            var18 = 0.0;
            break;
         case 1:
            var14 = var10;
            var16 = var8;
            var18 = 0.0;
            break;
         case 2:
            var14 = 0.0;
            var16 = var8;
            var18 = var10;
            break;
         case 3:
            var14 = 0.0;
            var16 = var10;
            var18 = var8;
            break;
         case 4:
            var14 = var10;
            var16 = 0.0;
            var18 = var8;
            break;
         default:
            var14 = var8;
            var16 = 0.0;
            var18 = var10;
      }

      return 0xFF000000
         | (int)Math.round((var14 + var12) * 255.0) << 16
         | (int)Math.round((var16 + var12) * 255.0) << 8
         | (int)Math.round((var18 + var12) * 255.0);
   }

   public static List<List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr>> bhxqotgssmnhsolyerz(String var0, int var1) {
      int var2 = Math.max(8, Math.min(64, var1));

      return switch (var0) {
         case "Double Ring" -> List.of(bvvjsfohvxmiundfxqx(var2, 1.0, 0.0), bvvjsfohvxmiundfxqx(var2, 0.65, 0.2));
         case "Sphere" -> {
            List var19 = bvvjsfohvxmiundfxqx(var2, 1.0, 0.0);
            ArrayList var24 = new ArrayList(var2 + 1);
            ArrayList var29 = new ArrayList(var2 + 1);

            for (bizixshlkorxgnejxrv.benumylyzzmtucdkghr var34 : var19) {
               var24.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var34.x(), var34.z(), 0.0));
               var29.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.0, var34.x(), var34.z()));
            }

            yield List.of(var19, List.copyOf(var24), List.copyOf(var29));
         }
         case "Star" -> List.of(bssjifcbliuubueddkh(10, 0.42));
         case "Hexagon" -> List.of(bssjifcbliuubueddkh(6, 1.0));
         case "Diamond" -> List.of(bssjifcbliuubueddkh(4, 1.0));
         case "Heart" -> {
            ArrayList var18 = new ArrayList(var2 + 1);

            for (int var23 = 0; var23 <= var2; var23++) {
               double var28 = (Math.PI * 2) * var23 / var2;
               double var33 = Math.pow(Math.sin(var28), 3.0);
               double var36 = -(13.0 * Math.cos(var28) - 5.0 * Math.cos(2.0 * var28) - 2.0 * Math.cos(3.0 * var28) - Math.cos(4.0 * var28)) / 16.0;
               var18.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var33, 0.0, var36));
            }

            yield List.of(List.copyOf(var18));
         }
         case "Flower" -> {
            ArrayList var17 = new ArrayList(var2 + 1);

            for (int var22 = 0; var22 <= var2; var22++) {
               double var27 = (Math.PI * 2) * var22 / var2;
               double var32 = 0.72 + 0.28 * Math.cos(var27 * 6.0);
               var17.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(Math.cos(var27) * var32, 0.0, Math.sin(var27) * var32));
            }

            yield List.of(List.copyOf(var17));
         }
         case "Crown" -> List.of(
            List.of(
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, 0.0, 0.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-0.8, 0.0, -0.8),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-0.4, 0.0, -0.35),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.0, 0.0, -1.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.4, 0.0, -0.35),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.8, 0.0, -0.8),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(1.0, 0.0, 0.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-1.0, 0.0, 0.0)
            )
         );
         case "Lightning" -> List.of(
            List.of(
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.45, 0.0, -1.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-0.55, 0.0, 0.12),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.12, 0.0, 0.12),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-0.4, 0.0, 1.0),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.6, 0.0, -0.12),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-0.05, 0.0, -0.12),
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.45, 0.0, -1.0)
            )
         );
         case "Spiral" -> {
            ArrayList var16 = new ArrayList(var2 + 1);

            for (int var21 = 0; var21 <= var2; var21++) {
               double var26 = (double)var21 / var2;
               double var31 = var26 * (Math.PI * 2) * 2.0;
               double var35 = 0.1 + 0.9 * var26;
               var16.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(Math.cos(var31) * var35, (var26 - 0.5) * 0.8, Math.sin(var31) * var35));
            }

            yield List.of(List.copyOf(var16));
         }
         case "Slash" -> {
            ArrayList var15 = new ArrayList(var2 + 1);

            for (int var20 = 0; var20 <= var2; var20++) {
               double var25 = (double)var20 / var2;
               var15.add(
                  new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(var25 * 2.0 - 1.0, Math.sin((var25 - 0.5) * Math.PI) * 0.65, Math.sin(var25 * Math.PI) * 0.2)
               );
            }

            yield List.of(List.copyOf(var15));
         }
         case "Wings" -> {
            int var5 = Math.max(8, var2 / 2);
            ArrayList var6 = new ArrayList(var5 + 1);
            ArrayList var7 = new ArrayList(var5 + 1);

            for (int var8 = 0; var8 <= var5; var8++) {
               double var9 = (double)var8 / var5;
               double var11 = Math.sin(var9 * Math.PI) * 0.6;
               double var13 = var9 * 0.6;
               var6.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(-0.1 - var9, var11, var13));
               var7.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(0.1 + var9, var11, var13));
            }

            yield List.of(List.copyOf(var6), List.copyOf(var7));
         }
         default -> List.of(bvvjsfohvxmiundfxqx(var2, 1.0, 0.0));
      };
   }

   private static List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> bvvjsfohvxmiundfxqx(int var0, double var1, double var3) {
      ArrayList var5 = new ArrayList(var0 + 1);

      for (int var6 = 0; var6 < var0; var6++) {
         double var7 = (Math.PI * 2) * var6 / var0;
         var5.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(Math.cos(var7) * var1, var3, Math.sin(var7) * var1));
      }

      var5.add((bizixshlkorxgnejxrv.benumylyzzmtucdkghr)var5.get(0));
      return List.copyOf(var5);
   }

   private static List<bizixshlkorxgnejxrv.benumylyzzmtucdkghr> bssjifcbliuubueddkh(int var0, double var1) {
      ArrayList var3 = new ArrayList(var0 + 1);

      for (int var4 = 0; var4 < var0; var4++) {
         double var5 = (Math.PI * 2) * var4 / var0;
         double var7 = (var4 & 1) == 1 ? var1 : 1.0;
         var3.add(new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(Math.cos(var5) * var7, 0.0, Math.sin(var5) * var7));
      }

      var3.add((bizixshlkorxgnejxrv.benumylyzzmtucdkghr)var3.get(0));
      return List.copyOf(var3);
   }

   public static List<bizixshlkorxgnejxrv.bkctflqpmnptkckehdv> benumylyzzmtucdkghr(int var0, long var1, double var3) {
      int var5 = Math.max(0, Math.min(48, var0));
      double var6 = Math.cos(Math.toRadians(bgwhwihbukxgcmfkmlw(var3, 15.0, 360.0, 240.0) / 2.0));
      ArrayList var8 = new ArrayList(var5);
      double var9 = bfagnvyzusedcvvwpho(var1);

      for (int var11 = 0; var11 < var5; var11++) {
         double var12 = 1.0 - (var11 + 0.5) / var5 * (1.0 - var6);
         double var14 = Math.sqrt(Math.max(0.0, 1.0 - var12 * var12));
         double var16 = var11 * 2.399963229728653 + var9 * (Math.PI * 2);
         double var18 = bfagnvyzusedcvvwpho(var1 + 31L * (var11 + 1));
         double var20 = bfagnvyzusedcvvwpho(var1 + 97L * (var11 + 1)) * 2.0 - 1.0;
         var8.add(
            new bizixshlkorxgnejxrv.bkctflqpmnptkckehdv(
               new bizixshlkorxgnejxrv.benumylyzzmtucdkghr(Math.cos(var16) * var14, var12, Math.sin(var16) * var14), var18, var20
            )
         );
      }

      return List.copyOf(var8);
   }

   private static double bfagnvyzusedcvvwpho(long var0) {
      long var2 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var2 = (var2 ^ var2 >>> 27) * -7723592293110705685L;
      var2 ^= var2 >>> 31;
      return (var2 >>> 11) * 1.110223E-16F;
   }

   public static double brdmrfeixepxqautxdi(double var0, double var2, double var4) {
      double var6 = bgwhwihbukxgcmfkmlw(var0, 0.0, 3.0, 0.0);
      double var8 = bgwhwihbukxgcmfkmlw(var2, 0.0, 6.0, 1.4);
      double var10 = bgwhwihbukxgcmfkmlw(var4, 0.0, 10.0, 1.0);
      return var10 < 1.0E-4 ? var8 * var6 : -Math.expm1(-var10 * var6) * var8 / var10;
   }

   public record benumylyzzmtucdkghr(double x, double y, double z) {
   }

   public record bkctflqpmnptkckehdv(bizixshlkorxgnejxrv.benumylyzzmtucdkghr direction, double colorPhase, double spin) {
   }
}
