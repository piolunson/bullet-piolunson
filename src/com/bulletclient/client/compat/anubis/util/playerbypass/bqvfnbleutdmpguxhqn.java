package com.bulletclient.client.compat.anubis.util.playerbypass;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.LongConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class bqvfnbleutdmpguxhqn {
   public static final int binyuimfebbhfqnxxll = 2;
   static final int bopxtiyxonkeogyapfg = 1;
   static final long besjpafdfvxolgfgcqt = 10000000000L;
   private static final long bdetdshbuuspavyrrrf = 10L;
   private static final String brnlximpgvubsedispn = ":25565";
   private static final int bwgihyxitvepcmmembh = 40;
   private static final long bzlzgnzrnsgcpilmoer = Long.MIN_VALUE;
   private static final Logger bwdovhqyqvjvvxupfls = LoggerFactory.getLogger("Anubis");
   private static final bqvfnbleutdmpguxhqn bqfxjnxulckaktygrny = new bqvfnbleutdmpguxhqn();
   private final Map<String, bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv> bltpwtdgnkgmiymdscv = new HashMap();
   private final Executor babzxohpdrxekpgtdsx = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Anubis Player Bypass saves");
      var1.setDaemon(true);
      return var1;
   });
   private final ConcurrentHashMap<Path, long[]> bgjbkgohrenfmzsvhbv = new ConcurrentHashMap();
   private CompletableFuture<Void> buznzgsmgwgvvrocdfj = CompletableFuture.completedFuture(null);
   private volatile boolean bdvxforsesnduyokfjz;
   private bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bhziikmzebyzkfnwehg;
   private boolean bhdgvqetsdzqplrfmnx;
   private long bozuhtoaawhbjzpuyax;

   private bqvfnbleutdmpguxhqn() {
   }

   public static bqvfnbleutdmpguxhqn bykurqvtgscargricvr() {
      return bqfxjnxulckaktygrny;
   }

   public static long bhchzcpptyvoksmewkr(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   static int bcudvbdttacvnqiwvuu(long var0) {
      return (int)var0;
   }

   static int bvophianfmxfommakaa(long var0) {
      return (int)(var0 >>> 32);
   }

   public static String bcrjzecsrhrdfmjliwi(String var0) {
      String var1 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
      if (var1.endsWith(":25565")) {
         var1 = var1.substring(0, var1.length() - ":25565".length());
      }

      return var1.isEmpty() ? "unknown" : var1;
   }

   public static String bbjgobfpasslrdnzxnz(String var0) {
      return "singleplayer/" + var0;
   }

   public static void bkctflqpmnptkckehdv(int var0, int var1, LongConsumer var2) {
      for (int var3 = var0 - 2; var3 <= var0 + 2; var3++) {
         for (int var4 = var1 - 2; var4 <= var1 + 2; var4++) {
            var2.accept(bhchzcpptyvoksmewkr(var3, var4));
         }
      }
   }

   static String bzkstwxwvmfnbzwwxya(String var0, String var1) {
      try {
         byte[] var2 = MessageDigest.getInstance("SHA-256").digest((var0 + "\n" + var1).getBytes(StandardCharsets.UTF_8));
         String var3 = HexFormat.of().formatHex(var2, 0, 8);
         return bgfnbmapexybopiwsny(var0) + "_" + bgfnbmapexybopiwsny(var1) + "-" + var3 + ".json";
      } catch (NoSuchAlgorithmException var4) {
         throw new IllegalStateException("SHA-256 is always available", var4);
      }
   }

   public void bhxqotgssmnhsolyerz(String var1, String var2) {
      if (var1 != null && var2 != null) {
         String var3 = bzkstwxwvmfnbzwwxya(var1, var2);
         bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4 = (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv)this.bltpwtdgnkgmiymdscv.get(var3);
         if (var4 == null) {
            var4 = new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(this.bqdnwialmgazjchfykn().resolve(var3), var1, var2);
            bvvjsfohvxmiundfxqx(var4);
            this.bltpwtdgnkgmiymdscv.put(var3, var4);
         }

         this.bhziikmzebyzkfnwehg = var4;
      } else {
         this.bhziikmzebyzkfnwehg = null;
      }
   }

   public boolean bxqegnymqbwnrqvpjqo(long var1) {
      return this.bhziikmzebyzkfnwehg != null && this.bhziikmzebyzkfnwehg.bympzvcuspzocvlzgqy.contains(var1);
   }

   public boolean bsxpjigvdpogcwoeawd(long var1) {
      if (this.bhziikmzebyzkfnwehg != null && this.bhziikmzebyzkfnwehg.bympzvcuspzocvlzgqy.add(var1)) {
         this.bkctflqpmnptkckehdv(this.bhziikmzebyzkfnwehg);
         return true;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(long var1, boolean var3) {
      return var3 || !this.bxqegnymqbwnrqvpjqo(var1);
   }

   public void btbapyohvwquerlxebq() {
      this.bqwdeoxubxaiktiqyrn();
      if (this.bhdgvqetsdzqplrfmnx && System.nanoTime() - this.bozuhtoaawhbjzpuyax >= 10000000000L) {
         this.bdfzwhievrfwaznlkmt();
      }
   }

   public void bnugayxdmraxexqdpoh() {
      this.bqwdeoxubxaiktiqyrn();
      if (this.bhdgvqetsdzqplrfmnx) {
         this.bdfzwhievrfwaznlkmt();
      }
   }

   public void bpzszimlumznoslvvnq() {
      this.bnugayxdmraxexqdpoh();

      try {
         this.buznzgsmgwgvvrocdfj.get(10L, TimeUnit.SECONDS);
      } catch (InterruptedException var2) {
         Thread.currentThread().interrupt();
      } catch (TimeoutException | ExecutionException var3) {
         bwdovhqyqvjvvxupfls.warn("[Anubis] Player Bypass protected chunks may not all be saved", var3);
      }
   }

   private void bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var1) {
      if (!var1.bauozixsmtcrxafjixr) {
         var1.bhdgvqetsdzqplrfmnx = true;
         if (!this.bhdgvqetsdzqplrfmnx) {
            this.bhdgvqetsdzqplrfmnx = true;
            this.bozuhtoaawhbjzpuyax = System.nanoTime();
         }
      }
   }

   private void bqwdeoxubxaiktiqyrn() {
      if (this.bdvxforsesnduyokfjz) {
         this.bdvxforsesnduyokfjz = false;

         for (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var2 : this.bltpwtdgnkgmiymdscv.values()) {
            if (var2.bdvxforsesnduyokfjz) {
               var2.bdvxforsesnduyokfjz = false;
               this.bkctflqpmnptkckehdv(var2);
            }
         }
      }
   }

   private void bdfzwhievrfwaznlkmt() {
      this.bhdgvqetsdzqplrfmnx = false;

      for (bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var2 : this.bltpwtdgnkgmiymdscv.values()) {
         if (var2.bhdgvqetsdzqplrfmnx) {
            var2.bhdgvqetsdzqplrfmnx = false;
            this.benumylyzzmtucdkghr(var2);
         }
      }
   }

   private void benumylyzzmtucdkghr(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var1) {
      if (this.bgjbkgohrenfmzsvhbv.put(var1.brjxdrjsopstoohpybn, var1.bympzvcuspzocvlzgqy.toLongArray()) == null) {
         this.buznzgsmgwgvvrocdfj = CompletableFuture.runAsync(() -> this.bfxqezogxjgsojjjzvw(var1), this.babzxohpdrxekpgtdsx);
      }
   }

   private void bfxqezogxjgsojjjzvw(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var1) {
      long[] var2 = (long[])this.bgjbkgohrenfmzsvhbv.remove(var1.brjxdrjsopstoohpybn);
      if (var2 != null) {
         try {
            bkctflqpmnptkckehdv(var1, var2);
         } catch (RuntimeException | IOException var4) {
            bwdovhqyqvjvvxupfls.warn("[Anubis] Failed to save Player Bypass protected chunks to {}", var1.brjxdrjsopstoohpybn, var4);
            var1.bdvxforsesnduyokfjz = true;
            this.bdvxforsesnduyokfjz = true;
         }
      }
   }

   private static void bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var0, long[] var1) throws IOException {
      Files.createDirectories(var0.brjxdrjsopstoohpybn.getParent());
      Path var2 = var0.brjxdrjsopstoohpybn.resolveSibling(var0.brjxdrjsopstoohpybn.getFileName() + ".tmp");
      JsonWriter var3 = new JsonWriter(Files.newBufferedWriter(var2));

      try {
         var3.beginObject();
         var3.name("version").value(1L);
         var3.name("server").value(var0.bgeiebrnztdibzhrxhs);
         var3.name("dimension").value(var0.btfmionoxclyfeaudfd);
         var3.name("count").value(var1.length);
         var3.name("chunks").beginArray();

         for (long var7 : var1) {
            var3.value(bcudvbdttacvnqiwvuu(var7)).value(bvophianfmxfommakaa(var7));
         }

         var3.endArray();
         var3.endObject();
      } catch (Throwable var11) {
         try {
            var3.close();
         } catch (Throwable var9) {
            var11.addSuppressed(var9);
         }

         throw var11;
      }

      var3.close();

      try {
         Files.move(var2, var0.brjxdrjsopstoohpybn, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (IOException var10) {
         Files.move(var2, var0.brjxdrjsopstoohpybn, StandardCopyOption.REPLACE_EXISTING);
      }
   }

   private static void bvvjsfohvxmiundfxqx(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var0) {
      if (Files.isRegularFile(var0.brjxdrjsopstoohpybn, new LinkOption[0])) {
         int var1 = 0;

         try {
            JsonReader var2 = new JsonReader(Files.newBufferedReader(var0.brjxdrjsopstoohpybn));

            try {
               long var3 = Files.size(var0.brjxdrjsopstoohpybn) / 4L;
               var2.beginObject();

               while (var2.hasNext()) {
                  String var5 = var2.nextName();
                  switch (var5) {
                     case "version":
                        var1 = var2.nextInt();
                        break;
                     case "count":
                        long var7 = bkctflqpmnptkckehdv(var2);
                        if (var7 > 0L) {
                           var0.bympzvcuspzocvlzgqy.ensureCapacity((int)Math.min(var7, var3));
                        }
                        break;
                     case "chunks":
                        if (var2.peek() == JsonToken.BEGIN_ARRAY) {
                           bkctflqpmnptkckehdv(var2, var0.bympzvcuspzocvlzgqy);
                        } else {
                           var2.skipValue();
                        }
                        break;
                     default:
                        var2.skipValue();
                  }
               }

               var2.endObject();
            } catch (Throwable var10) {
               try {
                  var2.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }

               throw var10;
            }

            var2.close();
         } catch (RuntimeException | IOException var11) {
            bwdovhqyqvjvvxupfls.warn("[Anubis] Failed to load Player Bypass protected chunks from {}; preserving the file", var0.brjxdrjsopstoohpybn, var11);
            var0.bympzvcuspzocvlzgqy.clear();
            var0.bauozixsmtcrxafjixr = true;
            return;
         }

         if (var1 > 1) {
            bwdovhqyqvjvvxupfls.warn(
               "[Anubis] Player Bypass protected chunks file {} is version {}, newer than supported {}; skipping load",
               new Object[]{var0.brjxdrjsopstoohpybn, var1, 1}
            );
            var0.bympzvcuspzocvlzgqy.clear();
            var0.bauozixsmtcrxafjixr = true;
         }
      }
   }

   private static void bkctflqpmnptkckehdv(JsonReader var0, LongOpenHashSet var1) throws IOException {
      var0.beginArray();
      int var2 = 0;
      long var3 = Long.MIN_VALUE;

      while (var0.hasNext()) {
         long var5 = bkctflqpmnptkckehdv(var0);
         if ((var2++ & 1) == 0) {
            var3 = var5;
         } else if (var3 != Long.MIN_VALUE && var5 != Long.MIN_VALUE) {
            var1.add(bhchzcpptyvoksmewkr((int)var3, (int)var5));
         }
      }

      var0.endArray();
   }

   private static long bkctflqpmnptkckehdv(JsonReader var0) throws IOException {
      if (var0.peek() != JsonToken.NUMBER) {
         var0.skipValue();
         return Long.MIN_VALUE;
      } else {
         double var1 = var0.nextDouble();
         return var1 == Math.rint(var1) && !(var1 < -2.1474836E9F) && !(var1 > 2.147483647E9) ? (long)var1 : Long.MIN_VALUE;
      }
   }

   private static String bgfnbmapexybopiwsny(String var0) {
      StringBuilder var1 = new StringBuilder(Math.min(var0.length(), 40));

      for (int var2 = 0; var2 < var0.length() && var1.length() < 40; var2++) {
         char var3 = Character.toLowerCase(var0.charAt(var2));
         var1.append((char)((var3 < 'a' || var3 > 'z') && (var3 < '0' || var3 > '9') && var3 != '.' && var3 != '-' ? 95 : var3));
      }

      return var1.toString();
   }

   private Path bqdnwialmgazjchfykn() {
      return FabricLoader.getInstance().getConfigDir().resolve("anubis").resolve("playerbypass-protected");
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      final Path brjxdrjsopstoohpybn;
      final String bgeiebrnztdibzhrxhs;
      final String btfmionoxclyfeaudfd;
      final LongOpenHashSet bympzvcuspzocvlzgqy = new LongOpenHashSet();
      boolean bauozixsmtcrxafjixr;
      boolean bhdgvqetsdzqplrfmnx;
      volatile boolean bdvxforsesnduyokfjz;

      bkctflqpmnptkckehdv(Path var1, String var2, String var3) {
         this.brjxdrjsopstoohpybn = var1;
         this.bgeiebrnztdibzhrxhs = var2;
         this.btfmionoxclyfeaudfd = var3;
      }
   }
}
