package com.bulletclient.client.util;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.IntFunction;
import net.minecraft.class_11759;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_395;
import net.minecraft.class_5223;
import net.minecraft.class_5481;
import org.joml.Matrix3x2fStack;

public final class bplqzitsvjxtbyiqjgk {
   private static final Map<class_327, bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv> briugktcadjcpezabvs = new IdentityHashMap();
   private static int bigkistdjlkeynualyc;
   public static final int baglrnilrtpdoeutqpk = 4;
   public static final int bqyictygklsphpfawlz = 128;

   private bplqzitsvjxtbyiqjgk() {
   }

   public static void bkctflqpmnptkckehdv(class_327 var0, float var1, class_395 var2, IntFunction<class_327> var3) {
      briugktcadjcpezabvs.put(var0, new bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv(var1, var2, var3));
   }

   public static void bobwzwehhhdsnmvhjhg(Runnable var0) {
      bigkistdjlkeynualyc++;

      try {
         var0.run();
      } finally {
         bigkistdjlkeynualyc--;
      }
   }

   public static boolean beuqaqueupjtqyqplpu() {
      return bigkistdjlkeynualyc > 0;
   }

   public static boolean bkctflqpmnptkckehdv(class_332 var0, class_327 var1, String var2, float var3, float var4, int var5, boolean var6) {
      return bkctflqpmnptkckehdv(
         var0, var1, (class_5481)(var1x -> var2 == null || class_5223.method_27479(var2, class_2583.field_24360, var1x)), var3, var4, var5, var6
      );
   }

   public static boolean bkctflqpmnptkckehdv(class_332 var0, class_327 var1, class_5481 var2, float var3, float var4, int var5, boolean var6) {
      bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv var7 = (bplqzitsvjxtbyiqjgk.bkctflqpmnptkckehdv)briugktcadjcpezabvs.get(var1);
      if (var7 == null) {
         return false;
      } else if (var2 == null) {
         return true;
      } else {
         Matrix3x2fStack var8 = var0.method_51448();
         if (!(Math.abs(var8.m01()) > 1.0E-4F) && !(Math.abs(var8.m10()) > 1.0E-4F)) {
            double var9 = class_310.method_1551().method_22683().method_4495();
            double var11 = var8.m00() * var9;
            double var13 = var8.m11() * var9;
            if (var9 > 0.0 && var11 > 0.0 && var13 > 0.0 && Double.isFinite(var11) && Double.isFinite(var13)) {
               int var15 = (int)Math.round(var7.size() * var13);
               if (var15 >= 4 && var15 <= 128) {
                  class_327 var16 = (class_327)var7.pixelFont().apply(var15);
                  if (var16 == null) {
                     return false;
                  } else {
                     double var17 = var8.m20() * var9;
                     double var19 = var8.m21() * var9;
                     int var21 = (int)Math.round(var19 + (var4 + 7.0F) * var13 - 7.0);
                     double[] var22 = new double[]{0.0};
                     var8.pushMatrix();

                     try {
                        var8.identity().scale((float)(1.0 / var9));
                        var2.accept(
                           (var13x, var14, var15x) -> {
                              int var16x = (int)Math.round(var17 + (var3 + var22[0]) * var11);
                              var0.method_51430(var16, class_5481.method_30741(var15x, var14), var16x, var21, var5, var6);
                              class_11759 var17x = var7.metrics().method_2040(var15x);
                              var22[0] += var17x == null
                                 ? var1.method_27527().method_30875(class_5481.method_30741(var15x, var14))
                                 : var17x.method_73331().method_16798(var14.method_10984());
                              return true;
                           }
                        );
                     } finally {
                        var8.popMatrix();
                     }

                     return true;
                  }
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
   }

   private record bkctflqpmnptkckehdv(float size, class_395 metrics, IntFunction<class_327> pixelFont) {
   }
}
