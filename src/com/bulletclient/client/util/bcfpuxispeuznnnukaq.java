package com.bulletclient.client.util;

public final class bcfpuxispeuznnnukaq {
   private int bbmaotedbiabletpcpl = Integer.MIN_VALUE;
   private long bqhrrtamxkinemllzed;
   private boolean bsotslogqzipufbuheb;

   public boolean bsxubcxqdnuuobulofm(int var1, long var2) {
      return var1 != this.bbmaotedbiabletpcpl && (!this.bsotslogqzipufbuheb || var2 - this.bqhrrtamxkinemllzed >= 0L);
   }

   public void buwpotudoctfmwsyugj(int var1) {
      this.bbmaotedbiabletpcpl = var1;
   }

   public void bkctflqpmnptkckehdv(long var1, double var3, boolean var5) {
      if (var5) {
         if (!Double.isFinite(var3) || var3 <= 0.0) {
            throw new IllegalArgumentException("CPS must be finite and positive");
         } else if (var3 >= 20.0) {
            this.bsotslogqzipufbuheb = false;
         } else {
            this.bqhrrtamxkinemllzed = var1 + Math.max(1L, (long)(1.0E9 / var3));
            this.bsotslogqzipufbuheb = true;
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbmaotedbiabletpcpl = Integer.MIN_VALUE;
      this.bqhrrtamxkinemllzed = 0L;
      this.bsotslogqzipufbuheb = false;
   }
}
