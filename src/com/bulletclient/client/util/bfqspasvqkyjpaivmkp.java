package com.bulletclient.client.util;

import com.bulletclient.client.mixin.RenderTypeInvoker;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_12247.class_12248;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class bfqspasvqkyjpaivmkp {
   private static final class_2960 bpavlznkcoouimzpmas = class_2960.method_60655("bulletclient", "textures/effects/wisp_light.png");
   private static class_1921 bsthoxhwqjqgjqtsmmo;
   private static class_1921 bzftyqheuffmdxldiyf;
   private final bcrfqhiwqlvqswsbxnm bwbnkleisctxfbqwbqb = new bcrfqhiwqlvqswsbxnm();
   private final bcrfqhiwqlvqswsbxnm bixyyfewhdyixonedoa = new bcrfqhiwqlvqswsbxnm();

   public void bobwzwehhhdsnmvhjhg() {
      this.bwbnkleisctxfbqwbqb.bobwzwehhhdsnmvhjhg();
      this.bixyyfewhdyixonedoa.bobwzwehhhdsnmvhjhg();
   }

   private static class_1921 bbjgobfpasslrdnzxnz(boolean var0) {
      class_1921 var1 = var0 ? bzftyqheuffmdxldiyf : bsthoxhwqjqgjqtsmmo;
      if (var1 != null) {
         return var1;
      } else {
         RenderPipeline var2 = RenderPipeline.builder(new Snippet[]{bpbmvyjjasllmwxqosu.benumylyzzmtucdkghr(class_10799.field_56883)})
            .withLocation(class_2960.method_60655("bulletclient", var0 ? "wisp_lights_occluded" : "wisp_lights_visible"))
            .withBlend((BlendFunction)class_10799.field_56825.getBlendFunction().orElseThrow())
            .withDepthTestFunction(var0 ? DepthTestFunction.GREATER_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
         class_12248 var3 = class_12247.method_75927(var2)
            .method_76560("Sampler0", bpavlznkcoouimzpmas, () -> RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         var1 = RenderTypeInvoker.bullet$create(var0 ? "bullet_wisps_occluded" : "bullet_wisps_visible", var3.method_75938());
         if (var0) {
            bzftyqheuffmdxldiyf = var1;
         } else {
            bsthoxhwqjqgjqtsmmo = var1;
         }

         return var1;
      }
   }

   public void bkctflqpmnptkckehdv(
      class_4587 var1,
      class_4597 var2,
      class_243 var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      double var9,
      double var11,
      double var13,
      int var15,
      int var16,
      double var17,
      boolean var19,
      boolean var20,
      long var21
   ) {
      double var23 = this.bwbnkleisctxfbqwbqb
         .bkctflqpmnptkckehdv(this.bwbnkleisctxfbqwbqb.bxldzqwlgygsxocffbz() + 30.0, var21, 7.0E7 / Math.max(0.1, var9), false);
      double var25 = this.bixyyfewhdyixonedoa.bkctflqpmnptkckehdv(var20 ? 0.25 : 0.6, var21, 1.8E8, true);
      class_4184 var27 = class_310.method_1551().field_1773.method_19418();
      class_243 var28 = var27.method_71156();
      Vector3f var29 = var27.method_23767().transform(new Vector3f(1.0F, 0.0F, 0.0F));
      Vector3f var30 = var27.method_23767().transform(new Vector3f(0.0F, 1.0F, 0.0F));
      Vector3f var31 = var27.method_23767().transform(new Vector3f(0.0F, 0.0F, -1.0F));
      Matrix4f var32 = var1.method_23760().method_23761();
      var15 = Math.clamp(var15, 1, 3);
      var16 = Math.clamp(var16, 8, 40);

      for (int var33 = 0; var33 < (var19 ? 2 : 1); var33++) {
         float var34 = (float)(var7 * (var33 == 0 ? 1.0 : var25));
         class_4588 var35 = var2.method_73477(bbjgobfpasslrdnzxnz(var33 == 1));

         for (int var36 = 0; var36 < var15; var36++) {
            for (int var37 = 0; var37 < var16; var37++) {
               blxeobqeomvmzuzgiva.bkctflqpmnptkckehdv var38 = blxeobqeomvmzuzgiva.bkctflqpmnptkckehdv(
                  var37, var16, var36, var5, var4, var6, var23, var11, var13
               );
               float var39 = (float)(var3.field_1352 + var38.x() - var28.field_1352) + var31.x() * (float)var38.core() * 0.5F;
               float var40 = (float)(var3.field_1351 + var38.y() - var28.field_1351) + var31.y() * (float)var38.core() * 0.5F;
               float var41 = (float)(var3.field_1350 + var38.z() - var28.field_1350) + var31.z() * (float)var38.core() * 0.5F;
               if (var17 > 0.0) {
                  bkctflqpmnptkckehdv(
                     var35,
                     var32,
                     var29,
                     var30,
                     var39,
                     var40,
                     var41,
                     (float)var38.halo(),
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var8, (float)(var34 * 0.02 * var17))
                  );
               }

               bkctflqpmnptkckehdv(
                  var35, var32, var29, var30, var39, var40, var41, (float)var38.core(), bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var8, var34 * 0.5F)
               );
            }
         }
      }
   }

   public void bkctflqpmnptkckehdv(
      bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv var1,
      class_4587 var2,
      class_4597 var3,
      class_243 var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      double var10,
      double var12,
      double var14,
      int var16,
      int var17,
      double var18,
      boolean var20,
      boolean var21,
      long var22
   ) {
      double var24 = this.bwbnkleisctxfbqwbqb
         .bkctflqpmnptkckehdv(this.bwbnkleisctxfbqwbqb.bxldzqwlgygsxocffbz() + 30.0, var22, 7.0E7 / Math.max(0.1, var10), false);
      double var26 = this.bixyyfewhdyixonedoa.bkctflqpmnptkckehdv(var21 ? 0.25 : 0.6, var22, 1.8E8, true);
      class_4184 var28 = class_310.method_1551().field_1773.method_19418();
      class_243 var29 = var28.method_71156();
      Vector3f var30 = var28.method_23767().transform(new Vector3f(1.0F, 0.0F, 0.0F));
      Vector3f var31 = var28.method_23767().transform(new Vector3f(0.0F, 1.0F, 0.0F));
      Vector3f var32 = var28.method_23767().transform(new Vector3f(0.0F, 0.0F, -1.0F));
      Matrix4f var33 = var2.method_23760().method_23761();
      var16 = Math.clamp(var16, 1, 3);
      var17 = Math.clamp(var17, 8, 40);

      for (int var34 = 0; var34 < (var20 ? 2 : 1); var34++) {
         float var35 = (float)(var8 * (var34 == 0 ? 1.0 : var26));
         class_4588 var36 = var3.method_73477(bbjgobfpasslrdnzxnz(var34 == 1));

         for (int var37 = 0; var37 < var16; var37++) {
            for (int var38 = 0; var38 < var17; var38++) {
               bhaemggilaphpjqzzhn.benumylyzzmtucdkghr var39 = bhaemggilaphpjqzzhn.bkctflqpmnptkckehdv(
                  var1, var38, var17, var37, var6, var5, var7, var24, var12, var14
               );
               float var40 = (float)(var4.field_1352 + var39.x() - var29.field_1352) + var32.x() * (float)var39.core() * 0.5F;
               float var41 = (float)(var4.field_1351 + var39.y() - var29.field_1351) + var32.y() * (float)var39.core() * 0.5F;
               float var42 = (float)(var4.field_1350 + var39.z() - var29.field_1350) + var32.z() * (float)var39.core() * 0.5F;
               float var43 = var35 * (float)var39.opacity();
               if (var18 > 0.0) {
                  bkctflqpmnptkckehdv(
                     var36,
                     var33,
                     var30,
                     var31,
                     var40,
                     var41,
                     var42,
                     (float)var39.halo(),
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var9, (float)(var43 * 0.02 * var18))
                  );
               }

               bkctflqpmnptkckehdv(
                  var36, var33, var30, var31, var40, var41, var42, (float)var39.core(), bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var9, var43 * 0.5F)
               );
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      class_4588 var0, Matrix4f var1, Vector3f var2, Vector3f var3, float var4, float var5, float var6, float var7, int var8
   ) {
      if (var8 >>> 24 != 0) {
         float var9 = var7 * 0.5F;
         benumylyzzmtucdkghr(
            var0, var1, var4 + (-var2.x() - var3.x()) * var9, var5 + (-var2.y() - var3.y()) * var9, var6 + (-var2.z() - var3.z()) * var9, 0.0F, 0.0F, var8
         );
         benumylyzzmtucdkghr(
            var0, var1, var4 + (-var2.x() + var3.x()) * var9, var5 + (-var2.y() + var3.y()) * var9, var6 + (-var2.z() + var3.z()) * var9, 0.0F, 1.0F, var8
         );
         benumylyzzmtucdkghr(
            var0, var1, var4 + (var2.x() + var3.x()) * var9, var5 + (var2.y() + var3.y()) * var9, var6 + (var2.z() + var3.z()) * var9, 1.0F, 1.0F, var8
         );
         benumylyzzmtucdkghr(
            var0, var1, var4 + (var2.x() - var3.x()) * var9, var5 + (var2.y() - var3.y()) * var9, var6 + (var2.z() - var3.z()) * var9, 1.0F, 0.0F, var8
         );
      }
   }

   private static void benumylyzzmtucdkghr(class_4588 var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      var0.method_22918(var1, var2, var3, var4).method_22913(var5, var6).method_39415(var7);
   }
}
