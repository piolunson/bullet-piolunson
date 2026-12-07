package com.bulletclient.client.util;

import java.util.function.IntBinaryOperator;

public final class byudropmznhzihcmxjt {
   public static final int borumqzuzzkgjppivog = Integer.MIN_VALUE;

   private byudropmznhzihcmxjt() {
   }

   public static int bkctflqpmnptkckehdv(byudropmznhzihcmxjt.bkctflqpmnptkckehdv var0, int var1, int var2) {
      int var3 = var0.bekojfbgwtaepmklxhk(var1, var2);
      if (var3 == Integer.MIN_VALUE) {
         return Integer.MIN_VALUE;
      } else {
         int var4 = 0;

         for (int var5 = 0; var5 < 32; var5++) {
            long var6 = (long)var3 - var5;
            if (var6 < -2147483648L) {
               return Integer.MIN_VALUE;
            }

            bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv var8 = var0.bimobfjadcpavqmkrgb(var1, (int)var6, var2);
            if (var8 == bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.UNKNOWN) {
               return Integer.MIN_VALUE;
            }

            var4 = var8 == bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL ? var4 + 1 : 0;
            if (var4 == 3) {
               return (int)var6 + 2;
            }
         }

         return Integer.MIN_VALUE;
      }
   }

   public static int bkctflqpmnptkckehdv(IntBinaryOperator var0, int var1, int var2) {
      int var3 = Integer.MAX_VALUE;

      for (int var7 : new int[]{-16, 0, 16}) {
         for (int var11 : new int[]{-16, 0, 16}) {
            long var12 = (long)var1 + var7;
            long var14 = (long)var2 + var11;
            if (var12 < -2147483648L || var12 > 2147483647L || var14 < -2147483648L || var14 > 2147483647L) {
               return Integer.MIN_VALUE;
            }

            int var16 = var0.applyAsInt((int)var12, (int)var14);
            if (var16 == Integer.MIN_VALUE) {
               return Integer.MIN_VALUE;
            }

            var3 = Math.min(var3, var16);
         }
      }

      return var3;
   }

   public static int benumylyzzmtucdkghr(byudropmznhzihcmxjt.bkctflqpmnptkckehdv var0, int var1, int var2) {
      return bkctflqpmnptkckehdv((var1x, var2x) -> bkctflqpmnptkckehdv(var0, var1x, var2x), var1, var2);
   }

   public static boolean brdmrfeixepxqautxdi(int var0, int var1, int var2) {
      return var1 != Integer.MIN_VALUE && (long)var1 - var0 >= Math.max(4, Math.min(32, var2));
   }

   public interface bkctflqpmnptkckehdv {
      int bekojfbgwtaepmklxhk(int var1, int var2);

      bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv bimobfjadcpavqmkrgb(int var1, int var2, int var3);
   }
}
