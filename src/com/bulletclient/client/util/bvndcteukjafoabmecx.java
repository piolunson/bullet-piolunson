package com.bulletclient.client.util;

public final class bvndcteukjafoabmecx {
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private long request;
   private int bkpufrpxwwpzccclupv;
   private boolean bzislwaqxypscecylth;

   public void benumylyzzmtucdkghr(Object var1, Object var2, long var3, int var5) {
      if (var1 == null || var2 == null || var3 <= 0L) {
         throw new IllegalArgumentException("Missing open context");
      } else if (this.bzislwaqxypscecylth && this.bqvfnbleutdmpguxhqn == var1 && this.bssjifcbliuubueddkh == var2 && this.request != var3) {
         throw new IllegalStateException("An earlier container use is unresolved");
      } else {
         this.bqvfnbleutdmpguxhqn = var1;
         this.bssjifcbliuubueddkh = var2;
         this.request = var3;
         this.bkpufrpxwwpzccclupv = var5;
         this.bzislwaqxypscecylth = true;
      }
   }

   public long bgwhwihbukxgcmfkmlw(Object var1, Object var2, int var3) {
      if (this.bzislwaqxypscecylth && var1 == this.bqvfnbleutdmpguxhqn && var2 == this.bssjifcbliuubueddkh && var3 >= this.bkpufrpxwwpzccclupv) {
         this.bzislwaqxypscecylth = false;
         return this.request;
      } else {
         return 0L;
      }
   }

   public boolean bhchzcpptyvoksmewkr(Object var1, Object var2) {
      if (var1 != this.bqvfnbleutdmpguxhqn || var2 != this.bssjifcbliuubueddkh) {
         this.bzislwaqxypscecylth = false;
      }

      return !this.bzislwaqxypscecylth;
   }
}
