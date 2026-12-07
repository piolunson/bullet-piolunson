package com.bulletclient.client.compat.anubis.gui;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record bdyoawrbljahdmcyqqi(int x, int y, int z) {
   private static final String INTEGER = "([+-]?\\d{1,10})";
   private static final String SEPARATOR = "(?:\\s*[,/]\\s*|\\s+)";
   private static final Pattern XYZ = Pattern.compile(
      "(?i)(?:XYZ\\s*[:=]\\s*)?([+-]?\\d{1,10})(?:\\s*[,/]\\s*|\\s+)([+-]?\\d{1,10})(?:\\s*[,/]\\s*|\\s+)([+-]?\\d{1,10})"
   );

   public static bdyoawrbljahdmcyqqi parse(String var0) {
      if (var0 != null && var0.length() <= 128) {
         Matcher var1 = XYZ.matcher(var0.strip());
         if (!var1.matches()) {
            return null;
         } else {
            try {
               return new bdyoawrbljahdmcyqqi(Integer.parseInt(var1.group(1)), Integer.parseInt(var1.group(2)), Integer.parseInt(var1.group(3)));
            } catch (NumberFormatException var3) {
               return null;
            }
         }
      } else {
         return null;
      }
   }
}
