package com.bulletclient.client.util;

import java.lang.ref.WeakReference;

public final class bomsyzuxunriwsnfchy {
   private static final double bdsnocvibdkellatlgh = 0.16666666666666666;
   private WeakReference<Object> bjtgrphmdmpaqhqsatn = new WeakReference(null);
   private WeakReference<Object> biqtdcbtsmqhuyqqlhv = new WeakReference(null);
   private Object item;
   private double busuvqeqsykakqcpckl = Double.NaN;
   private double bozwwrntbxjuqijbqvr = 0.16666666666666666;
   private double bpugbfdbyrbhzohpmnh = 1.0;
   private long bdtzafmzagfltyinbby;
   private boolean bkyvnojddvoynpzidnw;

   public void bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3) {
      if (!this.bjtgrphmdmpaqhqsatn.refersTo(var1) || !this.biqtdcbtsmqhuyqqlhv.refersTo(var2) || this.item != var3) {
         this.bjtgrphmdmpaqhqsatn = new WeakReference(var1);
         this.biqtdcbtsmqhuyqqlhv = new WeakReference(var2);
         this.item = var3;
         this.bwifmgrvlwuvclayism();
      }
   }

   public float bkctflqpmnptkckehdv(int var1, float var2, boolean var3, int var4, float var5, float var6, double var7) {
      if (!Float.isFinite(var2)) {
         this.bwifmgrvlwuvclayism();
         return var5;
      } else {
         double var9 = (double)var1 + var2;
         if (var9 < this.busuvqeqsykakqcpckl) {
            this.bwifmgrvlwuvclayism();
         }

         long var11 = (long)var1 - var4;
         if (var3 && var4 > 0 && var6 > 0.0F && var6 < 1.0F) {
            this.bozwwrntbxjuqijbqvr = (double)var6 / var4;
         }

         if (var3 && (!this.bkyvnojddvoynpzidnw || var11 != this.bdtzafmzagfltyinbby)) {
            this.bpugbfdbyrbhzohpmnh = var4 <= 0 ? 0.0 : Math.clamp(var5, 0.0F, 1.0F) * var7;
         } else if (this.bpugbfdbyrbhzohpmnh < 1.0) {
            this.bpugbfdbyrbhzohpmnh = this.bpugbfdbyrbhzohpmnh + (var9 - this.busuvqeqsykakqcpckl) * this.bozwwrntbxjuqijbqvr * var7;
         }

         this.busuvqeqsykakqcpckl = var9;
         this.bdtzafmzagfltyinbby = var11;
         this.bkyvnojddvoynpzidnw = var3;
         return this.bpugbfdbyrbhzohpmnh < 1.0 ? (float)this.bpugbfdbyrbhzohpmnh : 0.0F;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      if (this.item != null) {
         this.bjtgrphmdmpaqhqsatn.clear();
         this.biqtdcbtsmqhuyqqlhv.clear();
         this.item = null;
         this.bwifmgrvlwuvclayism();
      }
   }

   private void bwifmgrvlwuvclayism() {
      this.busuvqeqsykakqcpckl = Double.NaN;
      this.bozwwrntbxjuqijbqvr = 0.16666666666666666;
      this.bpugbfdbyrbhzohpmnh = 1.0;
      this.bdtzafmzagfltyinbby = 0L;
      this.bkyvnojddvoynpzidnw = false;
   }
}
