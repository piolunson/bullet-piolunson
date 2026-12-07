package com.bulletclient.client.compat.anubis.module.setting;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class bhchzcpptyvoksmewkr {
   private bhchzcpptyvoksmewkr() {
   }

   public static List<String> bkctflqpmnptkckehdv(String var0, int var1, int var2) {
      if (var0 == null || var0.isBlank()) {
         return List.of();
      } else if (var1 >= 1 && var2 >= 1) {
         ArrayList var3 = new ArrayList();

         for (int var4 = 0; var4 <= var0.length(); var4++) {
            while (var4 < var0.length() && Character.isWhitespace(var0.charAt(var4))) {
               var4++;
            }

            String var5;
            if (var4 < var0.length() && var0.charAt(var4) == '"') {
               var4++;
               StringBuilder var9 = new StringBuilder();
               boolean var7 = false;

               while (var4 < var0.length()) {
                  char var8 = var0.charAt(var4++);
                  if (var8 == '"') {
                     if (var4 >= var0.length() || var0.charAt(var4) != '"') {
                        var7 = true;
                        break;
                     }

                     var9.append('"');
                     var4++;
                  } else {
                     var9.append(var8);
                  }

                  if (var9.length() > var2) {
                     throw new IllegalArgumentException("A list entry is too long");
                  }
               }

               if (!var7) {
                  throw new IllegalArgumentException("Close the quoted list entry");
               }

               var5 = var9.toString();

               while (var4 < var0.length() && Character.isWhitespace(var0.charAt(var4))) {
                  var4++;
               }

               if (var4 < var0.length() && var0.charAt(var4) != ',') {
                  throw new IllegalArgumentException("Separate list entries with commas");
               }
            } else {
               int var6;
               for (var6 = var4; var4 < var0.length() && var0.charAt(var4) != ','; var4++) {
                  if (var0.charAt(var4) == '"') {
                     throw new IllegalArgumentException("Quote the whole list entry");
                  }
               }

               var5 = var0.substring(var6, var4).strip();
            }

            if (var5.length() > var2) {
               throw new IllegalArgumentException("A list entry is too long");
            }

            if (var5.codePoints().anyMatch(var0x -> var0x == 0 || var0x == 13 || var0x == 10)) {
               throw new IllegalArgumentException("Use one line for each list entry");
            }

            var3.add(var5);
            if (var3.size() > var1) {
               throw new IllegalArgumentException("Too many list entries");
            }

            if (var4 == var0.length()) {
               break;
            }
         }

         return List.copyOf(var3);
      } else {
         throw new IllegalArgumentException("Invalid list limits");
      }
   }

   public static String bhxqotgssmnhsolyerz(List<String> var0) {
      return (String)var0.stream().map(var0x -> "\"" + var0x.replace("\"", "\"\"") + "\"").collect(Collectors.joining(", "));
   }
}
