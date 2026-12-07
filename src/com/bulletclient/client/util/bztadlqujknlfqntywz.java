package com.bulletclient.client.util;

public final class bztadlqujknlfqntywz {
   private bztadlqujknlfqntywz() {
   }

   public static int bkctflqpmnptkckehdv(int var0, bztadlqujknlfqntywz.bkctflqpmnptkckehdv[] var1, boolean var2) {
      if (var1 != null && var1.length == 9 && var0 >= 0 && var0 <= 8) {
         int var3 = -1;
         double var4 = -1.0;
         double var6 = -1.0;

         for (int var8 = 0; var8 < 9; var8++) {
            bztadlqujknlfqntywz.bkctflqpmnptkckehdv var9 = var1[var8];
            if (var9 != null
               && var9.usable
               && (var9.sword || var2 && var9.axe)
               && Double.isFinite(var9.damage)
               && Double.isFinite(var9.speed)
               && !(var9.damage <= 0.0)
               && !(var9.speed <= 0.0)
               && var9.sharpness >= 0) {
               double var10 = var9.damage + (var9.sharpness > 0 ? 0.5 * var9.sharpness + 0.5 : 0.0);
               double var12 = var10 * var9.speed;
               if (Double.isFinite(var12) && (var12 > var4 || var12 == var4 && (var10 > var6 || var10 == var6 && var8 == var0))) {
                  var3 = var8;
                  var4 = var12;
                  var6 = var10;
               }
            }
         }

         return var3;
      } else {
         return -1;
      }
   }

   public record bkctflqpmnptkckehdv(boolean sword, boolean axe, double damage, double speed, int sharpness, boolean usable) {
   }
}
