package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.bbcnwnsagshdshpfueg;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1753;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class bkctflqpmnptkckehdv {
   private static final double bltetkcwpubzsnwerry = 0.99F;
   private static final double bldytxaokgepkujujdz = 0.05;
   private static final double bqwliyyczlrjptwzsiw = 0.0172275;
   private static final double bnmwzfzwihjrexelorh = 0.0125;
   private static final int bdshvbtzymoxmvrppzf = 20;
   private static final int bgmpmnvrfpbjyykxotc = 21;
   private static final double[] blplgczzfnlivdtcmia = new double[]{0.6, 0.78, 0.42};

   private bkctflqpmnptkckehdv() {
   }

   public static class_243 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2) {
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var3 = bkctflqpmnptkckehdv(var0, var1, var2, false);
      if (var3 == null) {
         return null;
      } else {
         int var4 = bdweqfedteebsuatzjt(var1) ? Math.min(21, var1.method_6048()) : 0;
         if (var4 > 0 && var4 < 21) {
            class_243 var5 = bkctflqpmnptkckehdv(var0, var1, var3, var4, null);
            if (var5 != null) {
               return var5;
            }
         }

         class_243 var8 = bkctflqpmnptkckehdv(var0, var1, var3, 21, null);
         if (var8 != null) {
            return var8;
         } else {
            for (int var6 = Math.max(4, var4 + 1); var6 < 20; var6++) {
               class_243 var7 = bkctflqpmnptkckehdv(var0, var1, var3, var6, null);
               if (var7 != null) {
                  return var7;
               }
            }

            return null;
         }
      }
   }

   public static boolean benumylyzzmtucdkghr(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2) {
      return var1 != null && bkctflqpmnptkckehdv(var0, var1, var2, var1.method_36454(), var1.method_36455(), var1.method_6048());
   }

   public static boolean bkctflqpmnptkckehdv(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2, float var3, float var4, int var5) {
      if (bdweqfedteebsuatzjt(var1)
         && Float.isFinite(var3)
         && Float.isFinite(var4)
         && !(var4 < 0.0F)
         && !(var4 > 90.0F)
         && var5 > 0
         && var5 <= var1.method_6048()) {
         com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var6 = bkctflqpmnptkckehdv(var0, var1, var2, false);
         if (var6 == null) {
            return false;
         } else {
            class_243 var7 = bjbuqboszjjecjhwvtr.bhlnjkjecynkkuuajfo(var3, var4).method_1029();
            return bkctflqpmnptkckehdv(var0, var1, var6, var7, var5, null);
         }
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2, class_2338 var3, class_2680 var4) {
      if (var0 != null && var3 != null && var4 != null && var0.method_22340(var3)) {
         com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var5 = bkctflqpmnptkckehdv(var0, var1, var2, true);
         if (var5 == null) {
            return false;
         } else {
            class_265 var6 = var4.method_26220(var0, var3);
            return var6.method_1110()
               || bkctflqpmnptkckehdv(var0, var1, var5, 21, new com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(var3, var6)) != null;
         }
      } else {
         return false;
      }
   }

   private static boolean bdweqfedteebsuatzjt(class_746 var0) {
      return var0 != null && var0.method_6115() && var0.method_6030().method_31574(class_1802.field_8102);
   }

   private static com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2, boolean var3
   ) {
      if (var0 != null
         && var1 != null
         && var2 != null
         && var2.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW
         && var0.method_22340(var2.rail())) {
         class_238 var4 = bhxqotgssmnhsolyerz.bgwhwihbukxgcmfkmlw(var0, var2.rail());
         class_1297 var5 = null;
         double var6 = Double.POSITIVE_INFINITY;

         for (class_1297 var9 : var0.method_8333(
            var1, new class_238(var2.rail()).method_1009(0.15, 0.35, 0.15), var0x -> var0x.method_5805() && var0x.method_5864() == class_1299.field_6053
         )) {
            double var10 = var9.method_5829().method_1005().method_1025(var4.method_1005());
            if (var10 < var6) {
               var5 = var9;
               var6 = var10;
            }
         }

         if (var5 != null) {
            return new com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var5, var5.method_5829(), var5.method_18798());
         } else {
            return var3 ? new com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(null, var4, class_243.field_1353) : null;
         }
      } else {
         return null;
      }
   }

   private static class_243 bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2,
      int var3,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var4
   ) {
      float var5 = class_1753.method_7722(var3);
      if (var5 < 0.1F) {
         return null;
      } else {
         class_243 var6 = var1.method_33571();
         class_243 var7 = buyqnnfipfccvsmjvwp(var1);
         class_238 var8 = var2.bounds;
         class_243 var9 = var8.method_1005();

         for (double var13 : blplgczzfnlivdtcmia) {
            class_243 var15 = new class_243(var9.field_1352, var8.field_1322 + (var8.field_1325 - var8.field_1322) * var13, var9.field_1350);
            bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var16 = bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv(
               bzkstwxwvmfnbzwwxya(var7),
               bzkstwxwvmfnbzwwxya(var15),
               bzkstwxwvmfnbzwwxya(var2.motion),
               bzkstwxwvmfnbzwwxya(btaykxshdwqketntxcm(var1)),
               var5 * 3.0F,
               1.0
            );
            if (var16 != null && !(var16.pitch() < 0.0F) && !(var16.flightTicks() > 20.0)) {
               class_243 var17 = bjbuqboszjjecjhwvtr.bhlnjkjecynkkuuajfo(var16.yaw(), var16.pitch()).method_1029();
               if (bkctflqpmnptkckehdv(var0, var1, var2, var17, var3, var4)) {
                  return var6.method_1019(var17.method_1021(Math.max(2.0, var6.method_1022(var9))));
               }
            }
         }

         return null;
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2,
      class_243 var3,
      int var4,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var5
   ) {
      float var6 = class_1753.method_7722(var4 - 1);
      float var7 = class_1753.method_7722(var4);
      return !(var6 < 0.1F) && bkctflqpmnptkckehdv(var0, var1, var2, var3, (double)(var7 * 3.0F), var5)
         ? var6 == var7 || bkctflqpmnptkckehdv(var0, var1, var2, var3, (double)(var6 * 3.0F), var5)
         : false;
   }

   private static class_243 buyqnnfipfccvsmjvwp(class_746 var0) {
      return var0.method_33571().method_1031(0.0, -0.1F, 0.0);
   }

   private static class_243 btaykxshdwqketntxcm(class_746 var0) {
      class_243 var1 = var0.method_60478();
      return new class_243(var1.field_1352, var0.method_24828() ? 0.0 : var1.field_1351, var1.field_1350);
   }

   private static bbcnwnsagshdshpfueg.benumylyzzmtucdkghr bzkstwxwvmfnbzwwxya(class_243 var0) {
      return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static boolean bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2,
      class_243 var3,
      double var4,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var6
   ) {
      class_243 var7 = buyqnnfipfccvsmjvwp(var1);
      class_243 var8 = var3.method_1021(var4).method_1019(btaykxshdwqketntxcm(var1));
      if (bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var8) && bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var2.motion) && !(var8.method_1027() > 64.0)) {
         class_238 var9 = var2.bounds;
         double var10 = 0.5 * Math.min(Math.min(var9.field_1320 - var9.field_1323, var9.field_1324 - var9.field_1321), var9.field_1325 - var9.field_1322);
         double var12 = 0.0125;
         double var14 = var4 * 0.0172275;

         for (int var16 = 0; var16 < 20; var16++) {
            class_243 var17 = var7.method_1019(var8);
            var12 += var14;
            if (var12 >= var10) {
               return false;
            }

            double var18 = bkctflqpmnptkckehdv(var2, var7, var17, var16, var12);
            class_243 var20 = var18 < 0.0 ? var17 : var7.method_1019(var17.method_1020(var7).method_1021(var18));
            if (bkctflqpmnptkckehdv(var0, var1, var2, var7, var20, var12, var16, var6)) {
               return false;
            }

            if (var18 >= 0.0) {
               return true;
            }

            var7 = var17;
            var8 = var8.method_1021(0.99F).method_1031(0.0, -0.05, 0.0);
            var14 *= 0.99F;
         }

         return false;
      } else {
         return false;
      }
   }

   private static double bkctflqpmnptkckehdv(
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var0, class_243 var1, class_243 var2, int var3, double var4
   ) {
      class_238 var6 = var0.bounds.method_1014(-var4);
      class_243 var7 = var1.method_1020(var0.motion.method_1021(var3));
      class_243 var8 = var2.method_1020(var0.motion.method_1021(var3 + 1));
      if (var6.method_1006(var7)) {
         return 0.0;
      } else {
         class_243 var9 = (class_243)var6.method_992(var7, var8).orElse(null);
         return var9 == null ? -1.0 : Math.min(1.0, var7.method_1022(var9) / var7.method_1022(var8));
      }
   }

   private static boolean bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var2,
      class_243 var3,
      class_243 var4,
      double var5,
      int var7,
      com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var8
   ) {
      class_238 var9 = new class_238(var3, var4).method_1014(var5);
      if (var8 != null) {
         class_2338 var10 = var8.position;

         for (class_238 var12 : var8.shape.method_1090()) {
            if (bsxubcxqdnuuobulofm(var12.method_989(var10.method_10263(), var10.method_10264(), var10.method_10260()).method_1014(var5), var3, var4)) {
               return true;
            }
         }
      }

      for (class_2338 var17 : class_2338.method_10094(
         (int)Math.floor(var9.field_1323),
         (int)Math.floor(var9.field_1322),
         (int)Math.floor(var9.field_1321),
         (int)Math.floor(var9.field_1320),
         (int)Math.floor(var9.field_1325),
         (int)Math.floor(var9.field_1324)
      )) {
         if (!var0.method_22340(var17)) {
            return true;
         }

         class_3610 var19 = var0.method_8316(var17);
         if (!var19.method_15769()
            && bsxubcxqdnuuobulofm(
               new class_238(
                     var17.method_10263(),
                     var17.method_10264(),
                     var17.method_10260(),
                     var17.method_10263() + 1,
                     var17.method_10264() + var19.method_15763(var0, var17),
                     var17.method_10260() + 1
                  )
                  .method_1014(var5),
               var3,
               var4
            )) {
            return true;
         }
      }

      for (class_265 var18 : var0.method_20812(null, var9)) {
         for (class_238 var13 : var18.method_1090()) {
            if (bsxubcxqdnuuobulofm(var13.method_1014(var5), var3, var4)) {
               return true;
            }
         }
      }

      double var16 = Math.clamp((var7 - 1) / 20.0, 0.0, 0.3);

      for (class_1297 var22 : var0.method_8333(var1, var9.method_1014(var16), var1x -> var1x != var2.entity && !var1x.field_5960 && var1x.method_49108())) {
         if (bsxubcxqdnuuobulofm(var22.method_5829().method_1014(var5 + var16), var3, var4)) {
            return true;
         }
      }

      return false;
   }

   private static boolean bsxubcxqdnuuobulofm(class_238 var0, class_243 var1, class_243 var2) {
      return var0.method_1006(var1) || var0.method_1006(var2) || var0.method_992(var1, var2).isPresent();
   }

   private record benumylyzzmtucdkghr(class_2338 position, class_265 shape) {
   }

   private record bkctflqpmnptkckehdv(class_1297 entity, class_238 bounds, class_243 motion) {
   }
}
