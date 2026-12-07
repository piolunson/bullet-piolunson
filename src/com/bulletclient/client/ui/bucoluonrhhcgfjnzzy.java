package com.bulletclient.client.ui;

import com.bulletclient.client.util.bwssdshpmgxymetfwqn;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;

final class bucoluonrhhcgfjnzzy {
   private static final List<String> brkiwzcfyolnikntnpq = new ArrayList();
   private static final Set<String> bxqxtpkyxdkfdvugdwg = new HashSet();
   private static int bczvghajaxizpdenqkf;
   private static int bevcpizwsunrwsconvq = -1;

   private bucoluonrhhcgfjnzzy() {
   }

   static void bfxqezogxjgsojjjzvw(boolean var0, String var1) {
      bevcpizwsunrwsconvq = benumylyzzmtucdkghr(bevcpizwsunrwsconvq, "backend=" + (var0 ? "recorded-density" : "procedural-fallback") + " reason=" + var1);
   }

   private static synchronized int benumylyzzmtucdkghr(int var0, String var1) {
      String var2 = Instant.now() + " " + var1;
      if (var0 < 0) {
         if (brkiwzcfyolnikntnpq.size() >= 5) {
            return -1;
         }

         var0 = brkiwzcfyolnikntnpq.size();
         brkiwzcfyolnikntnpq.add(var2);
      } else {
         brkiwzcfyolnikntnpq.set(var0, var2);
      }

      baekoevqgovzsctuajh();
      return var0;
   }

   static void bkctflqpmnptkckehdv(bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv var0, double var1, int var3, int var4) {
      String var5 = var0.width() + "x" + var0.height();
      if (bczvghajaxizpdenqkf < 3 && !bxqxtpkyxdkfdvugdwg.contains("surface-" + var5)) {
         bczvghajaxizpdenqkf++;
         double var6 = Math.min(6.0, Math.min(var0.width(), var0.height()) * 0.5);
         double var8 = Math.max(0.0, var0.width() - 2.0 * var6);
         double var10 = Math.max(0.0, var0.height() - 2.0 * var6);
         double var12 = bkctflqpmnptkckehdv(724.0, var8, var0.x());
         double var14 = bkctflqpmnptkckehdv(408.0, var10, var0.x());
         bgqurtxjxahwllrsdlj(
            "surface-" + var5,
            String.format(
               Locale.ROOT,
               "format=source-unit-crop-v1 viewportGui=%dx%d surface=%s outerGui=44 topCrop=[%.1f,%.1f] sideCrop=[%.1f,%.1f] speed=%.3f",
               var3,
               var4,
               var5,
               var12,
               var12 + Math.min(var8, 724.0),
               var14,
               var14 + Math.min(var10, 408.0),
               var1
            )
         );
      }
   }

   private static double bkctflqpmnptkckehdv(double var0, double var2, int var4) {
      double var5 = var0 - var2;
      double var7 = 255 - Math.abs(Math.floorMod(var4, 510) - 255);
      return var5 > 0.0 ? var5 - Math.abs(var7 % (2.0 * var5) - var5) : 0.0;
   }

   private static synchronized void bgqurtxjxahwllrsdlj(String var0, String var1) {
      if (brkiwzcfyolnikntnpq.size() < 5 && bxqxtpkyxdkfdvugdwg.add(var0)) {
         brkiwzcfyolnikntnpq.add(Instant.now() + " " + var1);
         baekoevqgovzsctuajh();
      }
   }

   private static void baekoevqgovzsctuajh() {
      try {
         Path var0 = FabricLoader.getInstance().getConfigDir().resolve("bclient/menu-smoke-state.txt");
         Files.createDirectories(var0.getParent());
         Files.write(var0, brkiwzcfyolnikntnpq, StandardCharsets.UTF_8);
      } catch (Exception var1) {
      }
   }
}
