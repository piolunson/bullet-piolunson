package com.bulletclient.client.util;

public final class beoczkrztkeqinsydnn {
   private beoczkrztkeqinsydnn() {
   }

   public static boolean bagcucvjsrtjjyvbiaa(int var0) {
      return var0 == 0;
   }

   public static int bxdqzobyltkxlokvcvp(int var0, boolean var1) {
      return var1 ? 4 : var0;
   }

   public static boolean bkctflqpmnptkckehdv(double var0, double var2, float var4, double var5, double var7) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var5) && Double.isFinite(var7) && Float.isFinite(var4)) {
         double var9 = Math.toRadians(var4);
         return -Math.sin(var9) * (var5 - var0) + Math.cos(var9) * (var7 - var2) > 0.0;
      } else {
         return false;
      }
   }

   public static beoczkrztkeqinsydnn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      beoczkrztkeqinsydnn.benumylyzzmtucdkghr var0, beoczkrztkeqinsydnn.benumylyzzmtucdkghr var1, double var2
   ) {
      if (var0 == null || !var0.finite()) {
         return null;
      } else if (var1 != null && var1.finite() && Double.isFinite(var2)) {
         double var4 = Math.max(0.0, Math.min(3.0, var2));
         double var6 = var1.x * var4;
         double var8 = var1.z * var4;
         double var10 = Math.hypot(var6, var8);
         if (!Double.isFinite(var10)) {
            return var0;
         } else {
            if (var10 > 2.2) {
               var6 *= 2.2 / var10;
               var8 *= 2.2 / var10;
            }

            return new beoczkrztkeqinsydnn.benumylyzzmtucdkghr(var0.x + var6, var0.y, var0.z + var8);
         }
      } else {
         return var0;
      }
   }

   public static boolean bsnsgoscledcgljnroo(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2) && var2 >= 0.0 && var2 < 1.0 && var0 > 0.0 && var2 * 100.0 < Math.min(100.0, var0);
   }

   public record benumylyzzmtucdkghr(double x, double y, double z) {
      public boolean finite() {
         return Double.isFinite(this.x) && Double.isFinite(this.y) && Double.isFinite(this.z);
      }
   }

   public record bfxqezogxjgsojjjzvw(Object player, Object world, Object connection) {
      public boolean complete() {
         return this.player != null && this.world != null && this.connection != null;
      }

      public boolean same(beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw var1) {
         return this.complete() && var1 != null && this.player == var1.player && this.world == var1.world && this.connection == var1.connection;
      }
   }

   public record bkctflqpmnptkckehdv(
      boolean enabled,
      boolean sameScene,
      boolean validPlayerTarget,
      boolean excluded,
      boolean screenFree,
      boolean focused,
      boolean ownerFree,
      boolean slotReady,
      boolean nativePhase,
      boolean poseReady,
      boolean rayReady
   ) {
      public boolean permitsUse() {
         return this.enabled
            && this.sameScene
            && this.validPlayerTarget
            && !this.excluded
            && this.screenFree
            && this.focused
            && this.ownerFree
            && this.slotReady
            && this.nativePhase
            && this.poseReady
            && this.rayReady;
      }
   }

   public static final class bsxubcxqdnuuobulofm {
      private beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw bwhlpqkksquimlmqtfy;
      private Object bdsciqtqgzqcygrvnsw;
      private int bkdughdddoavqyueddr = -1;
      private long bsmtgtulcwfvyfyzmlv;
      private long btymvqlshteuqoojcgx;
      private long bapspsqihenlxyqfgpw;
      private long beyikgbjezinfruipgi = Long.MIN_VALUE;

      public boolean bkctflqpmnptkckehdv(beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw var1, Object var2, int var3, long var4, int var6) {
         if (this.bdsciqtqgzqcygrvnsw == null && var1 != null && var1.complete() && var2 != null && var3 >= 0 && var4 >= 0L && var6 >= 1 && var6 <= 100) {
            this.bwhlpqkksquimlmqtfy = var1;
            this.bdsciqtqgzqcygrvnsw = var2;
            this.bkdughdddoavqyueddr = var3;
            this.bsmtgtulcwfvyfyzmlv = this.bapspsqihenlxyqfgpw = var4;
            this.btymvqlshteuqoojcgx = var4 + var6;
            this.beyikgbjezinfruipgi = Long.MIN_VALUE;
            return true;
         } else {
            return false;
         }
      }

      public boolean active() {
         return this.bdsciqtqgzqcygrvnsw != null;
      }

      public boolean bkctflqpmnptkckehdv(beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw var1, Object var2, int var3, long var4) {
         return this.bdsciqtqgzqcygrvnsw != null
            && this.bwhlpqkksquimlmqtfy.same(var1)
            && var2 == this.bdsciqtqgzqcygrvnsw
            && var3 == this.bkdughdddoavqyueddr
            && var4 >= this.bsmtgtulcwfvyfyzmlv
            && var4 <= this.btymvqlshteuqoojcgx;
      }

      public boolean benumylyzzmtucdkghr(beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw var1, Object var2, int var3, long var4) {
         if (this.bkctflqpmnptkckehdv(var1, var2, var3, var4) && var4 >= this.bapspsqihenlxyqfgpw && var4 != this.beyikgbjezinfruipgi) {
            this.beyikgbjezinfruipgi = var4;
            return true;
         } else {
            return false;
         }
      }

      public void bvgzgwrclrwtmyyzdmz(long var1, boolean var3) {
         if (this.active() && var1 == this.beyikgbjezinfruipgi) {
            if (var3) {
               this.bupjcdexpmkvgzzrtxp();
            } else {
               this.bapspsqihenlxyqfgpw = var1 + 1L;
            }
         }
      }

      public long bcvkckrnswiovvfptmk() {
         return this.btymvqlshteuqoojcgx;
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bwhlpqkksquimlmqtfy = null;
         this.bdsciqtqgzqcygrvnsw = null;
         this.bkdughdddoavqyueddr = -1;
         this.bsmtgtulcwfvyfyzmlv = this.btymvqlshteuqoojcgx = this.bapspsqihenlxyqfgpw = 0L;
         this.beyikgbjezinfruipgi = Long.MIN_VALUE;
      }
   }

   public static final class bvvjsfohvxmiundfxqx {
      private beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw bwhlpqkksquimlmqtfy;
      private Object bdsciqtqgzqcygrvnsw;
      private int id;
      private long tick;
      private beoczkrztkeqinsydnn.benumylyzzmtucdkghr bujyknyvdgegwaxqcou;

      public void bkctflqpmnptkckehdv(
         beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw var1, Object var2, int var3, long var4, beoczkrztkeqinsydnn.benumylyzzmtucdkghr var6
      ) {
         if (var1 != null && var1.complete() && var2 != null && var3 >= 0 && var4 >= 0L && var6 != null && var6.finite()) {
            this.bwhlpqkksquimlmqtfy = var1;
            this.bdsciqtqgzqcygrvnsw = var2;
            this.id = var3;
            this.tick = var4;
            this.bujyknyvdgegwaxqcou = var6;
         }
      }

      public beoczkrztkeqinsydnn.benumylyzzmtucdkghr benumylyzzmtucdkghr(
         beoczkrztkeqinsydnn.bfxqezogxjgsojjjzvw var1, Object var2, int var3, long var4, beoczkrztkeqinsydnn.benumylyzzmtucdkghr var6
      ) {
         long var7 = var4 - this.tick;
         if (this.bujyknyvdgegwaxqcou != null
            && this.bwhlpqkksquimlmqtfy.same(var1)
            && this.bdsciqtqgzqcygrvnsw == var2
            && this.id == var3
            && var7 >= 0L
            && var7 <= 3L) {
            return this.bujyknyvdgegwaxqcou;
         } else {
            return var6 != null && var6.finite() ? var6 : new beoczkrztkeqinsydnn.benumylyzzmtucdkghr(0.0, 0.0, 0.0);
         }
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bwhlpqkksquimlmqtfy = null;
         this.bdsciqtqgzqcygrvnsw = null;
         this.bujyknyvdgegwaxqcou = null;
         this.tick = 0L;
         this.id = -1;
      }
   }
}
