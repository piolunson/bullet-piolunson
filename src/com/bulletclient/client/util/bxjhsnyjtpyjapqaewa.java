package com.bulletclient.client.util;

public final class bxjhsnyjtpyjapqaewa {
   private final bobwzwehhhdsnmvhjhg bpsyygogzyvpovfhqbf = new bobwzwehhhdsnmvhjhg();
   private final befdkyxdvwlsgqbwruu bbsnrigxlcdpakowita = new befdkyxdvwlsgqbwruu();
   private final btaomodwytqnozbssan bpxjcdnfstmsrvrtstn = new btaomodwytqnozbssan();
   private double buawoxauzknrwnompbn;
   private double btacxhfeiymzdbfhvjv;
   private double biqetystbiwoqvzwqzi;
   private boolean bzislwaqxypscecylth;

   public void bobwzwehhhdsnmvhjhg() {
      this.bpsyygogzyvpovfhqbf.bobwzwehhhdsnmvhjhg();
      this.bbsnrigxlcdpakowita.bobwzwehhhdsnmvhjhg();
      this.bpxjcdnfstmsrvrtstn.bobwzwehhhdsnmvhjhg();
      this.bzislwaqxypscecylth = false;
   }

   public void bvihasdfavzrquznzvy() {
      this.bzislwaqxypscecylth = false;
      this.bpxjcdnfstmsrvrtstn.bobwzwehhhdsnmvhjhg();
   }

   public boolean bkctflqpmnptkckehdv(double var1, double var3, double var5, bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv var7, double var8) {
      if (!Double.isFinite(var1) || !Double.isFinite(var3) || !Double.isFinite(var5) || var5 <= 0.0 || var7 == null || !Double.isFinite(var8)) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else if (this.bpxjcdnfstmsrvrtstn.bdrhgcnqhabkaxhaczf()) {
         return false;
      } else {
         double var10 = bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(Math.hypot(var1, var3), 15.0, var7.acquireSpeed(), var7.trackSpeed());
         this.bpsyygogzyvpovfhqbf
            .bkctflqpmnptkckehdv(
               var1, var3, 0.0, 0.0, var7.linear(), var7.responseMs(), 1.0, Math.max(0.0, Math.min(1.0, var8)), var10, var7.acceleration(), 0.0, 1.0
            );
         this.bbsnrigxlcdpakowita
            .benumylyzzmtucdkghr(
               this.bpsyygogzyvpovfhqbf.yaw(),
               this.bpsyygogzyvpovfhqbf.pitch(),
               this.bpsyygogzyvpovfhqbf.bxdnxwfscvgjepfnylv(),
               this.bpsyygogzyvpovfhqbf.bpiholkhsnpjbdeklos(),
               var5,
               var10 * Math.max(0.0, Math.min(1.0, var8))
            );
         this.buawoxauzknrwnompbn = this.bbsnrigxlcdpakowita.yaw();
         this.btacxhfeiymzdbfhvjv = this.bbsnrigxlcdpakowita.pitch();
         this.biqetystbiwoqvzwqzi = var5;
         this.bzislwaqxypscecylth = this.buawoxauzknrwnompbn != 0.0 || this.btacxhfeiymzdbfhvjv != 0.0;
         return this.bzislwaqxypscecylth;
      }
   }

   public boolean bwjwkoffcxofktdzgqf() {
      if (this.bzislwaqxypscecylth && !this.bpxjcdnfstmsrvrtstn.bdrhgcnqhabkaxhaczf()) {
         this.bzislwaqxypscecylth = false;
         return this.bpxjcdnfstmsrvrtstn.bjbuqboszjjecjhwvtr(this.buawoxauzknrwnompbn, this.btacxhfeiymzdbfhvjv, this.biqetystbiwoqvzwqzi);
      } else {
         return false;
      }
   }

   public boolean bowcxqfcmiqxuqqpbbc(double var1, double var3) {
      if (!this.bpxjcdnfstmsrvrtstn.bpywisneejwqpwojmfi(var3)) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else {
         return this.bpxjcdnfstmsrvrtstn.bowcxqfcmiqxuqqpbbc(var1, var3);
      }
   }

   public boolean bxxahpbipmllcftmlok(double var1) {
      if (!this.bpxjcdnfstmsrvrtstn.bpywisneejwqpwojmfi(var1)) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else {
         return this.bpxjcdnfstmsrvrtstn.bxxahpbipmllcftmlok(var1);
      }
   }

   public void bmgbfqezujyzcrhylwe() {
      this.bpxjcdnfstmsrvrtstn.bobwzwehhhdsnmvhjhg();
   }

   public boolean bdrhgcnqhabkaxhaczf() {
      return this.bpxjcdnfstmsrvrtstn.bdrhgcnqhabkaxhaczf();
   }

   public double baduajfdrsvzooabwbm() {
      return this.bpxjcdnfstmsrvrtstn.baduajfdrsvzooabwbm();
   }

   public double bwuudpiqjvylltcherl() {
      return this.bpxjcdnfstmsrvrtstn.bwuudpiqjvylltcherl();
   }

   public static double bvvjsfohvxmiundfxqx(double var0, double var2, double var4, double var6, double var8) {
      double var10 = Math.hypot(var0, var2);
      if (!(var8 <= 0.0) && !(var10 < 1.0E-4)) {
         double var12 = -(var4 * var0 + var6 * var2) / var10;
         return 1.0 - Math.max(0.0, Math.min(1.0, var12 / var8));
      } else {
         return 1.0;
      }
   }

   public record bkctflqpmnptkckehdv(double acquireSpeed, double trackSpeed, boolean linear, double responseMs, double acceleration) {
   }
}
