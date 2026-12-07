package com.bulletclient.client.ui;

import com.bulletclient.client.util.bjribsytoelitunvykw;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.bulletclient.client.util.busbuyzahblgicbusjp;
import net.minecraft.class_10055;
import net.minecraft.class_1068;
import net.minecraft.class_10799;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4050;
import net.minecraft.class_742;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class bvophianfmxfommakaa {
   public static final float bcojzilbfzvfsysdmts = 1.875F;

   private bvophianfmxfommakaa() {
   }

   public static boolean benumylyzzmtucdkghr(class_332 var0, int var1, int var2, float var3, float var4) {
      return benumylyzzmtucdkghr(var0, var1, var2, var3, var4, null, 0.45F);
   }

   public static boolean bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, float var3, float var4, float var5, float var6) {
      return Float.isFinite(var5) && Float.isFinite(var6) ? bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, null, var5, var6) : false;
   }

   public static boolean bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, float var3, float var4) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, null, 0.0F, 0.0F, true);
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, class_742 var1, int var2, int var3, float var4, float var5) {
      if (var3 > var2 && Float.isFinite(var4) && Float.isFinite(var5) && !(var5 <= 0.0F)) {
         if (!bkctflqpmnptkckehdv(var0, var2, var3, var4, var5, null, 0.18F, 0.0F, false, var1)) {
            class_2960 var6 = btktsyzjpevueiiqpxe(var1);
            float var7 = var5 * 1.875F / 32.0F;
            Matrix3x2fStack var8 = var0.method_51448();
            var8.pushMatrix();

            try {
               var8.translate((var2 + var3) / 2.0F, var4 - 32.0F * var7);
               var8.scale(var7, var7);
               bkctflqpmnptkckehdv(var0, var6, -4, 0, 8, 8, 8, 8, 40, 8);
               bkctflqpmnptkckehdv(var0, var6, -4, 8, 8, 12, 20, 20, 20, 36);
               bkctflqpmnptkckehdv(var0, var6, -8, 8, 4, 12, 44, 20, 44, 36);
               bkctflqpmnptkckehdv(var0, var6, 4, 8, 4, 12, 36, 52, 52, 52);
               bkctflqpmnptkckehdv(var0, var6, -4, 20, 4, 12, 4, 20, 4, 36);
               bkctflqpmnptkckehdv(var0, var6, 0, 20, 4, 12, 20, 52, 4, 52);
            } finally {
               var8.popMatrix();
            }
         }
      }
   }

   public static class_2960 btktsyzjpevueiiqpxe(class_742 var0) {
      return var0 == null ? bztqkkumfecbffzabsw() : var0.method_52814().comp_1626().comp_3627();
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_2960 var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      var0.method_25293(class_10799.field_56883, var1, var2, var3, var6, var7, var4, var5, var4, var5, 64, 64, -1);
      var0.method_25293(class_10799.field_56883, var1, var2, var3, var8, var9, var4, var5, var4, var5, 64, 64, -1);
   }

   public static class_2960 bztqkkumfecbffzabsw() {
      return class_1068.method_62620().comp_1626().comp_3627();
   }

   public static boolean bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, float var3, float var4, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var5) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, 0.45F);
   }

   public static boolean bkctflqpmnptkckehdv(
      class_332 var0, int var1, int var2, float var3, float var4, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var5, float var6
   ) {
      float var7 = Float.isFinite(var6) ? (float)Math.IEEEremainder(var6, Math.PI * 2) : 0.45F;
      return var5 != null && benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var7);
   }

   private static boolean benumylyzzmtucdkghr(
      class_332 var0, int var1, int var2, float var3, float var4, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var5, float var6
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, 0.0F);
   }

   private static boolean bkctflqpmnptkckehdv(
      class_332 var0, int var1, int var2, float var3, float var4, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var5, float var6, float var7
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var7, false);
   }

   private static boolean bkctflqpmnptkckehdv(
      class_332 var0, int var1, int var2, float var3, float var4, busbuyzahblgicbusjp.bkctflqpmnptkckehdv var5, float var6, float var7, boolean var8
   ) {
      class_310 var9 = class_310.method_1551();
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9 == null ? null : var9.field_1724);
   }

   private static boolean bkctflqpmnptkckehdv(
      class_332 var0,
      int var1,
      int var2,
      float var3,
      float var4,
      busbuyzahblgicbusjp.bkctflqpmnptkckehdv var5,
      float var6,
      float var7,
      boolean var8,
      class_742 var9
   ) {
      class_310 var10 = class_310.method_1551();
      if (var9 != null
         && var10 != null
         && var10.field_1687 != null
         && var9.method_73183() == var10.field_1687
         && var2 > var1
         && Float.isFinite(var3)
         && Float.isFinite(var4)
         && !(var4 <= 0.0F)) {
         if (!(var10.method_1561().method_3953(var9).method_62425(var9, 1.0F) instanceof class_10055 var12)) {
            return false;
         } else {
            var12.field_61823.clear();
            var12.field_61821 = 0;
            var12.field_53333 = false;
            var12.field_53461 = false;
            var12.field_53335 = false;
            var12.field_53337 = null;
            var12.field_53338 = null;
            var12.field_53525 = null;
            var12.field_53542 = false;
            var12.field_53446 = 180.0F;
            var12.field_53447 = 0.0F;
            var12.field_53448 = 0.0F;
            var12.field_53465 = class_4050.field_18076;
            var12.field_53413 = false;
            var12.field_53449 = 0.0F;
            var12.field_53410 = false;
            var12.field_53411 = false;
            var12.field_53459 = false;
            var12.field_53414 = false;
            var12.field_53412 = false;
            var12.field_53403 = 0.0F;
            var12.field_53451 = 0.0F;
            var12.field_53450 = 0.0F;
            var12.field_63604 = 0.0F;
            var12.field_53453 = 1.0F;
            var12.field_53329 = 0.6F;
            var12.field_53330 = 1.8F;
            if (var8) {
               bkctflqpmnptkckehdv(var12);
            }

            if (var12 instanceof bobizisocmaoizclpec var13) {
               var13.bullet$setChamsColor(0);
               var13.bullet$setGhostColor(0);
               var13.bullet$setRimColor(0);
               var13.bullet$setHaloColor(0);
               var13.bullet$setGhostStamp(false);
               bjribsytoelitunvykw.bkctflqpmnptkckehdv(var13, var5);
            } else if (var5 != null) {
               return false;
            }

            Matrix3x2fStack var23 = var0.method_51448();
            float var14 = 8.0F;
            if (var5 != null) {
               double var15 = var10.method_22683().method_4495() * Math.hypot(var23.m10(), var23.m11());
               if (!(var15 > 0.0) || !Double.isFinite(var15)) {
                  return false;
               }

               float var17 = var5.params().lineWidth() + var5.params().glowRadius() + 4.0F;
               var14 = Math.max(var14, (float)(var17 / var15));
            }

            float var24 = var3 - var12.field_53330 * var4 - var14;
            float var16 = var3 + var14;
            int var25 = (int)Math.floor(var23.m00() * var1 + var23.m10() * var24 + var23.m20());
            int var18 = (int)Math.floor(var23.m01() * var1 + var23.m11() * var24 + var23.m21());
            int var19 = (int)Math.ceil(var23.m00() * var2 + var23.m10() * var16 + var23.m20());
            int var20 = (int)Math.ceil(var23.m01() * var2 + var23.m11() * var16 + var23.m21());
            float var21 = var4 * (float)Math.hypot(var23.m00(), var23.m01());
            if (var19 > var25 && var20 > var18 && Float.isFinite(var21) && !(var21 <= 0.0F)) {
               Quaternionf var22 = new Quaternionf().rotateZ((float) Math.PI).rotateX(var7).rotateY(var6);
               var0.method_70856(var12, var21, new Vector3f(0.0F, var12.field_53330 / 2.0F, 0.0F), var22, null, var25, var18, var19, var20);
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(class_10055 var0) {
      var0.field_53520 = class_1068.method_62620();
      var0.field_53532 = false;
      var0.field_62758 = false;
      var0.field_55317.method_65605();
      var0.field_55305.method_65605();
      var0.field_55307.method_65605();
      var0.field_63601 = class_1799.field_8037;
      var0.field_63602 = class_1799.field_8037;
      var0.field_55309 = class_1799.field_8037;
      var0.field_53418 = bvophianfmxfommakaa.bkctflqpmnptkckehdv.bfhkgfabtkzmzudqdqz;
      var0.field_53419 = bvophianfmxfommakaa.bkctflqpmnptkckehdv.buysbmqdrcldeqditzk;
      var0.field_53420 = bvophianfmxfommakaa.bkctflqpmnptkckehdv.bnfqxaydjilpujcgfzc;
      var0.field_53330 = 1.875F;
   }

   private static final class bkctflqpmnptkckehdv {
      private static final class_1799 bfhkgfabtkzmzudqdqz = new class_1799(class_1802.field_8523);
      private static final class_1799 buysbmqdrcldeqditzk = new class_1799(class_1802.field_8396);
      private static final class_1799 bnfqxaydjilpujcgfzc = new class_1799(class_1802.field_8660);
   }
}
