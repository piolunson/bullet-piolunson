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

public final class bnrfgepuetatihovpgs {
   private static final RenderPipeline bbynjvempxpgwihykst = bhvdvppnlbjgaonttre("reference_hand_glow_tint", "reference_hand_glow_tint")
      .withSampler("MaskSampler")
      .withUniform("ReferenceGlow", class_10789.field_60031)
      .build();
   private static final RenderPipeline brwapyvwgxganqutzbr = bhvdvppnlbjgaonttre("reference_hand_glow", "reference_hand_glow")
      .withSampler("MaskSampler")
      .withSampler("BlurSampler")
      .withSampler("ItemDepthSampler")
      .withSampler("SceneDepthSampler")
      .withUniform("ReferenceGlow", class_10789.field_60031)
      .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE, SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
      .build();
   private final brbnsbyvapqtnkejmiz bffedssvjqppdsoibak = new brbnsbyvapqtnkejmiz();
   private final ByteBuffer baoxtaejpxiuwlclefo = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder());
   private class_6367 buatoclyddgciuljllz;
   private GpuBuffer bxycsehqptckbalssuw;

   public void bkctflqpmnptkckehdv(
      GpuTextureView var1, class_276 var2, GpuTextureView var3, GpuTextureView var4, bnrfgepuetatihovpgs.bkctflqpmnptkckehdv var5, float var6
   ) {
      if (var5.enabled() && (var5.halo() || var5.outline() && !(var5.width() <= 0.0F))) {
         int var7 = var1.getWidth(0);
         int var8 = var1.getHeight(0);
         if (this.buatoclyddgciuljllz != null && (this.buatoclyddgciuljllz.field_1482 != var7 || this.buatoclyddgciuljllz.field_1481 != var8)) {
            this.bekojfbgwtaepmklxhk();
         }

         if (this.bxycsehqptckbalssuw == null) {
            this.bxycsehqptckbalssuw = RenderSystem.getDevice().createBuffer(() -> "Bullet reference glow parameters", 136, 80L);
         }

         float var9 = Math.max(1, class_310.method_1551().method_22683().method_4502());
         this.baoxtaejpxiuwlclefo.clear();
         benumylyzzmtucdkghr(this.baoxtaejpxiuwlclefo, var5.colorA());
         benumylyzzmtucdkghr(this.baoxtaejpxiuwlclefo, var5.colorB());
         this.baoxtaejpxiuwlclefo.putFloat(1.0F / var7).putFloat(1.0F / var8).putFloat(var9).putFloat(var6);
         this.baoxtaejpxiuwlclefo
            .putFloat(var5.halo() ? 7.0F : 0.0F)
            .putFloat(var5.outline() ? 1.0F : 0.0F)
            .putFloat(var5.width())
            .putFloat(var3 == null ? 0.0F : 1.0F);
         this.baoxtaejpxiuwlclefo
            .putFloat(var5.itemColor() ? 1.0F : 0.0F)
            .putFloat(var5.gradient() && !var5.itemColor() ? 1.0F : 0.0F)
            .putFloat(-8.0F)
            .putFloat(0.0F)
            .flip();
         CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
         var10.writeToBuffer(this.bxycsehqptckbalssuw.slice(), this.baoxtaejpxiuwlclefo);
         class_12137 var11 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         Object var13 = var2;
         if (!var5.itemColor()) {
            if (this.buatoclyddgciuljllz == null) {
               this.buatoclyddgciuljllz = new class_6367("Bullet reference glow colored mask", var7, var8, false);
            }

            RenderPass var14 = var10.createRenderPass(() -> "Bullet reference glow mask tint", this.buatoclyddgciuljllz.method_71639(), OptionalInt.of(0));

            try {
               var14.setPipeline(bbynjvempxpgwihykst);
               var14.disableScissor();
               var14.setUniform("ReferenceGlow", this.bxycsehqptckbalssuw);
               var14.bindTexture("MaskSampler", var2.method_71639(), var11);
               var14.draw(0, 3);
            } catch (Throwable var21) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var19) {
                     var21.addSuppressed(var19);
                  }
               }

               throw var21;
            }

            if (var14 != null) {
               var14.close();
            }

            var13 = this.buatoclyddgciuljllz;
         } else if (this.buatoclyddgciuljllz != null) {
            this.buatoclyddgciuljllz.method_1238();
            this.buatoclyddgciuljllz = null;
         }

         Object var22 = var13;
         if (var5.halo()) {
            var22 = this.bffedssvjqppdsoibak.bkctflqpmnptkckehdv((class_276)var13, var7, var8, 8, var5.strength(), 2.5F);
         } else {
            this.bffedssvjqppdsoibak.bekojfbgwtaepmklxhk();
         }

         RenderPass var15 = var10.createRenderPass(() -> "Bullet reference glow additive composite", var1, OptionalInt.empty());

         try {
            var15.setPipeline(brwapyvwgxganqutzbr);
            var15.disableScissor();
            var15.setUniform("ReferenceGlow", this.bxycsehqptckbalssuw);
            var15.bindTexture("MaskSampler", var13.method_71639(), var11);
            var15.bindTexture("BlurSampler", var22.method_71639(), var12);
            var15.bindTexture("ItemDepthSampler", var3 == null ? var4 : var3, var11);
            var15.bindTexture("SceneDepthSampler", var4, var11);
            var15.draw(0, 3);
            var15.draw(0, 3);
         } catch (Throwable var20) {
            if (var15 != null) {
               try {
                  var15.close();
               } catch (Throwable var18) {
                  var20.addSuppressed(var18);
               }
            }

            throw var20;
         }

         if (var15 != null) {
            var15.close();
         }
      } else {
         this.bekojfbgwtaepmklxhk();
      }
   }

   public void bekojfbgwtaepmklxhk() {
      if (this.buatoclyddgciuljllz != null) {
         this.buatoclyddgciuljllz.method_1238();
      }

      if (this.bxycsehqptckbalssuw != null) {
         this.bxycsehqptckbalssuw.close();
      }

      this.bffedssvjqppdsoibak.bekojfbgwtaepmklxhk();
      this.buatoclyddgciuljllz = null;
      this.bxycsehqptckbalssuw = null;
   }

   private static void benumylyzzmtucdkghr(ByteBuffer var0, int var1) {
      var0.putFloat((var1 >>> 16 & 0xFF) / 255.0F).putFloat((var1 >>> 8 & 0xFF) / 255.0F).putFloat((var1 & 0xFF) / 255.0F).putFloat(1.0F);
   }

   private static Builder bhvdvppnlbjgaonttre(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/" + var1))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withoutBlend()
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
   }

   public record bkctflqpmnptkckehdv(
      boolean enabled, boolean halo, int strength, boolean itemColor, boolean gradient, int colorA, int colorB, boolean outline, float width
   ) {
      public bkctflqpmnptkckehdv(
         boolean enabled, boolean halo, int strength, boolean itemColor, boolean gradient, int colorA, int colorB, boolean outline, float width
      ) {
         strength = Math.max(1, Math.min(5, strength));
         width = Float.isFinite(width) ? Math.max(0.0F, Math.min(10.0F, width)) : 1.0F;
         this.enabled = enabled;
         this.halo = halo;
         this.strength = strength;
         this.itemColor = itemColor;
         this.gradient = gradient;
         this.colorA = colorA;
         this.colorB = colorB;
         this.outline = outline;
         this.width = width;
      }
   }
}
