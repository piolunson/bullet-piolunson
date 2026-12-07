package com.bulletclient.client.compat.anubis.util.quantum;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_2841;
import net.minecraft.class_6563;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   public static final int ballyhnrumwajbdtwnr = 6;
   public static final int bvaiteusbtsmtcvhana = 23;
   private static final class_6563<class_2680> burberrllcvtesdnzaf = class_6563.method_74162(class_2248.field_10651);
   private final Map<Long, class_2841<class_2680>[]> bujtlrmkspwrnqadiln = new HashMap();
   private final class_2680 bkbesybggvtuznqcbpf;

   public bkctflqpmnptkckehdv(class_2680 var1) {
      this.bkbesybggvtuznqcbpf = var1;
   }

   public static long bkctflqpmnptkckehdv(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public void bkctflqpmnptkckehdv(int var1, int var2, class_2841<class_2680>[] var3) {
      this.bujtlrmkspwrnqadiln.put(bkctflqpmnptkckehdv(var1, var2), var3);
   }

   public void bkctflqpmnptkckehdv(LongPredicate var1) {
      this.bujtlrmkspwrnqadiln.keySet().removeIf(var1x -> !var1.test(var1x));
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bujtlrmkspwrnqadiln.clear();
   }

   public void bkctflqpmnptkckehdv(int var1, int var2, int var3, int var4, int var5, int var6, class_2680 var7) {
      if (var3 >= 6 && var3 <= 23) {
         class_2841[] var8 = (class_2841[])this.bujtlrmkspwrnqadiln.get(bkctflqpmnptkckehdv(var1, var2));
         if (var8 != null && var3 < var8.length) {
            class_2841 var9 = var8[var3];
            if (var9 == null) {
               if (var7 == this.bkbesybggvtuznqcbpf) {
                  return;
               }

               var8[var3] = var9 = new class_2841(this.bkbesybggvtuznqcbpf, burberrllcvtesdnzaf);
            }

            var9.method_35321(var4, var5, var6, var7);
         }
      }
   }

   public List<com.bulletclient.client.compat.anubis.util.quantum.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(
      int var1, int var2, class_2841<class_2680>[] var3, int var4
   ) {
      ArrayList var5 = new ArrayList();
      class_2841[] var6 = (class_2841[])this.bujtlrmkspwrnqadiln.get(bkctflqpmnptkckehdv(var1, var2));
      if (this.bkctflqpmnptkckehdv(var6)) {
         return var5;
      } else {
         for (int var7 = 6; var7 <= 23; var7++) {
            class_2841 var9 = var7 < var6.length ? var6[var7] : null;
            class_2841 var8 = var7 < var3.length ? var3[var7] : null;
            if (var9 != null || var8 != null) {
               int var11 = (var7 + var4) * 16;

               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     for (int var14 = 0; var14 < 16; var14++) {
                        class_2680 var16 = var9 != null ? (class_2680)var9.method_12321(var14, var12, var13) : this.bkbesybggvtuznqcbpf;
                        class_2680 var15 = var8 != null ? (class_2680)var8.method_12321(var14, var12, var13) : this.bkbesybggvtuznqcbpf;
                        if (var16 != var15) {
                           var5.add(
                              new com.bulletclient.client.compat.anubis.util.quantum.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                                 var1 * 16 + var14, var11 + var12, var2 * 16 + var13, var15, var16
                              )
                           );
                        }
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_2841<class_2680>[] var1) {
      if (var1 == null) {
         return true;
      } else {
         for (int var2 = 6; var2 <= 23 && var2 < var1.length; var2++) {
            if (var1[var2] != null) {
               return false;
            }
         }

         return true;
      }
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(int worldX, int worldY, int worldZ, class_2680 newState, class_2680 oldState) {
   }
}
