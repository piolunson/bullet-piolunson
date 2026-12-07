package com.bulletclient.client.ui;

import net.minecraft.class_10017;
import net.minecraft.class_10038;
import net.minecraft.class_1299;
import net.minecraft.class_1694;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4590;
import net.minecraft.class_811;
import net.minecraft.class_8113.class_8114;
import net.minecraft.class_8113.class_8117;
import net.minecraft.class_8113.class_8118;
import net.minecraft.class_8113.class_8229;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class btaykxshdwqketntxcm {
   private static final int bwrormrazwackogecfg = 15728880;

   private btaykxshdwqketntxcm() {
   }

   public static btaykxshdwqketntxcm.bkctflqpmnptkckehdv btugstcvpxyabfnqala(String var0) {
      class_310 var1 = class_310.method_1551();
      if (var1 == null || var1.field_1724 == null || var1.field_1687 == null) {
         return null;
      } else if (var0.equals("Chest Minecart")) {
         class_1694 var9 = new class_1694(class_1299.field_6126, var1.field_1687);
         class_10017 var10 = var1.method_1561().method_3953(var9).method_62425(var9, 0.0F);
         var10.field_61823.clear();
         var10.field_61820 = 15728880;
         var10.field_61821 = 0;
         var10.field_53337 = null;
         return new btaykxshdwqketntxcm.bkctflqpmnptkckehdv(var10, 0.98F, 0.7F, 0.98F);
      } else {
         class_1792 var2 = switch (var0) {
            case "Trapped Chest" -> class_1802.field_8247;
            case "Ender Chest" -> class_1802.field_8466;
            case "Shulker Box" -> class_1802.field_8816;
            case "Barrel" -> class_1802.field_16307;
            case "Hopper" -> class_1802.field_8239;
            case "Spawner" -> class_1802.field_8849;
            case "Dropper" -> class_1802.field_8878;
            case "Dispenser" -> class_1802.field_8357;
            case "Furnace" -> class_1802.field_8732;
            default -> class_1802.field_8106;
         };
         class_10038 var3 = new class_10038();
         var3.field_58171 = class_1299.field_42456;
         var1.method_65386().method_65598(var3.field_55313, new class_1799(var2), class_811.field_4315, var1.field_1687, var1.field_1724, 0);
         if (var3.field_55313.method_65606()) {
            return null;
         } else {
            class_238 var11 = var3.field_55313.method_72173();
            if (var11 != null && !(var11.method_17939() <= 0.0) && !(var11.method_17940() <= 0.0) && !(var11.method_17941() <= 0.0)) {
               float var5 = (float)var11.method_17939();
               float var6 = (float)var11.method_17940();
               float var7 = (float)var11.method_17941();
               if (Float.isFinite(var5) && Float.isFinite(var6) && Float.isFinite(var7)) {
                  class_4590 var8 = new class_4590(
                     new Vector3f(
                        (float)(-(var11.field_1323 + var11.field_1320)) * 0.5F,
                        (float)(-var11.field_1322),
                        (float)(-(var11.field_1321 + var11.field_1324)) * 0.5F
                     ),
                     new Quaternionf().rotateY((float) Math.PI),
                     new Vector3f(1.0F),
                     null
                  );
                  var3.field_53305 = new class_8229(
                     class_8118.constant(var8), class_8114.field_42406, 15728880, class_8117.constant(0.0F), class_8117.constant(0.0F), -1
                  );
                  var3.field_61820 = 15728880;
                  var3.field_53329 = var5;
                  var3.field_53330 = var6;
                  return new btaykxshdwqketntxcm.bkctflqpmnptkckehdv(var3, var5, var6, var7);
               } else {
                  return null;
               }
            } else {
               return null;
            }
         }
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      class_332 var0, btaykxshdwqketntxcm.bkctflqpmnptkckehdv var1, int var2, int var3, float var4, float var5, float var6, float var7
   ) {
      if (var1 != null && var3 > var2 && Float.isFinite(var5) && !(var5 <= 0.0F) && Float.isFinite(var4) && Float.isFinite(var6) && Float.isFinite(var7)) {
         Matrix3x2fStack var8 = var0.method_51448();
         float var9 = var4 - var1.height() * var5 - 16.0F;
         float var10 = var4 + 16.0F;
         int var11 = (int)Math.floor(var8.m00() * var2 + var8.m10() * var9 + var8.m20());
         int var12 = (int)Math.floor(var8.m01() * var2 + var8.m11() * var9 + var8.m21());
         int var13 = (int)Math.ceil(var8.m00() * var3 + var8.m10() * var10 + var8.m20());
         int var14 = (int)Math.ceil(var8.m01() * var3 + var8.m11() * var10 + var8.m21());
         float var15 = var5 * (float)Math.hypot(var8.m00(), var8.m01());
         if (var13 > var11 && var14 > var12 && Float.isFinite(var15) && !(var15 <= 0.0F)) {
            Quaternionf var16 = new Quaternionf().rotateZ((float) Math.PI).rotateX(var7).rotateY(var6);
            var0.method_70856(var1.state(), var15, new Vector3f(0.0F, var1.height() / 2.0F, 0.0F), var16, null, var11, var12, var13, var14);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public record bkctflqpmnptkckehdv(class_10017 state, float width, float height, float depth) {
   }
}
