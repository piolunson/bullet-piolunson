package com.bulletclient.client.util;

import java.util.Random;

public final class balanpoilkqqzfqcwkg {
   public static final double bkioggimhykiowfnfwg = 20.0;
   private static final long bejiflydgauzrhharju = 50000000L;
   private final Random bitrbgqqglfdzrriegq;
   private boolean bbyqkpbgykuxfyclqxa;
   private long bolnawxqlkgkgahbfgi;
   private long bzfihziilntpiplxsak;
   private double bgtmdyddlgwikgtnqif;
   private boolean boniglrkobboxdmrwzg;
   private balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv bznaikoukesdgnxhlbc;

   public balanpoilkqqzfqcwkg() {
      this(new Random());
   }

   public balanpoilkqqzfqcwkg(long var1) {
      this(new Random(var1));
   }

   private balanpoilkqqzfqcwkg(Random var1) {
      this.bitrbgqqglfdzrriegq = var1;
   }

   public boolean bzczwtgioeqvyxrgpkr() {
      return this.bbyqkpbgykuxfyclqxa;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbyqkpbgykuxfyclqxa = false;
      this.bznaikoukesdgnxhlbc = null;
      this.bolnawxqlkgkgahbfgi = this.bzfihziilntpiplxsak = 0L;
      this.bgtmdyddlgwikgtnqif = 0.0;
      this.boniglrkobboxdmrwzg = false;
   }

   public void benumylyzzmtucdkghr(long var1, balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var3) {
      this.bobwzwehhhdsnmvhjhg();
      this.bkctflqpmnptkckehdv(var3);
      this.bbyqkpbgykuxfyclqxa = true;
      this.bzfihziilntpiplxsak = var1;
      this.bolnawxqlkgkgahbfgi = var1 + Math.max(var3.activationNanos(), this.benumylyzzmtucdkghr(var3));
   }

   public boolean bfxqezogxjgsojjjzvw(long var1, balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var3) {
      this.bsxubcxqdnuuobulofm(var1, var3);
      return this.bgwhwihbukxgcmfkmlw(var1, var3);
   }

   public void bodabpczduvejphnxlz() {
      this.boniglrkobboxdmrwzg = false;
   }

   public boolean bvvjsfohvxmiundfxqx(long var1, balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var3) {
      this.bsxubcxqdnuuobulofm(var1, var3);
      if (!this.boniglrkobboxdmrwzg) {
         this.boniglrkobboxdmrwzg = true;
         long var4 = this.bfxqezogxjgsojjjzvw(var3);
         long var6 = var4 / 50000000L;
         long var8 = var4 % 50000000L;
         if (var8 > 0L && this.bitrbgqqglfdzrriegq.nextDouble() < var8 / 5.0E7) {
            var6++;
         }

         this.bolnawxqlkgkgahbfgi = Math.max(this.bolnawxqlkgkgahbfgi, var1 + var6 * 50000000L);
      }

      return this.bgwhwihbukxgcmfkmlw(var1, var3);
   }

   private void bsxubcxqdnuuobulofm(long var1, balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var3) {
      if (this.bbyqkpbgykuxfyclqxa && var1 < this.bzfihziilntpiplxsak) {
         this.bobwzwehhhdsnmvhjhg();
      }

      if (!this.bbyqkpbgykuxfyclqxa) {
         this.bkctflqpmnptkckehdv(var3);
         this.bbyqkpbgykuxfyclqxa = true;
         this.bolnawxqlkgkgahbfgi = var1 + var3.activationNanos();
      } else if (!var3.equals(this.bznaikoukesdgnxhlbc)) {
         this.bkctflqpmnptkckehdv(var3);
         this.bolnawxqlkgkgahbfgi = Math.min(this.bolnawxqlkgkgahbfgi, var1 + this.benumylyzzmtucdkghr(var3));
      }

      this.bzfihziilntpiplxsak = var1;
   }

   private boolean bgwhwihbukxgcmfkmlw(long var1, balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var3) {
      if (var1 < this.bolnawxqlkgkgahbfgi) {
         return false;
      } else {
         long var4 = this.benumylyzzmtucdkghr(var3);
         long var6 = var1 - this.bolnawxqlkgkgahbfgi;
         this.bolnawxqlkgkgahbfgi = (var6 >= var4 ? var1 : this.bolnawxqlkgkgahbfgi) + var4;
         return true;
      }
   }

   private void bkctflqpmnptkckehdv(balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var1) {
      this.bznaikoukesdgnxhlbc = var1;
      this.bgtmdyddlgwikgtnqif = (var1.lowCps() + var1.highCps()) * 0.5;
      this.boniglrkobboxdmrwzg = false;
   }

   private long benumylyzzmtucdkghr(balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var1) {
      double var2 = var1.highCps();
      if (var1.randomize()) {
         double var4 = var1.lowCps() + this.bitrbgqqglfdzrriegq.nextDouble() * (var1.highCps() - var1.lowCps());
         if (var1.smooth()) {
            this.bgtmdyddlgwikgtnqif = this.bgtmdyddlgwikgtnqif + (var4 - this.bgtmdyddlgwikgtnqif) * var1.driftPercent() / 100.0;
            var2 = this.bgtmdyddlgwikgtnqif;
         } else {
            var2 = var4;
         }
      }

      long var6 = Math.round(1.0E9 / var2);
      var6 += this.bfxqezogxjgsojjjzvw(var1);
      if (var1.randomize() && var1.pauseChancePercent() > 0.0 && this.bitrbgqqglfdzrriegq.nextDouble() * 100.0 < var1.pauseChancePercent()) {
         var6 += var1.pauseNanos();
      }

      return var6;
   }

   private long bfxqezogxjgsojjjzvw(balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var1) {
      return var1.randomize() && var1.intervalJitterNanos() > 0L ? Math.round(this.bitrbgqqglfdzrriegq.nextDouble() * var1.intervalJitterNanos()) : 0L;
   }

   public record bkctflqpmnptkckehdv(
      double lowCps,
      double highCps,
      boolean randomize,
      boolean smooth,
      double driftPercent,
      double pauseChancePercent,
      long pauseNanos,
      long activationNanos,
      long intervalJitterNanos
   ) {
      public bkctflqpmnptkckehdv(double var1, double var3, boolean var5, boolean var6, double var7, double var9, long var11, long var13) {
         this(var1, var3, var5, var6, var7, var9, var11, var13, 0L);
      }

      public bkctflqpmnptkckehdv(
         double lowCps,
         double highCps,
         boolean randomize,
         boolean smooth,
         double driftPercent,
         double pauseChancePercent,
         long pauseNanos,
         long activationNanos,
         long intervalJitterNanos
      ) {
         lowCps = bounded(lowCps, 1.0, 20.0);
         highCps = bounded(highCps, lowCps, 20.0);
         if (!randomize) {
            lowCps = highCps;
         }

         driftPercent = bounded(driftPercent, 0.0, 100.0);
         pauseChancePercent = bounded(pauseChancePercent, 0.0, 100.0);
         pauseNanos = Math.max(0L, Math.min(1000000000L, pauseNanos));
         activationNanos = Math.max(0L, Math.min(1000000000L, activationNanos));
         intervalJitterNanos = Math.max(0L, Math.min(250000000L, intervalJitterNanos));
         this.lowCps = lowCps;
         this.highCps = highCps;
         this.randomize = randomize;
         this.smooth = smooth;
         this.driftPercent = driftPercent;
         this.pauseChancePercent = pauseChancePercent;
         this.pauseNanos = pauseNanos;
         this.activationNanos = activationNanos;
         this.intervalJitterNanos = intervalJitterNanos;
      }

      private static double bounded(double var0, double var2, double var4) {
         return Double.isFinite(var0) ? Math.max(var2, Math.min(var4, var0)) : var2;
      }
   }
}
