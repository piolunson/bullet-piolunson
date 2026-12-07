package com.bulletclient.client.util.sky;

public record bgqurtxjxahwllrsdlj(
   boolean enabled, float amount, float brightness, float size, float twinkle, float speed, boolean shooting, float shootingRate, boolean nightOnly
) {
   public bgqurtxjxahwllrsdlj(
      boolean enabled, float amount, float brightness, float size, float twinkle, float speed, boolean shooting, float shootingRate, boolean nightOnly
   ) {
      amount = finite(amount, 1.0F, 0.0F, 3.0F);
      brightness = finite(brightness, 0.8F, 0.0F, 3.0F);
      size = finite(size, 1.0F, 0.5F, 2.0F);
      twinkle = finite(twinkle, 0.3F, 0.0F, 1.0F);
      speed = finite(speed, 1.0F, 0.0F, 3.0F);
      shootingRate = finite(shootingRate, 0.6F, 0.0F, 2.0F);
      this.enabled = enabled;
      this.amount = amount;
      this.brightness = brightness;
      this.size = size;
      this.twinkle = twinkle;
      this.speed = speed;
      this.shooting = shooting;
      this.shootingRate = shootingRate;
      this.nightOnly = nightOnly;
   }

   public static bgqurtxjxahwllrsdlj disabled() {
      return new bgqurtxjxahwllrsdlj(false, 0.0F, 0.0F, 1.0F, 0.3F, 1.0F, false, 0.0F, true);
   }

   public boolean visible() {
      return this.enabled && this.amount > 0.0F && this.brightness > 0.0F;
   }

   public float visibility(float var1) {
      if (!this.visible()) {
         return 0.0F;
      } else {
         return this.nightOnly ? finite(var1, 0.0F, 0.0F, 1.0F) : 1.0F;
      }
   }

   public static float phaseSeconds(long var0) {
      return (float)Math.floorMod(var0, 7200000000000L) * 1.0E-9F;
   }

   private static float finite(float var0, float var1, float var2, float var3) {
      return Float.isFinite(var0) ? Math.clamp(var0, var2, var3) : var1;
   }
}
