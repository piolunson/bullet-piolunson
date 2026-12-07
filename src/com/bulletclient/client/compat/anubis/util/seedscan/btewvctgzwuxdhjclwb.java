package com.bulletclient.client.compat.anubis.util.seedscan;

import java.util.IdentityHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2680;

@Environment(EnvType.CLIENT)
public final class btewvctgzwuxdhjclwb {
   public static final byte bdmrguircwgjsixhhdg = 0;
   public static final byte blitwegvlznxoevwlhr = 1;
   public static final byte bhvhltagqmxoalfxlhw = 2;
   public static final byte baohfxvuneuhaqwqawv = 3;
   public static final byte buihaezxkefcqfqixcy = 4;
   public static final byte bbkicirtpbqjddrsfjk = 5;
   public static final byte bnfboplsueeswbnclws = 6;
   public static final byte bqavclnuxvfcsputisb = 7;
   public static final byte bxoczxpndcgdzcljnrn = 8;
   public static final byte btczjdeqlqjtweyeahz = 9;
   public static final byte blunyfqtovgcudmcxgm = 10;
   public static final byte bseowefewwtwdowotol = 11;
   public static final byte bcmxwsbofsiuzgaqkne = 12;
   public static final byte bmgukdogjqijdblnbjz = 15;
   public static final int bivsbjhnhfbzqjnnite = 1;
   public static final int bzgiiawguzivihwfwwd = 2;
   public static final int bnobzeuyjpgnwdjhgdg = 4;
   public static final int bhmdkyotdvzqexmpjtb = 8;
   private static volatile Map<class_2248, Byte> beinolqbmyjrfdeatrk;

   private btewvctgzwuxdhjclwb() {
   }

   public static boolean benumylyzzmtucdkghr(byte var0) {
      return var0 >= 3 && var0 <= 7;
   }

   public static boolean bfxqezogxjgsojjjzvw(byte var0) {
      return var0 == 0 || var0 == 1 || var0 == 2;
   }

   public static int bvvjsfohvxmiundfxqx(byte var0) {
      return switch (var0) {
         case 4 -> 1;
         case 5 -> 2;
         case 6 -> 4;
         default -> 0;
         case 8 -> 8;
      };
   }

   public static class_2248 bsxubcxqdnuuobulofm(byte var0) {
      return switch (var0) {
         case 4 -> class_2246.field_10474;
         case 5 -> class_2246.field_10508;
         case 6 -> class_2246.field_10115;
         default -> throw new IllegalArgumentException("not a blob kind: " + var0);
         case 8 -> class_2246.field_10255;
      };
   }

   public static byte bhxqotgssmnhsolyerz(class_2680 var0) {
      if (var0.method_26215()) {
         return 0;
      } else {
         Byte var1 = (Byte)bsqtgabosjesszyvzql().get(var0.method_26204());
         return var1 != null ? var1 : 12;
      }
   }

   private static Map<class_2248, Byte> bsqtgabosjesszyvzql() {
      Map var0 = beinolqbmyjrfdeatrk;
      if (var0 != null) {
         return var0;
      } else {
         IdentityHashMap var5 = new IdentityHashMap();
         var5.put(class_2246.field_10340, (byte)3);
         var5.put(class_2246.field_28888, (byte)3);
         var5.put(class_2246.field_10474, (byte)4);
         var5.put(class_2246.field_10508, (byte)5);
         var5.put(class_2246.field_10115, (byte)6);
         var5.put(class_2246.field_27165, (byte)7);
         var5.put(class_2246.field_10255, (byte)8);
         var5.put(class_2246.field_10566, (byte)9);
         var5.put(class_2246.field_10460, (byte)10);
         var5.put(class_2246.field_10382, (byte)1);
         var5.put(class_2246.field_10164, (byte)2);

         for (class_2248 var4 : new class_2248[]{
            class_2246.field_10418,
            class_2246.field_29219,
            class_2246.field_10212,
            class_2246.field_29027,
            class_2246.field_27120,
            class_2246.field_29221,
            class_2246.field_10571,
            class_2246.field_29026,
            class_2246.field_10080,
            class_2246.field_29030,
            class_2246.field_10090,
            class_2246.field_29028,
            class_2246.field_10442,
            class_2246.field_29029,
            class_2246.field_10013,
            class_2246.field_29220,
            class_2246.field_33508,
            class_2246.field_33509,
            class_2246.field_10277,
            class_2246.field_29224
         }) {
            var5.put(var4, (byte)11);
         }

         beinolqbmyjrfdeatrk = var5;
         return var5;
      }
   }
}
