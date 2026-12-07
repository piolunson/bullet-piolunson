package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_638;

public final class balwrixlgbbrjfkglna {
   private static final double bfmwzgmusdkjdahhuja = Math.PI * 2;
   private static final double bgnubyqnvpihrymiyvy = 0.055;

   private balwrixlgbbrjfkglna() {
   }

   public static class_243 bfxqezogxjgsojjjzvw(class_638 var0, class_243 var1) {
      class_2338 var2 = class_2338.method_49638(var1);
      double var3 = var1.field_1352 - var2.method_10263();
      double var5 = var1.field_1350 - var2.method_10260();
      double var7 = var1.field_1351;

      for (int var9 = var2.method_10264(); var9 >= var2.method_10264() - 2; var9--) {
         class_2338 var10 = new class_2338(var2.method_10263(), var9, var2.method_10260());
         class_2680 var11 = var0.method_8320(var10);

         for (class_238 var13 : var11.method_26220(var0, var10).method_1090()) {
            if (!(var3 < var13.field_1323) && !(var3 > var13.field_1320) && !(var5 < var13.field_1321) && !(var5 > var13.field_1324)) {
               double var14 = var9 + var13.field_1325;
               boolean var16 = Math.abs(var14 - var1.field_1351) <= 0.02;
               boolean var17 = var11.method_27852(class_2246.field_10477) && var14 >= var1.field_1351 && var14 <= var1.field_1351 + 0.13;
               if (var16 || var17) {
                  var7 = Math.max(var7, var14);
               }
            }
         }
      }

      return new class_243(var1.field_1352, var7 + 0.01, var1.field_1350);
   }

   public static void bkctflqpmnptkckehdv(
      class_4587 var0,
      class_4597 var1,
      class_243 var2,
      balwrixlgbbrjfkglna.bkctflqpmnptkckehdv var3,
      double var4,
      double var6,
      double var8,
      double var10,
      int var12
   ) {
      if (!(var4 <= 0.015) && !(var8 <= 0.005) && bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var2, var4 + 1.0)) {
         float var13 = (float)Math.clamp(var8, 0.0, 1.0);
         float var14 = (float)Math.clamp(1.0 + var6 * 1.4, 1.0, 3.0);
         class_243 var15 = var2.method_1031(0.0, 0.055, 0.0);
         int var16 = bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13 * 0.9F);
         switch (var3) {
            case PULSE_RING:
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0, var1, var15, var4, bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13 * 0.24F), var14 * 2.2F, 48);
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0, var1, var15.method_1031(0.0, 0.005, 0.0), var4, var16, var14, 48);
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var0, var1, var15, var4 * 0.83, bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13 * 0.32F), var14 * 0.7F, 40
               );
               break;
            case ORBIT:
               class_243 var23 = var15.method_1031(0.0, 0.04 + var10 * 0.2, 0.0);

               for (int var24 = 0; var24 < 3; var24++) {
                  double var25 = var10 * 3.2 + (Math.PI * 2) * var24 / 3.0;
                  ArrayList var26 = new ArrayList(13);

                  for (int var22 = 0; var22 <= 12; var22++) {
                     var26.add(benumylyzzmtucdkghr(var23, var4, var25 + var22 * 0.116));
                  }

                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0, var1, var26, var16, var14);
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                     var0,
                     var1,
                     List.of((class_243)var26.getLast()),
                     (float)(0.17 + var4 * 0.08),
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13 * 0.72F),
                     false
                  );
               }

               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var0, var1, var15, var4 * 0.72, bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13 * 0.24F), var14 * 0.65F, 32
               );
               break;
            case SPARK_BURST:
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0, var1, var15, var4 * 0.9, bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13 * 0.37F), var14, 40);
               ArrayList var17 = new ArrayList(32);

               for (int var18 = 0; var18 < 8; var18++) {
                  double var19 = (Math.PI * 2) * var18 / 8.0 + var10 * 0.34;
                  class_243 var21 = benumylyzzmtucdkghr(var15.method_1031(0.0, 0.12 + var10 * 0.26, 0.0), var4 * 1.13, var19);
                  var17.add(benumylyzzmtucdkghr(var15, var4 * 0.72, var19));
                  var17.add(var21);
                  var17.add(benumylyzzmtucdkghr(var15.method_1031(0.0, 0.06, 0.0), var4 * 0.95, var19 + 0.11));
                  var17.add(var21);
               }

               bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var0, var1, var17, var16, var14);
         }
      }
   }

   private static class_243 benumylyzzmtucdkghr(class_243 var0, double var1, double var3) {
      return var0.method_1031(Math.cos(var3) * var1, 0.0, Math.sin(var3) * var1);
   }

   public static enum bkctflqpmnptkckehdv {
      PULSE_RING("Pulse Ring"),
      ORBIT("Orbit"),
      SPARK_BURST("Spark Burst");

      private final String label;

      private bkctflqpmnptkckehdv(String var3) {
         this.label = var3;
      }

      public String label() {
         return this.label;
      }

      public static String[] bjmgdewlwmelijbjdhk() {
         return new String[]{PULSE_RING.label, ORBIT.label, SPARK_BURST.label};
      }

      public static balwrixlgbbrjfkglna.bkctflqpmnptkckehdv bnilqlqzshukplkmrwt(String var0) {
         for (balwrixlgbbrjfkglna.bkctflqpmnptkckehdv var4 : values()) {
            if (var4.label.equals(var0)) {
               return var4;
            }
         }

         return PULSE_RING;
      }
   }
}
