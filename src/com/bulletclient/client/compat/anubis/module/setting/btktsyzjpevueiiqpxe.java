package com.bulletclient.client.compat.anubis.module.setting;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public final class btktsyzjpevueiiqpxe {
   private static final Map<String, Integer> bcbpcrdkufjlpgyyclp = new LinkedHashMap();
   private static final Map<Integer, String> bnfiujeoduvffqatfrn = new LinkedHashMap();

   private btktsyzjpevueiiqpxe() {
   }

   private static String normalize(String var0) {
      return var0.strip().replace(" ", "").replace("_", "").toUpperCase(Locale.ROOT);
   }

   private static void benumylyzzmtucdkghr(String var0, int var1) {
      bfxqezogxjgsojjjzvw(var0, var1);
      bnfiujeoduvffqatfrn.put(var1, var0);
   }

   private static void bfxqezogxjgsojjjzvw(String var0, int var1) {
      bcbpcrdkufjlpgyyclp.put(normalize(var0), var1);
   }

   public static String btaykxshdwqketntxcm(int var0) {
      return var0 == -1 ? "None" : (String)bnfiujeoduvffqatfrn.getOrDefault(var0, "Key " + var0);
   }

   public static int bpoprtrqzpqessmnhjs(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = normalize(var0);
         Integer var2 = (Integer)bcbpcrdkufjlpgyyclp.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            if (var1.startsWith("KEY")) {
               var1 = var1.substring(3);
            }

            try {
               int var3 = Integer.parseInt(var1);
               if (var3 == -1 || var3 >= 0 && var3 < 512 || var3 >= 1000 && var3 < 1008) {
                  return var3;
               }
            } catch (NumberFormatException var4) {
            }

            throw new IllegalArgumentException("Use None, a key name such as RShift/F1, or Mouse 1 to Mouse 8");
         }
      } else {
         return -1;
      }
   }

   static {
      for (char var0 = 'A'; var0 <= 'Z'; var0++) {
         benumylyzzmtucdkghr(String.valueOf(var0), var0);
      }

      for (char var2 = '0'; var2 <= '9'; var2++) {
         benumylyzzmtucdkghr(String.valueOf(var2), var2);
      }

      benumylyzzmtucdkghr("Space", 32);
      benumylyzzmtucdkghr("Apostrophe", 39);
      benumylyzzmtucdkghr("Comma", 44);
      benumylyzzmtucdkghr("Minus", 45);
      benumylyzzmtucdkghr("Period", 46);
      benumylyzzmtucdkghr("Slash", 47);
      benumylyzzmtucdkghr("Semicolon", 59);
      benumylyzzmtucdkghr("Equal", 61);
      benumylyzzmtucdkghr("Left Bracket", 91);
      benumylyzzmtucdkghr("Backslash", 92);
      benumylyzzmtucdkghr("Right Bracket", 93);
      benumylyzzmtucdkghr("Grave", 96);
      String[] var3 = new String[]{
         "Escape", "Enter", "Tab", "Backspace", "Insert", "Delete", "Right", "Left", "Down", "Up", "Page Up", "Page Down", "Home", "End"
      };

      for (int var1 = 0; var1 < var3.length; var1++) {
         benumylyzzmtucdkghr(var3[var1], 256 + var1);
      }

      benumylyzzmtucdkghr("Caps Lock", 280);
      benumylyzzmtucdkghr("Scroll Lock", 281);
      benumylyzzmtucdkghr("Num Lock", 282);
      benumylyzzmtucdkghr("Print Screen", 283);
      benumylyzzmtucdkghr("Pause", 284);

      for (int var4 = 1; var4 <= 25; var4++) {
         benumylyzzmtucdkghr("F" + var4, 289 + var4);
      }

      for (int var5 = 0; var5 <= 9; var5++) {
         benumylyzzmtucdkghr("Keypad " + var5, 320 + var5);
      }

      benumylyzzmtucdkghr("Keypad Decimal", 330);
      benumylyzzmtucdkghr("Keypad Divide", 331);
      benumylyzzmtucdkghr("Keypad Multiply", 332);
      benumylyzzmtucdkghr("Keypad Subtract", 333);
      benumylyzzmtucdkghr("Keypad Add", 334);
      benumylyzzmtucdkghr("Keypad Enter", 335);
      benumylyzzmtucdkghr("Keypad Equal", 336);
      benumylyzzmtucdkghr("Left Shift", 340);
      benumylyzzmtucdkghr("Left Ctrl", 341);
      benumylyzzmtucdkghr("Left Alt", 342);
      benumylyzzmtucdkghr("Left Super", 343);
      benumylyzzmtucdkghr("Right Shift", 344);
      benumylyzzmtucdkghr("Right Ctrl", 345);
      benumylyzzmtucdkghr("Right Alt", 346);
      benumylyzzmtucdkghr("Right Super", 347);
      benumylyzzmtucdkghr("Menu", 348);

      for (int var6 = 1; var6 <= 8; var6++) {
         benumylyzzmtucdkghr("Mouse " + var6, 999 + var6);
      }

      bfxqezogxjgsojjjzvw("LShift", 340);
      bfxqezogxjgsojjjzvw("LCtrl", 341);
      bfxqezogxjgsojjjzvw("LAlt", 342);
      bfxqezogxjgsojjjzvw("RShift", 344);
      bfxqezogxjgsojjjzvw("RCtrl", 345);
      bfxqezogxjgsojjjzvw("RAlt", 346);
      bfxqezogxjgsojjjzvw("Esc", 256);
      bfxqezogxjgsojjjzvw("Return", 257);
      bfxqezogxjgsojjjzvw("None", -1);
      bfxqezogxjgsojjjzvw("Unbound", -1);
   }
}
