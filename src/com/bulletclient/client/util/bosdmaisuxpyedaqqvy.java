package com.bulletclient.client.util;

public final class bosdmaisuxpyedaqqvy {
   public static final long btaflamfddncwnorfut = 50000000L;
   public static final long bikuydgklynvmkokwoh = 200000000L;
   public static final long blrzepuduhrwklyhjbe = 250000000L;
   public static final long bsknqcvymsbmeqohsso = 40000000L;
   public static final int bzmgnnsmykfzstrfxod = 8;
   public static final double bcukrmpeevgpiwhdaoz = 3.0;
   public static final double bhkeqfopurtdjknpxlq = 4.0;
   public static final double bencuomnijhbsvwvklb = 2.0;
   private final bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv[] basndsiheptdvrcbyqo = new bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv[8];
   private int brafotyyzfhjsyvprja;
   private bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr bushhxernzkzdnjftem;
   private bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr bfabbsevsylxwdpbanr = bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO;
   private bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr bwkqsvepwxugcnpmkrn = bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO;
   private long revision;
   private long bdbnyinlimgmqckkyxa;
   private int bzyczqyppekwljqpwgv;
   private boolean beuezfjajhufugurfhq;

   public boolean bkctflqpmnptkckehdv(long var1, int var3, long var4, bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var6, boolean var7) {
      if (var6 != null
         && var6.finite()
         && (
            this.bushhxernzkzdnjftem == null
               || var1 > this.revision && var3 >= this.bzyczqyppekwljqpwgv && bjbuqboszjjecjhwvtr(var4, this.bdbnyinlimgmqckkyxa) >= 0L
         )) {
         bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var8 = this.bushhxernzkzdnjftem;
         int var9 = this.bzyczqyppekwljqpwgv;
         long var10 = this.bdbnyinlimgmqckkyxa;
         bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var12 = var8 == null ? bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO : bkctflqpmnptkckehdv(var6, var8);
         boolean var13 = benumylyzzmtucdkghr(this.bwkqsvepwxugcnpmkrn, var12);
         this.bushhxernzkzdnjftem = var6;
         this.revision = var1;
         this.bzyczqyppekwljqpwgv = var3;
         this.bdbnyinlimgmqckkyxa = var4;
         if (var8 == null || var7 || !var12.finite() || bkctflqpmnptkckehdv(var12) > 4.0) {
            this.berjbywpyfxessjvuew();
            this.bpqnmozdjfrrtfublqg();
            return true;
         } else if (bkctflqpmnptkckehdv(var12) == 0.0) {
            this.berjbywpyfxessjvuew();
            this.bpqnmozdjfrrtfublqg();
            this.beuezfjajhufugurfhq = true;
            return true;
         } else {
            if (var13) {
               this.berjbywpyfxessjvuew();
               if (bjbuqboszjjecjhwvtr(var4, var10) <= 250000000L) {
                  this.bkctflqpmnptkckehdv(new bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv(var8, var9, var10));
               }
            }

            this.btewvctgzwuxdhjclwb(var4);
            this.bpqnmozdjfrrtfublqg();
            this.bwkqsvepwxugcnpmkrn = var12;
            this.bwmlakgtkqfmidtawwj();
            return true;
         }
      } else {
         this.berjbywpyfxessjvuew();
         return false;
      }
   }

   public bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw bqxnpeqcjtzsnnivdcq(long var1) {
      if (this.bushhxernzkzdnjftem == null) {
         return new bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw(null, 0L, 0, 0L, -1L, bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO, false);
      } else {
         long var3 = bjbuqboszjjecjhwvtr(var1, this.bdbnyinlimgmqckkyxa);
         boolean var5 = this.beuezfjajhufugurfhq && var3 >= 0L && var3 <= 200000000L;
         return new bosdmaisuxpyedaqqvy.bfxqezogxjgsojjjzvw(
            this.bushhxernzkzdnjftem,
            this.revision,
            this.bzyczqyppekwljqpwgv,
            this.bdbnyinlimgmqckkyxa,
            var3,
            var5 ? this.bfabbsevsylxwdpbanr : bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO,
            var5
         );
      }
   }

   public int btmcgploydhfchbxyav() {
      return this.brafotyyzfhjsyvprja;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.berjbywpyfxessjvuew();
      this.bushhxernzkzdnjftem = null;
      this.revision = this.bdbnyinlimgmqckkyxa = 0L;
      this.bzyczqyppekwljqpwgv = 0;
   }

   private void berjbywpyfxessjvuew() {
      for (int var1 = 0; var1 < this.basndsiheptdvrcbyqo.length; var1++) {
         this.basndsiheptdvrcbyqo[var1] = null;
      }

      this.brafotyyzfhjsyvprja = 0;
      this.bfabbsevsylxwdpbanr = this.bwkqsvepwxugcnpmkrn = bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO;
      this.beuezfjajhufugurfhq = false;
   }

   private void btewvctgzwuxdhjclwb(long var1) {
      while (this.brafotyyzfhjsyvprja > 0) {
         long var3 = bjbuqboszjjecjhwvtr(var1, this.basndsiheptdvrcbyqo[0].at);
         if (var3 >= 0L && var3 <= 250000000L) {
            return;
         }

         this.bweoybuiwvofcjbfcyd();
      }

      this.bfabbsevsylxwdpbanr = this.bwkqsvepwxugcnpmkrn = bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO;
      this.beuezfjajhufugurfhq = false;
   }

   private void bpqnmozdjfrrtfublqg() {
      this.bkctflqpmnptkckehdv(new bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv(this.bushhxernzkzdnjftem, this.bzyczqyppekwljqpwgv, this.bdbnyinlimgmqckkyxa));
   }

   private void bkctflqpmnptkckehdv(bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv var1) {
      if (this.brafotyyzfhjsyvprja > 0) {
         bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv var2 = this.basndsiheptdvrcbyqo[this.brafotyyzfhjsyvprja - 1];
         if (var2.tick == var1.tick || var2.at == var1.at) {
            this.basndsiheptdvrcbyqo[this.brafotyyzfhjsyvprja - 1] = var1;
            return;
         }
      }

      if (this.brafotyyzfhjsyvprja == this.basndsiheptdvrcbyqo.length) {
         this.bweoybuiwvofcjbfcyd();
      }

      this.basndsiheptdvrcbyqo[this.brafotyyzfhjsyvprja++] = var1;
   }

   private void bweoybuiwvofcjbfcyd() {
      for (int var1 = 1; var1 < this.brafotyyzfhjsyvprja; var1++) {
         this.basndsiheptdvrcbyqo[var1 - 1] = this.basndsiheptdvrcbyqo[var1];
      }

      this.basndsiheptdvrcbyqo[--this.brafotyyzfhjsyvprja] = null;
   }

   private void bwmlakgtkqfmidtawwj() {
      this.bfabbsevsylxwdpbanr = bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr.ZERO;
      this.beuezfjajhufugurfhq = false;
      if (this.brafotyyzfhjsyvprja >= 2) {
         bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv var1 = this.basndsiheptdvrcbyqo[0];
         long var2 = bjbuqboszjjecjhwvtr(this.bdbnyinlimgmqckkyxa, var1.at);
         if (var2 >= 40000000L && var2 <= 250000000L) {
            bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var4 = bkctflqpmnptkckehdv(this.bushhxernzkzdnjftem, var1.feet);
            double var5 = var2 / 5.0E7;
            bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var7 = new bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr(var4.x / var5, var4.y / var5, var4.z / var5);
            if (var7.finite() && !(bkctflqpmnptkckehdv(var7) > 3.0)) {
               this.bfabbsevsylxwdpbanr = var7;
               this.beuezfjajhufugurfhq = true;
            } else {
               this.berjbywpyfxessjvuew();
               this.bpqnmozdjfrrtfublqg();
            }
         }
      }
   }

   private static long bjbuqboszjjecjhwvtr(long var0, long var2) {
      if (var0 < var2) {
         return -1L;
      } else {
         long var4 = var0 - var2;
         return var4 < 0L ? -1L : var4;
      }
   }

   private static bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var0, bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var1
   ) {
      return new bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr(var0.x - var1.x, var0.y - var1.y, var0.z - var1.z);
   }

   private static double bkctflqpmnptkckehdv(bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var0) {
      return Math.hypot(Math.hypot(var0.x, var0.y), var0.z);
   }

   private static boolean benumylyzzmtucdkghr(bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var0, bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var1) {
      return biwzzcptwarlwsbpttu(var0.x, var1.x) || biwzzcptwarlwsbpttu(var0.y, var1.y) || biwzzcptwarlwsbpttu(var0.z, var1.z);
   }

   private static boolean biwzzcptwarlwsbpttu(double var0, double var2) {
      return Math.abs(var0) > 1.0E-9 && Math.abs(var2) > 1.0E-9 && Math.signum(var0) != Math.signum(var2);
   }

   public record benumylyzzmtucdkghr(double x, double y, double z) {
      public static final bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr ZERO = new bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr(0.0, 0.0, 0.0);

      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public record bfxqezogxjgsojjjzvw(
      bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr feet,
      long revision,
      int clientTick,
      long receivedAtNanos,
      long ageNanos,
      bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr velocity,
      boolean motionTrusted
   ) {
      public boolean available() {
         return this.feet != null && this.feet.finite();
      }

      public bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr approachPoint(double var1) {
         if (this.available()
            && this.motionTrusted
            && this.velocity != null
            && this.velocity.finite()
            && !(bosdmaisuxpyedaqqvy.bkctflqpmnptkckehdv(this.velocity) > 3.0)
            && this.ageNanos >= 0L
            && this.ageNanos <= 200000000L
            && Double.isFinite(var1)
            && !(var1 < 0.0)) {
            double var3 = Math.min(2.0, this.ageNanos / 5.0E7 + var1);
            bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr var5 = new bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr(
               this.feet.x + this.velocity.x * var3, this.feet.y + this.velocity.y * var3, this.feet.z + this.velocity.z * var3
            );
            return var5.finite() ? var5 : this.feet;
         } else {
            return this.feet;
         }
      }
   }

   private record bkctflqpmnptkckehdv(bosdmaisuxpyedaqqvy.benumylyzzmtucdkghr feet, int tick, long at) {
   }
}
