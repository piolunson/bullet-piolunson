package com.bulletclient.client.util;

import net.minecraft.class_1267;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_7924;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_6880.class_6883;

public final class bkmmzepuxmyrrxkhvvj {
   public static final double bnzebebhohzgruomcgy = 12.0;
   private static final class_1304[] bkebfnpjzhgovrtlvmz = new class_1304[]{
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166
   };
   private static long bnpzboarxcpcwzhezrn;

   private bkmmzepuxmyrrxkhvvj() {
   }

   public static long blbinuqvaytvolzbxpa() {
      return bnpzboarxcpcwzhezrn;
   }

   public static double bkctflqpmnptkckehdv(class_1937 var0, class_1309 var1, class_243 var2) {
      if (var1 != null && var0 != null) {
         double var3 = bkctflqpmnptkckehdv(var0, var2, var1);
         return var3 <= 0.0 ? 0.0 : bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var0, var1, bkctflqpmnptkckehdv(var1, var2, var3)));
      } else {
         return 0.0;
      }
   }

   public static double benumylyzzmtucdkghr(class_1937 var0, class_1309 var1, class_243 var2) {
      return var1 != null && var0 != null ? bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var0, var1, bkctflqpmnptkckehdv(var1, var2, 1.0))) : 0.0;
   }

   public static double bkctflqpmnptkckehdv(class_1937 var0, class_1309 var1, class_243 var2, double var3) {
      if (var1 != null && var0 != null) {
         double var5 = var3 * 2.0;
         if (!Double.isFinite(var3) || !Double.isFinite(var5)) {
            return Double.NaN;
         } else {
            return var3 <= 0.0 ? 0.0 : bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var0, var1, bkctflqpmnptkckehdv(var1, var2, 1.0, var5)));
         }
      } else {
         return 0.0;
      }
   }

   public static double bkctflqpmnptkckehdv(class_1309 var0, class_243 var1, double var2) {
      return Math.floor(bkctflqpmnptkckehdv(var0, var1, var2, 12.0));
   }

   public static double bkctflqpmnptkckehdv(class_1309 var0, class_243 var1, double var2, double var4) {
      double var6 = Math.sqrt(var0.method_5707(var1));
      if (!(var4 <= 0.0) && !(var6 > var4)) {
         double var8 = (1.0 - var6 / var4) * var2;
         return (var8 * var8 + var8) / 2.0 * 7.0 * var4 + 1.0;
      } else {
         return 0.0;
      }
   }

   public static double benumylyzzmtucdkghr(class_1937 var0, class_1309 var1, class_243 var2, double var3) {
      if (var1 != null && var0 != null && !(var3 <= 0.0)) {
         double var5 = var3 * 2.0;
         if (var1.method_5707(var2) > var5 * var5) {
            return 0.0;
         } else {
            double var7 = bkctflqpmnptkckehdv(var0, var2, var1);
            return var7 <= 0.0 ? 0.0 : bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var0, var1, bkctflqpmnptkckehdv(var1, var2, var7, var5)));
         }
      } else {
         return 0.0;
      }
   }

   public static double bkctflqpmnptkckehdv(class_1937 var0, class_1309 var1, class_243 var2, double var3, class_2338 var5) {
      if (var1 != null && var0 != null && var2 != null && var5 != null && Double.isFinite(var3) && !(var3 <= 0.0) && var5.equals(class_2338.method_49638(var2))
         )
       {
         double var6 = var3 * 2.0;
         double var8 = var1.method_5707(var2);
         if (!Double.isFinite(var8) || var8 < 0.0) {
            return Double.NaN;
         } else if (var8 > var6 * var6) {
            return 0.0;
         } else {
            double var10 = bkctflqpmnptkckehdv(var0, var2, var1, var5);
            if (!Double.isFinite(var10)) {
               return Double.NaN;
            } else {
               return var10 <= 0.0 ? 0.0 : bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var0, var1, bkctflqpmnptkckehdv(var1, var2, var10, var6)));
            }
         }
      } else {
         return Double.NaN;
      }
   }

   public static double bkctflqpmnptkckehdv(class_1937 var0, class_1309 var1, double var2) {
      return var1 instanceof class_1657 && !(var2 <= 0.0) ? bkctflqpmnptkckehdv(var0.method_8407(), var2) : var2;
   }

   public static double bkctflqpmnptkckehdv(class_1267 var0, double var1) {
      if (var0 == class_1267.field_5801) {
         return 0.0;
      } else if (var0 == class_1267.field_5805) {
         return Math.min(var1 / 2.0 + 1.0, var1);
      } else {
         return var0 == class_1267.field_5807 ? var1 * 1.5 : var1;
      }
   }

   public static double bkctflqpmnptkckehdv(class_1309 var0, double var1) {
      if (var1 <= 0.0) {
         return 0.0;
      } else {
         double var3 = var1 * (1.0 - benumylyzzmtucdkghr(var0, var1));
         double var5 = var3 * (1.0 - bzmjafghqhyoewxwcdt(var0));
         double var7 = var5 * (1.0 - bszckwcugsbsuzhekpq(var0));
         return Math.max(0.0, var7);
      }
   }

   public static double bzmjafghqhyoewxwcdt(class_1309 var0) {
      class_1293 var1 = var0.method_6112(class_1294.field_5907);
      return var1 == null ? 0.0 : bmqmfqogakvudmvtccj(var1.method_5578());
   }

   public static double bmqmfqogakvudmvtccj(int var0) {
      return var0 < 0 ? 0.0 : Math.min(1.0, (var0 + 1) * 0.2);
   }

   public static double bkctflqpmnptkckehdv(class_1937 var0, class_243 var1, class_1309 var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, null);
   }

   public static double bkctflqpmnptkckehdv(class_1937 var0, class_243 var1, class_1309 var2, class_2338 var3) {
      if (var0 != null && var2 != null) {
         if (var3 == null
            || var1 != null
               && Double.isFinite(var1.field_1352)
               && Double.isFinite(var1.field_1351)
               && Double.isFinite(var1.field_1350)
               && var3.equals(class_2338.method_49638(var1))) {
            bnpzboarxcpcwzhezrn++;
            class_238 var4 = var2.method_5829();
            if (var3 == null
               || Double.isFinite(var4.field_1323)
                  && Double.isFinite(var4.field_1322)
                  && Double.isFinite(var4.field_1321)
                  && Double.isFinite(var4.field_1320)
                  && Double.isFinite(var4.field_1325)
                  && Double.isFinite(var4.field_1324)
                  && !(var4.field_1320 < var4.field_1323)
                  && !(var4.field_1325 < var4.field_1322)
                  && !(var4.field_1324 < var4.field_1321)) {
               double var5 = 1.0 / ((var4.field_1320 - var4.field_1323) * 2.0 + 1.0);
               double var7 = 1.0 / ((var4.field_1325 - var4.field_1322) * 2.0 + 1.0);
               double var9 = 1.0 / ((var4.field_1324 - var4.field_1321) * 2.0 + 1.0);
               if (!(var5 <= 0.0) && !(var7 <= 0.0) && !(var9 <= 0.0)) {
                  double var11 = (1.0 - Math.floor(1.0 / var5) * var5) / 2.0;
                  double var13 = (1.0 - Math.floor(1.0 / var9) * var9) / 2.0;
                  int var15 = 0;
                  int var16 = 0;

                  for (double var17 = 0.0; var17 <= 1.0; var17 += var5) {
                     for (double var19 = 0.0; var19 <= 1.0; var19 += var7) {
                        for (double var21 = 0.0; var21 <= 1.0; var21 += var9) {
                           class_243 var23 = new class_243(
                              class_3532.method_16436(var17, var4.field_1323, var4.field_1320) + var11,
                              class_3532.method_16436(var19, var4.field_1322, var4.field_1325),
                              class_3532.method_16436(var21, var4.field_1321, var4.field_1324) + var13
                           );
                           class_3965 var24 = var0.method_17742(new class_3959(var23, var1, class_3960.field_17558, class_242.field_1348, var2));
                           if (var24.method_17783() == class_240.field_1333
                              || var3 != null && var24 instanceof class_3965 var25 && var3.equals(var25.method_17777())) {
                              var15++;
                           }

                           var16++;
                        }
                     }
                  }

                  return var16 == 0 ? 0.0 : (double)var15 / var16;
               } else {
                  return var3 == null ? 0.0 : Double.NaN;
               }
            } else {
               return Double.NaN;
            }
         } else {
            return Double.NaN;
         }
      } else {
         return var3 == null ? 0.0 : Double.NaN;
      }
   }

   public static double benumylyzzmtucdkghr(class_1309 var0, double var1) {
      double var3 = var0.method_6096();
      if (var3 <= 0.0) {
         return 0.0;
      } else {
         class_1324 var5 = var0.method_5996(class_5134.field_23725);
         double var6 = var5 == null ? 0.0 : var5.method_6194();
         double var8 = 2.0 + var6 / 4.0;
         double var10 = class_3532.method_15350(var3 - var1 / var8, var3 * 0.2, 20.0);
         return var10 / 25.0;
      }
   }

   public static double bszckwcugsbsuzhekpq(class_1309 var0) {
      try {
         class_2378 var1 = var0.method_73183().method_30349().method_30530(class_7924.field_41265);
         class_6883 var2 = var1.method_46747(class_1893.field_9111);
         class_6883 var3 = var1.method_46747(class_1893.field_9107);
         int var4 = 0;

         for (class_1304 var8 : bkebfnpjzhgovrtlvmz) {
            class_1799 var9 = var0.method_6118(var8);
            if (!var9.method_7960()) {
               var4 += class_1890.method_8225(var2, var9);
               var4 += class_1890.method_8225(var3, var9) * 2;
            }
         }

         var4 = Math.min(var4, 20);
         return var4 * 0.04;
      } catch (Throwable var10) {
         return 0.0;
      }
   }
}
