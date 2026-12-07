package com.bulletclient.client.util;

import com.bulletclient.client.config.ConfigManager;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_437;

public final class bajokeoqjahhbsxurqe {
   private static final int blhawtrytsdisjekeuv = 345;
   private static int bzabxccfmtvhlygaguo = 345;
   private static class_437 bvuxuapdexemhbudiao;
   private static String bgtrjqkebowquxuxnwo = "";

   private bajokeoqjahhbsxurqe() {
   }

   public static int bdqjqwinrylhnzwgpgt() {
      return bzabxccfmtvhlygaguo;
   }

   public static boolean bbwrtuxlrckdvsnvxoq(int var0) {
      return var0 == bzabxccfmtvhlygaguo;
   }

   public static boolean bnzonrrulxvqchlztlh() {
      return bzabxccfmtvhlygaguo == 256;
   }

   public static boolean bqnvbbhbajjolugjfmr(int var0) {
      return bnzonrrulxvqchlztlh() && (var0 & 1) != 0;
   }

   public static String bvcrqbtnfivqwvjnrtb() {
      return baoaaiqfpbwpslyxaui(bzabxccfmtvhlygaguo);
   }

   public static String bvebcjrphvedoxyismv() {
      return bgtrjqkebowquxuxnwo;
   }

   public static void bupjcdexpmkvgzzrtxp(class_437 var0) {
      if (var0 != null && class_310.method_1551().field_1755 == var0) {
         bvuxuapdexemhbudiao = var0;
         bgtrjqkebowquxuxnwo = "Press a key. Esc cancels; Delete resets to Right Ctrl.";
      }
   }

   public static boolean bqelqxkcvprkwmttokd() {
      if (bvuxuapdexemhbudiao != null && class_310.method_1551().field_1755 != bvuxuapdexemhbudiao) {
         boewcknyjsrrvspbaed();
      }

      return bvuxuapdexemhbudiao != null;
   }

   public static void boewcknyjsrrvspbaed() {
      bvuxuapdexemhbudiao = null;
      bgtrjqkebowquxuxnwo = "";
   }

   public static boolean bfbtcioyyxfaftizqqf(int var0) {
      if (!bqelqxkcvprkwmttokd()) {
         return false;
      } else if (var0 == 256) {
         boewcknyjsrrvspbaed();
         bgtrjqkebowquxuxnwo = "Shortcut unchanged.";
         com.bulletclient.client.ui.bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
         return true;
      } else {
         if (var0 == 261 || var0 == 259) {
            var0 = 345;
         }

         String var1 = bhwfqjppgafybrdswnz(var0);
         bgtrjqkebowquxuxnwo = var1.isEmpty() ? "Menu shortcut: " + bvcrqbtnfivqwvjnrtb() + "." : var1;
         com.bulletclient.client.ui.bmwotcneisoiblmrzis.tick();
         return true;
      }
   }

   public static String bhlyshbexvcyigjdcjy(String var0) {
      String var1 = var0.replaceAll("[\\s_]+", "").toUpperCase(Locale.ROOT);

      int var2 = switch (var1) {
         case "DEFAULT" -> 345;
         case "RIGHTSHIFT" -> 344;
         case "LEFTSHIFT" -> 340;
         case "RIGHTCTRL", "RIGHTCONTROL" -> 345;
         case "LEFTCTRL", "LEFTCONTROL" -> 341;
         case "RIGHTALT" -> 346;
         case "LEFTALT" -> 342;
         default -> bdbvqfgrrnlykvtdejv.bxhvplmueeyximfgwwl(var1);
      };
      return var2 == -1 ? "Unknown key: " + var0 + ". Examples: !gui P, !gui ESC." : bhwfqjppgafybrdswnz(var2);
   }

   private static String bhwfqjppgafybrdswnz(int var0) {
      if (!bgcwxjkavapwgrndxbe(var0)) {
         return "That key is reserved. Choose another key.";
      } else {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 = bxmfywrhvajwuvhcljx(var0);
         if (var1 != null) {
            return baoaaiqfpbwpslyxaui(var0) + " is bound to " + var1.bbmhjtpwzmcvrguvfwy() + ". Choose another key.";
         } else {
            bzabxccfmtvhlygaguo = var0;
            boewcknyjsrrvspbaed();
            ConfigManager.save();
            return "";
         }
      }
   }

   public static void bcuesxoifukoikdxaqm(int var0) {
      bzabxccfmtvhlygaguo = bgcwxjkavapwgrndxbe(var0) ? var0 : 345;
   }

   public static boolean bxncoqjatpdqxpxgouc(class_437 var0) {
      return var0 == null
         || bzabxccfmtvhlygaguo == 345
         || (
               var0 instanceof com.bulletclient.client.ui.bqvfnbleutdmpguxhqn
                  || var0 instanceof com.bulletclient.client.ui.benumylyzzmtucdkghr
                  || var0 instanceof com.bulletclient.client.ui.bdratrbhkavtflktchi
            )
            && !bspfiunjeqnhgfxjgaj(bzabxccfmtvhlygaguo);
   }

   public static void bzusauvztlpezzlubre() {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0 = bxmfywrhvajwuvhcljx(bzabxccfmtvhlygaguo);
      if (var0 != null) {
         String var1 = bvcrqbtnfivqwvjnrtb() + " also belongs to " + var0.bbmhjtpwzmcvrguvfwy() + ". Change one of the keys.";
         if (!var1.equals(bgtrjqkebowquxuxnwo)) {
            bgtrjqkebowquxuxnwo = var1;
            com.bulletclient.client.ui.buildzptucejjuytrjl.bobwzwehhhdsnmvhjhg("Menu shortcut conflict", var1);
         }
      }
   }

   private static com.bulletclient.client.module.bvvjsfohvxmiundfxqx bxmfywrhvajwuvhcljx(int var0) {
      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         if (var2.bzasaihdbjxonxhsoky(var0)) {
            return var2;
         }

         for (brqxymwzqqbcxguwrbl var4 : brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(var2)) {
            if (var4.key() == var0) {
               return var2;
            }
         }
      }

      return null;
   }

   private static boolean bgcwxjkavapwgrndxbe(int var0) {
      boolean var1 = var0 == 32
         || var0 == 39
         || var0 >= 44 && var0 <= 57
         || var0 == 59
         || var0 == 61
         || var0 >= 65 && var0 <= 93
         || var0 == 96
         || var0 == 161
         || var0 == 162
         || var0 >= 256 && var0 <= 269
         || var0 >= 280 && var0 <= 284
         || var0 >= 290 && var0 <= 314
         || var0 >= 320 && var0 <= 336
         || var0 >= 340 && var0 <= 348;
      return var1 && var0 != 259 && var0 != 261 && var0 != 297;
   }

   private static boolean bspfiunjeqnhgfxjgaj(int var0) {
      return var0 <= 162 || var0 >= 256 && var0 <= 269 || var0 >= 320 && var0 <= 336 || var0 >= 340 && var0 <= 348;
   }

   private static String baoaaiqfpbwpslyxaui(int var0) {
      if (var0 == 345) {
         return "Right Ctrl";
      } else if (var0 == 344) {
         return "Right Shift";
      } else if (var0 == 256) {
         return "Esc";
      } else {
         String var1 = bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(var0);
         return var1 == null ? "Key " + var0 : var1;
      }
   }
}
