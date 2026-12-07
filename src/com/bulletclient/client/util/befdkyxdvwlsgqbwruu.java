package com.bulletclient.client.util;

public final class befdkyxdvwlsgqbwruu {
   private final befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv bajyhfqosbyulyqnqrj = new befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv();
   private final befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv bkzymfvbvjzciyvdxpk = new befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv();
   private double byqsruheltqwesmomco;
   private double yaw;
   private double pitch;

   public double yaw() {
      return this.yaw;
   }

   public double pitch() {
      return this.pitch;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bajyhfqosbyulyqnqrj.bymgvkrcaldthpxymwk = this.bkzymfvbvjzciyvdxpk.bymgvkrcaldthpxymwk = 0.0;
      this.byqsruheltqwesmomco = this.yaw = this.pitch = 0.0;
   }

   public void benumylyzzmtucdkghr(double var1, double var3, double var5, double var7, double var9, double var11) {
      if (Double.isFinite(var1)
         && Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var9)
         && !(var9 <= 0.0)
         && Double.isFinite(var11)
         && !(var11 <= 0.0)) {
         if (var9 != this.byqsruheltqwesmomco) {
            this.bobwzwehhhdsnmvhjhg();
         }

         this.byqsruheltqwesmomco = var9;
         this.yaw = this.bajyhfqosbyulyqnqrj.bupjcdexpmkvgzzrtxp(var1, Math.min(Math.abs(var5), var11), var9);
         this.pitch = this.bkzymfvbvjzciyvdxpk.bupjcdexpmkvgzzrtxp(var3, Math.min(Math.abs(var7), var11), var9);
         double var13 = Math.hypot(this.yaw, this.pitch);
         if (var13 > var11) {
            this.yaw = barmyywqevseuzkmjfd.bobwzwehhhdsnmvhjhg(this.yaw * var11 / var13, var9);
            this.pitch = barmyywqevseuzkmjfd.bobwzwehhhdsnmvhjhg(this.pitch * var11 / var13, var9);
            this.bajyhfqosbyulyqnqrj.bymgvkrcaldthpxymwk = this.bkzymfvbvjzciyvdxpk.bymgvkrcaldthpxymwk = 0.0;
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private static final class bkctflqpmnptkckehdv {
      private double bymgvkrcaldthpxymwk;

      private double bupjcdexpmkvgzzrtxp(double var1, double var3, double var5) {
         if (var1 != 0.0 && !(var3 < var5)) {
            if (var1 * this.bymgvkrcaldthpxymwk < 0.0) {
               this.bymgvkrcaldthpxymwk = 0.0;
            }

            double var7 = Math.copySign(Math.min(Math.abs(var1 + this.bymgvkrcaldthpxymwk), var3), var1);
            double var9 = barmyywqevseuzkmjfd.bobwzwehhhdsnmvhjhg(var7, var5);
            this.bymgvkrcaldthpxymwk = Math.copySign(Math.min(Math.abs(var7 - var9), Math.nextDown(var5)), var1);
            return var9;
         } else {
            this.bymgvkrcaldthpxymwk = 0.0;
            return 0.0;
         }
      }
   }
}
