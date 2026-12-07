package com.bulletclient.client.compat.anubis.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

@Environment(EnvType.CLIENT)
public final class batqmzqcbmuzfjtbnmu {
   private static final float biewfgwalhwnlbyyzvf = 1.5F;
   private static boolean bbyqkpbgykuxfyclqxa;
   private static class_243 bgnetokkpxbcmlgeyzp = class_243.field_1353;
   private static class_243 bkxxtkxjcpakhepimhb = class_243.field_1353;
   private static bdyoawrbljahdmcyqqi bpsdfbzmyoowvynezoi;
   private static final Matrix4f bjlipwsdhmnfcoifxjz = new Matrix4f();

   private batqmzqcbmuzfjtbnmu() {
   }

   public static void btewvctgzwuxdhjclwb() {
      bbyqkpbgykuxfyclqxa = false;
      bgnetokkpxbcmlgeyzp = class_243.field_1353;
      bkxxtkxjcpakhepimhb = class_243.field_1353;
      bpsdfbzmyoowvynezoi = null;
      bjlipwsdhmnfcoifxjz.identity();
   }

   public static void bkctflqpmnptkckehdv(Matrix4fc var0, Matrix4fc var1) {
      bbyqkpbgykuxfyclqxa = false;
      bpsdfbzmyoowvynezoi = null;
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.field_1687 != null) {
         if (var2.field_1755 == null || var2.field_1755 instanceof class_408) {
            class_4184 var3 = var2.field_1773.method_19418();
            if (var3 != null && var3.method_19332()) {
               bjlipwsdhmnfcoifxjz.set(var1).mul(var0);
               Matrix4f var4 = bjlipwsdhmnfcoifxjz.invert(new Matrix4f());
               Vector4f var5 = var4.transform(new Vector4f(0.0F, 0.0F, 0.0F, 1.0F));
               Vector4f var6 = var4.transform(new Vector4f(0.0F, 0.0F, -1.0F, 0.0F));
               bgnetokkpxbcmlgeyzp = var3.method_71156();
               bkxxtkxjcpakhepimhb = bgnetokkpxbcmlgeyzp.method_1031(var5.x / var5.w, var5.y / var5.w, var5.z / var5.w);
               class_243 var7 = bgnetokkpxbcmlgeyzp.method_1031(var6.x / var6.w, var6.y / var6.w, var6.z / var6.w);
               Vector3f var8 = new Vector3f()
                  .set(
                     (float)(bkxxtkxjcpakhepimhb.field_1352 - var7.field_1352),
                     (float)(bkxxtkxjcpakhepimhb.field_1351 - var7.field_1351),
                     (float)(bkxxtkxjcpakhepimhb.field_1350 - var7.field_1350)
                  )
                  .normalize();
               double var9 = 2.0 / (var1.m11() * Math.max(1, var2.method_22683().method_4506()));
               bpsdfbzmyoowvynezoi = bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv(var7, var8, var9);
               bbyqkpbgykuxfyclqxa = true;
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_243 var0, int var1) {
      if (bbyqkpbgykuxfyclqxa) {
         bpsdfbzmyoowvynezoi.bkctflqpmnptkckehdv(bkxxtkxjcpakhepimhb, var0, var1, 1.5F);
      }
   }

   public static void benumylyzzmtucdkghr(class_243 var0, double var1, int var3) {
      if (bbyqkpbgykuxfyclqxa) {
         bpsdfbzmyoowvynezoi.bkctflqpmnptkckehdv(var0, var0.method_1031(0.0, var1, 0.0), var3, 1.5F);
      }
   }

   public static Vector4f bgwhwihbukxgcmfkmlw(class_243 var0) {
      return !bbyqkpbgykuxfyclqxa
         ? null
         : bjlipwsdhmnfcoifxjz.transform(
            new Vector4f(
               (float)(var0.field_1352 - bgnetokkpxbcmlgeyzp.field_1352),
               (float)(var0.field_1351 - bgnetokkpxbcmlgeyzp.field_1351),
               (float)(var0.field_1350 - bgnetokkpxbcmlgeyzp.field_1350),
               1.0F
            )
         );
   }

   public static boolean bkctflqpmnptkckehdv(class_4184 var0, class_243 var1) {
      class_243 var2 = var1.method_1020(var0.method_71156());
      Vector3fc var3 = var0.method_19335();
      return var2.field_1352 * var3.x() + var2.field_1351 * var3.y() + var2.field_1350 * var3.z() > 0.05;
   }
}
