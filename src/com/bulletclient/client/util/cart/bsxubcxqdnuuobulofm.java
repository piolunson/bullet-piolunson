package com.bulletclient.client.util.cart;

import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class bsxubcxqdnuuobulofm {
   private bsxubcxqdnuuobulofm() {
   }

   public static bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(class_638 var0, class_746 var1, float var2, float var3, float var4) {
      if (var0 != null && var1 != null && !(var2 < 0.1F) && Float.isFinite(var3) && Float.isFinite(var4)) {
         bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var5 = bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, var2, var3, var4);
         bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var6 = bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var0, var1, var5.origin(), var5.velocity(), 300, null);
         class_3965 var7 = var6.blockHit();
         if (var7 != null && var7.method_17783() == class_240.field_1332) {
            class_2338 var8 = var7.method_17777().method_10093(var7.method_17780());
            if (var0.method_22340(var8) && !bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(var0, var1, var8)) {
               boolean var9 = var0.method_8320(var8).method_26164(class_3481.field_15463);
               if (!var9 && bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(var0, var1, var8) == null) {
                  return null;
               } else {
                  class_243 var10 = class_243.method_24955(var8).method_1031(0.0, 0.0625, 0.0);
                  return !bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(var1, var10)
                     ? null
                     : new bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw(var8, new class_3965(var10, class_2350.field_11036, var8, false), var6.path());
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_638 var0, List<class_243> var1, class_2338 var2, class_2680 var3) {
      class_265 var4 = var3.method_26220(var0, var2);
      if (var4.method_1110()) {
         return true;
      } else {
         int var5 = var1.size();

         for (int var6 = 1; var6 < var5; var6++) {
            if (var4.method_1092((class_243)var1.get(var6 - 1), (class_243)var1.get(var6), var2) != null) {
               return false;
            }
         }

         return true;
      }
   }
}
