package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntFunction;

public final class bvzgyzjmcuzfmfsvxpr<T> {
   private final List<bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv<T>> bfsnzomliegfesamhzo;
   private int bdkcyvtfndylczspiqg;
   private int bplidxkkkslbocpyssr = Integer.MIN_VALUE;
   private long bfmttmlutmggyfpkqhn;

   private bvzgyzjmcuzfmfsvxpr(List<bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv<T>> var1) {
      this.bfsnzomliegfesamhzo = List.copyOf(var1);
   }

   public static <T> bvzgyzjmcuzfmfsvxpr<T> bkctflqpmnptkckehdv(boolean var0, boolean var1, int var2, IntFunction<T> var3) {
      Objects.requireNonNull(var3);
      ArrayList var4 = new ArrayList(36);

      for (int var5 = 9; var5 <= 44; var5++) {
         if (benumylyzzmtucdkghr(var5, var0, var1, var2)) {
            Object var6 = var3.apply(var5);
            if (var6 != null) {
               var4.add(new bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv<>(var5, var6));
            }
         }
      }

      return new bvzgyzjmcuzfmfsvxpr<>(var4);
   }

   public static boolean benumylyzzmtucdkghr(int var0, boolean var1, boolean var2, int var3) {
      return var0 >= 9 && var0 <= 35 ? true : var1 && var0 >= 36 && var0 <= 44 && (!var2 || var0 != 36 + var3);
   }

   public static int bdejksrmwayuyclfdun(int var0) {
      if (var0 >= 9 && var0 <= 35) {
         return var0;
      } else {
         return var0 >= 36 && var0 <= 44 ? var0 - 36 : -1;
      }
   }

   public bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv<T> bbzzhrjaquwmebajxfo() {
      return this.bdkcyvtfndylczspiqg < this.bfsnzomliegfesamhzo.size()
         ? (bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv)this.bfsnzomliegfesamhzo.get(this.bdkcyvtfndylczspiqg)
         : null;
   }

   public int completed() {
      return this.bdkcyvtfndylczspiqg;
   }

   public boolean bqvfnbleutdmpguxhqn(long var1, int var3) {
      return this.bbzzhrjaquwmebajxfo() != null && (this.bdkcyvtfndylczspiqg == 0 || var1 >= this.bfmttmlutmggyfpkqhn) && var3 != this.bplidxkkkslbocpyssr;
   }

   public void bkctflqpmnptkckehdv(long var1, int var3, long var4) {
      if (!this.bqvfnbleutdmpguxhqn(var1, var3)) {
         throw new IllegalStateException("Drop is not ready");
      } else {
         this.bdkcyvtfndylczspiqg++;
         this.bplidxkkkslbocpyssr = var3;
         long var6 = Math.max(0L, var4);
         this.bfmttmlutmggyfpkqhn = var1 > Long.MAX_VALUE - var6 ? Long.MAX_VALUE : var1 + var6;
      }
   }

   public record bkctflqpmnptkckehdv<T>(int menuSlot, T snapshot) {
   }
}
