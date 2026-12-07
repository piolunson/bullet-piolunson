package com.bulletclient.client.util;

import java.util.function.IntPredicate;

public final class bscbsoeskdkygfawxam {
   private bscbsoeskdkygfawxam() {
   }

   public static int bkctflqpmnptkckehdv(IntPredicate var0, IntPredicate var1, IntPredicate var2) {
      if (var0 != null && var1 != null && var2 != null) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (var0.test(var3) && var1.test(var3) && var2.test(var3)) {
               return var3;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, float var1) {
      return var0 && Float.isFinite(var1) && var1 > 0.0F;
   }

   public static boolean bylqppvrivjcegolaag(float var0, float var1) {
      float var2 = var0 * var1 * 20.0F;
      return Float.isFinite(var0) && var0 > 0.0F && Float.isFinite(var1) && var1 > 0.0F && Float.isFinite(var2) && Math.round(var2) > 0;
   }

   public static bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw bqvfnbleutdmpguxhqn(boolean var0, boolean var1, boolean var2) {
      if (!var0) {
         return bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw.CANCEL;
      } else {
         return var1 && var2 ? bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw.READY : bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw.WAIT;
      }
   }

   public static int bkqwgsrictoqtiazwbn(float var0) {
      return Float.isFinite(var0) && !(var0 <= 0.0F) && !(var0 > 2.1474836E9F) ? Math.max(1, (int)Math.ceil(var0)) : 0;
   }

   public static boolean bkctflqpmnptkckehdv(boolean var0, boolean var1, String var2) {
      if (var0 && !var1) {
         for (String var6 : new String[]{"ShieldBreak", "Shield Break", "AutoMace", "Auto Mace", "TriggerBot", "AutoClicker"}) {
            if (byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var2, var6)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static final class benumylyzzmtucdkghr {
      private Object brtrqdjaojhkiehriqq;
      private Object bhlirdpwiycwfdxdtar;
      private Object bssjifcbliuubueddkh;
      private long bxwpwhcrinybsqckkjc = -1L;
      private long bsvammzozaqawjeysrs = -1L;

      public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, long var4) {
         if (var1 != null && var2 != null && var3 != null && var4 >= 0L) {
            if (!this.barmyywqevseuzkmjfd(var1, var2, var3)) {
               this.brtrqdjaojhkiehriqq = var1;
               this.bhlirdpwiycwfdxdtar = var2;
               this.bssjifcbliuubueddkh = var3;
               this.bsvammzozaqawjeysrs = -1L;
            }

            this.bxwpwhcrinybsqckkjc = var4;
            return true;
         } else {
            return false;
         }
      }

      public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, long var4, int var6, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv var7) {
         if (this.barmyywqevseuzkmjfd(var1, var2, var3)
            && var4 >= this.bxwpwhcrinybsqckkjc
            && var6 > 0
            && (var7 == bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.CHANCE_DENIED || var7 == bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.SUBMITTED)) {
            long var8 = var4 > Long.MAX_VALUE - var6 ? Long.MAX_VALUE : var4 + var6;
            this.bsvammzozaqawjeysrs = Math.max(this.bsvammzozaqawjeysrs, var8);
         }
      }

      public boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, Object var3, long var4) {
         return var4 >= 0L && this.barmyywqevseuzkmjfd(var1, var2, var3) && (var4 == this.bxwpwhcrinybsqckkjc || var4 < this.bsvammzozaqawjeysrs);
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.brtrqdjaojhkiehriqq = this.bhlirdpwiycwfdxdtar = this.bssjifcbliuubueddkh = null;
         this.bxwpwhcrinybsqckkjc = this.bsvammzozaqawjeysrs = -1L;
      }

      private boolean barmyywqevseuzkmjfd(Object var1, Object var2, Object var3) {
         return var1 != null
            && var1 == this.brtrqdjaojhkiehriqq
            && var2 != null
            && var2 == this.bhlirdpwiycwfdxdtar
            && var3 != null
            && var3 == this.bssjifcbliuubueddkh;
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      CANCEL,
      WAIT,
      READY;
   }

   public static enum bkctflqpmnptkckehdv {
      WAIT,
      CHANCE_DENIED,
      PREPARED,
      ABORTED,
      SUBMITTED;
   }
}
