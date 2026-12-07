package com.bulletclient.client.compat.anubis.util;

import java.util.function.LongConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

@Environment(EnvType.CLIENT)
public final class bzkstwxwvmfnbzwwxya {
   public static final int bnpbngavmlsnsdhlewc = -58;
   public static final int bhlwkrzpjewtpletlwv = 30;
   private static final int bgslahrjvocvtyctelt = 4;
   private static final int bsryopygqrugauhguwi = -4;
   private static final int bsoajvkcytybrbbatie = 1;
   private static final int blffljwnfrkkqnrqqes = -5;
   private static final int bjlllnvpzqtepemojas = 8;
   private static final class_2350[] buayvxdxepvehsnyqpn = class_2350.values();
   private final class_2804[] bzdjkoqvvlnsdxswwvb = new class_2804[72];
   private final class_2339 bninkzytfmsfyzysjpa = new class_2339();
   private int bmyoqgfpuzdogcubizh;
   private int bmdubaclbjetkynvpjw;

   public int bkctflqpmnptkckehdv(class_638 var1, class_2818 var2, LongConsumer var3) {
      this.bmyoqgfpuzdogcubizh = btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var2.method_12004());
      this.bmdubaclbjetkynvpjw = btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var2.method_12004());
      if (!this.bsxubcxqdnuuobulofm(var1)) {
         return 0;
      } else {
         class_2826[] var4 = var2.method_12006();
         int var5 = this.bmyoqgfpuzdogcubizh << 4;
         int var6 = this.bmdubaclbjetkynvpjw << 4;
         int var7 = 0;

         for (int var8 = -4; var8 <= 1; var8++) {
            int var9 = var2.method_31603(var8);
            if (var9 >= 0 && var9 < var4.length && var4[var9] != null && this.bvophianfmxfommakaa(var8)) {
               class_2826 var10 = var4[var9];
               int var11 = Math.max(-58, var8 << 4);
               int var12 = Math.min(30, (var8 << 4) + 15);

               for (int var13 = var11; var13 <= var12; var13++) {
                  for (int var14 = 0; var14 < 16; var14++) {
                     for (int var15 = 0; var15 < 16; var15++) {
                        int var16;
                        int var17;
                        if (btktsyzjpevueiiqpxe(var10.method_12254(var15, var13 & 15, var14))
                           && this.bqvfnbleutdmpguxhqn(var17 = var5 + var15, var13, var16 = var6 + var14) == 0
                           && this.bqvfnbleutdmpguxhqn(var1, var17, var13, var16)) {
                           var7++;
                           if (var3 != null) {
                              var3.accept(class_2338.method_10064(var17, var13, var16));
                           }
                        }
                     }
                  }
               }
            }
         }

         return var7;
      }
   }

   private boolean bsxubcxqdnuuobulofm(class_638 var1) {
      class_3562 var2 = var1.method_22336().method_15562(class_1944.field_9282);
      boolean var3 = false;

      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = 0; var6 < 8; var6++) {
               class_2804 var7 = var2.method_15544(class_4076.method_18676(this.bmyoqgfpuzdogcubizh + var4, -5 + var6, this.bmdubaclbjetkynvpjw + var5));
               if (var7 != null && var7.method_12146()) {
                  var7 = null;
               }

               this.bzdjkoqvvlnsdxswwvb[bvgzgwrclrwtmyyzdmz(var4, var5, var6)] = var7;
               var3 |= var7 != null;
            }
         }
      }

      return var3;
   }

   private boolean bvophianfmxfommakaa(int var1) {
      for (int var2 = -1; var2 <= 1; var2++) {
         for (int var3 = -1; var3 <= 1; var3++) {
            for (int var4 = var1 - 1; var4 <= var1 + 1; var4++) {
               if (this.bzdjkoqvvlnsdxswwvb[bvgzgwrclrwtmyyzdmz(var2, var3, var4 - -5)] != null) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean bqvfnbleutdmpguxhqn(class_638 var1, int var2, int var3, int var4) {
      boolean var5 = false;
      int var6 = 0;

      for (class_2350 var10 : buayvxdxepvehsnyqpn) {
         int var13 = var2 + var10.method_10148();
         int var11;
         int var12;
         int var14 = this.bqvfnbleutdmpguxhqn(var13, var12 = var3 + var10.method_10164(), var11 = var4 + var10.method_10165());
         if (var14 > 4) {
            return false;
         }

         var6 = Math.max(var6, var14);
         if (var14 == 4 && !var5 && btktsyzjpevueiiqpxe(var1.method_8320(this.bninkzytfmsfyzysjpa.method_10103(var13, var12, var11)))) {
            var5 = true;
         }
      }

      return var6 == 4 && var5;
   }

   private int bqvfnbleutdmpguxhqn(int var1, int var2, int var3) {
      int var4 = (var2 >> 4) - -5;
      if (var4 >= 0 && var4 < 8) {
         class_2804 var5 = this.bzdjkoqvvlnsdxswwvb[bvgzgwrclrwtmyyzdmz((var1 >> 4) - this.bmyoqgfpuzdogcubizh, (var3 >> 4) - this.bmdubaclbjetkynvpjw, var4)];
         return var5 == null ? 0 : var5.method_12139(var1 & 15, var2 & 15, var3 & 15);
      } else {
         return 0;
      }
   }

   private static int bvgzgwrclrwtmyyzdmz(int var0, int var1, int var2) {
      return ((var0 + 1) * 3 + var1 + 1) * 8 + var2;
   }

   private static boolean btktsyzjpevueiiqpxe(class_2680 var0) {
      return var0.method_26215() || var0.method_27852(class_2246.field_27161);
   }
}
