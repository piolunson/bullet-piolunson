package com.bulletclient.client.util;

import java.util.function.Predicate;
import java.util.function.ToLongFunction;

public final class bbawrqlcjharerstnpe<T> {
   private Object bqvfnbleutdmpguxhqn;
   private long bxiyzhumqyjxozybapl;
   private long bdyahiliggjjgxozbco;
   private long bcopvilhpdffixauecg;
   private T buhcjjoodkwxcatimnt;

   public void bfxqezogxjgsojjjzvw(Object var1, long var2) {
      this.bqvfnbleutdmpguxhqn = var1;
      this.bxiyzhumqyjxozybapl = var2;
      this.bdyahiliggjjgxozbco = var2 - 1L;
      this.buhcjjoodkwxcatimnt = null;
      this.bcopvilhpdffixauecg = 0L;
   }

   public T bkctflqpmnptkckehdv(Object var1, long var2, long var4, long var6, Iterable<? extends T> var8, ToLongFunction<T> var9, Predicate<T> var10) {
      if (this.bqvfnbleutdmpguxhqn != var1) {
         this.bfxqezogxjgsojjjzvw(var1, var2);
      }

      if (var1 != null && var6 > 0L) {
         var6 = Math.min(60000L, var6);

         for (Object var12 : var8) {
            if (var12 != null && var10.test(var12)) {
               long var13 = var9.applyAsLong(var12);
               if (var13 >= this.bxiyzhumqyjxozybapl && var13 > this.bdyahiliggjjgxozbco && var13 <= var2 && var2 - var13 <= var6) {
                  this.buhcjjoodkwxcatimnt = (T)var12;
                  this.bdyahiliggjjgxozbco = var13;
                  this.bcopvilhpdffixauecg = var4 - (var2 - var13) * 1000000L;
               }
            }
         }

         if (this.buhcjjoodkwxcatimnt != null) {
            long var16 = var4 - this.bcopvilhpdffixauecg;
            if (var16 < 0L || var16 > var6 * 1000000L) {
               this.buhcjjoodkwxcatimnt = null;
               return null;
            }

            if (var10.test(this.buhcjjoodkwxcatimnt)) {
               return this.buhcjjoodkwxcatimnt;
            }
         }

         return null;
      } else {
         this.buhcjjoodkwxcatimnt = null;
         return null;
      }
   }
}
