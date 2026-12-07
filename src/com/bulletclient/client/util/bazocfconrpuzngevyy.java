package com.bulletclient.client.util;

import java.util.List;

public final class bazocfconrpuzngevyy {
   public static final int btsixkooopmfexwjpho = 1;
   public static final int bhycolztplmzxgqgfco = 2;
   public static final int buupalkooazyyfqyjrp = Integer.MAX_VALUE;

   private bazocfconrpuzngevyy() {
   }

   public static boolean bztadlqujknlfqntywz(int var0, int var1) {
      return var0 >= 0 && var0 <= 100 && var1 >= 0 && var1 < 100 && var1 < var0;
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, double var3, boolean var5) {
      return var0 && var1 && !var5 && Double.isFinite(var3) && var3 >= 0.0 && var3 <= 1.0 && (!var2 || var3 >= 1.0);
   }

   public static int bkctflqpmnptkckehdv(boolean var0, boolean var1, int var2, int var3, List<bazocfconrpuzngevyy.bkctflqpmnptkckehdv> var4) {
      if (var0 && var1 && var2 >= 0 && var2 <= 8 && var3 >= 1 && var3 <= 4 && var4 != null) {
         int var5 = -1;
         int var6 = 0;

         for (bazocfconrpuzngevyy.bkctflqpmnptkckehdv var8 : var4) {
            if (var8 != null
               && var8.slot() >= 0
               && var8.slot() <= 8
               && var8.slot() != var2
               && var8.breachLevel() >= var3
               && var8.breachLevel() <= 255
               && (var8.breachLevel() > var6 || var8.breachLevel() == var6 && (var5 < 0 || var8.slot() < var5))) {
               var5 = var8.slot();
               var6 = var8.breachLevel();
            }
         }

         return var5;
      } else {
         return -1;
      }
   }

   public record bkctflqpmnptkckehdv(int slot, int breachLevel) {
   }
}
