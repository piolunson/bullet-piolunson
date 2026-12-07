package com.bulletclient.client.util;

public final class busbuyzahblgicbusjp {
   public static final int bavkjozmgfrdqoxlbhp = 36095;
   public static final int bginybjecnewpagukbi = 273018;
   private static final double bxuskqgrbzgxgmizksg = 0.055;
   private static final busbuyzahblgicbusjp.benumylyzzmtucdkghr bwsorgakviprykcbzod = new busbuyzahblgicbusjp.benumylyzzmtucdkghr(
      36095, 273018, 2.0F, 1.0F, 0.25F, 12.0F, 0.75F, 1.0F, 0.5F, false, true
   );

   private busbuyzahblgicbusjp() {
   }

   public static busbuyzahblgicbusjp.benumylyzzmtucdkghr bqdyjafioxmoymenwwz() {
      return bwsorgakviprykcbzod;
   }

   public static busbuyzahblgicbusjp.benumylyzzmtucdkghr bkctflqpmnptkckehdv(busbuyzahblgicbusjp.benumylyzzmtucdkghr var0) {
      return var0 == null ? bwsorgakviprykcbzod : var0;
   }

   public static int bfxqezogxjgsojjjzvw(float var0, float var1, float var2, int var3) {
      return Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2)
         ? bcudvbdttacvnqiwvuu(var0) << 16 | bcudvbdttacvnqiwvuu(var1) << 8 | bcudvbdttacvnqiwvuu(var2)
         : var3 & 16777215;
   }

   public static busbuyzahblgicbusjp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(busbuyzahblgicbusjp.benumylyzzmtucdkghr var0, double var1, Integer var3) {
      busbuyzahblgicbusjp.benumylyzzmtucdkghr var4 = bkctflqpmnptkckehdv(var0);
      int var5 = var4.color1();
      int var6 = var4.color2();
      if (var4.teamColors() && var3 != null && var3 >= 0 && var3 <= 16777215) {
         var5 = var3;
         var6 = brtrqdjaojhkiehriqq(var5, 0.32);
      }

      double var7 = 0.0;
      if (var4.speed() > 0.0F && Double.isFinite(var1)) {
         double var9 = 4.0 / var4.speed();
         double var11 = var1 % var9 / var9 * (Math.PI * 2);
         var7 = Math.sin(var11) * 0.055;
      }

      return new busbuyzahblgicbusjp.bkctflqpmnptkckehdv(var4, var5, var6, var7);
   }

   public static int bkctflqpmnptkckehdv(busbuyzahblgicbusjp.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, double var7, float var9) {
      if (var0 == null) {
         return 0;
      } else {
         double var10 = var1 + var3;
         double var12 = 0.5;
         if (Double.isFinite(var10) && Double.isFinite(var5) && Double.isFinite(var7) && var7 > 0.0) {
            double var14 = (var10 - var5) / var7;
            if (Double.isFinite(var14)) {
               var12 = bhcptxmfkkfatanvrjg(var14);
            }
         }

         double var19 = bhcptxmfkkfatanvrjg((var12 - 0.5) * var0.params().gradientScale() + 0.5);
         var19 = bhcptxmfkkfatanvrjg(var19 + var0.pulse() * (4.0 * var19 * (1.0 - var19)));
         int var16 = Math.round(bvvjsfohvxmiundfxqx(var9, 0.0F, 0.0F, 1.0F) * 255.0F);
         int var17 = var0.secondary();
         int var18 = var0.primary();
         return var16 << 24
            | bfxqezogxjgsojjjzvw(var17 >>> 16, var18 >>> 16, var19) << 16
            | bfxqezogxjgsojjjzvw(var17 >>> 8, var18 >>> 8, var19) << 8
            | bfxqezogxjgsojjjzvw(var17, var18, var19);
      }
   }

   private static int bcudvbdttacvnqiwvuu(float var0) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, var0)) * 255.0F);
   }

   private static int bfxqezogxjgsojjjzvw(int var0, int var1, double var2) {
      int var4 = var0 & 0xFF;
      return (int)Math.round(var4 + ((var1 & 0xFF) - var4) * var2);
   }

   private static int brtrqdjaojhkiehriqq(int var0, double var1) {
      return (int)Math.round((var0 >>> 16 & 0xFF) * var1) << 16 | (int)Math.round((var0 >>> 8 & 0xFF) * var1) << 8 | (int)Math.round((var0 & 0xFF) * var1);
   }

   private static float bvvjsfohvxmiundfxqx(float var0, float var1, float var2, float var3) {
      return Float.isFinite(var0) ? Math.max(var2, Math.min(var3, var0)) : var1;
   }

   private static double bhcptxmfkkfatanvrjg(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }

   public record benumylyzzmtucdkghr(
      int color1,
      int color2,
      float lineWidth,
      float outlineAlpha,
      float fillAlpha,
      float glowRadius,
      float glowIntensity,
      float gradientScale,
      float speed,
      boolean teamColors,
      boolean throughWalls
   ) {
      public benumylyzzmtucdkghr(
         int color1,
         int color2,
         float lineWidth,
         float outlineAlpha,
         float fillAlpha,
         float glowRadius,
         float glowIntensity,
         float gradientScale,
         float speed,
         boolean teamColors,
         boolean throughWalls
      ) {
         color1 &= 16777215;
         color2 &= 16777215;
         lineWidth = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(lineWidth, 2.0F, 0.5F, 6.0F);
         outlineAlpha = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(outlineAlpha, 1.0F, 0.0F, 1.0F);
         fillAlpha = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(fillAlpha, 0.25F, 0.0F, 1.0F);
         glowRadius = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(glowRadius, 12.0F, 0.0F, 32.0F);
         glowIntensity = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(glowIntensity, 0.75F, 0.0F, 2.0F);
         gradientScale = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(gradientScale, 1.0F, 0.25F, 4.0F);
         speed = busbuyzahblgicbusjp.bvvjsfohvxmiundfxqx(speed, 0.5F, 0.0F, 3.0F);
         this.color1 = color1;
         this.color2 = color2;
         this.lineWidth = lineWidth;
         this.outlineAlpha = outlineAlpha;
         this.fillAlpha = fillAlpha;
         this.glowRadius = glowRadius;
         this.glowIntensity = glowIntensity;
         this.gradientScale = gradientScale;
         this.speed = speed;
         this.teamColors = teamColors;
         this.throughWalls = throughWalls;
      }
   }

   public record bkctflqpmnptkckehdv(busbuyzahblgicbusjp.benumylyzzmtucdkghr params, int primary, int secondary, double pulse) {
      public bkctflqpmnptkckehdv(busbuyzahblgicbusjp.benumylyzzmtucdkghr params, int primary, int secondary, double pulse) {
         params = busbuyzahblgicbusjp.bkctflqpmnptkckehdv(params);
         primary &= 16777215;
         secondary &= 16777215;
         pulse = Double.isFinite(pulse) ? Math.max(-0.055, Math.min(0.055, pulse)) : 0.0;
         this.params = params;
         this.primary = primary;
         this.secondary = secondary;
         this.pulse = pulse;
      }
   }
}
