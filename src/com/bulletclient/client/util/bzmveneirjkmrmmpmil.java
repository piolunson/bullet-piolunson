package com.bulletclient.client.util;

public final class bzmveneirjkmrmmpmil {
   private long bxolkndflcktcwfxvui;
   private boolean bzkstwxwvmfnbzwwxya;
   private double bpugbfdbyrbhzohpmnh;
   private double bgvicxgpuhhuxgplubv;

   public double bvvjsfohvxmiundfxqx(long var1, double var3) {
      double var5 = Double.isFinite(var3) ? Math.clamp(var3, 0.0, 4.0) : 0.0;
      if (this.bzkstwxwvmfnbzwwxya) {
         long var7 = var1 - this.bxolkndflcktcwfxvui;
         if (var7 > 0L) {
            this.bpugbfdbyrbhzohpmnh = (this.bpugbfdbyrbhzohpmnh + Math.min(0.2, var7 * 1.0E-9) * this.bgvicxgpuhhuxgplubv * 0.9) % (Math.PI * 2);
            this.bxolkndflcktcwfxvui = var1;
         }
      } else {
         this.bzkstwxwvmfnbzwwxya = true;
         this.bxolkndflcktcwfxvui = var1;
      }

      this.bgvicxgpuhhuxgplubv = var5;
      return this.bpugbfdbyrbhzohpmnh;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bzkstwxwvmfnbzwwxya = false;
      this.bxolkndflcktcwfxvui = 0L;
      this.bpugbfdbyrbhzohpmnh = this.bgvicxgpuhhuxgplubv = 0.0;
   }
}
