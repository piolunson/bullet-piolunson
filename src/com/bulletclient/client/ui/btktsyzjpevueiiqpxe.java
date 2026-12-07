package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.balpwbirdtcjsyomfzp;
import com.bulletclient.client.util.bepdoysokkaokjgcnpg;
import com.bulletclient.client.util.brldcjxawxwtrmxcasb;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_1011.class_1012;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public final class btktsyzjpevueiiqpxe {
   private static final long befanmcjvfyiujyiovl = TimeUnit.SECONDS.toNanos(60L);
   private static final int btnhmjowvzbarlhiddc = 8;
   private static final Object bwdafbljtxjaccxxqnr = new Object();
   private static final HttpClient btdkkioknjlwdzcplvj = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3L)).followRedirects(Redirect.NEVER).build();
   private static final ExecutorService bhvrmzizuluqmrujjrl = Executors.newSingleThreadExecutor(var0 -> benumylyzzmtucdkghr("Bullet Discord avatar", var0));
   private static final ExecutorService bahmgznsdgelwetnvou = Executors.newSingleThreadExecutor(var0 -> benumylyzzmtucdkghr("Bullet avatar preferences", var0));
   private static final ExecutorService bjmyutjjshxoobyiesu = Executors.newSingleThreadExecutor(var0 -> benumylyzzmtucdkghr("Bullet avatar file picker", var0));
   private static final ScheduledExecutorService bcbyyjufidprxdunizf = Executors.newSingleThreadScheduledExecutor(
      var0 -> benumylyzzmtucdkghr("Bullet Discord avatar timeout", var0)
   );
   private static btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx bazxalvsecncrjrfjkj;
   private static long bhchzcpptyvoksmewkr;
   private static btktsyzjpevueiiqpxe.benumylyzzmtucdkghr bqsiqttbwphyyrdcvsj;
   private static boolean btbqzbgmiguxoddynow;
   private static long bhjizpbtgdzhfwbudto;
   private static btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv bwligtdwhaskfsydeva;
   private static bepdoysokkaokjgcnpg bisdvlgirnaszpjlvju = bepdoysokkaokjgcnpg.DEFAULT;
   private static boolean bmkyomauqwxnprvrqtv;
   private static boolean blbquzhgydqonxncsuc;
   private static boolean bwoqzyofanfoigagejj;
   private static boolean bugxijhhiqskoyjhtbd;
   private static boolean bttspqeqlwfxyldloem;
   private static long bkwrbhmmerohivadjex;
   private static String bjvfcgdbjvusiioeilh = "";
   private static String bxzshxmhngwxxrqfdxj = "Loading avatar preferences";

   private btktsyzjpevueiiqpxe() {
   }

   public static bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv bkridyonlpbpxwyrruu() {
      bjsnxdlabrixphattzh();
      synchronized (bwdafbljtxjaccxxqnr) {
         return bisdvlgirnaszpjlvju.source();
      }
   }

   public static String bafevplonfziefhftbe() {
      bjsnxdlabrixphattzh();
      synchronized (bwdafbljtxjaccxxqnr) {
         return bjvfcgdbjvusiioeilh;
      }
   }

   public static String status() {
      bjsnxdlabrixphattzh();
      synchronized (bwdafbljtxjaccxxqnr) {
         return bxzshxmhngwxxrqfdxj;
      }
   }

   public static boolean btgxnasqqudfuhpnusd() {
      synchronized (bwdafbljtxjaccxxqnr) {
         return bwoqzyofanfoigagejj;
      }
   }

   public static void bkctflqpmnptkckehdv(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv var0) {
      bjsnxdlabrixphattzh();
      synchronized (bwdafbljtxjaccxxqnr) {
         bepdoysokkaokjgcnpg var1 = new bepdoysokkaokjgcnpg(var0, bisdvlgirnaszpjlvju.localFile());
         bisdvlgirnaszpjlvju = var1;
         bugxijhhiqskoyjhtbd = true;
         bkwrbhmmerohivadjex++;
      }

      bupjcdexpmkvgzzrtxp();
      bstmnnhrfaiitiynynp();
   }

   public static void bhxqotgssmnhsolyerz(Path var0) {
      if (var0 != null) {
         Path var1 = var0.toAbsolutePath().normalize();
         String var2 = var1.getFileName() == null ? "" : var1.getFileName().toString();
         String var3 = var2.toLowerCase(Locale.ROOT);
         if (!var3.endsWith(".png") && !var3.endsWith(".jpg") && !var3.endsWith(".jpeg") && !var3.endsWith(".gif")) {
            synchronized (bwdafbljtxjaccxxqnr) {
               bxzshxmhngwxxrqfdxj = "Choose a PNG, JPG or GIF file";
            }
         } else {
            bjsnxdlabrixphattzh();
            bepdoysokkaokjgcnpg var4 = new bepdoysokkaokjgcnpg(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.LOCAL, var1.toString());
            synchronized (bwdafbljtxjaccxxqnr) {
               bisdvlgirnaszpjlvju = var4;
               bugxijhhiqskoyjhtbd = true;
               bttspqeqlwfxyldloem = true;
               bjvfcgdbjvusiioeilh = var2;
               bkwrbhmmerohivadjex++;
            }

            bupjcdexpmkvgzzrtxp();
            bstmnnhrfaiitiynynp();
         }
      }
   }

   public static void bxenybbhxjkuqzaayyg() {
      bjsnxdlabrixphattzh();
      String var0;
      synchronized (bwdafbljtxjaccxxqnr) {
         if (bwoqzyofanfoigagejj) {
            return;
         }

         bwoqzyofanfoigagejj = true;
         var0 = bisdvlgirnaszpjlvju.localFile();
      }

      bjmyutjjshxoobyiesu.execute(
         () -> {
            try {
               MemoryStack var1 = MemoryStack.stackPush();

               try {
                  PointerBuffer var27 = var1.mallocPointer(4);

                  for (String var6 : new String[]{"*.png", "*.jpg", "*.jpeg", "*.gif"}) {
                     var27.put(MemoryUtil.memAddress(var1.UTF8(var6)));
                  }

                  var27.flip();
                  String var28 = TinyFileDialogs.tinyfd_openFileDialog(
                     "Choose account avatar", var0.isEmpty() ? null : var0, var27, "PNG, JPG or animated GIF", false
                  );
                  class_310 var29 = class_310.method_1551();
                  if (var28 != null && var29 != null && var29.method_22108()) {
                     var29.execute(() -> bhxqotgssmnhsolyerz(Path.of(var28)));
                  }
               } catch (Throwable var24) {
                  if (var1 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var1 != null) {
                  var1.close();
               }
            } catch (LinkageError | RuntimeException var25) {
               synchronized (bwdafbljtxjaccxxqnr) {
                  bxzshxmhngwxxrqfdxj = "File picker unavailable";
               }
            } finally {
               synchronized (bwdafbljtxjaccxxqnr) {
                  bwoqzyofanfoigagejj = false;
               }
            }
         }
      );
   }

   public static void bxqegnymqbwnrqvpjqo() {
      bjsnxdlabrixphattzh();
      bupjcdexpmkvgzzrtxp();
   }

   private static void bjsnxdlabrixphattzh() {
      synchronized (bwdafbljtxjaccxxqnr) {
         if (bmkyomauqwxnprvrqtv) {
            return;
         }

         bmkyomauqwxnprvrqtv = true;
      }

      bahmgznsdgelwetnvou.execute(
         () -> {
            bepdoysokkaokjgcnpg var0;
            try {
               var0 = bepdoysokkaokjgcnpg.read(balwveeeyqsvmgtbgxt());
            } catch (LinkageError | RuntimeException var4) {
               var0 = bepdoysokkaokjgcnpg.DEFAULT;
            }

            synchronized (bwdafbljtxjaccxxqnr) {
               bisdvlgirnaszpjlvju = new bepdoysokkaokjgcnpg(
                  bugxijhhiqskoyjhtbd ? bisdvlgirnaszpjlvju.source() : var0.source(), bttspqeqlwfxyldloem ? bisdvlgirnaszpjlvju.localFile() : var0.localFile()
               );
               bjvfcgdbjvusiioeilh = bisdvlgirnaszpjlvju.localFile().isEmpty() ? "" : Path.of(bisdvlgirnaszpjlvju.localFile()).getFileName().toString();
               blbquzhgydqonxncsuc = true;
            }

            bupjcdexpmkvgzzrtxp();
         }
      );
   }

   private static Path balwveeeyqsvmgtbgxt() {
      return ConfigManager.bplvcsrhljnbrdcrqen().resolve("avatar.json");
   }

   private static void bstmnnhrfaiitiynynp() {
      long var0;
      synchronized (bwdafbljtxjaccxxqnr) {
         var0 = bkwrbhmmerohivadjex;
      }

      bahmgznsdgelwetnvou.execute(() -> {
         bepdoysokkaokjgcnpg var2;
         synchronized (bwdafbljtxjaccxxqnr) {
            if (var0 != bkwrbhmmerohivadjex) {
               return;
            }

            var2 = bisdvlgirnaszpjlvju;
         }

         try {
            bepdoysokkaokjgcnpg.write(balwveeeyqsvmgtbgxt(), var2);
         } catch (RuntimeException | IOException var7) {
            synchronized (bwdafbljtxjaccxxqnr) {
               bxzshxmhngwxxrqfdxj = "Avatar selected; preference save failed";
            }
         }
      });
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, brldcjxawxwtrmxcasb var1, int var2, int var3, int var4) {
      bjsnxdlabrixphattzh();
      if (var4 > 0) {
         bepdoysokkaokjgcnpg var5;
         synchronized (bwdafbljtxjaccxxqnr) {
            if (!blbquzhgydqonxncsuc) {
               benumylyzzmtucdkghr(var0, var2, var3, var4);
               return;
            }

            var5 = bisdvlgirnaszpjlvju;
         }

         if ((var5.source() != bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.DISCORD || var1 != null)
            && (var5.source() != bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.LOCAL || !var5.localFile().isEmpty())) {
            btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx var17 = var5.source() == bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.LOCAL
               ? new btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx(var5.source(), "local-appearance", var5.localFile())
               : new btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx(var5.source(), var1.discordId(), var1.avatarUrl());
            btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var7 = null;
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var8 = null;
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var10 = null;
            btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var9;
            synchronized (bwdafbljtxjaccxxqnr) {
               if (!var17.equals(bazxalvsecncrjrfjkj)) {
                  var7 = bqsiqttbwphyyrdcvsj;
                  var8 = bwligtdwhaskfsydeva;
                  bazxalvsecncrjrfjkj = var17;
                  bhchzcpptyvoksmewkr++;
                  bqsiqttbwphyyrdcvsj = null;
                  bwligtdwhaskfsydeva = null;
                  btbqzbgmiguxoddynow = false;
                  bhjizpbtgdzhfwbudto = 0L;
               }

               var9 = bqsiqttbwphyyrdcvsj;
               if (var9 == null && !btbqzbgmiguxoddynow && (bhjizpbtgdzhfwbudto == 0L || System.nanoTime() - bhjizpbtgdzhfwbudto >= 0L)) {
                  btbqzbgmiguxoddynow = true;
                  var10 = new btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var17, bhchzcpptyvoksmewkr);
                  bwligtdwhaskfsydeva = var10;
                  bxzshxmhngwxxrqfdxj = "Loading avatar";
               }
            }

            if (var8 != null) {
               var8.bqkygwxqiuclgvfqitn();
            }

            bkctflqpmnptkckehdv(var7);
            if (var10 != null) {
               bkctflqpmnptkckehdv(var10);
            }

            if (var9 == null) {
               benumylyzzmtucdkghr(var0, var2, var3, var4);
            } else {
               int var18 = var9.timeline.bgzuybapmtnvyoriaaq(Math.max(0L, System.nanoTime() - var9.startedNanos) / 1000000L);
               int var12 = var9.size + 2;
               var0.method_25302(
                  class_10799.field_56883,
                  var9.texture,
                  var2,
                  var3,
                  var18 % var9.columns * var12 + 1.0F,
                  var18 / var9.columns * var12 + 1.0F,
                  var4,
                  var4,
                  var9.size,
                  var9.size,
                  var9.width,
                  var9.height
               );
            }
         } else {
            bupjcdexpmkvgzzrtxp();
            synchronized (bwdafbljtxjaccxxqnr) {
               bxzshxmhngwxxrqfdxj = var5.source() == bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.LOCAL
                  ? "Choose a PNG, JPG or GIF file"
                  : "Discord profile unavailable";
            }

            benumylyzzmtucdkghr(var0, var2, var3, var4);
         }
      }
   }

   public static void bupjcdexpmkvgzzrtxp() {
      btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0;
      btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var1;
      synchronized (bwdafbljtxjaccxxqnr) {
         bxzshxmhngwxxrqfdxj = bisdvlgirnaszpjlvju.source() == bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.LOCAL && bisdvlgirnaszpjlvju.localFile().isEmpty()
            ? "Choose a PNG, JPG or GIF file"
            : "Loading avatar";
         if (bazxalvsecncrjrfjkj == null && bqsiqttbwphyyrdcvsj == null && bwligtdwhaskfsydeva == null && !btbqzbgmiguxoddynow) {
            return;
         }

         bhchzcpptyvoksmewkr++;
         bazxalvsecncrjrfjkj = null;
         var0 = bqsiqttbwphyyrdcvsj;
         var1 = bwligtdwhaskfsydeva;
         bqsiqttbwphyyrdcvsj = null;
         bwligtdwhaskfsydeva = null;
         btbqzbgmiguxoddynow = false;
         bhjizpbtgdzhfwbudto = 0L;
      }

      if (var1 != null) {
         var1.bqkygwxqiuclgvfqitn();
      }

      bkctflqpmnptkckehdv(var0);
   }

   private static void bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var0) {
      Future var1 = bhvrmzizuluqmrujjrl.submit(() -> benumylyzzmtucdkghr(var0));
      var0.bwtapayrlcvfqhhcqkz = var1;
      if (var0.bkrccuzswpqufawpvpx.get()) {
         var1.cancel(true);
      }
   }

   private static void benumylyzzmtucdkghr(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var0) {
      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var1 = null;
      ScheduledFuture var2 = bcbyyjufidprxdunizf.schedule(
         var0::bqkygwxqiuclgvfqitn, Math.max(0L, var0.bxbdigwnubhicurpotb - System.nanoTime()), TimeUnit.NANOSECONDS
      );

      try {
         var0.bxrkehpoffnnhtwvapd();
         boolean var4 = false;
         balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv var3;
         if (var0.bbrjhyshhkgdtelswwg.source == bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv.LOCAL) {
            Path var5 = Path.of(var0.bbrjhyshhkgdtelswwg.location);
            if (!Files.isRegularFile(var5, new LinkOption[0]) || Files.size(var5) > 8388608L) {
               throw new IOException("Invalid local avatar file");
            }

            try {
               InputStream var6 = Files.newInputStream(var5);

               try {
                  var0.brjibncdpqkzbnadwac = var6;
                  var3 = balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var6, var0), var0.bxbdigwnubhicurpotb);
               } catch (Throwable var26) {
                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var25) {
                        var26.addSuppressed(var25);
                     }
                  }

                  throw var26;
               }

               if (var6 != null) {
                  var6.close();
               }
            } finally {
               var0.brjibncdpqkzbnadwac = null;
            }
         } else {
            try {
               var3 = balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv(var0.bbrjhyshhkgdtelswwg.location, var0), var0.bxbdigwnubhicurpotb);
            } catch (IOException var28) {
               var0.bxrkehpoffnnhtwvapd();
               if (!var0.bbrjhyshhkgdtelswwg.location.endsWith(".gif?size=128")) {
                  throw var28;
               }

               var3 = balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(
                  bkctflqpmnptkckehdv(var0.bbrjhyshhkgdtelswwg.location.replace(".gif?size=128", ".png?size=128"), var0), var0.bxbdigwnubhicurpotb
               );
               var4 = true;
            }
         }

         var0.bxrkehpoffnnhtwvapd();
         var1 = bkctflqpmnptkckehdv(var3, var0, var4);
         class_310 var32 = class_310.method_1551();
         if (bfxqezogxjgsojjjzvw(var0) && var32 != null && var32.method_22108()) {
            var32.execute(() -> bkctflqpmnptkckehdv(var32, var0, var1));
            var1 = null;
            return;
         }
      } catch (RuntimeException | LinkageError | IOException var29) {
         bsxubcxqdnuuobulofm(var0);
         return;
      } catch (InterruptedException var30) {
         Thread.currentThread().interrupt();
         bsxubcxqdnuuobulofm(var0);
         return;
      } finally {
         var2.cancel(false);
         if (var1 != null) {
            var1.image.close();
         }
      }
   }

   private static btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv var0, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var1, boolean var2
   ) throws IOException {
      int var3 = var0.timeline().bvmwphbvcceimsitqjh();
      int var4 = var0.size();
      int var5 = var4 + 2;
      int var6 = (int)Math.ceil(Math.sqrt(var3));
      int var7 = (var3 + var6 - 1) / var6;
      class_1011 var8 = new class_1011(class_1012.field_4997, var6 * var5, var7 * var5, true);
      boolean var9 = false;

      btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var18;
      try {
         for (int var10 = 0; var10 < var3; var10++) {
            var1.bxrkehpoffnnhtwvapd();
            int var11 = var10 % var6 * var5;
            int var12 = var10 / var6 * var5;

            for (int var13 = 0; var13 < var5; var13++) {
               for (int var14 = 0; var14 < var5; var14++) {
                  var8.method_61941(
                     var11 + var14,
                     var12 + var13,
                     var0.biwzzcptwarlwsbpttu(var10, Math.max(0, Math.min(var4 - 1, var14 - 1)), Math.max(0, Math.min(var4 - 1, var13 - 1)))
                  );
               }
            }
         }

         var1.bxrkehpoffnnhtwvapd();
         var9 = true;
         var18 = new btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var8, var4, var6, var0.timeline(), var2);
      } finally {
         if (!var9) {
            var8.close();
         }
      }

      return var18;
   }

   private static byte[] bkctflqpmnptkckehdv(String var0, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var1) throws IOException, InterruptedException {
      var1.bxrkehpoffnnhtwvapd();
      HttpRequest var2 = HttpRequest.newBuilder(URI.create(var0))
         .timeout(Duration.ofSeconds(8L))
         .header("Accept", "image/gif, image/png, image/jpeg")
         .GET()
         .build();
      CompletableFuture var3 = btdkkioknjlwdzcplvj.sendAsync(var2, BodyHandlers.ofInputStream());
      var1.bdxdthfxyhhrfmlpnwq = var3;
      var3.whenComplete((var1x, var2x) -> {
         if (var1x != null && (var1.bkrccuzswpqufawpvpx.get() || System.nanoTime() - var1.bxbdigwnubhicurpotb >= 0L)) {
            bcbyyjufidprxdunizf.execute(() -> bkctflqpmnptkckehdv((InputStream)var1x.body()));
         }
      });
      if (var1.bkrccuzswpqufawpvpx.get()) {
         var3.cancel(true);
      }

      byte[] var6;
      try {
         HttpResponse var4 = (HttpResponse)var3.get(Math.max(1L, var1.bxbdigwnubhicurpotb - System.nanoTime()), TimeUnit.NANOSECONDS);

         try {
            InputStream var5 = (InputStream)var4.body();

            try {
               var1.brjibncdpqkzbnadwac = var5;
               var1.bxrkehpoffnnhtwvapd();
               if (var4.statusCode() != 200 || var4.headers().firstValueAsLong("Content-Length").orElse(0L) > 8388608L) {
                  throw new IOException("Unavailable Discord avatar");
               }

               var6 = bkctflqpmnptkckehdv(var5, var1);
            } catch (Throwable var23) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }
               }

               throw var23;
            }

            if (var5 != null) {
               var5.close();
            }
         } finally {
            var1.brjibncdpqkzbnadwac = null;
         }
      } catch (TimeoutException | ExecutionException var25) {
         var3.cancel(true);
         throw new IOException("Discord avatar request failed", var25);
      } catch (InterruptedException var26) {
         var1.bqkygwxqiuclgvfqitn();
         throw var26;
      } finally {
         var1.bdxdthfxyhhrfmlpnwq = null;
      }

      return var6;
   }

   private static byte[] bkctflqpmnptkckehdv(InputStream var0, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream(16384);
      byte[] var3 = new byte[8192];

      while (true) {
         var1.bxrkehpoffnnhtwvapd();
         int var4 = var0.read(var3, 0, Math.min(var3.length, 8388609 - var2.size()));
         var1.bxrkehpoffnnhtwvapd();
         if (var4 < 0) {
            return var2.toByteArray();
         }

         if (var2.size() + var4 > 8388608) {
            throw new IOException("Avatar exceeds the byte limit");
         }

         if (var4 != 0) {
            var2.write(var3, 0, var4);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_310 var0, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var1, btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2) {
      class_1011 var3 = var2.image;
      btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var4 = null;
      synchronized (bwdafbljtxjaccxxqnr) {
         if (bvvjsfohvxmiundfxqx(var1) && !var1.bkrccuzswpqufawpvpx.get() && System.nanoTime() - var1.bxbdigwnubhicurpotb < 0L && var0.method_22108()) {
            try {
               class_2960 var6 = class_2960.method_60655("bullet", "textures/account_avatar_" + var1.bahwgccjyffttraqave);
               int var7 = var3.method_4307();
               int var8 = var3.method_4323();
               var4 = new btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm(var3);
               var0.method_1531().method_4616(var6, var4);
               bqsiqttbwphyyrdcvsj = new btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var6, var7, var8, var2.size, var2.columns, var2.timeline, System.nanoTime());
               btbqzbgmiguxoddynow = false;
               bwligtdwhaskfsydeva = null;
               bhjizpbtgdzhfwbudto = 0L;
               bxzshxmhngwxxrqfdxj = var2.staticFallback
                  ? "Ready - static preview"
                  : (var2.timeline.bvmwphbvcceimsitqjh() > 1 ? "Ready - animated GIF" : "Ready");
            } catch (LinkageError | RuntimeException var10) {
               if (var4 != null) {
                  var4.close();
               } else {
                  var3.close();
               }

               btbqzbgmiguxoddynow = false;
               bwligtdwhaskfsydeva = null;
               bhjizpbtgdzhfwbudto = System.nanoTime() + befanmcjvfyiujyiovl;
               bxzshxmhngwxxrqfdxj = "Avatar unavailable - refresh or choose another image";
            }
         } else {
            var3.close();
            if (bvvjsfohvxmiundfxqx(var1)) {
               bsxubcxqdnuuobulofm(var1);
            }
         }
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var0) {
      synchronized (bwdafbljtxjaccxxqnr) {
         return bvvjsfohvxmiundfxqx(var0) && !var0.bkrccuzswpqufawpvpx.get();
      }
   }

   private static boolean bvvjsfohvxmiundfxqx(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var0) {
      return bhchzcpptyvoksmewkr == var0.bahwgccjyffttraqave && var0.bbrjhyshhkgdtelswwg.equals(bazxalvsecncrjrfjkj) && bwligtdwhaskfsydeva == var0;
   }

   private static void bsxubcxqdnuuobulofm(btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var0) {
      synchronized (bwdafbljtxjaccxxqnr) {
         if (bvvjsfohvxmiundfxqx(var0)) {
            btbqzbgmiguxoddynow = false;
            bwligtdwhaskfsydeva = null;
            bhjizpbtgdzhfwbudto = System.nanoTime() + befanmcjvfyiujyiovl;
            bxzshxmhngwxxrqfdxj = !var0.bkrccuzswpqufawpvpx.get() && System.nanoTime() - var0.bxbdigwnubhicurpotb < 0L
               ? "Image unavailable - use PNG, JPG or GIF up to 8 MiB"
               : "Avatar load timed out - refresh to retry";
         }
      }
   }

   private static void bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe.benumylyzzmtucdkghr var0) {
      if (var0 != null) {
         class_310 var1 = class_310.method_1551();
         if (var1 != null && var1.method_22108()) {
            var1.execute(() -> var1.method_1531().method_4615(var0.texture));
         }
      }
   }

   private static void benumylyzzmtucdkghr(class_332 var0, int var1, int var2, int var3) {
      var0.method_25294(var1, var2, var1 + var3, var2 + var3, -14670544);
      int var4 = Math.max(2, var3 / 4);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1 + (var3 - var4) / 2, var2 + var3 / 5, var4, var4, var4 / 2, -8682601);
      int var5 = Math.max(3, var3 * 3 / 5);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var1 + (var3 - var5) / 2, var2 + var3 / 2, var5, Math.max(2, var3 / 3), Math.max(1, var3 / 6), -8682601);
   }

   private static Thread benumylyzzmtucdkghr(String var0, Runnable var1) {
      Thread var2 = new Thread(var1, var0);
      var2.setDaemon(true);
      return var2;
   }

   private static void bkctflqpmnptkckehdv(InputStream var0) {
      try {
         var0.close();
      } catch (IOException var2) {
      }
   }

   static {
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> bupjcdexpmkvgzzrtxp());
   }

   private record benumylyzzmtucdkghr(
      class_2960 texture, int width, int height, int size, int columns, balpwbirdtcjsyomfzp.benumylyzzmtucdkghr timeline, long startedNanos
   ) {
   }

   private record bfxqezogxjgsojjjzvw(class_1011 image, int size, int columns, balpwbirdtcjsyomfzp.benumylyzzmtucdkghr timeline, boolean staticFallback) {
   }

   private static final class bkctflqpmnptkckehdv {
      final btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx bbrjhyshhkgdtelswwg;
      final long bahwgccjyffttraqave;
      final long bxbdigwnubhicurpotb = System.nanoTime() + TimeUnit.SECONDS.toNanos(8L);
      final AtomicBoolean bkrccuzswpqufawpvpx = new AtomicBoolean();
      volatile Future<?> bwtapayrlcvfqhhcqkz;
      volatile CompletableFuture<HttpResponse<InputStream>> bdxdthfxyhhrfmlpnwq;
      volatile InputStream brjibncdpqkzbnadwac;

      bkctflqpmnptkckehdv(btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx var1, long var2) {
         this.bbrjhyshhkgdtelswwg = var1;
         this.bahwgccjyffttraqave = var2;
      }

      void bqkygwxqiuclgvfqitn() {
         this.bkrccuzswpqufawpvpx.set(true);
         Future var1 = this.bwtapayrlcvfqhhcqkz;
         if (var1 != null) {
            var1.cancel(true);
         }

         CompletableFuture var2 = this.bdxdthfxyhhrfmlpnwq;
         if (var2 != null) {
            var2.whenComplete((var0, var1x) -> {
               if (var0 != null) {
                  btktsyzjpevueiiqpxe.bcbyyjufidprxdunizf.execute(() -> btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv((InputStream)var0.body()));
               }
            });
            var2.cancel(true);
         }

         InputStream var3 = this.brjibncdpqkzbnadwac;
         if (var3 != null) {
            btktsyzjpevueiiqpxe.bcbyyjufidprxdunizf.execute(() -> btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var3));
         }
      }

      void bxrkehpoffnnhtwvapd() throws IOException {
         if (this.bkrccuzswpqufawpvpx.get() || Thread.currentThread().isInterrupted() || System.nanoTime() - this.bxbdigwnubhicurpotb >= 0L) {
            throw new IOException("Avatar load cancelled or timed out");
         }
      }
   }

   private static final class bsxubcxqdnuuobulofm extends class_1043 {
      bsxubcxqdnuuobulofm(class_1011 var1) {
         super(() -> "Bullet Discord avatar", var1);
         this.field_63613 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
      }
   }

   private record bvvjsfohvxmiundfxqx(bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv source, String owner, String location) {
   }
}
