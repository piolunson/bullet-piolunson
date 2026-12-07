package com.bulletclient.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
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
import net.minecraft.class_156;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public final class biqfthtworrceqtofua implements AutoCloseable {
   private static final RenderPipeline bdohdbggycsoelesbgu = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "hand_shaders"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withSampler("SilhouetteSampler")
      .withSampler("SeedSampler")
      .withSampler("BlurSampler")
      .withSampler("ItemDepthSampler")
      .withSampler("SceneDepthSampler")
      .withSampler("SceneSampler")
      .withUniform("EspStyle", class_10789.field_60031)
      .withUniform("MaskColor", class_10789.field_60031)
      .build();
   private final ByteBuffer btxwdvhkepedmpxdxsx = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder());
   private final ByteBuffer bjexzsvqmxdgtxdkzul = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
   private final bewdjcrnvacfjnhmgbi buzvlcljtayirgnmsfd = new bewdjcrnvacfjnhmgbi();
   private final bnrfgepuetatihovpgs bwlkbmvvcgoigoxeezp = new bnrfgepuetatihovpgs();
   private final bdzzsdelnrxpmwxmmmu bvhtkkwkxpxntzsvneu = new bdzzsdelnrxpmwxmmmu();
   private GpuBuffer barglqqlkmxlffdvpqz;
   private GpuBuffer bsxwntwrxyjpgirffbv;

   public void bkctflqpmnptkckehdv(
      GpuTextureView var1,
      class_276 var2,
      GpuTextureView var3,
      GpuTextureView var4,
      GpuTextureView var5,
      GpuTextureView var6,
      biqfthtworrceqtofua.bkctflqpmnptkckehdv var7,
      float var8,
      float var9,
      float var10
   ) {
      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var11 = var7.material();
      double var12 = class_156.method_658() / 1000.0;
      if (var11.fill() > 0.0F) {
         float var14 = this.buzvlcljtayirgnmsfd.bfxqezogxjgsojjjzvw(System.nanoTime(), var11.speed());
         this.bkctflqpmnptkckehdv(var1, var2.method_71639(), var3, var4, var6, var11, var7.highlight(), var8, var9, var12, var14);
      }

      if (var7.fire() != null) {
         this.bwlkbmvvcgoigoxeezp.bekojfbgwtaepmklxhk();
         if (var5 != null) {
            this.bvhtkkwkxpxntzsvneu.bkctflqpmnptkckehdv(var1, var5, var4, var7.fire(), var10);
         }
      } else {
         this.bvhtkkwkxpxntzsvneu.close();
         if (var7.glow().enabled()) {
            this.bwlkbmvvcgoigoxeezp.bkctflqpmnptkckehdv(var1, var2, var3, var4, var7.glow(), (float)(var12 % 1000.0));
         } else {
            this.bwlkbmvvcgoigoxeezp.bekojfbgwtaepmklxhk();
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      GpuTextureView var1,
      GpuTextureView var2,
      GpuTextureView var3,
      GpuTextureView var4,
      GpuTextureView var5,
      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv var6,
      int var7,
      float var8,
      float var9,
      double var10,
      float var12
   ) {
      GpuDevice var13 = RenderSystem.getDevice();
      if (this.barglqqlkmxlffdvpqz == null) {
         this.barglqqlkmxlffdvpqz = var13.createBuffer(() -> "Bullet hand material parameters", 136, 64L);
      }

      if (this.bsxwntwrxyjpgirffbv == null) {
         this.bsxwntwrxyjpgirffbv = var13.createBuffer(() -> "Bullet hand material visibility", 136, 16L);
      }

      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv(this.btxwdvhkepedmpxdxsx, var1.getWidth(0), var1.getHeight(0), var10, var6, var8, var9, var12);
      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv(this.btxwdvhkepedmpxdxsx, var6.style(), var5 != null);
      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv(this.btxwdvhkepedmpxdxsx, var6.style(), var7);
      this.bjexzsvqmxdgtxdkzul.clear();
      this.bjexzsvqmxdgtxdkzul.putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).putFloat(var3 == null ? 0.0F : 1.0F).flip();
      CommandEncoder var14 = var13.createCommandEncoder();
      var14.writeToBuffer(this.barglqqlkmxlffdvpqz.slice(), this.btxwdvhkepedmpxdxsx);
      var14.writeToBuffer(this.bsxwntwrxyjpgirffbv.slice(), this.bjexzsvqmxdgtxdkzul);
      class_12137 var15 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      class_12137 var16 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      RenderPass var17 = var14.createRenderPass(() -> "Bullet hand material", var1, OptionalInt.empty());

      try {
         var17.setPipeline(bdohdbggycsoelesbgu);
         var17.disableScissor();
         var17.setUniform("EspStyle", this.barglqqlkmxlffdvpqz);
         var17.setUniform("MaskColor", this.bsxwntwrxyjpgirffbv);
         var17.bindTexture("SilhouetteSampler", var2, var15);
         var17.bindTexture("SeedSampler", var2, var15);
         var17.bindTexture("BlurSampler", var2, var16);
         var17.bindTexture("ItemDepthSampler", var3 == null ? var4 : var3, var15);
         var17.bindTexture("SceneDepthSampler", var4, var15);
         var17.bindTexture("SceneSampler", var5 == null ? var2 : var5, var16);
         var17.draw(0, 3);
      } catch (Throwable var21) {
         if (var17 != null) {
            try {
               var17.close();
            } catch (Throwable var20) {
               var21.addSuppressed(var20);
            }
         }

         throw var21;
      }

      if (var17 != null) {
         var17.close();
      }
   }

   public void close() {
      if (this.barglqqlkmxlffdvpqz != null) {
         this.barglqqlkmxlffdvpqz.close();
      }

      if (this.bsxwntwrxyjpgirffbv != null) {
         this.bsxwntwrxyjpgirffbv.close();
      }

      this.barglqqlkmxlffdvpqz = this.bsxwntwrxyjpgirffbv = null;
      this.buzvlcljtayirgnmsfd.bobwzwehhhdsnmvhjhg();
      this.bwlkbmvvcgoigoxeezp.bekojfbgwtaepmklxhk();
      this.bvhtkkwkxpxntzsvneu.close();
   }

   public record bkctflqpmnptkckehdv(
      blsagclgmzaezhezdfp.bkctflqpmnptkckehdv material,
      int highlight,
      bnrfgepuetatihovpgs.bkctflqpmnptkckehdv glow,
      bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv fire
   ) {
      public boolean overlayActive() {
         return this.material.fill() > 0.0F || this.glow.enabled();
      }

      public boolean active() {
         return this.overlayActive() || this.fire != null;
      }
   }
}
