package com.bulletclient.client.util;

import java.util.List;

public final class bznjkhxptcwqfojfnmk {
   public static boolean bxqegnymqbwnrqvpjqo(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var2 >= 0.0 && var0 >= 1.0 && var0 > var2 * 1.1;
   }

   private bznjkhxptcwqfojfnmk() {
   }

   public static double bkctflqpmnptkckehdv(double var0, List<bznjkhxptcwqfojfnmk.benumylyzzmtucdkghr> var2) {
      if (Double.isFinite(var0) && var2 != null) {
         double var3 = 0.0;
         double var5 = 0.0;
         double var7 = 1.0;

         for (bznjkhxptcwqfojfnmk.benumylyzzmtucdkghr var10 : var2) {
            if (var10 == null || var10.operation() == null || !Double.isFinite(var10.amount())) {
               return Double.NaN;
            }

            switch (var10.operation()) {
               case ADD_VALUE:
                  var3 += var10.amount();
                  break;
               case ADD_MULTIPLIED_BASE:
                  var5 += var10.amount();
                  break;
               case ADD_MULTIPLIED_TOTAL:
                  var7 *= 1.0 + var10.amount();
            }
         }

         double var11 = (var0 + var3) * (1.0 + var5) * var7;
         return Double.isFinite(var11) ? var11 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   public static float bkctflqpmnptkckehdv(int var0, double var1, float var3, int var4) {
      if (var0 >= 0 && var4 >= 0 && Double.isFinite(var1) && !(var1 <= 0.0) && Float.isFinite(var3)) {
         float var5 = (float)(20.0 / var1);
         return Float.isFinite(var5) && !(var5 <= 0.0F) ? Math.clamp((var0 + var3 + var4) / var5, 0.0F, 1.0F) : Float.NaN;
      } else {
         return Float.NaN;
      }
   }

   public static double bkctflqpmnptkckehdv(double var0, boolean var2, int var3) {
      if (!Double.isFinite(var0) || var0 < 0.0 || var3 < 0) {
         return Double.NaN;
      } else if (!var2 && !(var0 <= 1.5)) {
         double var4 = var0 <= 3.0 ? 4.0 * var0 : (var0 <= 8.0 ? 12.0 + 2.0 * (var0 - 3.0) : 22.0 + var0 - 8.0);
         double var6 = var4 + 0.5 * var3 * var0;
         return Double.isFinite(var6) ? var6 : Double.NaN;
      } else {
         return 0.0;
      }
   }

   public static int bkctflqpmnptkckehdv(int var0, List<bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv> var1, double var2) {
      if (var1 != null && Double.isFinite(var2) && !(var2 < 0.0)) {
         bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv var4 = null;
         bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv var5 = null;

         for (bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv var7 : var1) {
            if (var7 != null && var7.slot() >= 0 && var7.slot() <= 8 && Double.isFinite(var7.damage()) && !(var7.damage() <= 0.0)) {
               if (var7.slot() == var0) {
                  var4 = var7;
               }

               if (var5 == null
                  || var7.damage() > var5.damage() + 1.0E-6
                  || Math.abs(var7.damage() - var5.damage()) <= 1.0E-6 && (var7.slot() == var0 || var5.slot() != var0 && var7.slot() < var5.slot())) {
                  var5 = var7;
               }
            }
         }

         if (var5 == null) {
            return -1;
         } else {
            return var4 != null && var4.damage() * (1.0 + var2) >= var5.damage() ? var4.slot() : var5.slot();
         }
      } else {
         return -1;
      }
   }

   public record benumylyzzmtucdkghr(double amount, bznjkhxptcwqfojfnmk.bfxqezogxjgsojjjzvw operation) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      ADD_VALUE,
      ADD_MULTIPLIED_BASE,
      ADD_MULTIPLIED_TOTAL;
   }

   public record bkctflqpmnptkckehdv(int slot, double damage) {
   }
}
