package com.bulletclient.client.util;

import java.util.List;

public final class bdweqfedteebsuatzjt {
   private bdweqfedteebsuatzjt() {
   }

   public static int bkctflqpmnptkckehdv(int var0, double var1, boolean var3, double var4, int var6, List<bdweqfedteebsuatzjt.bkctflqpmnptkckehdv> var7) {
      if (var7 != null && Double.isFinite(var1) && !(var1 < 0.0) && Double.isFinite(var4) && !(var4 < 0.0) && var6 >= 0 && var6 <= 255) {
         double var8 = var1 * (1.0 + var4 / 100.0);
         bdweqfedteebsuatzjt.bkctflqpmnptkckehdv var10 = null;

         for (bdweqfedteebsuatzjt.bkctflqpmnptkckehdv var12 : var7) {
            if (var12 != null
               && var12.slot() >= 0
               && var12.slot() < 9
               && var12.slot() != var0
               && var12.breachLevel() >= var6
               && var12.breachLevel() <= 255
               && Double.isFinite(var12.predictedDamage())
               && !(var12.predictedDamage() <= 0.0)
               && (!var3 || !(var12.predictedDamage() <= var8))
               && (
                  var10 == null
                     || var12.predictedDamage() > var10.predictedDamage()
                     || var12.predictedDamage() == var10.predictedDamage()
                        && (var12.breachLevel() > var10.breachLevel() || var12.breachLevel() == var10.breachLevel() && var12.slot() < var10.slot())
               )) {
               var10 = var12;
            }
         }

         return var10 == null ? -1 : var10.slot();
      } else {
         return -1;
      }
   }

   public record bkctflqpmnptkckehdv(int slot, int breachLevel, double predictedDamage) {
   }
}
