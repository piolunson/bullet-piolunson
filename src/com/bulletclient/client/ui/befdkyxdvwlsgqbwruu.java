package com.bulletclient.client.ui;

public final class befdkyxdvwlsgqbwruu {
   public static final long bwybxxisdfdtvbytmft = 160L;
   public static final float blswqsnamozppvpimbw = 6.0F;

   private befdkyxdvwlsgqbwruu() {
   }

   public static long bqbzgavkvbetmivgtsf() {
      return System.nanoTime() / 1000000L;
   }

   public static float bqvfnbleutdmpguxhqn(float var0) {
      return Float.isFinite(var0) ? Math.max(0.0F, Math.min(1.0F, var0)) : 0.0F;
   }

   public static float bygcbzhhqfasvdhrspw(float var0) {
      float var1 = bqvfnbleutdmpguxhqn(var0);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public static float bhchzcpptyvoksmewkr(long var0, long var2) {
      return var0 != 0L && var2 > var0 ? Math.min(0.05F, (float)(var2 - var0) / 1000.0F) : 0.0F;
   }

   public static long bprnrggxkjavxdbroxw(double var0) {
      return Double.isFinite(var0) ? Math.max(1L, Math.min(1000L, Math.round(var0))) : 160L;
   }

   public static int bkctflqpmnptkckehdv(int var0, int var1, boolean var2, float var3, float var4) {
      float var5 = Float.isFinite(var4) ? Math.max(0.0F, Math.min(64.0F, var4)) : 0.0F;
      int var6 = Math.round((1.0F - bqvfnbleutdmpguxhqn(var3)) * var5);
      return var2 ? var0 - var1 + var6 : var1 - var6;
   }

   public static float bkctflqpmnptkckehdv(float var0, int var1, float var2) {
      return var0 + var1 * bqvfnbleutdmpguxhqn(var2);
   }

   public static float bkctflqpmnptkckehdv(long var0, long var2, long var4) {
      if (var0 > 0L && var2 > 0L && var0 < var2) {
         float var6 = Math.min((float)bprnrggxkjavxdbroxw(var4), (float)var2 / 2.0F);
         return bygcbzhhqfasvdhrspw(Math.min((float)var0 / var6, (float)(var2 - var0) / var6));
      } else {
         return 0.0F;
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private float bigaroznvyezcylbbuv;
      private float bnbenynmclsjvhlaing;
      private float bbrcydqsibxmjfptucb;
      private long bpvwvzatvtiviamcpkr;
      private long brplbkjuuhhdrhaffev;
      private long bpvapaulbvnzohchwtt;
      private boolean bzkstwxwvmfnbzwwxya;

      public float bkctflqpmnptkckehdv(boolean var1, long var2, long var4) {
         float var6 = var1 ? 1.0F : 0.0F;
         if (!this.bzkstwxwvmfnbzwwxya) {
            this.bzkstwxwvmfnbzwwxya = true;
            this.bpvwvzatvtiviamcpkr = this.brplbkjuuhhdrhaffev = var2;
            this.bnbenynmclsjvhlaing = this.bigaroznvyezcylbbuv;
            this.bbrcydqsibxmjfptucb = var6;
            this.bpvapaulbvnzohchwtt = befdkyxdvwlsgqbwruu.bprnrggxkjavxdbroxw(var4);
         }

         var2 = Math.max(var2, this.brplbkjuuhhdrhaffev);
         this.brplbkjuuhhdrhaffev = var2;
         float var7 = befdkyxdvwlsgqbwruu.bqvfnbleutdmpguxhqn((float)(var2 - this.bpvwvzatvtiviamcpkr) / (float)this.bpvapaulbvnzohchwtt);
         this.bigaroznvyezcylbbuv = this.bnbenynmclsjvhlaing
            + (this.bbrcydqsibxmjfptucb - this.bnbenynmclsjvhlaing) * befdkyxdvwlsgqbwruu.bygcbzhhqfasvdhrspw(var7);
         if (this.bbrcydqsibxmjfptucb != var6) {
            this.bnbenynmclsjvhlaing = this.bigaroznvyezcylbbuv;
            this.bbrcydqsibxmjfptucb = var6;
            this.bpvwvzatvtiviamcpkr = var2;
            this.bpvapaulbvnzohchwtt = Math.max(
               1L, Math.round((float)befdkyxdvwlsgqbwruu.bprnrggxkjavxdbroxw(var4) * Math.abs(this.bbrcydqsibxmjfptucb - this.bnbenynmclsjvhlaing))
            );
         }

         return befdkyxdvwlsgqbwruu.bqvfnbleutdmpguxhqn(this.bigaroznvyezcylbbuv);
      }

      public void bmmkgxmjvlxlvmqsszn(float var1) {
         this.bigaroznvyezcylbbuv = this.bnbenynmclsjvhlaing = this.bbrcydqsibxmjfptucb = befdkyxdvwlsgqbwruu.bqvfnbleutdmpguxhqn(var1);
         this.bzkstwxwvmfnbzwwxya = false;
      }
   }
}
