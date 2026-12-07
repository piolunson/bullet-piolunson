package com.bulletclient.client.util;

import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.List;

public final class bckipyeezrozxhdqzvm {
   public static final int bbdgxczqqbqiyhrukwv = 61440;
   private static final String bndjxfsodfelxakeetv = "\n[truncated: UTF-8 section budget]\n";

   public static String bkctflqpmnptkckehdv(String var0, List<String> var1, List<String> var2, List<String> var3, List<String> var4, List<String> var5) {
      return bfxqezogxjgsojjjzvw("", var0, 16384)
         + bkctflqpmnptkckehdv("Recent admitted actions and first related MOVE/TickEnd:", var1, 16384)
         + bkctflqpmnptkckehdv("Recent trace:", var2, 8192)
         + bkctflqpmnptkckehdv("Recent order candidates (local evidence only):", var3, 4096)
         + bkctflqpmnptkckehdv("Last block placements (local admission only, not wire/ACK):", var4, 12288)
         + bkctflqpmnptkckehdv("Last native inputs (forward,backward,left,right; jump/shift/sprint):", var5, 4096);
   }

   private bckipyeezrozxhdqzvm() {
   }

   public static String bkctflqpmnptkckehdv(String var0, List<String> var1, List<String> var2, List<String> var3) {
      return bfxqezogxjgsojjjzvw("", var0, 20480)
         + bkctflqpmnptkckehdv("Recent admitted actions and first related MOVE/TickEnd:", var1, 24576)
         + bkctflqpmnptkckehdv("Recent trace:", var2, 12288)
         + bkctflqpmnptkckehdv("Recent order candidates (local evidence only):", var3, 4096);
   }

   private static String bfxqezogxjgsojjjzvw(String var0, String var1, int var2) {
      String var3 = var0.isEmpty() ? "" : var0 + "\n";
      String var4 = (var1 == null ? "unavailable" : var1) + "\n";
      int var5 = var2 - bdzzsdelnrxpmwxmmmu(var3);
      return bdzzsdelnrxpmwxmmmu(var4) <= var5
         ? var3 + var4
         : var3 + bzkstwxwvmfnbzwwxya(var4, var5 - bdzzsdelnrxpmwxmmmu("\n[truncated: UTF-8 section budget]\n")) + "\n[truncated: UTF-8 section budget]\n";
   }

   private static String bkctflqpmnptkckehdv(String var0, List<String> var1, int var2) {
      String var3 = var0 + "\n";
      int var4 = var2 - bdzzsdelnrxpmwxmmmu(var3) - bdzzsdelnrxpmwxmmmu("\n[truncated: UTF-8 section budget]\n");
      ArrayDeque var5 = new ArrayDeque();
      boolean var6 = false;
      if (var1 != null) {
         for (int var7 = var1.size() - 1; var7 >= 0; var7--) {
            String var8 = var1.get(var7) + "\n";
            int var9 = bdzzsdelnrxpmwxmmmu(var8);
            if (var9 > var4) {
               var6 = true;
               if (var5.isEmpty()) {
                  var5.addFirst(bzkstwxwvmfnbzwwxya(var8, var4 - 1) + "\n");
               }
               break;
            }

            var5.addFirst(var8);
            var4 -= var9;
         }
      }

      return var3 + (var6 ? "\n[truncated: UTF-8 section budget]\n" : "") + String.join("", var5);
   }

   private static int bdzzsdelnrxpmwxmmmu(String var0) {
      return var0.getBytes(StandardCharsets.UTF_8).length;
   }

   private static String bzkstwxwvmfnbzwwxya(String var0, int var1) {
      int var2 = 0;
      int var3 = 0;

      while (var2 < var0.length()) {
         int var4 = var0.codePointAt(var2);
         int var5 = var4 <= 127 ? 1 : (var4 <= 2047 ? 2 : (var4 >= 55296 && var4 <= 57343 ? 1 : (var4 <= 65535 ? 3 : 4)));
         if (var3 + var5 > var1) {
            break;
         }

         var3 += var5;
         var2 += Character.charCount(var4);
      }

      return var0.substring(0, var2);
   }
}
