package com.bulletclient.client.compat.anubis.util.netherite;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2540;
import net.minecraft.class_6603;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   private static final int bqfobbubbcuwgxmqzye = 4096;
   private static final int bwtinxofbyouhlqqatp = 64;
   private static final int bjhjlfvbjfqboroxasn = 8;
   private static final int btyimjjrhwngynezrxv = 3;

   private bkctflqpmnptkckehdv() {
   }

   public static List<Integer> bkctflqpmnptkckehdv(class_6603 var0, int var1, int var2, int var3) {
      Objects.requireNonNull(var0, "data");
      if (var3 < 0) {
         throw new IllegalArgumentException("targetStateId must be non-negative");
      } else {
         class_2540 var4 = var0.method_38586();

         List var7;
         try {
            List var5 = bkctflqpmnptkckehdv(var4, var1, var2, var3);
            return var4.readableBytes() == 0 ? var5 : List.of();
         } catch (RuntimeException var11) {
            List var6 = List.of();
            var7 = var6;
         } finally {
            var4.release();
         }

         return var7;
      }
   }

   static List<Integer> bkctflqpmnptkckehdv(class_2540 var0, int var1, int var2, int var3) {
      Objects.requireNonNull(var0, "buf");
      if (var1 >= 0 && var3 >= 0) {
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < var1; var5++) {
            int var6 = var0.readUnsignedShort();
            com.bulletclient.client.compat.anubis.util.netherite.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var7 = bkctflqpmnptkckehdv(var0, 4096, 8, 4, var3);
            bkctflqpmnptkckehdv(var0, 64, 3, 1, -1);
            if (var6 > 0 && var7.hiddenTarget()) {
               var4.add(var2 + var5);
            }
         }

         return List.copyOf(var4);
      } else {
         throw new IllegalArgumentException("invalid section scan arguments");
      }
   }

   private static com.bulletclient.client.compat.anubis.util.netherite.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_2540 var0, int var1, int var2, int var3, int var4
   ) {
      short var9 = var0.readUnsignedByte();
      int[] var7;
      int var8;
      if (var9 == 0) {
         var8 = 0;
         var7 = new int[]{var0.method_10816()};
      } else if (var9 <= var2) {
         var8 = Math.max(var3, var9);
         int var10 = var0.method_10816();
         if (var10 <= 0 || var10 > 1 << var8) {
            throw new IllegalArgumentException("invalid local palette size");
         }

         var7 = new int[var10];

         for (int var11 = 0; var11 < var10; var11++) {
            var7[var11] = var0.method_10816();
         }
      } else {
         var8 = var9;
         if (var9 > 30) {
            throw new IllegalArgumentException("direct palette is too wide");
         }

         var7 = null;
      }

      int var6 = var8 == 0 ? 0 : 64 / var8;
      if (var8 > 0 && var6 == 0) {
         throw new IllegalArgumentException("invalid palette storage width");
      } else {
         int var25 = var8 == 0 ? 0 : (var1 + var6 - 1) / var6;
         long var12 = var25 * 8L;
         if (var12 > var0.readableBytes()) {
            throw new IndexOutOfBoundsException("truncated palette data");
         } else {
            boolean var5 = var7 != null && benumylyzzmtucdkghr(var7, var4);
            if (!var5) {
               var0.method_52994((int)var12);
               return new com.bulletclient.client.compat.anubis.util.netherite.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(false, true);
            } else {
               int var15 = 0;
               if (var8 == 0) {
                  if (var7[0] == var4) {
                     var15 = var1;
                  }
               } else {
                  int var16 = var0.readerIndex();
                  long var17 = (1L << var8) - 1L;

                  for (int var19 = 0; var19 < var1; var19++) {
                     int var21 = var19 / var6;
                     int var22 = var19 - var21 * var6;
                     int var23 = (int)(var0.getLong(var16 + var21 * 8) >>> var22 * var8 & var17);
                     int var20 = var7 == null ? var23 : bkctflqpmnptkckehdv(var7, var23);
                     if (var20 == var4) {
                        var15++;
                     }
                  }
               }

               var0.method_52994((int)var12);
               return new com.bulletclient.client.compat.anubis.util.netherite.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var5, var15 == 0);
            }
         }
      }
   }

   private static int bkctflqpmnptkckehdv(int[] var0, int var1) {
      if (var1 >= 0 && var1 < var0.length) {
         return var0[var1];
      } else {
         throw new IllegalArgumentException("packed palette index is invalid");
      }
   }

   private static boolean benumylyzzmtucdkghr(int[] var0, int var1) {
      for (int var5 : var0) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(boolean paletteHasTarget, boolean targetUnused) {
      boolean hiddenTarget() {
         return this.paletteHasTarget && this.targetUnused;
      }
   }
}
