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
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_1044;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class bjyedcqanizftwwfnec {
   private static final class_310 brwiqhxrbnyaxahdyuu = class_310.method_1551();
   private static final int bbpgepcevibuldpvamy = 432;
   private static final int buialckadwijgdjsiet = 108;
   private static final ByteBuffer bljnredjxyzhhojggtc = ByteBuffer.allocateDirect(12960).order(ByteOrder.nativeOrder());
   private static final ByteBuffer bhyymfsfekjwougoyvj = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder());
   private static final RenderPipeline bumrjhoznfymfabjkqt = btaomodwytqnozbssan(false, false);
   private static final RenderPipeline bbeuznhjqccatxiyzxq = btaomodwytqnozbssan(false, true);
   private static final RenderPipeline bckqpxcirvpaamtnyiz = btaomodwytqnozbssan(true, false);
   private static final RenderPipeline bpiknzkutwmxiqzhtmd = btaomodwytqnozbssan(true, true);
   private static GpuBuffer bdjwbtlfkohopyymhej;
   private static GpuBuffer barglqqlkmxlffdvpqz;
   private static Matrix4f bjansivzlgdhsebbuzg;
   private static class_243 bzckptsmsgfcsijtdsv;
   private static Vector3f bxpiarfsmunodrapbry;
   private static Vector3f bdpnufgxbtdximpjomg;
   private static bjyedcqanizftwwfnec.bkctflqpmnptkckehdv btmyaqpfhermbekvzqd;
   private static Object bshcjebytbknisfpvmp;
   private static long beayppqrdummielevyn;
   private static WeakReference<Object> brmiooxxhzrfqhviakx = new WeakReference(null);

   private bjyedcqanizftwwfnec() {
   }

   private static RenderPipeline btaomodwytqnozbssan(boolean var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(class_2960.method_60655("bulletclient", "crystals_" + (var0 ? "bloom_" : "mesh_") + (var1 ? "hidden" : "front")))
         .withVertexShader(class_2960.method_60655("bulletclient", "core/reference_crystals"))
         .withFragmentShader(class_2960.method_60655("bulletclient", var0 ? "core/reference_crystal_bloom" : "core/reference_crystals"))
         .withUniform("TargetWorldData", class_10789.field_60031)
         .withVertexFormat(class_290.field_1575, class_5596.field_27379)
         .withBlend((BlendFunction)class_10799.field_56825.getBlendFunction().orElseThrow())
         .withDepthTestFunction(var1 ? DepthTestFunction.GREATER_DEPTH_TEST : class_10799.field_56906.getDepthTestFunction())
         .withDepthWrite(false)
         .withCull(false);
      if (var0) {
         var2.withSampler("Sampler0");
      }

      return var2.build();
   }

   public static void benumylyzzmtucdkghr(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      btmyaqpfhermbekvzqd = null;
      bjansivzlgdhsebbuzg = null;
      if (brmiooxxhzrfqhviakx.get() != brwiqhxrbnyaxahdyuu.field_1687) {
         bjansivzlgdhsebbuzg = new Matrix4f(var2).mul(var1);
         if (!bjansivzlgdhsebbuzg.isFinite()) {
            bjansivzlgdhsebbuzg = null;
         } else {
            bzckptsmsgfcsijtdsv = var0.method_71156();
            bxpiarfsmunodrapbry = var0.method_23767().transform(new Vector3f(0.5F, 0.0F, 0.0F));
            bdpnufgxbtdximpjomg = var0.method_23767().transform(new Vector3f(0.0F, 0.5F, 0.0F));
         }
      }
   }

   public static void bkctflqpmnptkckehdv(
      Object var0, float[] var1, int[] var2, class_243 var3, class_243[] var4, int var5, float var6, float var7, boolean var8
   ) {
      if (bjansivzlgdhsebbuzg != null && brwiqhxrbnyaxahdyuu.field_1687 != null) {
         btmyaqpfhermbekvzqd = new bjyedcqanizftwwfnec.bkctflqpmnptkckehdv(
            var0, brwiqhxrbnyaxahdyuu.field_1687, (float[])var1.clone(), (int[])var2.clone(), var3, (class_243[])var4.clone(), var5, var6, var7, var8
         );
         bshcjebytbknisfpvmp = var0;
      }
   }

   public static void bpiloaylvflochsztxh() {
      bjyedcqanizftwwfnec.bkctflqpmnptkckehdv var0 = btmyaqpfhermbekvzqd;
      btmyaqpfhermbekvzqd = null;
      if (var0 != null && var0.world == brwiqhxrbnyaxahdyuu.field_1687 && bjansivzlgdhsebbuzg != null) {
         class_276 var1 = brwiqhxrbnyaxahdyuu.method_1522();
         if (var1.method_71640() != null) {
            try {
               bljnredjxyzhhojggtc.clear();
               class_243 var2 = var0.feet.method_1020(bzckptsmsgfcsijtdsv);

               for (int var27 = 0; var27 < 432; var27++) {
                  int var4 = var27 * 3;
                  bkctflqpmnptkckehdv(
                     (float)var2.field_1352 + var0.xyz[var4],
                     (float)var2.field_1351 + var0.xyz[var4 + 1],
                     (float)var2.field_1350 + var0.xyz[var4 + 2],
                     0.0F,
                     0.0F,
                     var0.colors[var27]
                  );
               }

               int var28 = var0.color & 16777215 | Math.round(Math.clamp(var0.opacity * 0.2F, 0.0F, 1.0F) * 255.0F) << 24;
               int[] var29 = new int[]{0, 1, 2, 0, 2, 3};
               float[] var5 = new float[]{0.0F, 0.0F, 1.0F, 1.0F};
               float[] var6 = new float[]{0.0F, 1.0F, 1.0F, 0.0F};

               for (class_243 var10 : var0.points) {
                  class_243 var11 = var10.method_1020(bzckptsmsgfcsijtdsv);

                  for (int var15 : var29) {
                     float var16 = var15 < 2 ? -1.0F : 1.0F;
                     float var17 = var15 != 0 && var15 != 3 ? 1.0F : -1.0F;
                     bkctflqpmnptkckehdv(
                        (float)var11.field_1352 + bxpiarfsmunodrapbry.x * var16 + bdpnufgxbtdximpjomg.x * var17,
                        (float)var11.field_1351 + bxpiarfsmunodrapbry.y * var16 + bdpnufgxbtdximpjomg.y * var17,
                        (float)var11.field_1350 + bxpiarfsmunodrapbry.z * var16 + bdpnufgxbtdximpjomg.z * var17,
                        var5[var15],
                        var6[var15],
                        var28
                     );
                  }
               }

               bljnredjxyzhhojggtc.flip();
               if (bdjwbtlfkohopyymhej == null) {
                  bdjwbtlfkohopyymhej = RenderSystem.getDevice().createBuffer(() -> "Bullet crystal vertices", 40, bljnredjxyzhhojggtc.capacity());
               }

               if (barglqqlkmxlffdvpqz == null) {
                  barglqqlkmxlffdvpqz = RenderSystem.getDevice().createBuffer(() -> "Bullet crystal transform", 136, 80L);
               }

               CommandEncoder var30 = RenderSystem.getDevice().createCommandEncoder();
               var30.writeToBuffer(bdjwbtlfkohopyymhej.slice(), bljnredjxyzhhojggtc);
               class_1044 var31 = brwiqhxrbnyaxahdyuu.method_1531().method_4619(class_2960.method_60655("bulletclient", "textures/reference/bloom.png"));

               for (int var32 = 0; var32 < 2 && (var32 != 1 || var0.throughWalls && !(var0.hidden <= 0.01F)); var32++) {
                  bhyymfsfekjwougoyvj.clear();
                  bjansivzlgdhsebbuzg.get(0, bhyymfsfekjwougoyvj);
                  bhyymfsfekjwougoyvj.position(64);
                  bhyymfsfekjwougoyvj.putFloat(var32 == 0 ? 1.0F : var0.hidden).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F).flip();
                  var30.writeToBuffer(barglqqlkmxlffdvpqz.slice(), bhyymfsfekjwougoyvj);
                  RenderPass var33 = var30.createRenderPass(
                     () -> "Bullet crystal depth layer", var1.method_71639(), OptionalInt.empty(), var1.method_71640(), OptionalDouble.empty()
                  );

                  try {
                     var33.disableScissor();
                     var33.setPipeline(var32 == 0 ? bumrjhoznfymfabjkqt : bbeuznhjqccatxiyzxq);
                     var33.setUniform("TargetWorldData", barglqqlkmxlffdvpqz);
                     var33.setVertexBuffer(0, bdjwbtlfkohopyymhej);
                     var33.draw(0, 432);
                     var33.setPipeline(var32 == 0 ? bckqpxcirvpaamtnyiz : bpiknzkutwmxiqzhtmd);
                     var33.bindTexture("Sampler0", var31.method_71659(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                     var33.draw(432, 108);
                  } catch (Throwable var24) {
                     if (var33 != null) {
                        try {
                           var33.close();
                        } catch (Throwable var23) {
                           var24.addSuppressed(var23);
                        }
                     }

                     throw var24;
                  }

                  if (var33 != null) {
                     var33.close();
                  }
               }
            } catch (RuntimeException var25) {
               close();
               brmiooxxhzrfqhviakx = new WeakReference(brwiqhxrbnyaxahdyuu.field_1687);
               bshcjebytbknisfpvmp = var0.owner;
               barhzyuezaudmtvsglg.bhxqotgssmnhsolyerz(var0.owner);
               long var3 = System.nanoTime();
               if (beayppqrdummielevyn == 0L || var3 - beayppqrdummielevyn > 30000000000L) {
                  beayppqrdummielevyn = var3;
                  bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] Crystal geometry unavailable: " + var25.getMessage());
               }
            } finally {
               bjansivzlgdhsebbuzg = null;
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(float var0, float var1, float var2, float var3, float var4, int var5) {
      bljnredjxyzhhojggtc.putFloat(var0)
         .putFloat(var1)
         .putFloat(var2)
         .putFloat(var3)
         .putFloat(var4)
         .put((byte)(var5 >>> 16))
         .put((byte)(var5 >>> 8))
         .put((byte)var5)
         .put((byte)(var5 >>> 24));
   }

   public static void bhxqotgssmnhsolyerz(Object var0) {
      if (bshcjebytbknisfpvmp == var0) {
         close();
      }
   }

   public static void close() {
      btmyaqpfhermbekvzqd = null;
      bshcjebytbknisfpvmp = null;
      bjansivzlgdhsebbuzg = null;
      bzckptsmsgfcsijtdsv = null;
      bdpnufgxbtdximpjomg = null;
      bxpiarfsmunodrapbry = null;
      if (bdjwbtlfkohopyymhej != null) {
         bdjwbtlfkohopyymhej.close();
      }

      if (barglqqlkmxlffdvpqz != null) {
         barglqqlkmxlffdvpqz.close();
      }

      barglqqlkmxlffdvpqz = null;
      bdjwbtlfkohopyymhej = null;
      brmiooxxhzrfqhviakx = new WeakReference(null);
   }

   private record bkctflqpmnptkckehdv(
      Object owner, Object world, float[] xyz, int[] colors, class_243 feet, class_243[] points, int color, float opacity, float hidden, boolean throughWalls
   ) {
   }
}
