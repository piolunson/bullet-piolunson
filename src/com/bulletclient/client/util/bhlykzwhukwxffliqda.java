package com.bulletclient.client.util;

import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_742;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bhlykzwhukwxffliqda {
   private bhlykzwhukwxffliqda() {
   }

   public static boolean bkctflqpmnptkckehdv(class_1297 var0, float var1, float var2, double var3) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, false);
   }

   public static boolean benumylyzzmtucdkghr(class_1297 var0, float var1, float var2, double var3) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, true);
   }

   public static boolean bfxqezogxjgsojjjzvw(class_1297 var0, float var1, float var2, double var3) {
      return bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq())
         ? false
         : bkctflqpmnptkckehdv(var0, var1, var2, var3, true, false);
   }

   private static boolean bkctflqpmnptkckehdv(class_1297 var0, float var1, float var2, double var3, boolean var5) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, true);
   }

   private static boolean bkctflqpmnptkckehdv(class_1297 var0, float var1, float var2, double var3, boolean var5, boolean var6) {
      class_310 var7 = class_310.method_1551();
      if (var7.field_1724 != null
         && var7.field_1687 != null
         && var0 != null
         && !var0.method_31481()
         && var0 != var7.field_1724
         && var0.method_73183() == var7.field_1687
         && var7.field_1687.method_8469(var0.method_5628()) == var0
         && Double.isFinite(var3)
         && !(var3 <= 0.0)
         && !(var3 > 64.0)) {
         float var9 = var1;
         float var10 = var2;
         class_243 var8;
         if (var6) {
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var11 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            double var12 = var7.field_1724.method_5751();
            if (!buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
               var11, var1, var2, var7.field_1724.method_23317(), var7.field_1724.method_23318(), var7.field_1724.method_23321(), var12
            )) {
               return false;
            }

            var8 = new class_243(var11.x(), buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(var11, var12), var11.z());
            var9 = var11.yaw();
            var10 = var11.pitch();
         } else {
            if (!Float.isFinite(var1) || !Float.isFinite(var2) || Math.abs(var2) > 90.0F) {
               return false;
            }

            var8 = var7.field_1724.method_5836(1.0F);
            if (!Double.isFinite(var8.field_1352) || !Double.isFinite(var8.field_1351) || !Double.isFinite(var8.field_1350)) {
               return false;
            }
         }

         class_243 var20 = var8.method_1019(class_243.method_1030(var10, var9).method_1021(var3));
         int var21 = Math.max(1, (int)Math.ceil(var3 * 2.0));

         for (int var13 = 0; var13 <= var21; var13++) {
            if (!var7.field_1687.method_22340(class_2338.method_49638(var8.method_1019(var20.method_1020(var8).method_1021((double)var13 / var21))))) {
               return false;
            }
         }

         class_238 var22 = var5 ? var0.method_5829() : bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var0);
         class_243 var14 = var22.method_1006(var8) ? var8 : (class_243)var22.method_992(var8, var20).orElse(null);
         if (var14 == null) {
            return false;
         } else {
            double var15 = var8.method_1025(var14);
            class_3965 var17 = var7.field_1687.method_17742(new class_3959(var8, var20, class_3960.field_17558, class_242.field_1348, var7.field_1724));
            if (var17.method_17783() != class_240.field_1333 && var8.method_1025(var17.method_17784()) <= var15) {
               return false;
            } else {
               for (class_1297 var19 : var7.field_1687
                  .method_8333(
                     var7.field_1724,
                     new class_238(var8, var20).method_1014(1.0),
                     var1x -> var1x != var0 && !var1x.method_31481() && !var1x.method_7325() && var1x.method_5863()
                  )) {
                  if (bkctflqpmnptkckehdv(var19, var8, var20, var15, var5)) {
                     return false;
                  }
               }

               for (class_742 var24 : var7.field_1687.method_18456()) {
                  if (var24 != var7.field_1724
                     && var24 != var0
                     && !var24.method_31481()
                     && !var24.method_7325()
                     && var24.method_5863()
                     && bkctflqpmnptkckehdv(var24, var8, var20, var15, var5)) {
                     return false;
                  }
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_1297 var0, class_243 var1, class_243 var2, double var3, boolean var5) {
      class_238 var6 = var5 ? var0.method_5829() : bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var0);
      Optional var7 = var6.method_992(var1, var2);
      return var6.method_1006(var1) || var7.isPresent() && var1.method_1025((class_243)var7.get()) <= var3;
   }
}
