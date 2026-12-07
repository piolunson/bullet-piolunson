package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class brtrqdjaojhkiehriqq {
   public static final int bimumkzbcpmdgatuiys = 60;
   public static final int bpqsihuawgxugheojcu = 64;
   public static final double bwnccxqduspovxyqsxi = 0.98F;
   public static final double baxeyfdwioyphevdrzl = 0.91F;
   private static final double buaqixqlmoelixrtfak = 1.0E-8;

   private brtrqdjaojhkiehriqq() {
   }

   public static com.bulletclient.client.util.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var0,
      double var1,
      double var3,
      int var5,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var6
   ) {
      if (var0 != null
         && var0.position != null
         && var0.velocity != null
         && var0.bounds != null
         && var0.position.finite()
         && var0.velocity.finite()
         && var0.bounds.finite()
         && Double.isFinite(var1)
         && !(var1 <= 0.0)
         && Double.isFinite(var3)
         && !(var3 < 0.0)
         && !(var3 > 1.0)
         && var6 != null) {
         int var7 = Math.max(0, Math.min(60, var5));
         ArrayList var8 = new ArrayList(var7 + 1);
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm var9 = new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(
            var0.position, var0.velocity, var0.bounds, var0.onGround
         );
         var8.add(var9);
         int var10 = !var0.onGround && !(var0.velocity.y <= 0.0) ? -1 : 0;
         int var11 = 0;
         int var12 = var0.onGround ? 0 : -1;

         for (int var13 = 1; var13 <= var7; var13++) {
            if (var9.onGround) {
               var9 = new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(
                  var9.position, new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(0.0, 0.0, 0.0), var9.bounds, true
               );
            } else {
               com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var14 = new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(
                  var9.velocity.x * var3, (var9.velocity.y - var1) * 0.98F, var9.velocity.z * var3
               );
               com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var15 = var6.clip(var9.bounds, var14);
               if (var15 == null
                  || !var15.finite()
                  || !bxdqzobyltkxlokvcvp(var15.x, var14.x)
                  || !bxdqzobyltkxlokvcvp(var15.y, var14.y)
                  || !bxdqzobyltkxlokvcvp(var15.z, var14.z)) {
                  break;
               }

               boolean var16 = var14.y < 0.0 && Math.abs(var15.y - var14.y) > 1.0E-8;
               com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var17 = new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(
                  Math.abs(var15.x - var14.x) > 1.0E-8 ? 0.0 : var14.x,
                  Math.abs(var15.y - var14.y) > 1.0E-8 ? 0.0 : var14.y,
                  Math.abs(var15.z - var14.z) > 1.0E-8 ? 0.0 : var14.z
               );
               var9 = new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(var9.position.add(var15), var17, var9.bounds.move(var15), var16);
               if (var16) {
                  var12 = var13;
               }
            }

            var8.add(var9);
            if (var9.position.y > ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)var8.get(var11)).position.y) {
               var11 = var13;
            }

            if (var10 < 0 && (var9.velocity.y <= 0.0 || var9.onGround)) {
               var10 = var11;
            }
         }

         int var18 = var8.size() - 1;
         double var19 = Math.min(3.0, var0.uncertainty + var18 * 0.025 + var18 * var18 * 6.0E-4);
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(var8, var10, var12, var19, var0.confidence, var18 >= 2);
      } else {
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(List.of(), -1, -1, 3.0, 0.0, false);
      }
   }

   public static double bkctflqpmnptkckehdv(
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var0,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var1,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var2,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var3,
      double var4
   ) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var3 != null
         && var0.finite()
         && var1.finite()
         && var2.finite()
         && var3.finite()
         && Double.isFinite(var4)
         && !(var4 < 0.0)) {
         double[] var6 = new double[]{var0.x, var0.y, var0.z};
         double[] var7 = new double[]{var1.x, var1.y, var1.z};
         double[] var8 = new double[]{var2.minX, var2.minY, var2.minZ};
         double[] var9 = new double[]{var3.minX, var3.minY, var3.minZ};
         double[] var10 = new double[]{var2.maxX, var2.maxY, var2.maxZ};
         double[] var11 = new double[]{var3.maxX, var3.maxY, var3.maxZ};
         double var12 = 0.0;
         double var14 = 1.0;

         for (int var16 = 0; var16 < 3; var16++) {
            for (int var17 = 0; var17 < 2; var17++) {
               double var18 = var17 == 0 ? var6[var16] - var8[var16] + var4 : var10[var16] - var6[var16] + var4;
               double var20 = var17 == 0 ? var7[var16] - var6[var16] - (var9[var16] - var8[var16]) : var11[var16] - var10[var16] - (var7[var16] - var6[var16]);
               if (Math.abs(var20) < 1.0E-8) {
                  if (var18 < 0.0) {
                     return Double.NaN;
                  }
               } else if (var20 > 0.0) {
                  var12 = Math.max(var12, -var18 / var20);
               } else {
                  var14 = Math.min(var14, -var18 / var20);
               }

               if (var12 > var14) {
                  return Double.NaN;
               }
            }
         }

         return var12;
      } else {
         return Double.NaN;
      }
   }

   private static boolean bxdqzobyltkxlokvcvp(double var0, double var2) {
      return var2 >= 0.0 ? var0 >= -1.0E-8 && var0 <= var2 + 1.0E-8 : var0 <= 1.0E-8 && var0 >= var2 - 1.0E-8;
   }

   private static double bqvfnbleutdmpguxhqn(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr {
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq clip(
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1, com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var2
      );
   }

   public record bfxqezogxjgsojjjzvw(
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq position,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq velocity,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bounds,
      boolean onGround,
      int observedTick,
      int samples,
      double uncertainty,
      double confidence,
      boolean usable
   ) {
   }

   public static final class bgwhwihbukxgcmfkmlw {
      private final Map<Object, com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw> brwdicuqiorbkuozcvy = new LinkedHashMap();
      private Object bqvfnbleutdmpguxhqn;
      private Object bbguifrdppydfgpheaf;

      public void brtrqdjaojhkiehriqq(Object var1, Object var2) {
         if (this.bqvfnbleutdmpguxhqn != var1 || this.bbguifrdppydfgpheaf != var2) {
            this.bupjcdexpmkvgzzrtxp();
            this.bqvfnbleutdmpguxhqn = var1;
            this.bbguifrdppydfgpheaf = var2;
         }
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.brwdicuqiorbkuozcvy.clear();
      }

      public int size() {
         return this.brwdicuqiorbkuozcvy.size();
      }

      public void bgwhwihbukxgcmfkmlw(Set<?> var1) {
         this.brwdicuqiorbkuozcvy.keySet().retainAll(var1);
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw brtrqdjaojhkiehriqq(Object var1, int var2) {
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var3 = (com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw)this.brwdicuqiorbkuozcvy
            .get(var1);
         long var4 = var3 == null ? -1L : (long)var2 - var3.observedTick;
         return var4 >= 0L && var4 <= 2L ? var3 : null;
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
         Object var1,
         int var2,
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var3,
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var4,
         boolean var5
      ) {
         if (var1 != null && var3 != null && var4 != null && var3.finite() && var4.finite()) {
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var6 = (com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw)this.brwdicuqiorbkuozcvy
               .get(var1);
            long var7 = var6 == null ? -1L : (long)var2 - var6.observedTick;
            if (var7 == 0L) {
               return var6;
            } else {
               com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var9 = var7 > 0L
                  ? var3.subtract(var6.position).scale(1.0 / var7)
                  : new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(0.0, 0.0, 0.0);
               boolean var10 = var6 == null || var7 < 0L || var7 > 2L || !var9.finite() || var3.subtract(var6.position).length() > 8.0 || var9.length() > 4.0;
               int var11 = var10 ? 1 : Math.min(8, var6.samples + 1);
               double var12 = var10 ? 0.0 : Math.min(2.0, var9.subtract(var6.velocity).length());
               double var14 = var10 ? 0.35 : 0.08 + var12 * 0.35 + (var7 - 1L) * 0.1;
               double var16 = var10 ? 0.15 : Math.max(0.15, Math.min(0.85, 0.35 + var11 * 0.06 - var12 * 0.14));
               com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var18 = new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw(
                  var3,
                  var10 ? new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(0.0, 0.0, 0.0) : var9,
                  var4,
                  var5,
                  var2,
                  var11,
                  var14,
                  var16,
                  !var10 && var11 >= 3
               );
               if (!this.brwdicuqiorbkuozcvy.containsKey(var1) && this.brwdicuqiorbkuozcvy.size() >= 64) {
                  this.brwdicuqiorbkuozcvy.remove(this.brwdicuqiorbkuozcvy.keySet().iterator().next());
               }

               this.brwdicuqiorbkuozcvy.put(var1, var18);
               return var18;
            }
         } else {
            this.brwdicuqiorbkuozcvy.remove(var1);
            return null;
         }
      }
   }

   public record bkctflqpmnptkckehdv(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      public boolean finite() {
         return Double.isFinite(this.minX)
            && Double.isFinite(this.minY)
            && Double.isFinite(this.minZ)
            && Double.isFinite(this.maxX)
            && Double.isFinite(this.maxY)
            && Double.isFinite(this.maxZ)
            && this.minX <= this.maxX
            && this.minY <= this.maxY
            && this.minZ <= this.maxZ;
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv move(
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var1
      ) {
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
            this.minX + var1.x, this.minY + var1.y, this.minZ + var1.z, this.maxX + var1.x, this.maxY + var1.y, this.maxZ + var1.z
         );
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv lerp(
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1, double var2
      ) {
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this.minX, var1.minX, var2),
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this.minY, var1.minY, var2),
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this.minZ, var1.minZ, var2),
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this.maxX, var1.maxX, var2),
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this.maxY, var1.maxY, var2),
            com.bulletclient.client.util.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this.maxZ, var1.maxZ, var2)
         );
      }
   }

   public record brtrqdjaojhkiehriqq(double x, double y, double z) {
      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq add(com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var1) {
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(this.x + var1.x, this.y + var1.y, this.z + var1.z);
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq subtract(
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var1
      ) {
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(this.x - var1.x, this.y - var1.y, this.z - var1.z);
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq scale(double var1) {
         return new com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(this.x * var1, this.y * var1, this.z * var1);
      }

      public double length() {
         return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq lerp(
         com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var1, double var2
      ) {
         return this.add(var1.subtract(this).scale(var2));
      }
   }

   public record bsxubcxqdnuuobulofm(
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq position,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq velocity,
      com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bounds,
      boolean onGround
   ) {
   }

   public record bvvjsfohvxmiundfxqx(
      List<com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm> states,
      int apexTicks,
      int landingTicks,
      double uncertainty,
      double confidence,
      boolean supported
   ) {
      public bvvjsfohvxmiundfxqx(
         List<com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm> states,
         int apexTicks,
         int landingTicks,
         double uncertainty,
         double confidence,
         boolean supported
      ) {
         states = List.copyOf(states);
         this.states = states;
         this.apexTicks = apexTicks;
         this.landingTicks = landingTicks;
         this.uncertainty = uncertainty;
         this.confidence = confidence;
         this.supported = supported;
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq positionAt(double var1) {
         int var3 = this.indexAt(var1);
         if (var3 < 0) {
            return null;
         } else {
            double var4 = var1 - var3;
            return var4 == 0.0
               ? ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(var3)).position
               : ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(var3))
                  .position
                  .lerp(((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(var3 + 1)).position, var4);
         }
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv boundsAt(double var1) {
         int var3 = this.indexAt(var1);
         if (var3 < 0) {
            return null;
         } else {
            double var4 = var1 - var3;
            return var4 == 0.0
               ? ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(var3)).bounds
               : ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(var3))
                  .bounds
                  .lerp(((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(var3 + 1)).bounds, var4);
         }
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq apex() {
         return this.apexTicks < 0 ? null : ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(this.apexTicks)).position;
      }

      public com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq landing() {
         return this.landingTicks < 0
            ? null
            : ((com.bulletclient.client.util.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm)this.states.get(this.landingTicks)).position;
      }

      private int indexAt(double var1) {
         return Double.isFinite(var1) && !(var1 < 0.0) && !(var1 > 60.0) && !(var1 > this.states.size() - 1) ? (int)Math.floor(var1) : -1;
      }
   }
}
