package com.bulletclient.client.util;

public final class bqkikojboqlzerjlvfe {
   public static final long btdjovbaqwqylovjyqr = 2100000000L;
   private static final long bszfeyexnyiavlnbszr = 220000000L;
   private static final long balxeztcxzakcomedld = 1450000000L;
   private static final bqkikojboqlzerjlvfe.bkctflqpmnptkckehdv bupzijcwnyvqknjqded = new bqkikojboqlzerjlvfe.bkctflqpmnptkckehdv(false, 0.0F, 0.0F, 1.0F, 0.0F);
   private boolean bbddbjsdejmpxqyokhn;
   private boolean bejuzdmlwjowysmpdrs;
   private long bdleevxvshvexibubff;
   private long bjrwiqlwsybcwgkvynh;

   public void bogltrkimytylbnqqve(long var1) {
      if (!this.bbddbjsdejmpxqyokhn && !this.bejuzdmlwjowysmpdrs) {
         this.bbddbjsdejmpxqyokhn = true;
         this.bdleevxvshvexibubff = var1;
      }
   }

   public bqkikojboqlzerjlvfe.bkctflqpmnptkckehdv bgjteigzdwujuwlzuto(long var1) {
      if (this.bbddbjsdejmpxqyokhn && !this.bejuzdmlwjowysmpdrs) {
         this.bjrwiqlwsybcwgkvynh = Math.max(this.bjrwiqlwsybcwgkvynh, Math.max(0L, var1 - this.bdleevxvshvexibubff));
         if (this.bjrwiqlwsybcwgkvynh >= 2100000000L) {
            this.bejuzdmlwjowysmpdrs = true;
            return bupzijcwnyvqknjqded;
         } else {
            float var3 = bpskbznkvmhcbkdfnsl((float)this.bjrwiqlwsybcwgkvynh / 2.2E8F);
            float var4 = 1.0F - bpskbznkvmhcbkdfnsl((float)(this.bjrwiqlwsybcwgkvynh - 1450000000L) / 6.5E8F);
            float var5 = (float)(this.bjrwiqlwsybcwgkvynh % 950000000L) / 9.5E8F;
            return new bqkikojboqlzerjlvfe.bkctflqpmnptkckehdv(true, var4, var3 * var4, var3, var5);
         }
      } else {
         return bupzijcwnyvqknjqded;
      }
   }

   public float progress() {
      return Math.max(0.0F, Math.min(1.0F, (float)this.bjrwiqlwsybcwgkvynh / 2.1E9F));
   }

   public void baslxqtbkepyphpwjjd() {
      if (this.bbddbjsdejmpxqyokhn) {
         this.bejuzdmlwjowysmpdrs = true;
      }
   }

   private static float bpskbznkvmhcbkdfnsl(float var0) {
      float var1 = Math.max(0.0F, Math.min(1.0F, var0));
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   public record bkctflqpmnptkckehdv(boolean visible, float scrimOpacity, float brandOpacity, float entrance, float linePhase) {
   }
}
