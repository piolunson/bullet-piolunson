package com.bulletclient.client.util.sky;

public record bduerghvnfxovuowvek(
   String skyboxStyle,
   String effect,
   String palette,
   boolean skybox,
   boolean shaders,
   boolean reactive,
   float opacity,
   float brightness,
   float intensity,
   float flow,
   int seed,
   int quality,
   float primary,
   float secondary,
   float tertiary,
   float animation,
   boolean gradient,
   bduerghvnfxovuowvek.bkctflqpmnptkckehdv horizon,
   bduerghvnfxovuowvek.bkctflqpmnptkckehdv zenith,
   bduerghvnfxovuowvek.bkctflqpmnptkckehdv cloudLight,
   bduerghvnfxovuowvek.bkctflqpmnptkckehdv cloudShadow,
   bqvfnbleutdmpguxhqn fog,
   bgqurtxjxahwllrsdlj stars
) {
   public bduerghvnfxovuowvek(
      String skyboxStyle,
      String effect,
      String palette,
      boolean skybox,
      boolean shaders,
      boolean reactive,
      float opacity,
      float brightness,
      float intensity,
      float flow,
      int seed,
      int quality,
      float primary,
      float secondary,
      float tertiary,
      float animation,
      boolean gradient,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv horizon,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv zenith,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv cloudLight,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv cloudShadow,
      bqvfnbleutdmpguxhqn fog,
      bgqurtxjxahwllrsdlj stars
   ) {
      skyboxStyle = skyboxStyle == null ? "Bullet" : skyboxStyle;
      effect = effect == null ? "Clouds" : effect;
      palette = palette == null ? "Bullet" : palette;
      opacity = finite(opacity, 1.0F, 0.0F, 1.0F);
      brightness = finite(brightness, 1.0F, 0.1F, 3.0F);
      intensity = finite(intensity, 1.0F, 0.0F, 3.0F);
      flow = finite(flow, 0.65F, 0.0F, 3.0F);
      seed = Math.clamp(seed, 1, 99);
      quality = Math.clamp(quality, 0, 2);
      primary = finite(primary, 1.0F, 0.0F, 3.0F);
      secondary = finite(secondary, 1.0F, 0.1F, 3.0F);
      tertiary = finite(tertiary, 1.0F, 0.0F, 3.0F);
      animation = finite(animation, 1.0F, 0.0F, 2.0F);
      horizon = horizon == null ? new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(0.22F, 0.42F, 0.65F) : horizon;
      zenith = zenith == null ? new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(0.025F, 0.055F, 0.13F) : zenith;
      cloudLight = cloudLight == null ? new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(1.0F, 1.0F, 1.0F) : cloudLight;
      cloudShadow = cloudShadow == null ? new bduerghvnfxovuowvek.bkctflqpmnptkckehdv(0.19F, 0.25F, 0.34F) : cloudShadow;
      fog = fog == null ? bqvfnbleutdmpguxhqn.disabled() : fog;
      stars = stars == null ? bgqurtxjxahwllrsdlj.disabled() : stars;
      this.skyboxStyle = skyboxStyle;
      this.effect = effect;
      this.palette = palette;
      this.skybox = skybox;
      this.shaders = shaders;
      this.reactive = reactive;
      this.opacity = opacity;
      this.brightness = brightness;
      this.intensity = intensity;
      this.flow = flow;
      this.seed = seed;
      this.quality = quality;
      this.primary = primary;
      this.secondary = secondary;
      this.tertiary = tertiary;
      this.animation = animation;
      this.gradient = gradient;
      this.horizon = horizon;
      this.zenith = zenith;
      this.cloudLight = cloudLight;
      this.cloudShadow = cloudShadow;
      this.fog = fog;
      this.stars = stars;
   }

   public bduerghvnfxovuowvek(
      String var1,
      String var2,
      String var3,
      boolean var4,
      boolean var5,
      boolean var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      float var13,
      float var14,
      float var15,
      float var16,
      boolean var17,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv var18,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv var19,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv var20,
      bduerghvnfxovuowvek.bkctflqpmnptkckehdv var21,
      bqvfnbleutdmpguxhqn var22
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         bgqurtxjxahwllrsdlj.disabled()
      );
   }

   private static float finite(float var0, float var1, float var2, float var3) {
      return Float.isFinite(var0) ? Math.clamp(var0, var2, var3) : var1;
   }

   public int effectId() {
      String var1 = this.effect;

      return switch (var1) {
         case "Ribbons" -> 7;
         case "Cosmos" -> 8;
         case "Eclipse" -> 9;
         case "Nebula" -> 12;
         case "Caustic" -> 13;
         case "Galaxy" -> 14;
         case "Space" -> 15;
         default -> 6;
      };
   }

   public int paletteId() {
      if (bfxqezogxjgsojjjzvw.bceshbgawqaxmizvrdy(this.palette)) {
         return bfxqezogxjgsojjjzvw.bmvcicxvrzrtqyzcpvy(this.palette);
      } else {
         String var1 = this.palette;

         return switch (var1) {
            case "Aurora", "Cloudscape" -> 1;
            case "Nebula", "Twilight", "Deep Space" -> 2;
            case "Ember", "Daybreak" -> 3;
            case "Void" -> 4;
            case "Emerald" -> 5;
            default -> 0;
         };
      }
   }

   public static float nightFactor(long var0) {
      double var2 = Math.floorMod(var0, 24000L) / 24000.0;
      double var4 = Math.clamp(0.75 - Math.sin(var2 * Math.PI * 2.0) * 2.0, 0.0, 1.0);
      return (float)(var4 * var4);
   }

   public static double advance(double var0, double var2, float var4) {
      double var5 = Float.isFinite(var4) ? Math.clamp(var4, 0.0F, 3.0F) : 0.0;
      double var7 = Double.isFinite(var2) ? Math.clamp(var2, 0.0, 0.25) : 0.0;
      double var9 = Double.isFinite(var0) ? var0 : 0.0;
      return (var9 + var7 * 0.06 * var5) % (Math.PI * 2);
   }

   public record bkctflqpmnptkckehdv(float red, float green, float blue) {
      public bkctflqpmnptkckehdv(float red, float green, float blue) {
         red = bduerghvnfxovuowvek.finite(red, 1.0F, 0.0F, 1.0F);
         green = bduerghvnfxovuowvek.finite(green, 1.0F, 0.0F, 1.0F);
         blue = bduerghvnfxovuowvek.finite(blue, 1.0F, 0.0F, 1.0F);
         this.red = red;
         this.green = green;
         this.blue = blue;
      }
   }
}
