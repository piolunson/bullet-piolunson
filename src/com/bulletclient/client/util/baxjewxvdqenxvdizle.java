package com.bulletclient.client.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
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
import net.minecraft.class_6367;

public final class baxjewxvdqenxvdizle {
   private static final RenderPipeline bxbiznyvclvhkrhnkxu = bhvdvppnlbjgaonttre("reference_mirror_copy", "reference_hand_copy")
      .withSampler("SourceSampler")
      .build();
   private static final RenderPipeline benatvxfzxvtqngywwj = bhvdvppnlbjgaonttre("reference_hand_mirror", "reference_hand_mirror")
      .withSampler("SceneSampler")
      .withSampler("MaskSampler")
      .withSampler("ItemDepthSampler")
      .withSampler("SceneDepthSampler")
      .withUniform("ReferenceMirror", class_10789.field_60031)
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();
   private static final brbnsbyvapqtnkejmiz bcnzwvztqkxtudilcgc = new brbnsbyvapqtnkejmiz();
   private static final ByteBuffer btxmatiuamrgiapwxfj = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
   private static class_6367 bcvuurywfuwjojtxdwi;
   private static class_6367 beyoafutnwufhbzlmfp;
   private static GpuBuffer bxycsehqptckbalssuw;
   private static boolean ready;

   private baxjewxvdqenxvdizle() {
   }

   public static void bkctflqpmnptkckehdv(class_276 var0, baxjewxvdqenxvdizle.bkctflqpmnptkckehdv var1) {
      bkctflqpmnptkckehdv(var0, var1.enabled() && var1.alpha() > 0.001F);
   }

   public static void bciumsovdbasitjkamh() {
      ready = false;
   }

   public static GpuTextureView bgfnbmapexybopiwsny(int var0, int var1) {
      return ready && bcvuurywfuwjojtxdwi != null && bcvuurywfuwjojtxdwi.field_1482 == var0 && bcvuurywfuwjojtxdwi.field_1481 == var1
         ? bcvuurywfuwjojtxdwi.method_71639()
         : null;
   }

   public static void bkctflqpmnptkckehdv(class_276 var0, boolean var1) {
      ready = false;
      if (!var1) {
         bekojfbgwtaepmklxhk();
      } else {
         if (bcvuurywfuwjojtxdwi != null && (bcvuurywfuwjojtxdwi.field_1482 != var0.field_1482 || bcvuurywfuwjojtxdwi.field_1481 != var0.field_1481)) {
            bekojfbgwtaepmklxhk();
         }

         if (bcvuurywfuwjojtxdwi == null) {
            bcvuurywfuwjojtxdwi = new class_6367("Bullet reference mirror scene", var0.field_1482, var0.field_1481, false);
         }

         RenderSystem.getDevice()
            .createCommandEncoder()
            .copyTextureToTexture(var0.method_30277(), bcvuurywfuwjojtxdwi.method_30277(), 0, 0, 0, 0, 0, var0.field_1482, var0.field_1481);
         ready = true;
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_276 var0, class_276 var1, GpuTextureView var2, GpuTextureView var3, baxjewxvdqenxvdizle.bkctflqpmnptkckehdv var4
   ) {
      if (ready && bcvuurywfuwjojtxdwi != null && var4.enabled() && !(var4.alpha() <= 0.001F)) {
         ready = false;
         CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
         class_12137 var6 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         class_12137 var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         Object var8 = bcvuurywfuwjojtxdwi;
         if (var4.blur() > 0) {
            int var9 = Math.max(1, var0.field_1482 / 2);
            int var10 = Math.max(1, var0.field_1481 / 2);
            if (beyoafutnwufhbzlmfp != null && (beyoafutnwufhbzlmfp.field_1482 != var9 || beyoafutnwufhbzlmfp.field_1481 != var10)) {
               beyoafutnwufhbzlmfp.method_1238();
               beyoafutnwufhbzlmfp = null;
            }

            if (beyoafutnwufhbzlmfp == null) {
               beyoafutnwufhbzlmfp = new class_6367("Bullet mirror half scene", var9, var10, false);
            }

            RenderPass var11 = var5.createRenderPass(() -> "Bullet mirror scene downsample", beyoafutnwufhbzlmfp.method_71639(), OptionalInt.of(0));

            try {
               var11.setPipeline(bxbiznyvclvhkrhnkxu);
               var11.disableScissor();
               var11.bindTexture("SourceSampler", bcvuurywfuwjojtxdwi.method_71639(), var6);
               var11.draw(0, 3);
            } catch (Throwable var17) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var15) {
                     var17.addSuppressed(var15);
                  }
               }

               throw var17;
            }

            if (var11 != null) {
               var11.close();
            }

            var8 = bcnzwvztqkxtudilcgc.bkctflqpmnptkckehdv(beyoafutnwufhbzlmfp, var0.field_1482, var0.field_1481, var4.blur(), 1, 2.0F);
         } else {
            bcnzwvztqkxtudilcgc.bekojfbgwtaepmklxhk();
            if (beyoafutnwufhbzlmfp != null) {
               beyoafutnwufhbzlmfp.method_1238();
               beyoafutnwufhbzlmfp = null;
            }
         }

         if (bxycsehqptckbalssuw == null) {
            bxycsehqptckbalssuw = RenderSystem.getDevice().createBuffer(() -> "Bullet reference mirror parameters", 136, 32L);
         }

         btxmatiuamrgiapwxfj.clear();
         btxmatiuamrgiapwxfj.putFloat((var4.color() >>> 16 & 0xFF) / 255.0F * 2.4F)
            .putFloat((var4.color() >>> 8 & 0xFF) / 255.0F * 2.4F)
            .putFloat((var4.color() & 0xFF) / 255.0F * 2.4F)
            .putFloat(var4.alpha());
         btxmatiuamrgiapwxfj.putFloat(var4.flat() ? 1.0F : 0.0F).putFloat(var4.ambient()).putFloat(var2 == null ? 0.0F : 1.0F).putFloat(0.0F).flip();
         var5.writeToBuffer(bxycsehqptckbalssuw.slice(), btxmatiuamrgiapwxfj);
         RenderPass var18 = var5.createRenderPass(() -> "Bullet reference mirror composite", var0.method_71639(), OptionalInt.empty());

         try {
            var18.setPipeline(benatvxfzxvtqngywwj);
            var18.disableScissor();
            var18.setUniform("ReferenceMirror", bxycsehqptckbalssuw);
            var18.bindTexture("SceneSampler", var8.method_71639(), var6);
            var18.bindTexture("MaskSampler", var1.method_71639(), var7);
            var18.bindTexture("ItemDepthSampler", var2 == null ? var3 : var2, var7);
            var18.bindTexture("SceneDepthSampler", var3, var7);
            var18.draw(0, 3);
         } catch (Throwable var16) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var14) {
                  var16.addSuppressed(var14);
               }
            }

            throw var16;
         }

         if (var18 != null) {
            var18.close();
         }
      }
   }

   public static void bekojfbgwtaepmklxhk() {
      if (bcvuurywfuwjojtxdwi != null) {
         bcvuurywfuwjojtxdwi.method_1238();
      }

      if (beyoafutnwufhbzlmfp != null) {
         beyoafutnwufhbzlmfp.method_1238();
      }

      if (bxycsehqptckbalssuw != null) {
         bxycsehqptckbalssuw.close();
      }

      bcnzwvztqkxtudilcgc.bekojfbgwtaepmklxhk();
      beyoafutnwufhbzlmfp = null;
      bcvuurywfuwjojtxdwi = null;
      bxycsehqptckbalssuw = null;
      ready = false;
   }

   private static float brjmflnnuwtobramjjj(float var0) {
      return Float.isFinite(var0) ? Math.max(0.0F, Math.min(1.0F, var0)) : 0.0F;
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

   public record bkctflqpmnptkckehdv(boolean enabled, boolean flat, int color, float alpha, int blur, float ambient) {
      public bkctflqpmnptkckehdv(boolean enabled, boolean flat, int color, float alpha, int blur, float ambient) {
         alpha = baxjewxvdqenxvdizle.brjmflnnuwtobramjjj(alpha);
         ambient = baxjewxvdqenxvdizle.brjmflnnuwtobramjjj(ambient);
         blur = Math.max(0, Math.min(10, blur));
         this.enabled = enabled;
         this.flat = flat;
         this.color = color;
         this.alpha = alpha;
         this.blur = blur;
         this.ambient = ambient;
      }
   }
}
