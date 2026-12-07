package com.bulletclient.client.ui;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class bsyfbbcmziiejvzepzp {
   private static final Map<String, class_2960> bmwinlywgsvleyqrllh = new HashMap();
   private static final int btmjbnptvmgkvbiosvk = 512;
   private static final int bdhlrvaulpnfwawzydt = 1024;
   private static final int[] bccexvqanvfcqwirmwr = new int[]{384, 256, 192, 128, 96, 80, 64, 56, 48, 40, 36, 32, 28, 24, 22, 20, 18, 16, 14, 12, 10, 8};
   private static final bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv bcgereoazzquddotdix = new bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(128, 0, 0);
   private static final Map<Integer, bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv> bbtymddboyvkdiotmgd = bnyfvllypoicckmkcoa();

   private bsyfbbcmziiejvzepzp() {
   }

   private static Map<Integer, bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv> bnyfvllypoicckmkcoa() {
      HashMap var0 = new HashMap();
      int var1 = 2;
      int var2 = 2;
      int var3 = 0;

      for (int var7 : bccexvqanvfcqwirmwr) {
         if (var1 + var7 + 2 > 512) {
            var1 = 2;
            var2 += var3 + 4;
            var3 = 0;
         }

         if (var2 + var7 + 2 > 1024) {
            throw new IllegalStateException("HUD icon atlas exceeds its bounds.");
         }

         var0.put(var7, new bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(var7, var1, var2));
         var1 += var7 + 4;
         var3 = Math.max(var3, var7);
      }

      return Map.copyOf(var0);
   }

   static double bkctflqpmnptkckehdv(class_332 var0, float var1) {
      Matrix3x2fStack var2 = var0.method_51448();
      double var3 = Math.max(Math.hypot(var2.m00(), var2.m01()), Math.hypot(var2.m10(), var2.m11())) * class_310.method_1551().method_22683().method_4495();
      return Math.abs(var1) * var3;
   }

   private static int benumylyzzmtucdkghr(class_332 var0, float var1) {
      double var2 = bkctflqpmnptkckehdv(var0, var1);
      if (!Double.isFinite(var2)) {
         return 384;
      } else {
         int var4 = 384;

         for (int var8 : bccexvqanvfcqwirmwr) {
            if (var8 >= var2) {
               var4 = var8;
            }
         }

         return var4;
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, String var1, float var2, float var3, float var4, int var5) {
      if (Float.isFinite(var4) && !(var4 <= 0.0F)) {
         boolean var6 = var1.startsWith("bullet_hud_");
         String var7 = var6 ? var1 + "_filtered" : var1;
         class_2960 var8 = (class_2960)bmwinlywgsvleyqrllh.computeIfAbsent(
            var7, var0x -> class_2960.method_60655("bulletclient", "textures/reference/icons/" + var0x + ".png")
         );
         bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv var9 = var6
            ? (bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv)bbtymddboyvkdiotmgd.get(benumylyzzmtucdkghr(var0, var4))
            : bcgereoazzquddotdix;
         int var10 = var9.pixels();
         Matrix3x2fStack var11 = var0.method_51448();
         var11.pushMatrix();

         try {
            var11.translate(var2, var3);
            var11.scale(var4 / var10, var4 / var10);
            var0.method_25293(
               class_10799.field_56883, var8, 0, 0, var9.u(), var9.v(), var10, var10, var10, var10, var6 ? 512 : var10, var6 ? 1024 : var10, var5
            );
         } finally {
            var11.popMatrix();
         }
      }
   }

   private record bkctflqpmnptkckehdv(int pixels, int u, int v) {
   }
}
