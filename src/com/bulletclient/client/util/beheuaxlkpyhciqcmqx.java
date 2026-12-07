package com.bulletclient.client.util;

public final class beheuaxlkpyhciqcmqx {
   private int original = -1;
   private int selected = -1;
   private Object owner;
   private long baxtsddifvanrfgzidb = Long.MIN_VALUE;
   private long bilrlxbbxybegrqnxgb;

   public boolean active() {
      return this.original >= 0;
   }

   public int original() {
      return this.original;
   }

   public int selected() {
      return this.selected;
   }

   public Object owner() {
      return this.owner;
   }

   public void bzenjegggrsvkorpunm() {
      this.original = this.selected = -1;
      this.owner = null;
      this.baxtsddifvanrfgzidb = Long.MIN_VALUE;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bzenjegggrsvkorpunm();
      this.bilrlxbbxybegrqnxgb = 0L;
   }

   public void bfxqezogxjgsojjjzvw(long var1, Object var3) {
      if (this.baxtsddifvanrfgzidb != Long.MIN_VALUE && var1 < this.baxtsddifvanrfgzidb) {
         this.bupjcdexpmkvgzzrtxp();
      }

      this.baxtsddifvanrfgzidb = var1;
      this.owner = var3;
   }

   public boolean becwcijvkntprarvpxs(long var1) {
      return this.bilrlxbbxybegrqnxgb == 0L || var1 - this.bilrlxbbxybegrqnxgb >= 0L;
   }

   public void bkctflqpmnptkckehdv(int var1, int var2, long var3, Object var5, long var6, long var8) {
      if (!this.active()) {
         this.original = var1;
      }

      this.selected = var2;
      this.owner = var5;
      this.baxtsddifvanrfgzidb = var3;
      this.bilrlxbbxybegrqnxgb = var6 + Math.max(0L, Math.min(250000000L, var8));
   }

   public boolean bkctflqpmnptkckehdv(long var1, long var3, int var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      return this.active()
         && var5 == this.selected
         && var6
         && var7
         && !var8
         && !var9
         && !var10
         && this.baxtsddifvanrfgzidb != Long.MIN_VALUE
         && var1 >= this.baxtsddifvanrfgzidb
         && var1 - this.baxtsddifvanrfgzidb >= 2L
         && this.becwcijvkntprarvpxs(var3);
   }
}
