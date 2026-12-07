package com.bulletclient.client.compat.anubis.util.seedscan;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2680;
import net.minecraft.class_2826;
import net.minecraft.class_2839;
import net.minecraft.class_2902.class_2903;

@Environment(EnvType.CLIENT)
public final class btktsyzjpevueiiqpxe {
   public static final int bazhmtixmgvbojllxhv = -64;
   public static final int bikzwwpgzncpchfmber = 384;
   public static final int bscgsqpmyzgjueteqrl = 24;
   public final int bxhmdhavztixobwgvif;
   public final int bhqxyedlerhskgevlxm;
   private final byte[][] btvtbyldkuzunbispdw = new byte[24][];
   private final byte[] byftnixexxuskznkysx = new byte[24];
   private final short[] blzkfmzlqeayttomlpj = new short[256];

   private btktsyzjpevueiiqpxe(int var1, int var2) {
      this.bxhmdhavztixobwgvif = var1;
      this.bhqxyedlerhskgevlxm = var2;
   }

   static btktsyzjpevueiiqpxe bfxqezogxjgsojjjzvw(class_2839 var0) {
      btktsyzjpevueiiqpxe var1 = new btktsyzjpevueiiqpxe(
         com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var0.method_12004()),
         com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var0.method_12004())
      );

      for (int var2 = 0; var2 < 24; var2++) {
         class_2826 var3 = var0.method_38259(var2);
         if (var3.method_38292()) {
            var1.byftnixexxuskznkysx[var2] = 0;
         } else {
            byte var4 = btewvctgzwuxdhjclwb.bhxqotgssmnhsolyerz(var3.method_12254(0, 0, 0));
            byte[] var5 = null;

            for (int var6 = 0; var6 < 4096; var6++) {
               class_2680 var7 = var3.method_12254(var6 & 15, var6 >> 8, var6 >> 4 & 15);
               byte var8 = btewvctgzwuxdhjclwb.bhxqotgssmnhsolyerz(var7);
               if (var5 == null) {
                  if (var8 == var4) {
                     continue;
                  }

                  var5 = new byte[2048];

                  for (int var9 = 0; var9 < var6; var9++) {
                     bkctflqpmnptkckehdv(var5, var9, var4);
                  }
               }

               bkctflqpmnptkckehdv(var5, var6, var8);
            }

            var1.byftnixexxuskznkysx[var2] = var4;
            var1.btvtbyldkuzunbispdw[var2] = var5;
         }
      }

      for (int var10 = 0; var10 < 16; var10++) {
         for (int var11 = 0; var11 < 16; var11++) {
            var1.blzkfmzlqeayttomlpj[var11 + 16 * var10] = (short)(var0.method_12005(class_2903.field_13195, var11, var10) + 1);
         }
      }

      return var1;
   }

   private static void bkctflqpmnptkckehdv(byte[] var0, int var1, byte var2) {
      int var3 = var1 >> 1;
      var0[var3] = (var1 & 1) == 0 ? (byte)(var0[var3] & 240 | var2) : (byte)(var0[var3] & 15 | var2 << 4);
   }

   public byte kind(int var1, int var2, int var3) {
      if (var2 >= -64 && var2 < 320) {
         int var4 = var2 - -64 >> 4;
         byte[] var5 = this.btvtbyldkuzunbispdw[var4];
         if (var5 == null) {
            return this.byftnixexxuskznkysx[var4];
         } else {
            int var6 = (var2 & 15) << 8 | (var3 & 15) << 4 | var1 & 15;
            byte var7 = var5[var6 >> 1];
            return (byte)((var6 & 1) == 0 ? var7 & 15 : var7 >> 4 & 15);
         }
      } else {
         return 0;
      }
   }

   public int brdmrfeixepxqautxdi(int var1, int var2) {
      return this.blzkfmzlqeayttomlpj[(var1 & 15) + 16 * (var2 & 15)];
   }
}
