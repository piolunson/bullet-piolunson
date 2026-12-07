package com.bulletclient.client.util.sky;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_11286;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.joml.Matrix4f;

public final class brtrqdjaojhkiehriqq implements AutoCloseable {
   private static final brtrqdjaojhkiehriqq bfbactlmxdsimlaoedz = new brtrqdjaojhkiehriqq();
   private static final RenderPipeline beyzluxhhgoocpoyjwm = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "ambience_fog"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/ambience_fog"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/ambience_fog"))
      .withUniform("FogTint", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private class_11286 bhpmvcfblaozaeeytyp;

   public static void bcykchaeyjxijdunrin() {
      bqvfnbleutdmpguxhqn var0 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.beihmnnmuzbqtncwcvn();
      if (var0.visible()) {
         bfbactlmxdsimlaoedz.bkctflqpmnptkckehdv(class_310.method_1551().method_1522(), var0);
      }
   }

   public static void bbyhdztlmiwdakfggsi() {
      bfbactlmxdsimlaoedz.close();
   }

   public void bkctflqpmnptkckehdv(class_276 var1, bqvfnbleutdmpguxhqn var2) {
      if (var1 != null && var2 != null && var2.visible()) {
         if (this.bhpmvcfblaozaeeytyp == null) {
            this.bhpmvcfblaozaeeytyp = new class_11286("bullet full-view fog colors");
         }

         Matrix4f var3 = new Matrix4f()
            .zero()
            .m00(var2.color().red())
            .m01(var2.color().green())
            .m02(var2.color().blue())
            .m03(var2.opacity())
            .m10(var2.topColor().red())
            .m11(var2.topColor().green())
            .m12(var2.topColor().blue())
            .m13(var2.opacity())
            .m20(var2.gradient() ? 1.0F : 0.0F);
         GpuBufferSlice var4 = this.bhpmvcfblaozaeeytyp.method_71123(var3);
         RenderPass var5 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> "bullet full-view fog", var1.method_71639(), OptionalInt.empty());

         try {
            var5.setPipeline(beyzluxhhgoocpoyjwm);
            var5.setUniform("FogTint", var4);
            var5.draw(0, 3);
         } catch (Throwable var9) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var5 != null) {
            var5.close();
         }
      }
   }

   public void close() {
      if (this.bhpmvcfblaozaeeytyp != null) {
         this.bhpmvcfblaozaeeytyp.close();
         this.bhpmvcfblaozaeeytyp = null;
      }
   }
}
