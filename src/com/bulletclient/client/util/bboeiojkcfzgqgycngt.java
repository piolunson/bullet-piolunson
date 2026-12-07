package com.bulletclient.client.util;

public final class bboeiojkcfzgqgycngt {
   private bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv bptriikpzlrhtowdvub = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED;
   private boolean bbyqkpbgykuxfyclqxa;
   private double beavkiajomemivyrsrr;

   public void bmxhdmsyyewusypwexs(double var1, double var3, double var5) {
      this.bbyqkpbgykuxfyclqxa = true;
      this.beavkiajomemivyrsrr = var3;
      this.bptriikpzlrhtowdvub = var3 == var5
         ? bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED
         : (Math.abs(var1 - var5) <= Math.abs(var1 - var3) ? bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER : bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.LOWER);
      this.baujssbvnzajnkdgfwt(var1);
   }

   public bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv baujssbvnzajnkdgfwt(double var1) {
      if (!this.bbyqkpbgykuxfyclqxa) {
         return bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED;
      } else {
         if (this.bptriikpzlrhtowdvub == bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED) {
            if (var1 < this.beavkiajomemivyrsrr) {
               this.bptriikpzlrhtowdvub = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.LOWER;
            } else if (var1 > this.beavkiajomemivyrsrr) {
               this.bptriikpzlrhtowdvub = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER;
            }
         }

         return this.bptriikpzlrhtowdvub;
      }
   }

   public void bgouqhcggbvykbsyhaa() {
      this.bbyqkpbgykuxfyclqxa = false;
      this.bptriikpzlrhtowdvub = bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UNRESOLVED;
   }

   public static enum bkctflqpmnptkckehdv {
      LOWER,
      UPPER,
      UNRESOLVED;
   }
}
