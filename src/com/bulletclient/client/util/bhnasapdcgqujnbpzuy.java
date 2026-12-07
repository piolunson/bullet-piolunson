package com.bulletclient.client.util;

import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

public final class bhnasapdcgqujnbpzuy {
   public static final int bvrukogyomzfijnjjlc = 4;
   private static final int bbmieczpbdhhiauocjr = 8;
   private static final double bfypwonesoidvogeaqz = 0.91F;
   private static final double bfzforxhmuwhrxgjqxq = 0.98F;
   private static final brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bzkrgkzvnfoefhxusxq = new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(0.0, 0.0, 0.0);

   private bhnasapdcgqujnbpzuy() {
   }

   public static brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var0, int var1, double var2) {
      return var0 != null && var0.finite() && var1 >= 1 && var1 <= 8 && Double.isFinite(var2) && !(var2 < 0.0) && !(var2 > 1.0)
         ? new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(
            bkctflqpmnptkckehdv(var0.x(), var1, 0.91F, 0.0), bkctflqpmnptkckehdv(var0.y(), var1, 0.98F, var2), bkctflqpmnptkckehdv(var0.z(), var1, 0.91F, 0.0)
         )
         : null;
   }

   private static double bkctflqpmnptkckehdv(double var0, int var2, double var3, double var5) {
      double var7 = Math.pow(var3, var2);
      double var9 = var3 * (1.0 - var7) / (1.0 - var3);
      double var11 = -var5 * var3 / (1.0 - var3) * (var2 - var9);
      double var13 = (var0 - var11) / var9;
      return var7 * var13 - var5 * var3 * (1.0 - var7) / (1.0 - var3);
   }

   private static brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq benumylyzzmtucdkghr(brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var0, int var1, double var2) {
      brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var4 = var0;
      brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var5 = bzkrgkzvnfoefhxusxq;

      for (int var6 = 0; var6 < var1; var6++) {
         var4 = new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(var4.x() * 0.91F, (var4.y() - var2) * 0.98F, var4.z() * 0.91F);
         var5 = var5.add(var4);
      }

      return var5;
   }

   private static brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var0, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var1
   ) {
      return new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(
         Math.max(Math.abs(var0.x()), Math.abs(var1.x())), Math.max(Math.abs(var0.y()), Math.abs(var1.y())), Math.max(Math.abs(var0.z()), Math.abs(var1.z()))
      );
   }

   public record benumylyzzmtucdkghr(
      brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw estimate,
      brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq residual,
      int packetGap,
      int airSamples,
      int comparisons,
      brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq errorEnvelope
   ) {
      public benumylyzzmtucdkghr(brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var1, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var2, int var3, int var4, int var5) {
         this(var1, var2, var3, var4, var5, bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv(var2, bhnasapdcgqujnbpzuy.bzkrgkzvnfoefhxusxq));
      }

      public boolean groundUsable() {
         return this.estimate.onGround() && this.estimate.samples() >= 3 && this.comparisons >= 1 && Math.abs(this.estimate.velocity().y()) <= 0.06;
      }

      public brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq uncertaintyAt(double var1) {
         if (Double.isFinite(var1) && !(var1 < 0.0)) {
            double var3 = Math.max(1.0, var1 / Math.max(1, this.packetGap));
            double var5 = 2.4414062E-4F + var1 * 0.002;
            return new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(
               var5 + this.errorEnvelope.x() * var3, var5 + this.errorEnvelope.y() * var3, var5 + this.errorEnvelope.z() * var3
            );
         } else {
            return new brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
         }
      }
   }

   public static final class bfxqezogxjgsojjjzvw {
      private final Map<Object, bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv> bloobnbytwvofasuzco = new IdentityHashMap();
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
         this.bloobnbytwvofasuzco.clear();
      }

      public boolean benumylyzzmtucdkghr(Object var1, double var2) {
         bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv var4 = (bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv)this.bloobnbytwvofasuzco.get(var1);
         return var4 != null && Double.isFinite(var2) && Math.abs(var4.gravity - var2) < 1.0E-9;
      }

      public void bfxqezogxjgsojjjzvw(Collection<?> var1) {
         IdentityHashMap var2 = new IdentityHashMap();

         for (Object var4 : var1) {
            var2.put(var4, Boolean.TRUE);
         }

         this.bloobnbytwvofasuzco.keySet().removeIf(var1x -> !var2.containsKey(var1x));
      }

      public bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr bzkstwxwvmfnbzwwxya(Object var1, int var2) {
         bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv var3 = (bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv)this.bloobnbytwvofasuzco.get(var1);
         if (var3 == null) {
            return null;
         } else {
            int var4 = var2 - var3.snapshot.estimate.observedTick();
            return var4 >= 0 && var4 <= 4 ? var3.snapshot : null;
         }
      }

      public bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
         Object var1, int var2, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var3, brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var4, boolean var5, double var6
      ) {
         if (var1 != null && var3 != null && var3.finite() && var4 != null && var4.finite() && Double.isFinite(var6) && !(var6 < 0.0) && !(var6 > 1.0)) {
            bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv var8 = (bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv)this.bloobnbytwvofasuzco.get(var1);
            if (var8 != null && Math.abs(var8.gravity - var6) >= 1.0E-9) {
               this.bloobnbytwvofasuzco.remove(var1);
               var8 = null;
            }

            if (var8 != null) {
               brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var9 = var8.snapshot.estimate;
               if (var2 < var9.observedTick()) {
                  this.bloobnbytwvofasuzco.remove(var1);
                  var8 = null;
               } else {
                  if (var2 == var9.observedTick()) {
                     return var8.snapshot;
                  }

                  if (var9.position().subtract(var3).length() < 1.0E-8 && var9.onGround() == var5) {
                     return this.bzkstwxwvmfnbzwwxya(var1, var2);
                  }
               }
            }

            if (var8 == null && this.bloobnbytwvofasuzco.size() >= 64) {
               return null;
            } else {
               int var23 = var8 == null ? 0 : var2 - var8.snapshot.estimate.observedTick();
               boolean var10 = var8 != null
                  && var23 >= 1
                  && var23 <= 8
                  && Math.abs(var8.gravity - var6) < 1.0E-9
                  && var3.subtract(var8.snapshot.estimate.position()).length() <= 16.0;
               int var11 = var5 ? 0 : (var10 && !var8.snapshot.estimate.onGround() ? var8.snapshot.airSamples + 1 : 1);
               int var12 = var5 ? (var10 && var8.snapshot.estimate.onGround() ? var8.snapshot.estimate.samples() + 1 : 1) : var11;
               brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var13 = var10 && var5 && var8.snapshot.estimate.onGround()
                  ? var3.subtract(var8.snapshot.estimate.position()).scale(1.0 / var23)
                  : (
                     var10 && !var5 && !var8.snapshot.estimate.onGround()
                        ? bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv(var3.subtract(var8.snapshot.estimate.position()), var23, var6)
                        : bhnasapdcgqujnbpzuy.bzkrgkzvnfoefhxusxq
                  );
               brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var14 = bhnasapdcgqujnbpzuy.bzkrgkzvnfoefhxusxq;
               brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var15 = bhnasapdcgqujnbpzuy.bzkrgkzvnfoefhxusxq;
               int var16 = 0;
               if (var10 && !var5 && !var8.snapshot.estimate.onGround() && var8.snapshot.airSamples >= 2) {
                  brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var17 = var8.snapshot
                     .estimate
                     .position()
                     .add(bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr(var8.snapshot.estimate.velocity(), var23, var6));
                  var14 = var3.subtract(var17);
                  var15 = bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv(var14, var8.recentError);
                  var16 = var8.snapshot.comparisons + 1;
               } else if (var10 && var5 && var8.snapshot.estimate.onGround() && var8.snapshot.estimate.samples() >= 2) {
                  var14 = var3.subtract(var8.snapshot.estimate.position().add(var8.snapshot.estimate.velocity().scale(var23)));
                  var15 = bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv(var14, var8.recentError);
                  var16 = var8.snapshot.comparisons + 1;
               }

               double var24 = var15.length();
               double var19 = Math.max(0.0, Math.min(0.85, 0.35 + Math.min(8, var12) * 0.06 - var24 * 0.14));
               brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var21 = new brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw(
                  var3, var13, var4, var5, var2, var12, var24, var19, !var5 && var11 >= 3 && var16 >= 1
               );
               bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr var22 = new bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr(
                  var21, var14, Math.max(1, var23), var11, var16, var15
               );
               this.bloobnbytwvofasuzco.put(var1, new bhnasapdcgqujnbpzuy.bkctflqpmnptkckehdv(var22, var6, var14));
               return var22;
            }
         } else {
            this.bloobnbytwvofasuzco.remove(var1);
            return null;
         }
      }
   }

   private record bkctflqpmnptkckehdv(bhnasapdcgqujnbpzuy.benumylyzzmtucdkghr snapshot, double gravity, brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq recentError) {
   }
}
