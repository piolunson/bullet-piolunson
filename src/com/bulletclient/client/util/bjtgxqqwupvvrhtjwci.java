package com.bulletclient.client.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class bjtgxqqwupvvrhtjwci {
   private static final bjtgxqqwupvvrhtjwci bmbwmaibdsuawatcmaw = new bjtgxqqwupvvrhtjwci();
   private final ScheduledExecutorService bwxqfljtdkqraptbhbb = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Bullet Spotify audio supervisor");
      var1.setDaemon(true);
      return var1;
   });
   private volatile bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv bsboqitakebsnezbiwv;
   private final bazvxmnmahfyotnzltp bgrtyilhckoxorchult = new bazvxmnmahfyotnzltp(this.bwxqfljtdkqraptbhbb);
   private volatile bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv bhlfxzchdfqpiqnktws = bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;

   private bjtgxqqwupvvrhtjwci() {
      this.bwxqfljtdkqraptbhbb.scheduleAtFixedRate(this::bfizqiymsdnzzwofdcj, 1L, 1L, TimeUnit.SECONDS);
   }

   public static bjtgxqqwupvvrhtjwci bhovaistjwuymwxyqmc() {
      return bmbwmaibdsuawatcmaw;
   }

   public bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv beicjxixzdhgixagorv() {
      bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var1 = this.bsboqitakebsnezbiwv;
      return var1 != null && this.benumylyzzmtucdkghr(var1) ? this.bhlfxzchdfqpiqnktws : bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
   }

   public synchronized void bvvyqgfjbqncfbsiakk() {
      if (this.bsboqitakebsnezbiwv == null
         && !this.bgrtyilhckoxorchult.biloditjmzrqydsiacs()
         && System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows")) {
         bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var1 = bmbgtfexqjmlowzobzx.bxmggqplyvxurqxhhye();
         if (var1 != null) {
            bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var2 = new bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv(var1);
            this.bsboqitakebsnezbiwv = var2;
            this.bhlfxzchdfqpiqnktws = bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
            var2.bvdixwcecgjwapagaoh = new Thread(() -> this.bkctflqpmnptkckehdv(var2), "Bullet Spotify audio");
            var2.bvdixwcecgjwapagaoh.setDaemon(true);
            var2.bvdixwcecgjwapagaoh.start();
         }
      }
   }

   public synchronized void bhuxhnxxrbwerwqeisb() {
      bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var1 = this.bsboqitakebsnezbiwv;
      this.bsboqitakebsnezbiwv = null;
      this.bhlfxzchdfqpiqnktws = bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
      if (var1 != null) {
         var1.bbyqkpbgykuxfyclqxa = false;
         this.bgrtyilhckoxorchult.bkctflqpmnptkckehdv(var1.bvdixwcecgjwapagaoh, () -> var1.bwhcgsnudijdiqljcjb, var1.beliscxmasxzwldsntd);
      }
   }

   public synchronized CompletableFuture<bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw> bpoznkrnbieaxcuohek() {
      return this.boaaprbgylwfknkioeb(this.bvydzemmnzndbimepcp());
   }

   public synchronized long bvydzemmnzndbimepcp() {
      return this.bgrtyilhckoxorchult.bcjowjuvrupoexaqfuy();
   }

   public synchronized CompletableFuture<bazvxmnmahfyotnzltp.bfxqezogxjgsojjjzvw> boaaprbgylwfknkioeb(long var1) {
      this.bhuxhnxxrbwerwqeisb();
      return this.bgrtyilhckoxorchult.bjqyaidicnmfcmgbrib(var1).thenApply(var1x -> {
         synchronized (this) {
            if (this.bsboqitakebsnezbiwv == null) {
               this.bhlfxzchdfqpiqnktws = bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
            }

            return var1x;
         }
      });
   }

   private void bkctflqpmnptkckehdv(bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var1) {
      try {
         if (this.benumylyzzmtucdkghr(var1)) {
            Path var2 = var1.beliscxmasxzwldsntd.bytteyvhngibwugnnoe("bullet-spotify-audio-");

            for (String var6 : new String[]{"spotify-audio.ps1", "spotify-audio.cs"}) {
               InputStream var7 = bjtgxqqwupvvrhtjwci.class.getResourceAsStream("/assets/bullet/" + var6);

               try {
                  if (var7 == null) {
                     throw new IOException("Missing Spotify audio helper");
                  }

                  var1.beliscxmasxzwldsntd.bkctflqpmnptkckehdv(var2, var6, var7);
               } catch (Throwable var34) {
                  if (var7 != null) {
                     try {
                        var7.close();
                     } catch (Throwable var29) {
                        var34.addSuppressed(var29);
                     }
                  }

                  throw var34;
               }

               if (var7 != null) {
                  var7.close();
               }
            }

            String var37 = System.getenv("SystemRoot");
            if (var37 == null) {
               throw new IOException("Windows installation path is unavailable");
            }

            Path var38 = Path.of(var37, "System32", "WindowsPowerShell", "v1.0", "powershell.exe");
            String var39 = Long.toString(ProcessHandle.current().pid());
            String var40 = Long.toString(((Instant)ProcessHandle.current().info().startInstant().orElse(Instant.EPOCH)).toEpochMilli());

            while (this.benumylyzzmtucdkghr(var1)) {
               Process var41 = null;

               try {
                  var1.bjhxpbdioxzfmrxbyzr = var1.bzugqgqcehpekzblomc = System.nanoTime();
                  var41 = new ProcessBuilder(
                        new String[]{
                           var38.toString(),
                           "-NoProfile",
                           "-NonInteractive",
                           "-Mta",
                           "-WindowStyle",
                           "Hidden",
                           "-File",
                           var2.resolve("spotify-audio.ps1").toString(),
                           "-ParentPid",
                           var39,
                           "-ParentStartedMs",
                           var40
                        }
                     )
                     .redirectError(Redirect.DISCARD)
                     .start();
                  var1.bwhcgsnudijdiqljcjb = var41;
                  if (!this.benumylyzzmtucdkghr(var1)) {
                     return;
                  }

                  BufferedReader var8 = new BufferedReader(new InputStreamReader(var41.getInputStream(), StandardCharsets.UTF_8));

                  String var9;
                  try {
                     while (this.benumylyzzmtucdkghr(var1) && (var9 = bkctflqpmnptkckehdv(var8)) != null) {
                        if (!var9.isBlank()) {
                           bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv var10 = bsbkrnouqymfxuvyujk(var9);
                           var1.bzugqgqcehpekzblomc = System.nanoTime();
                           this.bkctflqpmnptkckehdv(var1, var10);
                        }
                     }
                  } catch (Throwable var31) {
                     try {
                        var8.close();
                     } catch (Throwable var30) {
                        var31.addSuppressed(var30);
                     }

                     throw var31;
                  }

                  var8.close();
               } catch (RuntimeException | IOException var32) {
               } finally {
                  bkctflqpmnptkckehdv(var41);
                  if (var41 != null && var41.isAlive() && var1.bbyqkpbgykuxfyclqxa) {
                     var41.waitFor(250L, TimeUnit.MILLISECONDS);
                  }

                  if (var1.bwhcgsnudijdiqljcjb == var41 && (var41 == null || !var41.isAlive())) {
                     var1.bwhcgsnudijdiqljcjb = null;
                  }

                  this.bkctflqpmnptkckehdv(var1, bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz);
               }

               if (var1.bwhcgsnudijdiqljcjb != null && var1.bwhcgsnudijdiqljcjb.isAlive()) {
                  return;
               }

               if (this.benumylyzzmtucdkghr(var1)) {
                  Thread.sleep(2000L);
               }
            }

            return;
         }
      } catch (InterruptedException | IOException var35) {
         Thread.currentThread().interrupt();
         return;
      } finally {
         this.bwxqfljtdkqraptbhbb
            .execute(() -> this.bgrtyilhckoxorchult.benumylyzzmtucdkghr(var1.bvdixwcecgjwapagaoh, () -> var1.bwhcgsnudijdiqljcjb, var1.beliscxmasxzwldsntd));
      }
   }

   private static bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv bsbkrnouqymfxuvyujk(String var0) throws IOException {
      JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
      if (!var1.has("ready") || !var1.get("ready").getAsBoolean()) {
         return bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
      } else if (var1.has("units") && "linear_rms_v1".equals(var1.get("units").getAsString())) {
         if (var1.has("bands") && var1.get("bands").isJsonArray() && var1.getAsJsonArray("bands").size() == 32) {
            double[] var2 = new double[32];

            for (int var3 = 0; var3 < var2.length; var3++) {
               var2[var3] = var1.getAsJsonArray("bands").get(var3).getAsDouble();
               if (!Double.isFinite(var2[var3]) || var2[var3] < 0.0 || var2[var3] > 1.0) {
                  throw new IOException("Invalid audio band level");
               }
            }

            return new bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv(var2, System.nanoTime());
         } else {
            throw new IOException("Invalid audio band count");
         }
      } else {
         throw new IOException("Unexpected audio band units");
      }
   }

   private static String bkctflqpmnptkckehdv(BufferedReader var0) throws IOException {
      StringBuilder var1 = new StringBuilder();

      int var2;
      while ((var2 = var0.read()) != -1) {
         if (var2 == 10) {
            return var1.toString();
         }

         if (var2 != 13) {
            var1.append((char)var2);
         }

         if (var1.length() > 8192) {
            throw new IOException("Audio helper packet is too large");
         }
      }

      return var1.isEmpty() ? null : var1.toString();
   }

   private synchronized void bkctflqpmnptkckehdv(bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var1, bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv var2) {
      if (this.benumylyzzmtucdkghr(var1)) {
         this.bhlfxzchdfqpiqnktws = var2;
      }
   }

   private boolean benumylyzzmtucdkghr(bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var1) {
      return var1.bbyqkpbgykuxfyclqxa && this.bsboqitakebsnezbiwv == var1 && var1.bvwurufewjghrphnpdr.bvsrsbxwseagvdixsoh();
   }

   private synchronized void bfizqiymsdnzzwofdcj() {
      if (this.bsboqitakebsnezbiwv == null && !this.bgrtyilhckoxorchult.biloditjmzrqydsiacs()) {
         this.bhlfxzchdfqpiqnktws = bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
      }

      bjtgxqqwupvvrhtjwci.bkctflqpmnptkckehdv var1 = this.bsboqitakebsnezbiwv;
      if (var1 != null && !var1.bvwurufewjghrphnpdr.bvsrsbxwseagvdixsoh()) {
         this.bhuxhnxxrbwerwqeisb();
      } else {
         Process var2 = var1 == null ? null : var1.bwhcgsnudijdiqljcjb;
         long var3 = System.nanoTime();
         if (var1 != null
            && var2 != null
            && var3 - var1.bjhxpbdioxzfmrxbyzr > TimeUnit.SECONDS.toNanos(15L)
            && var3 - var1.bzugqgqcehpekzblomc > TimeUnit.SECONDS.toNanos(2L)) {
            this.bhlfxzchdfqpiqnktws = bxjhfenqzeprzohqnlr.bkctflqpmnptkckehdv.bvwnepjmdkywdvysulz;
            bkctflqpmnptkckehdv(var2);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(Process var0) {
      if (var0 != null && var0.isAlive()) {
         var0.destroyForcibly();
      }
   }

   private static final class bkctflqpmnptkckehdv {
      final bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv bvwurufewjghrphnpdr;
      final bybdmbyuaazegriicty beliscxmasxzwldsntd = new bybdmbyuaazegriicty(
         var0 -> bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Session file cleanup pending [" + var0.code() + "]: " + var0.path())
      );
      volatile boolean bbyqkpbgykuxfyclqxa = true;
      volatile Process bwhcgsnudijdiqljcjb;
      volatile Thread bvdixwcecgjwapagaoh;
      volatile long bzugqgqcehpekzblomc;
      volatile long bjhxpbdioxzfmrxbyzr;

      bkctflqpmnptkckehdv(bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var1) {
         this.bvwurufewjghrphnpdr = var1;
      }
   }
}
