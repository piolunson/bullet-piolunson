package com.bulletclient.client.compat.anubis.util.seedscan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;

@Environment(EnvType.CLIENT)
public final class bdyoawrbljahdmcyqqi {
   public static final int bvygvkshglnjetksncg = -16;
   public static final int bvhmsyquxizvnysivvn = 63;
   public static final int bmrnedzqxyqkpollxku = 80;
   private static final int bzodsyvifjxssdhzold = 4;
   private static final int bftmodnjldtmqxxznca = 10;
   private static final int[][][] bfrwupbxuctzgturlbd = bwhkeubfxxvlrrnioru(4);
   public final int bdearpaqwfmajxbhrwq;
   public final int bmbkjlrwunmgtmzvylp;
   private final byte[] bayzqpghstpsjwmrtll;

   private bdyoawrbljahdmcyqqi(int var1, int var2, byte[] var3) {
      this.bdearpaqwfmajxbhrwq = var1;
      this.bmbkjlrwunmgtmzvylp = var2;
      this.bayzqpghstpsjwmrtll = var3;
   }

   private static int bxncoqjatpdqxpxgouc(int var0, int var1, int var2) {
      return var1 - -16 << 8 | (var2 & 15) << 4 | var0 & 15;
   }

   public static boolean bcbqlqxprgilaoyqcgq(int var0) {
      return var0 >= -16 && var0 <= 63;
   }

   public byte btaomodwytqnozbssan(int var1, int var2, int var3) {
      return (byte)(this.bayzqpghstpsjwmrtll[bxncoqjatpdqxpxgouc(var1, var2, var3)] & 15);
   }

   public int bowcxqfcmiqxuqqpbbc(int var1, int var2, int var3) {
      return this.bayzqpghstpsjwmrtll[bxncoqjatpdqxpxgouc(var1, var2, var3)] >> 4 & 15;
   }

   public static bdyoawrbljahdmcyqqi bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe var0, bfxqezogxjgsojjjzvw[] var1, bvvjsfohvxmiundfxqx var2) {
      byte[] var3 = new byte[20480];
      ArrayList var4 = new ArrayList(9);
      long[] var5 = new long[9];
      int var6 = var0.bxhmdhavztixobwgvif << 4;
      int var7 = var0.bhqxyedlerhskgevlxm << 4;

      for (int var8 = -16; var8 <= 63; var8++) {
         for (int var9 = var7; var9 < var7 + 16; var9++) {
            for (int var10 = var6; var10 < var6 + 16; var10++) {
               byte var11 = var0.kind(var10, var8, var9);
               var4.clear();
               long var12 = class_2338.method_10064(var10, var8, var9);

               for (bfxqezogxjgsojjjzvw var17 : var1) {
                  short[] var18;
                  if (var17 != null && (var18 = bkctflqpmnptkckehdv(var17, var12, var10, var8, var9)) != null) {
                     var5[var4.size()] = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
                        var17.bsvsyyeetutftdxwhna, var17.bthtawwatzunohjcboz
                     );
                     var4.add(var18);
                  }
               }

               var3[bxncoqjatpdqxpxgouc(var10, var8, var9)] = bkctflqpmnptkckehdv(var11, var4, var5, var2);
            }
         }
      }

      return new bdyoawrbljahdmcyqqi(var0.bxhmdhavztixobwgvif, var0.bhqxyedlerhskgevlxm, var3);
   }

   private static short[] bkctflqpmnptkckehdv(bfxqezogxjgsojjjzvw var0, long var1, int var3, int var4, int var5) {
      int var6 = var0.borvalxlozrjhuuxjgq(var1);
      int var7 = var6 >= 0 ? var0.bkqwgsrictoqtiazwbn(var6) : 0;
      ArrayList var8 = null;

      for (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var10 : var0.bjqqeimdrhocnvjgysu()) {
         if (var10.contains(var3, var4, var5)) {
            if (var8 == null) {
               var8 = new ArrayList(2);
            }

            var8.add(var10);
         }
      }

      if (var7 == 0 && var8 == null) {
         return null;
      } else {
         short[] var13 = new short[var7 + (var8 == null ? 0 : var8.size())];

         for (int var14 = 0; var14 < var7; var14++) {
            var13[var14] = var0.bhxqotgssmnhsolyerz(var6, var14);
         }

         if (var8 != null) {
            int var15 = var7;

            for (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var12 : var8) {
               var13[var15++] = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var12.order(), var12.kind(), true);
            }

            Arrays.sort(var13, 0, var13.length);
         }

         return var13;
      }
   }

   private static byte bkctflqpmnptkckehdv(byte var0, List<short[]> var1, long[] var2, bvvjsfohvxmiundfxqx var3) {
      if (var1.isEmpty()) {
         return (byte)(btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(var0) << 4 | var0);
      } else {
         int var5 = 0;
         Iterator var6 = var1.iterator();

         while (var6.hasNext()) {
            for (short var11 : (short[])var6.next()) {
               if (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr((short)var11)) {
                  var5++;
               }
            }
         }

         if (var1.size() <= 4 && var5 <= 10) {
            int var25 = 0;

            for (int[] var35 : bfrwupbxuctzgturlbd[var1.size()]) {
               if (var3 == null || bkctflqpmnptkckehdv(var35, var2, var3)) {
                  for (int var36 = 0; var36 < 1 << var5; var36++) {
                     byte var37 = var0;
                     int var14 = 0;

                     for (int var18 : var35) {
                        for (short var22 : (short[])var1.get(var18)) {
                           boolean var23 = true;
                           if (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var22)) {
                              var23 = (var36 >> var14++ & 1) != 0;
                           }

                           if (var23 && btewvctgzwuxdhjclwb.benumylyzzmtucdkghr(var37)) {
                              var37 = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var22);
                           }
                        }
                     }

                     var25 |= 1 << var37;
                  }
               }
            }

            if (var25 == 0) {
               return bkctflqpmnptkckehdv(var0, var1, var2, null);
            } else {
               int var4 = 0;

               for (byte var28 = 0; var28 < 16; var28++) {
                  if ((var25 >> var28 & 1) != 0) {
                     var4 |= btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(var28);
                  }
               }

               int var29 = Integer.bitCount(var25) == 1 ? Integer.numberOfTrailingZeros(var25) : 15;
               return (byte)(var4 << 4 | var29);
            }
         } else {
            int var7 = btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(var0);

            for (short[] var30 : var1) {
               for (short var13 : var30) {
                  var7 |= btewvctgzwuxdhjclwb.bvvjsfohvxmiundfxqx(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var13));
               }
            }

            return (byte)(var7 << 4 | 15);
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(int[] var0, long[] var1, bvvjsfohvxmiundfxqx var2) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         for (int var4 = var3 + 1; var4 < var0.length; var4++) {
            if (var2.bvgzgwrclrwtmyyzdmz(var1[var0[var3]], var1[var0[var4]])) {
               return false;
            }
         }
      }

      return true;
   }

   private static int[][][] bwhkeubfxxvlrrnioru(int var0) {
      int[][][] var1 = new int[var0 + 1][][];

      for (int var2 = 0; var2 <= var0; var2++) {
         ArrayList var3 = new ArrayList();
         bkctflqpmnptkckehdv(new int[var2], new boolean[var2], 0, var3);
         var1[var2] = (int[][])var3.toArray(new int[0][]);
      }

      return var1;
   }

   private static void bkctflqpmnptkckehdv(int[] var0, boolean[] var1, int var2, List<int[]> var3) {
      if (var2 == var0.length) {
         var3.add((int[])var0.clone());
      } else {
         for (int var4 = 0; var4 < var0.length; var4++) {
            if (!var1[var4]) {
               var1[var4] = true;
               var0[var2] = var4;
               bkctflqpmnptkckehdv(var0, var1, var2 + 1, var3);
               var1[var4] = false;
            }
         }
      }
   }
}
