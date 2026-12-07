package com.bulletclient.client.util;

import java.util.List;

public final class bbrhegaptrijiyhlren {
   private bbrhegaptrijiyhlren() {
   }

   public static int bkctflqpmnptkckehdv(int var0, List<bbrhegaptrijiyhlren.bkctflqpmnptkckehdv> var1) {
      if (var1 == null) {
         return -1;
      } else {
         bbrhegaptrijiyhlren.bkctflqpmnptkckehdv var2 = null;

         for (bbrhegaptrijiyhlren.bkctflqpmnptkckehdv var4 : var1) {
            if (var4 != null
               && var4.slot() >= 0
               && var4.slot() < 9
               && Double.isFinite(var4.predictedDamage())
               && !(var4.predictedDamage() <= 0.0)
               && (
                  var2 == null
                     || var4.predictedDamage() > var2.predictedDamage()
                     || var4.predictedDamage() == var2.predictedDamage()
                        && (var4.slot() == var0 && var2.slot() != var0 || var2.slot() != var0 && var4.slot() < var2.slot())
               )) {
               var2 = var4;
            }
         }

         return var2 == null ? -1 : var2.slot();
      }
   }

   public record bkctflqpmnptkckehdv(int slot, double predictedDamage) {
   }
}
