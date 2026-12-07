package com.bulletclient.client.util;

public final class bspmfqgmspmbgjdultg {
   private boolean bzyxxmdhdcaamzvolqn;
   private int bauvocyvgwwqfnazslw;
   private int bdthznlbnalarwshmsb;

   public void bsnsgoscledcgljnroo(boolean var1) {
      this.bzyxxmdhdcaamzvolqn = var1;
      this.bauvocyvgwwqfnazslw = this.bdthznlbnalarwshmsb = 0;
   }

   public boolean bvvjsfohvxmiundfxqx(boolean var1, boolean var2, boolean var3, boolean var4) {
      return !this.bgwhwihbukxgcmfkmlw(var1, var2, var3, var4) ? false : this.bauvocyvgwwqfnazslw++ == 0;
   }

   public boolean bsxubcxqdnuuobulofm(boolean var1, boolean var2, boolean var3, boolean var4) {
      if (this.bgwhwihbukxgcmfkmlw(var1, var2, var3, var4) && this.bauvocyvgwwqfnazslw != 0) {
         if (--this.bauvocyvgwwqfnazslw != 0) {
            return false;
         } else {
            this.bdthznlbnalarwshmsb++;
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean bjqiawgxdiebmxeayzf() {
      return this.bdthznlbnalarwshmsb > 0;
   }

   private boolean bgwhwihbukxgcmfkmlw(boolean var1, boolean var2, boolean var3, boolean var4) {
      return this.bzyxxmdhdcaamzvolqn && var1 && var2 && var3 && !var4;
   }
}
