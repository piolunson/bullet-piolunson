package com.bulletclient.client.util;

public final class bwssdshpmgxymetfwqn {
   private static final double brnggswfxbhemcpavvy = Math.PI * 2;
   private static final bwssdshpmgxymetfwqn.benumylyzzmtucdkghr[] bcjlzjwimbnywqtalve = new bwssdshpmgxymetfwqn.benumylyzzmtucdkghr[0];

   public static double bdzzsdelnrxpmwxmmmu(int var0) {
      return var0 == 0 ? 0.4 : 0.65;
   }

   public static double biqfthtworrceqtofua(int var0) {
      return var0 == 0 ? 1.0 : 1.28;
   }

   private bwssdshpmgxymetfwqn() {
   }

   public static bwssdshpmgxymetfwqn.benumylyzzmtucdkghr[] bkctflqpmnptkckehdv(bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var0, int var1, int var2, double var3) {
      if (var0 != null && var1 >= 32 && var2 >= 32 && var0.width() > 0 && var0.height() > 0) {
         if (!Double.isFinite(var3)) {
            var3 = 0.0;
         }

         var3 -= Math.floor(var3);
         double var5 = Math.min(var0.width(), var0.height());
         double var7 = Math.max(72.0, Math.min(216.0, Math.min(Math.min(var1, var2) * 0.35, var5 * 1.6 + 36.0)));
         double var9 = Math.min(var5 * 0.5, 6.0);
         double var11 = 2.0 * ((double)var0.width() + var0.height() - 4.0 * var9) + (Math.PI * 2) * var9;
         int var13 = var5 < 224.0 ? 24 : 32;
         int var14 = (int)Math.max(6.0, Math.min(var13, Math.ceil(var11 / (var7 * 0.34))));
         bwssdshpmgxymetfwqn.benumylyzzmtucdkghr[] var15 = new bwssdshpmgxymetfwqn.benumylyzzmtucdkghr[var14 * 2];
         int var16 = Math.max(6, var14 * 7 / 8);
         int var17 = 0;

         for (int var18 = 0; var18 < 2; var18++) {
            int var19 = var18 == 0 ? var16 : var15.length - var16;

            for (int var20 = 0; var20 < var19; var20++) {
               double var21 = var20 * 2.399963229728653 + var18 * 1.71 + var0.x() * 0.013 + var0.y() * 0.019;
               double var23 = (Math.PI * 2) * var3;
               double var25 = var23 * (var18 == 0 ? 1 : 2 + var20 % 4) + var21;
               double var27 = 0.5 + 0.5 * Math.sin(var25 + 2.0);
               double var29 = var18 == 0
                  ? Math.sin(var23 + var21) * 0.06 + Math.sin(var23 * 2.0 + var21) * 0.03
                  : -Math.sin(var23 + var21) * 0.07 - Math.sin(var23 * 2.0 + var21 * 1.7) * 0.025 + 0.035 * Math.sin(var25 + var21 * 0.37);
               double var31 = var18 == 0
                  ? 2.0 + 1.5 * Math.sin(var25 * 2.0) + 0.5 * Math.cos(var25 * 3.0 + var21)
                  : -2.0 + Math.sin(var25 + 2.0) + 0.9 * Math.sin(var23 * 3.0 + var21 * 1.31);
               double var33 = var18 == 0
                  ? 1.09 + 0.07 * Math.sin(var25) + 0.04 * Math.sin(var25 * 2.0 + 1.1)
                  : 0.8 + 0.16 * var27 + 0.04 * Math.sin(var25 * 2.0 + var21);
               double var35 = Math.max(32.0, Math.min(88.0, var5 * 0.7 + 24.0));
               double var37 = var18 == 0 ? Math.max(68.0, Math.min(224.0, var7 * var33)) : Math.max(28.0, Math.min(88.0, var35 * var33));
               double var39 = var18 == 0
                  ? 0.035 * Math.sin(var21) + 0.03 * Math.sin(var25)
                  : var21 + 0.28 * Math.sin(var25) + 0.1 * Math.sin(var25 * 2.0 + var21);
               double var41 = var18 == 0 ? 1.0 : 1.0 + 0.08 * Math.sin(var23 * (1 + var20 % 3) + var21 * 0.77);
               float var43 = (float)(var18 == 0 ? 0.36 + 0.08 * Math.sin(var25 * 2.0 + var21) : 0.35 + 0.65 * var27 * var27);
               double var44 = (var20 + var18 * 0.5 + var29) / var19;
               var15[var17++] = bkctflqpmnptkckehdv(var0, var9, var31, var44, var37, var39, var43, var18, var41);
            }
         }

         return var15;
      } else {
         return bcjlzjwimbnywqtalve;
      }
   }

   public static double bkctflqpmnptkckehdv(double var0, long var2, boolean var4, double var5) {
      if (!Double.isFinite(var0)) {
         var0 = 0.0;
      }

      var0 -= Math.floor(var0);
      if (var4 && var2 > 0L) {
         if (!Double.isFinite(var5) || var5 <= 0.0) {
            var5 = 1.0;
         }

         double var7 = var0 + Math.min(var2, 250000000L) / 1.0E10 * var5;
         return var7 - Math.floor(var7);
      } else {
         return var0;
      }
   }

   private static bwssdshpmgxymetfwqn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, double var7, double var9, float var11, int var12, double var13
   ) {
      var3 = Math.max(-var1 * 0.75, var3);
      double var15 = var0.x() - var3;
      double var17 = var0.y() - var3;
      double var19 = (double)var0.x() + var0.width() + var3;
      double var21 = (double)var0.y() + var0.height() + var3;
      double var23 = var1 + var3;
      double var25 = var0.width() - var1 * 2.0;
      double var27 = var0.height() - var1 * 2.0;
      double var29 = (Math.PI / 2) * var23;
      double var31 = (var5 - Math.floor(var5)) * (2.0 * (var25 + var27) + 4.0 * var29);
      if (var31 < var25) {
         return bkctflqpmnptkckehdv(var0, var15 + var23 + var31, var17, var7, var9, var11, var12, var13);
      } else {
         double var33;
         double var35;
         double var37;
         if ((var31 = var31 - var25) < var29) {
            var33 = var19 - var23;
            var35 = var17 + var23;
            var37 = (-Math.PI / 2) + var31 / var23;
         } else {
            if ((var31 = var31 - var29) < var27) {
               return bkctflqpmnptkckehdv(var0, var19, var17 + var23 + var31, var7, var9 + (Math.PI / 2), var11, var12, var13);
            }

            if ((var31 = var31 - var27) < var29) {
               var33 = var19 - var23;
               var35 = var21 - var23;
               var37 = var31 / var23;
            } else {
               if ((var31 = var31 - var29) < var25) {
                  return bkctflqpmnptkckehdv(var0, var19 - var23 - var31, var21, var7, var9 + Math.PI, var11, var12, var13);
               }

               if ((var31 = var31 - var25) < var29) {
                  var33 = var15 + var23;
                  var35 = var21 - var23;
                  var37 = (Math.PI / 2) + var31 / var23;
               } else {
                  if ((var31 = var31 - var29) < var27) {
                     return bkctflqpmnptkckehdv(var0, var15, var21 - var23 - var31, var7, var9 + (Math.PI * 3.0 / 2.0), var11, var12, var13);
                  }

                  var31 -= var27;
                  var33 = var15 + var23;
                  var35 = var17 + var23;
                  var37 = Math.PI + var31 / var23;
               }
            }
         }

         double var39 = var37 + (Math.PI / 2);
         return bkctflqpmnptkckehdv(var0, var33 + var23 * Math.cos(var37), var35 + var23 * Math.sin(var37), var7, var9 + var39, var11, var12, var13);
      }
   }

   private static bwssdshpmgxymetfwqn.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var0, double var1, double var3, double var5, double var7, float var9, int var10, double var11
   ) {
      double var13 = Math.max(var10 == 0 ? 32.0 : 8.0, var5 * bdzzsdelnrxpmwxmmmu(var10));
      if (var10 == 1) {
         var13 = Math.max(16.0, Math.min(56.0, var13 * (0.75 + 0.45 * var9) * var11));
      }

      double var15 = Math.min(Math.abs(var1 - var0.x()), Math.abs(var1 - ((double)var0.x() + var0.width())));
      double var17 = Math.min(Math.abs(var3 - var0.y()), Math.abs(var3 - ((double)var0.y() + var0.height())));
      double var19 = Math.min(var5, var13 + Math.hypot(var15, var17) * 2.0 + 8.0);
      return new bwssdshpmgxymetfwqn.benumylyzzmtucdkghr(var1, var3, var19, var13, var7, var9, var10);
   }

   public static int[] bewdjcrnvacfjnhmgbi(int var0) {
      if (var0 >= 8 && var0 <= 256) {
         int var1 = var0 * 2;
         int[] var2 = new int[var1 * var0];

         for (int var3 = 0; var3 < 2; var3++) {
            for (int var4 = 0; var4 < var0; var4++) {
               for (int var5 = 0; var5 < var0; var5++) {
                  double var6 = (var5 + 0.5) * 2.0 / var0 - 1.0;
                  double var8 = (var4 + 0.5) * 2.0 / var0 - 1.0;
                  double var10 = Math.hypot(var6, var8);
                  double var12 = var3 * 1.73;
                  double var14 = 0.82 * Math.exp(-4.3 * (var6 * var6 + var8 * var8));
                  double var16 = 0.18 * Math.exp(-12.0 * (bsyfbbcmziiejvzepzp(var6 - 0.2) + bsyfbbcmziiejvzepzp(var8 + 0.12)));
                  double var18 = 0.15 * Math.exp(-14.0 * (bsyfbbcmziiejvzepzp(var6 + 0.24) + bsyfbbcmziiejvzepzp(var8 - 0.16)));
                  double var20 = 0.88 + 0.09 * Math.sin(var6 * 3.1 + var12) * Math.cos(var8 * 3.7 - var12) + 0.06 * Math.cos(var6 * 4.2 - var8 * 2.1 + var12);
                  double var22 = 1.0
                     + 0.2
                        * (
                           0.8 * bgwhwihbukxgcmfkmlw(var6 * 4.6 + var12, var8 * 4.6 - var12, var3 + 7)
                              + 0.2 * bgwhwihbukxgcmfkmlw(var6 * 7.3 - var12, var8 * 7.3 + var12, var3 + 31)
                        );
                  double var24 = Math.max(0.0, Math.min(1.0, (1.0 - var10) / 0.2));
                  var24 = var24 * var24 * (3.0 - 2.0 * var24);
                  int var26 = (int)Math.round(255.0 * Math.min(1.0, (var14 + var16 + var18) * var20 * var22) * var24);
                  if (var5 == 0 || var4 == 0 || var5 == var0 - 1 || var4 == var0 - 1) {
                     var26 = 0;
                  }

                  var2[var4 * var1 + var3 * var0 + var5] = var26 << 24 | 16777215;
               }
            }
         }

         return var2;
      } else {
         throw new IllegalArgumentException("Cloud tile size must be between 8 and 256");
      }
   }

   private static double bgwhwihbukxgcmfkmlw(double var0, double var2, int var4) {
      int var5 = (int)Math.floor(var0);
      int var6 = (int)Math.floor(var2);
      double var7 = var0 - var5;
      double var9 = var2 - var6;
      var7 = var7 * var7 * var7 * (var7 * (var7 * 6.0 - 15.0) + 10.0);
      var9 = var9 * var9 * var9 * (var9 * (var9 * 6.0 - 15.0) + 10.0);
      double var11 = bxqegnymqbwnrqvpjqo(var5, var6, var4) * (1.0 - var7) + bxqegnymqbwnrqvpjqo(var5 + 1, var6, var4) * var7;
      double var13 = bxqegnymqbwnrqvpjqo(var5, var6 + 1, var4) * (1.0 - var7) + bxqegnymqbwnrqvpjqo(var5 + 1, var6 + 1, var4) * var7;
      return var11 * (1.0 - var9) + var13 * var9;
   }

   private static double bxqegnymqbwnrqvpjqo(int var0, int var1, int var2) {
      int var3 = var0 * 521288629 ^ var1 * 1597334677 ^ var2;
      var3 = (var3 ^ var3 >>> 16) * 2146121005;
      var3 = (var3 ^ var3 >>> 15) * -2073254261;
      var3 ^= var3 >>> 16;
      return (var3 & 2147483647) / 1.0737418235E9 - 1.0;
   }

   private static double bsyfbbcmziiejvzepzp(double var0) {
      return var0 * var0;
   }

   public record benumylyzzmtucdkghr(double x, double y, double size, double normalSize, double angle, float opacity, int layer) {
   }

   public record bkctflqpmnptkckehdv(int x, int y, int width, int height) {
   }
}
