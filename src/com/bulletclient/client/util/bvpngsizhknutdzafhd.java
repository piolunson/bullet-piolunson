package com.bulletclient.client.util;

import java.util.Objects;
import java.util.UUID;

public final class bvpngsizhknutdzafhd {
   public static final long booltvogwfbgpgjqitj = 100000000L;
   private static final double bmvziwrzescfdjzmcia = 0.02;
   private static final double bbbjzuybhmaczlsrmns = 0.05;

   private bvpngsizhknutdzafhd() {
   }

   public static boolean beoczkrztkeqinsydnn(String var0) {
      return "Dynamic".equals(var0) || "Repel".equals(var0);
   }

   public static boolean bkctflqpmnptkckehdv(bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var0, bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var1) {
      return var0 != null && var1 != null && var0.route() == var1.route() && var0.level() == var1.level() && var0.actor() == var1.actor();
   }

   public static boolean benumylyzzmtucdkghr(bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var0, bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var1) {
      return bkctflqpmnptkckehdv(var0, var1)
         && Objects.equals(var0.mode(), var1.mode())
         && var0.target() == var1.target()
         && Objects.equals(var0.targetId(), var1.targetId());
   }

   public static bvpngsizhknutdzafhd.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bvpngsizhknutdzafhd.bfxqezogxjgsojjjzvw var0) {
      if (var0 == null) {
         return new bvpngsizhknutdzafhd.benumylyzzmtucdkghr(null, null, 0L, false, 0L);
      } else {
         bvpngsizhknutdzafhd.bkctflqpmnptkckehdv var1 = var0.context();
         bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx var2 = var0.tuning();
         bvpngsizhknutdzafhd.benumylyzzmtucdkghr var3 = new bvpngsizhknutdzafhd.benumylyzzmtucdkghr(var1, var2, var0.sampledAtNanos(), false, 0L);
         if (!var0.eligible()
            || var1 == null
            || !var1.valid()
            || var2 == null
            || !var2.valid()
            || !bkctflqpmnptkckehdv(
               var0.liveDistance(),
               var0.heldDistance(),
               var0.forecastLiveDistance(),
               var0.forecastHeldDistance(),
               var0.offset(),
               var0.forecastOffset(),
               var0.ownClosingDistance()
            )
            || var0.liveDistance() < 0.0
            || var0.heldDistance() < 0.0
            || var0.forecastLiveDistance() < 0.0
            || var0.forecastHeldDistance() < 0.0
            || var0.offset() < 0.0
            || var0.forecastOffset() < 0.0) {
            return var3;
         } else if (!(var0.offset() >= var2.maxOffset()) && !(var0.forecastOffset() >= var2.maxOffset())) {
            double var4 = Math.max(var0.offset(), var0.forecastOffset());
            if (var4 < 0.02 || var0.ownClosingDistance() < -0.02) {
               return var3;
            } else if (!(var0.heldDistance() + 0.02 < var0.liveDistance()) && !(var0.forecastHeldDistance() + 0.02 < var0.forecastLiveDistance())) {
               double var6 = var0.heldDistance() - var0.liveDistance();
               double var8 = var0.forecastHeldDistance() - var0.forecastLiveDistance();
               long var10;
               if ("Repel".equals(var1.mode())) {
                  if (Math.max(var6, var8) < 0.05 || var8 < 0.02) {
                     return var3;
                  }

                  var10 = Math.round(var2.maxDelayMillis());
               } else {
                  double var12 = bhcptxmfkkfatanvrjg(var4 / var2.maxOffset());
                  double var14 = bhcptxmfkkfatanvrjg((var0.heldDistance() - var0.forecastHeldDistance()) / 0.75);
                  double var16 = var12 * (1.0 - var14 * 0.75);
                  var10 = Math.round(var2.minDelayMillis() + (var2.maxDelayMillis() - var2.minDelayMillis()) * var16);
               }

               var10 = Math.max(Math.round(var2.minDelayMillis()), Math.min(Math.round(var2.maxDelayMillis()), var10));
               return new bvpngsizhknutdzafhd.benumylyzzmtucdkghr(var1, var2, var0.sampledAtNanos(), true, var10);
            } else {
               return var3;
            }
         } else {
            return var3;
         }
      }
   }

   private static double bhcptxmfkkfatanvrjg(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }

   private static boolean bkctflqpmnptkckehdv(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   public record benumylyzzmtucdkghr(
      bvpngsizhknutdzafhd.bkctflqpmnptkckehdv context, bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx tuning, long sampledAtNanos, boolean hold, long delayMillis
   ) {
      public boolean allows(String var1, Object var2, Object var3, bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx var4, long var5) {
         long var7 = var5 - this.sampledAtNanos;
         return this.hold
            && this.context != null
            && this.context.valid()
            && this.tuning != null
            && this.tuning.valid()
            && Objects.equals(this.context.mode(), var1)
            && this.context.route() == var2
            && this.context.level() == var3
            && this.tuning.equals(var4)
            && var7 >= 0L
            && var7 <= 100000000L;
      }
   }

   public record bfxqezogxjgsojjjzvw(
      bvpngsizhknutdzafhd.bkctflqpmnptkckehdv context,
      bvpngsizhknutdzafhd.bvvjsfohvxmiundfxqx tuning,
      long sampledAtNanos,
      double liveDistance,
      double heldDistance,
      double forecastLiveDistance,
      double forecastHeldDistance,
      double offset,
      double forecastOffset,
      double ownClosingDistance,
      boolean eligible
   ) {
   }

   public record bkctflqpmnptkckehdv(String mode, Object route, Object level, Object actor, Object target, UUID targetId) {
      public boolean valid() {
         return bvpngsizhknutdzafhd.beoczkrztkeqinsydnn(this.mode)
            && this.route != null
            && this.level != null
            && this.actor != null
            && this.target != null
            && this.actor != this.target
            && this.targetId != null;
      }
   }

   public record bvvjsfohvxmiundfxqx(double minDelayMillis, double maxDelayMillis, double combatRange, double maxOffset) {
      public boolean valid() {
         return bvpngsizhknutdzafhd.bkctflqpmnptkckehdv(this.minDelayMillis, this.maxDelayMillis, this.combatRange, this.maxOffset)
            && this.minDelayMillis >= 50.0
            && this.maxDelayMillis >= this.minDelayMillis
            && this.maxDelayMillis <= 300.0
            && this.combatRange > 0.0
            && this.combatRange <= 8.0
            && this.maxOffset > 0.0
            && this.maxOffset <= 1.5;
      }
   }
}
