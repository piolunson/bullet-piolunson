package com.bulletclient.client.util;

public final class bucoluonrhhcgfjnzzy {
   private int bvrflaadeltlcvthbfz;
   private long bmbwforduqcypukkqcy;
   private long banjquemrdstwsedtgx;
   private boolean bhksfzynmrmvxegxhui;

   public void tick() {
      if (this.bvrflaadeltlcvthbfz < Integer.MAX_VALUE) {
         this.bvrflaadeltlcvthbfz++;
      }
   }

   public void bxchgglfuquhpchhwhf(int var1) {
      this.bvrflaadeltlcvthbfz = 0;
      this.bmbwforduqcypukkqcy = Math.max(0L, var1) * 1000000L;
      this.bhksfzynmrmvxegxhui = false;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bvrflaadeltlcvthbfz = Integer.MAX_VALUE;
      this.bmbwforduqcypukkqcy = 0L;
      this.bhksfzynmrmvxegxhui = false;
   }

   public boolean bkctflqpmnptkckehdv(int var1, int var2, int var3, long var4) {
      long var6 = Math.max(0L, (long)var1 - this.bvrflaadeltlcvthbfz);
      long var8 = Math.max(var6, Math.max(0L, var3));
      long var10 = var8 * 50000000L;
      long var12 = this.bhksfzynmrmvxegxhui ? Math.max(var10, Math.max(0L, this.banjquemrdstwsedtgx - var4)) : var10 + this.bmbwforduqcypukkqcy;
      return var12 <= Math.max(0L, var2) * 50000000L;
   }

   public boolean bvvjsfohvxmiundfxqx(int var1, long var2) {
      if (this.bvrflaadeltlcvthbfz < var1) {
         return false;
      } else {
         if (!this.bhksfzynmrmvxegxhui) {
            this.banjquemrdstwsedtgx = var2 + this.bmbwforduqcypukkqcy;
            this.bhksfzynmrmvxegxhui = true;
         }

         return var2 - this.banjquemrdstwsedtgx >= 0L;
      }
   }
}
