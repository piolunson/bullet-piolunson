package com.bulletclient.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;

public final class bzrspmuxkuhgbdloskz {
   private static final int biginezdcxtsotlcswk = 80;
   private static final RenderPipeline bppyqlwifimddaohzme = bztrzobnygajsvwdxbf("hand_flame_advect").build();
   private static final RenderPipeline buhsovkggkssnytsxlj = bwhwfvluddzfkwwokop("hand_flame_inject")
      .withBlend(new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
      .build();
   private static final RenderPipeline bejcorneyygonhckzjd = bztrzobnygajsvwdxbf("hand_flame_exterior").withSampler("MaskSampler").build();
   private static final RenderPipeline blxarwpwzphcurrcxmp = bztrzobnygajsvwdxbf("hand_flame_copy").build();
   private static final RenderPipeline bhtonlumeexwxfdtabw = bwhwfvluddzfkwwokop("hand_flame_heat_haze").withSampler("FlameSampler").build();
   private static final RenderPipeline behvxxukjvxcbeyygbf = bwhwfvluddzfkwwokop("hand_flame_composite")
      .withBlend(new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE))
      .build();
   private static final ByteBuffer blniijyshypuozgznwr = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder());
   private static final brbnsbyvapqtnkejmiz bgkhvghkbgzcujxlyda = new brbnsbyvapqtnkejmiz();
   private static class_6367 bprvqjpjrgjznjjeonq;
   private static class_6367 buywasljptrioqtjhro;
   private static class_6367 bgfyuowtcnrgxccykqi;
   private static GpuBuffer bxycsehqptckbalssuw;
   private static boolean buangdyktfbrzpflgrq;

   private bzrspmuxkuhgbdloskz() {
   }

   public static void bkctflqpmnptkckehdv(
      class_276 var0, class_276 var1, GpuTextureView var2, GpuTextureView var3, bzrspmuxkuhgbdloskz.bkctflqpmnptkckehdv var4, float var5, boolean var6
   ) {
      if (var0 == null
         || var1 == null
         || var4 == null
         || !blsagclgmzaezhezdfp.bgpglwpfuqryfwhmwcz(var0.field_1482, var0.field_1481)
         || var1.field_1482 != var0.field_1482
         || var1.field_1481 != var0.field_1481
         || var0.method_71639() == null
         || var1.method_71639() == null) {
         bekojfbgwtaepmklxhk();
      } else if (buangdyktfbrzpflgrq || var6) {
         GpuTextureView var7 = var3 == null ? var0.method_71640() : var3;
         if (var7 == null) {
            bekojfbgwtaepmklxhk();
         } else {
            try {
               CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
               bkctflqpmnptkckehdv(var0.field_1482, var0.field_1481, var8);
               if (buangdyktfbrzpflgrq || var6) {
                  bkctflqpmnptkckehdv(var8, var0.field_1482, var0.field_1481, var4, var5, var6, var2 != null);
                  if (buangdyktfbrzpflgrq) {
                     bkctflqpmnptkckehdv(var8, bppyqlwifimddaohzme, buywasljptrioqtjhro, bprvqjpjrgjznjjeonq.method_71639(), null, null, null, null, true);
                     class_6367 var9 = bprvqjpjrgjznjjeonq;
                     bprvqjpjrgjznjjeonq = buywasljptrioqtjhro;
                     buywasljptrioqtjhro = var9;
                  }

                  if (var6) {
                     bkctflqpmnptkckehdv(var8, buhsovkggkssnytsxlj, bprvqjpjrgjznjjeonq, var1.method_71639(), null, null, var2, var7, false);
                     buangdyktfbrzpflgrq = true;
                  }

                  bkctflqpmnptkckehdv(
                     var8, bejcorneyygonhckzjd, bgfyuowtcnrgxccykqi, bprvqjpjrgjznjjeonq.method_71639(), var1.method_71639(), null, null, null, true
                  );
                  class_276 var11 = bgkhvghkbgzcujxlyda.bkctflqpmnptkckehdv(
                     bgfyuowtcnrgxccykqi, var0.field_1482, var0.field_1481, 3, bvkoqxjmaylrctwytgg.bdqicpzorlqgkkhgbee(var4.strength()), 2.2F
                  );
                  if (var4.heatHaze()) {
                     bkctflqpmnptkckehdv(var8, blxarwpwzphcurrcxmp, buywasljptrioqtjhro, var0.method_71639(), null, null, null, null, true);
                     bkctflqpmnptkckehdv(
                        var8, bhtonlumeexwxfdtabw, var0, buywasljptrioqtjhro.method_71639(), null, bprvqjpjrgjznjjeonq.method_71639(), var2, var7, false
                     );
                  }

                  bkctflqpmnptkckehdv(var8, behvxxukjvxcbeyygbf, var0, var11.method_71639(), null, null, var2, var7, false);
               }
            } catch (RuntimeException var10) {
               bekojfbgwtaepmklxhk();
               throw var10;
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(int var0, int var1, CommandEncoder var2) {
      if (bprvqjpjrgjznjjeonq != null && (bprvqjpjrgjznjjeonq.field_1482 != var0 || bprvqjpjrgjznjjeonq.field_1481 != var1)) {
         bekojfbgwtaepmklxhk();
      }

      if (bprvqjpjrgjznjjeonq == null) {
         try {
            bprvqjpjrgjznjjeonq = new class_6367("Bullet reference flame history", var0, var1, false);
            buywasljptrioqtjhro = new class_6367("Bullet reference flame advection", var0, var1, false);
            bgfyuowtcnrgxccykqi = new class_6367("Bullet reference flame exterior", var0, var1, false);
            var2.clearColorTexture(bprvqjpjrgjznjjeonq.method_30277(), 0);
            var2.clearColorTexture(buywasljptrioqtjhro.method_30277(), 0);
            var2.clearColorTexture(bgfyuowtcnrgxccykqi.method_30277(), 0);
         } catch (RuntimeException var4) {
            bekojfbgwtaepmklxhk();
            throw var4;
         }
      }

      if (bxycsehqptckbalssuw == null) {
         bxycsehqptckbalssuw = RenderSystem.getDevice().createBuffer(() -> "Bullet flame parameters", 136, 80L);
      }
   }

   private static void bkctflqpmnptkckehdv(
      CommandEncoder var0, int var1, int var2, bzrspmuxkuhgbdloskz.bkctflqpmnptkckehdv var3, float var4, boolean var5, boolean var6
   ) {
      double var7 = class_310.method_1551().method_22683().method_4495();
      if (!Double.isFinite(var7) || var7 < 1.0) {
         var7 = 1.0;
      }

      float var9 = Float.isFinite(var4) ? Math.max(0.0F, var4) % 1000.0F : 0.0F;
      blniijyshypuozgznwr.clear();
      blniijyshypuozgznwr.putFloat((float)Math.ceil(var1 / var7)).putFloat((float)Math.ceil(var2 / var7)).putFloat(var9).putFloat(var5 ? 1.0F : 0.0F);
      blniijyshypuozgznwr.putFloat(var3.riseSpeed())
         .putFloat(var3.wobble())
         .putFloat(bvkoqxjmaylrctwytgg.bfxqezogxjgsojjjzvw(var3.fadeRate(), var5))
         .putFloat(var3.strength());
      blniijyshypuozgznwr.putFloat(var3.intensity())
         .putFloat(var3.distortionStrength())
         .putFloat(var3.itemColor() ? 1.0F : 0.0F)
         .putFloat(var3.gradient() ? 1.0F : 0.0F);
      bfeqxhnzoekzwzpzbhj(var3.colorA());
      blniijyshypuozgznwr.putFloat(var6 ? 1.0F : 0.0F);
      bfeqxhnzoekzwzpzbhj(var3.colorB());
      blniijyshypuozgznwr.putFloat(0.0F);
      blniijyshypuozgznwr.flip();
      var0.writeToBuffer(bxycsehqptckbalssuw.slice(), blniijyshypuozgznwr);
   }

   private static void bfeqxhnzoekzwzpzbhj(int var0) {
      blniijyshypuozgznwr.putFloat((var0 >>> 16 & 0xFF) / 255.0F).putFloat((var0 >>> 8 & 0xFF) / 255.0F).putFloat((var0 & 0xFF) / 255.0F);
   }

   private static void bkctflqpmnptkckehdv(
      CommandEncoder var0,
      RenderPipeline var1,
      class_276 var2,
      GpuTextureView var3,
      GpuTextureView var4,
      GpuTextureView var5,
      GpuTextureView var6,
      GpuTextureView var7,
      boolean var8
   ) {
      class_12137 var9 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      RenderPass var11 = var0.createRenderPass(() -> "Bullet persistent hand flame", var2.method_71639(), var8 ? OptionalInt.of(0) : OptionalInt.empty());

      try {
         var11.setPipeline(var1);
         var11.disableScissor();
         var11.setUniform("FlameState", bxycsehqptckbalssuw);
         var11.bindTexture("SourceSampler", var3, var9);
         if (var4 != null) {
            var11.bindTexture("MaskSampler", var4, var9);
         }

         if (var5 != null) {
            var11.bindTexture("FlameSampler", var5, var9);
         }

         if (var7 != null) {
            var11.bindTexture("DepthSampler", var7, var10);
            var11.bindTexture("ItemDepthSampler", var6 == null ? var7 : var6, var10);
         }

         var11.draw(0, 3);
      } catch (Throwable var15) {
         if (var11 != null) {
            try {
               var11.close();
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
            }
         }

         throw var15;
      }

      if (var11 != null) {
         var11.close();
      }
   }

   public static void bekojfbgwtaepmklxhk() {
      if (bprvqjpjrgjznjjeonq != null) {
         bprvqjpjrgjznjjeonq.method_1238();
      }

      if (buywasljptrioqtjhro != null) {
         buywasljptrioqtjhro.method_1238();
      }

      if (bgfyuowtcnrgxccykqi != null) {
         bgfyuowtcnrgxccykqi.method_1238();
      }

      if (bxycsehqptckbalssuw != null) {
         bxycsehqptckbalssuw.close();
      }

      bgkhvghkbgzcujxlyda.bekojfbgwtaepmklxhk();
      bgfyuowtcnrgxccykqi = null;
      buywasljptrioqtjhro = null;
      bprvqjpjrgjznjjeonq = null;
      bxycsehqptckbalssuw = null;
      buangdyktfbrzpflgrq = false;
   }

   private static Builder bwhwfvluddzfkwwokop(String var0) {
      return bztrzobnygajsvwdxbf(var0).withSampler("DepthSampler").withSampler("ItemDepthSampler");
   }

   private static Builder bztrzobnygajsvwdxbf(String var0) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/" + var0))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withUniform("FlameState", class_10789.field_60031)
         .withSampler("SourceSampler")
         .withoutBlend()
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
   }

   public record bkctflqpmnptkckehdv(
      float intensity,
      float fadeRate,
      float riseSpeed,
      float wobble,
      int strength,
      boolean heatHaze,
      float distortionStrength,
      boolean itemColor,
      boolean gradient,
      int colorA,
      int colorB
   ) {
      public bkctflqpmnptkckehdv(
         float intensity,
         float fadeRate,
         float riseSpeed,
         float wobble,
         int strength,
         boolean heatHaze,
         float distortionStrength,
         boolean itemColor,
         boolean gradient,
         int colorA,
         int colorB
      ) {
         intensity = bvkoqxjmaylrctwytgg.finite(intensity, 0.5F, 4.0F, 2.0F);
         fadeRate = bvkoqxjmaylrctwytgg.finite(fadeRate, 0.0F, 80.0F, 50.0F);
         riseSpeed = bvkoqxjmaylrctwytgg.finite(riseSpeed, 0.5F, 4.0F, 2.5F);
         wobble = bvkoqxjmaylrctwytgg.finite(wobble, 0.0F, 2.0F, 2.0F);
         strength = Math.clamp(strength, 1, 5);
         distortionStrength = bvkoqxjmaylrctwytgg.finite(distortionStrength, 0.1F, 3.0F, 1.0F);
         gradient &= !itemColor;
         colorA &= 16777215;
         colorB &= 16777215;
         this.intensity = intensity;
         this.fadeRate = fadeRate;
         this.riseSpeed = riseSpeed;
         this.wobble = wobble;
         this.strength = strength;
         this.heatHaze = heatHaze;
         this.distortionStrength = distortionStrength;
         this.itemColor = itemColor;
         this.gradient = gradient;
         this.colorA = colorA;
         this.colorB = colorB;
      }
   }
}
