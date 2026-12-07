package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class bdpykvmljmmlycimotc {
   public static final int bjasiojwqdbkkrqmalh = 40;
   public static final int bbjcqvtercuzikwngzt = 3;
   public static final int bbnzeywiexzkeqbflna = 512;
   public static final int bkzopnkxnvfbrnjdbip = 24;
   public static final double bwerxlqnaemexxesbsr = 0.45;
   public static final double bijepndgegdjwcuksye = 0.65;
   private static final int bqoqjuiymdkyiteqtix = 128;
   private static final double baqjtokkamxbogyrilg = 1.5;
   private static final double bhuvivfjwyylmfhqqnb = 0.99F;
   private static final double bamxkzkpozrsstokwqa = 0.03;
   private static final double bxnmsfqdxlhwxwavgtt = 0.02584125;

   private bdpykvmljmmlycimotc() {
   }

   public static double bhchzcpptyvoksmewkr(int var0, double var1) {
      return var0 >= 0 && var0 <= 4 && Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 500.0) ? var0 + var1 / 50.0 : Double.NaN;
   }

   public static bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm benumylyzzmtucdkghr(bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0) {
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var1 = new bdpykvmljmmlycimotc.bkctflqpmnptkckehdv();
      if (!bfxqezogxjgsojjjzvw(var0)) {
         return bkctflqpmnptkckehdv(null, var1, "Target forecast is unavailable");
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 1; var3 <= 40; var3++) {
            for (int var4 = 0; var4 < 3; var4++) {
               bkctflqpmnptkckehdv(var0, var3, var4, var2, var1);
            }
         }

         var2.sort(
            Comparator.comparingDouble(bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw::tick).thenComparingDouble(bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw::error)
         );
         ArrayList var12 = new ArrayList();
         ArrayList var13 = new ArrayList(24);

         for (bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var6 : var2) {
            if (var1.bhtjzdjpculzinlaerp >= 24) {
               break;
            }

            if (!var13.stream().anyMatch(var1x -> bkctflqpmnptkckehdv(var6, var1x) < 0.15)) {
               var13.add(var6);
               var1.bhtjzdjpculzinlaerp++;
               bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw var7 = bkctflqpmnptkckehdv(var0, var6);
               if (var7 != null) {
                  var12.add(new bdpykvmljmmlycimotc.benumylyzzmtucdkghr(var6, var7));
               }
            }
         }

         var12.sort(Comparator.comparingDouble(var0x -> var0x.hit.waistError).thenComparingDouble(var0x -> var0x.hit.tick));
         ArrayList var14 = new ArrayList(3);

         for (bdpykvmljmmlycimotc.benumylyzzmtucdkghr var17 : var12) {
            if (var14.size() >= 3) {
               break;
            }

            if (var14.stream().noneMatch(var1x -> bkctflqpmnptkckehdv(var17.seed, var1x) < 0.15)) {
               var14.add(var17.seed);
            }
         }

         ArrayList var16 = new ArrayList(3);

         for (bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var8 : var14) {
            var1.bmaqqjfanizzcocgvau++;
            bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw var9 = bkctflqpmnptkckehdv(
               var0, var8.yaw, var8.pitch, new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0), var1
            );
            if (var9 != null) {
               var16.add(new bdpykvmljmmlycimotc.benumylyzzmtucdkghr(var8, var9));
            }
         }

         if (var16.isEmpty()) {
            return bkctflqpmnptkckehdv(null, var1, "No clear waist-height pearl route");
         } else {
            var16.sort(Comparator.comparingDouble(var0x -> var0x.hit.waistError).thenComparingDouble(var0x -> var0x.hit.tick));
            int[] var19 = new int[var16.size()];
            Arrays.fill(var19, 1);

            for (int var20 = 0; var20 < 8 && var1.bcjpzeyxhnkxoufvuxl < 512; var20++) {
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var22 = bpvzbdghigryjwcqbms(var20);

               for (int var10 = 0; var10 < var16.size() && var1.bcjpzeyxhnkxoufvuxl < 512; var10++) {
                  bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var11 = ((bdpykvmljmmlycimotc.benumylyzzmtucdkghr)var16.get(var10)).seed;
                  if (bkctflqpmnptkckehdv(var0, var11.yaw, var11.pitch, var22, var1) != null) {
                     var19[var10]++;
                  }
               }
            }

            int var21 = 0;

            for (int var23 = 1; var23 < var16.size(); var23++) {
               if (var19[var23] > var19[var21]) {
                  var21 = var23;
               }
            }

            bdpykvmljmmlycimotc.benumylyzzmtucdkghr var24 = (bdpykvmljmmlycimotc.benumylyzzmtucdkghr)var16.get(var21);
            return bkctflqpmnptkckehdv(var0, var24.seed.yaw, var24.seed.pitch, var24.hit, var19[var21], var1);
         }
      }
   }

   public static bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0, float var1, float var2) {
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var3 = new bdpykvmljmmlycimotc.bkctflqpmnptkckehdv();
      if (bfxqezogxjgsojjjzvw(var0) && Float.isFinite(var1) && Float.isFinite(var2)) {
         var3.bmaqqjfanizzcocgvau = 1;
         bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw var4 = bkctflqpmnptkckehdv(var0, var1, var2, new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0), var3);
         return var4 == null
            ? bkctflqpmnptkckehdv(null, var3, "Sent angle no longer reaches the lower hitbox")
            : bkctflqpmnptkckehdv(var0, var1, var2, var4, var3);
      } else {
         return bkctflqpmnptkckehdv(null, var3, "Native launch pose is unavailable");
      }
   }

   private static bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0,
      float var1,
      float var2,
      bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw var3,
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var4
   ) {
      int var5 = 1;

      for (int var6 = 0; var6 < 8; var6++) {
         if (bkctflqpmnptkckehdv(var0, var1, var2, bpvzbdghigryjwcqbms(var6), var4) != null) {
            var5++;
         }
      }

      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var4);
   }

   private static bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0,
      float var1,
      float var2,
      bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw var3,
      int var4,
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var5
   ) {
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = var0.future.bzkstwxwvmfnbzwwxya(var3.tick);
      if (var6 != null && var6.finite()) {
         double var7 = bvgzgwrclrwtmyyzdmz(var0.confidence, 0.0, 1.0) * var4 / 9.0 / (1.0 + var6.length());
         btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw var9 = new btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw(var1, var2, var3.tick, var3.point, var3.path, var7, var4);
         return bkctflqpmnptkckehdv(var9, var5, "Calculated lower-hitbox collision");
      } else {
         return bkctflqpmnptkckehdv(null, var5, "Target uncertainty is unavailable");
      }
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bpvzbdghigryjwcqbms(int var0) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
         (var0 & 1) == 0 ? -0.02584125 : 0.02584125, (var0 & 2) == 0 ? -0.02584125 : 0.02584125, (var0 & 4) == 0 ? -0.02584125 : 0.02584125
      );
   }

   private static bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw var0, bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var1, String var2
   ) {
      return new bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm(var0, var1.statistics(), var2);
   }

   private static boolean bfxqezogxjgsojjjzvw(bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0) {
      return var0 != null
         && var0.origin != null
         && var0.origin.finite()
         && var0.inherited != null
         && var0.inherited.finite()
         && var0.future != null
         && var0.world != null
         && Double.isFinite(var0.confidence)
         && var0.confidence > 0.0;
   }

   private static bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0, double var1, double var3, int var5) {
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = bkctflqpmnptkckehdv(var0, var1, var5);
      return var6 != null && Double.isFinite(var3) ? bkctflqpmnptkckehdv(var6, var1, var3) : null;
   }

   private static bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, double var1, double var3) {
      float var5 = (float)Math.toDegrees(Math.atan2(-var0.x(), var0.z()));
      float var6 = (float)(-Math.toDegrees(Math.atan2(var0.y(), Math.hypot(var0.x(), var0.z()))));
      return new bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw(var5, var6, var3, var1);
   }

   private static void bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0,
      int var1,
      int var2,
      List<bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw> var3,
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var4
   ) {
      if (var4.samples++ < 128) {
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var5 = var0.future.bdyoawrbljahdmcyqqi(var1);
         if (bkctflqpmnptkckehdv(var5) && var0.future.btqrcmqinkfxbqptkfu(var1)) {
            double var6 = var1 - 1;
            double var8 = 0.99F * (1.0 - Math.pow(0.99F, var6)) / 0.00999999F;
            double var10 = -2.970002861025678 * (var6 - var8);
            double var12 = Math.pow(0.99F, var1);
            double var14 = -0.029700000286102295 * (1.0 - Math.pow(0.99F, var1)) / 0.00999999F;
            if (var2 == 2) {
               bkctflqpmnptkckehdv(var0, var5, var1, var8, var10, var12, var14, var3, var4);
            } else {
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var16 = bkctflqpmnptkckehdv(var0, var5, var1, var2)
                  .subtract(var0.origin)
                  .subtract(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var10, 0.0))
                  .subtract(var0.inherited.scale(var8));
               btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var17 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, -var14, 0.0)
                  .subtract(var0.inherited.scale(var12));
               double var18 = bfxqezogxjgsojjjzvw(var17, var17) - 2.25 * var12 * var12;
               double var20 = 2.0 * (bfxqezogxjgsojjjzvw(var16, var17) - 2.25 * var8 * var12);
               double var22 = bfxqezogxjgsojjjzvw(var16, var16) - 2.25 * var8 * var8;
               if (Math.abs(var18) < 1.0E-12) {
                  if (Math.abs(var20) > 1.0E-12) {
                     bkctflqpmnptkckehdv(var0, var1, var2, -var22 / var20, var3);
                  }
               } else {
                  double var24 = var20 * var20 - 4.0 * var18 * var22;
                  if (var24 >= 0.0 && Double.isFinite(var24)) {
                     double var26 = -0.5 * (var20 + Math.copySign(Math.sqrt(var24), var20));
                     if (var26 == 0.0) {
                        bkctflqpmnptkckehdv(var0, var1, var2, -var20 / (2.0 * var18), var3);
                     } else {
                        bkctflqpmnptkckehdv(var0, var1, var2, var26 / var18, var3);
                        bkctflqpmnptkckehdv(var0, var1, var2, var22 / var26, var3);
                     }
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0, int var1, int var2, double var3, List<bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw> var5
   ) {
      if (Double.isFinite(var3) && !(var3 < (var1 == 1 ? 0.05 : 1.0E-5)) && !(var3 > 1.0)) {
         bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var6 = bkctflqpmnptkckehdv(var0, var1 - 1 + var3, 0.0, var2);
         if (var6 != null) {
            var5.add(var6);
         }
      }
   }

   private static double bfxqezogxjgsojjjzvw(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1) {
      return var0.x() * var1.x() + var0.y() * var1.y() + var0.z() * var1.z();
   }

   private static void bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0,
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      List<bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw> var11,
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var12
   ) {
      double var13 = btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var2);
      double var15 = 0.01;
      double[] var17 = new double[]{var1.minX() - var13 + var15, var1.minY() - var13 + var15, var1.minZ() - var13 + var15};
      double[] var18 = new double[]{var1.maxX() + var13 - var15, var1.minY() + (var1.maxY() - var1.minY()) * 0.65 - var15, var1.maxZ() + var13 - var15};
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var19 = var0.origin
         .add(var0.inherited.scale(var3))
         .add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var5, 0.0));
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var20 = var0.inherited.scale(var7).add(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var9, 0.0));
      double[] var21 = new double[]{var19.x(), var19.y(), var19.z()};
      double[] var22 = new double[]{var20.x(), var20.y(), var20.z()};
      double var23 = var2 == 1 ? 0.05 : 1.0E-5;
      ArrayList var25 = new ArrayList();
      var25.add(var23);
      var25.add(1.0);

      for (int var26 = 0; var26 < 3; var26++) {
         if (!(Math.abs(var22[var26]) < 1.0E-12)) {
            for (double var30 : new double[]{var17[var26], var18[var26]}) {
               double var32 = (var30 - var21[var26]) / var22[var26];
               if (var32 > var23 && var32 < 1.0) {
                  var25.add(var32);
               }
            }
         }
      }

      var25.sort(Double::compare);

      for (int var46 = 1; var46 < var25.size(); var46++) {
         double var47 = (Double)var25.get(var46 - 1);
         double var48 = (Double)var25.get(var46);
         double var31 = (var47 + var48) * 0.5;
         if (!(var48 - var47 < 1.0E-12)) {
            var12.bezpdheuxmoqwlikoxo++;
            double var33 = -2.25 * var7 * var7;
            double var35 = -4.5 * var3 * var7;
            double var37 = -2.25 * var3 * var3;

            for (int var39 = 0; var39 < 3; var39++) {
               double var40 = var21[var39] + var22[var39] * var31;
               if (!(var40 >= var17[var39]) || !(var40 <= var18[var39])) {
                  double var42 = (var40 < var17[var39] ? var17[var39] : var18[var39]) - var21[var39];
                  double var44 = -var22[var39];
                  var33 += var44 * var44;
                  var35 += 2.0 * var42 * var44;
                  var37 += var42 * var42;
               }
            }

            if (Math.abs(var33) < 1.0E-12) {
               if (Math.abs(var35) > 1.0E-12) {
                  bkctflqpmnptkckehdv(var0, var2, -var37 / var35, var47, var48, var19, var20, var3, var7, var17, var18, var11);
               }
            } else {
               double var49 = var35 * var35 - 4.0 * var33 * var37;
               if (var49 >= 0.0 && Double.isFinite(var49)) {
                  double var41 = -0.5 * (var35 + Math.copySign(Math.sqrt(var49), var35));
                  if (var41 == 0.0) {
                     bkctflqpmnptkckehdv(var0, var2, -var35 / (2.0 * var33), var47, var48, var19, var20, var3, var7, var17, var18, var11);
                  } else {
                     bkctflqpmnptkckehdv(var0, var2, var41 / var33, var47, var48, var19, var20, var3, var7, var17, var18, var11);
                     bkctflqpmnptkckehdv(var0, var2, var37 / var41, var47, var48, var19, var20, var3, var7, var17, var18, var11);
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0,
      int var1,
      double var2,
      double var4,
      double var6,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var8,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var9,
      double var10,
      double var12,
      double[] var14,
      double[] var15,
      List<bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw> var16
   ) {
      if (Double.isFinite(var2) && !(var2 < var4 - 1.0E-10) && !(var2 > var6 + 1.0E-10)) {
         var2 = bvgzgwrclrwtmyyzdmz(var2, var4, var6);
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var17 = var8.add(var9.scale(var2));
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var18 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
            bvgzgwrclrwtmyyzdmz(var17.x(), var14[0], var15[0]),
            bvgzgwrclrwtmyyzdmz(var17.y(), var14[1], var15[1]),
            bvgzgwrclrwtmyyzdmz(var17.z(), var14[2], var15[2])
         );
         double var19 = var10 + var2 * var12;
         if (var19 > 0.0) {
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var21 = var18.subtract(var17).scale(1.0 / var19);
            if (var21.finite() && !(Math.abs(var21.length() - 1.5) > 1.0E-6)) {
               var16.add(bkctflqpmnptkckehdv(var21, var1 - 1 + var2, 0.0));
            }
         }
      }
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1, int var2, int var3
   ) {
      double var4 = (var1.minX() + var1.maxX()) * 0.5;
      double var6 = (var1.minZ() + var1.maxZ()) * 0.5;
      double var8 = btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var2);
      double var10 = var0.origin.x() <= var4 ? var1.maxX() + var8 - 0.01 : var1.minX() - var8 + 0.01;
      boolean var12 = var0.origin.z() <= var6;
      double var13 = var12 ? var1.maxZ() + var8 - 0.01 : var1.minZ() - var8 + 0.01;
      boolean var15 = var1.minY() - var0.origin.y() > 2.0 * Math.hypot(var4 - var0.origin.x(), var6 - var0.origin.z());
      if (var3 == 0 && var15) {
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var10, var1.minY() + Math.min(0.24, (var1.maxY() - var1.minY()) * 0.15), var13);
      } else if (var3 == 1) {
         double var26 = var0.origin.x() - var4;
         double var18 = var0.origin.z() - var6;
         double var20 = (var1.maxX() - var1.minX()) * 0.5 + var8 - 0.01;
         double var22 = (var1.maxZ() - var1.minZ()) * 0.5 + var8 - 0.01;
         double var24 = Math.min(
            Math.abs(var26) > 1.0E-9 ? var20 / Math.abs(var26) : Double.POSITIVE_INFINITY,
            Math.abs(var18) > 1.0E-9 ? var22 / Math.abs(var18) : Double.POSITIVE_INFINITY
         );
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
            Double.isFinite(var24) ? var4 + var26 * var24 : var4,
            var1.minY() + (var1.maxY() - var1.minY()) * 0.45,
            Double.isFinite(var24) ? var6 + var18 * var24 : var6
         );
      } else {
         double var16 = var1.maxY() - var1.minY();
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var4, var1.minY() + var16 * 0.45, var6);
      }
   }

   private static bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0, bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var1
   ) {
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2 = var0.origin;
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var3 = btpkmxecjrciiqegmmu.bdmvtagzavpyabgrtov(var1.yaw, var1.pitch).add(var0.inherited);

      for (int var4 = 1; var4 <= 40; var4++) {
         var3 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(var3, false);
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var5 = var2.add(var3);
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var6 = var0.future.bdyoawrbljahdmcyqqi(var4);
         if (!bkctflqpmnptkckehdv(var6)) {
            return null;
         }

         double var7 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(var2, var5, var6.inflate(btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var4)));
         if (var7 >= 0.0) {
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var9 = var2.add(var5.subtract(var2).scale(var7));
            double var10 = var9.y() - var6.minY();
            double var12 = var6.maxY() - var6.minY();
            if (var0.future.btqrcmqinkfxbqptkfu(var4) && !(var10 > var12 * 0.65)) {
               return new bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw(var4 - 1 + var7, var9, List.of(), Math.abs(var10 - var12 * 0.45));
            }

            return null;
         }

         var2 = var5;
      }

      return null;
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0, double var1, int var3) {
      double var4 = Math.ceil(var1);
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var6 = var0.future.bdyoawrbljahdmcyqqi(var4);
      if (bkctflqpmnptkckehdv(var6) && var0.future.btqrcmqinkfxbqptkfu(var4)) {
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var7 = bkctflqpmnptkckehdv(var0, var6, (int)var4, var3);
         int var8 = (int)Math.floor(var1);
         double var9 = var1 - var8;
         double var11 = 0.99F * (1.0 - Math.pow(0.99F, var8)) / 0.00999999F;
         double var13 = -2.970002861025678 * (var8 - var11);
         double var15 = Math.pow(0.99F, var8 + 1);
         var11 += var9 * var15;
         var13 -= var9 * 0.03 * 0.99F * (1.0 - var15) / 0.00999999F;
         return !(var11 > 0.0)
            ? null
            : var7.subtract(var0.origin).subtract(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var13, 0.0)).scale(1.0 / var11).subtract(var0.inherited);
      } else {
         return null;
      }
   }

   private static bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var0,
      float var1,
      float var2,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var3,
      bdpykvmljmmlycimotc.bkctflqpmnptkckehdv var4
   ) {
      var4.bauuplvmgfcxwtopcgf++;
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var5 = var0.origin;
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = btpkmxecjrciiqegmmu.bdmvtagzavpyabgrtov(var1, var2).add(var3).add(var0.inherited);
      boolean var7 = var0.world.bhxqotgssmnhsolyerz(0.0) == null;
      ArrayList var8 = new ArrayList(41);
      var8.add(var5);
      int var9 = 1;

      while (var9 <= 40) {
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var10 = var0.world.bhxqotgssmnhsolyerz(var9 - 1.0);
         if (!var7 && var10 != null && !benumylyzzmtucdkghr(bvvjsfohvxmiundfxqx(var5, var6), var10)) {
            var7 = true;
         }

         var6 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(var6, var0.world.benumylyzzmtucdkghr(var5));
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var11 = var5.add(var6);
         if (!var11.finite()) {
            return null;
         }

         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var12 = var0.future.bdyoawrbljahdmcyqqi(var9);
         if (!bkctflqpmnptkckehdv(var12)) {
            return null;
         }

         if (var4.bcjpzeyxhnkxoufvuxl >= 512) {
            return null;
         }

         var4.bcjpzeyxhnkxoufvuxl++;
         double var13 = var0.world.bkctflqpmnptkckehdv(var5, var11, var9);
         if (!Double.isFinite(var13)) {
            return null;
         }

         double var15 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(var5, var11, var12.inflate(btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var9)));
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var17 = var7 ? var0.world.bhxqotgssmnhsolyerz(var9) : null;
         double var18 = var17 == null
            ? -1.0
            : btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(var5, var11, var17.inflate(btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var9)));
         if (!(var18 >= 0.0) || !(var15 < 0.0) && !(var18 <= var15)) {
            if (!(var15 >= 0.0) || !var0.future.btqrcmqinkfxbqptkfu(var9) || !(var13 < 0.0) && !(var15 < var13 - 1.0E-7)) {
               if (var13 >= 0.0) {
                  return null;
               }

               var5 = var11;
               var8.add(var11);
               var9++;
               continue;
            }

            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var20 = var5.add(var11.subtract(var5).scale(var15));
            double var21 = var20.y() - var12.minY();
            double var23 = var12.maxY() - var12.minY();
            if (var21 > var23 * 0.65) {
               return null;
            }

            var8.add(var20);
            return new bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw(var9 - 1 + var15, var20, List.copyOf(var8), Math.abs(var21 - var23 * 0.45));
         }

         return null;
      }

      return null;
   }

   private static boolean bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0) {
      return var0 != null
         && Double.isFinite(var0.minX())
         && Double.isFinite(var0.minY())
         && Double.isFinite(var0.minZ())
         && Double.isFinite(var0.maxX())
         && Double.isFinite(var0.maxY())
         && Double.isFinite(var0.maxZ())
         && var0.maxX() > var0.minX()
         && var0.maxY() > var0.minY()
         && var0.maxZ() > var0.minZ();
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bvvjsfohvxmiundfxqx(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
            var0.x() - 0.125 + Math.min(0.0, var1.x()),
            var0.y() + Math.min(0.0, var1.y()),
            var0.z() - 0.125 + Math.min(0.0, var1.z()),
            var0.x() + 0.125 + Math.max(0.0, var1.x()),
            var0.y() + 0.25 + Math.max(0.0, var1.y()),
            var0.z() + 0.125 + Math.max(0.0, var1.z())
         )
         .inflate(1.0);
   }

   private static boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1) {
      return var0.maxX() > var1.minX()
         && var0.minX() < var1.maxX()
         && var0.maxY() > var1.minY()
         && var0.minY() < var1.maxY()
         && var0.maxZ() > var1.minZ()
         && var0.minZ() < var1.maxZ();
   }

   private static double bkctflqpmnptkckehdv(bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var0, bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw var1) {
      double var2 = (var0.yaw - var1.yaw) % 360.0F;
      if (var2 > 180.0) {
         var2 -= 360.0;
      }

      if (var2 < -180.0) {
         var2 += 360.0;
      }

      return Math.hypot(var2, var0.pitch - var1.pitch);
   }

   private static double bvgzgwrclrwtmyyzdmz(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private record benumylyzzmtucdkghr(bdpykvmljmmlycimotc.bgwhwihbukxgcmfkmlw seed, bdpykvmljmmlycimotc.bfxqezogxjgsojjjzvw hit) {
   }

   private record bfxqezogxjgsojjjzvw(
      double tick, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz point, List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> path, double waistError
   ) {
   }

   private record bgwhwihbukxgcmfkmlw(float yaw, float pitch, double error, double tick) {
   }

   private static final class bkctflqpmnptkckehdv {
      int samples;
      int bmaqqjfanizzcocgvau;
      int bcjpzeyxhnkxoufvuxl;
      int bauuplvmgfcxwtopcgf;
      int bhtjzdjpculzinlaerp;
      int bezpdheuxmoqwlikoxo;

      bdpykvmljmmlycimotc.brtrqdjaojhkiehriqq statistics() {
         return new bdpykvmljmmlycimotc.brtrqdjaojhkiehriqq(
            this.samples, this.bmaqqjfanizzcocgvau, this.bcjpzeyxhnkxoufvuxl, this.bauuplvmgfcxwtopcgf, this.bhtjzdjpculzinlaerp, this.bezpdheuxmoqwlikoxo
         );
      }
   }

   public record brtrqdjaojhkiehriqq(int flightSamples, int angleCandidates, int worldProbes, int traces, int targetPreviews, int surfaceIntervals) {
   }

   public record bsxubcxqdnuuobulofm(btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw plan, bdpykvmljmmlycimotc.brtrqdjaojhkiehriqq statistics, String reason) {
   }

   public record bvvjsfohvxmiundfxqx(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz origin,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz inherited,
      btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx future,
      btpkmxecjrciiqegmmu.bssjifcbliuubueddkh world,
      double confidence
   ) {
   }
}
