package com.bulletclient.client.util;

import java.util.Locale;

public final class bbqzlhkrjgxbleusvui {
   private bbqzlhkrjgxbleusvui() {
   }

   public static String bmxhdmsyyewusypwexs(double var0) {
      return !Double.isFinite(var0) ? "?" : String.format(Locale.ROOT, var0 == Math.rint(var0) ? "%.0f" : "%.1f", var0);
   }

   public static String bkctflqpmnptkckehdv(double var0, double var2, String var4) {
      return bmxhdmsyyewusypwexs(var0) + (var0 == var2 ? "" : "-" + bmxhdmsyyewusypwexs(var2)) + var4;
   }
}
