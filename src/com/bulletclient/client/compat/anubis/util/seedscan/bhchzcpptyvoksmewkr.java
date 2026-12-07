package com.bulletclient.client.compat.anubis.util.seedscan;

import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2841;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
public final class bhchzcpptyvoksmewkr {
   static final int bvxiifkhmtbttqinsio = 207;
   public final int brgjcundbzchlqrmhhd;
   public final int bfhbngzmpyblyxhetmu;
   private final byte[][] bcsgngusaeilkmybnyw = new byte[24][];
   private final byte[] bqofeivgmbrtmetlvrz = new byte[24];
   private final short[] bmeogjydyputspjhxyu = new short[256];
   private final boolean[] buccmlyavltlwlpyyfd = new boolean[256];
   private final short[] bybqzzbkkyavwzlaqkb = new short[256];

   private bhchzcpptyvoksmewkr(int var1, int var2) {
      this.brgjcundbzchlqrmhhd = var1;
      this.bfhbngzmpyblyxhetmu = var2;
      Arrays.fill(this.bmeogjydyputspjhxyu, (short)-64);
      Arrays.fill(this.bybqzzbkkyavwzlaqkb, (short)-64);
   }

   public static bhchzcpptyvoksmewkr benumylyzzmtucdkghr(int var0, int var1, class_2841<class_2680>[] var2) {
      bhchzcpptyvoksmewkr var3 = new bhchzcpptyvoksmewkr(var0, var1);

      for (int var4 = 0; var4 < 24; var4++) {
         class_2841 var5 = var4 < var2.length ? var2[var4] : null;
         if (var5 == null) {
            var3.bqofeivgmbrtmetlvrz[var4] = 0;
         } else {
            boolean var7 = -64 + (var4 << 4) <= 207;
            byte var8 = btewvctgzwuxdhjclwb.bhxqotgssmnhsolyerz((class_2680)var5.method_12321(0, 0, 0));
            byte[] var9 = null;

            for (int var10 = 0; var10 < 4096; var10++) {
               int var11 = var10 & 15;
               int var12 = var10 >> 8;
               int var13 = var10 >> 4 & 15;
               class_2680 var14 = (class_2680)var5.method_12321(var11, var12, var13);
               byte var15 = btewvctgzwuxdhjclwb.bhxqotgssmnhsolyerz(var14);
               int var16 = -64 + (var4 << 4) + var12 + 1;
               int var17 = var11 + 16 * var13;
               if (var15 != 0 && var14.method_51366() && var16 > var3.bybqzzbkkyavwzlaqkb[var17]) {
                  var3.bybqzzbkkyavwzlaqkb[var17] = (short)var16;
               }

               if (bkctflqpmnptkckehdv(var14, var15) && var16 > var3.bmeogjydyputspjhxyu[var17]) {
                  var3.bmeogjydyputspjhxyu[var17] = (short)var16;
                  var3.buccmlyavltlwlpyyfd[var17] = bzkstwxwvmfnbzwwxya(var14);
               }

               if (var7) {
                  if (var9 == null) {
                     if (var15 == var8) {
                        continue;
                     }

                     var9 = new byte[2048];

                     for (int var18 = 0; var18 < var10; var18++) {
                        bkctflqpmnptkckehdv(var9, var18, var8);
                     }
                  }

                  bkctflqpmnptkckehdv(var9, var10, var15);
               }
            }

            var3.bqofeivgmbrtmetlvrz[var4] = var7 ? var8 : 15;
            var3.bcsgngusaeilkmybnyw[var4] = var9;
         }
      }

      return var3;
   }

   static boolean bkctflqpmnptkckehdv(class_2680 var0, byte var1) {
      if (var1 == 0 || var1 == 1 || var1 == 2) {
         return false;
      } else if (var1 != 12) {
         return true;
      } else if (!var0.method_51366()) {
         return false;
      } else {
         String var2 = class_7923.field_41175.method_10221(var0.method_26204()).method_12832();
         return var2.endsWith("dirt")
            || var2.equals("grass_block")
            || var2.equals("podzol")
            || var2.equals("mycelium")
            || var2.endsWith("sand")
            || var2.endsWith("sandstone")
            || var2.endsWith("terracotta")
            || var2.equals("snow_block")
            || var2.equals("packed_ice")
            || var2.equals("blue_ice")
            || var2.equals("mud")
            || var2.equals("calcite")
            || var2.equals("powder_snow")
            || var2.equals("moss_block")
            || var2.equals("clay")
            || var2.equals("dripstone_block")
            || var2.equals("magma_block")
            || var2.equals("smooth_basalt");
      }
   }

   static boolean bzkstwxwvmfnbzwwxya(class_2680 var0) {
      return var0.method_27852(class_2246.field_10225) || var0.method_27852(class_2246.field_10384) || var0.method_27852(class_2246.field_10491);
   }

   private static void bkctflqpmnptkckehdv(byte[] var0, int var1, byte var2) {
      int var3 = var1 >> 1;
      var0[var3] = (var1 & 1) == 0 ? (byte)(var0[var3] & 240 | var2) : (byte)(var0[var3] & 15 | var2 << 4);
   }

   public byte kind(int var1, int var2, int var3) {
      if (var2 >= -64 && var2 < 320) {
         int var4 = var2 - -64 >> 4;
         byte[] var5 = this.bcsgngusaeilkmybnyw[var4];
         if (var5 == null) {
            return this.bqofeivgmbrtmetlvrz[var4];
         } else {
            int var6 = (var2 & 15) << 8 | (var3 & 15) << 4 | var1 & 15;
            byte var7 = var5[var6 >> 1];
            return (byte)((var6 & 1) == 0 ? var7 & 15 : var7 >> 4 & 15);
         }
      } else {
         return 0;
      }
   }

   public int bzujzkwqutjsgvveokp(int var1, int var2) {
      int var3 = (var1 & 15) + 16 * (var2 & 15);
      return this.buccmlyavltlwlpyyfd[var3] ? Integer.MIN_VALUE : this.bmeogjydyputspjhxyu[var3];
   }

   public int bimobfjadcpavqmkrgb(int var1, int var2) {
      return this.bybqzzbkkyavwzlaqkb[(var1 & 15) + 16 * (var2 & 15)];
   }
}
