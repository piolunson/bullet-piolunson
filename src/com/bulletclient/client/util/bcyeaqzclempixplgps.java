package com.bulletclient.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_642;

public final class bcyeaqzclempixplgps {
   private static final long brtssmktcuyboohaplq = TimeUnit.SECONDS.toNanos(18L);
   private static final Path bhxtckzsqjolgtrwqpn = FabricLoader.getInstance().getConfigDir().resolve("bullet").resolve("friends-waypoint-shares.txt");
   private static ExecutorService bzibgagomqbhdrsrbcu;
   private static Future<bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr> bcunnnofiyuxwiiucwc;
   private static bcyeaqzclempixplgps.bkctflqpmnptkckehdv brjyykwjmbixsnmcias;
   private static long bugjpjfvubtdaxqfcjh;
   private static long brehovajcfpoctdgnom;
   private static List<bcyeaqzclempixplgps.benumylyzzmtucdkghr> bgrgdzfqbrrqtknjzgi = List.of();
   private static Set<String> bajbbmslrudfpbzyoun;

   private bcyeaqzclempixplgps() {
   }

   public static void baujssbvnzajnkdgfwt(boolean var0) {
      class_310 var1 = class_310.method_1551();
      bcyeaqzclempixplgps.bkctflqpmnptkckehdv var2 = var0 ? bxxahpbipmllcftmlok(var1) : null;
      if (var2 == null) {
         bhuxhnxxrbwerwqeisb();
      } else {
         if (!var2.equals(brjyykwjmbixsnmcias)) {
            bhuxhnxxrbwerwqeisb();
            brjyykwjmbixsnmcias = var2;
         }

         if (brehovajcfpoctdgnom != 0L && System.nanoTime() - brehovajcfpoctdgnom >= 0L) {
            bnvipmayhcuzcgtnmgu();
         }

         if (bcunnnofiyuxwiiucwc != null && bcunnnofiyuxwiiucwc.isDone()) {
            try {
               bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var3 = (bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr)bcunnnofiyuxwiiucwc.get();
               if (var3.bbgfzfwhjhoeyyibukk) {
                  bkctflqpmnptkckehdv(var3.bfextttkikciqcxuiuo.getAsJsonArray("peers"));
               } else {
                  bnvipmayhcuzcgtnmgu();
               }
            } catch (InterruptedException var14) {
               Thread.currentThread().interrupt();
               bnvipmayhcuzcgtnmgu();
            } catch (Exception var15) {
               bnvipmayhcuzcgtnmgu();
            } finally {
               bcunnnofiyuxwiiucwc = null;
            }
         }

         long var17 = System.nanoTime();
         if (bcunnnofiyuxwiiucwc == null && (bugjpjfvubtdaxqfcjh == 0L || var17 - bugjpjfvubtdaxqfcjh >= 0L)) {
            bugjpjfvubtdaxqfcjh = var17 + brtssmktcuyboohaplq;
            JsonObject var5 = new JsonObject();
            var5.addProperty("realm", var2.realm);
            var5.addProperty("dimension", var2.dimension);
            var5.addProperty("uuid", var2.uuid.toString());
            var5.addProperty("name", var2.name);
            JsonArray var6 = new JsonArray();
            com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bippcvssdavjupdwtoi().forEach(var6::add);
            var5.add("friends", var6);
            JsonArray var7 = new JsonArray();
            bndngovepvzafusnezu.benumylyzzmtucdkghr var8 = new bndngovepvzafusnezu.benumylyzzmtucdkghr(var2.realm, var2.dimension);
            com.bulletclient.client.compat.anubis.module.impl.render.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var8)
               .stream()
               .filter(bcyeaqzclempixplgps::bupjcdexpmkvgzzrtxp)
               .limit(24L)
               .forEach(var1x -> {
                  bndngovepvzafusnezu.bkctflqpmnptkckehdv var2x = var1x.pin();
                  JsonObject var3x = new JsonObject();
                  var3x.addProperty("name", var2x.label());
                  var3x.addProperty("x", var2x.x());
                  var3x.addProperty("y", var2x.y());
                  var3x.addProperty("z", var2x.z());
                  var7.add(var3x);
               });
            var5.add("waypoints", var7);
            if (bzibgagomqbhdrsrbcu == null) {
               bzibgagomqbhdrsrbcu = Executors.newSingleThreadExecutor(var0x -> {
                  Thread var1x = new Thread(var0x, "Bullet-Friends-Activity");
                  var1x.setDaemon(true);
                  return var1x;
               });
            }

            MinecraftSessionService var9 = var1.method_73361().comp_837();
            class_320 var10 = var1.method_1548();
            bcunnnofiyuxwiiucwc = bzibgagomqbhdrsrbcu.submit(() -> {
               bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var4 = bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv("friends-activity", var5, var2.account);
               if (var4.bbgfzfwhjhoeyyibukk && var4.bfextttkikciqcxuiuo.has("identityChallenge")) {
                  String var5x = var4.bfextttkikciqcxuiuo.get("identityChallenge").getAsString();
                  if (var5x.matches("[a-f0-9]{40}") && var2.uuid.equals(var10.method_44717())) {
                     var9.joinServer(var10.method_44717(), var10.method_1674(), var5x);
                     var5.addProperty("playerProof", var5x);
                     return bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv("friends-activity", var5, var2.account);
                  } else {
                     return bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("MINECRAFT_PROFILE_UNVERIFIED");
                  }
               } else {
                  return var4;
               }
            });
         }
      }
   }

   private static bcyeaqzclempixplgps.bkctflqpmnptkckehdv bxxahpbipmllcftmlok(class_310 var0) {
      class_642 var1 = var0.method_1558();
      if (var1 != null
         && var1.field_3761 != null
         && !var1.field_3761.isBlank()
         && var0.field_1724 != null
         && var0.field_1687 != null
         && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()) {
         String var2 = bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi("server:" + var1.field_3761.trim().toLowerCase(Locale.ROOT));
         return new bcyeaqzclempixplgps.bkctflqpmnptkckehdv(
            var0.field_1687,
            var2,
            var0.field_1687.method_27983().method_29177().toString(),
            var0.field_1724.method_5667(),
            var0.field_1724.method_7334().name(),
            bldjdlxieogqyxwrpra.bbfmppvievssttpasef()
         );
      } else {
         return null;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonArray var0) {
      if (var0 != null && var0.size() <= 128) {
         ArrayList var1 = new ArrayList();

         for (JsonElement var3 : var0) {
            JsonObject var4 = var3.getAsJsonObject();
            UUID.fromString(var4.get("uuid").getAsString());
            String var5 = var4.get("name").getAsString();
            JsonArray var6 = var4.getAsJsonArray("waypoints");
            if (var6 != null && var6.size() <= 24) {
               for (JsonElement var8 : var6) {
                  JsonObject var9 = var8.getAsJsonObject();
                  var1.add(
                     new bcyeaqzclempixplgps.benumylyzzmtucdkghr(
                        var5, var9.get("name").getAsString(), var9.get("x").getAsInt(), var9.get("y").getAsInt(), var9.get("z").getAsInt()
                     )
                  );
               }
            }
         }

         bgrgdzfqbrrqtknjzgi = List.copyOf(var1);
         brehovajcfpoctdgnom = System.nanoTime() + TimeUnit.SECONDS.toNanos(30L);
      } else {
         bnvipmayhcuzcgtnmgu();
      }
   }

   private static void bnvipmayhcuzcgtnmgu() {
      bgrgdzfqbrrqtknjzgi = List.of();
      brehovajcfpoctdgnom = 0L;
   }

   public static void bhuxhnxxrbwerwqeisb() {
      if (bcunnnofiyuxwiiucwc != null) {
         bcunnnofiyuxwiiucwc.cancel(true);
      }

      if (bzibgagomqbhdrsrbcu != null) {
         bzibgagomqbhdrsrbcu.shutdownNow();
      }

      bcunnnofiyuxwiiucwc = null;
      bzibgagomqbhdrsrbcu = null;
      brjyykwjmbixsnmcias = null;
      bugjpjfvubtdaxqfcjh = 0L;
      bnvipmayhcuzcgtnmgu();
   }

   public static List<bcyeaqzclempixplgps.benumylyzzmtucdkghr> btxlipnyfdzbosbhnxn() {
      class_310 var0 = class_310.method_1551();
      if (brjyykwjmbixsnmcias != null
         && brjyykwjmbixsnmcias.level == var0.field_1687
         && var0.field_1724 != null
         && brjyykwjmbixsnmcias.uuid.equals(var0.field_1724.method_5667())
         && !bgrgdzfqbrrqtknjzgi.isEmpty()) {
         List var1 = com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bippcvssdavjupdwtoi();
         return bgrgdzfqbrrqtknjzgi.stream().filter(var1x -> var1.contains(var1x.author.toLowerCase(Locale.ROOT))).toList();
      } else {
         return List.of();
      }
   }

   public static boolean bjbuqboszjjecjhwvtr(com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      return var0.persistent() && !com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv(var0.pin());
   }

   public static boolean bupjcdexpmkvgzzrtxp(com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      return bjbuqboszjjecjhwvtr(var0) && bnkhmijcavjlfkggxif().contains(bxdqzobyltkxlokvcvp(var0));
   }

   public static boolean bxncoqjatpdqxpxgouc(com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      if (!bjbuqboszjjecjhwvtr(var0)) {
         return false;
      } else {
         HashSet var1 = new HashSet(bnkhmijcavjlfkggxif());
         String var2 = bxdqzobyltkxlokvcvp(var0);
         if (!var1.remove(var2)) {
            var1.add(var2);
         }

         if (var1.size() > 1024) {
            return false;
         } else {
            try {
               Files.createDirectories(bhxtckzsqjolgtrwqpn.getParent());
               Path var3 = bhxtckzsqjolgtrwqpn.resolveSibling(bhxtckzsqjolgtrwqpn.getFileName() + ".tmp");
               Files.write(var3, var1.stream().sorted().toList());

               try {
                  Files.move(var3, bhxtckzsqjolgtrwqpn, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
               } catch (AtomicMoveNotSupportedException var5) {
                  Files.move(var3, bhxtckzsqjolgtrwqpn, StandardCopyOption.REPLACE_EXISTING);
               }

               bajbbmslrudfpbzyoun = Set.copyOf(var1);
               bugjpjfvubtdaxqfcjh = 0L;
               return true;
            } catch (IOException var6) {
               return false;
            }
         }
      }
   }

   private static Set<String> bnkhmijcavjlfkggxif() {
      if (bajbbmslrudfpbzyoun == null) {
         try {
            bajbbmslrudfpbzyoun = Files.isRegularFile(bhxtckzsqjolgtrwqpn, new LinkOption[0]) && Files.size(bhxtckzsqjolgtrwqpn) <= 70000L
               ? Set.copyOf(Files.readAllLines(bhxtckzsqjolgtrwqpn).stream().filter(var0 -> var0.matches("[a-f0-9]{64}")).toList())
               : Set.of();
         } catch (IOException var1) {
            bajbbmslrudfpbzyoun = Set.of();
         }
      }

      return bajbbmslrudfpbzyoun;
   }

   private static String bxdqzobyltkxlokvcvp(com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var0) {
      bndngovepvzafusnezu.bkctflqpmnptkckehdv var1 = var0.pin();
      return bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi(
         class_310.method_1551().method_1548().method_44717()
            + "|"
            + var0.scope().server()
            + "|"
            + var0.scope().dimension()
            + "|"
            + var1.x()
            + "|"
            + var1.y()
            + "|"
            + var1.z()
            + "|"
            + var1.created()
      );
   }

   public record benumylyzzmtucdkghr(String author, String name, int x, int y, int z) {
   }

   private record bkctflqpmnptkckehdv(Object level, String realm, String dimension, UUID uuid, String name, long account) {
   }
}
