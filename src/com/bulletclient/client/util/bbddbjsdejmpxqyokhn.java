package com.bulletclient.client.util;

public final class bbddbjsdejmpxqyokhn {
   private bbddbjsdejmpxqyokhn() {
   }

   public static bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(bbddbjsdejmpxqyokhn.bfxqezogxjgsojjjzvw var0) {
      if (var0 != null && var0.contextCurrent() && var0.cache() != null && Double.isFinite(var0.blockingDelayTicks()) && !(var0.blockingDelayTicks() < 0.0)) {
         bbddbjsdejmpxqyokhn.benumylyzzmtucdkghr var1 = var0.observation();
         if (var1 == null || var1.continuousUseTicks() >= 0 && var1.ageTicks() >= 0) {
            if (!var0.usingFlag()) {
               return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NOT_USING;
            } else if (!var0.activeHandBlocks()) {
               return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NOT_BLOCKING;
            } else if (var0.cache() == bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING) {
               if (var0.nativeUseTicks() < 0) {
                  return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN;
               } else if (var0.nativeUseTicks() < var0.blockingDelayTicks()) {
                  return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.WARMUP;
               } else {
                  return var0.nativeBlockingReady() ? bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NATIVE_READY : bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN;
               }
            } else if (var1 == null || !var1.identityCurrent() || var1.ageTicks() != 0) {
               return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN;
            } else {
               return var1.continuousUseTicks() >= var0.blockingDelayTicks()
                  ? bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY
                  : bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.WARMUP;
            }
         } else {
            return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN;
         }
      } else {
         return bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN;
      }
   }

   public record benumylyzzmtucdkghr(boolean identityCurrent, int continuousUseTicks, int ageTicks) {
   }

   public record bfxqezogxjgsojjjzvw(
      boolean contextCurrent,
      boolean usingFlag,
      boolean activeHandBlocks,
      bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv cache,
      boolean nativeBlockingReady,
      int nativeUseTicks,
      double blockingDelayTicks,
      bbddbjsdejmpxqyokhn.benumylyzzmtucdkghr observation
   ) {
   }

   public static enum bkctflqpmnptkckehdv {
      MATCHING,
      EMPTY,
      STALE;
   }

   public static enum bvvjsfohvxmiundfxqx {
      NATIVE_READY,
      RECOVERED_READY,
      WARMUP,
      NOT_USING,
      NOT_BLOCKING,
      UNKNOWN;
   }
}
