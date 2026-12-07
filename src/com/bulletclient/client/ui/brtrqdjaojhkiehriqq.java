package com.bulletclient.client.ui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class brtrqdjaojhkiehriqq {
   private static final class_2960 bjjcodthcuwvgedbqlh = class_2960.method_60655("bullet-client", "icon.png");
   private static final class_2960 bixnikgnrszheedsnuc = class_2960.method_60655("bullet-client", "brand-logo.png");
   private static final class_2960 bqicdsqdvgfjgddxapv = class_2960.method_60655("bullet", "textures/brand_logo");
   private static final int bwooxhrvwetejhbxwvy = 128;
   private static final int blrlraytcirgjwywqmz = 640;
   private static final int bmrdjdhgxvproqaernu = 360;
   private static final int btqjrlzynbtmsjuuyzd = 45;
   private static final int bjxafoqpexcnstlxjqf = 46;
   private static final int bcqtyxmkpwawmfzksoi = 550;
   private static final int bbgegkgoiofqoturypv = 268;
   private static boolean bkdgzsjnwqvkoboeusl;
   private static volatile boolean btvrwoatcobuqfvjbvg;
   private static volatile boolean bueesckadbatsjeyhru;

   private brtrqdjaojhkiehriqq() {
   }

   public static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, float var4) {
      if (var3 > 0 && Float.isFinite(var4)) {
         int var5 = Math.round(Math.max(0.0F, Math.min(1.0F, var4)) * 255.0F);
         if (var5 != 0) {
            var0.method_25293(class_10799.field_56883, bjjcodthcuwvgedbqlh, var1, var2, 0.0F, 0.0F, var3, var3, 128, 128, 128, 128, var5 << 24 | 16777215);
         }
      }
   }

   public static boolean benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3, int var4, float var5) {
      if (var3 > 0 && var4 > 0 && !bueesckadbatsjeyhru && Float.isFinite(var5)) {
         int var6 = Math.round(Math.max(0.0F, Math.min(1.0F, var5)) * 255.0F);
         if (var6 == 0) {
            return false;
         } else {
            bvygvkshglnjetksncg();
            if (!btvrwoatcobuqfvjbvg) {
               return false;
            } else {
               double var7 = Math.min(var3 / 550.0, var4 / 268.0);
               int var9 = bxxahpbipmllcftmlok(var3, var4);
               int var10 = Math.min(var4, Math.max(1, (int)Math.round(268.0 * var7)));
               var0.method_25293(
                  class_10799.field_56883,
                  bqicdsqdvgfjgddxapv,
                  var1,
                  var2 + (var4 - var10) / 2,
                  45.0F,
                  46.0F,
                  var9,
                  var10,
                  550,
                  268,
                  640,
                  360,
                  var6 << 24 | 16777215
               );
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public static int bxxahpbipmllcftmlok(int var0, int var1) {
      if (var0 > 0 && var1 > 0) {
         double var2 = Math.min(var0 / 550.0, var1 / 268.0);
         return Math.min(var0, Math.max(1, (int)Math.round(550.0 * var2)));
      } else {
         return 0;
      }
   }

   public static void beinolqbmyjrfdeatrk() {
      bueesckadbatsjeyhru = true;
      class_310 var0 = class_310.method_1551();
      var0.execute(() -> {
         if (btvrwoatcobuqfvjbvg) {
            var0.method_1531().method_4615(bqicdsqdvgfjgddxapv);
            btvrwoatcobuqfvjbvg = false;
         }
      });
   }

   private static void bvygvkshglnjetksncg() {
      if (!bueesckadbatsjeyhru && !bkdgzsjnwqvkoboeusl) {
         bkdgzsjnwqvkoboeusl = true;
         class_310 var0 = class_310.method_1551();
         class_1011 var1 = null;
         brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var2 = null;

         try {
            InputStream var3 = var0.method_1478().getResourceOrThrow(bixnikgnrszheedsnuc).method_14482();

            try {
               var1 = class_1011.method_4309(var3);
            } catch (Throwable var7) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var3 != null) {
               var3.close();
            }

            if (var1.method_4307() != 640 || var1.method_4323() != 360) {
               var1.close();
               return;
            }

            var2 = new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var1);
            var0.method_1531().method_4616(bqicdsqdvgfjgddxapv, var2);
            btvrwoatcobuqfvjbvg = true;
         } catch (RuntimeException | LinkageError | IOException var8) {
            if (var2 != null) {
               var2.close();
            } else if (var1 != null) {
               var1.close();
            }
         }
      }
   }

   private static final class bkctflqpmnptkckehdv extends class_1043 {
      bkctflqpmnptkckehdv(class_1011 var1) {
         super(() -> "Bullet original header logo", var1);
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      }
   }
}
