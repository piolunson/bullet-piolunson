package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class brswtwdswihnxfbljbn {
   private static final double bwrbjoxayzpgyxdydeu = 1.5;
   private static final double bhzwbmgwyhxpmnopcgs = 0.99F;
   private static final double bkkfrlbndstrtcgslmi = 0.03;
   private static final double bndywpaaeljxipaynnq = 0.02584125;
   private static final List<brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq> byszyehxwhledrloavb = List.of(
      new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.02584125, 0.0, 0.0),
      new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(-0.02584125, 0.0, 0.0),
      new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.0, 0.02584125, 0.0),
      new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.0, -0.02584125, 0.0),
      new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.0, 0.0, 0.02584125),
      new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.0, 0.0, -0.02584125)
   );

   private brswtwdswihnxfbljbn() {
   }

   public static brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var0) {
      return bkctflqpmnptkckehdv(var0, 0, Integer.MAX_VALUE);
   }

   public static brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var0, int var1, int var2) {
      if (var1 >= 0 && var2 > 0) {
         if (!benumylyzzmtucdkghr(var0)) {
            return null;
         } else {
            for (brswtwdswihnxfbljbn.bkctflqpmnptkckehdv var5 : bekojfbgwtaepmklxhk(var0.cells).stream().skip(var1).limit(var2).toList()) {
               if (var0.world.benumylyzzmtucdkghr(var5.feet)) {
                  ArrayList var6 = new ArrayList();

                  for (double var7 = 0.5; var7 <= var0.horizon; var7 += 0.25) {
                     brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var9 = bkctflqpmnptkckehdv(var0.origin, var0.inherited, var5.feet, var7);
                     double var10 = var9.length();
                     if (var9.finite() && !(var10 < 1.0E-8)) {
                        float var12 = (float)(Math.toDegrees(Math.atan2(var9.z, var9.x)) - 90.0);
                        float var13 = (float)(-Math.toDegrees(Math.atan2(var9.y, Math.hypot(var9.x, var9.z))));
                        var6.add(new brswtwdswihnxfbljbn.bgwhwihbukxgcmfkmlw(var12, var13, Math.abs(var10 - 1.5)));
                     }
                  }

                  var6.sort(Comparator.comparingDouble(brswtwdswihnxfbljbn.bgwhwihbukxgcmfkmlw::residual));

                  for (int var14 = 0; var14 < Math.min(3, var6.size()); var14++) {
                     brswtwdswihnxfbljbn.bgwhwihbukxgcmfkmlw var8 = (brswtwdswihnxfbljbn.bgwhwihbukxgcmfkmlw)var6.get(var14);
                     brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx var15 = bkctflqpmnptkckehdv(var0, var5, var8.yaw, var8.pitch);
                     if (var15 != null) {
                        return var15;
                     }
                  }
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   public static List<brswtwdswihnxfbljbn.bkctflqpmnptkckehdv> bekojfbgwtaepmklxhk(List<brswtwdswihnxfbljbn.bkctflqpmnptkckehdv> var0) {
      return var0 == null
         ? List.of()
         : var0.stream()
            .filter(brswtwdswihnxfbljbn::bkctflqpmnptkckehdv)
            .sorted(
               Comparator.comparingDouble(var0x -> var0x.feet.y)
                  .thenComparingDouble(brswtwdswihnxfbljbn.bkctflqpmnptkckehdv::playerDistanceSquared)
                  .thenComparingDouble(var0x -> var0x.feet.x)
                  .thenComparingDouble(var0x -> var0x.feet.z)
            )
            .toList();
   }

   public static boolean bkctflqpmnptkckehdv(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var0, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1, double var2, int var4) {
      if (var0 != null && var1 != null && var0.finite() && var1.finite() && Double.isFinite(var2) && !(var2 < 3.0) && !(var2 > 12.0) && var4 >= 1 && var4 <= 6) {
         double var5 = Math.floor(var0.y);
         if (!(var1.y > var5 - 1.0) && !(var1.y < var5 - var4)) {
            brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var7 = var1.subtract(var0);
            return var7.x * var7.x + var7.z * var7.z >= 1.0 && var7.x * var7.x + var7.y * var7.y + var7.z * var7.z <= var2 * var2;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var0, brswtwdswihnxfbljbn.bkctflqpmnptkckehdv var1, float var2, float var3
   ) {
      if (benumylyzzmtucdkghr(var0)
         && bkctflqpmnptkckehdv(var1)
         && Float.isFinite(var2)
         && Float.isFinite(var3)
         && !(var3 < -90.0F)
         && !(var3 > 90.0F)
         && var0.world.benumylyzzmtucdkghr(var1.feet)
         && !var0.cells.stream().filter(brswtwdswihnxfbljbn::bkctflqpmnptkckehdv).noneMatch(var1x -> var1x.feet.equals(var1.feet))) {
         brswtwdswihnxfbljbn.benumylyzzmtucdkghr var4 = bkctflqpmnptkckehdv(var0, var1, var2, var3, new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.0, 0.0, 0.0));
         if (var4 == null) {
            return null;
         } else {
            for (brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var6 : byszyehxwhledrloavb) {
               if (bkctflqpmnptkckehdv(var0, var1, var2, var3, var6) == null) {
                  return null;
               }
            }

            return new brswtwdswihnxfbljbn.bvvjsfohvxmiundfxqx(var1, var2, var3, var4.ticks, var4.point);
         }
      } else {
         return null;
      }
   }

   private static brswtwdswihnxfbljbn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var0,
      brswtwdswihnxfbljbn.bkctflqpmnptkckehdv var1,
      float var2,
      float var3,
      brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var4
   ) {
      brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var5 = var0.origin;
      double var6 = Math.toRadians(var2);
      double var8 = Math.toRadians(var3);
      brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var10 = new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(
            -Math.sin(var6) * Math.cos(var8) * 1.5, -Math.sin(var8) * 1.5, Math.cos(var6) * Math.cos(var8) * 1.5
         )
         .add(var4)
         .add(var0.inherited);

      for (int var11 = 1; var11 <= var0.horizon; var11++) {
         var10 = new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(var10.x * 0.99F, (var10.y - 0.03) * 0.99F, var10.z * 0.99F);
         brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var12 = var5.add(var10);
         if (!var12.finite()) {
            return null;
         }

         brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw var13 = var0.world.bkctflqpmnptkckehdv(var5, var12, var11);
         if (var13 != null) {
            brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var14 = var13.point;
            if (var13.upwardFace
               && var14 != null
               && var14.finite()
               && !(Math.abs(var14.y - var1.feet.y) > 0.02)
               && !(Math.abs(var14.x - var1.feet.x) > 0.28)
               && !(Math.abs(var14.z - var1.feet.z) > 0.28)
               && var0.world.benumylyzzmtucdkghr(var14)) {
               double var15 = var12.subtract(var5).length();
               double var17 = var15 <= 1.0E-8 ? 0.0 : var14.subtract(var5).length() / var15;
               return new brswtwdswihnxfbljbn.benumylyzzmtucdkghr(var11 - 1 + Math.min(1.0, var17), var14);
            }

            return null;
         }

         var5 = var12;
      }

      return null;
   }

   private static brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var0, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var2, double var3
   ) {
      int var5 = (int)Math.floor(var3);
      double var6 = var3 - var5;
      double var8 = 0.99F * (1.0 - Math.pow(0.99F, var5)) / 0.00999999F;
      double var10 = -2.970002861025678 * (var5 - var8);
      double var12 = Math.pow(0.99F, var5 + 1);
      var8 += var6 * var12;
      var10 -= var6 * 0.03 * 0.99F * (1.0 - var12) / 0.00999999F;
      return var2.subtract(var0).subtract(new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(0.0, var10, 0.0)).scale(1.0 / var8).subtract(var1);
   }

   private static boolean benumylyzzmtucdkghr(brswtwdswihnxfbljbn.bsxubcxqdnuuobulofm var0) {
      return var0 != null
         && var0.origin != null
         && var0.origin.finite()
         && var0.inherited != null
         && var0.inherited.finite()
         && var0.world != null
         && var0.cells != null
         && var0.horizon >= 1
         && var0.horizon <= 24;
   }

   private static boolean bkctflqpmnptkckehdv(brswtwdswihnxfbljbn.bkctflqpmnptkckehdv var0) {
      return var0 != null && var0.feet != null && var0.feet.finite() && Double.isFinite(var0.playerDistanceSquared) && var0.playerDistanceSquared >= 0.0;
   }

   private record benumylyzzmtucdkghr(double ticks, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq point) {
   }

   public record bfxqezogxjgsojjjzvw(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq point, boolean upwardFace) {
   }

   private record bgwhwihbukxgcmfkmlw(float yaw, float pitch, double residual) {
   }

   public record bkctflqpmnptkckehdv(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq feet, double playerDistanceSquared) {
   }

   public interface bqvfnbleutdmpguxhqn {
      brswtwdswihnxfbljbn.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
         brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var2, int var3
      );

      boolean benumylyzzmtucdkghr(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1);
   }

   public record brtrqdjaojhkiehriqq(double x, double y, double z) {
      public brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq add(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1) {
         return new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq subtract(brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq var1) {
         return new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      public brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq scale(double var1) {
         return new brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq(this.x * var1, this.y * var1, this.z * var1);
      }

      public double length() {
         return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      }

      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public record bsxubcxqdnuuobulofm(
      brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq origin,
      brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq inherited,
      int horizon,
      List<brswtwdswihnxfbljbn.bkctflqpmnptkckehdv> cells,
      brswtwdswihnxfbljbn.bqvfnbleutdmpguxhqn world
   ) {
   }

   public record bvvjsfohvxmiundfxqx(
      brswtwdswihnxfbljbn.bkctflqpmnptkckehdv cell, float yaw, float pitch, double flightTicks, brswtwdswihnxfbljbn.brtrqdjaojhkiehriqq impact
   ) {
   }
}
