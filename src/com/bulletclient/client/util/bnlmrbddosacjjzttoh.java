package com.bulletclient.client.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Objects;

final class bnlmrbddosacjjzttoh {
   private static volatile String bcbevrzoxsznbaolppb = "";
   private static final HttpClient bfffgmtwkcdpbjkkaaf = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NEVER).build();
   private static final int borvatzdupnivvqmatt = 16384;

   private bnlmrbddosacjjzttoh() {
   }

   static String bxtfxtnohsallpzifud() {
      return bcbevrzoxsznbaolppb;
   }

   static void bupjcdexpmkvgzzrtxp() {
      bcbevrzoxsznbaolppb = "";
   }

   static String biqfthtworrceqtofua(String var0) throws Exception {
      bupjcdexpmkvgzzrtxp();
      JsonObject var1 = new JsonObject();
      var1.addProperty("deviceId", bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns());
      var1.addProperty("sessionId", bagcqakzyzyuhkdqlkv.sessionId());
      if (var0 != null) {
         var1.addProperty("code", var0);
      }

      JsonObject var2 = benumylyzzmtucdkghr("/v3/pair/start", var1);
      String var3 = var2.get("id").getAsString();
      String var4 = var2.get("pollToken").getAsString();
      URI var5 = URI.create(var2.get("verificationUri").getAsString());
      if (!bkctflqpmnptkckehdv(var5)) {
         throw new IOException("Untrusted approval page");
      } else {
         String var6 = var2.get("userCode").getAsString();
         if (!var6.matches("[A-F0-9]{8}")) {
            throw new IOException("Invalid browser code");
         } else {
            bcbevrzoxsznbaolppb = var6;
            benumylyzzmtucdkghr(var5);
            JsonObject var7 = new JsonObject();
            var7.addProperty("id", var3);
            var7.addProperty("pollToken", var4);
            long var8 = System.nanoTime() + Duration.ofMinutes(5L).toNanos();

            while (System.nanoTime() < var8) {
               Thread.sleep(3000L);

               JsonObject var10;
               try {
                  var10 = benumylyzzmtucdkghr("/v3/pair/poll", var7);
               } catch (bnlmrbddosacjjzttoh.bkctflqpmnptkckehdv var12) {
                  continue;
               }

               if ("approved".equals(var10.get("status").getAsString())) {
                  String var11 = var10.get("code").getAsString();
                  if (!var11.matches("BC3_PAIR_[a-f0-9]{64}")) {
                     throw new IOException("Invalid approval");
                  }

                  return var11;
               }
            }

            throw new IOException("Approval expired");
         }
      }
   }

   private static JsonObject benumylyzzmtucdkghr(String var0, JsonObject var1) throws Exception {
      HttpRequest var2 = HttpRequest.newBuilder(URI.create(bagcqakzyzyuhkdqlkv.buokewurokpjtoncqkw() + var0))
         .timeout(Duration.ofSeconds(10L))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(var1.toString()))
         .build();

      HttpResponse var3;
      try {
         var3 = bfffgmtwkcdpbjkkaaf.send(var2, BodyHandlers.ofInputStream());
      } catch (IOException var8) {
         throw new bnlmrbddosacjjzttoh.bkctflqpmnptkckehdv();
      }

      InputStream var4 = (InputStream)var3.body();

      JsonObject var6;
      try {
         byte[] var5 = var4.readNBytes(16385);
         if (var5.length > 16384) {
            throw new IOException("Approval response too large");
         }

         if (var3.statusCode() == 429 || var3.statusCode() >= 500) {
            throw new bnlmrbddosacjjzttoh.bkctflqpmnptkckehdv();
         }

         if (var3.statusCode() != 200) {
            throw new IOException("Approval rejected");
         }

         var6 = JsonParser.parseString(new String(var5, StandardCharsets.UTF_8)).getAsJsonObject();
      } catch (Throwable var9) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var9.addSuppressed(var7);
            }
         }

         throw var9;
      }

      if (var4 != null) {
         var4.close();
      }

      return var6;
   }

   private static boolean bkctflqpmnptkckehdv(URI var0) {
      if (var0.getUserInfo() == null && var0.getFragment() == null && "/account".equals(var0.getPath())) {
         if ("https".equals(var0.getScheme()) && (var0.getPort() == -1 || var0.getPort() == 443) && "bulletclient.fun".equals(var0.getHost())) {
            return true;
         } else {
            URI var1 = URI.create(bagcqakzyzyuhkdqlkv.buokewurokpjtoncqkw());
            return var1.getScheme().equals(var0.getScheme()) && Objects.equals(var1.getHost(), var0.getHost()) && var1.getPort() == var0.getPort();
         }
      } else {
         return false;
      }
   }

   private static void benumylyzzmtucdkghr(URI var0) throws Exception {
      if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
         Desktop.getDesktop().browse(var0);
      } else {
         new ProcessBuilder(new String[]{"rundll32.exe", "url.dll,FileProtocolHandler", var0.toASCIIString()}).start();
      }
   }

   private static final class bkctflqpmnptkckehdv extends IOException {
   }
}
