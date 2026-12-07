package com.bulletclient.client.util;

public final class bqphhqtohbryyowmcak {
   private Object bjusblpmrpgggbdmrzy;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private double bzpksectjeyppzqrukp;
   private boolean bdahcxznatnpdpptqvf;
   private bqphhqtohbryyowmcak.bkctflqpmnptkckehdv bnagikvqpmbxddyhuxh;
   private boolean bbpjhuadtnoclrqdqkh;

   public bqphhqtohbryyowmcak.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, boolean var4, double var5) {
      if (var1 == null || var2 == null || var3 == null) {
         this.bjusblpmrpgggbdmrzy = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
         this.bnagikvqpmbxddyhuxh = null;
         this.bbpjhuadtnoclrqdqkh = false;
         this.bzpksectjeyppzqrukp = 0.0;
         this.bdahcxznatnpdpptqvf = false;
         return null;
      } else if (Double.isFinite(var5) && !(var5 < 0.0)) {
         if (this.bnagikvqpmbxddyhuxh == null
            || this.bjusblpmrpgggbdmrzy != var1
            || this.bqvfnbleutdmpguxhqn != var2
            || this.bssjifcbliuubueddkh != var3
            || var4 && !this.bdahcxznatnpdpptqvf
            || var5 == 0.0 && this.bzpksectjeyppzqrukp > 0.0) {
            this.bnagikvqpmbxddyhuxh = new bqphhqtohbryyowmcak.bkctflqpmnptkckehdv();
            this.bbpjhuadtnoclrqdqkh = false;
         }

         this.bjusblpmrpgggbdmrzy = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bssjifcbliuubueddkh = var3;
         this.bdahcxznatnpdpptqvf = var4;
         this.bzpksectjeyppzqrukp = var5;
         return this.bnagikvqpmbxddyhuxh;
      } else {
         return null;
      }
   }

   public boolean bkctflqpmnptkckehdv(bqphhqtohbryyowmcak.bkctflqpmnptkckehdv var1) {
      return var1 != null && var1 == this.bnagikvqpmbxddyhuxh && !this.bbpjhuadtnoclrqdqkh;
   }

   public void benumylyzzmtucdkghr(bqphhqtohbryyowmcak.bkctflqpmnptkckehdv var1) {
      if (var1 != null && var1 == this.bnagikvqpmbxddyhuxh) {
         this.bbpjhuadtnoclrqdqkh = true;
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private bkctflqpmnptkckehdv() {
      }
   }
}
