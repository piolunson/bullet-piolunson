package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_437;

public final class bppcmjrmxvophcgjrur {
   private static float zoom = 1.0F;

   private bppcmjrmxvophcgjrur() {
   }

   public static float bkctflqpmnptkckehdv(class_310 var0, int var1, int var2, int var3, int var4) {
      double var5 = var0 == null ? 1.0 : var0.method_22683().method_4495();
      return bghnyqmsipbfbcztnyh.bkctflqpmnptkckehdv(var5, zoom, var1, var2, var3, var4);
   }

   static float benumylyzzmtucdkghr(class_310 var0, int var1, int var2, int var3, int var4) {
      if (var0 == null) {
         return bkctflqpmnptkckehdv(null, var1, var2, var3, var4);
      } else {
         class_1041 var5 = var0.method_22683();
         double var6 = Math.max(1.0, var5.method_4506() / 1080.0);
         return bghnyqmsipbfbcztnyh.bkctflqpmnptkckehdv(var5.method_4495() / var6, zoom, var1, var2, var3, var4);
      }
   }

   public static float bvhjmiejdxwksjajail() {
      return zoom;
   }

   public static void bucoluonrhhcgfjnzzy(float var0) {
      zoom = bghnyqmsipbfbcztnyh.bdweqfedteebsuatzjt(var0);
   }

   public static boolean bkctflqpmnptkckehdv(class_437 var0, int var1, int var2) {
      if (!(var0 instanceof bssjifcbliuubueddkh)
         && !(var0 instanceof baujssbvnzajnkdgfwt)
         && !(var0 instanceof bdratrbhkavtflktchi)
         && !(var0 instanceof bsnsgoscledcgljnroo)) {
         return false;
      } else if ((var2 & 2) != 0 && (var2 & 12) == 0) {
         byte var3 = switch (var1) {
            case 45, 333 -> -1;
            case 61, 334 -> 1;
            default -> 0;
         };
         if (var3 == 0) {
            return false;
         } else {
            bekojfbgwtaepmklxhk(var3);
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean bmmkgxmjvlxlvmqsszn(double var0) {
      class_310 var2 = class_310.method_1551();
      if (var2 == null) {
         return false;
      } else {
         class_1041 var3 = var2.method_22683();
         if (!class_3675.method_15987(var3, 341) && !class_3675.method_15987(var3, 345)) {
            return false;
         } else {
            bekojfbgwtaepmklxhk(var0);
            return true;
         }
      }
   }

   private static void bekojfbgwtaepmklxhk(double var0) {
      float var2 = bghnyqmsipbfbcztnyh.bkctflqpmnptkckehdv(zoom, var0);
      if (var2 != zoom) {
         zoom = var2;
         ConfigManager.save();
      }
   }
}
