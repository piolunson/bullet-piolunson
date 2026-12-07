package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class btpkmxecjrciiqegmmu {
   public static final double bajqovhaxnmpifgavfs = 1.5;
   public static final double blzklwsibyuqbupqmpd = 0.03;
   public static final double bjlmrbrzwcpdcetkgag = 0.99F;
   public static final double bxbcidnmrfumzdxyavj = 0.8F;
   public static final double bztgiventoklpoectsf = 0.02584125;
   private static final int bikliznckthsiyymonf = 18;
   private static final int btbpquyuyrmimnbiwkg = 3;
   private static final double bwuryjarglvwhdxszqv = 1.0E-8;

   private btpkmxecjrciiqegmmu() {
   }

   public static btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq var0) {
      if (!benumylyzzmtucdkghr(var0)) {
         return null;
      } else {
         ArrayList var1 = new ArrayList();
         double var2 = Math.max(1.0, var0.apexTicks - var0.apexWindow);
         double var4 = Math.min(var0.horizon, var0.apexTicks + var0.apexWindow);

         for (double var6 = var2; var6 <= var4 + 1.0E-8; var6 += 0.5) {
            btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var8 = var0.future.bdyoawrbljahdmcyqqi(var6);
            if (var8 != null) {
               for (btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var10 : bkctflqpmnptkckehdv(var8, var0.origin, var0.aimPoint)) {
                  btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var11 = bkctflqpmnptkckehdv(var0.origin, var0.inherited, var10, var6);
                  double var12 = var11.length();
                  if (var11.finite() && !(var12 < 1.0E-8) && !(Math.abs(var12 - 1.5) > 0.22)) {
                     float var14 = (float)(Math.toDegrees(Math.atan2(var11.z, var11.x)) - 90.0);
                     float var15 = (float)(-Math.toDegrees(Math.atan2(var11.y, Math.hypot(var11.x, var11.z))));
                     var1.add(new btpkmxecjrciiqegmmu.bqvfnbleutdmpguxhqn(var14, var15, Math.abs(var12 - 1.5)));
                  }
               }
            }
         }

         var1.sort(Comparator.comparingDouble(btpkmxecjrciiqegmmu.bqvfnbleutdmpguxhqn::residual));
         ArrayList var16 = new ArrayList();

         for (int var7 = 0; var7 < Math.min(18, var1.size()); var7++) {
            btpkmxecjrciiqegmmu.bqvfnbleutdmpguxhqn var18 = (btpkmxecjrciiqegmmu.bqvfnbleutdmpguxhqn)var1.get(var7);
            btpkmxecjrciiqegmmu.bsxubcxqdnuuobulofm var20 = bkctflqpmnptkckehdv(
               var0, var18.yaw, var18.pitch, new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0)
            );
            if (var20 != null) {
               var16.add(new btpkmxecjrciiqegmmu.bfxqezogxjgsojjjzvw(var18, var20));
            }
         }

         var16.sort(Comparator.comparingDouble(var1x -> Math.abs(var1x.hit.tick - var0.apexTicks) + var1x.seed.residual));
         btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw var17 = null;
         double var19 = -Double.MAX_VALUE;

         for (int var21 = 0; var21 < Math.min(3, var16.size()); var21++) {
            btpkmxecjrciiqegmmu.bfxqezogxjgsojjjzvw var22 = (btpkmxecjrciiqegmmu.bfxqezogxjgsojjjzvw)var16.get(var21);
            btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw var23 = bkctflqpmnptkckehdv(var0, var22.seed.yaw, var22.seed.pitch, var22.hit);
            double var13 = var23.confidence * 10.0 - Math.abs(var23.hitTicks - var0.apexTicks) * 0.08;
            if (var13 > var19) {
               var17 = var23;
               var19 = var13;
            }

            if (var17 != null && var17.spreadHits == 9 && Math.abs(var17.hitTicks - var0.apexTicks) < 0.25) {
               break;
            }
         }

         return var17;
      }
   }

   public static btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq var0, float var1, float var2) {
      if (benumylyzzmtucdkghr(var0) && Float.isFinite(var1) && Float.isFinite(var2)) {
         btpkmxecjrciiqegmmu.bsxubcxqdnuuobulofm var3 = bkctflqpmnptkckehdv(var0, var1, var2, new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0));
         return var3 == null ? null : bkctflqpmnptkckehdv(var0, var1, var2, var3);
      } else {
         return null;
      }
   }

   private static btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq var0, float var1, float var2, btpkmxecjrciiqegmmu.bsxubcxqdnuuobulofm var3
   ) {
      int var4 = 1;

      for (int var5 = 0; var5 < 8; var5++) {
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
            (var5 & 1) == 0 ? -0.02584125 : 0.02584125, (var5 & 2) == 0 ? -0.02584125 : 0.02584125, (var5 & 4) == 0 ? -0.02584125 : 0.02584125
         );
         if (bkctflqpmnptkckehdv(var0, var1, var2, var6) != null) {
            var4++;
         }
      }

      return new btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw(
         var1, var2, var3.tick, var3.point, var3.path, Math.max(0.0, Math.min(1.0, var0.forecastConfidence)) * var4 / 9.0, var4
      );
   }

   private static boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq var0) {
      return var0 != null
         && var0.origin != null
         && var0.origin.finite()
         && var0.inherited != null
         && var0.inherited.finite()
         && var0.future != null
         && var0.world != null
         && var0.horizon > 0
         && var0.horizon <= 60
         && Double.isFinite(var0.apexTicks)
         && var0.apexTicks >= 0.0
         && Double.isFinite(var0.apexWindow)
         && var0.apexWindow >= 0.0
         && var0.apexWindow <= 6.0
         && Double.isFinite(var0.forecastConfidence)
         && var0.aimPoint != null;
   }

   private static btpkmxecjrciiqegmmu.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq var0, float var1, float var2, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var3
   ) {
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var4 = var0.origin;
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var5 = bdmvtagzavpyabgrtov(var1, var2).add(var3).add(var0.inherited);
      boolean var6 = var0.world.bhxqotgssmnhsolyerz(0.0) == null;
      ArrayList var7 = new ArrayList();
      var7.add(var4);
      int var8 = Math.min(var0.horizon, (int)Math.ceil(var0.apexTicks + var0.apexWindow) + 1);
      int var9 = 1;

      while (var9 <= var8) {
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var10 = var0.world.bhxqotgssmnhsolyerz(var9 - 1.0);
         if (!var6 && var10 != null && !benumylyzzmtucdkghr(benumylyzzmtucdkghr(var4, var5), var10)) {
            var6 = true;
         }

         var5 = bkctflqpmnptkckehdv(var5, var0.world.benumylyzzmtucdkghr(var4));
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var11 = var4.add(var5);
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var12 = var0.future.bdyoawrbljahdmcyqqi(var9 - 1.0);
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var13 = var0.future.bdyoawrbljahdmcyqqi(var9);
         if (var12 != null && var13 != null) {
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var14 = var0.future.bzkstwxwvmfnbzwwxya(var9);
            btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var15 = var13.inflate(bqrxejadqphhzhnpirb(var9));
            btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var16 = bfxqezogxjgsojjjzvw(var15, var14);
            if (var16 == null) {
               return null;
            }

            boolean var17 = var4.x >= var15.minX - var14.x
               && var4.x <= var15.maxX + var14.x
               && var4.y >= var15.minY - var14.y
               && var4.y <= var15.maxY + var14.y
               && var4.z >= var15.minZ - var14.z
               && var4.z <= var15.maxZ + var14.z;
            boolean var18 = var4.x >= var16.minX
               && var4.x <= var16.maxX
               && var4.y >= var16.minY
               && var4.y <= var16.maxY
               && var4.z >= var16.minZ
               && var4.z <= var16.maxZ;
            if (var17 && !var18) {
               return null;
            }

            double var19 = bkctflqpmnptkckehdv(var4, var11, var15);
            double var21 = !var17 && var19 >= 0.0 ? bkctflqpmnptkckehdv(var4, var11, var16) : -1.0;
            btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var23 = new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
               var15.minX - var14.x, var15.minY - var14.y, var15.minZ - var14.z, var15.maxX + var14.x, var15.maxY + var14.y, var15.maxZ + var14.z
            );
            double var24 = bkctflqpmnptkckehdv(var4, var11, var23);
            if ((var19 >= 0.0 || var24 >= 0.0) && var21 < 0.0) {
               return null;
            }

            double var26 = var0.world.bkctflqpmnptkckehdv(var4, var11, var9);
            if (Double.isFinite(var26) && (var26 == -1.0 || !(var26 < 0.0) && !(var26 > 1.0))) {
               if (var6) {
                  btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var28 = var0.world.bhxqotgssmnhsolyerz(var9);
                  double var29 = bkctflqpmnptkckehdv(var4, var11, var28 == null ? null : var28.inflate(bqrxejadqphhzhnpirb(var9)));
                  if (var29 >= 0.0 && (var26 < 0.0 || var29 < var26)) {
                     var26 = var29;
                  }
               }

               if (!(var26 >= 0.0) || !(var21 < 0.0) && !(var26 <= var21 + 1.0E-8)) {
                  if (var21 >= 0.0) {
                     double var31 = var9 - 1.0 + var19;
                     if (!(var24 < 0.0) && var0.future.btqrcmqinkfxbqptkfu(var9 - 1.0 + var24) && var0.future.btqrcmqinkfxbqptkfu(var31)) {
                        if (Math.abs(var31 - var0.apexTicks) > var0.apexWindow + 1.0E-8) {
                           return null;
                        }

                        btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var30 = var4.add(var11.subtract(var4).scale(var19));
                        var7.add(var30);
                        return new btpkmxecjrciiqegmmu.bsxubcxqdnuuobulofm(var31, var30, var7);
                     }

                     return null;
                  }

                  var7.add(var11);
                  var4 = var11;
                  var9++;
                  continue;
               }

               return null;
            }

            return null;
         }

         return null;
      }

      return null;
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      if (var1 != null && var1.finite() && !(var1.x < 0.0) && !(var1.y < 0.0) && !(var1.z < 0.0)) {
         btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var2 = new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
            var0.minX + var1.x, var0.minY + var1.y, var0.minZ + var1.z, var0.maxX - var1.x, var0.maxY - var1.y, var0.maxZ - var1.z
         );
         return var2.minX < var2.maxX && var2.minY < var2.maxY && var2.minZ < var2.maxZ ? var2 : null;
      } else {
         return null;
      }
   }

   public static List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv var2
   ) {
      if (var0 == null || var1 == null || !var1.finite() || var2 == null) {
         return List.of();
      } else if (var2 == btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv.CLOSEST) {
         double var9 = Math.min(0.12, (var0.maxX - var0.minX) * 0.25);
         double var5 = Math.min(0.2, (var0.maxY - var0.minY) * 0.25);
         double var7 = Math.min(0.12, (var0.maxZ - var0.minZ) * 0.25);
         return List.of(
            new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
               Math.clamp(var1.x, var0.minX + var9, var0.maxX - var9),
               Math.clamp(var1.y, var0.minY + var5, var0.maxY - var5),
               Math.clamp(var1.z, var0.minZ + var7, var0.maxZ - var7)
            )
         );
      } else {
         double[] var3 = switch (var2) {
            case FEET -> new double[]{0.06, 0.12, 0.18};
            case HEAD_LEVEL -> new double[]{0.82, 0.88, 0.94};
            default -> new double[]{0.35, 0.55, 0.75};
         };
         return Arrays.stream(var3).mapToObj(var0::center).toList();
      }
   }

   public static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bdmvtagzavpyabgrtov(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(-Math.sin(var2) * Math.cos(var4) * 1.5, -Math.sin(var4) * 1.5, Math.cos(var2) * Math.cos(var4) * 1.5);
   }

   public static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, boolean var1) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var0.x, var0.y - 0.03, var0.z).scale(var1 ? 0.8F : 0.99F);
   }

   public static double bqrxejadqphhzhnpirb(int var0) {
      return Math.max(0.0F, Math.min(0.3F, (var0 - 2) / 20.0F));
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr benumylyzzmtucdkghr(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1
   ) {
      return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
            var0.x - 0.125 + Math.min(0.0, var1.x),
            var0.y + Math.min(0.0, var1.y),
            var0.z - 0.125 + Math.min(0.0, var1.z),
            var0.x + 0.125 + Math.max(0.0, var1.x),
            var0.y + 0.25 + Math.max(0.0, var1.y),
            var0.z + 0.125 + Math.max(0.0, var1.z)
         )
         .inflate(1.0);
   }

   private static boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var0, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var1) {
      return var0.maxX > var1.minX && var0.minX < var1.maxX && var0.maxY > var1.minY && var0.minY < var1.maxY && var0.maxZ > var1.minZ && var0.minZ < var1.maxZ;
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2, double var3
   ) {
      int var5 = (int)Math.floor(var3);
      double var6 = var3 - var5;
      double var8 = 0.99F * (1.0 - Math.pow(0.99F, var5)) / 0.00999999F;
      double var10 = -2.970002861025678 * (var5 - var8);
      double var12 = Math.pow(0.99F, var5 + 1);
      var8 += var6 * var12;
      var10 -= var6 * 0.03 * 0.99F * (1.0 - var12) / 0.00999999F;
      return var2.subtract(var0).subtract(new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, var10, 0.0)).scale(1.0 / var8).subtract(var1);
   }

   public static double bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1,
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var2,
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var3,
      double var4
   ) {
      if (var2 != null && var3 != null) {
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var6 = var3.center(0.5).subtract(var2.center(0.5));
         return benumylyzzmtucdkghr(var0, var1.subtract(var6), var2.inflate(var4));
      } else {
         return -1.0;
      }
   }

   public static double bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var2
   ) {
      if (var2 != null && var0 != null && var1 != null && var0.finite() && var1.finite()) {
         double var3 = 1.0E-7;
         double var5 = 1.0;
         boolean var7 = false;
         double[] var8 = new double[]{var0.x, var0.y, var0.z};
         double[] var9 = new double[]{var1.x - var0.x, var1.y - var0.y, var1.z - var0.z};
         double[] var10 = new double[]{var2.minX, var2.minY, var2.minZ};
         double[] var11 = new double[]{var2.maxX, var2.maxY, var2.maxZ};

         for (int var12 = 0; var12 < 3; var12++) {
            if (!(Math.abs(var9[var12]) <= var3)) {
               double var13 = ((var9[var12] > 0.0 ? var10[var12] : var11[var12]) - var8[var12]) / var9[var12];
               if (var13 > 0.0 && var13 < var5) {
                  int var15 = (var12 + 1) % 3;
                  int var16 = (var12 + 2) % 3;
                  double var17 = var8[var15] + var13 * var9[var15];
                  double var19 = var8[var16] + var13 * var9[var16];
                  if (var17 > var10[var15] - var3 && var17 < var11[var15] + var3 && var19 > var10[var16] - var3 && var19 < var11[var16] + var3) {
                     var5 = var13;
                     var7 = true;
                  }
               }
            }
         }

         return var7 ? var5 : -1.0;
      } else {
         return -1.0;
      }
   }

   public static double benumylyzzmtucdkghr(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var2
   ) {
      if (var2 != null && var0 != null && var1 != null && var0.finite() && var1.finite()) {
         double var3 = 0.0;
         double var5 = 1.0;
         double[] var7 = new double[]{var0.x, var0.y, var0.z};
         double[] var8 = new double[]{var1.x - var0.x, var1.y - var0.y, var1.z - var0.z};
         double[] var9 = new double[]{var2.minX, var2.minY, var2.minZ};
         double[] var10 = new double[]{var2.maxX, var2.maxY, var2.maxZ};

         for (int var11 = 0; var11 < 3; var11++) {
            if (Math.abs(var8[var11]) < 1.0E-8) {
               if (var7[var11] < var9[var11] || var7[var11] > var10[var11]) {
                  return -1.0;
               }
            } else {
               double var12 = (var9[var11] - var7[var11]) / var8[var11];
               double var14 = (var10[var11] - var7[var11]) / var8[var11];
               var3 = Math.max(var3, Math.min(var12, var14));
               var5 = Math.min(var5, Math.max(var12, var14));
               if (var3 > var5) {
                  return -1.0;
               }
            }
         }

         return var3 <= 1.0 && var5 >= 0.0 ? Math.max(0.0, var3) : -1.0;
      } else {
         return -1.0;
      }
   }

   public record benumylyzzmtucdkghr(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz center(double var1) {
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(
            (this.minX + this.maxX) * 0.5, this.minY + (this.maxY - this.minY) * var1, (this.minZ + this.maxZ) * 0.5
         );
      }

      public btpkmxecjrciiqegmmu.benumylyzzmtucdkghr inflate(double var1) {
         return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
            this.minX - var1, this.minY - var1, this.minZ - var1, this.maxX + var1, this.maxY + var1, this.maxZ + var1
         );
      }
   }

   private record bfxqezogxjgsojjjzvw(btpkmxecjrciiqegmmu.bqvfnbleutdmpguxhqn seed, btpkmxecjrciiqegmmu.bsxubcxqdnuuobulofm hit) {
   }

   public record bgwhwihbukxgcmfkmlw(
      float yaw,
      float pitch,
      double hitTicks,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz hitPoint,
      List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> path,
      double confidence,
      int spreadHits
   ) {
      public bgwhwihbukxgcmfkmlw(
         float yaw,
         float pitch,
         double hitTicks,
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz hitPoint,
         List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> path,
         double confidence,
         int spreadHits
      ) {
         path = List.copyOf(path);
         this.yaw = yaw;
         this.pitch = pitch;
         this.hitTicks = hitTicks;
         this.hitPoint = hitPoint;
         this.path = path;
         this.confidence = confidence;
         this.spreadHits = spreadHits;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      FEET,
      HEAD_LEVEL,
      BODY,
      CLOSEST;
   }

   private record bqvfnbleutdmpguxhqn(float yaw, float pitch, double residual) {
   }

   public record brtrqdjaojhkiehriqq(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz origin,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz inherited,
      double apexTicks,
      double apexWindow,
      int horizon,
      double forecastConfidence,
      btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx future,
      btpkmxecjrciiqegmmu.bssjifcbliuubueddkh world,
      btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv aimPoint
   ) {
      public brtrqdjaojhkiehriqq(
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1,
         btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2,
         double var3,
         double var5,
         int var7,
         double var8,
         btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx var10,
         btpkmxecjrciiqegmmu.bssjifcbliuubueddkh var11
      ) {
         this(var1, var2, var3, var5, var7, var8, var10, var11, btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv.BODY);
      }

      public btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq withAimPoint(btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv var1) {
         return new btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq(
            this.origin, this.inherited, this.apexTicks, this.apexWindow, this.horizon, this.forecastConfidence, this.future, this.world, var1
         );
      }

      public btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq atObservationAge(int var1) {
         return var1 >= 0 && var1 <= 2 && this.future != null ? this.atForecastDelay(var1) : null;
      }

      public btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq atForecastDelay(final double var1) {
         if (!Double.isFinite(var1) || var1 < 0.0 || var1 > 8.0 || this.future == null) {
            return null;
         } else if (var1 == 0.0) {
            return this;
         } else {
            btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx var3 = new btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx() {
               @Override
               public btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bdyoawrbljahdmcyqqi(double var1x) {
                  return brtrqdjaojhkiehriqq.this.future.bdyoawrbljahdmcyqqi(var1x + var1);
               }

               @Override
               public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bzkstwxwvmfnbzwwxya(double var1x) {
                  return brtrqdjaojhkiehriqq.this.future.bzkstwxwvmfnbzwwxya(var1x + var1);
               }

               @Override
               public boolean btqrcmqinkfxbqptkfu(double var1x) {
                  return brtrqdjaojhkiehriqq.this.future.btqrcmqinkfxbqptkfu(var1x + var1);
               }
            };
            return new btpkmxecjrciiqegmmu.brtrqdjaojhkiehriqq(
               this.origin, this.inherited, this.apexTicks - var1, this.apexWindow, this.horizon, this.forecastConfidence, var3, this.world, this.aimPoint
            );
         }
      }
   }

   public interface bssjifcbliuubueddkh {
      double bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2, int var3);

      boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1);

      default btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bhxqotgssmnhsolyerz(double var1) {
         return null;
      }
   }

   private record bsxubcxqdnuuobulofm(double tick, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz point, List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> path) {
   }

   public record bvgzgwrclrwtmyyzdmz(double x, double y, double z) {
      public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz add(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1) {
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz subtract(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1) {
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz scale(double var1) {
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(this.x * var1, this.y * var1, this.z * var1);
      }

      public double length() {
         return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      }

      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public interface bvvjsfohvxmiundfxqx {
      btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bdyoawrbljahdmcyqqi(double var1);

      default btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bzkstwxwvmfnbzwwxya(double var1) {
         return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(0.0, 0.0, 0.0);
      }

      default boolean btqrcmqinkfxbqptkfu(double var1) {
         return true;
      }
   }
}
