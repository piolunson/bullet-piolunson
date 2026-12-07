package com.bulletclient.client.util;

import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class bnugayxdmraxexqdpoh {
   private bnugayxdmraxexqdpoh() {
   }

   public static class_243 bkctflqpmnptkckehdv(class_10185 var0, float var1) {
      class_241 var2 = new class_241((var0.comp_3161() ? 1 : 0) - (var0.comp_3162() ? 1 : 0), (var0.comp_3159() ? 1 : 0) - (var0.comp_3160() ? 1 : 0))
         .method_35581();
      class_243 var3 = class_243.method_1030(0.0F, var1);
      return new class_243(
         var2.field_1343 * var3.field_1350 + var2.field_1342 * var3.field_1352, 0.0, var2.field_1342 * var3.field_1350 - var2.field_1343 * var3.field_1352
      );
   }

   public static class_243 bkctflqpmnptkckehdv(class_243 var0, class_10185 var1, float var2, float var3, boolean var4, boolean var5, float var6) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, false);
   }

   public static class_243 bkctflqpmnptkckehdv(class_243 var0, class_10185 var1, float var2, float var3, boolean var4, boolean var5, float var6, boolean var7) {
      if (var4 && var5 && var7) {
         float var8 = var2 * (float) (Math.PI / 180.0);
         var0 = var0.method_1031(-class_3532.method_15374(var8) * 0.2, 0.0, class_3532.method_15362(var8) * 0.2);
      }

      class_243 var9 = bkctflqpmnptkckehdv(var1, var2, var6, var3);
      return new class_243(
         var0.field_1352 + var9.field_1352, var4 ? (var5 ? Math.max(0.42F, var0.field_1351) : 0.0) : var0.field_1351, var0.field_1350 + var9.field_1350
      );
   }

   public static class_243 bkctflqpmnptkckehdv(class_10185 var0, float var1, float var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, 1.0F);
   }

   private static class_243 bkctflqpmnptkckehdv(class_10185 var0, float var1, float var2, float var3) {
      class_241 var4 = new class_241((var0.comp_3161() ? 1 : 0) - (var0.comp_3162() ? 1 : 0), (var0.comp_3159() ? 1 : 0) - (var0.comp_3160() ? 1 : 0))
         .method_35581();
      var4 = var4.method_35582(0.98F);
      if (var0.comp_3164()) {
         var4 = var4.method_35582(var2);
      }

      float var5 = var4.method_35584();
      if (var5 == 0.0F) {
         return class_243.field_1353;
      } else {
         class_241 var6 = var4.method_35582(1.0F / var5);
         float var7 = Math.max(Math.abs(var6.field_1343), Math.abs(var6.field_1342));
         float var8 = Math.min(Math.abs(var6.field_1343), Math.abs(var6.field_1342)) / var7;
         var4 = var6.method_35582(Math.min(var5 * (float)Math.sqrt(1.0F + var8 * var8), 1.0F));
         class_243 var9 = new class_243(var4.field_1343, 0.0, var4.field_1342);
         if (var9.method_1027() > 1.0) {
            var9 = var9.method_1029();
         }

         var9 = var9.method_1021(var3);
         float var10 = class_3532.method_15374(var1 * (float) (Math.PI / 180.0));
         float var11 = class_3532.method_15362(var1 * (float) (Math.PI / 180.0));
         return new class_243(var9.field_1352 * var11 - var9.field_1350 * var10, 0.0, var9.field_1350 * var11 + var9.field_1352 * var10);
      }
   }

   public static boolean brtrqdjaojhkiehriqq(boolean var0, boolean var1, boolean var2, boolean var3) {
      return var0 && var1 && var2 && !var3;
   }

   public static boolean bkctflqpmnptkckehdv(String var0, boolean var1, boolean var2, int var3) {
      return var1 && var2 && (var0.equals("Ninja") || var0.equals("Eagle") && var3 % 3 == 0);
   }
}
