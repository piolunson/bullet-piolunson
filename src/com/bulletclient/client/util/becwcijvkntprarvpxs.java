package com.bulletclient.client.util;

public final class becwcijvkntprarvpxs {
   private Object bxaoyblptrvxtjsfski;
   private boolean bshilzivbxopeigjlom;
   private boolean bwxywsmbkjzzktysuez;

   public boolean bfxqezogxjgsojjjzvw(Object var1, boolean var2) {
      if (var1 == null) {
         return var2;
      } else if (this.bxaoyblptrvxtjsfski == var1) {
         if (var2) {
            this.bwxywsmbkjzzktysuez = true;
         }

         return var2;
      } else {
         this.bxaoyblptrvxtjsfski = var1;
         this.bshilzivbxopeigjlom = var2;
         this.bwxywsmbkjzzktysuez = false;
         return false;
      }
   }

   public boolean bvvjsfohvxmiundfxqx(Object var1, boolean var2) {
      boolean var3 = this.bxaoyblptrvxtjsfski == var1 && !this.bwxywsmbkjzzktysuez && !var2 ? this.bshilzivbxopeigjlom : var2;
      this.bxaoyblptrvxtjsfski = null;
      this.bwxywsmbkjzzktysuez = false;
      return var3;
   }
}
