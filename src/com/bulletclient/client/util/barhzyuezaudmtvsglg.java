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
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class barhzyuezaudmtvsglg {
   private static final class_310 bwtbllirvljejzfotkc = class_310.method_1551();
   private static final RenderPipeline bdpkfcraolskagvfdph = bzmjafghqhyoewxwcdt("target_lens", "TargetLensData");
   private static final RenderPipeline bdvuhjqwonhxbsmbpho = bzmjafghqhyoewxwcdt("particle_light", "TargetLightingData");
   private static final ByteBuffer btxgufbbymsvhlzvspd = ByteBuffer.allocateDirect(304).order(ByteOrder.nativeOrder());
   private static final ByteBuffer brdzvgiahnqfixacbpu = ByteBuffer.allocateDirect(1616).order(ByteOrder.nativeOrder());
   private static GpuBuffer bhdzqwxbznpkhnqrncg;
   private static GpuBuffer bkxhqvrbunpakbigelx;
   private static class_6367 bjgpdduaeehaqcplgsl;
   private static class_6367 bipyirxjbcedxvarsjh;
   private static Matrix4f bjlipwsdhmnfcoifxjz;
   private static Matrix4f bdgztkmhrxpovwwfbla;
   private static float belukxvpswepopssfaf;
   private static float bzjwrxjjepepejlxspm;
   private static class_243 bzckptsmsgfcsijtdsv;
   private static barhzyuezaudmtvsglg.bkctflqpmnptkckehdv byppwmfdcfllfrbjzcn;
   private static Object bshcjebytbknisfpvmp;
   private static WeakReference<Object> brmiooxxhzrfqhviakx = new WeakReference(null);
   private static long beayppqrdummielevyn;

   private barhzyuezaudmtvsglg() {
   }

   private static RenderPipeline bzmjafghqhyoewxwcdt(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", var0))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/reference_fullscreen"))
         .withFragmentShader(class_2960.method_60655("bulletclient", "core/" + var0))
         .withUniform(var1, class_10789.field_60031)
         .withSampler("Sampler0")
         .withSampler("Sampler1")
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withoutBlend()
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   public static void benumylyzzmtucdkghr(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      byppwmfdcfllfrbjzcn = null;
      bdgztkmhrxpovwwfbla = null;
      bjlipwsdhmnfcoifxjz = null;
      if (bwtbllirvljejzfotkc.field_1687 != null && brmiooxxhzrfqhviakx.get() != bwtbllirvljejzfotkc.field_1687) {
         Matrix4f var3 = new Matrix4f(var2).mul(var1);
         if (var3.isFinite() && !(Math.abs(var3.determinant()) < 1.0E-10F)) {
            bjlipwsdhmnfcoifxjz = var3;
            bdgztkmhrxpovwwfbla = new Matrix4f(var3).invert();
            if (!bdgztkmhrxpovwwfbla.isFinite()) {
               bdgztkmhrxpovwwfbla = null;
            } else {
               bzckptsmsgfcsijtdsv = var0.method_71156();
               belukxvpswepopssfaf = var2.m11() / var2.m00();
               bzjwrxjjepepejlxspm = var2.m11();
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_243[] var1, int var2, float var3, float var4, boolean var5) {
      if (bdgztkmhrxpovwwfbla != null && bwtbllirvljejzfotkc.field_1687 != null && (!(var4 <= 0.0F) || var5) && !(var3 <= 0.001F)) {
         byppwmfdcfllfrbjzcn = new barhzyuezaudmtvsglg.bkctflqpmnptkckehdv(
            var0, bwtbllirvljejzfotkc.field_1687, (class_243[])var1.clone(), var2, var3, var4, var5
         );
         bshcjebytbknisfpvmp = var0;
      }
   }

   public static void bpiloaylvflochsztxh() {
      barhzyuezaudmtvsglg.bkctflqpmnptkckehdv var0 = byppwmfdcfllfrbjzcn;
      byppwmfdcfllfrbjzcn = null;
      if (var0 != null && var0.world == bwtbllirvljejzfotkc.field_1687 && bdgztkmhrxpovwwfbla != null) {
         class_276 var1 = bwtbllirvljejzfotkc.method_1522();
         if (var1.method_30277() != null && var1.method_71640() != null && var1.field_1482 >= 1 && var1.field_1481 >= 1) {
            try {
               if (bjgpdduaeehaqcplgsl != null && (bjgpdduaeehaqcplgsl.field_1482 != var1.field_1482 || bjgpdduaeehaqcplgsl.field_1481 != var1.field_1481)) {
                  bkhagsltmvswkivgema();
               }

               if (bjgpdduaeehaqcplgsl == null) {
                  bjgpdduaeehaqcplgsl = new class_6367("Bullet target scene A", var1.field_1482, var1.field_1481, false);
                  bipyirxjbcedxvarsjh = new class_6367("Bullet target scene B", var1.field_1482, var1.field_1481, false);
               }

               CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
               var2.copyTextureToTexture(var1.method_30277(), bjgpdduaeehaqcplgsl.method_30277(), 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
               class_6367 var20 = bjgpdduaeehaqcplgsl;
               class_6367 var4 = bipyirxjbcedxvarsjh;
               if (var0.lighting) {
                  if (bkxhqvrbunpakbigelx == null) {
                     bkxhqvrbunpakbigelx = bjbuqboszjjecjhwvtr("Bullet target lights", 1616);
                  }

                  brdzvgiahnqfixacbpu.clear();
                  bdgztkmhrxpovwwfbla.get(0, brdzvgiahnqfixacbpu);
                  brdzvgiahnqfixacbpu.position(64);
                  brdzvgiahnqfixacbpu.putFloat(1.0F).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);

                  for (int var5 = 0; var5 < 48; var5++) {
                     if (var5 < var0.points.length) {
                        class_243 var23 = var0.points[var5].method_1020(bzckptsmsgfcsijtdsv);
                        brdzvgiahnqfixacbpu.putFloat((float)var23.field_1352)
                           .putFloat((float)var23.field_1351)
                           .putFloat((float)var23.field_1350)
                           .putFloat(3.5F);
                        brdzvgiahnqfixacbpu.putFloat((var0.color >>> 16 & 0xFF) / 255.0F)
                           .putFloat((var0.color >>> 8 & 0xFF) / 255.0F)
                           .putFloat((var0.color & 0xFF) / 255.0F)
                           .putFloat(var0.fade / var0.points.length);
                     } else {
                        for (int var6 = 0; var6 < 8; var6++) {
                           brdzvgiahnqfixacbpu.putFloat(0.0F);
                        }
                     }
                  }

                  brdzvgiahnqfixacbpu.flip();
                  var2.writeToBuffer(bkxhqvrbunpakbigelx.slice(), brdzvgiahnqfixacbpu);
                  bkctflqpmnptkckehdv(var2, bdvuhjqwonhxbsmbpho, "TargetLightingData", bkxhqvrbunpakbigelx, var20, var4, var1);
                  class_6367 var21 = var20;
                  var20 = var4;
                  var4 = var21;
               }

               if (var0.strength > 0.0F) {
                  if (bhdzqwxbznpkhnqrncg == null) {
                     bhdzqwxbznpkhnqrncg = bjbuqboszjjecjhwvtr("Bullet target lenses", 304);
                  }

                  btxgufbbymsvhlzvspd.clear();
                  btxgufbbymsvhlzvspd.putFloat(0.0F).putFloat(belukxvpswepopssfaf).putFloat(var0.strength * var0.fade).putFloat(0.0F);
                  int var22 = 0;

                  for (class_243 var9 : var0.points) {
                     class_243 var10 = var9.method_1020(bzckptsmsgfcsijtdsv);
                     Vector4f var11 = bjlipwsdhmnfcoifxjz.transform(
                        new Vector4f((float)var10.field_1352, (float)var10.field_1351, (float)var10.field_1350, 1.0F)
                     );
                     if (!(var11.w <= 0.05F)) {
                        float var12 = var11.x / var11.w * 0.5F + 0.5F;
                        float var13 = var11.y / var11.w * 0.5F + 0.5F;
                        float var14 = Math.min(0.45F * bzjwrxjjepepejlxspm / var11.w * 0.5F, 0.35F);
                        if (!(var14 <= 0.0F)
                           && !(var12 < -2.0F * var14)
                           && !(var12 > 1.0F + 2.0F * var14)
                           && !(var13 < -2.0F * var14)
                           && !(var13 > 1.0F + 2.0F * var14)) {
                           btxgufbbymsvhlzvspd.putFloat(var12).putFloat(var13).putFloat(var11.z / var11.w * 0.5F + 0.5F).putFloat(var14);
                           if (++var22 == 18) {
                              break;
                           }
                        }
                     }
                  }

                  while (btxgufbbymsvhlzvspd.position() < 304) {
                     btxgufbbymsvhlzvspd.putFloat(0.0F);
                  }

                  btxgufbbymsvhlzvspd.putFloat(0, var22);
                  btxgufbbymsvhlzvspd.flip();
                  var2.writeToBuffer(bhdzqwxbznpkhnqrncg.slice(), btxgufbbymsvhlzvspd);
                  bkctflqpmnptkckehdv(var2, bdpkfcraolskagvfdph, "TargetLensData", bhdzqwxbznpkhnqrncg, var20, var4, var1);
                  var20 = var4;
               }

               var2.copyTextureToTexture(var20.method_30277(), var1.method_30277(), 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
            } catch (RuntimeException var18) {
               close();
               brmiooxxhzrfqhviakx = new WeakReference(bwtbllirvljejzfotkc.field_1687);
               bshcjebytbknisfpvmp = var0.owner;
               long var3 = System.nanoTime();
               if (beayppqrdummielevyn == 0L || var3 - beayppqrdummielevyn > 30000000000L) {
                  beayppqrdummielevyn = var3;
                  bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Target effects stopped: " + var18.getMessage());
                  if (bwtbllirvljejzfotkc.field_1724 != null) {
                     bwtbllirvljejzfotkc.field_1724.method_7353(class_2561.method_43470("Target scene effects unavailable"), false);
                  }
               }
            } finally {
               bdgztkmhrxpovwwfbla = null;
               bjlipwsdhmnfcoifxjz = null;
            }
         }
      }
   }

   private static GpuBuffer bjbuqboszjjecjhwvtr(String var0, int var1) {
      return RenderSystem.getDevice().createBuffer(() -> var0, 136, var1);
   }

   private static void bkctflqpmnptkckehdv(
      CommandEncoder var0, RenderPipeline var1, String var2, GpuBuffer var3, class_276 var4, class_276 var5, class_276 var6
   ) {
      RenderPass var7 = var0.createRenderPass(() -> "Bullet target scene effect", var5.method_71639(), OptionalInt.empty());

      try {
         var7.setPipeline(var1);
         var7.disableScissor();
         var7.setUniform(var2, var3);
         var7.bindTexture("Sampler0", var4.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         var7.bindTexture("Sampler1", var6.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
         var7.draw(0, 3);
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   public static void bhxqotgssmnhsolyerz(Object var0) {
      if (bshcjebytbknisfpvmp == var0) {
         close();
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
      byppwmfdcfllfrbjzcn = null;
      bshcjebytbknisfpvmp = null;
      bdgztkmhrxpovwwfbla = null;
      bjlipwsdhmnfcoifxjz = null;
      bzckptsmsgfcsijtdsv = null;
      bkhagsltmvswkivgema();
      if (bhdzqwxbznpkhnqrncg != null) {
         bhdzqwxbznpkhnqrncg.close();
      }

      if (bkxhqvrbunpakbigelx != null) {
         bkxhqvrbunpakbigelx.close();
      }

      bkxhqvrbunpakbigelx = null;
      bhdzqwxbznpkhnqrncg = null;
      brmiooxxhzrfqhviakx = new WeakReference(null);
   }

   private record bkctflqpmnptkckehdv(Object owner, Object world, class_243[] points, int color, float fade, float strength, boolean lighting) {
   }
}
