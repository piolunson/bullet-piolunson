package com.bulletclient.client.util.cart;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1303;
import net.minecraft.class_1309;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1665;
import net.minecraft.class_1753;
import net.minecraft.class_1802;
import net.minecraft.class_1922;
import net.minecraft.class_2241;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2358;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2768;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bhxqotgssmnhsolyerz {
   private static final class_2350[] bofbcadyzfvvbcimxna = new class_2350[]{
      class_2350.field_11043, class_2350.field_11034, class_2350.field_11035, class_2350.field_11039
   };
   private static final class_2350[] bxcfcwtaxxgnklgvpnt = new class_2350[]{
      class_2350.field_11033, class_2350.field_11036, class_2350.field_11039, class_2350.field_11034, class_2350.field_11035, class_2350.field_11043
   };

   private bhxqotgssmnhsolyerz() {
   }

   public static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_243 var2, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var3, bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var4
   ) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && bsnsgoscledcgljnroo(var2) && !(var2.method_1027() < 1.0E-12) && var3 != null && var4 != null) {
         class_243 var5 = var1.method_33571();
         class_243 var6 = var2.method_1029();
         int var7 = (int)Math.ceil(var1.method_55754()) + 1;
         class_2338 var8 = var1.method_24515();
         ArrayList var9 = new ArrayList();
         int var10 = Math.max(var0.method_31607(), var8.method_10264() - var7);
         int var11 = Math.min(var0.method_31600() - 1, var8.method_10264() + var7);

         for (class_2338 var13 : class_2338.method_10094(
            var8.method_10263() - var7, var10, var8.method_10260() - var7, var8.method_10263() + var7, var11, var8.method_10260() + var7
         )) {
            if (var0.method_22340(var13)
               && bvvjsfohvxmiundfxqx(var1, class_243.method_24953(var13))
               && bgwhwihbukxgcmfkmlw(var0, var13).method_1005().method_1020(var5).method_1026(var6) > 0.5) {
               var9.add(var13.method_10062());
            }
         }

         var9.sort(Comparator.comparingDouble(var3x -> benumylyzzmtucdkghr(bgwhwihbukxgcmfkmlw(var0, var3x).method_1005(), var5, var6)));

         for (class_2338 var16 : var9) {
            bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var14 = bkctflqpmnptkckehdv(var0, var1, var16, var5, var6, var3, var4, null);
            if (var14 != null) {
               return var14;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_239 var2, bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr var3, bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var4
   ) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && var2 instanceof class_3965 var5 && var2.method_17783() == class_240.field_1332 && var3 != null && var4 != null) {
         class_2338 var6 = var5.method_17777();
         if (var0.method_22340(var6) && bvvjsfohvxmiundfxqx(var1, var5.method_17784())) {
            class_2680 var7 = var0.method_8320(var6);
            class_2338 var8 = !(var7.method_26204() instanceof class_2241) && !var7.method_45474() ? var6.method_10093(var5.method_17780()) : var6;
            return !var0.method_22340(var8) ? null : bkctflqpmnptkckehdv(var0, var1, List.of(var8), var3, var4, null);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_239 var2, class_243 var3, boolean var4, boolean var5, bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var6
   ) {
      if (bfxqezogxjgsojjjzvw(var0, var1)
         && var6 != null
         && var2 != null
         && var2.method_17783() != class_240.field_1331
         && (var4 || var5)
         && bfxqezogxjgsojjjzvw(var1, var3)) {
         if (var2 instanceof class_3965 var7 && var2.method_17783() == class_240.field_1332) {
            if (!benumylyzzmtucdkghr(var1, var3, var7.method_17784())) {
               return null;
            }

            if (bvvjsfohvxmiundfxqx(var1, var7.method_17784())) {
               return bkctflqpmnptkckehdv(var0, var1, var7, var3, var4, var5, var6);
            }
         }

         class_243 var23 = var1.method_33571();
         double var8 = var1.method_55754();
         if (Double.isFinite(var8) && !(var8 <= 0.0)) {
            class_3965 var10 = var0.method_17742(
               new class_3959(var23, var23.method_1019(var1.method_5828(1.0F).method_1021(var8)), class_3960.field_17559, class_242.field_1348, var1)
            );
            if (var10.method_17783() == class_240.field_1332) {
               return bkctflqpmnptkckehdv(var0, var1, var10, var3, var4, var5, var6);
            } else {
               class_243 var11 = new class_243(var3.field_1352, 0.0, var3.field_1350).method_1029();
               int var12 = (int)Math.floor(var23.field_1352);
               int var13 = (int)Math.floor(var23.field_1350);
               int var14 = (int)Math.floor(var23.field_1352 + var11.field_1352 * var8);
               int var15 = (int)Math.floor(var23.field_1350 + var11.field_1350 * var8);
               int var16 = (int)Math.signum(var11.field_1352);
               int var17 = (int)Math.signum(var11.field_1350);

               while (var14 != var12 || var15 != var13) {
                  class_243 var18 = new class_243(var14 + 0.5, var23.field_1351, var15 + 0.5);
                  if (var0.method_22340(class_2338.method_49638(var18))) {
                     class_3965 var19 = var0.method_17742(
                        new class_3959(var18, var18.method_1031(0.0, -var8, 0.0), class_3960.field_17559, class_242.field_1348, var1)
                     );
                     if (var19.method_17783() == class_240.field_1332) {
                        bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var20 = bkctflqpmnptkckehdv(var0, var1, var19, var3, var4, var5, var6);
                        if (var20 != null) {
                           return var20;
                        }
                     }
                  }

                  double var24 = var14 == var12 ? Double.NEGATIVE_INFINITY : ((var16 > 0 ? var14 : var14 + 1.0) - var23.field_1352) / var11.field_1352;
                  double var21 = var15 == var13 ? Double.NEGATIVE_INFINITY : ((var17 > 0 ? var15 : var15 + 1.0) - var23.field_1350) / var11.field_1350;
                  if (var24 >= var21) {
                     var14 -= var16;
                  }

                  if (var21 >= var24) {
                     var15 -= var17;
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_3965 var2, class_243 var3, boolean var4, boolean var5, bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var6
   ) {
      class_2338 var7 = var2.method_17777();
      if (var0.method_22340(var7) && benumylyzzmtucdkghr(var1, var3, var2.method_17784())) {
         class_2680 var8 = var0.method_8320(var7);
         class_2338 var9 = !(var8.method_26204() instanceof class_2241) && !var8.method_45474() ? var7.method_10093(var2.method_17780()) : var7;
         bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var10 = bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv.ALL;
         class_3965 var11 = bkctflqpmnptkckehdv(var0, var1, var9, var10, var6, var3);
         if (var11 == null) {
            return null;
         } else {
            class_243 var12 = var1.method_33571();
            if (var4) {
               bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var13 = bkctflqpmnptkckehdv(var0, var1, var11, var12, var3, var10, var6, null, var3);
               if (var13 != null) {
                  return var13;
               }
            }

            if (!var5) {
               return null;
            } else {
               class_238 var15 = bgwhwihbukxgcmfkmlw(var0, var9);
               class_243 var14 = var15.method_1005();
               return benumylyzzmtucdkghr(var1, var3, var14) && bkctflqpmnptkckehdv(var0, var1, var14) && !bkctflqpmnptkckehdv(var0, var1, var12, var14, var15)
                  ? new bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq(bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW, var9, null, var11, var14)
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   public static boolean bfxqezogxjgsojjjzvw(class_746 var0, class_243 var1) {
      if (var0 == null) {
         return false;
      } else {
         class_243 var2 = var0.method_5828(1.0F);
         return bsnsgoscledcgljnroo(var2) && var2.field_1351 <= 0.0 && bfxqezogxjgsojjjzvw(var1, var2.field_1352, var2.field_1350);
      }
   }

   public static boolean benumylyzzmtucdkghr(class_746 var0, class_243 var1, class_243 var2) {
      if (var0 != null && bsnsgoscledcgljnroo(var2)) {
         class_243 var3 = var0.method_33571();
         return bsnsgoscledcgljnroo(var3)
            && var2.field_1351 <= var3.field_1351
            && (Math.floor(var2.field_1352) != Math.floor(var3.field_1352) || Math.floor(var2.field_1350) != Math.floor(var3.field_1350))
            && bfxqezogxjgsojjjzvw(var1, var2.field_1352 - var3.field_1352, var2.field_1350 - var3.field_1350);
      } else {
         return false;
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(class_243 var0, double var1, double var3) {
      if (!bsnsgoscledcgljnroo(var0)) {
         return false;
      } else {
         double var5 = var1 * var0.field_1352 + var3 * var0.field_1350;
         return var5 > 1.0E-6 && Math.abs(var1 * var0.field_1350 - var3 * var0.field_1352) <= var5 + 1.0E-8;
      }
   }

   public static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      class_243 var2,
      double var3,
      bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr var5,
      class_1297 var6,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var7
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var6, var7, 2, 1);
   }

   public static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_1309 var2, double var3, bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr var5, bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var6
   ) {
      if (var2 == null) {
         return null;
      } else {
         int var7 = (int)Math.ceil(Math.clamp(var3, 1.0, 3.0));
         return bkctflqpmnptkckehdv(var0, var1, var2.method_73189(), var3, var5, var2, var6, var7, var7);
      }
   }

   private static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      class_243 var2,
      double var3,
      bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr var5,
      class_1297 var6,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var7,
      int var8,
      int var9
   ) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && bsnsgoscledcgljnroo(var2) && Double.isFinite(var3) && !(var3 < 0.0) && var5 != null && var7 != null) {
         class_2338 var10 = class_2338.method_49638(var2);
         double var11 = var3 * var3;
         ArrayList var13 = new ArrayList();

         for (class_2338 var15 : class_2338.method_10097(var10.method_10069(-var8, -var9, -var8), var10.method_10069(var8, var9, var8))) {
            if (var0.method_22340(var15) && bqvfnbleutdmpguxhqn(var15, var0.method_8320(var15)).method_1025(var2) <= var11) {
               var13.add(var15.method_10062());
            }
         }

         var13.sort(Comparator.comparingDouble(var2x -> bqvfnbleutdmpguxhqn(var2x, var0.method_8320(var2x)).method_1025(var2)));
         if (var6 != null) {
            bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var16 = bkctflqpmnptkckehdv(var0, var1, var13, var5, var7, var6.method_5829());
            if (var16 != null) {
               return var16;
            }
         }

         return bkctflqpmnptkckehdv(var0, var1, var13, var5, var7, null);
      } else {
         return null;
      }
   }

   private static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      List<class_2338> var2,
      bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr var3,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var4,
      class_238 var5
   ) {
      class_243 var6 = var1.method_33571();
      class_238 var7 = var5 == null ? null : var5.method_1014(0.4);

      for (class_2338 var9 : var2) {
         class_238 var10 = bgwhwihbukxgcmfkmlw(var0, var9);
         if (var5 == null || !var10.method_1009(0.2, 0.0, 0.2).method_994(var5)) {
            if (var3 == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW) {
               bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var11 = bkctflqpmnptkckehdv(
                  var0, var1, var9, var6, var10.method_1005().method_1020(var6).method_1029(), bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv.ALL, var4, var7
               );
               if (var11 != null) {
                  return var11;
               }
            } else {
               class_3965 var13 = bkctflqpmnptkckehdv(var0, var1, var9, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv.ALL, var4);
               if (var13 != null) {
                  class_243 var12 = var10.method_1005();
                  if (bkctflqpmnptkckehdv(var0, var1, var12) && !bgwhwihbukxgcmfkmlw(var7, var6, var12) && !bkctflqpmnptkckehdv(var0, var1, var6, var12, var10)
                     )
                   {
                     return new bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq(var3, var9, null, var13, var12);
                  }
               }
            }
         }
      }

      return null;
   }

   private static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      class_2338 var2,
      class_243 var3,
      class_243 var4,
      bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var5,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var6,
      class_238 var7
   ) {
      class_3965 var8 = bkctflqpmnptkckehdv(var0, var1, var2, var5, var6);
      return var8 == null ? null : bkctflqpmnptkckehdv(var0, var1, var8, var3, var4, var5, var6, var7, null);
   }

   private static bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      class_3965 var2,
      class_243 var3,
      class_243 var4,
      bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var5,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var6,
      class_238 var7,
      class_243 var8
   ) {
      class_2338 var9 = var2.method_17777();
      class_238 var10 = bgwhwihbukxgcmfkmlw(var0, var9);
      bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var11 = null;
      double var12 = Double.MAX_VALUE;

      for (class_2350 var17 : bofbcadyzfvvbcimxna) {
         class_2338 var18 = var9.method_10093(var17);
         if ((var8 == null || benumylyzzmtucdkghr(var1, var8, class_243.method_24953(var18)))
            && var0.method_22340(var18)
            && !bfxqezogxjgsojjjzvw(var0, var1, var18)) {
            boolean var19 = var0.method_8320(var18).method_26204() instanceof class_2358;
            if (!var19) {
               if (!var5.fire() || !var6.flint()) {
                  continue;
               }

               class_3965 var20 = benumylyzzmtucdkghr(var0, var1, var18);
               if (var20 == null || var8 != null && !benumylyzzmtucdkghr(var1, var8, var20.method_17784())) {
                  continue;
               }
            }

            class_243 var23 = bkctflqpmnptkckehdv(var0, var1, var10, var18, var7);
            if (var23 != null && (var8 == null || benumylyzzmtucdkghr(var1, var8, var23))) {
               double var21 = benumylyzzmtucdkghr(class_243.method_24953(var18), var3, var4);
               if (var21 < var12) {
                  var12 = var21;
                  var11 = new bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq(bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW, var9, var18, var2, var23);
               }
            }
         }
      }

      return var11;
   }

   private static class_3965 bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_2338 var2, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var3, bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var4
   ) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, null);
   }

   private static class_3965 bkctflqpmnptkckehdv(
      class_638 var0,
      class_746 var1,
      class_2338 var2,
      bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var3,
      bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv var4,
      class_243 var5
   ) {
      if (!var0.method_22340(var2)) {
         return null;
      } else {
         class_243 var6 = botfyukitwjxupepajb(var2);
         if (var5 == null) {
            if (!bvvjsfohvxmiundfxqx(var1, class_243.method_24953(var2))) {
               return null;
            }
         } else {
            class_243 var7 = var1.method_33571();
            if (!bvvjsfohvxmiundfxqx(var1, var6)) {
               var6 = new class_243(
                  Math.clamp(var7.field_1352, var2.method_10263() + 0.01, var2.method_10263() + 0.99),
                  var6.field_1351,
                  Math.clamp(var7.field_1350, var2.method_10260() + 0.01, var2.method_10260() + 0.99)
               );
            }

            if (!bvvjsfohvxmiundfxqx(var1, var6) || !benumylyzzmtucdkghr(var1, var5, var6)) {
               return null;
            }

            class_3965 var8 = var0.method_17742(new class_3959(var7, var6, class_3960.field_17559, class_242.field_1348, var1));
            if (var8.method_17783() == class_240.field_1332 && !var2.equals(var8.method_17777())) {
               return null;
            }
         }

         if (!bvvjsfohvxmiundfxqx(var0, var1, var2) && !bfxqezogxjgsojjjzvw(var0, var1, var2)) {
            if (!(var0.method_8320(var2).method_26204() instanceof class_2241)) {
               if (!var3.rail() || !var4.rail()) {
                  return null;
               }

               class_3965 var9 = var5 == null ? bkctflqpmnptkckehdv(var0, var1, var2) : bkctflqpmnptkckehdv(var0, var1, var2, var5);
               if (var9 == null) {
                  return null;
               }
            }

            return new class_3965(var6, class_2350.field_11036, var2.method_10062(), false);
         } else {
            return null;
         }
      }
   }

   public static class_243 botfyukitwjxupepajb(class_2338 var0) {
      return class_243.method_24953(var0).method_1031(0.0, -0.4375, 0.0);
   }

   public static class_3965 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_2338 var2) {
      return benumylyzzmtucdkghr(var0, var1, var2, class_2246.field_10167);
   }

   public static class_3965 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_2338 var2, class_243 var3) {
      return !bsnsgoscledcgljnroo(var3) ? null : bkctflqpmnptkckehdv(var0, var1, var2, class_2246.field_10167, var3);
   }

   public static class_3965 benumylyzzmtucdkghr(class_638 var0, class_746 var1, class_2338 var2) {
      return benumylyzzmtucdkghr(var0, var1, var2, class_2246.field_10036);
   }

   public static class_3965 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_2338 var2, class_2248 var3) {
      return benumylyzzmtucdkghr(var0, var1, var2, var3);
   }

   private static class_3965 benumylyzzmtucdkghr(class_638 var0, class_746 var1, class_2338 var2, class_2248 var3) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, null);
   }

   private static class_3965 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_2338 var2, class_2248 var3, class_243 var4) {
      if (bfxqezogxjgsojjjzvw(var0, var1)
         && var2 != null
         && var0.method_22340(var2)
         && var0.method_8320(var2).method_45474()
         && var3.method_9564().method_26184(var0, var2)
         && !bfxqezogxjgsojjjzvw(var0, var1, var2)) {
         class_243 var5 = var1.method_33571();
         class_243 var6 = var1.method_5828(1.0F).method_1029();
         class_3965 var7 = null;
         double var8 = Double.MAX_VALUE;

         for (class_2350 var13 : bxcfcwtaxxgnklgvpnt) {
            class_2338 var14 = var2.method_10093(var13);
            if (var0.method_22340(var14) && !var0.method_8320(var14).method_45474()) {
               class_2350 var15 = var13.method_10153();
               class_243 var16 = new class_243(var15.method_10148(), var15.method_10164(), var15.method_10165());
               int var17 = 225 + (var4 == null ? 0 : 1);

               for (int var18 = -1; var18 < var17; var18++) {
                  double var19 = var18 < 0 ? 0.5 : 0.15 + 0.7 * ((var18 / 15 + 0.5) / 15.0);
                  double var21 = var18 < 0 ? 0.5 : 0.15 + 0.7 * ((var18 % 15 + 0.5) / 15.0);
                  class_243 var23 = var18 == 225 ? bkctflqpmnptkckehdv(var14, var15, var5) : bkctflqpmnptkckehdv(var14, var15, var19, var21);
                  if ((var4 == null || benumylyzzmtucdkghr(var1, var4, var23))
                     && bvvjsfohvxmiundfxqx(var1, var23)
                     && !(var23.method_1020(var5).method_1026(var16) > 1.0E-9)) {
                     class_243 var24 = var23.method_1020(var5);
                     double var25 = var24.method_1026(var6);
                     double var27 = Math.max(0.0, var24.method_1027() - var25 * var25);
                     if (!(var27 >= var8)) {
                        class_243 var29 = var23.method_1020(var16.method_1021(0.001));
                        class_3965 var30 = var0.method_17742(new class_3959(var5, var29, class_3960.field_17559, class_242.field_1348, var1) {
                           public class_265 method_17748(class_2680 var1, class_1922 var2x, class_2338 var3x) {
                              return var1.method_45474() ? class_259.method_1073() : super.method_17748(var1, var2x, var3x);
                           }
                        });
                        if (var30.method_17783() == class_240.field_1332
                           && var30.method_17777().equals(var14)
                           && var30.method_17780() == var15
                           && bvvjsfohvxmiundfxqx(var1, var30.method_17784())
                           && (var4 == null || benumylyzzmtucdkghr(var1, var4, var30.method_17784()))) {
                           var8 = var27;
                           var7 = var30;
                        }
                     }
                  }
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private static class_243 bkctflqpmnptkckehdv(class_2338 var0, class_2350 var1, class_243 var2) {
      double var3 = Math.clamp(var2.field_1352 - var0.method_10263(), 0.01, 0.99);
      double var5 = Math.clamp(var2.field_1351 - var0.method_10264(), 0.01, 0.99);
      double var7 = Math.clamp(var2.field_1350 - var0.method_10260(), 0.01, 0.99);

      return switch (var1) {
         case field_11036, field_11033 -> bkctflqpmnptkckehdv(var0, var1, var3, var7);
         case field_11043, field_11035 -> bkctflqpmnptkckehdv(var0, var1, var3, var5);
         case field_11039, field_11034 -> bkctflqpmnptkckehdv(var0, var1, var5, var7);
         default -> throw new MatchException(null, null);
      };
   }

   private static class_243 bkctflqpmnptkckehdv(class_2338 var0, class_2350 var1, double var2, double var4) {
      return switch (var1) {
         case field_11036 -> new class_243(var0.method_10263() + var2, var0.method_10264() + 1, var0.method_10260() + var4);
         case field_11033 -> new class_243(var0.method_10263() + var2, var0.method_10264(), var0.method_10260() + var4);
         case field_11043 -> new class_243(var0.method_10263() + var2, var0.method_10264() + var4, var0.method_10260());
         case field_11035 -> new class_243(var0.method_10263() + var2, var0.method_10264() + var4, var0.method_10260() + 1);
         case field_11039 -> new class_243(var0.method_10263(), var0.method_10264() + var2, var0.method_10260() + var4);
         case field_11034 -> new class_243(var0.method_10263() + 1, var0.method_10264() + var2, var0.method_10260() + var4);
         default -> throw new MatchException(null, null);
      };
   }

   private static class_243 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_238 var2, class_2338 var3, class_238 var4) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, null, null);
   }

   private static class_243 bkctflqpmnptkckehdv(
      class_638 var0, class_746 var1, class_238 var2, class_2338 var3, class_238 var4, class_2338 var5, class_265 var6
   ) {
      class_243 var7 = var1.method_33571();
      class_243 var8 = var7.method_1031(0.0, -0.1F, 0.0);
      class_238 var9 = new class_238(var3).method_1014(0.025);
      class_238 var10 = var2.method_1014(1.0E-6);

      for (double var14 : new double[]{0.5, 0.85, 0.15}) {
         for (double var19 : new double[]{0.5, 0.15, 0.85}) {
            for (double var24 : new double[]{0.5, 0.15, 0.85}) {
               class_243 var26 = new class_243(
                  btaomodwytqnozbssan(var19, var2.field_1323, var2.field_1320),
                  btaomodwytqnozbssan(var14, var2.field_1322, var2.field_1325),
                  btaomodwytqnozbssan(var24, var2.field_1321, var2.field_1324)
               );
               class_243 var27 = var26.method_1020(var8);
               float var28 = (float)(Math.toDegrees(Math.atan2(var27.field_1350, var27.field_1352)) - 90.0);
               float var29 = (float)(-Math.toDegrees(Math.atan2(var27.field_1351, Math.hypot(var27.field_1352, var27.field_1350))));
               class_243 var30 = bjbuqboszjjecjhwvtr.bhlnjkjecynkkuuajfo(var28, var29);
               bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var31 = bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr(var1, var28, var29);
               bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var32 = bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var0, var1, var31.origin(), var31.velocity(), 10);
               boolean var33 = false;
               List var34 = var32.path();

               for (int var35 = 1; var35 < var34.size(); var35++) {
                  class_243 var36 = (class_243)var34.get(var35 - 1);
                  class_243 var37 = (class_243)var34.get(var35);
                  class_243 var38 = var10.method_1006(var36) ? var36 : (class_243)var10.method_992(var36, var37).orElse(null);
                  class_243 var39 = var38 == null ? var37 : var38;
                  if (bgwhwihbukxgcmfkmlw(var4, var36, var39) || var6 != null && var6.method_1092(var36, var39, var5) != null) {
                     break;
                  }

                  var33 |= var9.method_1006(var36) || var9.method_992(var36, var39).isPresent();
                  if (var38 != null) {
                     if (var33) {
                        return var7.method_1019(var30.method_1021(var7.method_1022(var38)));
                     }
                     break;
                  }
               }
            }
         }
      }

      return null;
   }

   public static class_243 bkctflqpmnptkckehdv(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2, class_1297 var3) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && var2 != null && var2.fire() != null) {
         class_238 var4 = var3 == null ? null : var3.method_5829().method_1014(0.4);

         for (class_1297 var6 : var0.method_8333(var1, new class_238(var2.rail()), var0x -> var0x.method_5864() == class_1299.field_6053)) {
            class_243 var7 = bkctflqpmnptkckehdv(var0, var1, var6.method_5829(), var2.fire(), var4);
            if (var7 != null) {
               return var7;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static boolean benumylyzzmtucdkghr(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2, class_2338 var3, class_2680 var4) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && var2 != null && var3 != null && var4 != null && var0.method_22340(var3)) {
         class_265 var5 = var4.method_26220(var0, var3);
         if (var5.method_1110()) {
            return true;
         } else {
            class_243 var6 = var1.method_33571();
            if (var2.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW) {
               return var5.method_1092(var6, var2.shot(), var3) == null;
            } else {
               class_3965 var7 = var2.fire() != null && !(var0.method_8320(var2.fire()).method_26204() instanceof class_2358)
                  ? benumylyzzmtucdkghr(var0, var1, var2.fire())
                  : null;
               if (var7 != null && var5.method_1092(var6, var7.method_17784(), var3) != null) {
                  return false;
               } else {
                  for (class_1297 var9 : var0.method_8333(var1, new class_238(var2.rail()), var0x -> var0x.method_5864() == class_1299.field_6053)) {
                     if (bkctflqpmnptkckehdv(var0, var1, var9.method_5829(), var2.fire(), null, var3, var5) != null) {
                        return true;
                     }
                  }

                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   public static boolean bfxqezogxjgsojjjzvw(class_638 var0, class_746 var1, bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var2) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && var2 != null && var1.method_6115() && var1.method_6030().method_31574(class_1802.field_8102)) {
         float var3 = class_1753.method_7722(var1.method_6048());
         if (var3 < 0.1F) {
            return false;
         } else {
            float var4 = var1.method_36454();
            float var5 = var1.method_36455();
            bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var6 = bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var1, var3, var4, var5);
            bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var7 = bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(var0, var1, var6.origin(), var6.velocity(), 300);
            class_1297 var8 = var7.entityHit();
            return var8 != null
               && var8.method_5864() == class_1299.field_6053
               && var8.method_5829().method_994(new class_238(var2.rail()).method_1009(0.15, 0.35, 0.15));
         }
      } else {
         return false;
      }
   }

   public static double benumylyzzmtucdkghr(class_243 var0, class_243 var1, class_243 var2) {
      class_243 var3 = var0.method_1020(var1);
      double var4 = var3.method_1026(var2);
      return var4 <= 0.0 ? Double.MAX_VALUE : Math.max(0.0, var3.method_1027() - var4 * var4) * 100.0 + var4 * 0.01;
   }

   public static boolean bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_243 var2) {
      if (bfxqezogxjgsojjjzvw(var0, var1) && bsnsgoscledcgljnroo(var2) && var0.method_22340(class_2338.method_49638(var2))) {
         class_3965 var3 = var0.method_17742(new class_3959(var1.method_33571(), var2, class_3960.field_17559, class_242.field_1348, var1));
         return var3.method_17783() == class_240.field_1333 || var3.method_17784().method_1025(var2) <= 0.25;
      } else {
         return false;
      }
   }

   private static boolean bkctflqpmnptkckehdv(class_638 var0, class_746 var1, class_243 var2, class_243 var3, class_238 var4) {
      class_238 var5 = var4.method_1014(0.3);
      class_243 var6 = var5.method_1006(var2) ? var2 : (class_243)var5.method_992(var2, var3).orElse(null);
      double var7 = var6 == null ? 0.0 : var2.method_1025(var6);

      for (class_1297 var10 : var0.method_8333(var1, new class_238(var2, var3).method_1014(0.3), var0x -> var0x instanceof class_1309)) {
         class_238 var11 = var10.method_5829().method_1014(0.3);
         class_243 var12 = var11.method_1006(var2) ? var2 : (class_243)var11.method_992(var2, var3).orElse(null);
         if (var12 != null && var2.method_1025(var12) < var7) {
            return true;
         }
      }

      return false;
   }

   private static boolean bfxqezogxjgsojjjzvw(class_638 var0, class_746 var1, class_2338 var2) {
      return !var0.method_8333(
            var1, new class_238(var2), var0x -> !(var0x instanceof class_1542) && !(var0x instanceof class_1303) && !(var0x instanceof class_1665)
         )
         .isEmpty();
   }

   private static boolean bgwhwihbukxgcmfkmlw(class_238 var0, class_243 var1, class_243 var2) {
      return var0 != null && (var0.method_1006(var1) || var0.method_992(var1, var2).isPresent());
   }

   private static double btaomodwytqnozbssan(double var0, double var2, double var4) {
      return var2 + var0 * (var4 - var2);
   }

   private static boolean bfxqezogxjgsojjjzvw(class_638 var0, class_746 var1) {
      return var0 != null && var1 != null && var1.method_73183() == var0 && var1.method_5805();
   }

   public static class_243 bqvfnbleutdmpguxhqn(class_2338 var0, class_2680 var1) {
      class_2768 var2 = var1.method_26204() instanceof class_2241 var3 ? (class_2768)var1.method_11654(var3.method_9474()) : null;
      boolean var5 = var2 == class_2768.field_12667 || var2 == class_2768.field_12666 || var2 == class_2768.field_12670 || var2 == class_2768.field_12668;
      return class_243.method_24955(var0).method_1031(0.0, var5 ? 0.5625 : 0.0625, 0.0);
   }

   public static class_238 bgwhwihbukxgcmfkmlw(class_638 var0, class_2338 var1) {
      return class_1299.field_6053.method_18386().method_30757(bqvfnbleutdmpguxhqn(var1, var0.method_8320(var1)));
   }

   public static boolean bvvjsfohvxmiundfxqx(class_638 var0, class_746 var1, class_2338 var2) {
      return bgwhwihbukxgcmfkmlw(var0, var2).method_994(var1.method_5829());
   }

   public static boolean bvvjsfohvxmiundfxqx(class_746 var0, class_243 var1) {
      double var2 = var0.method_55754();
      return bsnsgoscledcgljnroo(var1) && Double.isFinite(var2) && var2 >= 0.0 && var0.method_33571().method_1025(var1) <= var2 * var2;
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, class_243 var1, float var2, float var3) {
      return bkctflqpmnptkckehdv(var0.method_33571(), var1, var2, var3);
   }

   public static boolean bkctflqpmnptkckehdv(class_243 var0, class_243 var1, float var2, float var3) {
      if (bsnsgoscledcgljnroo(var0) && bsnsgoscledcgljnroo(var1) && Float.isFinite(var2) && Float.isFinite(var3)) {
         class_243 var4 = var1.method_1020(var0);
         double var5 = Math.hypot(var4.field_1352, var4.field_1350);
         float var7 = (float)Math.toDegrees(Math.atan2(var4.field_1350, var4.field_1352)) - 90.0F;
         float var8 = (float)(-Math.toDegrees(Math.atan2(var4.field_1351, var5)));
         return Math.hypot(bebkbgiicfwcoxzhjvh(var7 - var2), bebkbgiicfwcoxzhjvh(var8 - var3)) <= 2.0;
      } else {
         return false;
      }
   }

   private static float bebkbgiicfwcoxzhjvh(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   public static boolean bkctflqpmnptkckehdv(class_746 var0, class_1657 var1, Predicate<class_1657> var2) {
      return var1 != null
         && var1 != var0
         && var1.method_5805()
         && !var1.method_29504()
         && !var1.method_7325()
         && !var1.method_5655()
         && !var1.method_31549().field_7480
         && var2.test(var1);
   }

   public static boolean bsnsgoscledcgljnroo(class_243 var0) {
      return var0 != null && Double.isFinite(var0.field_1352) && Double.isFinite(var0.field_1351) && Double.isFinite(var0.field_1350);
   }

   public record bkctflqpmnptkckehdv(boolean rail, boolean flint) {
   }
}
