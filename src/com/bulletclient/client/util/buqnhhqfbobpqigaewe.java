package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1087;
import net.minecraft.class_10889;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import net.minecraft.class_4597.class_4598;

public final class buqnhhqfbobpqigaewe {
   private static final int bwnyaxieqieywgpmagz = 128;
   private static final int btutvmcvzfzzbwknuyw = 96;
   private static final Map<buqnhhqfbobpqigaewe.bkctflqpmnptkckehdv, List<class_777>> blhtmiroynzryjwqqyk = new LinkedHashMap();
   private static WeakReference<Object> bxndssopucitemhccgp = new WeakReference(null);

   private buqnhhqfbobpqigaewe() {
   }

   public static void bkctflqpmnptkckehdv(WorldRenderContext var0, com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var1) {
      bcrzzofeumkoltukdab.bkctflqpmnptkckehdv(var1, var0.matrices(), var0.consumers());
   }

   public static boolean bkctflqpmnptkckehdv(class_4587 var0, class_4597 var1, class_2338 var2, class_2680 var3, float var4) {
      if (!(var1 instanceof class_4598 var5)) {
         return false;
      } else {
         class_310 var6 = class_310.method_1551();
         if (var6.field_1687 == null) {
            return false;
         } else {
            if (bxndssopucitemhccgp.get() != var6.field_1687) {
               bxndssopucitemhccgp = new WeakReference(var6.field_1687);
               blhtmiroynzryjwqqyk.clear();
            }

            class_1087 var7 = var6.method_1541().method_3349(var3);
            buqnhhqfbobpqigaewe.bkctflqpmnptkckehdv var8 = new buqnhhqfbobpqigaewe.bkctflqpmnptkckehdv(var3, var7);
            List var9 = (List)blhtmiroynzryjwqqyk.get(var8);
            if (var9 == null) {
               ArrayList var10 = new ArrayList();
               var7.method_68513(class_5819.method_43049(0L), var10);
               ArrayList var11 = new ArrayList(6);

               for (class_10889 var13 : var10) {
                  bfxqezogxjgsojjjzvw(var11, var13.method_68509(null));

                  for (class_2350 var17 : class_2350.values()) {
                     bfxqezogxjgsojjjzvw(var11, var13.method_68509(var17));
                  }

                  if (var11.size() >= 96) {
                     break;
                  }
               }

               var9 = List.copyOf(var11);
               if (blhtmiroynzryjwqqyk.size() >= 128) {
                  blhtmiroynzryjwqqyk.clear();
               }

               blhtmiroynzryjwqqyk.put(var8, var9);
            }

            if (var9.isEmpty()) {
               return false;
            } else {
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var0, var5, var2, var3, var9, var4);
               return true;
            }
         }
      }
   }

   private static void bfxqezogxjgsojjjzvw(List<class_777> var0, List<class_777> var1) {
      for (class_777 var3 : var1) {
         if (var0.size() >= 96) {
            return;
         }

         var0.add(var3);
      }
   }

   private record bkctflqpmnptkckehdv(class_2680 state, Object model) {
      public boolean equals(Object var1) {
         return var1 instanceof buqnhhqfbobpqigaewe.bkctflqpmnptkckehdv var2 && this.state == var2.state && this.model == var2.model;
      }

      public int hashCode() {
         return 31 * System.identityHashCode(this.state) + System.identityHashCode(this.model);
      }
   }
}
