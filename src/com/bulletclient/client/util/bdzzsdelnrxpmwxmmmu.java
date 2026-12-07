package com.bulletclient.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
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
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_6367;
import net.minecraft.class_7833;

public final class bdzzsdelnrxpmwxmmmu implements AutoCloseable {
   private static final int bejecujtchojmzkeije = 80;
   private static final RenderPipeline bqgoblzvhmdkohqwrjk = bkctflqpmnptkckehdv(bdgfbgsckizzhdrrhrw("hand_chams_fuel")).withoutBlend().build();
   private static final RenderPipeline bpschazpqzyzyksooae = bdgfbgsckizzhdrrhrw("hand_chams_fire")
      .withSampler("FuelSampler")
      .withUniform("HandChams", class_10789.field_60031)
      .withoutBlend()
      .build();
   private static final RenderPipeline bqzkzywohlpbgusevtl = bkctflqpmnptkckehdv(bdgfbgsckizzhdrrhrw("hand_chams_composite"))
      .withSampler("FireSampler")
      .withSampler("FuelSampler")
      .withUniform("HandChams", class_10789.field_60031)
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .build();
   private final ByteBuffer bbgkhjmlwddcodoindu = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder());
   private class_6367 btshbuaowqqyxmawejn;
   private class_6367 bdnghhvoivfpttqtaev;
   private GpuBuffer bxycsehqptckbalssuw;
   private long bpwzdcruzbvwmflizif;
   private float brudulaqgmqbneocawe;

   public static void bkctflqpmnptkckehdv(class_4587 var0, boolean var1) {
      float var2 = var1 ? 1.0F : -1.0F;
      var0.method_46416(var2 * 0.66F, -0.29F, 0.0F);
      var0.method_22907(class_7833.field_40718.rotationDegrees(var2 * 18.0F));
      var0.method_46416(var2 * -0.63F, 0.32F, 0.0F);
   }

   public void bkctflqpmnptkckehdv(GpuTextureView var1, GpuTextureView var2, GpuTextureView var3, bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv var4, float var5) {
      int var6 = var1.getWidth(0);
      int var7 = var1.getHeight(0);
      int var8 = (var6 + 3) / 4;
      int var9 = (var7 + 3) / 4;
      if (this.bdnghhvoivfpttqtaev != null && (this.bdnghhvoivfpttqtaev.field_1482 != var8 || this.bdnghhvoivfpttqtaev.field_1481 != var9)) {
         this.bdnghhvoivfpttqtaev.method_1238();
         this.bdnghhvoivfpttqtaev = null;
      }

      if (this.btshbuaowqqyxmawejn != null && (this.btshbuaowqqyxmawejn.field_1482 != var8 || this.btshbuaowqqyxmawejn.field_1481 != var9)) {
         this.btshbuaowqqyxmawejn.method_1238();
         this.btshbuaowqqyxmawejn = null;
      }

      if (this.bdnghhvoivfpttqtaev == null) {
         this.bdnghhvoivfpttqtaev = new class_6367("Bullet hand fire", var8, var9, false);
      }

      if (this.btshbuaowqqyxmawejn == null) {
         this.btshbuaowqqyxmawejn = new class_6367("Bullet hand fire silhouette", var8, var9, false);
      }

      GpuDevice var10 = RenderSystem.getDevice();
      if (this.bxycsehqptckbalssuw == null) {
         this.bxycsehqptckbalssuw = var10.createBuffer(() -> "Bullet hand fire settings", 136, 80L);
      }

      CommandEncoder var11 = var10.createCommandEncoder();
      this.bkctflqpmnptkckehdv(var11, var6, var7, var4, var5);
      class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      class_12137 var13 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      RenderPass var14 = var11.createRenderPass(() -> "Bullet hand fire silhouette", this.btshbuaowqqyxmawejn.method_71639(), OptionalInt.empty());

      try {
         var14.setPipeline(bqgoblzvhmdkohqwrjk);
         var14.disableScissor();
         var14.bindTexture("ItemDepthSampler", var2, var12);
         var14.bindTexture("SceneDepthSampler", var3, var12);
         var14.draw(0, 3);
      } catch (Throwable var22) {
         if (var14 != null) {
            try {
               var14.close();
            } catch (Throwable var19) {
               var22.addSuppressed(var19);
            }
         }

         throw var22;
      }

      if (var14 != null) {
         var14.close();
      }

      var14 = var11.createRenderPass(() -> "Bullet hand fire", this.bdnghhvoivfpttqtaev.method_71639(), OptionalInt.empty());

      try {
         var14.setPipeline(bpschazpqzyzyksooae);
         var14.disableScissor();
         var14.setUniform("HandChams", this.bxycsehqptckbalssuw);
         var14.bindTexture("FuelSampler", this.btshbuaowqqyxmawejn.method_71639(), var13);
         var14.draw(0, 3);
      } catch (Throwable var21) {
         if (var14 != null) {
            try {
               var14.close();
            } catch (Throwable var18) {
               var21.addSuppressed(var18);
            }
         }

         throw var21;
      }

      if (var14 != null) {
         var14.close();
      }

      var14 = var11.createRenderPass(() -> "Bullet hand fire composite", var1, OptionalInt.empty());

      try {
         var14.setPipeline(bqzkzywohlpbgusevtl);
         var14.disableScissor();
         var14.setUniform("HandChams", this.bxycsehqptckbalssuw);
         var14.bindTexture("ItemDepthSampler", var2, var12);
         var14.bindTexture("SceneDepthSampler", var3, var12);
         var14.bindTexture("FireSampler", this.bdnghhvoivfpttqtaev.method_71639(), var13);
         var14.bindTexture("FuelSampler", this.btshbuaowqqyxmawejn.method_71639(), var12);
         var14.draw(0, 3);
      } catch (Throwable var20) {
         if (var14 != null) {
            try {
               var14.close();
            } catch (Throwable var17) {
               var20.addSuppressed(var17);
            }
         }

         throw var20;
      }

      if (var14 != null) {
         var14.close();
      }
   }

   private void bkctflqpmnptkckehdv(CommandEncoder var1, int var2, int var3, bdzzsdelnrxpmwxmmmu.bkctflqpmnptkckehdv var4, float var5) {
      long var6 = System.nanoTime();
      if (this.bpwzdcruzbvwmflizif != 0L) {
         this.brudulaqgmqbneocawe = this.brudulaqgmqbneocawe + Math.min(0.1F, (float)(var6 - this.bpwzdcruzbvwmflizif) * 1.0E-9F) * var4.rise();
      }

      this.bpwzdcruzbvwmflizif = var6;
      this.bbgkhjmlwddcodoindu.clear();
      this.bkmmzepuxmyrrxkhvvj(var4.fire());
      this.bkmmzepuxmyrrxkhvvj(var4.edge());
      this.bbgkhjmlwddcodoindu.putFloat(this.brudulaqgmqbneocawe).putFloat(var4.height() * var5).putFloat(var4.wobble()).putFloat(var4.fade());
      this.bbgkhjmlwddcodoindu.putFloat(var4.bloom()).putFloat(var4.edgeWidth()).putFloat(var4.bloomSize()).putFloat(var4.textureTint());
      this.bbgkhjmlwddcodoindu.putFloat(var2).putFloat(var3).putFloat(var5).putFloat(0.0F).flip();
      var1.writeToBuffer(this.bxycsehqptckbalssuw.slice(), this.bbgkhjmlwddcodoindu);
   }

   private void bkmmzepuxmyrrxkhvvj(int var1) {
      this.bbgkhjmlwddcodoindu.putFloat((var1 >>> 16 & 0xFF) / 255.0F).putFloat((var1 >>> 8 & 0xFF) / 255.0F).putFloat((var1 & 0xFF) / 255.0F).putFloat(0.0F);
   }

   public void close() {
      if (this.bdnghhvoivfpttqtaev != null) {
         this.bdnghhvoivfpttqtaev.method_1238();
      }

      if (this.btshbuaowqqyxmawejn != null) {
         this.btshbuaowqqyxmawejn.method_1238();
      }

      if (this.bxycsehqptckbalssuw != null) {
         this.bxycsehqptckbalssuw.close();
      }

      this.bdnghhvoivfpttqtaev = this.btshbuaowqqyxmawejn = null;
      this.bxycsehqptckbalssuw = null;
      this.bpwzdcruzbvwmflizif = 0L;
      this.brudulaqgmqbneocawe = 0.0F;
   }

   private static Builder bdgfbgsckizzhdrrhrw(String var0) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/" + var0))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
   }

   private static Builder bkctflqpmnptkckehdv(Builder var0) {
      return var0.withSampler("ItemDepthSampler").withSampler("SceneDepthSampler");
   }

   public record bkctflqpmnptkckehdv(
      int fire, int edge, float height, float rise, float wobble, float fade, float bloom, float edgeWidth, float bloomSize, float textureTint
   ) {
   }
}
