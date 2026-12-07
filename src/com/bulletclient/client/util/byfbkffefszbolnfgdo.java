package com.bulletclient.client.util;

import java.lang.ref.WeakReference;

public final class byfbkffefszbolnfgdo {
   private WeakReference<Object> bjtgrphmdmpaqhqsatn = new WeakReference(null);
   private WeakReference<Object> biqtdcbtsmqhuyqqlhv = new WeakReference(null);
   private WeakReference<Object> bhukwzyzybqlsmsrhoj = new WeakReference(null);
   private int bypsatmhjjqnaozdfny;
   private boolean bkdgzsjnwqvkoboeusl;

   public void bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3) {
      if (var1 != null && var2 != null && var3 != null) {
         if (this.bjtgrphmdmpaqhqsatn.get() != var1 || this.biqtdcbtsmqhuyqqlhv.get() != var2 || this.bhukwzyzybqlsmsrhoj.get() != var3) {
            this.bjtgrphmdmpaqhqsatn = new WeakReference(var1);
            this.biqtdcbtsmqhuyqqlhv = new WeakReference(var2);
            this.bhukwzyzybqlsmsrhoj = new WeakReference(var3);
            this.bkdgzsjnwqvkoboeusl = false;
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   public boolean bdfnjbzvbabjyfsolbg(int var1, int var2) {
      int var3 = Math.clamp(var2, 1, 4);
      return !this.bkdgzsjnwqvkoboeusl || var1 - this.bypsatmhjjqnaozdfny >= var3;
   }

   public void bvxgpcudsjjbvrwneum(int var1) {
      this.bypsatmhjjqnaozdfny = var1;
      this.bkdgzsjnwqvkoboeusl = true;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bjtgrphmdmpaqhqsatn.clear();
      this.biqtdcbtsmqhuyqqlhv.clear();
      this.bhukwzyzybqlsmsrhoj.clear();
      this.bkdgzsjnwqvkoboeusl = false;
   }
}
