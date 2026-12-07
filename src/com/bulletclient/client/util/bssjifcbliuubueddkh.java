package com.bulletclient.client.util;

public final class bssjifcbliuubueddkh {
   private static final long bctynadxavyevqxjlph = 250000000L;
   private boolean bzkstwxwvmfnbzwwxya;
   private long bjimnofdxyiqihfyyma;

   public bssjifcbliuubueddkh.bkctflqpmnptkckehdv bgfnbmapexybopiwsny(long var1) {
      if (!this.bzkstwxwvmfnbzwwxya) {
         this.bzkstwxwvmfnbzwwxya = true;
         this.bjimnofdxyiqihfyyma = var1;
         return new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(0.016666666666666666, true);
      } else {
         long var3 = var1 - this.bjimnofdxyiqihfyyma;
         if (var3 <= 0L) {
            return new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(0.0, false);
         } else {
            this.bjimnofdxyiqihfyyma = var1;
            return var3 > 250000000L
               ? new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(0.0, true)
               : new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(var3 / 1.0E9, false);
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bzkstwxwvmfnbzwwxya = false;
   }

   public record bkctflqpmnptkckehdv(double seconds, boolean restarted) {
   }
}
