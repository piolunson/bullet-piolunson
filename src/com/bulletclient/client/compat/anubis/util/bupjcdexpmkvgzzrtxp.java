package com.bulletclient.client.compat.anubis.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2804;
import net.minecraft.class_3562;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

@Environment(EnvType.CLIENT)
public final class bupjcdexpmkvgzzrtxp {
   private static final int bzapuqxvybvksvnahhy = 250000;
   private final ArrayDeque<class_1923> brzksqhufeskidjknmx;
   private final Map<class_2338, Integer> bwxbpvkxkuxpvdyknuh = new HashMap();
   private final int bfmniazisujgavlqpxh;

   public bupjcdexpmkvgzzrtxp(class_1923 var1, int var2, int var3) {
      this.bfmniazisujgavlqpxh = var3;
      ArrayList var4 = new ArrayList();

      for (int var5 = -var2; var5 <= var2; var5++) {
         for (int var6 = -var2; var6 <= var2; var6++) {
            var4.add(new class_1923(btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var1) + var5, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1) + var6));
         }
      }

      var4.sort(
         Comparator.comparingInt(
            var1x -> (btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var1x) - btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var1))
                  * (btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var1x) - btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var1))
               + (btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1x) - btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1))
                  * (btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1x) - btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var1))
         )
      );
      this.brzksqhufeskidjknmx = new ArrayDeque(var4);
   }

   public Map<class_2338, Integer> bnytkrackcmtpdcpful() {
      return this.bwxbpvkxkuxpvdyknuh;
   }

   public boolean brtrqdjaojhkiehriqq(class_638 var1) {
      long var2 = System.nanoTime();
      int var4 = 0;

      while (!this.brzksqhufeskidjknmx.isEmpty() && var4++ < 16 && System.nanoTime() - var2 < 2000000L) {
         class_1923 var5 = (class_1923)this.brzksqhufeskidjknmx.removeFirst();
         if (var1.method_2935().method_12123(btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var5), btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var5))) {
            class_3568 var6 = var1.method_2935().method_12130();
            class_3562 var7 = var6.method_15562(class_1944.field_9282);
            class_3562 var8 = var6.method_15562(class_1944.field_9284);
            class_2339 var9 = new class_2339();

            for (int var10 = var1.method_31607() >> 4; var10 < 0; var10++) {
               class_2804 var11 = var7.method_15544(
                  class_4076.method_18676(btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var5), var10, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var5))
               );
               if (var11 != null && !var11.method_12146()) {
                  for (int var12 = 0; var12 < 16; var12++) {
                     for (int var13 = 0; var13 < 16; var13++) {
                        for (int var14 = 0; var14 < 16; var14++) {
                           int var15 = var11.method_12139(var14, var12, var13);
                           if (var15 >= this.bfmniazisujgavlqpxh) {
                              var9.method_10103(
                                 (btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var5) << 4) + var14,
                                 (var10 << 4) + var12,
                                 (btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var5) << 4) + var13
                              );
                              if (var15 > var8.method_15543(var9)) {
                                 this.bwxbpvkxkuxpvdyknuh.put(var9.method_10062(), var15);
                              }

                              if (this.bwxbpvkxkuxpvdyknuh.size() >= 250000) {
                                 this.brzksqhufeskidjknmx.clear();
                                 return true;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return this.brzksqhufeskidjknmx.isEmpty();
   }
}
