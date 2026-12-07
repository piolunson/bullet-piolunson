package com.bulletclient.client.util.sky;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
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
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_1944;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import org.joml.Matrix4f;

final class bobwzwehhhdsnmvhjhg implements AutoCloseable {
   private static final RenderPipeline bjlsocdczhgpfelcftk = RenderPipeline.builder(new Snippet[0])
      .withLocation(balanpoilkqqzfqcwkg("stream_proof_world_light"))
      .withVertexShader(balanpoilkqqzfqcwkg("core/reference_fullscreen"))
      .withFragmentShader(balanpoilkqqzfqcwkg("core/stream_proof_world_light"))
      .withUniform("LocalLightData", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("Sampler1")
      .withSampler("LightGrid")
      .withSampler("Lightmap")
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .build();
   private final ByteBuffer bbfvfvervcujgmrtxys = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder());
   private GpuBuffer bnaizqxxzqgpoqyfhsg;
   private class_1043 texture;
   private class_1011 image;
   private class_638 bqvrcskjfovqyoiwxuj;
   private int bwpempcxzmrgeeygwli;
   private bssjifcbliuubueddkh.bkctflqpmnptkckehdv bbobmjnsviyangiadbc;
   private long badyufapflpzwljjjaw;

   private static class_2960 balanpoilkqqzfqcwkg(String var0) {
      return class_2960.method_60655("bulletclient", var0);
   }

   void bkctflqpmnptkckehdv(
      class_310 var1, CommandEncoder var2, class_276 var3, class_276 var4, Matrix4f var5, class_243 var6, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var7
   ) {
      this.bkctflqpmnptkckehdv(var1.field_1687, var7);
      if (this.bnaizqxxzqgpoqyfhsg == null) {
         this.bnaizqxxzqgpoqyfhsg = RenderSystem.getDevice().createBuffer(() -> "Bullet private world light", 136, 80L);
      }

      this.bbfvfvervcujgmrtxys.clear();
      var5.get(0, this.bbfvfvervcujgmrtxys);
      this.bbfvfvervcujgmrtxys.putFloat(64, (float)(var7.x() - var7.half() - var6.field_1352));
      this.bbfvfvervcujgmrtxys.putFloat(68, (float)(var7.y() - var7.half() - var6.field_1351));
      this.bbfvfvervcujgmrtxys.putFloat(72, (float)(var7.z() - var7.half() - var6.field_1350));
      this.bbfvfvervcujgmrtxys.putFloat(76, var7.side());
      var2.writeToBuffer(this.bnaizqxxzqgpoqyfhsg.slice(), this.bbfvfvervcujgmrtxys);
      class_12137 var8 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      RenderPass var9 = var2.createRenderPass(() -> "Bullet private world light", var4.method_71639(), OptionalInt.empty());

      try {
         var9.setPipeline(bjlsocdczhgpfelcftk);
         var9.disableScissor();
         var9.setUniform("LocalLightData", this.bnaizqxxzqgpoqyfhsg);
         var9.bindTexture("Sampler0", var3.method_71639(), var8);
         var9.bindTexture("Sampler1", var3.method_71640(), var8);
         var9.bindTexture("LightGrid", this.texture.method_71659(), var8);
         var9.bindTexture("Lightmap", var1.field_1773.method_22974().method_71650(), var8);
         var9.draw(0, 3);
      } catch (Throwable var13) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }
         }

         throw var13;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   private void bkctflqpmnptkckehdv(class_638 var1, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var2) {
      long var3 = System.nanoTime();
      if (this.bqvrcskjfovqyoiwxuj != var1 || this.bbobmjnsviyangiadbc != var2 || var3 - this.badyufapflpzwljjjaw >= 500000000L) {
         int var5 = var2.side();
         if (this.texture != null && this.bwpempcxzmrgeeygwli != var5) {
            this.texture.close();
            this.texture = null;
            this.image = null;
         }

         boolean var6 = this.texture == null;
         class_1011 var7 = var6 ? new class_1011(var5 * var5, var5, false) : this.image;
         class_1043 var8 = null;

         try {
            boolean var9 = var6;
            class_2339 var10 = new class_2339();

            for (int var11 = 0; var11 < var5; var11++) {
               for (int var12 = 0; var12 < var5; var12++) {
                  for (int var13 = 0; var13 < var5; var13++) {
                     int var14 = var2.values()[(var11 * var5 + var12) * var5 + var13] & 255;
                     int var15 = -16777216;
                     if (var14 != 0) {
                        var10.method_10103(var2.x() + var13 - var2.half(), var2.y() + var11 - var2.half(), var2.z() + var12 - var2.half());
                        int var16 = var1.method_8314(class_1944.field_9282, var10);
                        int var17 = var1.method_8314(class_1944.field_9284, var10);
                        var15 |= var14 << 16 | var16 << 8 | var17;
                     }

                     int var19 = var12 * var5 + var13;
                     if (var6 || var7.method_61940(var19, var11) != var15) {
                        var7.method_61941(var19, var11, var15);
                        var9 = true;
                     }
                  }
               }
            }

            if (var6) {
               var8 = new class_1043(() -> "Bullet private light grid", var7);
               this.texture = var8;
               this.image = var7;
               this.bwpempcxzmrgeeygwli = var5;
            } else if (var9) {
               this.texture.method_4524();
            }
         } catch (LinkageError | RuntimeException var18) {
            if (var6) {
               if (var8 != null) {
                  var8.close();
               } else {
                  var7.close();
               }

               this.texture = null;
            }

            this.close();
            throw var18;
         }

         this.bbobmjnsviyangiadbc = var2;
         this.bqvrcskjfovqyoiwxuj = var1;
         this.badyufapflpzwljjjaw = var3;
      }
   }

   public void close() {
      if (this.texture != null) {
         this.texture.close();
      }

      if (this.bnaizqxxzqgpoqyfhsg != null) {
         this.bnaizqxxzqgpoqyfhsg.close();
      }

      this.texture = null;
      this.image = null;
      this.bqvrcskjfovqyoiwxuj = null;
      this.bwpempcxzmrgeeygwli = 0;
      this.bnaizqxxzqgpoqyfhsg = null;
      this.bbobmjnsviyangiadbc = null;
      this.badyufapflpzwljjjaw = 0L;
   }
}
