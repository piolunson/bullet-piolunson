package com.bulletclient.client.util;

import com.bulletclient.client.mixin.LivingEntityAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2960;
import net.minecraft.class_3489;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class bwhuwxwhsasuqeukpdj {
   private bwhuwxwhsasuqeukpdj() {
   }

   public static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2) {
      if (var0 != null && var1 != null && bcbqlqxprgilaoyqcgq(var2)) {
         btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv var3 = bsxubcxqdnuuobulofm(var0, var2);
         if (!btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var3, (Float)var2.method_58695(class_9334.field_63635, 0.0F))) {
            return Float.NaN;
         } else {
            float var4 = byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var0, var2, var0.method_73183());
            float var5 = bkctflqpmnptkckehdv(var0, var1, var2, var3.liveBase(), var3.liveCharge(), var4, var0.field_6017 > 0.0);
            float var6 = bkctflqpmnptkckehdv(var0, var1, var2, var3.settledBase(), var3.settledCharge(), var4, var0.field_6017 > 0.0);
            return Float.isFinite(var5) && Float.isFinite(var6) ? Math.min(var5, var6) : Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   public static float bfxqezogxjgsojjjzvw(class_746 var0, class_1309 var1) {
      if (var0 != null && var1 != null) {
         float var2 = Float.NaN;

         for (int var3 = 0; var3 < 9; var3++) {
            float var4 = bkctflqpmnptkckehdv(var0, var1, var0.method_31548().method_5438(var3));
            if (Float.isFinite(var4) && (!Float.isFinite(var2) || var4 > var2)) {
               var2 = var4;
            }
         }

         return var2;
      } else {
         return Float.NaN;
      }
   }

   public static boolean benumylyzzmtucdkghr(class_746 var0, class_1309 var1, class_1799 var2) {
      if (var0 != null
         && var1 != null
         && bcbqlqxprgilaoyqcgq(var2)
         && var2.method_31574(class_1802.field_49814)
         && btgijiflcyrzuvtlifg.benumylyzzmtucdkghr(var0.method_24828(), var0.method_6128(), var0.field_6017)) {
         btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv var3 = bsxubcxqdnuuobulofm(var0, var2);
         if (btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var3, (Float)var2.method_58695(class_9334.field_63635, 0.0F))
            && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var2).method_76735(var0, var1.method_5829(), 0.0)
            && var0.method_6057(var1)) {
            double var4 = bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(
               var0.field_6017, false, byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, class_1893.field_50157, var0.method_73183())
            );
            float var6 = bkctflqpmnptkckehdv(var0, var1, var2, var3.liveBase(), 0.0F, var4, true);
            float var7 = bkctflqpmnptkckehdv(var0, var1, var2, var3.settledBase(), 0.0F, var4, true);
            if (Float.isFinite(var6) && Float.isFinite(var7)) {
               float var8 = 0.0F;

               for (int var9 = 0; var9 < 9; var9++) {
                  class_1799 var10 = var0.method_31548().method_5438(var9);
                  if (bcbqlqxprgilaoyqcgq(var10) && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var10).method_76735(var0, var1.method_5829(), 0.0)) {
                     btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv var11 = bsxubcxqdnuuobulofm(var0, var10);
                     if (var11 == null) {
                        return false;
                     }

                     if (btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var11, (Float)var10.method_58695(class_9334.field_63635, 0.0F))) {
                        float var12 = bkctflqpmnptkckehdv(var0, var1, var10, var11.liveBase(), var11.liveCharge(), 0.0, true);
                        float var13 = bkctflqpmnptkckehdv(var0, var1, var10, var11.settledBase(), var11.settledCharge(), 0.0, true);
                        if (!Float.isFinite(var12) || !Float.isFinite(var13)) {
                           return false;
                        }

                        float var14 = Math.max(var12, var13);
                        if (var14 > var8) {
                           var8 = var14;
                        }
                     }
                  }
               }

               return bznjkhxptcwqfojfnmk.bxqegnymqbwnrqvpjqo(Math.min(var6, var7), var8);
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2, double var3, int var5) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, false);
   }

   public static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2, double var3, int var5, boolean var6) {
      if (var0 != null && var1 != null && bcbqlqxprgilaoyqcgq(var2) && var2.method_31574(class_1802.field_49814) && var5 >= 0) {
         int var7 = ((LivingEntityAccessor)var0).bullet$getAttackStrengthTicker();
         if (var7 < 0) {
            return Float.NaN;
         } else {
            double var8 = var0.method_45325(class_5134.field_23721);
            double var10 = var0.method_45325(class_5134.field_23723);
            double var12 = bkctflqpmnptkckehdv(var0, var2, class_5134.field_23721);
            double var14 = bkctflqpmnptkckehdv(var0, var2, class_5134.field_23723);
            btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv var16 = btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(
               var7, var8, var10, var12, var14, class_1799.method_7984(var0.method_6047(), var2), var5, var6
            );
            if (!btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var16, (Float)var2.method_58695(class_9334.field_63635, 0.0F))) {
               return Float.NaN;
            } else {
               double var17 = bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(
                  var3, false, byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, class_1893.field_50157, var0.method_73183())
               );
               if (!Double.isFinite(var17)) {
                  return Float.NaN;
               } else {
                  float var19 = bkctflqpmnptkckehdv(var0, var1, var2, var16.liveBase(), var16.liveCharge(), var17, var3 > 0.0);
                  float var20 = bkctflqpmnptkckehdv(var0, var1, var2, var16.settledBase(), var16.settledCharge(), var17, var3 > 0.0);
                  return Float.isFinite(var19) && Float.isFinite(var20) ? Math.min(var19, var20) : Float.NaN;
               }
            }
         }
      } else {
         return Float.NaN;
      }
   }

   private static float bkctflqpmnptkckehdv(class_746 var0, class_1309 var1, class_1799 var2, double var3, float var5, double var6, boolean var8) {
      if (Float.isFinite((float)var3) && Float.isFinite(var5) && Float.isFinite((float)var6)) {
         boolean var9 = var8
            && !var0.method_24828()
            && !var0.method_6101()
            && !var0.method_5799()
            && !var0.method_74025()
            && !var0.method_5765()
            && !var0.method_5624();
         float var10 = btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(var3, var5, var9, byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, var0.method_73183()), var6);
         if (!Float.isFinite(var10)) {
            return Float.NaN;
         } else {
            float var11 = byqzdheuyjzuyzckwpi.bsxubcxqdnuuobulofm(
               var10,
               byqzdheuyjzuyzckwpi.bhvdvppnlbjgaonttre(var1),
               byqzdheuyjzuyzckwpi.bylqppvrivjcegolaag(var1),
               byqzdheuyjzuyzckwpi.benumylyzzmtucdkghr(var2, var0.method_73183())
            );
            return Float.isFinite(var11) && var11 >= 0.0F ? var11 : Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   public static float bvvjsfohvxmiundfxqx(class_746 var0, class_1799 var1) {
      if (var0 != null && var1 != null && !var1.method_7960()) {
         double var2 = bkctflqpmnptkckehdv(var0, var1, class_5134.field_23723);
         if (Double.isFinite(var2) && !(var2 <= 0.0)) {
            float var4 = (float)(1.0 / var2 * 20.0);
            return Float.isFinite(var4) && var4 > 0.0F ? var4 : Float.NaN;
         } else {
            return Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   private static btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv bsxubcxqdnuuobulofm(class_746 var0, class_1799 var1) {
      int var2 = ((LivingEntityAccessor)var0).bullet$getAttackStrengthTicker();
      return btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(
         var2,
         var0.method_45325(class_5134.field_23721),
         var0.method_45325(class_5134.field_23723),
         bkctflqpmnptkckehdv(var0, var1, class_5134.field_23721),
         bkctflqpmnptkckehdv(var0, var1, class_5134.field_23723),
         class_1799.method_7984(var0.method_6047(), var1)
      );
   }

   private static double bkctflqpmnptkckehdv(class_746 var0, class_1799 var1, class_6880<class_1320> var2) {
      class_1324 var3 = var0.method_5996(var2);
      if (var3 == null) {
         return Double.NaN;
      } else {
         HashMap var4 = new HashMap();

         for (class_1322 var6 : var3.method_6195()) {
            var4.put(var6.comp_2447(), var6);
         }

         Map var14 = bkctflqpmnptkckehdv(var0.method_6047(), var2);
         Map var15 = bkctflqpmnptkckehdv(var1, var2);

         for (class_1322 var8 : var14.values()) {
            class_1322 var9 = (class_1322)var4.get(var8.comp_2447());
            if (var9 == null || var9.comp_2450() != var8.comp_2450() || Double.compare(var9.comp_2449(), var8.comp_2449()) != 0) {
               return Double.NaN;
            }
         }

         class_2960 var16 = var2.equals(class_5134.field_23721) ? class_1792.field_8006 : class_1792.field_8001;
         if (var4.containsKey(var16) && !var14.containsKey(var16)) {
            return Double.NaN;
         } else {
            for (class_2960 var19 : var15.keySet()) {
               if (var4.containsKey(var19) && !var14.containsKey(var19)) {
                  return Double.NaN;
               }
            }

            double var18 = var3.method_6194();
            double var10 = bkctflqpmnptkckehdv(var3.method_6201(), var4, var2);
            if (Double.isFinite(var18) && Double.isFinite(var10) && !(Math.abs(var18 - var10) > Math.max(1.0E-6, Math.abs(var18) * 1.0E-8))) {
               for (class_2960 var13 : var14.keySet()) {
                  var4.remove(var13);
               }

               var4.putAll(var15);
               return bkctflqpmnptkckehdv(var3.method_6201(), var4, var2);
            } else {
               return Double.NaN;
            }
         }
      }
   }

   private static Map<class_2960, class_1322> bkctflqpmnptkckehdv(class_1799 var0, class_6880<class_1320> var1) {
      HashMap var2 = new HashMap();
      var0.method_57354(class_1304.field_6173, (var2x, var3) -> {
         if (var2x.equals(var1)) {
            var2.put(var3.comp_2447(), var3);
         }
      });
      return var2;
   }

   private static double bkctflqpmnptkckehdv(double var0, Map<class_2960, class_1322> var2, class_6880<class_1320> var3) {
      ArrayList var4 = new ArrayList();

      for (class_1322 var6 : var2.values()) {
         var4.add(new bznjkhxptcwqfojfnmk.benumylyzzmtucdkghr(var6.comp_2449(), bznjkhxptcwqfojfnmk.bfxqezogxjgsojjjzvw.valueOf(var6.comp_2450().name())));
      }

      double var7 = bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(var0, var4);
      return Double.isFinite(var7) ? ((class_1320)var3.comp_349()).method_6165(var7) : Double.NaN;
   }

   private static boolean bcbqlqxprgilaoyqcgq(class_1799 var0) {
      return var0 != null
         && !var0.method_7960()
         && !var0.method_61657()
         && var0.method_58694(class_9334.field_63631) == null
         && (var0.method_31573(class_3489.field_42611) || var0.method_7909() instanceof class_1743 || var0.method_31574(class_1802.field_49814));
   }
}
