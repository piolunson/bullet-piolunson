package com.bulletclient.client.util;

public final class btaeezyvjthnyopwyhc {
   private static final btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv bxalqbvpcraqjlhweyk = new btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv(
      false, false, false, false, 0.0, 0.0
   );

   private btaeezyvjthnyopwyhc() {
   }

   public static btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv benumylyzzmtucdkghr(double var0, double var2, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (Double.isFinite(var0) && Double.isFinite(var2)) {
         int var8 = (var6 ? 1 : 0) - (var7 ? 1 : 0);
         int var9 = (var4 ? 1 : 0) - (var5 ? 1 : 0);
         if (var8 == 0 && var9 == 0) {
            return bxalqbvpcraqjlhweyk;
         } else {
            double var10 = Math.toRadians(var0);
            double var12 = Math.sin(var10);
            double var14 = Math.cos(var10);
            double var16 = var9 * -var12 + var8 * var14;
            double var18 = var9 * var14 + var8 * var12;
            double var20 = Math.toRadians(var2);
            double var22 = Math.sin(var20);
            double var24 = Math.cos(var20);
            double var26 = var16 * var24 + var18 * var22;
            double var28 = -var16 * var22 + var18 * var24;
            double var30 = Math.sqrt(var16 * var16 + var18 * var18);
            double var32 = 0.35 * var30;
            boolean var34 = var28 > var32;
            boolean var35 = var28 < -var32;
            boolean var36 = var26 > var32;
            boolean var37 = var26 < -var32;
            if (!var34 && !var35 && !var36 && !var37) {
               if (Math.abs(var28) >= Math.abs(var26)) {
                  var34 = var28 > 0.0;
                  var35 = !var34;
               } else {
                  var36 = var26 > 0.0;
                  var37 = !var36;
               }
            }

            int var38 = (var36 ? 1 : 0) - (var37 ? 1 : 0);
            int var39 = (var34 ? 1 : 0) - (var35 ? 1 : 0);
            double var40 = Math.sqrt(var38 * var38 + var39 * var39);
            return new btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv(
               var34, var35, var36, var37, (var38 * var24 - var39 * var22) / var40, (var38 * var22 + var39 * var24) / var40
            );
         }
      } else {
         return bxalqbvpcraqjlhweyk;
      }
   }

   public record bkctflqpmnptkckehdv(boolean forward, boolean backward, boolean left, boolean right, double worldX, double worldZ) {
   }
}
