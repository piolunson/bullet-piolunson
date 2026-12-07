package com.bulletclient.client.ui;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;

final class bhvdvppnlbjgaonttre {
   static final int bjahgotchebgbdocpqk = -658443;
   static final int bcdlcikrdtaxyowmjyu = -5593681;
   static final int btelbqxuorsvohrepsz = -13424594;
   static final int bjgbkblbneuenlvelkj = -15395559;
   static final int bwfskxujyepnihsujah = -1623224;
   static final int byednjxsmxztammfmls = -5430223;
   private static final class_2960 bmsmeggaxobxlfzxezo = class_2960.method_60655("bullet-client", "textures/gui/inject-backdrop.png");
   private static final class_2960 bmujjxiakwzwmbjdycg = class_2960.method_60655("bullet-client", "textures/gui/window-glow.png");
   private static final int bbafxctcindqpetszam = 3840;
   private static final int bidvzysskxvnrzhiiuy = 2160;
   private static final int bqhziuqwverqdzgqlrt = 3552;
   private static final int bzbhdktsomsfkxdrkak = 1888;
   private static final long bzlgjxeyipkrexkeiqv = System.nanoTime();

   private bhvdvppnlbjgaonttre() {
   }

   static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      float var6 = 18.0F;
      float var7 = 13.0F;
      if (bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy()) {
         double var8 = (System.nanoTime() - bzlgjxeyipkrexkeiqv) / 1.0E9;
         var6 += 14.0F * (float)Math.sin(var8 * 0.38);
         var7 += 8.0F * (float)Math.sin(var8 * 0.27);
      }

      var0.method_25293(class_10799.field_56883, bmsmeggaxobxlfzxezo, var1, var2, var6, var7, var3, var4, 924, 574, 960, 600, var5);
   }

   static void bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      double var6 = bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy() ? (System.nanoTime() - bzlgjxeyipkrexkeiqv) / 1.0E9 : 0.0;
      float var8 = 144.0F + 112.0F * (float)Math.sin(var6 * 0.89);
      float var9 = 136.0F + 104.0F * (float)Math.sin(var6 * 0.67);
      int var10 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var5, -1, 0.16F);
      float var11 = 0.94F + 0.06F * (float)Math.cos(var6 * 1.08);
      var0.method_25293(
         class_10799.field_56883,
         bmujjxiakwzwmbjdycg,
         var1,
         var2,
         var8,
         var9,
         var3,
         var4,
         3552,
         1888,
         3840,
         2160,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var10, var11)
      );
   }

   static void bvvjsfohvxmiundfxqx(class_332 var0, class_327 var1, int var2, int var3) {
      brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var0, var2, var3, 19, 1.0F);
      int var4 = var2 + 23;
      int var5 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var3, 19);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var0, var1, "Bullet", var4, var5, -658443);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var0, var1, ".", var4 + var1.method_1727("Bullet"), var5, -1623224);
   }
}
