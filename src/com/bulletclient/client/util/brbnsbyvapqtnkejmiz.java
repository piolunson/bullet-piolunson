package com.bulletclient.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_6367;

public final class brbnsbyvapqtnkejmiz {
   private static final RenderPipeline bqhswopbpthjtbrxtyz = bdyoawrbljahdmcyqqi("reference_hand_blur_h", true);
   private static final RenderPipeline bkpkyzqnyevoibnsdta = bdyoawrbljahdmcyqqi("reference_hand_blur_v", false);
   private final ByteBuffer bsyanchpmbcdaehgtgc = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
   private class_6367 btyinmcdmvkscnqvjfq;
   private class_6367 bpnegkaxyfyqncvwmec;
   private GpuBuffer bxycsehqptckbalssuw;

   public class_276 bkctflqpmnptkckehdv(class_276 var1, int var2, int var3, int var4, int var5, float var6) {
      int var7 = Math.max(1, var2 / 2);
      int var8 = Math.max(1, var3 / 2);
      if (this.btyinmcdmvkscnqvjfq != null && (this.btyinmcdmvkscnqvjfq.field_1482 != var7 || this.btyinmcdmvkscnqvjfq.field_1481 != var8)) {
         this.bekojfbgwtaepmklxhk();
      }

      if (this.btyinmcdmvkscnqvjfq == null) {
         this.btyinmcdmvkscnqvjfq = new class_6367("Bullet reference blur H", var7, var8, false);
      }

      if (this.bpnegkaxyfyqncvwmec == null) {
         this.bpnegkaxyfyqncvwmec = new class_6367("Bullet reference blur V", var7, var8, false);
      }

      if (this.bxycsehqptckbalssuw == null) {
         this.bxycsehqptckbalssuw = RenderSystem.getDevice().createBuffer(() -> "Bullet reference blur parameters", 136, 16L);
      }

      var4 = Math.max(1, Math.min(10, var4));
      var5 = Math.max(1, Math.min(5, var5));
      var6 = Float.isFinite(var6) ? Math.max(0.0F, Math.min(10.0F, var6)) : 2.5F;
      this.bsyanchpmbcdaehgtgc.clear();
      this.bsyanchpmbcdaehgtgc.putFloat(1.0F / var7).putFloat(1.0F / var8).putFloat(var6).putFloat(var5).flip();
      CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
      var9.writeToBuffer(this.bxycsehqptckbalssuw.slice(), this.bsyanchpmbcdaehgtgc);
      class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      Object var11 = var1;

      for (int var12 = 0; var12 < var4; var12++) {
         RenderPass var13 = var9.createRenderPass(() -> "Bullet reference blur H", this.btyinmcdmvkscnqvjfq.method_71639(), OptionalInt.of(0));

         try {
            var13.setPipeline(bqhswopbpthjtbrxtyz);
            var13.disableScissor();
            var13.setUniform("ReferenceBlur", this.bxycsehqptckbalssuw);
            var13.bindTexture("SourceSampler", var11.method_71639(), var10);
            var13.draw(0, 3);
         } catch (Throwable var19) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var17) {
                  var19.addSuppressed(var17);
               }
            }

            throw var19;
         }

         if (var13 != null) {
            var13.close();
         }

         var13 = var9.createRenderPass(() -> "Bullet reference blur V", this.bpnegkaxyfyqncvwmec.method_71639(), OptionalInt.of(0));

         try {
            var13.setPipeline(bkpkyzqnyevoibnsdta);
            var13.disableScissor();
            var13.setUniform("ReferenceBlur", this.bxycsehqptckbalssuw);
            var13.bindTexture("SourceSampler", this.btyinmcdmvkscnqvjfq.method_71639(), var10);
            var13.draw(0, 3);
         } catch (Throwable var18) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var16) {
                  var18.addSuppressed(var16);
               }
            }

            throw var18;
         }

         if (var13 != null) {
            var13.close();
         }

         var11 = this.bpnegkaxyfyqncvwmec;
      }

      return this.bpnegkaxyfyqncvwmec;
   }

   public void bekojfbgwtaepmklxhk() {
      if (this.btyinmcdmvkscnqvjfq != null) {
         this.btyinmcdmvkscnqvjfq.method_1238();
      }

      if (this.bpnegkaxyfyqncvwmec != null) {
         this.bpnegkaxyfyqncvwmec.method_1238();
      }

      if (this.bxycsehqptckbalssuw != null) {
         this.bxycsehqptckbalssuw.close();
      }

      this.btyinmcdmvkscnqvjfq = this.bpnegkaxyfyqncvwmec = null;
      this.bxycsehqptckbalssuw = null;
   }

   private static RenderPipeline bdyoawrbljahdmcyqqi(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/reference_hand_blur"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/reference_hand_blur"))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withSampler("SourceSampler")
         .withUniform("ReferenceBlur", class_10789.field_60031)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
      if (var1) {
         var2.withShaderDefine("HORIZONTAL");
      }

      return var2.build();
   }
}
