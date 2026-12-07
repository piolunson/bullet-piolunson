package com.bulletclient.client.util.sky;

public final class btewvctgzwuxdhjclwb {
   private long bxolkndflcktcwfxvui;
   private double seconds;

   public float benumylyzzmtucdkghr(long var1, float var3) {
      if (this.bxolkndflcktcwfxvui != 0L) {
         double var4 = Math.clamp((var1 - this.bxolkndflcktcwfxvui) * 1.0E-9, 0.0, 0.25);
         float var6 = Float.isFinite(var3) ? Math.clamp(var3, 0.0F, 3.0F) : 0.0F;
         this.seconds += var4 * var6;
      }

      this.bxolkndflcktcwfxvui = var1;
      return (float)this.seconds;
   }

   public void btbtzivbzvkhofwcpyp() {
      this.bxolkndflcktcwfxvui = 0L;
   }
}
