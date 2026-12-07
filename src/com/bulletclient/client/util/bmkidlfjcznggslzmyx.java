package com.bulletclient.client.util;

public final class bmkidlfjcznggslzmyx {
   private bmkidlfjcznggslzmyx() {
   }

   public static bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(bmkidlfjcznggslzmyx.bkctflqpmnptkckehdv var0) {
      if (var0 != null
         && var0.owned
         && var0.uniquePearl
         && var0.uniqueCorrection
         && var0.complete
         && var0.segments >= 2
         && var0.targetSamples >= 2
         && var0.endpointTick >= var0.launchTick
         && var0.removedTick >= var0.endpointTick
         && (long)var0.removedTick - var0.endpointTick <= 2L
         && var0.correctionTick >= var0.launchTick
         && Math.abs((long)var0.correctionTick - var0.removedTick) <= 2L
         && Math.abs((long)var0.targetTick - var0.correctionTick) <= 1L
         && bqxsflxqfxassmhtdkz(var0.correctionToTarget)
         && bqxsflxqfxassmhtdkz(var0.endpointToTarget)
         && bqxsflxqfxassmhtdkz(var0.correctionToEndpoint)
         && bqxsflxqfxassmhtdkz(var0.maxClosingPerTick)) {
         int var1 = Math.max(1, var0.removedTick - var0.endpointTick);
         if (var0.correctionToEndpoint > Math.min(8.0, var0.maxClosingPerTick * var1 + 1.0)) {
            return bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN;
         } else if (var0.receivedCrossing && var0.correctionToTarget <= 0.8) {
            return bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.OBSERVED_CONTACT;
         } else {
            return !var0.receivedCrossing && var0.correctionToTarget > 3.0 && var0.endpointToTarget > var0.maxClosingPerTick * var1 + 1.0
               ? bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.OBSERVED_MISS
               : bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN;
         }
      } else {
         return bsjkwhcsboophojdsub.bgwhwihbukxgcmfkmlw.UNKNOWN;
      }
   }

   private static boolean bqxsflxqfxassmhtdkz(double var0) {
      return Double.isFinite(var0) && var0 >= 0.0;
   }

   public record bkctflqpmnptkckehdv(
      boolean owned,
      boolean uniquePearl,
      boolean uniqueCorrection,
      boolean complete,
      int segments,
      int targetSamples,
      int launchTick,
      int endpointTick,
      int removedTick,
      int correctionTick,
      int targetTick,
      boolean receivedCrossing,
      double correctionToTarget,
      double endpointToTarget,
      double correctionToEndpoint,
      double maxClosingPerTick
   ) {
   }
}
