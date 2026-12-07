package com.bulletclient.client.util.sky;

import java.util.Arrays;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

public final class bssjifcbliuubueddkh {
   private static volatile bssjifcbliuubueddkh.bkctflqpmnptkckehdv bkqeitcpurcymsmdgyd;
   private static volatile boolean bcbsfrkqqkgzoggynmr = true;
   private static boolean brctxtwyujfbhebjujk;
   private static class_638 bordkimjvwjqrnptery;
   private static long byslsgfxsbgmbkpulxa;

   private bssjifcbliuubueddkh() {
   }

   public static int benumylyzzmtucdkghr(class_2338 var0, int var1) {
      bssjifcbliuubueddkh.bkctflqpmnptkckehdv var2 = bcbsfrkqqkgzoggynmr ? bkqeitcpurcymsmdgyd : null;
      if (var2 == null) {
         return var1;
      } else {
         int var3 = Math.max(var1 >>> 4 & 15, var2.at(var0.method_10263(), var0.method_10264(), var0.method_10260()));
         return var1 & -241 | var3 << 4;
      }
   }

   public static int bfxqezogxjgsojjjzvw(class_2338 var0, int var1) {
      bssjifcbliuubueddkh.bkctflqpmnptkckehdv var2 = bcbsfrkqqkgzoggynmr ? bkqeitcpurcymsmdgyd : null;
      return var2 == null ? var1 : Math.max(var1, var2.at(var0.method_10263(), var0.method_10264(), var0.method_10260()));
   }

   public static void bkctflqpmnptkckehdv(class_638 var0, class_2338 var1, float var2, int var3) {
      if (class_310.method_1551().method_18854()) {
         if (bordkimjvwjqrnptery != var0) {
            bkqeitcpurcymsmdgyd = null;
            bordkimjvwjqrnptery = var0;
         }

         bssjifcbliuubueddkh.bkctflqpmnptkckehdv var4 = bkqeitcpurcymsmdgyd;
         var2 = Math.clamp(var2, 4.0F, 12.0F);
         var3 = Math.clamp(var3, 0, 15);
         if (var3 == 0) {
            bupjcdexpmkvgzzrtxp();
         } else {
            boolean var5 = var4 != null
               && var4.x == var1.method_10263()
               && var4.y == var1.method_10264()
               && var4.z == var1.method_10260()
               && var4.radius == var2
               && var4.level == var3;
            long var6 = System.nanoTime();
            if (!var5 || var6 - byslsgfxsbgmbkpulxa >= 500000000L) {
               byslsgfxsbgmbkpulxa = var6;
               int var8 = (int)Math.ceil(var2);
               int var9 = 2 * var8 + 1;
               byte[] var10 = new byte[var9 * var9 * var9];
               byte[] var11 = new byte[var10.length];
               int[] var12 = new int[var10.length];
               int var13 = 0;
               int var14 = 0;
               int var15 = (var8 * var9 + var8) * var9 + var8;
               var10[var15] = (byte)var3;
               var12[var14++] = var15;
               class_2339 var16 = new class_2339();

               while (var13 < var14) {
                  int var17 = var12[var13++];
                  int var18 = var17 % var9 - var8;
                  int var19 = var17 / var9 % var9 - var8;
                  int var20 = var17 / (var9 * var9) - var8;

                  for (int var21 = 0; var21 < 6; var21++) {
                     int var22 = var18 + (var21 == 0 ? 1 : (var21 == 1 ? -1 : 0));
                     int var23 = var20 + (var21 == 2 ? 1 : (var21 == 3 ? -1 : 0));
                     int var24 = var19 + (var21 == 4 ? 1 : (var21 == 5 ? -1 : 0));
                     if (Math.abs(var22) <= var8 && Math.abs(var23) <= var8 && Math.abs(var24) <= var8) {
                        int var25 = ((var23 + var8) * var9 + var24 + var8) * var9 + var22 + var8;
                        if (var10[var25] == 0) {
                           int var26 = (var11[var17] & 255) + 1;
                           int var27 = Math.round(var3 * Math.max(0.0F, var2 + 1.0F - var26) / (var2 + 1.0F));
                           if (var27 > 0) {
                              var10[var25] = (byte)var27;
                              var11[var25] = (byte)var26;
                              var16.method_10103(var1.method_10263() + var22, var1.method_10264() + var23, var1.method_10260() + var24);
                              if (!var0.method_8320(var16).method_26216()) {
                                 var12[var14++] = var25;
                              }
                           }
                        }
                     }
                  }
               }

               bssjifcbliuubueddkh.bkctflqpmnptkckehdv var31 = new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(
                  var1.method_10263(), var1.method_10264(), var1.method_10260(), var8, var9, var2, var3, var10
               );
               if (!var5 || !Arrays.equals(var4.values, var10)) {
                  bkqeitcpurcymsmdgyd = var31;
                  if (bcbsfrkqqkgzoggynmr) {
                     brctxtwyujfbhebjujk = true;
                     bkctflqpmnptkckehdv(var4);
                     bkctflqpmnptkckehdv(var31);
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bssjifcbliuubueddkh.bkctflqpmnptkckehdv var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 != null && bordkimjvwjqrnptery == var1.field_1687 && var1.field_1769 != null) {
         int var2 = (int)Math.ceil(var0.radius + 1.0F);

         for (int var3 = class_4076.method_18675(var0.x - var2); var3 <= class_4076.method_18675(var0.x + var2); var3++) {
            for (int var4 = class_4076.method_18675(var0.y - var2); var4 <= class_4076.method_18675(var0.y + var2); var4++) {
               for (int var5 = class_4076.method_18675(var0.z - var2); var5 <= class_4076.method_18675(var0.z + var2); var5++) {
                  double var6 = Math.max(0, Math.max(var3 * 16 - var0.x, var0.x - (var3 * 16 + 15)));
                  double var8 = Math.max(0, Math.max(var4 * 16 - var0.y, var0.y - (var4 * 16 + 15)));
                  double var10 = Math.max(0, Math.max(var5 * 16 - var0.z, var0.z - (var5 * 16 + 15)));
                  if (var6 * var6 + var8 * var8 + var10 * var10 <= var2 * var2) {
                     var1.field_1769.method_8571(var3, var4, var5);
                  }
               }
            }
         }
      }
   }

   static bssjifcbliuubueddkh.bkctflqpmnptkckehdv bkhqqweieypocfevtjh() {
      return bcbsfrkqqkgzoggynmr ? null : bkqeitcpurcymsmdgyd;
   }

   static void becwcijvkntprarvpxs(boolean var0) {
      if (bcbsfrkqqkgzoggynmr != var0) {
         bcbsfrkqqkgzoggynmr = var0;
         if (var0 && bkqeitcpurcymsmdgyd != null) {
            brctxtwyujfbhebjujk = true;
            bkctflqpmnptkckehdv(bkqeitcpurcymsmdgyd);
         } else if (brctxtwyujfbhebjujk) {
            brctxtwyujfbhebjujk = false;
            class_310 var1 = class_310.method_1551();
            if (var1.field_1687 != null) {
               var1.field_1769.method_3279();
            }
         }
      }
   }

   public static void bupjcdexpmkvgzzrtxp() {
      if (class_310.method_1551().method_18854()) {
         bssjifcbliuubueddkh.bkctflqpmnptkckehdv var0 = bkqeitcpurcymsmdgyd;
         bkqeitcpurcymsmdgyd = null;
         if (bcbsfrkqqkgzoggynmr) {
            bkctflqpmnptkckehdv(var0);
         }

         bordkimjvwjqrnptery = null;
         byslsgfxsbgmbkpulxa = 0L;
      }
   }

   record bkctflqpmnptkckehdv(int x, int y, int z, int half, int side, float radius, int level, byte[] values) {
      int at(int var1, int var2, int var3) {
         int var4 = var1 - this.x + this.half;
         int var5 = var2 - this.y + this.half;
         int var6 = var3 - this.z + this.half;
         return var4 >= 0 && var5 >= 0 && var6 >= 0 && var4 < this.side && var5 < this.side && var6 < this.side
            ? this.values[(var5 * this.side + var6) * this.side + var4] & 0xFF
            : 0;
      }
   }
}
