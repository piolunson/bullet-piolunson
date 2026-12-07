package com.bulletclient.client.util;

public final class bxncoqjatpdqxpxgouc {
   private static final long bpdmtooiwtpgazvmgmw = 1000000000L;
   private double bncrewenrsavqztcaiu;
   private double bijyhgnuoqbgdbjapge;
   private long buczbsqflowmyryonrt;
   private long bstxakkcuhgjajwyuyy;
   private long bipaxfhvqddgqzordna;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bbgrnbezlxfpcpmregl;

   public void bkctflqpmnptkckehdv(double var1, double var3, double var5, long var7, long var9) {
      this.bobwzwehhhdsnmvhjhg();
      double var11 = Math.hypot(var1, var3);
      if (Double.isFinite(var11) && Double.isFinite(var5) && !(var11 < 1.0E-4) && !(var5 <= 0.0)) {
         this.bncrewenrsavqztcaiu = var1 / var11 * var5;
         this.bijyhgnuoqbgdbjapge = var3 / var11 * var5;
         this.buczbsqflowmyryonrt = var7;
         this.bipaxfhvqddgqzordna = Math.max(0L, var9);
         this.bbyqkpbgykuxfyclqxa = true;
      }
   }

   public void bkctflqpmnptkckehdv(double var1, double var3, long var5) {
      if (this.bbyqkpbgykuxfyclqxa) {
         if (var5 - this.buczbsqflowmyryonrt >= 1000000000L) {
            this.bobwzwehhhdsnmvhjhg();
         } else {
            if (!this.bbgrnbezlxfpcpmregl && var1 * this.bncrewenrsavqztcaiu + var3 * this.bijyhgnuoqbgdbjapge <= 0.0) {
               this.bbgrnbezlxfpcpmregl = true;
               this.bstxakkcuhgjajwyuyy = var5 + this.bipaxfhvqddgqzordna;
            }

            if (this.bbgrnbezlxfpcpmregl && var5 - this.bstxakkcuhgjajwyuyy >= 0L) {
               this.bobwzwehhhdsnmvhjhg();
            }
         }
      }
   }

   public boolean active() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public double bvmsqzvtidogtctyjki() {
      return this.bncrewenrsavqztcaiu;
   }

   public double bjrrpytbepjgeuorvsb() {
      return this.bijyhgnuoqbgdbjapge;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bncrewenrsavqztcaiu = 0.0;
      this.bijyhgnuoqbgdbjapge = 0.0;
      this.bbyqkpbgykuxfyclqxa = false;
      this.bbgrnbezlxfpcpmregl = false;
   }
}
