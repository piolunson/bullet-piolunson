package com.bulletclient.client.ui;

import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bdluwaykotlusfilabl {
   private static final int[] bqlfbrnkodaofkxcwtb = new int[32];
   private static int baiumrhxvozisgqbrul;

   private bdluwaykotlusfilabl() {
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      if (var3 > 0 && var4 > 0) {
         var0.method_25294(var1, var2, var1 + var3, var2 + var4, var5);
      }
   }

   public static void bgwhwihbukxgcmfkmlw(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      var0.method_73198(var1, var2, var3, var4, var5);
   }

   public static void bvvjsfohvxmiundfxqx(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var4 > 0) {
         var0.method_25296(var1, var2, var1 + var3, var2 + var4, var5, var6);
      }
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var4 > 0) {
         int var7 = Math.min(var3, 48);

         for (int var8 = 0; var8 < var7; var8++) {
            int var9 = var1 + var3 * var8 / var7;
            int var10 = var1 + var3 * (var8 + 1) / var7;
            if (var10 > var9) {
               var0.method_25294(var9, var2, var10, var2 + var4, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var5, var6, (var8 + 0.5F) / var7));
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
      if (var7 && var8) {
         bgwhwihbukxgcmfkmlw(var0, var1, var2, var3, var4, var5, var6);
      } else {
         bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, var6, var7, var8);
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, var6, true, true);
   }

   public static void bgwhwihbukxgcmfkmlw(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var4 > 0) {
         var5 = bcfpuxispeuznnnukaq.bvdpwmeksstpuskuqac(var3, var4, var5);
         if (var5 == 0) {
            bsxubcxqdnuuobulofm(var0, var1, var2, var3, var4, var6);
         } else if (!borvalxlozrjhuuxjgq.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5, var6, false)) {
            bsxubcxqdnuuobulofm(var0, var1 + var5, var2, var3 - var5 * 2, var4, var6);
            bsxubcxqdnuuobulofm(var0, var1, var2 + var5, var5, var4 - var5 * 2, var6);
            bsxubcxqdnuuobulofm(var0, var1 + var3 - var5, var2 + var5, var5, var4 - var5 * 2, var6);
            bkctflqpmnptkckehdv(var0, 0, var1, var2, var5, var6, false);
            bkctflqpmnptkckehdv(var0, 1, var1 + var3 - var5, var2, var5, var6, false);
            bkctflqpmnptkckehdv(var0, 2, var1, var2 + var4 - var5, var5, var6, false);
            bkctflqpmnptkckehdv(var0, 3, var1 + var3 - var5, var2 + var4 - var5, var5, var6, false);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (var3 > 0 && var4 > 0) {
         int var9 = bcfpuxispeuznnnukaq.bvdpwmeksstpuskuqac(var3, var4, var5);
         if (var9 == 0) {
            bvvjsfohvxmiundfxqx(var0, var1 + 1, var2 + 1, Math.max(0, var3 - 2), Math.max(0, var4 - 2), var6, var7);
            brtrqdjaojhkiehriqq(var0, var1, var2, var3, var4, var8);
         } else {
            benumylyzzmtucdkghr(var0, var1 + var9, var2 + 1, var3 - var9 * 2, var4 - 2, 1, var4, var6, var7);
            benumylyzzmtucdkghr(var0, var1 + 1, var2 + var9, var9 - 1, var4 - var9 * 2, var9, var4, var6, var7);
            benumylyzzmtucdkghr(var0, var1 + var3 - var9, var2 + var9, var9 - 1, var4 - var9 * 2, var9, var4, var6, var7);
            bsxubcxqdnuuobulofm(var0, var1 + var9, var2, var3 - var9 * 2, 1, var8);
            bsxubcxqdnuuobulofm(var0, var1 + var9, var2 + var4 - 1, var3 - var9 * 2, 1, var8);
            bsxubcxqdnuuobulofm(var0, var1, var2 + var9, 1, var4 - var9 * 2, var8);
            bsxubcxqdnuuobulofm(var0, var1 + var3 - 1, var2 + var9, 1, var4 - var9 * 2, var8);
            bkctflqpmnptkckehdv(var0, 0, var1, var2, var9, 0, var4, var6, var7, var8);
            bkctflqpmnptkckehdv(var0, 1, var1 + var3 - var9, var2, var9, 0, var4, var6, var7, var8);
            bkctflqpmnptkckehdv(var0, 2, var1, var2 + var4 - var9, var9, var4 - var9, var4, var6, var7, var8);
            bkctflqpmnptkckehdv(var0, 3, var1 + var3 - var9, var2 + var4 - var9, var9, var4 - var9, var4, var6, var7, var8);
         }
      }
   }

   private static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      bvvjsfohvxmiundfxqx(
         var0,
         var1,
         var2,
         var3,
         var4,
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var7, var8, (float)var5 / var6),
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var7, var8, (float)(var5 + var4) / var6)
      );
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      byte var10 = 2;
      int var11 = var4 * var10;
      int var12 = (var1 & 1) == 0 ? 0 : var11;
      int var13 = (var1 & 2) == 0 ? 0 : var11;
      var0.method_51448().pushMatrix();

      try {
         var0.method_51448().translate(var2, var3);
         var0.method_51448().scale(1.0F / var10, 1.0F / var10);

         for (int var14 = 0; var14 < var11; var14++) {
            int var15 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var7, var8, (var5 + (var14 + 0.5F) / var10) / var6);
            int var16 = 0;
            int var17 = 0;

            for (int var18 = 0; var18 <= var11; var18++) {
               int var19 = var18 == var11
                  ? 0
                  : bcfpuxispeuznnnukaq.bvgzgwrclrwtmyyzdmz(
                     var15,
                     var9,
                     bcfpuxispeuznnnukaq.benumylyzzmtucdkghr(var4, var12 + var18, var13 + var14, false),
                     bcfpuxispeuznnnukaq.benumylyzzmtucdkghr(var4, var12 + var18, var13 + var14, true)
                  );
               if (var18 == 0) {
                  var17 = var19;
               }

               if (var19 != var17 || var18 == var11) {
                  if (var17 >>> 24 != 0) {
                     bsxubcxqdnuuobulofm(var0, var16, var14, var18 - var16, 1, var17);
                  }

                  var16 = var18;
                  var17 = var19;
               }
            }
         }
      } finally {
         var0.method_51448().popMatrix();
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
      if (var3 > 0 && var4 > 0) {
         var5 = bcfpuxispeuznnnukaq.bvdpwmeksstpuskuqac(var3, var4, var5);
         boolean var10 = var5 > 0 && borvalxlozrjhuuxjgq.bjfehufeduurmcsjjrz(var5);
         int var11 = var8 ? var5 : 0;
         int var12 = var9 ? var5 : 0;
         int var13 = var4 - var11 - var12;
         benumylyzzmtucdkghr(var0, var1, var2 + var11, var3, var13, var11, var4, var6, var7);

         for (int var14 = 0; var14 < var11 + var12; var14++) {
            int var15 = var14 < var11 ? var14 : var4 - var12 + var14 - var11;
            int var16 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var6, var7, (var15 + 0.5F) / var4);
            boolean var17 = var8 && var15 < var5;
            boolean var18 = var9 && var15 >= var4 - var5;
            if (!var17 && !var18) {
               bsxubcxqdnuuobulofm(var0, var1, var2 + var15, var3, 1, var16);
            } else {
               int var19 = var17 ? 0 : 2;
               int var20 = var17 ? var15 : var15 - (var4 - var5);
               bsxubcxqdnuuobulofm(var0, var1 + var5, var2 + var15, var3 - 2 * var5, 1, var16);
               if (var10) {
                  borvalxlozrjhuuxjgq.bvgzgwrclrwtmyyzdmz(var0, var19, var1, var2 + var15, var5, var20, var16);
                  borvalxlozrjhuuxjgq.bvgzgwrclrwtmyyzdmz(var0, var19 + 1, var1 + var3 - var5, var2 + var15, var5, var20, var16);
               } else {
                  benumylyzzmtucdkghr(var0, var19, var1, var2 + var15, var5, var20, var16, false);
                  benumylyzzmtucdkghr(var0, var19 + 1, var1 + var3 - var5, var2 + var15, var5, var20, var16, false);
               }
            }
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var3 > 0 && var4 > 0) {
         var5 = bcfpuxispeuznnnukaq.bvdpwmeksstpuskuqac(var3, var4, var5);
         if (var5 == 0) {
            brtrqdjaojhkiehriqq(var0, var1, var2, var3, var4, var6);
         } else if (!borvalxlozrjhuuxjgq.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4, var5, var6, true)) {
            bsxubcxqdnuuobulofm(var0, var1 + var5, var2, var3 - var5 * 2, 1, var6);
            bsxubcxqdnuuobulofm(var0, var1 + var5, var2 + var4 - 1, var3 - var5 * 2, 1, var6);
            bsxubcxqdnuuobulofm(var0, var1, var2 + var5, 1, var4 - var5 * 2, var6);
            bsxubcxqdnuuobulofm(var0, var1 + var3 - 1, var2 + var5, 1, var4 - var5 * 2, var6);
            bkctflqpmnptkckehdv(var0, 0, var1, var2, var5, var6, true);
            bkctflqpmnptkckehdv(var0, 1, var1 + var3 - var5, var2, var5, var6, true);
            bkctflqpmnptkckehdv(var0, 2, var1, var2 + var4 - var5, var5, var6, true);
            bkctflqpmnptkckehdv(var0, 3, var1 + var3 - var5, var2 + var4 - var5, var5, var6, true);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      for (int var7 = 0; var7 < var4; var7++) {
         benumylyzzmtucdkghr(var0, var1, var2, var3 + var7, var4, var7, var5, var6);
      }
   }

   private static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      int var8 = ((var1 & 2) == 0 ? 0 : var4) + var5;
      int var9 = (var1 & 1) == 0 ? 0 : var4;

      for (int var10 = 0; var10 < var4; var10++) {
         int var11 = bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv(var4, var9 + var10, var8, 1, var7);
         int var12 = ((var6 >>> 24) * var11 + 127) / 255;
         if (var12 > 0) {
            bsxubcxqdnuuobulofm(var0, var2 + var10, var3, 1, 1, var6 & 16777215 | var12 << 24);
         }
      }
   }

   public static void brtrqdjaojhkiehriqq(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      if (var3 > 0 && var4 > 0) {
         var0.method_25294(var1, var2, var1 + var3, var2 + 1, var5);
         if (var4 > 1) {
            var0.method_25294(var1, var2 + var4 - 1, var1 + var3, var2 + var4, var5);
         }

         if (var4 > 2) {
            var0.method_25294(var1, var2 + 1, var1 + 1, var2 + var4 - 1, var5);
            if (var3 > 1) {
               var0.method_25294(var1 + var3 - 1, var2 + 1, var1 + var3, var2 + var4 - 1, var5);
            }
         }
      }
   }

   public static void brtrqdjaojhkiehriqq(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      benumylyzzmtucdkghr(var0, var1, var2, var3, var4, var5, var6, 0);
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var6 >>> 24 & 0xFF;
      int var9 = var6 & 16777215;
      if (var5 != 10 || var7 != 3 || var9 != 0 || !borvalxlozrjhuuxjgq.bqvfnbleutdmpguxhqn(var0, var1, var2, var3, var4, var8)) {
         for (int var10 = var5; var10 >= 1; var10--) {
            int var11 = Math.max(1, (int)(var8 * (1.0F - (float)(var10 - 1) / var5) / var5 * 2.0F));
            int var12 = var11 << 24 | var9;
            if (var7 > 0) {
               bgwhwihbukxgcmfkmlw(var0, var1 - var10, var2 - var10 + 1, var3 + var10 * 2, var4 + var10 * 2, var7 + var10, var12);
            } else {
               var0.method_25294(var1 - var10, var2 - var10 + 1, var1 + var3 + var10, var2 + var4 + var10 + 1, var12);
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, String[] var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var1.length; var5++) {
         String var6 = var1[var5];

         for (int var7 = 0; var7 < var6.length(); var7++) {
            if (var6.charAt(var7) != '.') {
               var0.method_25294(var2 + var7, var3 + var5, var2 + var7 + 1, var3 + var5 + 1, var4);
            }
         }
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      var0.method_25303(var1, var2, var3, var4, var5);
   }

   public static void benumylyzzmtucdkghr(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, boolean var6) {
      var0.method_51433(var1, var2, var3, var4, var5, var6);
   }

   public static void bgwhwihbukxgcmfkmlw(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      var0.method_25303(var1, var2, var3 - var1.method_1727(var2), var4, var5);
   }

   public static void benumylyzzmtucdkghr(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      var0.method_25303(var1, var2, var3 + (var4 - var1.method_1727(var2)) / 2, var5, var6);
   }

   public static int benumylyzzmtucdkghr(class_327 var0, int var1, int var2) {
      return var1 + (var2 - 9) / 2 + 1;
   }

   public static String bsxubcxqdnuuobulofm(class_327 var0, String var1, int var2) {
      while (var0.method_1727(var1) > var2 && var1.length() > 1) {
         var1 = var1.substring(1);
      }

      return var1;
   }

   public static String bgwhwihbukxgcmfkmlw(class_327 var0, String var1, int var2) {
      while (var0.method_1727(var1) > var2 && var1.length() > 1) {
         var1 = var1.substring(0, var1.length() - 1);
      }

      return var1;
   }

   public static void bvgzgwrclrwtmyyzdmz(class_332 var0, int var1, int var2, int var3, int var4) {
      if (baiumrhxvozisgqbrul < 8) {
         int var5 = baiumrhxvozisgqbrul * 4;
         bqlfbrnkodaofkxcwtb[var5] = var1;
         bqlfbrnkodaofkxcwtb[var5 + 1] = var2;
         bqlfbrnkodaofkxcwtb[var5 + 2] = var3;
         bqlfbrnkodaofkxcwtb[var5 + 3] = var4;
      }

      baiumrhxvozisgqbrul++;
      var0.method_44379(var1, var2, var1 + var3, var2 + var4);
   }

   public static void bhchzcpptyvoksmewkr(class_332 var0) {
      if (baiumrhxvozisgqbrul > 0) {
         baiumrhxvozisgqbrul--;
      }

      var0.method_44380();
   }

   public static boolean bcifyccxyqvmcodcekh(int var0, int var1) {
      for (int var2 = 0; var2 < baiumrhxvozisgqbrul && var2 < 8; var2++) {
         int var3 = var2 * 4;
         if (!bkctflqpmnptkckehdv(
            var0, var1, bqlfbrnkodaofkxcwtb[var3], bqlfbrnkodaofkxcwtb[var3 + 1], bqlfbrnkodaofkxcwtb[var3 + 2], bqlfbrnkodaofkxcwtb[var3 + 3]
         )) {
            return false;
         }
      }

      return true;
   }

   public static boolean bkctflqpmnptkckehdv(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var0 >= var2 && var0 < var2 + var4 && var1 >= var3 && var1 < var3 + var5;
   }
}
