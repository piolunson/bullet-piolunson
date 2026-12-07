package com.bulletclient.client.util;

public final class brlqdiqbzxptcpxnwgb {
   private brlqdiqbzxptcpxnwgb() {
   }

   public static brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv bqvfnbleutdmpguxhqn(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Double.isFinite(var6)
         && Double.isFinite(var8)
         && Double.isFinite(var10)
         && !(var2 <= 0.0)
         && !(var4 <= 0.0)
         && !(var6 <= 0.0)) {
         double var12 = Math.max(0.0, var0);
         double var14 = Math.max(1.0, var8);
         double var16 = Math.max(1.0, var10);
         if (var12 > var14 + var16) {
            return new brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv(0.0, 0.0, 0.0, 0.0);
         } else {
            double var18;
            double var20;
            if (var12 < var14) {
               double var22 = var12 / var14;
               var18 = var2 * Math.sin(var22 * Math.PI * 0.5);
               double var24 = Math.clamp(var22 / 0.24, 0.0, 1.0);
               var20 = var24 * var24 * (3.0 - 2.0 * var24);
            } else {
               double var26 = Math.clamp((var12 - var14) / var16, 0.0, 1.0);
               double var28 = var26 * var26 * (3.0 - 2.0 * var26);
               var18 = var2 * (1.0 + 0.14 * var28);
               var20 = 1.0 - var28;
            }

            double var27 = var4 * (0.82 + 0.18 * Math.sin(Math.PI * Math.clamp(var12 / (var14 + var16), 0.0, 1.0)));
            return new brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv(var18, var27, var20, var6 * var20);
         }
      } else {
         return new brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv(0.0, 0.0, 0.0, 0.0);
      }
   }

   public record bkctflqpmnptkckehdv(double radius, double thickness, double alpha, double strength) {
   }
}
