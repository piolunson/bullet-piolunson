package com.bulletclient.client.util;

public final class bewdjcrnvacfjnhmgbi {
   private long bxolkndflcktcwfxvui;
   private boolean bzkstwxwvmfnbzwwxya;
   private double bpugbfdbyrbhzohpmnh;
   private double bgvicxgpuhhuxgplubv;

   public float bfxqezogxjgsojjjzvw(long var1, double var3) {
      double var5 = Double.isFinite(var3) ? Math.clamp(var3, 0.0, 3.0) : 0.0;
      if (this.bzkstwxwvmfnbzwwxya) {
         long var7 = var1 - this.bxolkndflcktcwfxvui;
         if (var7 > 0L) {
            double var9 = Math.min(0.25, var7 * 1.0E-9) * this.bgvicxgpuhhuxgplubv;
            this.bpugbfdbyrbhzohpmnh = (this.bpugbfdbyrbhzohpmnh + var9 * 1.4) % (Math.PI * 2);
            this.bxolkndflcktcwfxvui = var1;
         }
      } else {
         this.bzkstwxwvmfnbzwwxya = true;
         this.bxolkndflcktcwfxvui = var1;
      }

      this.bgvicxgpuhhuxgplubv = var5;
      return (float)this.bpugbfdbyrbhzohpmnh;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bzkstwxwvmfnbzwwxya = false;
      this.bxolkndflcktcwfxvui = 0L;
      this.bpugbfdbyrbhzohpmnh = this.bgvicxgpuhhuxgplubv = 0.0;
   }
}
