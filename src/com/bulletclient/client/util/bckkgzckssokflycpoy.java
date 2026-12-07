package com.bulletclient.client.util;

import java.util.function.Function;

public final class bckkgzckssokflycpoy {
   public static final int btwrkwwwdvujacnzjxo = 8;

   private bckkgzckssokflycpoy() {
   }

   public static bbcnwnsagshdshpfueg.benumylyzzmtucdkghr[] bsxubcxqdnuuobulofm(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var6 - var0;
      double var14 = var8 - var2;
      double var16 = var10 - var4;
      if (Double.isFinite(var0 + var2 + var4 + var6 + var8 + var10) && !(var12 <= 0.0) && !(var14 <= 0.0) && !(var16 <= 0.0)) {
         double var18 = (var0 + var6) * 0.5;
         double var20 = (var4 + var10) * 0.5;
         double var22 = Math.min(0.1, var12 * 0.25);
         double var24 = Math.min(0.1, var16 * 0.25);
         return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr[]{
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var18, var2 + var14 * 0.5, var20),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var18, var2 + var14 * 0.85, var20),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var18, var2 + var14 * 0.65, var20),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var18, var2 + var14 * 0.3, var20),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var0 + var22, var2 + var14 * 0.55, var20),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var6 - var22, var2 + var14 * 0.55, var20),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var18, var2 + var14 * 0.55, var4 + var24),
            new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var18, var2 + var14 * 0.55, var10 - var24)
         };
      } else {
         return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr[0];
      }
   }

   public static bckkgzckssokflycpoy.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr[] var0, int var1, Function<bbcnwnsagshdshpfueg.benumylyzzmtucdkghr, bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv> var2
   ) {
      if (var0 != null && var0.length != 0) {
         var1 = Math.clamp(var1, 0, var0.length - 1);

         for (int var3 = 0; var3 < var0.length; var3++) {
            int var4 = var3 == 0 ? var1 : (var3 <= var1 ? var3 - 1 : var3);
            bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var5 = var0[var4];
            if (var5 != null && var5.finite()) {
               bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var6 = (bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv)var2.apply(var5);
               if (var6 != null) {
                  return new bckkgzckssokflycpoy.bkctflqpmnptkckehdv(var4, var6);
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public record bkctflqpmnptkckehdv(int index, bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv solution) {
   }
}
