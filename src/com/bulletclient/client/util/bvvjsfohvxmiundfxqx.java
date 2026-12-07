package com.bulletclient.client.util;

public final class bvvjsfohvxmiundfxqx {
   public static final int btxvpnzmffsntvrebbf = 50;
   public static final long bfhhbqyviyzyvxufqkq = 30000000000L;
   public static final long bxgeoelzaqnrzhveoho = 90000000000L;
   private static final int bescikyqsroatvcfhyq = 250;
   private static final int binzytpoazjojqrmjbn = 20;
   private static final long bchbzrownrmjgxybkep = 1000000000L;
   private int boyzodthemvaaxdmloe = -1;
   private int bxkgynrnkzxxvwadfhe = -1;
   private int bkfxnxyydyfpstpnfmr;
   private boolean brubsneqkbafozcffnt;
   private boolean btxzjmkofkqvpgoikrf;
   private long btqwjdrpehhgaescaac;
   private boolean bzbeljdypwhbpqevnst;
   private long bgsyhflntqlstbqbhuy;
   private boolean biprhbvgrjgzfypiuag;
   private long bjsaolcrqagbrjecynd;

   public synchronized void boajqhetppfjbrcioxp() {
      this.brubsneqkbafozcffnt = true;
      this.btxzjmkofkqvpgoikrf = false;
   }

   public synchronized int bkctflqpmnptkckehdv(int var1, int var2, boolean var3, long var4) {
      if (var3) {
         this.brubsneqkbafozcffnt = true;
         this.btxzjmkofkqvpgoikrf = false;
      } else if (!this.btxzjmkofkqvpgoikrf) {
         this.btxzjmkofkqvpgoikrf = true;
         this.btqwjdrpehhgaescaac = var4;
      }

      boolean var6 = var1 != this.bxkgynrnkzxxvwadfhe;
      this.bxkgynrnkzxxvwadfhe = var1;
      if (var1 <= 0) {
         return 0;
      } else {
         if (this.brubsneqkbafozcffnt && (var3 || var4 - this.btqwjdrpehhgaescaac < 90000000000L)) {
            this.bkfxnxyydyfpstpnfmr = Math.min(this.bkfxnxyydyfpstpnfmr, blklinadntqrwjehngz(this.boyzodthemvaaxdmloe, var2));
            long var7 = var1 + 20L - var2;
            boolean var9 = this.biprhbvgrjgzfypiuag && var4 - this.bjsaolcrqagbrjecynd >= 30000000000L;
            if ((var6 || var9) && var7 > 0L) {
               long var10 = (var7 + 50L - 1L) / 50L * 50L;
               this.bkfxnxyydyfpstpnfmr = (int)Math.max(0L, this.bkfxnxyydyfpstpnfmr - var10);
               this.biprhbvgrjgzfypiuag = true;
               this.bjsaolcrqagbrjecynd = var4;
            }
         } else {
            this.boyzodthemvaaxdmloe = var1;
            this.bkfxnxyydyfpstpnfmr = blklinadntqrwjehngz(this.boyzodthemvaaxdmloe, var2);
            this.brubsneqkbafozcffnt = false;
         }

         return this.bbjgobfpasslrdnzxnz(var4);
      }
   }

   public synchronized void bcrjzecsrhrdfmjliwi(long var1) {
      this.bzbeljdypwhbpqevnst = true;
      this.bgsyhflntqlstbqbhuy = var1 + 1000000000L;
   }

   public synchronized int bbjgobfpasslrdnzxnz(long var1) {
      if (this.bzbeljdypwhbpqevnst && var1 - this.bgsyhflntqlstbqbhuy < 0L) {
         return 0;
      } else {
         this.bzbeljdypwhbpqevnst = false;
         return this.bkfxnxyydyfpstpnfmr;
      }
   }

   public synchronized void bobwzwehhhdsnmvhjhg() {
      this.boyzodthemvaaxdmloe = -1;
      this.bxkgynrnkzxxvwadfhe = -1;
      this.bkfxnxyydyfpstpnfmr = 0;
      this.brubsneqkbafozcffnt = false;
      this.btxzjmkofkqvpgoikrf = false;
      this.btqwjdrpehhgaescaac = 0L;
      this.bzbeljdypwhbpqevnst = false;
      this.bgsyhflntqlstbqbhuy = 0L;
      this.biprhbvgrjgzfypiuag = false;
      this.bjsaolcrqagbrjecynd = 0L;
   }

   private static int blklinadntqrwjehngz(int var0, int var1) {
      if (var0 <= 0) {
         return 0;
      } else {
         long var2 = (long)var1 - var0 - 20L;
         long var4 = Math.max(0L, Math.min(250L, var2));
         return (int)(var4 / 50L) * 50;
      }
   }
}
