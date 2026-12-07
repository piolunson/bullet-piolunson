package com.bulletclient.client.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class bdbvqfgrrnlykvtdejv {
   public static final int bxpqhyckrcpaybsydiv = 1000;
   private static final Map<String, Integer> bgtxrpykxcmcxmcgltc = new HashMap();

   public static int bnjcsecaoskfwygvasg(int var0) {
      return 1000 + var0;
   }

   public static boolean bjderaggywsykvvhajg(int var0) {
      return var0 >= 1000 && var0 < 1008;
   }

   public static int btwockaufchpbzjhfrp(int var0) {
      return var0 - 1000;
   }

   public static boolean bcbazzibbyehjggodax(int var0) {
      return var0 <= 1;
   }

   public static int bxhvplmueeyximfgwwl(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         Integer var1 = (Integer)bgtxrpykxcmcxmcgltc.get(var0.toUpperCase());
         return var1 == null ? -1 : var1;
      } else {
         return -1;
      }
   }

   public static String baoaaiqfpbwpslyxaui(int var0) {
      if (bjderaggywsykvvhajg(var0)) {
         return "MOUSE" + (btwockaufchpbzjhfrp(var0) + 1);
      } else {
         for (Entry var2 : bgtxrpykxcmcxmcgltc.entrySet()) {
            if ((Integer)var2.getValue() == var0) {
               return (String)var2.getKey();
            }
         }

         return null;
      }
   }

   private bdbvqfgrrnlykvtdejv() {
   }

   static {
      for (char var0 = 'A'; var0 <= 'Z'; var0++) {
         bgtxrpykxcmcxmcgltc.put(String.valueOf(var0), 65 + (var0 - 'A'));
      }

      for (char var1 = '0'; var1 <= '9'; var1++) {
         bgtxrpykxcmcxmcgltc.put(String.valueOf(var1), 48 + (var1 - '0'));
      }

      for (int var2 = 1; var2 <= 24; var2++) {
         bgtxrpykxcmcxmcgltc.put("F" + var2, 290 + (var2 - 1));
      }

      for (int var3 = 0; var3 <= 9; var3++) {
         bgtxrpykxcmcxmcgltc.put("NUMPAD" + var3, 320 + var3);
      }

      bgtxrpykxcmcxmcgltc.put("UP", 265);
      bgtxrpykxcmcxmcgltc.put("DOWN", 264);
      bgtxrpykxcmcxmcgltc.put("LEFT", 263);
      bgtxrpykxcmcxmcgltc.put("RIGHT", 262);
      bgtxrpykxcmcxmcgltc.put("LSHIFT", 340);
      bgtxrpykxcmcxmcgltc.put("RSHIFT", 344);
      bgtxrpykxcmcxmcgltc.put("SHIFT", 340);
      bgtxrpykxcmcxmcgltc.put("LCTRL", 341);
      bgtxrpykxcmcxmcgltc.put("RCTRL", 345);
      bgtxrpykxcmcxmcgltc.put("CTRL", 341);
      bgtxrpykxcmcxmcgltc.put("LALT", 342);
      bgtxrpykxcmcxmcgltc.put("RALT", 346);
      bgtxrpykxcmcxmcgltc.put("ALT", 342);
      bgtxrpykxcmcxmcgltc.put("SPACE", 32);
      bgtxrpykxcmcxmcgltc.put("ENTER", 257);
      bgtxrpykxcmcxmcgltc.put("ESC", 256);
      bgtxrpykxcmcxmcgltc.put("ESCAPE", 256);
      bgtxrpykxcmcxmcgltc.put("TAB", 258);
      bgtxrpykxcmcxmcgltc.put("BACKSPACE", 259);
      bgtxrpykxcmcxmcgltc.put("DELETE", 261);
      bgtxrpykxcmcxmcgltc.put("INSERT", 260);
      bgtxrpykxcmcxmcgltc.put("HOME", 268);
      bgtxrpykxcmcxmcgltc.put("END", 269);
      bgtxrpykxcmcxmcgltc.put("PGUP", 266);
      bgtxrpykxcmcxmcgltc.put("PAGEUP", 266);
      bgtxrpykxcmcxmcgltc.put("PGDN", 267);
      bgtxrpykxcmcxmcgltc.put("PAGEDOWN", 267);
      bgtxrpykxcmcxmcgltc.put("CAPS", 280);
      bgtxrpykxcmcxmcgltc.put("CAPSLOCK", 280);
      bgtxrpykxcmcxmcgltc.put("PRINT", 283);
      bgtxrpykxcmcxmcgltc.put("SCROLL", 281);
      bgtxrpykxcmcxmcgltc.put("PAUSE", 284);
      bgtxrpykxcmcxmcgltc.put("MENU", 348);
      bgtxrpykxcmcxmcgltc.put("MINUS", 45);
      bgtxrpykxcmcxmcgltc.put("EQUALS", 61);
      bgtxrpykxcmcxmcgltc.put("LBRACKET", 91);
      bgtxrpykxcmcxmcgltc.put("RBRACKET", 93);
      bgtxrpykxcmcxmcgltc.put("SEMICOLON", 59);
      bgtxrpykxcmcxmcgltc.put("APOSTROPHE", 39);
      bgtxrpykxcmcxmcgltc.put("COMMA", 44);
      bgtxrpykxcmcxmcgltc.put("PERIOD", 46);
      bgtxrpykxcmcxmcgltc.put("SLASH", 47);
      bgtxrpykxcmcxmcgltc.put("BACKSLASH", 92);
      bgtxrpykxcmcxmcgltc.put("GRAVE", 96);

      for (int var4 = 0; var4 < 8; var4++) {
         bgtxrpykxcmcxmcgltc.put("MB" + (var4 + 1), 1000 + var4);
         bgtxrpykxcmcxmcgltc.put("MOUSE" + (var4 + 1), 1000 + var4);
      }
   }
}
