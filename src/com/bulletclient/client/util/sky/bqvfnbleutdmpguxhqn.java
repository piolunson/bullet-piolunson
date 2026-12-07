package com.bulletclient.client.util.sky;

public record bqvfnbleutdmpguxhqn(
   boolean enabled, float opacity, boolean gradient, bduerghvnfxovuowvek.bkctflqpmnptkckehdv color, bduerghvnfxovuowvek.bkctflqpmnptkckehdv topColor
) {
   public bqvfnbleutdmpguxhqn(
      boolean enabled, float opacity, boolean gradient, bduerghvnfxovuowvek.bkctflqpmnptkckehdv color, bduerghvnfxovuowvek.bkctflqpmnptkckehdv topColor
   ) {
      opacity = Float.isFinite(opacity) ? Math.clamp(opacity, 0.0F, 1.0F) : 0.0F;
      color = color == null ? new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(0.32F, 0.62F, 0.78F) : color;
      topColor = topColor == null ? new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(0.12F, 0.24F, 0.48F) : topColor;
      this.enabled = enabled;
      this.opacity = opacity;
      this.gradient = gradient;
      this.color = color;
      this.topColor = topColor;
   }

   public static bqvfnbleutdmpguxhqn disabled() {
      return new bqvfnbleutdmpguxhqn(false, 0.0F, false, null, null);
   }

   public boolean visible() {
      return this.enabled && this.opacity > 0.0F;
   }

   public static float distance(double var0) {
      return Double.isFinite(var0) ? (float)Math.clamp(var0, 4.0, 512.0) : 96.0F;
   }

   public static float startPercent(double var0) {
      return Double.isFinite(var0) ? (float)Math.clamp(var0, 0.0, 95.0) : 35.0F;
   }

   public static float startDistance(double var0, double var2, boolean var4, double var5) {
      float var7 = distance(var0);
      return !var4 ? var7 * startPercent(var2) * 0.01F : (float)Math.clamp(Double.isFinite(var5) ? var5 : 34.0, 0.0, var7 - 1.0);
   }

   public bduerghvnfxovuowvek.bkctflqpmnptkckehdv colorAt(float var1) {
      float var2 = this.gradient && Float.isFinite(var1) ? Math.clamp(var1, 0.0F, 1.0F) : 0.0F;
      return new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
         this.color.red() + (this.topColor.red() - this.color.red()) * var2,
         this.color.green() + (this.topColor.green() - this.color.green()) * var2,
         this.color.blue() + (this.topColor.blue() - this.color.blue()) * var2
      );
   }
}
