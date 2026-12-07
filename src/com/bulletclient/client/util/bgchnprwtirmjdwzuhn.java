package com.bulletclient.client.util;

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
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_6367;
import org.joml.Matrix4f;

public final class bgchnprwtirmjdwzuhn {
   private static final class_310 brrknmfzfblokahfvax = class_310.method_1551();
   private static final RenderPipeline bbsjsgkugikdeiqvluc = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("bulletclient", "jump_shockwave"))
      .withVertexShader(class_2960.method_60655("bulletclient", "core/reference_fullscreen"))
      .withFragmentShader(class_2960.method_60655("bulletclient", "core/jump_shockwave"))
      .withUniform("ShockwaveData", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("Sampler1")
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withoutBlend()
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final ByteBuffer bilaefhlolarmrlhmdt = ByteBuffer.allocateDirect(128).order(ByteOrder.nativeOrder());
   private static class_6367 bjgpdduaeehaqcplgsl;
   private static class_6367 bipyirxjbcedxvarsjh;
   private static GpuBuffer barglqqlkmxlffdvpqz;
   private static Matrix4f bdgztkmhrxpovwwfbla;
   private static class_243 bzckptsmsgfcsijtdsv;
   private static long btrilzmivmrjvvpcojo;

   private bgchnprwtirmjdwzuhn() {
   }

   public static void benumylyzzmtucdkghr(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      bdgztkmhrxpovwwfbla = null;
      com.bulletclient.client.module.modules.render.btaomodwytqnozbssan var3 = com.bulletclient.client.module.modules.render.btaomodwytqnozbssan.bthmcikbbyjmkgxyjgw();
      if (var3 != null && var3.blnkycjhotsdbmeggss() && brrknmfzfblokahfvax.field_1687 != null) {
         Matrix4f var4 = new Matrix4f(var2).mul(var1);
         if (var4.isFinite() && !(Math.abs(var4.determinant()) < 1.0E-10F)) {
            bdgztkmhrxpovwwfbla = var4.invert();
            if (!bdgztkmhrxpovwwfbla.isFinite()) {
               bdgztkmhrxpovwwfbla = null;
            } else {
               bzckptsmsgfcsijtdsv = var0.method_71156();
            }
         }
      }
   }

   public static void bpiloaylvflochsztxh() {
      Matrix4f var0 = bdgztkmhrxpovwwfbla;
      bdgztkmhrxpovwwfbla = null;
      com.bulletclient.client.module.modules.render.btaomodwytqnozbssan var1 = com.bulletclient.client.module.modules.render.btaomodwytqnozbssan.bthmcikbbyjmkgxyjgw();
      if (var0 != null && var1 != null && var1.blnkycjhotsdbmeggss()) {
         List var2 = var1.frames();
         if (!var2.isEmpty()) {
            class_276 var3 = brrknmfzfblokahfvax.method_1522();
            if (var3.method_30277() != null && var3.method_71640() != null && var3.field_1482 >= 1 && var3.field_1481 >= 1) {
               try {
                  if (bjgpdduaeehaqcplgsl != null && (bjgpdduaeehaqcplgsl.field_1482 != var3.field_1482 || bjgpdduaeehaqcplgsl.field_1481 != var3.field_1481)) {
                     bkhagsltmvswkivgema();
                  }

                  if (bjgpdduaeehaqcplgsl == null) {
                     bjgpdduaeehaqcplgsl = new class_6367("Bullet jump shockwave A", var3.field_1482, var3.field_1481, false);
                     bipyirxjbcedxvarsjh = new class_6367("Bullet jump shockwave B", var3.field_1482, var3.field_1481, false);
                  }

                  if (barglqqlkmxlffdvpqz == null) {
                     barglqqlkmxlffdvpqz = RenderSystem.getDevice().createBuffer(() -> "Bullet jump shockwave parameters", 136, 128L);
                  }

                  CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
                  var4.copyTextureToTexture(var3.method_30277(), bjgpdduaeehaqcplgsl.method_30277(), 0, 0, 0, 0, 0, var3.field_1482, var3.field_1481);
                  class_6367 var20 = bjgpdduaeehaqcplgsl;
                  class_6367 var6 = bipyirxjbcedxvarsjh;
                  class_12137 var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
                  class_12137 var8 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);

                  for (com.bulletclient.client.module.modules.render.btaomodwytqnozbssan.bkctflqpmnptkckehdv var10 : var2) {
                     bilaefhlolarmrlhmdt.clear();
                     var0.get(0, bilaefhlolarmrlhmdt);
                     bilaefhlolarmrlhmdt.position(64);
                     class_243 var11 = var10.center().method_1020(bzckptsmsgfcsijtdsv);
                     bilaefhlolarmrlhmdt.putFloat((float)var11.field_1352).putFloat((float)var11.field_1351).putFloat((float)var11.field_1350).putFloat(0.0F);
                     brlqdiqbzxptcpxnwgb.bkctflqpmnptkckehdv var12 = var10.motion();
                     int var13 = var10.color();
                     bilaefhlolarmrlhmdt.putFloat((float)var12.radius()).putFloat((float)var12.thickness()).putLong(0L);
                     bilaefhlolarmrlhmdt.putFloat((var13 >>> 16 & 0xFF) / 255.0F)
                        .putFloat((var13 >>> 8 & 0xFF) / 255.0F)
                        .putFloat((var13 & 0xFF) / 255.0F)
                        .putFloat((float)var12.alpha());
                     bilaefhlolarmrlhmdt.putFloat((float)var12.strength()).putFloat(var10.preset()).putFloat(var10.progress()).putFloat(0.0F).flip();
                     var4.writeToBuffer(barglqqlkmxlffdvpqz.slice(), bilaefhlolarmrlhmdt);
                     RenderPass var14 = var4.createRenderPass(() -> "Bullet scene jump shockwave", var6.method_71639(), OptionalInt.empty());

                     try {
                        var14.setPipeline(bbsjsgkugikdeiqvluc);
                        var14.disableScissor();
                        var14.setUniform("ShockwaveData", barglqqlkmxlffdvpqz);
                        var14.bindTexture("Sampler0", var20.method_71639(), var7);
                        var14.bindTexture("Sampler1", var3.method_71640(), var8);
                        var14.draw(0, 3);
                     } catch (Throwable var18) {
                        if (var14 != null) {
                           try {
                              var14.close();
                           } catch (Throwable var17) {
                              var18.addSuppressed(var17);
                           }
                        }

                        throw var18;
                     }

                     if (var14 != null) {
                        var14.close();
                     }

                     class_6367 var21 = var20;
                     var20 = var6;
                     var6 = var21;
                  }

                  var4.copyTextureToTexture(var20.method_30277(), var3.method_30277(), 0, 0, 0, 0, 0, var3.field_1482, var3.field_1481);
               } catch (RuntimeException var19) {
                  close();
                  var1.setEnabled(false);
                  long var5 = System.nanoTime();
                  if (btrilzmivmrjvvpcojo == 0L || var5 - btrilzmivmrjvvpcojo > 30000000000L) {
                     btrilzmivmrjvvpcojo = var5;
                     bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Jump Circle stopped: " + var19.getMessage());
                     if (brrknmfzfblokahfvax.field_1724 != null) {
                        brrknmfzfblokahfvax.field_1724.method_7353(class_2561.method_43470("Jump Circle stopped: renderer unavailable"), false);
                     }
                  }
               }
            }
         }
      }
   }

   private static void bkhagsltmvswkivgema() {
      if (bjgpdduaeehaqcplgsl != null) {
         bjgpdduaeehaqcplgsl.method_1238();
      }

      if (bipyirxjbcedxvarsjh != null) {
         bipyirxjbcedxvarsjh.method_1238();
      }

      bipyirxjbcedxvarsjh = null;
      bjgpdduaeehaqcplgsl = null;
   }

   public static void close() {
      bdgztkmhrxpovwwfbla = null;
      bzckptsmsgfcsijtdsv = null;
      bkhagsltmvswkivgema();
      if (barglqqlkmxlffdvpqz != null) {
         barglqqlkmxlffdvpqz.close();
      }

      barglqqlkmxlffdvpqz = null;
   }
}
