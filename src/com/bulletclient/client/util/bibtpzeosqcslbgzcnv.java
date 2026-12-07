package com.bulletclient.client.util;

public final class bibtpzeosqcslbgzcnv {
   private bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.IDLE;
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private int brczsptljyutceuxqqy;
   private int byyfmakwzmueuistnxs;
   private int bnrobkroshavjyhqvwj;
   private final int bzdfdqbcbijlaozcibc;

   public bibtpzeosqcslbgzcnv(int var1) {
      this.bzdfdqbcbijlaozcibc = Math.max(2, var1);
   }

   public bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv bmoiuymagbjfrlxckzg() {
      return this.bycbuuaucggzkoypsap;
   }

   public boolean bbwfveiccignqpgaccn() {
      return this.bycbuuaucggzkoypsap == bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.SUBMITTED
         || this.bycbuuaucggzkoypsap == bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.UNCERTAIN;
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, int var3, int var4, boolean var5) {
      if (this.bbwfveiccignqpgaccn()) {
         throw new IllegalStateException("An unconfirmed use is still pending");
      } else {
         this.brtrqdjaojhkiehriqq = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.brczsptljyutceuxqqy = var3;
         this.byyfmakwzmueuistnxs = var4 + (var5 ? 2 : 1);
         this.bycbuuaucggzkoypsap = var1 != null && var2 != null && var3 > 0
            ? bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.READY
            : bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.CANCELLED;
      }
   }

   public boolean bsxubcxqdnuuobulofm(Object var1, Object var2, int var3) {
      if (this.bycbuuaucggzkoypsap == bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.READY
         && this.brtrqdjaojhkiehriqq == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && var3 >= this.byyfmakwzmueuistnxs) {
         this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.SUBMITTED;
         this.bnrobkroshavjyhqvwj = var3;
         return true;
      } else {
         return false;
      }
   }

   public void bzasaihdbjxonxhsoky(boolean var1) {
      if (this.bycbuuaucggzkoypsap == bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.SUBMITTED && !var1) {
         this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.REJECTED;
      }
   }

   public bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Object var1, Object var2, int var3, int var4, boolean var5, boolean var6) {
      if (this.brtrqdjaojhkiehriqq != var1 || this.bqvfnbleutdmpguxhqn != var2) {
         this.bupjcdexpmkvgzzrtxp();
         this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.CANCELLED;
         return this.bycbuuaucggzkoypsap;
      } else if (!this.bbwfveiccignqpgaccn()) {
         return this.bycbuuaucggzkoypsap;
      } else {
         if (!var6 && (var4 >= this.brczsptljyutceuxqqy || var4 != 0 && !var5)) {
            if (var3 - this.bnrobkroshavjyhqvwj >= this.bzdfdqbcbijlaozcibc) {
               this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.UNCERTAIN;
            }
         } else {
            this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.CONFIRMED;
         }

         return this.bycbuuaucggzkoypsap;
      }
   }

   public void bqkygwxqiuclgvfqitn() {
      if (!this.bbwfveiccignqpgaccn()) {
         this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.CANCELLED;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bycbuuaucggzkoypsap = bibtpzeosqcslbgzcnv.bkctflqpmnptkckehdv.IDLE;
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = null;
      this.brczsptljyutceuxqqy = this.byyfmakwzmueuistnxs = this.bnrobkroshavjyhqvwj = 0;
   }

   public static enum bkctflqpmnptkckehdv {
      IDLE,
      READY,
      SUBMITTED,
      CONFIRMED,
      REJECTED,
      UNCERTAIN,
      CANCELLED;
   }
}
