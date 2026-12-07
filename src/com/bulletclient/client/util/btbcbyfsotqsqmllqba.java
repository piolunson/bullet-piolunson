package com.bulletclient.client.util;

public final class btbcbyfsotqsqmllqba {
   public static final int bvzueamikxeaudybota = 40;
   private static final double brolpfrbpdxupezmkfr = 0.98F;
   private static final double borxddrwffjvytvwftf = 0.003;
   public static final btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv buprbnyhedvsnqbcwvm = new btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv(Integer.MAX_VALUE, Double.NaN);

   private btbcbyfsotqsqmllqba() {
   }

   public static btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv bygcbzhhqfasvdhrspw(double var0, double var2) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && !(var2 <= 0.0)) {
         double var4 = 0.0;
         double var6 = var0;

         for (int var8 = 1; var8 <= 40; var8++) {
            if (Math.abs(var6) < 0.003) {
               var6 = 0.0;
            }

            var4 += var6;
            if (!Double.isFinite(var4)) {
               return buprbnyhedvsnqbcwvm;
            }

            if (var6 < 0.0) {
               return new btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv(var8, var4);
            }

            var6 = (var6 - var2) * 0.98F;
            if (!Double.isFinite(var6)) {
               return buprbnyhedvsnqbcwvm;
            }
         }

         return buprbnyhedvsnqbcwvm;
      } else {
         return buprbnyhedvsnqbcwvm;
      }
   }

   public static btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv bmmkgxmjvlxlvmqsszn(double var0, double var2) {
      return Double.isFinite(var0) && var0 > 1.0E-5 ? bygcbzhhqfasvdhrspw(var0, var2) : buprbnyhedvsnqbcwvm;
   }

   public static btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv bsxubcxqdnuuobulofm(double var0, double var2, int var4) {
      if (var4 >= 0 && var4 <= 40) {
         btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv var5 = bmmkgxmjvlxlvmqsszn(var0, var2);
         return var5.known() && var5.ticks() + var4 <= 40
            ? new btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv(var5.ticks() + var4, var5.eyeRise())
            : buprbnyhedvsnqbcwvm;
      } else {
         return buprbnyhedvsnqbcwvm;
      }
   }

   public static boolean buyqnnfipfccvsmjvwp(int var0, int var1, int var2) {
      return bvvjsfohvxmiundfxqx(var0, var1, var2, false);
   }

   public static boolean bvvjsfohvxmiundfxqx(int var0, int var1, int var2, boolean var3) {
      return var2 >= 0 && var0 > 0 && var1 > 0 && var1 <= 40 && var0 <= var1 - (var3 ? 1 : 0) && var0 >= var1 - var2;
   }

   public record bkctflqpmnptkckehdv(int ticks, double eyeRise) {
      public boolean known() {
         return this.ticks >= 1 && this.ticks <= 40 && Double.isFinite(this.eyeRise);
      }
   }
}
