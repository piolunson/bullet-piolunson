package com.bulletclient.client.module.modules.render;

import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

final class byjelzpbojcrbjcccwc {
   private static final class_1799 bdfgwjxowgzisdwjegn = new class_1799(class_1802.field_8288);
   private static final class_1799[] bbqvhyaupmkfincdcvw = new class_1799[]{
      new class_1799(class_1802.field_8743),
      new class_1799(class_1802.field_8523),
      new class_1799(class_1802.field_8396),
      new class_1799(class_1802.field_8660),
      new class_1799(class_1802.field_8845),
      bdfgwjxowgzisdwjegn
   };

   private byjelzpbojcrbjcccwc() {
   }

   static void bkctflqpmnptkckehdv(class_332 var0, int var1, class_1799 var2, int var3, int var4, int var5, float var6) {
      bkctflqpmnptkckehdv(var0, var2 == null ? bbqvhyaupmkfincdcvw[var1] : var2, var3, var4, var5, var6);
   }

   static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, float var4) {
      bkctflqpmnptkckehdv(var0, bdfgwjxowgzisdwjegn, var1, var2, var3, var4);
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_1799 var1, int var2, int var3, int var4, float var5) {
      if (!var1.method_7960() && !(var5 <= 0.0F)) {
         Matrix3x2fStack var6 = var0.method_51448();
         var6.pushMatrix();

         try {
            var6.translate(var2, var3);
            var6.scale(var4 / 16.0F, var4 / 16.0F);
            com.bulletclient.client.ui.bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv(var5, () -> var0.method_51427(var1, 0, 0));
         } finally {
            var6.popMatrix();
         }
      }
   }
}
