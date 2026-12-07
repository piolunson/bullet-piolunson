package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2241;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2442;
import net.minecraft.class_2680;
import net.minecraft.class_2768;
import net.minecraft.class_4538;

public final class bjiyifoxqitfnmmvpoz {
   private bjiyifoxqitfnmmvpoz() {
   }

   public static boolean bkctflqpmnptkckehdv(class_4538 var0, class_2338 var1) {
      for (class_2350 var5 : new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034}) {
         for (int var6 = -1; var6 <= 1; var6++) {
            class_2338 var7 = var1.method_10093(var5).method_10069(0, var6, 0);
            if (var0.method_22340(var7) && bvdpwmeksstpuskuqac(var0.method_8320(var7)) != null) {
               return true;
            }
         }
      }

      return false;
   }

   public static class_2768 bvdpwmeksstpuskuqac(class_2680 var0) {
      if (!(var0 != null && var0.method_26204() instanceof class_2241 var1)) {
         return null;
      } else {
         return !var0.method_27852(class_2246.field_10167)
               && !var0.method_27852(class_2246.field_10025)
               && !var0.method_27852(class_2246.field_10425)
               && !var0.method_27852(class_2246.field_10546)
            ? null
            : (class_2768)var0.method_11654(var1.method_9474());
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_2680 var0, double var1, double var3) {
      return bkctflqpmnptkckehdv(bvdpwmeksstpuskuqac(var0)) && !bylqppvrivjcegolaag(var0) && Double.isFinite(var1) && Double.isFinite(var3)
         ? !var0.method_27852(class_2246.field_10425) || !(Boolean)var0.method_11654(class_2442.field_11364) || var1 == 0.0 && var3 == 0.0
         : false;
   }

   public static class_2768 benumylyzzmtucdkghr(class_4538 var0, class_2338 var1) {
      if (!var0.method_22340(var1)) {
         return null;
      } else {
         class_2680 var2 = var0.method_8320(var1);
         class_2768 var3 = bvdpwmeksstpuskuqac(var2);
         if (bkctflqpmnptkckehdv(var3) && var2.method_27852(class_2246.field_10425) && (Boolean)var2.method_11654(class_2442.field_11364)) {
            class_2350 var4 = var3 == class_2768.field_12665 ? class_2350.field_11043 : class_2350.field_11039;
            class_2350 var5 = var3 == class_2768.field_12665 ? class_2350.field_11035 : class_2350.field_11034;
            class_2338 var6 = var1.method_10093(var4);
            class_2338 var7 = var1.method_10093(var5);
            return var0.method_22340(var6) && var0.method_22340(var7) ? var3 : null;
         } else {
            return var3;
         }
      }
   }

   public static boolean bhvdvppnlbjgaonttre(class_2680 var0) {
      return var0.method_27852(class_2246.field_10425) && (Boolean)var0.method_11654(class_2442.field_11364);
   }

   public static boolean bylqppvrivjcegolaag(class_2680 var0) {
      return var0.method_27852(class_2246.field_10546) && (Boolean)var0.method_11654(class_2442.field_11364);
   }

   public static boolean bkctflqpmnptkckehdv(class_2768 var0) {
      return var0 == class_2768.field_12665 || var0 == class_2768.field_12674;
   }

   public static boolean benumylyzzmtucdkghr(class_2768 var0) {
      return var0 != null && var0.name().startsWith("ASCENDING_");
   }

   public static boolean bfxqezogxjgsojjjzvw(class_4538 var0, class_2338 var1) {
      class_2768 var2 = benumylyzzmtucdkghr(var0, var1);
      if (!bkctflqpmnptkckehdv(var2) || bylqppvrivjcegolaag(var0.method_8320(var1))) {
         return false;
      } else if (!bhvdvppnlbjgaonttre(var0.method_8320(var1))) {
         return true;
      } else {
         class_2350 var3 = var2 == class_2768.field_12665 ? class_2350.field_11043 : class_2350.field_11039;
         class_2350 var4 = var2 == class_2768.field_12665 ? class_2350.field_11035 : class_2350.field_11034;
         class_2338 var5 = var1.method_10093(var3);
         class_2338 var6 = var1.method_10093(var4);
         return !var0.method_8320(var5).method_26212(var0, var5) && !var0.method_8320(var6).method_26212(var0, var6);
      }
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1) {
      return bkctflqpmnptkckehdv(var0, var1, 0.02);
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, double var2) {
      if (var1 == null) {
         return null;
      } else {
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var4 = var1.sample().box().center();
         class_2338 var5 = bkctflqpmnptkckehdv(var0, var4.x(), var1.sample().box().min().y(), var4.z());
         class_2768 var6 = benumylyzzmtucdkghr(var0, var5);
         if (var6 == null) {
            return null;
         } else if (!bkctflqpmnptkckehdv(var6)) {
            return benumylyzzmtucdkghr(var0, var1, var2);
         } else if ((var6 != class_2768.field_12665 || !(Math.abs(var4.x() - var5.method_10263() - 0.5) > 1.0E-4))
            && (var6 != class_2768.field_12674 || !(Math.abs(var4.z() - var5.method_10260() - 0.5) > 1.0E-4))
            && (var6 != class_2768.field_12665 || !(Math.abs(var1.sample().velocity().x()) > 1.0E-5))
            && (var6 != class_2768.field_12674 || !(Math.abs(var1.sample().velocity().z()) > 1.0E-5))) {
            boolean[] var7 = new boolean[]{false};
            boolean[] var8 = new boolean[]{false};
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var9 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
               var6 == class_2768.field_12674 ? 1.0 : 0.0, 0.0, var6 == class_2768.field_12665 ? 1.0 : 0.0
            );
            bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var10 = bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(
               var1,
               var9,
               var5x -> {
                  class_2338 var6x = class_2338.method_49637(var4.x() + var5x.x(), var4.y(), var4.z() + var5x.z());
                  class_2768 var7x = benumylyzzmtucdkghr(var0, var6x);
                  if (var7x != null && var7x != var6) {
                     var8[0] = true;
                  }

                  if (var7x == var6
                     && var0.method_8316(var6x).method_15769()
                     && var0.method_8320(var6x.method_10074()).method_26206(var0, var6x.method_10074(), class_2350.field_11036)) {
                     class_2680 var8x = var0.method_8320(var6x);
                     var7[0] |= var8x.method_27852(class_2246.field_10425) || bylqppvrivjcegolaag(var8x);
                     boolean var9x = bhvdvppnlbjgaonttre(var8x);
                     int var10x = 0;
                     if (var9x) {
                        class_2350 var11x = var6 == class_2768.field_12665 ? class_2350.field_11043 : class_2350.field_11039;
                        class_2350 var12x = var6 == class_2768.field_12665 ? class_2350.field_11035 : class_2350.field_11034;
                        class_2338 var13x = var6x.method_10093(var11x);
                        class_2338 var14 = var6x.method_10093(var12x);
                        var10x = var0.method_8320(var13x).method_26212(var0, var13x) ? 1 : (var0.method_8320(var14).method_26212(var0, var14) ? -1 : 0);
                     }

                     return new bagrdiehfoleyifnkvk.bsxubcxqdnuuobulofm(var8x.method_27852(class_2246.field_10425) && !var9x, var9x, var10x);
                  } else {
                     return null;
                  }
               },
               var2
            );
            if (var10 != null) {
               for (int var11 = 0; var11 < var10.railPath().positions().size(); var11++) {
                  bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var12 = (bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var10.railPath().positions().get(var11);
                  double var13 = 0.02 + var2 * var11 + (Double)var10.railPath().errors().get(var11);

                  for (double var18 : new double[]{-var13, 0.0, var13}) {
                     for (double var23 : new double[]{-var13, 0.0, var13}) {
                        class_2338 var25 = bkctflqpmnptkckehdv(var0, var4.x() + var12.x() + var18, var1.sample().box().min().y(), var4.z() + var12.z() + var23);
                        class_2768 var26 = benumylyzzmtucdkghr(var0, var25);
                        if (var26 != null && !bkctflqpmnptkckehdv(var26)) {
                           var8[0] = true;
                        }
                     }
                  }
               }
            }

            return !var8[0] && !var7[0] ? var1 : benumylyzzmtucdkghr(var0, var1, var2);
         } else {
            return benumylyzzmtucdkghr(var0, var1, var2);
         }
      }
   }

   public static class_2338 bkctflqpmnptkckehdv(class_4538 var0, double var1, double var3, double var5) {
      class_2338 var7 = class_2338.method_49637(var1, var3, var5);
      return var0.method_22340(var7.method_10074()) && bvdpwmeksstpuskuqac(var0.method_8320(var7.method_10074())) != null ? var7.method_10074() : var7;
   }

   private static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr benumylyzzmtucdkghr(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, double var2) {
      return bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var0), var2);
   }

   private static Function<bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw, bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe> bkctflqpmnptkckehdv(class_4538 var0) {
      return var1 -> {
         class_2338 var2 = bkctflqpmnptkckehdv(var0, var1.x(), var1.y(), var1.z());
         class_2768 var3 = benumylyzzmtucdkghr(var0, var2);
         if (var3 == null) {
            if (var0.method_22340(var2) && var0.method_8320(var2).method_26215() && !(Math.abs(var1.y() - Math.rint(var1.y())) > 1.0E-5)) {
               for (class_2338 var13 : class_2338.method_10097(var2.method_10069(-1, 0, -1), var2.method_10069(1, 0, 1))) {
                  class_2338 var14 = var13.method_10074();
                  if (!var0.method_22340(var13)
                     || !var0.method_22340(var14)
                     || !var0.method_8316(var13).method_15769()
                     || !var0.method_8320(var14).method_26206(var0, var14, class_2350.field_11036)) {
                     return null;
                  }
               }

               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var12 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0);
               return new bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe(
                  new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var2.method_10263(), var2.method_10264(), var2.method_10260()),
                  var12,
                  var12,
                  false,
                  false,
                  0,
                  true
               );
            } else {
               return null;
            }
         } else if (var0.method_8316(var2).method_15769()
            && var0.method_8320(var2.method_10074()).method_26206(var0, var2.method_10074(), class_2350.field_11036)) {
            class_2680 var4 = var0.method_8320(var2);
            boolean var5 = bhvdvppnlbjgaonttre(var4);
            int var6 = 0;
            if (var5 && bkctflqpmnptkckehdv(var3)) {
               class_2350 var7 = var3 == class_2768.field_12665 ? class_2350.field_11043 : class_2350.field_11039;
               class_2350 var8 = var3 == class_2768.field_12665 ? class_2350.field_11035 : class_2350.field_11034;
               class_2338 var9 = var2.method_10093(var7);
               class_2338 var10 = var2.method_10093(var8);
               var6 = var0.method_8320(var9).method_26212(var0, var9) ? 1 : (var0.method_8320(var10).method_26212(var0, var10) ? -1 : 0);
            }

            return bkctflqpmnptkckehdv(var2, var3, var4.method_27852(class_2246.field_10425) && !var5, var5, var6);
         } else {
            return null;
         }
      };
   }

   public static bagrdiehfoleyifnkvk.bvgzgwrclrwtmyyzdmz bkctflqpmnptkckehdv(
      class_4538 var0, bagrdiehfoleyifnkvk.bgwhwihbukxgcmfkmlw var1, int var2, boolean var3
   ) {
      if (var0 != null
         && var1 != null
         && var2 >= 1
         && var2 <= 3
         && bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(var1, var1.localTick(), 0.0, 2.0) != null
         && var1.velocity().y() == 0.0) {
         Function var4 = bkctflqpmnptkckehdv(var0);
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var5 = var1.box().center();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var6 = new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var5.x(), var1.box().min().y(), var5.z());
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var7 = var1.velocity();
         bagrdiehfoleyifnkvk.bvgzgwrclrwtmyyzdmz var8 = null;

         for (int var9 = 0; var9 < var2; var9++) {
            bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var10 = (bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe)var4.apply(var6);
            if (var10 == null) {
               return null;
            }

            var8 = bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(var10, var6, var7, var4, var3);
            if (var8 == null) {
               return null;
            }

            var6 = var8.feet();
            var7 = var8.velocity();
            var3 = var8.onGround();
         }

         return var8;
      } else {
         return null;
      }
   }

   public static bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe bkctflqpmnptkckehdv(class_2338 var0, class_2768 var1, boolean var2, boolean var3, int var4) {
      if (var1 == null) {
         return null;
      } else {
         String var6 = var1.name();

         int[] var5 = switch (var6) {
            case "NORTH_SOUTH" -> new int[]{0, 0, -1, 0, 0, 1};
            case "EAST_WEST" -> new int[]{-1, 0, 0, 1, 0, 0};
            case "ASCENDING_EAST" -> new int[]{-1, -1, 0, 1, 0, 0};
            case "ASCENDING_WEST" -> new int[]{-1, 0, 0, 1, -1, 0};
            case "ASCENDING_NORTH" -> new int[]{0, 0, -1, 0, -1, 1};
            case "ASCENDING_SOUTH" -> new int[]{0, -1, -1, 0, 0, 1};
            case "SOUTH_EAST" -> new int[]{0, 0, 1, 1, 0, 0};
            case "SOUTH_WEST" -> new int[]{0, 0, 1, -1, 0, 0};
            case "NORTH_WEST" -> new int[]{0, 0, -1, -1, 0, 0};
            case "NORTH_EAST" -> new int[]{0, 0, -1, 1, 0, 0};
            default -> null;
         };
         return var5 == null
            ? null
            : new bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe(
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var0.method_10263(), var0.method_10264(), var0.method_10260()),
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var5[0], var5[1], var5[2]),
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var5[3], var5[4], var5[5]),
               var2,
               var3,
               var4
            );
      }
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr benumylyzzmtucdkghr(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1) {
      return bfxqezogxjgsojjjzvw(var0, var1, 0.02);
   }

   public static bagrdiehfoleyifnkvk.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, double var2) {
      if (var1 != null && !(Math.abs(var1.sample().box().min().y() - Math.rint(var1.sample().box().min().y())) > 1.0E-5)) {
         bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var4 = bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(var1, var2);
         if (var4 == null) {
            return null;
         } else {
            int var5 = (int)Math.rint(var1.sample().box().min().y());

            for (bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var7 : var4.railPath().movementBounds()) {
               for (class_2338 var9 : class_2338.method_10097(
                  class_2338.method_49637(var7.min().x(), var5, var7.min().z()),
                  class_2338.method_49637(var7.max().x() - 1.0E-5, var5, var7.max().z() - 1.0E-5)
               )) {
                  class_2338 var10 = var9.method_10074();
                  if (!var0.method_22340(var9)
                     || !var0.method_22340(var10)
                     || !var0.method_8316(var9).method_15769()
                     || !var0.method_8320(var10).method_26206(var0, var10, class_2350.field_11036)) {
                     return null;
                  }
               }
            }

            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var13 = var1.sample().box().center();

            for (int var14 = 0; var14 < var4.railPath().positions().size(); var14++) {
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var15 = (bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var4.railPath().positions().get(var14);
               double var16 = 0.02 + 0.02 * var14 + (Double)var4.railPath().errors().get(var14);

               for (class_2338 var12 : class_2338.method_10097(
                  class_2338.method_49637(var13.x() + var15.x() - var16, var5, var13.z() + var15.z() - var16),
                  class_2338.method_49637(var13.x() + var15.x() + var16, var5, var13.z() + var15.z() + var16)
               )) {
                  if (!var0.method_22340(var12) || bvdpwmeksstpuskuqac(var0.method_8320(var12)) != null) {
                     return null;
                  }
               }
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_4538 var0, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var1, bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var2) {
      if (var1 != null
         && var2 != null
         && Double.isFinite(var2.x())
         && Double.isFinite(var2.y())
         && Double.isFinite(var2.z())
         && !(var2.y() < -0.120001)
         && !(var2.y() > 1.0E-5)
         && !(Math.hypot(var2.x(), var2.z()) > 0.65)
         && Double.isFinite(var1.min().x())
         && Double.isFinite(var1.min().y())
         && Double.isFinite(var1.min().z())
         && Double.isFinite(var1.max().x())
         && Double.isFinite(var1.max().y())
         && Double.isFinite(var1.max().z())) {
         int var3 = (int)Math.floor(var1.min().y() + 1.0E-5);
         if (!(var1.min().y() < var3 - 1.0E-5) && !(var1.min().y() > var3 + 0.200001)) {
            for (class_2338 var5 : class_2338.method_10097(
               class_2338.method_49637(var1.min().x(), var3, var1.min().z()), class_2338.method_49637(var1.max().x() - 1.0E-5, var3, var1.max().z() - 1.0E-5)
            )) {
               class_2338 var6 = var5.method_10074();
               if (!var0.method_22340(var5)
                  || !var0.method_22340(var6)
                  || !var0.method_8316(var5).method_15769()
                  || !var0.method_8320(var6).method_26206(var0, var6, class_2350.field_11036)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(class_4538 var0, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var1) {
      class_2338 var2 = class_2338.method_49637(var1.min().x(), var1.min().y(), var1.min().z());

      for (class_2338 var4 : class_2338.method_10097(var2.method_10069(-2, -2, -2), var2.method_10069(2, 1, 2))) {
         if (!var0.method_22340(var4)) {
            return false;
         }

         class_2768 var5 = bvdpwmeksstpuskuqac(var0.method_8320(var4));
         if (var5 != null) {
            bagrdiehfoleyifnkvk.btktsyzjpevueiiqpxe var6 = bkctflqpmnptkckehdv(var4, var5, false, false, 0);
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var7 = bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(
               var6,
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
                  var4.method_10263() + 0.5 + var6.first().x() * 0.5, var4.method_10264(), var4.method_10260() + 0.5 + var6.first().z() * 0.5
               )
            );
            bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var8 = bagrdiehfoleyifnkvk.bkctflqpmnptkckehdv(
               var6,
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(
                  var4.method_10263() + 0.5 + var6.second().x() * 0.5, var4.method_10264(), var4.method_10260() + 0.5 + var6.second().z() * 0.5
               )
            );
            double var9 = var8.x() - var7.x();
            double var11 = var8.z() - var7.z();
            boolean var13 = var9 != 0.0 && var11 != 0.0;
            double var14 = 0.4 / Math.max(Math.abs(var9), Math.abs(var11));
            double var16 = (var13 ? -0.5 : 0.0) - var14;
            double var18 = (var13 ? 1.5 : 1.0) + var14;
            double var20 = Math.min(var7.x() + var9 * var16, var7.x() + var9 * var18) - 0.49;
            double var22 = Math.max(var7.x() + var9 * var16, var7.x() + var9 * var18) + 0.49;
            double var24 = Math.min(var7.z() + var11 * var16, var7.z() + var11 * var18) - 0.49;
            double var26 = Math.max(var7.z() + var11 * var16, var7.z() + var11 * var18) + 0.49;
            double var28 = Math.min(var4.method_10264(), Math.min(var7.y(), var8.y()));
            double var30 = Math.max(var4.method_10264() + (var6.ascending() ? 1 : 0), Math.max(var7.y(), var8.y())) + 0.7;
            if (var1.min().x() < var22
               && var1.max().x() > var20
               && var1.min().y() < var30
               && var1.max().y() > var28
               && var1.min().z() < var26
               && var1.max().z() > var24) {
               return false;
            }
         }
      }

      return true;
   }

   public static List<bxxahpbipmllcftmlok.bkctflqpmnptkckehdv> bvvjsfohvxmiundfxqx(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, double var2) {
      if (var1 != null && var1.railPath() != null && !var1.railPath().movementBounds().isEmpty()) {
         int var9 = Math.min(var1.railPath().movementBounds().size(), (int)Math.ceil(var1.offsetTicks() + var2));
         ArrayList var5 = new ArrayList(var9);

         for (bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var7 : var1.railPath().movementBounds().subList(0, var9)) {
            bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var8 = bkctflqpmnptkckehdv(var0, var1, var7, var2);
            if (var8 == null) {
               return List.of();
            }

            var5.add(var8);
         }

         return var5;
      } else {
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4 = var1 == null ? null : bgwhwihbukxgcmfkmlw(var0, var1, var2);
         return var4 == null ? List.of() : List.of(var4);
      }
   }

   public static boolean bsxubcxqdnuuobulofm(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, double var2) {
      if (var1 == null || !Double.isFinite(var2) || var2 < 0.0 || var2 > var1.maxFlightTicks()) {
         return false;
      } else if (var1.railPath() == null) {
         bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var10 = bkctflqpmnptkckehdv(var0, var1);
         return var10 != null && var10.railPath() == null;
      } else {
         double var4 = var1.maxFlightTicks() + (var1.railPath().spawnDelay() >= 0.0 ? 1 : 0);
         bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var6 = new bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(var1.sample(), var1.leadTicks(), var1.ageTicks(), var4);
         bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var7 = var1.railPath().grounded()
            ? bfxqezogxjgsojjjzvw(var0, var6, var1.railPath().initialVelocityUncertainty())
            : bkctflqpmnptkckehdv(var0, var6, var1.railPath().initialVelocityUncertainty());
         if (var1.railPath().spawnDelay() >= 0.0) {
            var7 = bagrdiehfoleyifnkvk.benumylyzzmtucdkghr(var7, var1.railPath().spawnDelay());
         }

         if (var7 != null && var7.railPath() != null && !(var7.maxFlightTicks() < var2)) {
            int var8 = (int)Math.ceil(var1.offsetTicks() + var2);

            for (int var9 = 0; var9 <= var8; var9++) {
               if (!((bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var1.railPath().positions().get(var9)).equals(var7.railPath().positions().get(var9))
                  || !((Double)var1.railPath().errors().get(var9)).equals(var7.railPath().errors().get(var9))) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static bxxahpbipmllcftmlok.bkctflqpmnptkckehdv bgwhwihbukxgcmfkmlw(class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, double var2) {
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var4 = bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var1, var2);
      double var5 = bagrdiehfoleyifnkvk.bvvjsfohvxmiundfxqx(var1, var2);
      if (var4 != null && Double.isFinite(var5)) {
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var7 = var1.sample().box();
         double var8 = Math.min(var7.min().x(), var4.min().x()) - var5;
         double var10 = Math.min(var7.min().z(), var4.min().z()) - var5;
         double var12 = Math.max(var7.max().x(), var4.max().x()) + var5;
         double var14 = Math.max(var7.max().z(), var4.max().z()) + var5;
         double var16 = Math.min(var7.min().y(), var4.min().y());
         double var18 = Math.max(var7.max().y(), var4.max().y());
         if (var1.railPath() != null && !var1.railPath().movementBounds().isEmpty()) {
            int var20 = Math.min(var1.railPath().positions().size() - 1, (int)Math.ceil(var1.offsetTicks() + var2));

            for (int var21 = 0; var21 <= var20; var21++) {
               bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var22 = (bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw)var1.railPath().positions().get(var21);
               double var23 = 0.02 + 0.02 * var21 + (Double)var1.railPath().errors().get(var21);
               var8 = Math.min(var8, var7.min().x() + var22.x() - var23);
               var12 = Math.max(var12, var7.max().x() + var22.x() + var23);
               var10 = Math.min(var10, var7.min().z() + var22.z() - var23);
               var14 = Math.max(var14, var7.max().z() + var22.z() + var23);
               var16 = Math.min(var16, var7.min().y() + var22.y() - var23);
               var18 = Math.max(var18, var7.max().y() + var22.y() + var23);
            }
         }

         return bkctflqpmnptkckehdv(
            var0,
            var1,
            new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
               new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var8, var16, var10), new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var12, var18, var14)
            ),
            var2
         );
      } else {
         return null;
      }
   }

   private static bxxahpbipmllcftmlok.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_4538 var0, bagrdiehfoleyifnkvk.benumylyzzmtucdkghr var1, bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var2, double var3
   ) {
      bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var5 = bagrdiehfoleyifnkvk.bfxqezogxjgsojjjzvw(var1, var3);
      if (var5 == null) {
         return null;
      } else {
         bxxahpbipmllcftmlok.bkctflqpmnptkckehdv var6 = var1.sample().box();
         double var7 = var2.min().x();
         double var9 = var2.min().z();
         double var11 = var2.max().x();
         double var13 = var2.max().z();
         bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw var15 = var6.center();
         class_2338 var16 = class_2338.method_49637(var15.x(), var15.y(), var15.z());
         if (var1.railPath() != null && bhvdvppnlbjgaonttre(var0.method_8320(var16))) {
            class_2768 var17 = benumylyzzmtucdkghr(var0, var16);
            if (var17 == class_2768.field_12674) {
               class_2338 var18 = var16.method_10093(class_2350.field_11039);
               class_2338 var19 = var16.method_10093(class_2350.field_11034);
               if (var5.center().x() >= var15.x()
                  && var1.sample().velocity().x() >= 0.0
                  && var6.min().x() >= var16.method_10263()
                  && var0.method_8320(var18).method_26212(var0, var18)) {
                  var7 = Math.max(var7, var16.method_10263());
               }

               if (var5.center().x() <= var15.x()
                  && var1.sample().velocity().x() <= 0.0
                  && var6.max().x() <= var16.method_10263() + 1
                  && var0.method_8320(var19).method_26212(var0, var19)) {
                  var11 = Math.min(var11, var16.method_10263() + 1);
               }
            } else if (var17 == class_2768.field_12665) {
               class_2338 var20 = var16.method_10093(class_2350.field_11043);
               class_2338 var21 = var16.method_10093(class_2350.field_11035);
               if (var5.center().z() >= var15.z()
                  && var1.sample().velocity().z() >= 0.0
                  && var6.min().z() >= var16.method_10260()
                  && var0.method_8320(var20).method_26212(var0, var20)) {
                  var9 = Math.max(var9, var16.method_10260());
               }

               if (var5.center().z() <= var15.z()
                  && var1.sample().velocity().z() <= 0.0
                  && var6.max().z() <= var16.method_10260() + 1
                  && var0.method_8320(var21).method_26212(var0, var21)) {
                  var13 = Math.min(var13, var16.method_10260() + 1);
               }
            }
         }

         return new bxxahpbipmllcftmlok.bkctflqpmnptkckehdv(
            new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var7, var2.min().y(), var9), new bxxahpbipmllcftmlok.bfxqezogxjgsojjjzvw(var11, var2.max().y(), var13)
         );
      }
   }

   public static boolean brtrqdjaojhkiehriqq(class_1792 var0) {
      return var0 == class_1802.field_8129 || var0 == class_1802.field_8848 || var0 == class_1802.field_8211 || var0 == class_1802.field_8655;
   }

   public static boolean befdkyxdvwlsgqbwruu(double var0, double var2, double var4) {
      if (Double.isFinite(var0)
         && !(var0 < 0.0)
         && !(var0 > 0.4)
         && Double.isFinite(var2)
         && !(var2 < 0.0)
         && !(var2 > 120.0)
         && Double.isFinite(var4)
         && !(var4 < 0.0)) {
         double var6 = 0.0;
         double var8 = var0;

         for (int var10 = 0; var10 < Math.ceil(var2); var10++) {
            double var11 = var8 < 0.03 ? 0.0 : var8 * 0.5;
            var6 += var11 * Math.min(1.0, var2 - var10);
            var8 = var11 * 0.96;
         }

         return var0 * var2 - var6 <= var4 + 1.0E-10;
      } else {
         return false;
      }
   }
}
