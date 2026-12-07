package com.bulletclient.client.util.sky;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_11286;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class bxdqzobyltkxlokvcvp {
   private static final RenderPipeline baiouqjnkdwusljqmin = bdyoawrbljahdmcyqqi("bulletclient/sky_atmosphere", false);
   private static final RenderPipeline berxzlehzsabaypytab = bdyoawrbljahdmcyqqi("bulletclient/sky_atmosphere_clouds", true);
   private static final RenderPipeline bfcwejjxyqjwmmkwvwg = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "sky_atmosphere_composite"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/hand_shaders"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/reference_hand_copy"))
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withSampler("SourceSampler")
      .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static long bpwzdcruzbvwmflizif;
   private static double bpugbfdbyrbhzohpmnh;
   private static final btewvctgzwuxdhjclwb bunqrxwylrwhbkafitm = new btewvctgzwuxdhjclwb();
   private static class_11286 bstyspkqbhtfhvtmsht;
   private static class_6367 bthtpllyabrpmphikge;

   private static RenderPipeline bdyoawrbljahdmcyqqi(String var0, boolean var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(var0)
         .withVertexShader(class_2960.method_60655("bulletclient", "core/sky_atmosphere"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/sky_atmosphere"))
         .withUniform("DynamicTransforms", class_10789.field_60031)
         .withUniform("Projection", class_10789.field_60031)
         .withUniform("SkyColors", class_10789.field_60031)
         .withVertexFormat(class_290.field_1575, class_5596.field_27382)
         .withBlend(new BlendFunction(var1 ? SourceFactor.ONE : SourceFactor.SRC_ALPHA, var1 ? DestFactor.ONE_MINUS_SRC_ALPHA : DestFactor.ONE))
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   private bxdqzobyltkxlokvcvp() {
   }

   public static void bwifmgrvlwuvclayism() {
      bpwzdcruzbvwmflizif = 0L;
      bunqrxwylrwhbkafitm.btbtzivbzvkhofwcpyp();
      bjdzpgfizoqoarihjmd();
   }

   private static int byqbuwazhmkfvahakzg(String var0) {
      return switch (var0) {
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

   private static int bnzpilorxuyhpycqmrk(String var0) {
      return switch (var0) {
         case "Aurora", "Cloudscape" -> 1;
         case "Nebula", "Twilight", "Deep Space" -> 2;
         case "Ember", "Daybreak" -> 3;
         case "Void" -> 4;
         case "Emerald" -> 5;
         default -> 0;
      };
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, GpuBuffer var1, int var2, String var3, float var4, float var5, long var6) {
      bduerghvnfxovuowvek var8 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bgjtqotonuytpxtfvxi();
      if (var8 != null
         && (
            com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bunwilgfxpnagnelzyy()
               || com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bbqvvzhiginufktzlsu()
               || com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bxytpnzzngcxnehbjye()
         )) {
         long var9 = System.nanoTime();
         double var11 = bpwzdcruzbvwmflizif == 0L ? 0.0 : Math.clamp((var9 - bpwzdcruzbvwmflizif) * 1.0E-9, 0.0, 0.25);
         bpwzdcruzbvwmflizif = var9;
         bpugbfdbyrbhzohpmnh = bduerghvnfxovuowvek.advance(bpugbfdbyrbhzohpmnh, var11, var8.flow());
         float var13 = Math.clamp(var5 * 2.0F, 0.0F, 1.0F);
         double var14 = Math.floorMod(var6, 24000L) / 24000.0;
         double var16 = Math.sin(var14 * Math.PI * 2.0);
         float var18 = (float)Math.max(0.0, 1.0 - Math.abs(var16) / 0.45);
         Vector4f var19 = new Vector4f(1.0F, 1.0F, 1.0F, var4);
         class_310 var20 = class_310.method_1551();
         if (com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.buemkuaruwwchramfnj()) {
            class_4184 var21 = var20.field_1773.method_19418();
            double var22 = var20.field_1724 == null ? 0.0 : var20.field_1724.method_18798().method_37267();
            bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var24 = bupjcdexpmkvgzzrtxp.befdkyxdvwlsgqbwruu(
               var9 * 1.0E-9, var21.method_19330(), var21.method_19329(), var22
            );
            var19.set(var24.red(), var24.green(), var24.blue(), var4);
         }

         Matrix4f var25 = new Matrix4f(RenderSystem.getModelViewStack()).mul(var0.method_23760().method_23761());
         if (bstyspkqbhtfhvtmsht == null) {
            bstyspkqbhtfhvtmsht = new class_11286("bullet sky colors");
         }

         bkctflqpmnptkckehdv(
            var20.method_1522(),
            var1,
            var2,
            var25,
            RenderSystem.getProjectionMatrixBuffer(),
            bstyspkqbhtfhvtmsht,
            var8,
            (float)bpugbfdbyrbhzohpmnh,
            var13,
            var18,
            var19
         );
      }
   }

   public static void bkctflqpmnptkckehdv(
      class_276 var0,
      GpuBuffer var1,
      int var2,
      Matrix4f var3,
      GpuBufferSlice var4,
      class_11286 var5,
      bduerghvnfxovuowvek var6,
      float var7,
      float var8,
      float var9,
      Vector4f var10
   ) {
      boolean var11 = var0 == class_310.method_1551().method_1522();
      int var12 = var6.effectId();
      boolean var13 = var6.shaders() && var6.intensity() > 0.0F;
      if (var11 && (!var13 || !bkctflqpmnptkckehdv(var0, var12))) {
         bjdzpgfizoqoarihjmd();
      }

      if (var6.skybox() && !(var10.w <= 0.0F)) {
         Matrix4f var14 = new Matrix4f().zero();
         bkctflqpmnptkckehdv(var14, 0, var6.horizon());
         bkctflqpmnptkckehdv(var14, 1, var6.zenith());
         bkctflqpmnptkckehdv(var14, 2, var6.cloudLight());
         bkctflqpmnptkckehdv(var14, 3, var6.cloudShadow());
         GpuBufferSlice var15 = var5.method_71123(var14);
         if (var6.gradient()) {
            bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var15, var6, var7, var8, var9, var10, 10);
         }

         boolean var16 = var12 >= 12 && var12 <= 15;
         if (var16 && var13) {
            bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var15, var6, var7, var8, var9, var10, var12);
         }

         if (var6.stars().visibility(var8) > 0.0F) {
            bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var15, var6, bgqurtxjxahwllrsdlj.phaseSeconds(System.nanoTime()), var8, var9, var10, 11);
         }

         if (!var16 && var13) {
            bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var15, var6, var7, var8, var9, var10, var12);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(Matrix4f var0, int var1, bduerghvnfxovuowvek.bkctflqpmnptkckehdv var2) {
      var0.setColumn(var1, new Vector4f(var2.red(), var2.green(), var2.blue(), 0.0F));
   }

   private static void bkctflqpmnptkckehdv(
      class_276 var0,
      GpuBuffer var1,
      int var2,
      Matrix4f var3,
      GpuBufferSlice var4,
      GpuBufferSlice var5,
      bduerghvnfxovuowvek var6,
      float var7,
      float var8,
      float var9,
      Vector4f var10,
      int var11
   ) {
      Matrix4f var12 = new Matrix4f()
         .zero()
         .m00(var7)
         .m01(var11)
         .m02(var8)
         .m03(var9)
         .m10(var6.intensity())
         .m11(var6.seed())
         .m12(var6.paletteId())
         .m13(
            var6.palette().equals("Theme")
               ? (bxlrbwggitbjmynjyzm.accent() & 16777215) + 1
               : (
                  var6.palette().equals("Custom")
                     ? (com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.bzzakxdhzyvsnqyldcd() & 16777215) + 1
                     : 0.0F
               )
         )
         .m20(var6.brightness())
         .m21(var6.quality())
         .m22(var6.primary())
         .m23(var6.secondary())
         .m30(var6.tertiary())
         .m31(var6.animation())
         .m32(var11 >= 12 && var11 <= 15 ? bunqrxwylrwhbkafitm.benumylyzzmtucdkghr(System.nanoTime(), var6.flow()) : 0.0F);
      if (var11 == 11) {
         int var13 = com.bulletclient.client.module.modules.render.bkctflqpmnptkckehdv.byoectrtymiexqdyfrd();
         var10 = new Vector4f(var10).mul((var13 >>> 16 & 0xFF) / 255.0F, (var13 >>> 8 & 0xFF) / 255.0F, (var13 & 0xFF) / 255.0F, 1.0F);
         bgqurtxjxahwllrsdlj var14 = var6.stars();
         var12.zero()
            .m00(var7)
            .m01(11.0F)
            .m02(var14.visibility(var8))
            .m03(var14.shootingRate())
            .m10(var14.amount())
            .m11(var6.seed())
            .m13(var14.brightness())
            .m20(var14.size())
            .m21(var14.twinkle())
            .m22(var14.speed())
            .m23(var14.shooting() ? 1.0F : 0.0F);
      }

      var12.m33(com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bixdjmcqmjqfaeqceiz() ? 1.0F : 0.0F);
      GpuBufferSlice var25 = RenderSystem.getDynamicUniforms().method_71106(var3, var10, new Vector3f(), var12);
      class_5590 var26 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
      Object var15 = bkctflqpmnptkckehdv(var0, var11) ? benumylyzzmtucdkghr(var0) : var0;
      boolean var16 = var15 != var0;
      CommandEncoder var17 = RenderSystem.getDevice().createCommandEncoder();
      RenderPass var18 = var17.createRenderPass(() -> "bullet sky atmosphere", var15.method_71639(), var16 ? OptionalInt.of(0) : OptionalInt.empty());

      try {
         var18.setPipeline(var11 != 6 && var11 != 10 && (var11 < 12 || var11 > 15) ? baiouqjnkdwusljqmin : berxzlehzsabaypytab);
         if (var16) {
            var18.disableScissor();
         }

         RenderSystem.bindDefaultUniforms(var18);
         var18.setUniform("Projection", var4);
         var18.setUniform("DynamicTransforms", var25);
         var18.setUniform("SkyColors", var5);
         var18.setVertexBuffer(0, var1);
         var18.setIndexBuffer(var26.method_68274(var2), var26.method_31924());
         var18.drawIndexed(0, 0, var2, 1);
      } catch (Throwable var24) {
         if (var18 != null) {
            try {
               var18.close();
            } catch (Throwable var22) {
               var24.addSuppressed(var22);
            }
         }

         throw var24;
      }

      if (var18 != null) {
         var18.close();
      }

      if (var16) {
         var18 = var17.createRenderPass(() -> "bullet sky atmosphere composite", var0.method_71639(), OptionalInt.empty());

         try {
            var18.setPipeline(bfcwejjxyqjwmmkwvwg);
            var18.disableScissor();
            var18.bindTexture("SourceSampler", var15.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
            var18.draw(0, 3);
         } catch (Throwable var23) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var21) {
                  var23.addSuppressed(var21);
               }
            }

            throw var23;
         }

         if (var18 != null) {
            var18.close();
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_276 var0, int var1) {
      boolean var2 = var1 == 6 || var1 == 12 || var1 == 14;
      boolean var3 = var1 == 13 || var1 == 15;
      return (var2 || var3 && com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bixdjmcqmjqfaeqceiz())
         && var0.field_1482 >= 960
         && var0.field_1481 >= 540
         && var0 == class_310.method_1551().method_1522();
   }

   private static class_6367 benumylyzzmtucdkghr(class_276 var0) {
      float var1 = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bixdjmcqmjqfaeqceiz() ? 0.5F : 0.75F;
      int var2 = Math.round(var0.field_1482 * var1);
      int var3 = Math.round(var0.field_1481 * var1);
      if (bthtpllyabrpmphikge != null && (bthtpllyabrpmphikge.field_1482 != var2 || bthtpllyabrpmphikge.field_1481 != var3)) {
         bjdzpgfizoqoarihjmd();
      }

      if (bthtpllyabrpmphikge == null) {
         bthtpllyabrpmphikge = new class_6367("Bullet sky atmosphere", var2, var3, false);
      }

      return bthtpllyabrpmphikge;
   }

   private static void bjdzpgfizoqoarihjmd() {
      if (bthtpllyabrpmphikge != null) {
         bthtpllyabrpmphikge.method_1238();
         bthtpllyabrpmphikge = null;
      }
   }
}
