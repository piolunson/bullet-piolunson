package com.bulletclient.client.util;

import java.util.List;

public final class bukivcxuiijvocurgwn {
   public static final double buwsswkfyhahilkhksp = 4.5;
   private static final double bxltpvenhfhxhkcegdf = 0.08;

   private bukivcxuiijvocurgwn() {
   }

   public static double bhvdvppnlbjgaonttre(double var0, double var2, double var4) {
      if (buildzptucejjuytrjl(var0, var2) && Double.isFinite(var4) && !(var4 < 2.0) && !(var4 > 4.5)) {
         double var6 = Math.min(var2, var4);
         return var6 >= var0 ? var6 : 0.0;
      } else {
         return 0.0;
      }
   }

   public static boolean bylqppvrivjcegolaag(double var0, double var2, double var4) {
      return buildzptucejjuytrjl(var2, var4) && Double.isFinite(var0) && var0 >= var2 && var0 <= var4;
   }

   public static int biwzzcptwarlwsbpttu(List<bukivcxuiijvocurgwn.bkctflqpmnptkckehdv> var0) {
      int var1 = -1;
      double var2 = -1.0;
      if (var0 == null) {
         return var1;
      } else {
         for (bukivcxuiijvocurgwn.bkctflqpmnptkckehdv var5 : var0) {
            if (var5 != null
               && var5.slot() >= 0
               && var5.slot() <= 8
               && Double.isFinite(var5.damage())
               && !(var5.damage() <= 0.0)
               && (var1 < 0 || var5.damage() > var2 + 0.08)) {
               var1 = var5.slot();
               var2 = var5.damage();
            }
         }

         return var1;
      }
   }

   private static boolean buildzptucejjuytrjl(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var0 >= 0.0 && var2 >= var0 && var2 > 0.0 && var2 <= 64.0;
   }

   public record bkctflqpmnptkckehdv(int slot, double damage) {
   }
}
