package com.bulletclient.client.util;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class bjqqeimdrhocnvjgysu {
   private static final ArrayDeque<String> bhrbkmnqavqzqilazzw = new ArrayDeque();
   private static String bubxsitratdojyuppqh;
   private static int bsutzrurtcocubptkxt = Integer.MIN_VALUE;
   private static final ExecutorService bcdjbuuhuiofyasmzui = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Bullet spear diagnostics");
      var1.setDaemon(true);
      return var1;
   });
   private static Path bimsmrnbxtkryeqdyep;
   private static long revision;
   private static boolean bgbiomoqupjqcdwippy;

   private bjqqeimdrhocnvjgysu() {
   }

   public static synchronized void bkctflqpmnptkckehdv(File var0, String var1, int var2, String var3) {
      if (var0 != null && var1 != null) {
         if (!var1.equals(bubxsitratdojyuppqh) || var2 < bsutzrurtcocubptkxt || var2 - bsutzrurtcocubptkxt >= 20) {
            bubxsitratdojyuppqh = var1;
            bsutzrurtcocubptkxt = var2;
            bhrbkmnqavqzqilazzw.addLast(Instant.now() + " " + var1 + " " + var3);

            while (bhrbkmnqavqzqilazzw.size() > 96) {
               bhrbkmnqavqzqilazzw.removeFirst();
            }

            bimsmrnbxtkryeqdyep = var0.toPath().resolve("config/bclient/spear-dtap-debug.txt");
            revision++;
            if (!bgbiomoqupjqcdwippy) {
               bgbiomoqupjqcdwippy = true;
               bcdjbuuhuiofyasmzui.execute(bjqqeimdrhocnvjgysu::bnugayxdmraxexqdpoh);
            }
         }
      }
   }

   private static void bnugayxdmraxexqdpoh() {
      while (true) {
         List var0;
         Path var1;
         long var2;
         synchronized (bjqqeimdrhocnvjgysu.class) {
            var0 = List.copyOf(bhrbkmnqavqzqilazzw);
            var1 = bimsmrnbxtkryeqdyep;
            var2 = revision;
         }

         try {
            Files.createDirectories(var1.getParent());
            Files.write(var1, var0, StandardCharsets.UTF_8);
         } catch (SecurityException | IOException var8) {
         }

         synchronized (bjqqeimdrhocnvjgysu.class) {
            if (var2 == revision) {
               bgbiomoqupjqcdwippy = false;
               return;
            }
         }
      }
   }
}
