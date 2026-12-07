package com.bulletclient.client.compat.anubis.support;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;

public record bqvfnbleutdmpguxhqn(
   RenderPipeline pipeline,
   class_11231 textureSetup,
   Matrix3x2f pose,
   float[] xy,
   float[] uv,
   int[] colors,
   boolean textured,
   class_8030 scissorArea,
   class_8030 bounds
) implements class_11244 {
   public bqvfnbleutdmpguxhqn(RenderPipeline var1, class_11231 var2, Matrix3x2f var3, float[] var4, float[] var5, int var6, boolean var7, class_8030 var8) {
      this(
         var1,
         var2,
         new Matrix3x2f(var3),
         (float[])var4.clone(),
         (float[])var5.clone(),
         new int[]{var6, var6, var6, var6},
         var7,
         var8,
         bounds(var4, var3, var8)
      );
   }

   public bqvfnbleutdmpguxhqn(RenderPipeline var1, class_11231 var2, Matrix3x2f var3, float[] var4, float[] var5, int[] var6, boolean var7, class_8030 var8) {
      this(var1, var2, new Matrix3x2f(var3), (float[])var4.clone(), (float[])var5.clone(), (int[])var6.clone(), var7, var8, bounds(var4, var3, var8));
   }

   private static class_8030 bounds(float[] var0, Matrix3x2f var1, class_8030 var2) {
      float var3 = Math.min(Math.min(var0[0], var0[2]), Math.min(var0[4], var0[6]));
      float var4 = Math.min(Math.min(var0[1], var0[3]), Math.min(var0[5], var0[7]));
      float var5 = Math.max(Math.max(var0[0], var0[2]), Math.max(var0[4], var0[6]));
      float var6 = Math.max(Math.max(var0[1], var0[3]), Math.max(var0[5], var0[7]));
      class_8030 var7 = new class_8030(
            (int)Math.floor(var3),
            (int)Math.floor(var4),
            Math.max(1, (int)Math.ceil(var5) - (int)Math.floor(var3)),
            Math.max(1, (int)Math.ceil(var6) - (int)Math.floor(var4))
         )
         .method_71523(var1);
      return var2 == null ? var7 : var7.method_49701(var2);
   }

   public float[] xy() {
      return (float[])this.xy.clone();
   }

   public float[] uv() {
      return (float[])this.uv.clone();
   }

   public int[] colors() {
      return (int[])this.colors.clone();
   }

   public void method_70917(class_4588 var1) {
      for (int var5 : new int[]{0, 3, 2, 1}) {
         class_4588 var6 = var1.method_70815(this.pose, this.xy[var5 * 2], this.xy[var5 * 2 + 1]);
         if (this.textured) {
            var6.method_22913(this.uv[var5 * 2], this.uv[var5 * 2 + 1]);
         }

         var6.method_39415(this.colors[var5]);
      }
   }

   public RenderPipeline comp_4055() {
      return this.pipeline;
   }

   public class_11231 comp_4056() {
      return this.textureSetup;
   }

   public class_8030 comp_4069() {
      return this.scissorArea;
   }

   public class_8030 comp_4274() {
      return this.bounds;
   }
}
