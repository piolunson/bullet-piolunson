package com.bulletclient.client.util;

public final class bbwluwvbnlkfmhisxfy {
   private static final long bklciqczbkohrrjjldb = 1500000000L;
   private Object bdsciqtqgzqcygrvnsw;
   private boolean bkesxfkhfeznewcnshu;
   private boolean bgdqbotonwldzmlhory;
   private long bfjtdzptfqqbfkcztnk;
   private long bxltqewnwthxoppivuu;

   public void benumylyzzmtucdkghr(Object var1, long var2, long var4) {
      if (var1 == null) {
         if (this.bdsciqtqgzqcygrvnsw != null && !this.bgdqbotonwldzmlhory) {
            this.bgdqbotonwldzmlhory = true;
            this.bfjtdzptfqqbfkcztnk = var2;
         }
      } else {
         if (var1 != this.bdsciqtqgzqcygrvnsw || this.bgdqbotonwldzmlhory && var2 - this.bfjtdzptfqqbfkcztnk >= Math.max(0L, var4)) {
            this.bkesxfkhfeznewcnshu = false;
         }

         this.bdsciqtqgzqcygrvnsw = var1;
         this.bgdqbotonwldzmlhory = false;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, long var2, long var4) {
      return var1 != this.bdsciqtqgzqcygrvnsw
         || !this.bkesxfkhfeznewcnshu
         || var2 - this.bxltqewnwthxoppivuu >= 1500000000L
         || this.bgdqbotonwldzmlhory && var2 - this.bfjtdzptfqqbfkcztnk >= Math.max(0L, var4);
   }

   public void bsxubcxqdnuuobulofm(Object var1, long var2) {
      this.bdsciqtqgzqcygrvnsw = var1;
      this.bkesxfkhfeznewcnshu = var1 != null;
      this.bxltqewnwthxoppivuu = var2;
      this.bgdqbotonwldzmlhory = false;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bdsciqtqgzqcygrvnsw = null;
      this.bkesxfkhfeznewcnshu = false;
      this.bgdqbotonwldzmlhory = false;
   }
}
