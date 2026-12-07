package com.bulletclient.client.util;

public final class bzbmsbaqeuepsmaowih {
   private static final long bjuiluqsdcmwjqjzepg = 200L;
   private int bfprzhzshylqwyqxjbm;
   private int bwyuxkzctdhlndkkckz;
   private long bpvwvzatvtiviamcpkr;

   public void bxchgglfuquhpchhwhf(int var1) {
      this.bfprzhzshylqwyqxjbm = this.bwyuxkzctdhlndkkckz = brlqdiqbzxptcpxnwgb(var1);
      this.bpvwvzatvtiviamcpkr = 0L;
   }

   public boolean bssjifcbliuubueddkh(int var1, long var2) {
      int var4 = brlqdiqbzxptcpxnwgb(var1);
      if (var4 != this.bwyuxkzctdhlndkkckz) {
         this.bwyuxkzctdhlndkkckz = var4;
         this.bpvwvzatvtiviamcpkr = var2;
         return false;
      } else if (this.bwyuxkzctdhlndkkckz != this.bfprzhzshylqwyqxjbm && var2 - this.bpvwvzatvtiviamcpkr >= 200L) {
         this.bfprzhzshylqwyqxjbm = this.bwyuxkzctdhlndkkckz;
         return true;
      } else {
         return false;
      }
   }

   private static int brlqdiqbzxptcpxnwgb(int var0) {
      return Math.max(0, Math.min(255, var0));
   }
}
