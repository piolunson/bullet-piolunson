package com.bulletclient.client.util;

import java.nio.ByteBuffer;

public final class blsagclgmzaezhezdfp {
   public static final int bgdmdapukhwssfthtjf = 64;
   static final double bhjftttpaalrkajacqm = 1.4;

   public static float benumylyzzmtucdkghr(double var0, float var2) {
      return Double.isFinite(var0) && !(var0 <= 0.0) && Float.isFinite(var2) && !(var2 <= 0.0F)
         ? (float)(var0 * (Math.min(3.0F, var2) * 1.4) % (Math.PI * 2))
         : 0.0F;
   }

   public static void bkctflqpmnptkckehdv(
      ByteBuffer var0, int var1, int var2, double var3, blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var5, float var6, float var7, float var8
   ) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var6, var7);
      if (var5.style().blmrbbadeesivaszqmh()) {
         var0.putFloat(12, bssjifcbliuubueddkh(var8, 0.0F, (float) (Math.PI * 2), 0.0F));
      }
   }

   private blsagclgmzaezhezdfp() {
   }

   public static void bkctflqpmnptkckehdv(ByteBuffer var0, blsagclgmzaezhezdfp.benumylyzzmtucdkghr var1, boolean var2) {
      if (var1 == blsagclgmzaezhezdfp.benumylyzzmtucdkghr.CAUSTIC) {
         var0.putFloat(20, var2 ? 1.0F : 0.0F);
      }
   }

   public static void bkctflqpmnptkckehdv(ByteBuffer var0, blsagclgmzaezhezdfp.benumylyzzmtucdkghr var1, int var2) {
      if (var1.blmrbbadeesivaszqmh()) {
         var0.putFloat(60, var2 & 16777215);
      }
   }

   public static boolean bgpglwpfuqryfwhmwcz(int var0, int var1) {
      return var0 > 0 && var1 > 0 && var0 <= 8192 && var1 <= 8192 && (long)var0 * var1 <= 33554432L;
   }

   public static void bkctflqpmnptkckehdv(ByteBuffer var0, int var1, int var2, double var3, blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var5) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, 0.5F, 0.5F);
   }

   public static void bkctflqpmnptkckehdv(
      ByteBuffer var0, int var1, int var2, double var3, blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var5, float var6, float var7
   ) {
      if (var0.capacity() >= 64 && bgpglwpfuqryfwhmwcz(var1, var2)) {
         double var8 = var5.style().biribzdxclpjzxxhsog() ? 1000.0 : 100.0;
         float var10 = Double.isFinite(var3) ? (float)(Math.max(0.0, var3) % var8) : 0.0F;
         var0.clear();
         var0.putFloat(var5.width())
            .putFloat(var5.glow())
            .putFloat(var5.fill())
            .putFloat(
               var5.style().blmrbbadeesivaszqmh()
                  ? benumylyzzmtucdkghr(var3, var5.speed())
                  : (var5.style().biribzdxclpjzxxhsog() ? var10 * var5.speed() : var10)
            );
         var0.putFloat(var5.style().ordinal())
            .putFloat(var5.gradient() ? 1.0F : 0.0F)
            .putFloat(bssjifcbliuubueddkh(var6, -4.0F, 5.0F, 0.5F))
            .putFloat(bssjifcbliuubueddkh(var7, -4.0F, 5.0F, 0.5F));
         bkctflqpmnptkckehdv(var0, var5.primary());
         var0.putFloat(1.0F);
         bkctflqpmnptkckehdv(var0, var5.secondary());
         var0.putFloat(1.0F);
         var0.flip();
      } else {
         throw new IllegalArgumentException("Invalid hand shader buffer or viewport");
      }
   }

   public static int brtrqdjaojhkiehriqq(float var0, float var1, float var2) {
      return Math.round(bssjifcbliuubueddkh(var0, 0.0F, 1.0F, 0.55F) * 255.0F) << 16
         | Math.round(bssjifcbliuubueddkh(var1, 0.0F, 1.0F, 0.75F) * 255.0F) << 8
         | Math.round(bssjifcbliuubueddkh(var2, 0.0F, 1.0F, 1.0F) * 255.0F);
   }

   private static void bkctflqpmnptkckehdv(ByteBuffer var0, int var1) {
      var0.putFloat((var1 >>> 16 & 0xFF) / 255.0F).putFloat((var1 >>> 8 & 0xFF) / 255.0F).putFloat((var1 & 0xFF) / 255.0F);
   }

   private static float bssjifcbliuubueddkh(float var0, float var1, float var2, float var3) {
      return Float.isFinite(var0) ? Math.max(var1, Math.min(var2, var0)) : var3;
   }

   public static enum benumylyzzmtucdkghr {
      SOLID,
      FROSTED,
      FLUID,
      NEON,
      LAVA,
      PLASMA,
      CAUSTIC,
      MIRROR;

      public boolean biribzdxclpjzxxhsog() {
         return this.ordinal() >= NEON.ordinal();
      }

      public boolean blmrbbadeesivaszqmh() {
         return this == LAVA || this == PLASMA || this == CAUSTIC;
      }
   }

   public record bkctflqpmnptkckehdv(
      blsagclgmzaezhezdfp.benumylyzzmtucdkghr style,
      int primary,
      int secondary,
      float fill,
      float glow,
      float width,
      float radius,
      float speed,
      boolean gradient
   ) {
      public bkctflqpmnptkckehdv(
         blsagclgmzaezhezdfp.benumylyzzmtucdkghr style,
         int primary,
         int secondary,
         float fill,
         float glow,
         float width,
         float radius,
         float speed,
         boolean gradient
      ) {
         style = style == null ? blsagclgmzaezhezdfp.benumylyzzmtucdkghr.SOLID : style;
         fill = blsagclgmzaezhezdfp.bssjifcbliuubueddkh(fill, 0.0F, 1.0F, 0.35F);
         glow = blsagclgmzaezhezdfp.bssjifcbliuubueddkh(glow, 0.0F, 24.0F, 24.0F);
         width = blsagclgmzaezhezdfp.bssjifcbliuubueddkh(width, 1.0F, 6.0F, 3.0F);
         radius = blsagclgmzaezhezdfp.bssjifcbliuubueddkh(radius, 0.0F, 24.0F, 7.0F);
         speed = blsagclgmzaezhezdfp.bssjifcbliuubueddkh(speed, 0.0F, 3.0F, 0.65F);
         this.style = style;
         this.primary = primary;
         this.secondary = secondary;
         this.fill = fill;
         this.glow = glow;
         this.width = width;
         this.radius = radius;
         this.speed = speed;
         this.gradient = gradient;
      }
   }
}
