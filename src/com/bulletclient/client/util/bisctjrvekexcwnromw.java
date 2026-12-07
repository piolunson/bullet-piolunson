package com.bulletclient.client.util;

import java.util.Locale;
import java.util.regex.Pattern;

public final class bisctjrvekexcwnromw {
   private static final Pattern bubnrfhnujqrlsguxiz = Pattern.compile("[a-zA-Z0-9_-]{1,128}");

   private bisctjrvekexcwnromw() {
   }

   public static String bficlnrxisjppaayhil(String var0) {
      String var1 = var0 == null ? "" : var0.strip();
      if (var1.length() > 6 && var1.startsWith("```") && var1.endsWith("```")) {
         var1 = var1.substring(3, var1.length() - 3).strip();
      } else if (var1.length() > 2 && var1.startsWith("`") && var1.endsWith("`")) {
         var1 = var1.substring(1, var1.length() - 1).strip();
      }

      return bubnrfhnujqrlsguxiz.matcher(var1).matches() ? var1 : "";
   }

   public static String normalize(String var0) {
      String var1 = var0 == null ? "" : var0.trim().replace(" ", "");
      String var2 = var1.toUpperCase(Locale.ROOT);

      for (String var6 : new String[]{"BC3_PAIR_", "BC3_KEY_", "BC3_TRIAL_"}) {
         if (var2.startsWith(var6)) {
            return var6 + var1.substring(var6.length()).toLowerCase(Locale.ROOT);
         }
      }

      return var2;
   }

   public static String bhoxsfmfzgalrtsyaxx(String var0) {
      String var1 = var0.strip();
      String var2 = "!activate";
      int var3 = var2.length();
      return var1.length() > var3 && var1.regionMatches(true, 0, var2, 0, var3) && Character.isWhitespace(var1.charAt(var3))
         ? var1.substring(var3 + 1).strip()
         : "";
   }

   public static String bkorconfpjkjvhhvzwi(String var0) {
      return var0.startsWith("BC3_") ? "/v3/activate" : "/v2/activate";
   }
}
