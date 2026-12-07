package com.bulletclient.client.ui;

import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix3x2f;

public final class borvalxlozrjhuuxjgq {
   private static final Map<Integer, class_2960> bzpmyewetyzxlhnbcze = new HashMap();
   private static final Set<Integer> bflmdneoyqbfpefjnij = new HashSet();
   private static final int becderobwdndqhoyail = 4;
   private static final int bzpsruoywubzchfhefp = 2;
   private static final int bzdmpkxrixneqynlfsx = 2;
   private static final int bqpxpogpopmweiidabs = 15;
   private static final int bcedyxhpdcgngsywefb = 23;
   private static final int bpyfrhxuxbnsxfsvxmv = 50;
   private static final int brpiosvrztyxfqqsjok = 3;
   private static final int bairahaqlgxzqtgswzs = 17;
   private static final int bsitlvufrsopmpcdgfy = 14;
   private static final int bardptpfkjjzmrfeqyg = 150;
   private static final int bhdrvvlgmpbqrbnaisp = 188;
   private static final int bklvjbgfqrktlnczeoq = 10;
   private static final int bsugdzssoykdrelsrfu = 3;
   private static final int bqaiexxrxlbmqbbnjpq = 13;
   private static final int bhzpwtrhobtefhxbapz = 150;
   private static final int bzghyxoeihhuoeacxve = 58;
   private static final int bsmvcjyclwlimxptgya = Math.max(208, 210);
   private static final int bbnkkjvbexdkmlnnoum = 230;
   private static final int blbqcfovzhsfrwskydo = 264;
   private static final int beuniawnfgzpeamoqbb = 20;
   private static final int baomvligytvgieqejab = 304;
   private static final int bfrpnxyceeynqpcgnau = 46;
   private static final int birvfpaefwjmglcrltz = 348;
   private static final class_2960 bzspnrfrdtqdxiftwve = class_2960.method_60655("bullet", "textures/hud_round_tiles");
   private static boolean bgvicotuavzgztfsfrr;
   private static boolean bdddndiyzfhusnmxixq;

   private borvalxlozrjhuuxjgq() {
   }

   public static boolean bssjifcbliuubueddkh(class_332 var0, int var1, int var2, int var3, int var4) {
      if (var3 >= 15 && var3 <= 23 && bfzokqpmqhxxxzttyfw()) {
         int var5 = var3 - 15;
         bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var3, var5 % 3 * 50, var5 / 3 * 50, var4);
         return true;
      } else {
         return false;
      }
   }

   public static boolean benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, boolean var5) {
      if (var3 >= 3 && var3 <= 17 && bfzokqpmqhxxxzttyfw()) {
         int var6 = (var3 - 3) * 14;
         if (var5) {
            bfxqezogxjgsojjjzvw(var0, var1 - 1, var2 - 1, 5, var3 + 2, var6, 188, var4 & 16777215 | 536870912);
         }

         bfxqezogxjgsojjjzvw(var0, var1, var2, 3, var3, var6, 150, var4);
         return true;
      } else {
         return false;
      }
   }

   public static boolean bqvfnbleutdmpguxhqn(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      short var7 = switch (var4) {
         case 15 -> 230;
         case 18 -> 264;
         case 20 -> 304;
         default -> -1;
      };
      int var8 = var4 / 2;
      if (var7 >= 0 && var3 > var8 * 2) {
         double var9 = Math.hypot(var0.method_51448().m00(), var0.method_51448().m01()) * class_310.method_1551().method_22683().method_4495();
         if (!(var9 > 2.0) && bfzokqpmqhxxxzttyfw()) {
            class_1044 var11 = class_310.method_1551().method_1531().method_4619(bzspnrfrdtqdxiftwve);
            if (var11.method_71659() != null && var11.method_75484() != null) {
               Matrix3x2f var12 = new Matrix3x2f(var0.method_51448());
               class_8030 var13 = var0.field_44659.method_70863();
               class_8030 var14 = new class_8030(var1, var2, var3, var4).method_71523(var12);
               if (var13 != null) {
                  var14 = var14.method_49701(var13);
               }

               if (var14 != null) {
                  var0.field_59826
                     .method_70919(
                        new borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
                           var12,
                           class_11231.method_70900(var11.method_71659(), var11.method_75484()),
                           var13,
                           var14,
                           var1,
                           var2,
                           var3,
                           var4,
                           var8,
                           var7,
                           var5,
                           var6
                        )
                     );
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bqvfnbleutdmpguxhqn(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      byte var6 = switch (var5) {
         case 38 -> 58;
         case 60 -> 0;
         default -> -1;
      };
      if (var6 >= 0 && var3 > 6 && var4 > 6 && bfzokqpmqhxxxzttyfw()) {
         int var7 = var2 - 10 + 1;
         int var8 = var6;

         for (int var9 = 0; var9 < 3; var9++) {
            int var10 = var9 == 1 ? 1 : 13;
            int var11 = var9 == 1 ? var4 - 6 : 13;
            int var12 = var1 - 10;
            int var13 = 150;

            for (int var14 = 0; var14 < 3; var14++) {
               int var15 = var14 == 1 ? 1 : 13;
               int var16 = var14 == 1 ? var3 - 6 : 13;
               var0.method_25293(
                  class_10799.field_56883,
                  bzspnrfrdtqdxiftwve,
                  var12,
                  var7,
                  var13 + 2,
                  var8 + 2,
                  var16,
                  var11,
                  var15 * 2,
                  var10 * 2,
                  bsmvcjyclwlimxptgya,
                  348,
                  -16777216
               );
               var12 += var16;
               var13 += var15 * 2;
            }

            var7 += var11;
            var8 += var10 * 2;
         }

         return true;
      } else {
         return false;
      }
   }

   private static void bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.method_25293(
         class_10799.field_56883, bzspnrfrdtqdxiftwve, var1, var2, var5 + 2, var6 + 2, var3, var4, var3 * 2, var4 * 2, bsmvcjyclwlimxptgya, 348, var7
      );
   }

   private static boolean bfzokqpmqhxxxzttyfw() {
      if (!bgvicotuavzgztfsfrr && !bdddndiyzfhusnmxixq) {
         class_310 var0 = class_310.method_1551();
         if (var0 != null && var0.method_1531() != null) {
            class_1011 var1 = null;
            borvalxlozrjhuuxjgq.bfxqezogxjgsojjjzvw var2 = null;

            try {
               var1 = new class_1011(class_1012.field_4997, bsmvcjyclwlimxptgya, 348, false);

               for (int var3 = 15; var3 <= 23; var3++) {
                  int var4 = var3 - 15;
                  bkctflqpmnptkckehdv(var1, var4 % 3 * 50, var4 / 3 * 50, var3, var3, 3, false);
               }

               for (int var6 = 3; var6 <= 17; var6++) {
                  int var7 = (var6 - 3) * 14;
                  bkctflqpmnptkckehdv(var1, var7, 150, 3, var6, 1, false);
                  bkctflqpmnptkckehdv(var1, var7, 188, 5, var6 + 2, 2, false);
               }

               benumylyzzmtucdkghr(var1, 0, 60);
               benumylyzzmtucdkghr(var1, 58, 38);
               bkctflqpmnptkckehdv(var1, 230, 15);
               bkctflqpmnptkckehdv(var1, 264, 18);
               bkctflqpmnptkckehdv(var1, 304, 20);
               var2 = new borvalxlozrjhuuxjgq.bfxqezogxjgsojjjzvw(() -> "bullet HUD round tiles", var1);
               var0.method_1531().method_4616(bzspnrfrdtqdxiftwve, var2);
               bgvicotuavzgztfsfrr = true;
            } catch (LinkageError | RuntimeException var5) {
               if (var2 != null) {
                  var2.close();
               } else if (var1 != null) {
                  var1.close();
               }

               bdddndiyzfhusnmxixq = true;
               bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] HUD round tiles unavailable: " + var5);
            }

            return bgvicotuavzgztfsfrr;
         } else {
            return false;
         }
      } else {
         return bgvicotuavzgztfsfrr;
      }
   }

   private static void bkctflqpmnptkckehdv(class_1011 var0, int var1, int var2) {
      int var3 = var2 / 2;
      int var4 = var3 * 2 + 1;
      bkctflqpmnptkckehdv(var0, 0, var1, var4, var2, var3, false);
      bkctflqpmnptkckehdv(var0, 46, var1, var4, var2, var3, true);
   }

   private static void benumylyzzmtucdkghr(class_1011 var0, int var1, int var2) {
      byte var3 = 54;

      for (int var4 = -2; var4 < var3 + 2; var4++) {
         int var5 = Math.clamp(var4, 0, var3 - 1);
         int var6 = Math.min(var5, var3 - 1 - var5);

         for (int var7 = -2; var7 < var3 + 2; var7++) {
            int var8 = Math.clamp(var7, 0, var3 - 1);
            int var9 = Math.min(var8, var3 - 1 - var8);
            double var10 = 1.0;

            for (int var12 = 1; var12 <= 10; var12++) {
               int var13 = (10 - var12) * 2;
               if (var9 >= var13 && var6 >= var13) {
                  int var14 = 3 + var12;
                  int var15 = var9 - var13;
                  int var16 = var6 - var13;
                  int var17 = var15 < var14 * 2 && var16 < var14 * 2 ? bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv(var14, var15, var16, 2, false) : 255;
                  int var18 = Math.max(1, (int)(var2 * (1.0F - (var12 - 1) / 10.0F) / 10.0F * 2.0F));
                  var10 *= 1.0 - var18 * var17 / 65025.0;
               }
            }

            int var19 = (int)Math.round((1.0 - var10) * 255.0);
            var0.method_61941(150 + var7 + 2, var1 + var4 + 2, var19 << 24 | 16777215);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_1011 var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      int var7 = var3 * 2;
      int var8 = var4 * 2;
      int var9 = var5 * 2;

      for (int var10 = -2; var10 < var8 + 2; var10++) {
         int var11 = Math.clamp(var10, 0, var8 - 1);
         int var12 = Math.min(var11, var8 - 1 - var11);

         for (int var13 = -2; var13 < var7 + 2; var13++) {
            int var14 = Math.clamp(var13, 0, var7 - 1);
            int var15 = Math.min(var14, var7 - 1 - var14);
            int var16 = var15 < var9 && var12 < var9
               ? bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv(var5, var15, var12, 2, var6)
               : (var6 && var15 >= 2 && var12 >= 2 ? 0 : 255);
            var0.method_61941(var1 + var13 + 2, var2 + var10 + 2, var16 << 24 | 16777215);
         }
      }
   }

   public static boolean bjfehufeduurmcsjjrz(int var0) {
      if (var0 >= 1 && var0 <= 64) {
         if (bzpmyewetyzxlhnbcze.containsKey(var0)) {
            return true;
         } else if (bflmdneoyqbfpefjnij.contains(var0)) {
            return false;
         } else {
            class_310 var1 = class_310.method_1551();
            if (var1 != null && var1.method_1531() != null) {
               class_1011 var2 = null;
               borvalxlozrjhuuxjgq.bfxqezogxjgsojjjzvw var3 = null;

               try {
                  int var4 = var0 * 4 * 2;
                  var2 = new class_1011(class_1012.field_4997, var4 * 2, var4, false);

                  for (int var5 = 0; var5 < var4; var5++) {
                     for (int var6 = 0; var6 < var4; var6++) {
                        int var7 = bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv(var0, var6, var5, 4, false);
                        int var8 = bcfpuxispeuznnnukaq.bkctflqpmnptkckehdv(var0, var6, var5, 4, true);
                        var2.method_61941(var6, var5, var7 << 24 | 16777215);
                        var2.method_61941(var6 + var4, var5, var8 << 24 | 16777215);
                     }
                  }

                  class_2960 var10 = class_2960.method_60655("bullet", "textures/round_mask_" + var0);
                  var3 = new borvalxlozrjhuuxjgq.bfxqezogxjgsojjjzvw(() -> "bullet round mask " + var0, var2);
                  var1.method_1531().method_4616(var10, var3);
                  bzpmyewetyzxlhnbcze.put(var0, var10);
                  return true;
               } catch (Throwable var9) {
                  if (var3 != null) {
                     var3.close();
                  } else if (var2 != null) {
                     var2.close();
                  }

                  bflmdneoyqbfpefjnij.add(var0);
                  bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] round mask unavailable: " + var9);
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   static boolean bfxqezogxjgsojjjzvw(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (var6 >>> 24 == 0) {
         return true;
      } else if (!bjfehufeduurmcsjjrz(var5)) {
         return false;
      } else {
         class_1044 var8 = class_310.method_1551().method_1531().method_4619((class_2960)bzpmyewetyzxlhnbcze.get(var5));
         if (var8.method_71659() != null && var8.method_75484() != null) {
            Matrix3x2f var9 = new Matrix3x2f(var0.method_51448());
            class_8030 var10 = var0.field_44659.method_70863();
            class_8030 var11 = new class_8030(var1, var2, var3, var4).method_71523(var9);
            if (var10 != null) {
               var11 = var11.method_49701(var10);
            }

            if (var11 != null) {
               var0.field_59826
                  .method_70919(
                     new borvalxlozrjhuuxjgq.benumylyzzmtucdkghr(
                        var9, class_11231.method_70900(var8.method_71659(), var8.method_75484()), var10, var11, var1, var2, var3, var4, var5, var6, var7
                     )
                  );
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static void bvgzgwrclrwtmyyzdmz(class_332 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      byte var7 = 4;
      int var8 = var4 * var7;
      int var9 = (var1 & 1) == 0 ? 0 : var8;
      int var10 = ((var1 & 2) == 0 ? 0 : var8) + var5 * var7;
      var0.method_25293(
         class_10799.field_56883, (class_2960)bzpmyewetyzxlhnbcze.get(var4), var2, var3, var9, var10, var4, 1, var8, var7, var8 * 4, var8 * 2, var6
      );
   }

   private record benumylyzzmtucdkghr(
      Matrix3x2f pose,
      class_11231 textureSetup,
      class_8030 scissorArea,
      class_8030 bounds,
      int x,
      int y,
      int width,
      int height,
      int radius,
      int color,
      boolean rim
   ) implements class_11244 {
      public RenderPipeline comp_4055() {
         return class_10799.field_56883;
      }

      public void method_70917(class_4588 var1) {
         int var2 = this.radius * 4;
         float var3 = 1.0F / (var2 * 4);
         float var4 = 1.0F / (var2 * 2);
         float var5 = (var2 + 0.5F) * var3;
         float var6 = (var2 + 0.5F) * var4;
         int var7 = this.x + this.width;
         int var8 = this.y + this.height;
         int var9 = this.x + this.radius;
         int var10 = var7 - this.radius;
         int var11 = this.y + this.radius;
         int var12 = var8 - this.radius;
         if (this.rim) {
            this.quad(var1, var9, this.y, var10, this.y + 1, var5, var6, var5, var6);
            this.quad(var1, var9, var8 - 1, var10, var8, var5, var6, var5, var6);
            this.quad(var1, this.x, var11, this.x + 1, var12, var5, var6, var5, var6);
            this.quad(var1, var7 - 1, var11, var7, var12, var5, var6, var5, var6);
         } else {
            this.quad(var1, var9, this.y, var10, var8, var5, var6, var5, var6);
            this.quad(var1, this.x, var11, var9, var12, var5, var6, var5, var6);
            this.quad(var1, var10, var11, var7, var12, var5, var6, var5, var6);
         }

         for (int var13 = 0; var13 < 4; var13++) {
            boolean var14 = (var13 & 1) != 0;
            boolean var15 = (var13 & 2) != 0;
            int var16 = var14 ? var10 : this.x;
            int var17 = var15 ? var12 : this.y;
            int var18 = (var14 ? var2 : 0) + (this.rim ? var2 * 2 : 0);
            int var19 = var15 ? var2 : 0;
            this.quad(var1, var16, var17, var16 + this.radius, var17 + this.radius, var18 * var3, var19 * var4, (var18 + var2) * var3, (var19 + var2) * var4);
         }
      }

      private void quad(class_4588 var1, int var2, int var3, int var4, int var5, float var6, float var7, float var8, float var9) {
         if (var4 > var2 && var5 > var3) {
            var1.method_70815(this.pose, var2, var3).method_22913(var6, var7).method_39415(this.color);
            var1.method_70815(this.pose, var2, var5).method_22913(var6, var9).method_39415(this.color);
            var1.method_70815(this.pose, var4, var5).method_22913(var8, var9).method_39415(this.color);
            var1.method_70815(this.pose, var4, var3).method_22913(var8, var7).method_39415(this.color);
         }
      }

      public class_11231 comp_4056() {
         return this.textureSetup;
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }

   private static final class bfxqezogxjgsojjjzvw extends class_1043 {
      private bfxqezogxjgsojjjzvw(Supplier<String> var1, class_1011 var2) {
         super(var1, var2);
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      }
   }

   private record bkctflqpmnptkckehdv(
      Matrix3x2f pose,
      class_11231 textureSetup,
      class_8030 scissorArea,
      class_8030 bounds,
      int x,
      int y,
      int width,
      int height,
      int radius,
      int row,
      int fill,
      int outline
   ) implements class_11244 {
      public RenderPipeline comp_4055() {
         return class_10799.field_56883;
      }

      public void method_70917(class_4588 var1) {
         this.drawSlices(var1, 0, this.fill);
         this.drawSlices(var1, 46, this.outline);
      }

      private void drawSlices(class_4588 var1, int var2, int var3) {
         int var4 = this.x;
         float var5 = (this.row + 2) / 348.0F;
         float var6 = (this.row + 2 + this.height * 2) / 348.0F;

         for (int var7 = 0; var7 < 3; var7++) {
            int var8 = (var7 == 1 ? 1 : this.radius) * 2;
            int var9 = var4 + (var7 == 1 ? this.width - this.radius * 2 : this.radius);
            float var10 = (float)(var2 + 2) / borvalxlozrjhuuxjgq.bsmvcjyclwlimxptgya;
            float var11 = (float)(var2 + 2 + var8) / borvalxlozrjhuuxjgq.bsmvcjyclwlimxptgya;
            var1.method_70815(this.pose, var4, this.y).method_22913(var10, var5).method_39415(var3);
            var1.method_70815(this.pose, var4, this.y + this.height).method_22913(var10, var6).method_39415(var3);
            var1.method_70815(this.pose, var9, this.y + this.height).method_22913(var11, var6).method_39415(var3);
            var1.method_70815(this.pose, var9, this.y).method_22913(var11, var5).method_39415(var3);
            var4 = var9;
            var2 += var8;
         }
      }

      public class_11231 comp_4056() {
         return this.textureSetup;
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }
}
