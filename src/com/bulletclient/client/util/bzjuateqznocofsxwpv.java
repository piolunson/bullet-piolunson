package com.bulletclient.client.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Base64;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class bzjuateqznocofsxwpv {
   private static final long bcdewebffprsfezumyx = TimeUnit.SECONDS.toNanos(5L);
   private static final int bvfblbwgumlthmxywcn = 1420000;
   private static final int bhsgqgtgsvugycfuzop = 1398104;
   private static final bzjuateqznocofsxwpv bwfhnnbpcizczwatinn = new bzjuateqznocofsxwpv();
   private final ScheduledExecutorService brmcrxtxemlikfurbdx = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Bullet Spotify supervisor");
      var1.setDaemon(true);
      return var1;
   });
   private volatile bzjuateqznocofsxwpv.bkctflqpmnptkckehdv bwfnuwemfzpwrwbamla;
   private final bazvxmnmahfyotnzltp bsjlfviaufxcirmhvhl = new bazvxmnmahfyotnzltp(this.brmcrxtxemlikfurbdx);
   private volatile bzjuateqznocofsxwpv.benumylyzzmtucdkghr bsmgpinmcpqhusvwhcp = bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING);

   private bzjuateqznocofsxwpv() {
      this.brmcrxtxemlikfurbdx.scheduleAtFixedRate(this::bfizqiymsdnzzwofdcj, 1L, 1L, TimeUnit.SECONDS);
   }

   public static bzjuateqznocofsxwpv bzejhfijuphazplitgu() {
      return bwfhnnbpcizczwatinn;
   }

   public void blcuianxrokctuxrgfl() {
      if (this.bwfnuwemfzpwrwbamla == null && this.bsmgpinmcpqhusvwhcp.value().status() == bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING) {
         this.bvvyqgfjbqncfbsiakk();
      }
   }

   public synchronized void bvvyqgfjbqncfbsiakk() {
      if (this.bwfnuwemfzpwrwbamla == null && !this.bsjlfviaufxcirmhvhl.biloditjmzrqydsiacs()) {
         bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var1 = bmbgtfexqjmlowzobzx.bxmggqplyvxurqxhhye();
         if (var1 != null) {
            if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows")) {
               this.bsmgpinmcpqhusvwhcp = bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.UNSUPPORTED);
            } else {
               bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var2 = new bzjuateqznocofsxwpv.bkctflqpmnptkckehdv(var1);
               this.bwfnuwemfzpwrwbamla = var2;
               this.bsmgpinmcpqhusvwhcp = bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.CONNECTING);
               Thread var3 = new Thread(() -> this.bkctflqpmnptkckehdv(var2), "Bullet Spotify media");
               var3.setDaemon(true);
               var2.bvdixwcecgjwapagaoh = var3;
               var3.start();
            }
         }
      }
   }

   public synchronized void bhuxhnxxrbwerwqeisb() {
      bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var1 = this.bwfnuwemfzpwrwbamla;
      this.bwfnuwemfzpwrwbamla = null;
      this.bsmgpinmcpqhusvwhcp = bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING);
      if (var1 != null) {
         var1.bbyqkpbgykuxfyclqxa = false;
         this.bsjlfviaufxcirmhvhl.bkctflqpmnptkckehdv(var1.bvdixwcecgjwapagaoh, () -> var1.bwhcgsnudijdiqljcjb);
      }
   }

   public synchronized CompletableFuture<bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw> bpoznkrnbieaxcuohek() {
      this.bhuxhnxxrbwerwqeisb();
      return this.bsjlfviaufxcirmhvhl.bzcaeklexoaewckmhhb().thenApply(var1 -> {
         synchronized (this) {
            if (this.bwfnuwemfzpwrwbamla == null) {
               this.bsmgpinmcpqhusvwhcp = bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING);
            }

            return var1;
         }
      });
   }

   public bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw bmazwgvaeunimdqtjsq() {
      bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var1 = this.bwfnuwemfzpwrwbamla;
      if (var1 != null && this.benumylyzzmtucdkghr(var1)) {
         bzjuateqznocofsxwpv.benumylyzzmtucdkghr var2 = this.bsmgpinmcpqhusvwhcp;
         bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var3 = var2.value();
         long var4 = Math.max(0L, System.nanoTime() - var2.receivedNanos());
         if (var3.status() == bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.READY && var4 > bcdewebffprsfezumyx) {
            return bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.ERROR).value();
         } else if (var3.status() == bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.READY && var3.playing() && var3.durationMillis() > 0L) {
            long var6 = var3.positionMillis() + (long)(TimeUnit.NANOSECONDS.toMillis(var4) * var2.rate());
            return new bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw(
               var3.status(),
               var3.title(),
               var3.artist(),
               var3.album(),
               Math.min(var3.durationMillis(), Math.max(0L, var6)),
               var3.durationMillis(),
               true,
               var3.artworkBase64(),
               var3.artworkKey()
            );
         } else {
            return var3;
         }
      } else {
         return bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING).value();
      }
   }

   private void bkctflqpmnptkckehdv(bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var1) {
      try {
         if (!this.benumylyzzmtucdkghr(var1)) {
            return;
         }

         InputStream var3 = bzjuateqznocofsxwpv.class.getResourceAsStream("/assets/bullet/spotify-media.ps1");

         String var2;
         try {
            if (var3 == null) {
               throw new IOException("Media helper missing");
            }

            var2 = new String(var3.readAllBytes(), StandardCharsets.UTF_8);
         } catch (Throwable var33) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var31) {
                  var33.addSuppressed(var31);
               }
            }

            throw var33;
         }

         if (var3 != null) {
            var3.close();
         }

         ProcessHandle var41 = ProcessHandle.current();
         var2 = var2.replace("__PARENT_PID__", Long.toString(var41.pid()))
            .replace("__PARENT_STARTED_MS__", Long.toString(((Instant)var41.info().startInstant().orElse(Instant.EPOCH)).toEpochMilli()));
         String var4 = Base64.getEncoder().encodeToString(var2.getBytes(StandardCharsets.UTF_16LE));
         String var5 = System.getenv("SystemRoot");
         Path var6 = Path.of(var5 == null ? "C:\\Windows" : var5, "System32", "WindowsPowerShell", "v1.0", "powershell.exe");
         if (!Files.isRegularFile(var6, new LinkOption[0])) {
            this.bkctflqpmnptkckehdv(var1, bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.UNSUPPORTED));
            return;
         }

         while (this.benumylyzzmtucdkghr(var1)) {
            Process var7 = null;

            try {
               var1.bzugqgqcehpekzblomc = System.nanoTime();
               var7 = new ProcessBuilder(new String[]{var6.toString(), "-NoProfile", "-NonInteractive", "-WindowStyle", "Hidden", "-EncodedCommand", var4})
                  .redirectError(Redirect.DISCARD)
                  .start();
               var1.bwhcgsnudijdiqljcjb = var7;
               if (!this.benumylyzzmtucdkghr(var1)) {
                  break;
               }

               BufferedReader var8 = new BufferedReader(new InputStreamReader(var7.getInputStream(), StandardCharsets.UTF_8));

               String var9;
               try {
                  while (this.benumylyzzmtucdkghr(var1) && (var9 = benumylyzzmtucdkghr(var8)) != null) {
                     if (!var9.isBlank()) {
                        bzjuateqznocofsxwpv.benumylyzzmtucdkghr var10 = this.bkctflqpmnptkckehdv(var9, var1);
                        var1.bzugqgqcehpekzblomc = System.nanoTime();
                        this.bkctflqpmnptkckehdv(var1, var10);
                     }
                  }
               } catch (Throwable var34) {
                  try {
                     var8.close();
                  } catch (Throwable var32) {
                     var34.addSuppressed(var32);
                  }

                  throw var34;
               }

               var8.close();
            } catch (RuntimeException | IOException var35) {
            } finally {
               bkctflqpmnptkckehdv(var7);
               if (var7 != null && var7.isAlive() && var1.bbyqkpbgykuxfyclqxa) {
                  var7.waitFor(250L, TimeUnit.MILLISECONDS);
               }

               if (var1.bwhcgsnudijdiqljcjb == var7 && (var7 == null || !var7.isAlive())) {
                  var1.bwhcgsnudijdiqljcjb = null;
               }
            }

            if (var1.bwhcgsnudijdiqljcjb != null && var1.bwhcgsnudijdiqljcjb.isAlive() || !this.benumylyzzmtucdkghr(var1)) {
               break;
            }

            var1.bgitmjveniygjozuajt = "";
            var1.bmqipygtmtreoafvkzy = "";
            this.bkctflqpmnptkckehdv(var1, bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.ERROR));
            Thread.sleep(3000L);
         }
      } catch (InterruptedException var37) {
         Thread.currentThread().interrupt();
      } catch (RuntimeException | IOException var38) {
         this.bkctflqpmnptkckehdv(var1, bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.ERROR));
      } finally {
         bkctflqpmnptkckehdv(var1.bwhcgsnudijdiqljcjb);
         if (var1.bwhcgsnudijdiqljcjb != null && !var1.bwhcgsnudijdiqljcjb.isAlive()) {
            var1.bwhcgsnudijdiqljcjb = null;
         }
      }
   }

   private bzjuateqznocofsxwpv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(String var1, bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var2) throws IOException {
      JsonObject var3 = JsonParser.parseString(var1).getAsJsonObject();
      String var4 = bvvjsfohvxmiundfxqx(var3, "status", 32);
      if (!"ready".equals(var4)) {
         var2.bmqipygtmtreoafvkzy = "";
         var2.bgitmjveniygjozuajt = "";
         return bfxqezogxjgsojjjzvw(
            "not_running".equals(var4) ? bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING : bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.ERROR
         );
      } else {
         String var5 = bvvjsfohvxmiundfxqx(var3, "sourceAppId", 256).toLowerCase(Locale.ROOT);
         if (var5.equals("spotify") || var5.equals("spotify.exe") || var5.startsWith("spotifyab.spotifymusic_") && var5.endsWith("!spotify")) {
            String var6 = bvvjsfohvxmiundfxqx(var3, "artworkKey", 64);
            if (!var6.equals(var2.bgitmjveniygjozuajt)) {
               var2.bmqipygtmtreoafvkzy = "";
               var2.bgitmjveniygjozuajt = var6;
            }

            if (var3.has("artworkBase64")) {
               String var7 = bvvjsfohvxmiundfxqx(var3, "artworkBase64", 1398104);
               if (!var7.isEmpty() && Base64.getDecoder().decode(var7).length > 1048576) {
                  throw new IOException("Artwork exceeds limit");
               }

               var2.bmqipygtmtreoafvkzy = var7;
            }

            long var19 = bkctflqpmnptkckehdv(var3, "durationMs", 0L, 86400000L);
            long var9 = bkctflqpmnptkckehdv(var3, "positionMs", 0L, var19);
            boolean var11 = "Playing".equals(bvvjsfohvxmiundfxqx(var3, "playbackStatus", 32));
            double var12 = var3.has("playbackRate") ? var3.get("playbackRate").getAsDouble() : 1.0;
            if (!Double.isFinite(var12) || var12 <= 0.0 || var12 > 4.0) {
               var12 = 1.0;
            }

            long var14 = bkctflqpmnptkckehdv(var3, "sampledUtcMs", 0L, Long.MAX_VALUE);
            long var16 = bkctflqpmnptkckehdv(var3, "timelineUpdatedUtcMs", 0L, Long.MAX_VALUE);
            if (var11 && var16 > 0L && var14 >= var16 && var19 > 0L) {
               var9 = Math.min(var19, var9 + (long)(Math.min(var14 - var16, 86400000L) * var12));
            }

            bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw var18 = new bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw(
               bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.READY,
               bvvjsfohvxmiundfxqx(var3, "title", 512),
               bvvjsfohvxmiundfxqx(var3, "artist", 512),
               bvvjsfohvxmiundfxqx(var3, "album", 512),
               var9,
               var19,
               var11,
               var2.bmqipygtmtreoafvkzy,
               var2.bgitmjveniygjozuajt
            );
            return new bzjuateqznocofsxwpv.benumylyzzmtucdkghr(var18, System.nanoTime(), var12);
         } else {
            throw new IOException("Unexpected media source");
         }
      }
   }

   private static String bvvjsfohvxmiundfxqx(JsonObject var0, String var1, int var2) throws IOException {
      if (var0.has(var1) && !var0.get(var1).isJsonNull()) {
         String var3 = var0.get(var1).getAsString();
         if (var3.length() > var2) {
            throw new IOException("Media field exceeds limit");
         } else {
            return var3;
         }
      } else {
         return "";
      }
   }

   private static long bkctflqpmnptkckehdv(JsonObject var0, String var1, long var2, long var4) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? Math.max(var2, Math.min(var4, var0.get(var1).getAsLong())) : var2;
   }

   private static String benumylyzzmtucdkghr(BufferedReader var0) throws IOException {
      StringBuilder var1 = new StringBuilder();

      int var2;
      while ((var2 = var0.read()) != -1) {
         if (var2 == 10) {
            return var1.toString();
         }

         if (var2 != 13 && var2 != 65279) {
            var1.append((char)var2);
         }

         if (var1.length() > 1420000) {
            throw new IOException("Media message exceeds limit");
         }
      }

      return var1.isEmpty() ? null : var1.toString();
   }

   private synchronized void bkctflqpmnptkckehdv(bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var1, bzjuateqznocofsxwpv.benumylyzzmtucdkghr var2) {
      if (this.benumylyzzmtucdkghr(var1)) {
         this.bsmgpinmcpqhusvwhcp = var2;
      }
   }

   private boolean benumylyzzmtucdkghr(bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var1) {
      return var1.bbyqkpbgykuxfyclqxa && this.bwfnuwemfzpwrwbamla == var1 && var1.blfbjlclxqnimtbjgbr.bvsrsbxwseagvdixsoh();
   }

   private void bfizqiymsdnzzwofdcj() {
      bzjuateqznocofsxwpv.bkctflqpmnptkckehdv var1;
      synchronized (this) {
         var1 = this.bwfnuwemfzpwrwbamla;
         if (var1 == null && !this.bsjlfviaufxcirmhvhl.biloditjmzrqydsiacs()) {
            this.bsmgpinmcpqhusvwhcp = bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.NOT_RUNNING);
         }

         if (var1 != null && !var1.blfbjlclxqnimtbjgbr.bvsrsbxwseagvdixsoh()) {
            this.bhuxhnxxrbwerwqeisb();
            return;
         }
      }

      if (var1 != null && var1.bwhcgsnudijdiqljcjb != null && System.nanoTime() - var1.bzugqgqcehpekzblomc > TimeUnit.SECONDS.toNanos(10L)) {
         this.bkctflqpmnptkckehdv(var1, bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx.ERROR));
         bkctflqpmnptkckehdv(var1.bwhcgsnudijdiqljcjb);
      }
   }

   private static void bkctflqpmnptkckehdv(Process var0) {
      if (var0 != null && var0.isAlive()) {
         var0.destroyForcibly();
      }
   }

   private static bzjuateqznocofsxwpv.benumylyzzmtucdkghr bfxqezogxjgsojjjzvw(bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx var0) {
      return new bzjuateqznocofsxwpv.benumylyzzmtucdkghr(
         new bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw(var0, "", "", "", 0L, 0L, false, "", ""), System.nanoTime(), 1.0
      );
   }

   private record benumylyzzmtucdkghr(bzjuateqznocofsxwpv.bfxqezogxjgsojjjzvw value, long receivedNanos, double rate) {
   }

   public record bfxqezogxjgsojjjzvw(
      bzjuateqznocofsxwpv.bvvjsfohvxmiundfxqx status,
      String title,
      String artist,
      String album,
      long positionMillis,
      long durationMillis,
      boolean playing,
      String artworkBase64,
      String artworkKey
   ) {
   }

   private static final class bkctflqpmnptkckehdv {
      final bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv blfbjlclxqnimtbjgbr;
      volatile boolean bbyqkpbgykuxfyclqxa = true;
      volatile Process bwhcgsnudijdiqljcjb;
      volatile Thread bvdixwcecgjwapagaoh;
      volatile long bzugqgqcehpekzblomc = System.nanoTime();
      String bmqipygtmtreoafvkzy = "";
      String bgitmjveniygjozuajt = "";

      bkctflqpmnptkckehdv(bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var1) {
         this.blfbjlclxqnimtbjgbr = var1;
      }
   }

   public static enum bvvjsfohvxmiundfxqx {
      CONNECTING,
      READY,
      NOT_RUNNING,
      UNSUPPORTED,
      ERROR;
   }
}
