package com.bulletclient.client.util;

import com.bulletclient.client.mixin.LivingEntityAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class bjikswzugyxptuioqxe {
   private bjikswzugyxptuioqxe() {
   }

   public static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, false);
   }

   public static float bfxqezogxjgsojjjzvw(class_746 var0, class_1309 var1, class_1799 var2) {
      return var2 != null && var2.method_7909() instanceof class_1743 ? bkctflqpmnptkckehdv(var0, var1, var2, true) : Float.NaN;
   }

   private static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2, boolean var3) {
      float var4 = bwhuwxwhsasuqeukpdj.bkctflqpmnptkckehdv(var0, var1, var2);
      if (Float.isFinite(var4)) {
         return var4;
      } else if (var0 != null
         && var1 != null
         && (var3 ? bvvjsfohvxmiundfxqx(var0.method_6047(), true) : bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(var0.method_6047()))
         && bvvjsfohvxmiundfxqx(var2, var3)) {
         bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var5 = bkctflqpmnptkckehdv(var0, class_5134.field_23721);
         bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var6 = bkctflqpmnptkckehdv(var0, class_5134.field_23723);
         if (var5 != null && var6 != null) {
            bjikswzugyxptuioqxe.benumylyzzmtucdkghr var7 = baujssbvnzajnkdgfwt(var0.method_6047());
            if (!((class_1320)class_5134.field_23721.comp_349()).method_6168() && !var5.modifiers.containsKey(class_1792.field_8006)) {
               bjikswzugyxptuioqxe.benumylyzzmtucdkghr var12 = bkctflqpmnptkckehdv(var6, var7.speed, class_1792.field_8001) ? var7 : null;
               if (var12 == null) {
                  for (int var13 = 0; var13 < 9; var13++) {
                     class_1799 var15 = var0.method_31548().method_5438(var13);
                     if (bvvjsfohvxmiundfxqx(var15, var3)) {
                        bjikswzugyxptuioqxe.benumylyzzmtucdkghr var16 = baujssbvnzajnkdgfwt(var15);
                        if (var16.speed.containsKey(class_1792.field_8001) && bkctflqpmnptkckehdv(var6, var16.speed, class_1792.field_8001)) {
                           if (var12 != null && !var12.equals(var16)) {
                              return Float.NaN;
                           }

                           var12 = var16;
                        }
                     }
                  }
               }

               bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var14 = var12 == null ? null : bkctflqpmnptkckehdv(var0, var5, var12);
               return var14 == null ? Float.NaN : bkctflqpmnptkckehdv(var0, var1, var2, var14, var6, var12);
            } else if (bkctflqpmnptkckehdv(var5, var7.damage, class_1792.field_8006) && bkctflqpmnptkckehdv(var6, var7.speed, class_1792.field_8001)) {
               return Float.NaN;
            } else {
               bjikswzugyxptuioqxe.benumylyzzmtucdkghr var8 = null;

               for (int var9 = 0; var9 < 9; var9++) {
                  class_1799 var10 = var0.method_31548().method_5438(var9);
                  if (bvvjsfohvxmiundfxqx(var10, var3)) {
                     bjikswzugyxptuioqxe.benumylyzzmtucdkghr var11 = baujssbvnzajnkdgfwt(var10);
                     if (var11.damage.containsKey(class_1792.field_8006)
                        && var11.speed.containsKey(class_1792.field_8001)
                        && bkctflqpmnptkckehdv(var5, var11.damage, class_1792.field_8006)
                        && bkctflqpmnptkckehdv(var6, var11.speed, class_1792.field_8001)) {
                        if (var8 != null && !var8.equals(var11)) {
                           return Float.NaN;
                        }

                        var8 = var11;
                     }
                  }
               }

               return var8 == null ? Float.NaN : bkctflqpmnptkckehdv(var0, var1, var2, var5, var6, var8);
            }
         } else {
            return Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   private static float bkctflqpmnptkckehdv(
      class_746 var0,
      class_1309 var1,
      class_1799 var2,
      bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var3,
      bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var4,
      bjikswzugyxptuioqxe.benumylyzzmtucdkghr var5
   ) {
      bjikswzugyxptuioqxe.benumylyzzmtucdkghr var6 = baujssbvnzajnkdgfwt(var2);
      double var7 = bkctflqpmnptkckehdv(var3, var5.damage, var6.damage, class_5134.field_23721);
      double var9 = bkctflqpmnptkckehdv(var4, var5.speed, var6.speed, class_5134.field_23723);
      int var11 = ((LivingEntityAccessor)var0).bullet$getAttackStrengthTicker();
      btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv var12 = btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(
         var11, var3.live, var4.live, var7, var9, class_1799.method_7984(var0.method_6047(), var2)
      );
      if (!btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var12, (Float)var2.method_58695(class_9334.field_63635, 0.0F))) {
         return Float.NaN;
      } else {
         float var13 = byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var0, var2, var0.method_73183());
         float var14 = bkctflqpmnptkckehdv(var0, var1, var2, var12.liveBase(), var12.liveCharge(), var13);
         float var15 = bkctflqpmnptkckehdv(var0, var1, var2, var12.settledBase(), var12.settledCharge(), var13);
         return Float.isFinite(var14) && Float.isFinite(var15) ? Math.min(var14, var15) : Float.NaN;
      }
   }

   private static bjikswzugyxptuioqxe.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_746 var0, bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var1, bjikswzugyxptuioqxe.benumylyzzmtucdkghr var2
   ) {
      HashMap var3 = new HashMap(var2.damage);
      boolean[] var4 = new boolean[]{true};

      for (class_1304 var8 : class_1304.values()) {
         if (var8 != class_1304.field_6173) {
            var0.method_6118(var8).method_57354(var8, (var2x, var3x) -> {
               if (var2x.equals(class_5134.field_23721)) {
                  var4[0] &= bkctflqpmnptkckehdv(var3, var3x);
               }
            });
         }
      }

      for (class_1293 var11 : var0.method_6026()) {
         ((class_1291)var11.method_5579().comp_349()).method_55650(var11.method_5578(), (var2x, var3x) -> {
            if (var2x.equals(class_5134.field_23721)) {
               var4[0] &= bkctflqpmnptkckehdv(var3, var3x);
            }
         });
      }

      HashMap var10 = new HashMap(var1.modifiers);

      for (class_1322 var14 : var3.values()) {
         var4[0] &= bkctflqpmnptkckehdv(var10, var14);
      }

      if (!var4[0]) {
         return null;
      } else {
         double var13 = bkctflqpmnptkckehdv(var1.base, var10, class_5134.field_23721);
         return Double.isFinite(var13) ? new bjikswzugyxptuioqxe.bkctflqpmnptkckehdv(var1.base, var13, Map.copyOf(var10)) : null;
      }
   }

   private static boolean bkctflqpmnptkckehdv(Map<class_2960, class_1322> var0, class_1322 var1) {
      class_1322 var2 = (class_1322)var0.putIfAbsent(var1.comp_2447(), var1);
      return var2 == null || var2.comp_2450() == var1.comp_2450() && Double.compare(var2.comp_2449(), var1.comp_2449()) == 0;
   }

   private static bjikswzugyxptuioqxe.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, class_6880<class_1320> var1) {
      class_1324 var2 = var0.method_5996(var1);
      if (var2 == null) {
         return null;
      } else {
         HashMap var3 = new HashMap();

         for (class_1322 var5 : var2.method_6195()) {
            var3.put(var5.comp_2447(), var5);
         }

         double var8 = var2.method_6194();
         double var6 = bkctflqpmnptkckehdv(var2.method_6201(), var3, var1);
         return Double.isFinite(var8) && Double.isFinite(var6) && !(Math.abs(var8 - var6) > Math.max(1.0E-6, Math.abs(var8) * 1.0E-8))
            ? new bjikswzugyxptuioqxe.bkctflqpmnptkckehdv(var2.method_6201(), var8, Map.copyOf(var3))
            : null;
      }
   }

   private static bjikswzugyxptuioqxe.benumylyzzmtucdkghr baujssbvnzajnkdgfwt(class_1799 var0) {
      HashMap var1 = new HashMap();
      HashMap var2 = new HashMap();
      var0.method_57354(class_1304.field_6173, (var2x, var3) -> {
         if (var2x.equals(class_5134.field_23721)) {
            var1.put(var3.comp_2447(), var3);
         }

         if (var2x.equals(class_5134.field_23723)) {
            var2.put(var3.comp_2447(), var3);
         }
      });
      return new bjikswzugyxptuioqxe.benumylyzzmtucdkghr(Map.copyOf(var1), Map.copyOf(var2));
   }

   private static boolean bkctflqpmnptkckehdv(bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var0, Map<class_2960, class_1322> var1, class_2960 var2) {
      if (var0.modifiers.containsKey(var2) != var1.containsKey(var2)) {
         return false;
      } else {
         for (class_1322 var4 : var1.values()) {
            class_1322 var5 = (class_1322)var0.modifiers.get(var4.comp_2447());
            if (var5 == null || var5.comp_2450() != var4.comp_2450() || Double.compare(var5.comp_2449(), var4.comp_2449()) != 0) {
               return false;
            }
         }

         return true;
      }
   }

   private static double bkctflqpmnptkckehdv(
      bjikswzugyxptuioqxe.bkctflqpmnptkckehdv var0, Map<class_2960, class_1322> var1, Map<class_2960, class_1322> var2, class_6880<class_1320> var3
   ) {
      HashMap var4 = new HashMap(var0.modifiers);

      for (class_2960 var6 : var2.keySet()) {
         if (var4.containsKey(var6) && !var1.containsKey(var6)) {
            return Double.NaN;
         }
      }

      for (class_2960 var8 : var1.keySet()) {
         var4.remove(var8);
      }

      var4.putAll(var2);
      return bkctflqpmnptkckehdv(var0.base, var4, var3);
   }

   private static double bkctflqpmnptkckehdv(double var0, Map<class_2960, class_1322> var2, class_6880<class_1320> var3) {
      ArrayList var4 = new ArrayList();

      for (class_1322 var6 : var2.values()) {
         var4.add(new bznjkhxptcwqfojfnmk.benumylyzzmtucdkghr(var6.comp_2449(), bznjkhxptcwqfojfnmk.bfxqezogxjgsojjjzvw.valueOf(var6.comp_2450().name())));
      }

      double var7 = bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(var0, var4);
      return Double.isFinite(var7) ? ((class_1320)var3.comp_349()).method_6165(var7) : Double.NaN;
   }

   private static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2, double var3, float var5, float var6) {
      boolean var7 = var0.field_6017 > 0.0
         && !var0.method_24828()
         && !var0.method_6101()
         && !var0.method_5799()
         && !var0.method_74025()
         && !var0.method_5765()
         && !var0.method_5624();
      float var8 = btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var3, var5, var7, byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, var0.method_73183()), var6);
      if (!Float.isFinite(var8)) {
         return Float.NaN;
      } else {
         float var9 = byqzdheuyjzuyzckwpi.bsxubcxqdnuuobulofm(
            var8,
            byqzdheuyjzuyzckwpi.bhvdvppnlbjgaonttre(var1),
            byqzdheuyjzuyzckwpi.bylqppvrivjcegolaag(var1),
            byqzdheuyjzuyzckwpi.benumylyzzmtucdkghr(var2, var0.method_73183())
         );
         return Float.isFinite(var9) && var9 >= 0.0F ? var9 : Float.NaN;
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(class_1799 var0, boolean var1) {
      return bdibcdiylgblhqvgqrd(var0)
         || var1
            && var0 != null
            && !var0.method_7960()
            && !var0.method_61657()
            && var0.method_58694(class_9334.field_63631) == null
            && var0.method_7909() instanceof class_1743;
   }

   private static boolean bdibcdiylgblhqvgqrd(class_1799 var0) {
      return var0 != null
         && !var0.method_7960()
         && !var0.method_61657()
         && var0.method_58694(class_9334.field_63631) == null
         && (var0.method_31573(class_3489.field_42611) || var0.method_31574(class_1802.field_49814));
   }

   private record benumylyzzmtucdkghr(Map<class_2960, class_1322> damage, Map<class_2960, class_1322> speed) {
   }

   private record bkctflqpmnptkckehdv(double base, double live, Map<class_2960, class_1322> modifiers) {
   }
}
