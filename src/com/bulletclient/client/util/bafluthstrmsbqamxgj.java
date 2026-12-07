package com.bulletclient.client.util;

public final class bafluthstrmsbqamxgj {
   private long bpwfeauhnihadlozqrc;
   private long bzauluegtcnhuizglru;
   private long bwzfxustvhewnvpbeen;

   public synchronized void batqmzqcbmuzfjtbnmu(long var1, long var3) {
      if (this.byrvqokxuminwmkfmqs(var1)) {
         this.bwzfxustvhewnvpbeen = var1;
         long var5 = System.nanoTime();
         if (var1 + bzujzkwqutjsgvveokp(var3, var5) > this.bmthgmwfgwnulgfkqus(var5)) {
            this.bpwfeauhnihadlozqrc = var1;
            this.bzauluegtcnhuizglru = var3;
         }
      }
   }

   synchronized boolean byrvqokxuminwmkfmqs(long var1) {
      return var1 > 0L && var1 >= this.bwzfxustvhewnvpbeen;
   }

   synchronized void bixuykhuwvjsdcaxaeb(long var1) {
      this.bwzfxustvhewnvpbeen = Math.max(this.bwzfxustvhewnvpbeen, var1);
   }

   synchronized long bysnnkagepfixpyfgfi() {
      return this.bwzfxustvhewnvpbeen;
   }

   public synchronized long bbddbjsdejmpxqyokhn() {
      return this.bmthgmwfgwnulgfkqus(System.nanoTime());
   }

   private long bmthgmwfgwnulgfkqus(long var1) {
      return this.bpwfeauhnihadlozqrc == 0L ? 0L : this.bpwfeauhnihadlozqrc + bzujzkwqutjsgvveokp(this.bzauluegtcnhuizglru, var1);
   }

   public static long bjiyifoxqitfnmmvpoz(long var0) {
      return bzujzkwqutjsgvveokp(var0, System.nanoTime());
   }

   private static long bzujzkwqutjsgvveokp(long var0, long var2) {
      long var4 = Math.max(0L, var2 - var0);
      return (var4 + 999999999L) / 1000000000L;
   }
}
