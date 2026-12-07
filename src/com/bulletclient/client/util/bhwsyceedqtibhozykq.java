package com.bulletclient.client.util;

import java.util.LinkedHashSet;
import java.util.List;

public final class bhwsyceedqtibhozykq {
   private static final List<String> bhqumvalyhndpxautho = List.of("Density", "Breach", "Wind Burst", "Fallback");

   private bhwsyceedqtibhozykq() {
   }

   public static String[] bfxqezogxjgsojjjzvw(String... var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      if (var0 != null) {
         for (String var5 : var0) {
            if (var5 != null && bhqumvalyhndpxautho.contains(var5)) {
               var1.add(var5);
            }
         }
      }

      var1.addAll(bhqumvalyhndpxautho);
      return (String[])var1.toArray(String[]::new);
   }
}
