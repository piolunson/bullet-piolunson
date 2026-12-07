package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

public final class bmltgtyahuzmwdhcvsh {
   private bmltgtyahuzmwdhcvsh() {
   }

   public static int bqkvuckocjzmvbdmkxp(int var0) {
      return bssjifcbliuubueddkh(var0, true);
   }

   public static int bssjifcbliuubueddkh(int var0, boolean var1) {
      if (var0 < 0 || var0 > 27) {
         throw new IllegalArgumentException("Invalid empty main-inventory count");
      } else if (var0 == 1) {
         return var1 ? 1 : 0;
      } else {
         return Math.min(3, Math.max(0, var0 - 1));
      }
   }

   public static int bkctflqpmnptkckehdv(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0, List<Integer> var1, String var2, int var3, boolean var4, int var5, Set<Integer> var6
   ) {
      int var7 = var0.size() - var1.size();
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      if (var1.size() == 36
         && var7 >= 1
         && var7 <= 54
         && var5 >= 0
         && var5 <= 27
         && var1.stream().distinct().count() == 36L
         && !var1.stream().anyMatch(var0x -> var0x < 0 || var0x >= 36)
         && var2 != null
         && var6 != null) {
         int var11 = Math.max(1, Math.min(99, var3));

         for (int var12 = 0; var12 < var1.size(); var12++) {
            if ((Integer)var1.get(var12) >= 9) {
               bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var13 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var7 + var12);
               if (var6.contains(var1.get(var12))) {
                  if (var13.empty()) {
                     var9++;
                  }
               } else if (var13.empty()) {
                  var8++;
               } else if (!var4 && var13.plain() && var13.item().equals(var2)) {
                  var10 += Math.max(0, Math.min(var11, var13.max()) - var13.count());
               }
            }
         }

         int var14 = Math.max(0, var8 - Math.max(0, var5 - var9));
         return var4 ? (var14 > 0 ? 1 : 0) : var10 + var14 * var11;
      } else {
         throw new IllegalArgumentException("Unsupported reserved supply layout");
      }
   }

   public static int bhchzcpptyvoksmewkr(int var0, int var1, int var2, int var3) {
      if (var0 >= 0 && var1 >= 0 && var2 >= 0 && var3 >= 0) {
         return (int)Math.min(2147483647L, Math.min((long)var0 + var1, (long)var2 + var3));
      } else {
         throw new IllegalArgumentException("Invalid stock quota");
      }
   }

   public static int byfbkffefszbolnfgdo(int var0, int var1) {
      return Math.max(0, var0 - var1);
   }

   public static bvadtgpruvqrxlsqmkd create(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0, List<Integer> var1, String var2, int var3, int var4, boolean var5, int var6, Set<Integer> var7
   ) {
      int var8 = var0.size() - var1.size();
      if (var1.size() == 36
         && var8 >= 1
         && var8 <= 54
         && var1.stream().distinct().count() == 36L
         && !var1.stream().anyMatch(var0x -> var0x < 0 || var0x >= 36)
         && var2 != null
         && !var2.isEmpty()
         && var3 >= 1
         && var6 >= 0
         && var6 <= 27
         && var7 != null
         && !var7.stream().anyMatch(var0x -> var0x < 0 || var0x >= 36)) {
         int var9 = Math.max(1, Math.min(99, var4));
         ArrayList var10 = new ArrayList();
         ArrayList var11 = new ArrayList();
         ArrayList var12 = new ArrayList();
         LinkedHashMap var13 = new LinkedHashMap();
         int var14 = 0;
         int var15 = 0;

         for (int var16 = 0; var16 < var0.size(); var16++) {
            bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var17 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var16);
            if (var16 < var8 || var5 && var17.count() > 0) {
               var10.add(var16);
               if (var17.plain() && var17.item().equals(var2)) {
                  var14 += var17.count();
               }
            }
         }

         if (var14 == 0) {
            throw new IllegalArgumentException("No requested material in this supply container");
         } else {
            int var23 = Math.min(var5 ? 1 : var3, var14);

            for (int var24 = 0; var24 < var1.size(); var24++) {
               int var18 = var8 + var24;
               int var19 = (Integer)var1.get(var24);
               if (var19 >= 9) {
                  bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var20 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var18);
                  if (var7.contains(var19)) {
                     if (var20.count() == 0) {
                        var15++;
                     }
                  } else if (var20.count() == 0) {
                     var12.add(var18);
                  } else if (!var5 && var20.plain() && var20.item().equals(var2) && var23 != 0) {
                     int var21 = Math.max(0, Math.min(var9, var20.max()) - var20.count());
                     int var22 = Math.min(var23, var21);
                     if (var22 != 0) {
                        var11.add(var18);
                        var13.put(var18, new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx(var2, var20.count() + var22));
                        var23 -= var22;
                     }
                  }
               }
            }

            int var25 = Math.max(0, var6 - var15);
            int var26 = Math.max(0, var12.size() - var25);

            for (int var27 = 0; var27 < var26 && var23 > 0; var27++) {
               int var28 = (Integer)var12.get(var27);
               int var29 = Math.min(var23, var5 ? 1 : var9);
               var11.add(var28);
               var13.put(var28, new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx(var2, var29));
               var23 -= var29;
            }

            if (var11.isEmpty()) {
               throw new IllegalArgumentException("Free a main-inventory slot beyond the reserved builder supply slots");
            } else {
               return new bvadtgpruvqrxlsqmkd(List.copyOf(var11), List.copyOf(var10), Collections.unmodifiableMap(var13), List.copyOf(var1), var8);
            }
         }
      } else {
         throw new IllegalArgumentException("Unsupported reserved supply layout");
      }
   }
}
