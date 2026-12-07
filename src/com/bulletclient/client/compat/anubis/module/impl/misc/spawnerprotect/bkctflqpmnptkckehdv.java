package com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect;

import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   private static final Logger bpmncwejtnyifgfkynm = LoggerFactory.getLogger("Anubis");
   private static final Gson bwigfxidxuztwwyqvfb = new Gson();
   private static final DateTimeFormatter bornucwaepknmtlcepd = DateTimeFormatter.ofPattern("dd.MM.yyyy • HH:mm:ss").withZone(ZoneId.of("Europe/Istanbul"));
   private static final int bytqezzzgtvvjqwxetq = 3;
   private static final double bbwtdiajlbhlmzcvxhi = 30.0;
   private static final Duration bnpluqpuobyambntrdz = Duration.ofSeconds(5L);
   private static final ThreadPoolExecutor bzwfdorxgcdeyrvgzkx = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue(64), var0 -> {
      Thread var1 = new Thread(var0, "Anubis-SpawnerProtect-Alerts");
      var1.setDaemon(true);
      return var1;
   }, (var0, var1) -> bpmncwejtnyifgfkynm.warn("[Anubis] Spawner Protect alert queue is full"));

   private bkctflqpmnptkckehdv() {
   }

   public static Map<String, Object> bkctflqpmnptkckehdv(String var0, String var1, boolean var2) {
      return Map.of("name", var0, "value", var1, "inline", var2);
   }

   public static String bkctflqpmnptkckehdv(String var0, String var1, int var2, List<Map<String, Object>> var3, Instant var4) {
      Map var5 = Map.of(
         "title",
         var0,
         "description",
         var1,
         "color",
         var2,
         "fields",
         new ArrayList(var3),
         "timestamp",
         var4.toString(),
         "author",
         Map.of("name", "ANUBIS  /  SPAWNER PROTECT"),
         "footer",
         Map.of("text", "Minecraft 1.21.11 • " + bornucwaepknmtlcepd.format(var4) + " (TR)")
      );
      return bwigfxidxuztwwyqvfb.toJson(Map.of("username", "Spawner Protect • Anubis", "allowed_mentions", Map.of("parse", List.of()), "embeds", List.of(var5)));
   }

   public static void btktsyzjpevueiiqpxe(String var0, String var1) {
      if (var0 != null && !var0.isBlank()) {
         bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var2 = bmbgtfexqjmlowzobzx.bxmggqplyvxurqxhhye();
         if (var2 != null) {
            bzwfdorxgcdeyrvgzkx.execute(() -> bkctflqpmnptkckehdv(var0.trim(), var1, var2));
         }
      }
   }

   private static void bkctflqpmnptkckehdv(String var0, String var1, bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var2) {
      int var3 = 0;

      while (true) {
         label56: {
            if (var3 < 3) {
               try {
                  HttpRequest var4 = HttpRequest.newBuilder(URI.create(var0))
                     .timeout(bnpluqpuobyambntrdz)
                     .header("Content-Type", "application/json; charset=utf-8")
                     .POST(BodyPublishers.ofString(var1, StandardCharsets.UTF_8))
                     .build();
                  if (!var2.bvsrsbxwseagvdixsoh()) {
                     return;
                  }

                  HttpResponse var5 = com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.badwqfassvbyyzxhwmw
                     .send(var4, BodyHandlers.ofString(StandardCharsets.UTF_8));
                  int var6 = var5.statusCode();
                  if (var6 >= 200 && var6 < 300) {
                     return;
                  }

                  if (var6 != 429 || var3 >= 2) {
                     bpmncwejtnyifgfkynm.warn("[Anubis] Spawner Protect alert failed (HTTP {})", var6);
                     return;
                  }

                  double var7 = btqrcmqinkfxbqptkfu((String)var5.body());
                  if (Double.isFinite(var7) && !(var7 > 30.0)) {
                     Thread.sleep((long)(Math.max(0.25, var7) * 1000.0) + 100L);
                     break label56;
                  }
               } catch (InterruptedException var9) {
                  Thread.currentThread().interrupt();
                  return;
               } catch (Exception var10) {
                  bpmncwejtnyifgfkynm.warn("[Anubis] Spawner Protect alert could not be sent ({})", var10.getClass().getSimpleName());
                  return;
               }
            }

            bpmncwejtnyifgfkynm.warn("[Anubis] Spawner Protect alerts are rate limited");
            return;
         }

         var3++;
      }
   }

   private static double btqrcmqinkfxbqptkfu(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
            return var1.has("retry_after") ? var1.get("retry_after").getAsDouble() : 1.0;
         } catch (RuntimeException var2) {
            return 1.0;
         }
      } else {
         return 1.0;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      static final HttpClient badwqfassvbyyzxhwmw = HttpClient.newBuilder()
         .connectTimeout(com.bulletclient.client.compat.anubis.module.impl.misc.spawnerprotect.bkctflqpmnptkckehdv.bnpluqpuobyambntrdz)
         .build();
   }
}
