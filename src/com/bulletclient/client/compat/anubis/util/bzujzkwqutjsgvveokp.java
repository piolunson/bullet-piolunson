package com.bulletclient.client.compat.anubis.util;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10366;
import net.minecraft.class_10799;
import net.minecraft.class_11286;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

@Environment(EnvType.CLIENT)
public final class bzujzkwqutjsgvveokp {
   private static final int blfvygruaiwcarugabg = 64000;
   private static final int bcqnqnxhpztsfdhbwyb = 3;
   private static final RenderPipeline bippcvssdavjupdwtoi = bkctflqpmnptkckehdv("world_quads", DepthTestFunction.LEQUAL_DEPTH_TEST);
   private static final RenderPipeline byccgrhwuyaqftaafpf = bkctflqpmnptkckehdv("world_quads_on_top", DepthTestFunction.NO_DEPTH_TEST);
   private static final bzujzkwqutjsgvveokp bpqnqpznrivyxutnemv = new bzujzkwqutjsgvveokp(bippcvssdavjupdwtoi);
   private static final bzujzkwqutjsgvveokp bsmblroutyoznjudlzt = new bzujzkwqutjsgvveokp(byccgrhwuyaqftaafpf);
   private static double bsqiiblhwytddlqyjkv;
   private static double blrbnoccvlxczrzqkzt;
   private static double bxomvxgmixmyigzsase;
   private static class_9799 btmttkxqiidxripoyyw;
   private static class_11286 bhafxwqukdkhewcqopz;
   private final RenderPipeline brkcjvgsumonalbcrva;
   private float[] bhgjjcdrhfsokewdtvg = new float[3072];
   private int[] colors = new int[256];
   private int bdjupldcmlnfbzddspb;

   private bzujzkwqutjsgvveokp(RenderPipeline var1) {
      this.brkcjvgsumonalbcrva = var1;
   }

   private static RenderPipeline bkctflqpmnptkckehdv(String var0, DepthTestFunction var1) {
      return RenderPipeline.builder(new Snippet[]{class_10799.field_60125})
         .withLocation(class_2960.method_60655("anubis", "pipeline/" + var0))
         .withVertexShader("core/position_color")
         .withFragmentShader("core/position_color")
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthWrite(false)
         .withDepthTestFunction(var1)
         .withCull(false)
         .withVertexFormat(class_290.field_1576, class_5596.field_27382)
         .build();
   }

   public static bzujzkwqutjsgvveokp bhxqotgssmnhsolyerz(boolean var0) {
      return var0 ? bsmblroutyoznjudlzt : bpqnqpznrivyxutnemv;
   }

   public static void btewvctgzwuxdhjclwb() {
      bpqnqpznrivyxutnemv.bdjupldcmlnfbzddspb = 0;
      bsmblroutyoznjudlzt.bdjupldcmlnfbzddspb = 0;
      bxomvxgmixmyigzsase = 0.0;
      blrbnoccvlxczrzqkzt = 0.0;
      bsqiiblhwytddlqyjkv = 0.0;
   }

   public static void brtrqdjaojhkiehriqq(class_243 var0) {
      bsqiiblhwytddlqyjkv = var0.field_1352;
      blrbnoccvlxczrzqkzt = var0.field_1351;
      bxomvxgmixmyigzsase = var0.field_1350;
      bpqnqpznrivyxutnemv.bdjupldcmlnfbzddspb = 0;
      bsmblroutyoznjudlzt.bdjupldcmlnfbzddspb = 0;
   }

   public boolean benumylyzzmtucdkghr(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25
   ) {
      if (var25 >>> 24 >= 3 && this.bsxpjigvdpogcwoeawd(1)) {
         int var26 = this.bdjupldcmlnfbzddspb * 12;
         float[] var27 = this.bhgjjcdrhfsokewdtvg;
         var27[var26] = (float)(var1 - bsqiiblhwytddlqyjkv);
         var27[var26 + 1] = (float)(var3 - blrbnoccvlxczrzqkzt);
         var27[var26 + 2] = (float)(var5 - bxomvxgmixmyigzsase);
         var27[var26 + 3] = (float)(var7 - bsqiiblhwytddlqyjkv);
         var27[var26 + 4] = (float)(var9 - blrbnoccvlxczrzqkzt);
         var27[var26 + 5] = (float)(var11 - bxomvxgmixmyigzsase);
         var27[var26 + 6] = (float)(var13 - bsqiiblhwytddlqyjkv);
         var27[var26 + 7] = (float)(var15 - blrbnoccvlxczrzqkzt);
         var27[var26 + 8] = (float)(var17 - bxomvxgmixmyigzsase);
         var27[var26 + 9] = (float)(var19 - bsqiiblhwytddlqyjkv);
         var27[var26 + 10] = (float)(var21 - blrbnoccvlxczrzqkzt);
         var27[var26 + 11] = (float)(var23 - bxomvxgmixmyigzsase);
         this.colors[this.bdjupldcmlnfbzddspb++] = var25;
         return true;
      } else {
         return false;
      }
   }

   public void bkctflqpmnptkckehdv(double[] var1, int[] var2, int var3) {
      if (var3 > 0) {
         int var4 = Math.min(var3, 64000 - this.bdjupldcmlnfbzddspb);
         if (var4 > 0 && this.bsxpjigvdpogcwoeawd(var4)) {
            float[] var5 = this.bhgjjcdrhfsokewdtvg;
            int var6 = this.bdjupldcmlnfbzddspb * 12;
            int var7 = 0;

            for (int var8 = 0; var8 < var4; var8++) {
               int var9 = var2[var8];
               if (var9 >>> 24 >= 3) {
                  int var10 = var8 * 12;

                  for (byte var11 = 0; var11 < 12; var11 += 3) {
                     var5[var6 + var11] = (float)(var1[var10 + var11] - bsqiiblhwytddlqyjkv);
                     var5[var6 + var11 + 1] = (float)(var1[var10 + var11 + 1] - blrbnoccvlxczrzqkzt);
                     var5[var6 + var11 + 2] = (float)(var1[var10 + var11 + 2] - bxomvxgmixmyigzsase);
                  }

                  this.colors[this.bdjupldcmlnfbzddspb + var7] = var9;
                  var7++;
                  var6 += 12;
               }
            }

            this.bdjupldcmlnfbzddspb += var7;
         }
      }
   }

   private boolean bsxpjigvdpogcwoeawd(int var1) {
      if (this.bdjupldcmlnfbzddspb + var1 <= this.colors.length) {
         return true;
      } else if (this.bdjupldcmlnfbzddspb + var1 > 64000) {
         return false;
      } else {
         int var2 = Math.min(64000, Math.max(this.colors.length * 2, this.bdjupldcmlnfbzddspb + var1));
         this.colors = Arrays.copyOf(this.colors, var2);
         this.bhgjjcdrhfsokewdtvg = Arrays.copyOf(this.bhgjjcdrhfsokewdtvg, var2 * 12);
         return true;
      }
   }

   public static void bkctflqpmnptkckehdv(Matrix4f var0, Matrix4f var1) {
      if (bpqnqpznrivyxutnemv.bdjupldcmlnfbzddspb != 0 || bsmblroutyoznjudlzt.bdjupldcmlnfbzddspb != 0) {
         if (bhafxwqukdkhewcqopz == null) {
            bhafxwqukdkhewcqopz = new class_11286("anubis world quads");
         }

         RenderSystem.backupProjectionMatrix();
         RenderSystem.setProjectionMatrix(bhafxwqukdkhewcqopz.method_71123(var1), class_10366.field_54953);

         try {
            bpqnqpznrivyxutnemv.bkctflqpmnptkckehdv(var0);
            bsmblroutyoznjudlzt.bkctflqpmnptkckehdv(var0);
         } finally {
            RenderSystem.restoreProjectionMatrix();
            bpqnqpznrivyxutnemv.bdjupldcmlnfbzddspb = 0;
            bsmblroutyoznjudlzt.bdjupldcmlnfbzddspb = 0;
         }
      }
   }

   private void bkctflqpmnptkckehdv(Matrix4f var1) {
      if (this.bdjupldcmlnfbzddspb != 0) {
         if (btmttkxqiidxripoyyw == null) {
            btmttkxqiidxripoyyw = new class_9799(this.bdjupldcmlnfbzddspb * 4 * class_290.field_1576.getVertexSize());
         }

         class_287 var2 = new class_287(btmttkxqiidxripoyyw, class_5596.field_27382, class_290.field_1576);
         float[] var3 = this.bhgjjcdrhfsokewdtvg;
         int var4 = 0;

         for (byte var5 = 0; var4 < this.bdjupldcmlnfbzddspb; var5 += 12) {
            int var6 = this.colors[var4];
            var2.method_22912(var3[var5], var3[var5 + 1], var3[var5 + 2]).method_39415(var6);
            var2.method_22912(var3[var5 + 3], var3[var5 + 4], var3[var5 + 5]).method_39415(var6);
            var2.method_22912(var3[var5 + 6], var3[var5 + 7], var3[var5 + 8]).method_39415(var6);
            var2.method_22912(var3[var5 + 9], var3[var5 + 10], var3[var5 + 11]).method_39415(var6);
            var4++;
         }

         class_9801 var19 = var2.method_60794();

         label78: {
            try {
               if (var19 == null) {
                  break label78;
               }

               GpuBuffer var7 = class_290.field_1576.uploadImmediateVertexBuffer(var19.method_60818());
               class_5590 var8 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
               int var9 = var19.method_60822().comp_751();
               GpuBufferSlice var10 = RenderSystem.getDynamicUniforms()
                  .method_71106(var1, new Vector4f(1.0F, 1.0F, 1.0F, 1.0F), new Vector3f(), new Matrix4f());
               class_276 var11 = class_310.method_1551().method_1522();
               RenderPass var12 = RenderSystem.getDevice()
                  .createCommandEncoder()
                  .createRenderPass(() -> "Anubis world quads", var11.method_71639(), OptionalInt.empty(), var11.method_71640(), OptionalDouble.empty());

               try {
                  var12.setPipeline(this.brkcjvgsumonalbcrva);
                  RenderSystem.bindDefaultUniforms(var12);
                  var12.setUniform("DynamicTransforms", var10);
                  var12.setVertexBuffer(0, var7);
                  var12.setIndexBuffer(var8.method_68274(var9), var8.method_31924());
                  var12.drawIndexed(0, 0, var9, 1);
               } catch (Throwable var17) {
                  if (var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var12 != null) {
                  var12.close();
               }
            } catch (Throwable var18) {
               if (var19 != null) {
                  try {
                     var19.close();
                  } catch (Throwable var15) {
                     var18.addSuppressed(var15);
                  }
               }

               throw var18;
            }

            if (var19 != null) {
               var19.close();
            }

            return;
         }

         if (var19 != null) {
            var19.close();
         }
      }
   }
}
