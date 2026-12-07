package com.bulletclient.client.util;

public final class bejuzdmlwjowysmpdrs {
   private bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.IDLE;
   private long bzdootienzanymryyoj;
   private long bdcorrbbsgozsbsugia = Long.MAX_VALUE;
   private boolean bhchqbcbqmyqrirtwas;
   private boolean broiyaxtsywenfnvqxn;

   public void bqvdvpmbaqjnapcphxm(long var1, long var3) {
      this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.PREPARED;
      this.bzdootienzanymryyoj = var1 + Math.max(1L, var3);
   }

   public void bmxhdmsyyewusypwexs(long var1, long var3) {
      this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.QUEUED;
      this.bzdootienzanymryyoj = var1 + Math.max(1L, var3);
   }

   public void bprnrggxkjavxdbroxw(long var1, long var3) {
      this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.NATIVE;
      this.bzdootienzanymryyoj = var1 + Math.max(1L, var3);
   }

   public boolean brnneqbnmafggyreauh() {
      return this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.QUEUED;
   }

   public boolean bruvxhohlszpihxezct() {
      return this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.NATIVE;
   }

   public boolean bboxtdnyzmdsrmaxoxk() {
      return this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.CLOSING
         || this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.FENCE;
   }

   public boolean bknmomwgunizwksewnp() {
      return this.byplftpdalbeosbuiub != bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.IDLE;
   }

   public boolean bckkgzckssokflycpoy(long var1) {
      return (
            this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.PREPARED
               || this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.QUEUED
               || this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.NATIVE
         )
         && var1 >= this.bzdootienzanymryyoj;
   }

   public void btktsyzjpevueiiqpxe(long var1, boolean var3) {
      this.byplftpdalbeosbuiub = var3 ? bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.CLOSING : bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.FENCE;
      this.bdcorrbbsgozsbsugia = var3 ? Long.MAX_VALUE : var1 + 1L;
   }

   public boolean benumylyzzmtucdkghr(long var1, boolean var3, boolean var4) {
      if (!this.bboxtdnyzmdsrmaxoxk()) {
         return false;
      } else if (this.byplftpdalbeosbuiub != bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.CLOSING || !var4 && var3) {
         if (this.byplftpdalbeosbuiub == bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.CLOSING) {
            this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.FENCE;
            this.bdcorrbbsgozsbsugia = var1 + 1L;
         }

         if (var1 < this.bdcorrbbsgozsbsugia) {
            return false;
         } else {
            this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.IDLE;
            this.bzdootienzanymryyoj = 0L;
            this.bdcorrbbsgozsbsugia = Long.MAX_VALUE;
            return true;
         }
      } else {
         this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.CLOSING;
         this.bdcorrbbsgozsbsugia = Long.MAX_VALUE;
         return false;
      }
   }

   public void bevvfjhkrxdvsmkbtwa() {
      this.bhchqbcbqmyqrirtwas = true;
      this.broiyaxtsywenfnvqxn = false;
   }

   public void bmltgtyahuzmwdhcvsh(boolean var1) {
      if (this.bhchqbcbqmyqrirtwas) {
         if (var1) {
            this.broiyaxtsywenfnvqxn = true;
         } else if (this.broiyaxtsywenfnvqxn) {
            this.bypeiqhqhovggbnbykx();
         }
      }
   }

   public void bypeiqhqhovggbnbykx() {
      this.bhchqbcbqmyqrirtwas = false;
      this.broiyaxtsywenfnvqxn = false;
   }

   public boolean bneexdrctytykkhpnef() {
      return !this.bhchqbcbqmyqrirtwas;
   }

   public void borkkoaljszaheqpzuh() {
      this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.IDLE;
      this.bzdootienzanymryyoj = 0L;
      this.bdcorrbbsgozsbsugia = Long.MAX_VALUE;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.byplftpdalbeosbuiub = bejuzdmlwjowysmpdrs.bkctflqpmnptkckehdv.IDLE;
      this.bzdootienzanymryyoj = 0L;
      this.bdcorrbbsgozsbsugia = Long.MAX_VALUE;
      this.bhchqbcbqmyqrirtwas = false;
      this.broiyaxtsywenfnvqxn = false;
   }

   private static enum bkctflqpmnptkckehdv {
      IDLE,
      PREPARED,
      QUEUED,
      NATIVE,
      CLOSING,
      FENCE;
   }
}
