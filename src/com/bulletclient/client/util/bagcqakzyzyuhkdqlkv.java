package com.bulletclient.client.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.Strictness;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.nio.channels.UnresolvedAddressException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.CodeSource;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.HexFormat;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.Flow.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
import net.fabricmc.loader.api.FabricLoader;

public final class bagcqakzyzyuhkdqlkv {
   private static final String bkhtrnmfljzpjqokomy = "https://bulletclient.fun";
   private static final String brradnarlnoxrarcxzf = "https://bullet-license.aroxst.workers.dev";
   private static final String bqevwjdorhtwxiwpkpn = "https://bullet-friends.aroxst.workers.dev";
   private static final Duration bwgvoidqbdurzmwillo = Duration.ofSeconds(6L);
   private static final int bvmkmfkjvvwvocuqikv = 131072;
   private static final Gson bhrnmsmujqndmodliux = new GsonBuilder().setStrictness(Strictness.STRICT).create();
   private static final SecureRandom brbddlrxvgjjttxqzkl = new SecureRandom();
   private static final String benjnkvwsdnlxmxeffw = bbvsepohjkhaaynmsvt();
   private static HttpClient bytqcfsaxzuareelgff;

   private bagcqakzyzyuhkdqlkv() {
   }

   public static String bwwqpvttbiuxascwqzs() {
      byte[] var0 = new byte[12];
      brbddlrxvgjjttxqzkl.nextBytes(var0);
      return Base64.getUrlEncoder().withoutPadding().encodeToString(var0);
   }

   public static String sessionId() {
      return benjnkvwsdnlxmxeffw;
   }

   public static String bbvsepohjkhaaynmsvt() {
      byte[] var0 = new byte[32];
      brbddlrxvgjjttxqzkl.nextBytes(var0);
      return HexFormat.of().formatHex(var0);
   }

   public static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bfxqezogxjgsojjjzvw(String var0, String var1, String var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("code", var0);
      var3.addProperty("deviceSecret", var1);
      var3.addProperty("sessionId", benjnkvwsdnlxmxeffw);
      var3.addProperty("deviceId", bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns());
      var3.addProperty("nonce", var2);
      var3.addProperty("version", bkwramhfaamvfuowhmz());
      String var4 = bisctjrvekexcwnromw.bkorconfpjkjvhhvzwi(var0);
      return var4.startsWith("/v3/") ? bvvjsfohvxmiundfxqx(var4, var3) : bfxqezogxjgsojjjzvw(var4, var3);
   }

   public static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(long var0, String var2, String var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("licenseId", var0);
      var4.addProperty("sessionId", benjnkvwsdnlxmxeffw);
      var4.addProperty("deviceId", bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns());
      var4.addProperty("deviceSecret", var2);
      var4.addProperty("nonce", var3);
      var4.addProperty("version", bkwramhfaamvfuowhmz());
      return bxespupezflugvkonkt(var0) ? bvvjsfohvxmiundfxqx("/v3/lease", var4) : bfxqezogxjgsojjjzvw("/v2/lease", var4);
   }

   static boolean bxespupezflugvkonkt(long var0) {
      return var0 >= 4000000000L;
   }

   public static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(long var0, String var2, String var3, String var4, String var5, String var6) {
      JsonObject var7 = new JsonObject();
      var7.addProperty("licenseId", var0);
      var7.addProperty("deviceId", var2);
      var7.addProperty("deviceSecret", var3);
      var7.addProperty("sessionId", var4);
      var7.addProperty("nonce", var5);
      var7.addProperty("name", var6);
      return bvvjsfohvxmiundfxqx("/v3/client/account/name", var7);
   }

   public static void bfxqezogxjgsojjjzvw(long var0, String var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("licenseId", var0);
      var3.addProperty("deviceId", bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns());
      var3.addProperty("deviceSecret", var2);
      var3.addProperty("sessionId", benjnkvwsdnlxmxeffw);
      var3.addProperty("nonce", bwwqpvttbiuxascwqzs());
      var3.addProperty("close", true);
      if (bxespupezflugvkonkt(var0)) {
         bvvjsfohvxmiundfxqx("/v3/lease", var3);
      } else {
         bfxqezogxjgsojjjzvw("/v2/lease", var3);
      }
   }

   public static String bjihiaqmruypcxsgtcj() {
      return bkwramhfaamvfuowhmz();
   }

   static bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      String var0, long var1, String var3, String var4, String var5, String var6, JsonObject var7
   ) {
      String var8 = switch (var0) {
         case "list", "publish", "download", "delete" -> "/v3/client/configs/" + var0;
         case "friends-activity" -> "/v3/client/friends/activity";
         case "friends-social" -> "/v3/client/friends/social";
         default -> null;
      };
      if (var8 == null) {
         return bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("PUBLIC_CONFIG_INVALID");
      } else {
         JsonObject var9 = var7.deepCopy();
         var9.addProperty("licenseId", var1);
         var9.addProperty("deviceId", var3);
         var9.addProperty("deviceSecret", var4);
         var9.addProperty("sessionId", var5);
         var9.addProperty("nonce", var6);
         var9.addProperty("version", bkwramhfaamvfuowhmz());
         var9.addProperty("minecraft", bkwramhfaamvfuowhmz());

         try {
            Path var19 = Path.of(bsnsgoscledcgljnroo.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            var9.addProperty("artifactSha", bsnsgoscledcgljnroo.bjbuqboszjjecjhwvtr(var19));
         } catch (Exception var15) {
            return bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("UNAPPROVED_BUILD");
         }

         String var20 = var9.toString();
         if (var20.getBytes(StandardCharsets.UTF_8).length > 131072) {
            return bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("PUBLIC_CONFIG_TOO_LARGE");
         } else {
            bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var11 = new bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr();

            try {
               String var12 = buokewurokpjtoncqkw();
               if (var0.equals("friends-social") && var12.startsWith("https://")) {
                  var12 = "https://bullet-friends.aroxst.workers.dev";
               }

               HttpResponse var13 = bvvjsfohvxmiundfxqx(var12, var8, var20);
               var11.bttsadoucdswlwvbfvy = var13.statusCode();
               JsonObject var14 = JsonParser.parseString(new String((byte[])var13.body(), StandardCharsets.UTF_8)).getAsJsonObject();
               var11.bbgfzfwhjhoeyyibukk = var11.bttsadoucdswlwvbfvy == 200
                  && var14.has("ok")
                  && var14.get("ok").isJsonPrimitive()
                  && var14.get("ok").getAsJsonPrimitive().isBoolean()
                  && var14.get("ok").getAsBoolean();
               var11.bfextttkikciqcxuiuo = var14;
               var11.blixfxrsmmxtnmlyqdc = var11.bbgfzfwhjhoeyyibukk ? "" : (var14.has("error") ? var14.get("error").getAsString() : "BAD_RESPONSE");
            } catch (InterruptedException var16) {
               Thread.currentThread().interrupt();
               var11.blixfxrsmmxtnmlyqdc = "CANCELLED";
            } catch (bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw var17) {
               var11.bttsadoucdswlwvbfvy = var17.bstknaawrowrjndydpo;
               var11.blixfxrsmmxtnmlyqdc = var17.bofwoqxyjlmhvviwtva;
            } catch (Exception var18) {
               var11.blixfxrsmmxtnmlyqdc = var11.bttsadoucdswlwvbfvy == 0 ? "NO_CONNECTION" : "BAD_RESPONSE";
            }

            return var11;
         }
      }
   }

   private static HttpResponse<byte[]> bkctflqpmnptkckehdv(HttpRequest var0) throws InterruptedException, ExecutionException, TimeoutException {
      return bkctflqpmnptkckehdv(var0, bwgvoidqbdurzmwillo.toNanos(), new AtomicInteger());
   }

   private static HttpResponse<byte[]> bkctflqpmnptkckehdv(HttpRequest var0, long var1, AtomicInteger var3) throws InterruptedException, ExecutionException, TimeoutException {
      CompletableFuture var4 = bybkwuyttaooplvwsla().sendAsync(var0, var1x -> {
         var3.set(var1x.statusCode());
         return new bagcqakzyzyuhkdqlkv.bkctflqpmnptkckehdv();
      });

      HttpResponse var5;
      try {
         var5 = (HttpResponse)var4.get(var1, TimeUnit.NANOSECONDS);
      } finally {
         if (!var4.isDone()) {
            var4.cancel(true);
         }
      }

      return var5;
   }

   private static String bfxqezogxjgsojjjzvw(Throwable var0) {
      boolean var1 = false;
      boolean var2 = false;
      boolean var3 = false;
      int var4 = 0;

      while (var0 != null && var4 < 16) {
         if (var0 instanceof SSLException) {
            return "NETWORK_TLS";
         }

         var1 |= var0 instanceof UnknownHostException || var0 instanceof UnresolvedAddressException;
         var2 |= var0 instanceof HttpTimeoutException || var0 instanceof TimeoutException;
         var3 |= var0 instanceof ConnectException;
         var4++;
         var0 = var0.getCause();
      }

      return var1 ? "NETWORK_DNS" : (var2 ? "NETWORK_TIMEOUT" : (var3 ? "NETWORK_CONNECT" : "NO_CONNECTION"));
   }

   private static HttpResponse<byte[]> bvvjsfohvxmiundfxqx(String var0, String var1, String var2) throws InterruptedException, bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw {
      String[] var3 = "https://bulletclient.fun".equals(var0)
         ? new String[]{"https://bulletclient.fun", "https://bullet-license.aroxst.workers.dev"}
         : new String[]{var0};
      long var4 = System.nanoTime();

      for (int var6 = 0; var6 < var3.length; var6++) {
         long var7 = bwgvoidqbdurzmwillo.toNanos() - (System.nanoTime() - var4);
         if (var7 <= 0L) {
            throw new bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw("NETWORK_TIMEOUT", 0, null);
         }

         long var9 = var6 + 1 < var3.length ? var7 / 2L : var7;
         long var11 = System.nanoTime();
         AtomicInteger var13 = new AtomicInteger();

         try {
            HttpRequest var14 = HttpRequest.newBuilder(URI.create(var3[var6] + var1))
               .timeout(Duration.ofNanos(var9))
               .header("content-type", "application/json")
               .POST(BodyPublishers.ofString(var2, StandardCharsets.UTF_8))
               .build();
            long var19 = Math.min(var9 - (System.nanoTime() - var11), bwgvoidqbdurzmwillo.toNanos() - (System.nanoTime() - var4));
            if (var19 <= 0L) {
               throw new TimeoutException();
            }

            return bkctflqpmnptkckehdv(var14, var19, var13);
         } catch (InterruptedException var17) {
            throw var17;
         } catch (Exception var18) {
            String var15 = var13.get() == 0 ? bfxqezogxjgsojjjzvw(var18) : "NETWORK_RESPONSE";
            boolean var16 = "NETWORK_DNS".equals(var15) || "NETWORK_CONNECT".equals(var15) || "NETWORK_TIMEOUT".equals(var15);
            if (!var16 || var13.get() != 0 || var6 + 1 >= var3.length || System.nanoTime() - var4 >= bwgvoidqbdurzmwillo.toNanos()) {
               throw new bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw(var15, var13.get(), var18);
            }
         }
      }

      throw new bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw("NO_CONNECTION", 0, null);
   }

   private static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bfxqezogxjgsojjjzvw(String var0, JsonObject var1) {
      try {
         HttpResponse var2 = bvvjsfohvxmiundfxqx(buokewurokpjtoncqkw(), var0, var1.toString());
         return bfxqezogxjgsojjjzvw(var2.statusCode(), new String((byte[])var2.body(), StandardCharsets.UTF_8));
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
         bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var7 = new bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx();
         var7.blixfxrsmmxtnmlyqdc = "CANCELLED";
         return var7;
      } catch (bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw var5) {
         bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var3 = new bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx();
         var3.bttsadoucdswlwvbfvy = var5.bstknaawrowrjndydpo;
         var3.blixfxrsmmxtnmlyqdc = var5.bofwoqxyjlmhvviwtva;
         return var3;
      } catch (Exception var6) {
         return new bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx();
      }
   }

   static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bfxqezogxjgsojjjzvw(int var0, String var1) {
      bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var2 = new bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx();
      var2.bttsadoucdswlwvbfvy = var0;
      var2.blixfxrsmmxtnmlyqdc = "BAD_RESPONSE";

      try {
         JsonObject var3 = (JsonObject)bhrnmsmujqndmodliux.fromJson(var1, JsonObject.class);
         if (var3 == null) {
            return var2;
         }

         if (var2.bttsadoucdswlwvbfvy != 200) {
            JsonElement var7 = var3.get("error");
            if (var7 != null && var7.isJsonPrimitive() && var7.getAsJsonPrimitive().isString()) {
               var2.blixfxrsmmxtnmlyqdc = var7.getAsString();
            }

            return var2;
         }

         JsonElement var4 = var3.get("ok");
         JsonElement var5 = var3.get("lease");
         if (var4 == null
            || !var4.isJsonPrimitive()
            || !var4.getAsJsonPrimitive().isBoolean()
            || !var4.getAsBoolean()
            || var5 == null
            || !var5.isJsonPrimitive()
            || !var5.getAsJsonPrimitive().isString()
            || var5.getAsString().isEmpty()) {
            return var2;
         }

         if (var3.has("licenseId")) {
            var2.brslhacffotbdawzalf = var3.get("licenseId").getAsLong();
         }

         if (var3.has("deviceSecret")) {
            var2.bigofloejihjeuwnycs = var3.get("deviceSecret").getAsString();
         }

         if (var3.has("tier")) {
            var2.bxbxoagtntyyoqvktnp = var3.get("tier").getAsString();
         }

         var2.bqaelfxgminarayfaup = var5.getAsString();
         var2.bbgfzfwhjhoeyyibukk = true;
         var2.blixfxrsmmxtnmlyqdc = "";
      } catch (RuntimeException var6) {
      }

      return var2;
   }

   private static synchronized HttpClient bybkwuyttaooplvwsla() {
      if (bytqcfsaxzuareelgff == null) {
         bytqcfsaxzuareelgff = HttpClient.newBuilder().connectTimeout(bwgvoidqbdurzmwillo).followRedirects(Redirect.NEVER).build();
      }

      return bytqcfsaxzuareelgff;
   }

   private static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bvvjsfohvxmiundfxqx(String var0, JsonObject var1) {
      try {
         var1.addProperty("version", bkwramhfaamvfuowhmz());
         Path var2 = Path.of(bsnsgoscledcgljnroo.class.getProtectionDomain().getCodeSource().getLocation().toURI());
         var1.addProperty("artifactSha", bsnsgoscledcgljnroo.bjbuqboszjjecjhwvtr(var2));
      } catch (Exception var3) {
         return bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx.bzbzouesqkhrvpxlmpi();
      }

      return bfxqezogxjgsojjjzvw(var0, var1);
   }

   static String buokewurokpjtoncqkw() {
      String var0 = System.getProperty("bullet.license.url");
      if (var0 != null && !var0.isEmpty() && bqgbafsuxplidhsmmmt()) {
         URI var1 = URI.create(var0);
         URI var2 = URI.create("https://bulletclient.fun");
         String var3 = var1.getHost();
         boolean var4 = "http".equals(var1.getScheme()) && ("localhost".equals(var3) || "127.0.0.1".equals(var3) || "[::1]".equals(var3));
         boolean var5 = "https".equals(var1.getScheme())
            && (var2.getHost().equals(var3) || URI.create("https://bullet-license.aroxst.workers.dev").getHost().equals(var3))
            && (var1.getPort() == -1 || var1.getPort() == 443);
         if ((var4 || var5)
            && var1.getUserInfo() == null
            && var1.getQuery() == null
            && var1.getFragment() == null
            && (var1.getPath().isEmpty() || "/".equals(var1.getPath()))) {
            return var0.endsWith("/") ? var0.substring(0, var0.length() - 1) : var0;
         } else {
            throw new IllegalArgumentException("Untrusted license endpoint");
         }
      } else {
         return "https://bulletclient.fun";
      }
   }

   private static boolean bqgbafsuxplidhsmmmt() {
      try {
         CodeSource var0 = bagcqakzyzyuhkdqlkv.class.getProtectionDomain().getCodeSource();
         return var0 != null
            && "file".equals(var0.getLocation().getProtocol())
            && Files.isDirectory(Path.of(var0.getLocation().toURI()), new LinkOption[0])
            && FabricLoader.getInstance().isDevelopmentEnvironment();
      } catch (LinkageError | Exception var1) {
         return false;
      }
   }

   private static String bkwramhfaamvfuowhmz() {
      return buuuwxrkhcvqfgqfdsm.bjihiaqmruypcxsgtcj();
   }

   public static final class benumylyzzmtucdkghr {
      public boolean bbgfzfwhjhoeyyibukk;
      public int bttsadoucdswlwvbfvy;
      public String blixfxrsmmxtnmlyqdc = "NO_CONNECTION";
      public JsonObject bfextttkikciqcxuiuo;

      public static bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr bshxgnxuijttnwgyqct(String var0) {
         bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var1 = new bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr();
         var1.blixfxrsmmxtnmlyqdc = var0;
         return var1;
      }
   }

   private static final class bfxqezogxjgsojjjzvw extends IOException {
      final String bofwoqxyjlmhvviwtva;
      final int bstknaawrowrjndydpo;

      bfxqezogxjgsojjjzvw(String var1, int var2, Throwable var3) {
         super(var1, var3);
         this.bofwoqxyjlmhvviwtva = var1;
         this.bstknaawrowrjndydpo = var2;
      }
   }

   private static final class bkctflqpmnptkckehdv implements BodySubscriber<byte[]> {
      private final CompletableFuture<byte[]> blyykkfivtxghzbaqdh = new CompletableFuture();
      private final ByteArrayOutputStream buhsjegugeyxqfdvofk = new ByteArrayOutputStream();
      private Subscription bbxwkyshzbkuoywulcm;

      public CompletionStage<byte[]> getBody() {
         return this.blyykkfivtxghzbaqdh;
      }

      public void onSubscribe(Subscription var1) {
         this.bbxwkyshzbkuoywulcm = var1;
         var1.request(Long.MAX_VALUE);
      }

      public void bygcbzhhqfasvdhrspw(List<ByteBuffer> var1) {
         for (ByteBuffer var3 : var1) {
            if (var3.remaining() > 131072 - this.buhsjegugeyxqfdvofk.size()) {
               this.bbxwkyshzbkuoywulcm.cancel();
               this.blyykkfivtxghzbaqdh.completeExceptionally(new IOException("License service response too large"));
               return;
            }

            byte[] var4 = new byte[var3.remaining()];
            var3.get(var4);
            this.buhsjegugeyxqfdvofk.writeBytes(var4);
         }
      }

      public void onError(Throwable var1) {
         this.blyykkfivtxghzbaqdh.completeExceptionally(var1);
      }

      public void onComplete() {
         this.blyykkfivtxghzbaqdh.complete(this.buhsjegugeyxqfdvofk.toByteArray());
      }
   }

   public static final class bvvjsfohvxmiundfxqx {
      public boolean bbgfzfwhjhoeyyibukk;
      public String blixfxrsmmxtnmlyqdc = "NO_CONNECTION";
      public int bttsadoucdswlwvbfvy = 0;
      public long brslhacffotbdawzalf;
      public String bigofloejihjeuwnycs;
      public String bqaelfxgminarayfaup;
      public String bxbxoagtntyyoqvktnp;
      private boolean bxtopifozaqsvfhpwrh;

      static bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx bzbzouesqkhrvpxlmpi() {
         bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var0 = new bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx();
         var0.blixfxrsmmxtnmlyqdc = "UNAPPROVED_BUILD";
         var0.bxtopifozaqsvfhpwrh = true;
         return var0;
      }

      boolean bouycvdjxqpywblzlci() {
         return this.bxtopifozaqsvfhpwrh || this.bttsadoucdswlwvbfvy == 403 && "UNAPPROVED_BUILD".equals(this.blixfxrsmmxtnmlyqdc);
      }

      public boolean bgdjvlmqcoxnoclrmxc() {
         if (this.blixfxrsmmxtnmlyqdc == null) {
            return false;
         } else {
            return switch (this.bttsadoucdswlwvbfvy) {
               case 401 -> "UNAUTHORIZED".equals(this.blixfxrsmmxtnmlyqdc) || "DEVICE_NOT_AUTHORIZED".equals(this.blixfxrsmmxtnmlyqdc);
               default -> false;
               case 403 -> {
                  String var1 = this.blixfxrsmmxtnmlyqdc;
                  switch (var1) {
                     case "REVOKED":
                     case "DEVICE_REVOKED":
                     case "LICENSE_REVOKED":
                     case "DEVICE_LIMIT":
                     case "DEVICE_MISMATCH":
                     case "EXPIRED":
                        yield true;
                     default:
                        yield false;
                  }
               }
               case 404 -> "UNKNOWN_DEVICE".equals(this.blixfxrsmmxtnmlyqdc) || "UNKNOWN_LICENSE".equals(this.blixfxrsmmxtnmlyqdc);
               case 410 -> "REVOKED".equals(this.blixfxrsmmxtnmlyqdc)
                  || "LICENSE_EXPIRED".equals(this.blixfxrsmmxtnmlyqdc)
                  || "LEGACY_LICENSES_RETIRED".equals(this.blixfxrsmmxtnmlyqdc);
            };
         }
      }
   }
}
