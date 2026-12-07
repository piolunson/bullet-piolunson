package com.bulletclient.client.util;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.Pattern;
import net.minecraft.class_11719;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_638;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_11719.class_11721;

public final class bnfiksxhvqhbkefhdec {
   private static final long bsfvtehxghdoeynmieb = 20000000000L;
   private static final long bnomufgpvizfoqiaubv = 55000000000L;
   private static final long bqnljlmyzamtrgcrnyc = 35000000000L;
   private static final int baopmerwneqmfyeavkr = 256;
   private static final Pattern bfrhdpstfrkuuegfxap = Pattern.compile("[a-f0-9]{16}");
   private static final Pattern byewxecleomryqdddkx = Pattern.compile("[\\s\\p{Cntrl}\\u00a7\\u202a-\\u202e\\u2066-\\u2069]", 256);
   private static final class_11719 bjelqbhybjdgpotxtzz = new class_11721(class_2960.method_60655("bullet-client", "friend_badge"));
   private static final class_2561 bopmzvzavhchvoqbdzw = class_2561.method_43470("\ue001")
      .method_27694(var0 -> var0.method_27704(bjelqbhybjdgpotxtzz).method_36139(16777215));
   private static final bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv bybogdgszjbeenmebwp = new bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv(
      "snapshot", "", false, false, false
   );
   private static volatile bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw blaufvvemoggehbjdvc;
   private static bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr bdgpggbohboiyeziwox;
   private static bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr bwqpzdvpuauzwylcdgs;
   private static bnfiksxhvqhbkefhdec.bfxqezogxjgsojjjzvw bjqsdwvwqxxikpsxgdi;
   private static ExecutorService bzibgagomqbhdrsrbcu;
   private static Future<bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr> bnmyxavqidrlscjhubh;
   private static bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv brubmgqlrwrkhivsdxb;
   private static boolean bmreegnbrqhaoouzlvh;
   private static long account = Long.MIN_VALUE;
   private static long bugjpjfvubtdaxqfcjh;
   private static String bknarefskmyahkdytgb = "";

   private bnfiksxhvqhbkefhdec() {
   }

   public static bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw blvtzcqqrnstujqjnnf() {
      return blaufvvemoggehbjdvc;
   }

   public static String bkakisadahjhdshjzfk() {
      return bknarefskmyahkdytgb;
   }

   public static boolean busy() {
      return brubmgqlrwrkhivsdxb != null || bmreegnbrqhaoouzlvh;
   }

   public static boolean bdejksrmwayuyclfdun(String var0) {
      String var1 = var0.trim().replace("-", "").toLowerCase(Locale.ROOT);
      if (!bfrhdpstfrkuuegfxap.matcher(var1).matches()) {
         bknarefskmyahkdytgb = "Enter a 16-character Bullet friend code.";
         return false;
      } else {
         return bkctflqpmnptkckehdv(new bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv("invite", var1, false, false, false));
      }
   }

   public static void bpcylktsnloejmpukwm(String var0) {
      bkctflqpmnptkckehdv(new bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv("accept", var0, false, false, false));
   }

   public static void bjkmskpllaomkbxbxin(String var0) {
      bkctflqpmnptkckehdv(new bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv("remove", var0, false, false, false));
   }

   public static void btktsyzjpevueiiqpxe(boolean var0, boolean var1) {
      bkctflqpmnptkckehdv(new bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv("privacy", "", var0, var0 && var1, false));
   }

   public static void bdibcdiylgblhqvgqrd(boolean var0) {
      bkctflqpmnptkckehdv(new bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv("logo", "", false, false, var0));
   }

   private static boolean bkctflqpmnptkckehdv(bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv var0) {
      if (!busy() && blaufvvemoggehbjdvc != null && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
         bknarefskmyahkdytgb = "";
         brubmgqlrwrkhivsdxb = var0;
         return true;
      } else {
         return false;
      }
   }

   public static void tick() {
      long var0 = bldjdlxieogqyxwrpra.bbfmppvievssttpasef();
      if (account != var0) {
         bhuxhnxxrbwerwqeisb();
         account = var0;
      }

      class_310 var2 = class_310.method_1551();
      bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr var3 = bcudvbdttacvnqiwvuu(var2);
      if (var3 != bdgpggbohboiyeziwox) {
         bdgpggbohboiyeziwox = var3;
         bjqsdwvwqxxikpsxgdi = null;
         bugjpjfvubtdaxqfcjh = 0L;
      }

      long var4 = System.nanoTime();
      if (blaufvvemoggehbjdvc != null && var4 - blaufvvemoggehbjdvc.receivedAt() >= 55000000000L) {
         blaufvvemoggehbjdvc = null;
      }

      if (bnmyxavqidrlscjhubh != null && bnmyxavqidrlscjhubh.isDone()) {
         try {
            bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var6 = (bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr)bnmyxavqidrlscjhubh.get();
            if (var6.bbgfzfwhjhoeyyibukk) {
               boolean var7 = blaufvvemoggehbjdvc == null;
               boolean var8 = blaufvvemoggehbjdvc != null && blaufvvemoggehbjdvc.shareActivity();
               boolean var9 = blaufvvemoggehbjdvc != null && blaufvvemoggehbjdvc.displayLogo();
               blaufvvemoggehbjdvc = bkctflqpmnptkckehdv(var6.bfextttkikciqcxuiuo, var4);
               if (bwqpzdvpuauzwylcdgs != null && bwqpzdvpuauzwylcdgs == bdgpggbohboiyeziwox) {
                  bjqsdwvwqxxikpsxgdi = new bnfiksxhvqhbkefhdec.bfxqezogxjgsojjjzvw(bwqpzdvpuauzwylcdgs, barmyywqevseuzkmjfd(var6.bfextttkikciqcxuiuo), var4);
               }

               if (bmreegnbrqhaoouzlvh || var7) {
                  bknarefskmyahkdytgb = "";
               }

               if (!var8 && blaufvvemoggehbjdvc.shareActivity() || !var9 && blaufvvemoggehbjdvc.displayLogo()) {
                  bugjpjfvubtdaxqfcjh = 0L;
               }
            } else {
               bknarefskmyahkdytgb = bxmscqsqtifqreiblga(var6.blixfxrsmmxtnmlyqdc);
            }
         } catch (InterruptedException var14) {
            Thread.currentThread().interrupt();
         } catch (Exception var15) {
            bknarefskmyahkdytgb = "Unable to refresh Bullet Friends.";
         } finally {
            bnmyxavqidrlscjhubh = null;
            bwqpzdvpuauzwylcdgs = null;
            bmreegnbrqhaoouzlvh = false;
         }
      }

      if (bnmyxavqidrlscjhubh == null && (brubmgqlrwrkhivsdxb != null || bugjpjfvubtdaxqfcjh == 0L || var4 - bugjpjfvubtdaxqfcjh >= 0L)) {
         bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv var17 = brubmgqlrwrkhivsdxb == null ? bybogdgszjbeenmebwp : brubmgqlrwrkhivsdxb;
         brubmgqlrwrkhivsdxb = null;
         bmreegnbrqhaoouzlvh = var17 != bybogdgszjbeenmebwp;
         bugjpjfvubtdaxqfcjh = var4 + 20000000000L;
         JsonObject var18 = bkctflqpmnptkckehdv(var2, var3, var17);
         if (bzibgagomqbhdrsrbcu == null) {
            bzibgagomqbhdrsrbcu = Executors.newSingleThreadExecutor(var0x -> {
               Thread var1 = new Thread(var0x, "Bullet-Social-Friends");
               var1.setDaemon(true);
               return var1;
            });
         }

         MinecraftSessionService var19 = var2.method_73361().comp_837();
         class_320 var20 = var2.method_1548();
         bwqpzdvpuauzwylcdgs = var3;
         bnmyxavqidrlscjhubh = bzibgagomqbhdrsrbcu.submit(() -> {
            bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var6x = bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv("friends-social", var18, var0);
            if (var6x.bbgfzfwhjhoeyyibukk && var17.op().equals("snapshot")) {
               String var7x = bgwhwihbukxgcmfkmlw(var6x.bfextttkikciqcxuiuo, "identityChallenge");
               if (var7x.matches("[a-f0-9]{40}") && var20.method_44717().toString().equals(bgwhwihbukxgcmfkmlw(var18, "playerUuid"))) {
                  try {
                     var19.joinServer(var20.method_44717(), var20.method_1674(), var7x);
                  } catch (AuthenticationException var9x) {
                     return var6x;
                  }

                  var18.addProperty("playerProof", var7x);
                  bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var8x = bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv("friends-social", var18, var0);
                  return var8x.bbgfzfwhjhoeyyibukk ? var8x : var6x;
               } else {
                  return var6x;
               }
            } else {
               return var6x;
            }
         });
      }
   }

   private static bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr bcudvbdttacvnqiwvuu(class_310 var0) {
      class_642 var1 = var0.method_1558();
      if (var0.field_1687 != null && var0.field_1724 != null && var1 != null && var1.field_3761 != null && !var1.field_3761.isBlank()) {
         if (bdgpggbohboiyeziwox != null && bdgpggbohboiyeziwox.level() == var0.field_1687 && bdgpggbohboiyeziwox.address().equals(var1.field_3761)) {
            return bdgpggbohboiyeziwox;
         } else {
            class_639 var2 = class_639.method_2950(var1.field_3761.strip());
            String var3 = var2.method_2952().toLowerCase(Locale.ROOT);
            if (var3.endsWith(".")) {
               var3 = var3.substring(0, var3.length() - 1);
            }

            if (var3.isEmpty()) {
               return null;
            } else {
               String var4 = bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi("bullet-logo:" + var3 + ":" + var2.method_2954());
               return new bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr(var0.field_1687, var1.field_3761, var4);
            }
         }
      } else {
         return null;
      }
   }

   private static JsonObject bkctflqpmnptkckehdv(class_310 var0, bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr var1, bnfiksxhvqhbkefhdec.bkctflqpmnptkckehdv var2) {
      JsonObject var3 = new JsonObject();
      var3.addProperty("socialOp", var2.op());
      if (!var2.code().isEmpty()) {
         var3.addProperty("friendCode", var2.code());
      }

      bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw var4 = blaufvvemoggehbjdvc;
      boolean var5 = var2.op().equals("privacy");
      boolean var6 = var2.op().equals("logo");
      boolean var7 = var5 ? var2.shareActivity() : var4 != null && var4.shareActivity();
      boolean var8 = var5 ? var2.shareServer() : var4 != null && var4.shareServer();
      boolean var9 = var6 ? var2.displayLogo() : var4 != null && var4.displayLogo();
      if (var5) {
         var3.addProperty("shareActivity", var7);
         var3.addProperty("shareServer", var8);
      }

      if (var6) {
         var3.addProperty("displayLogo", var9);
      }

      if (var1 != null) {
         var3.addProperty("badgeRealm", var1.realm());
         JsonArray var10 = new JsonArray();
         var1.level()
            .method_18456()
            .stream()
            .filter(var1x -> var1x != var0.field_1724)
            .sorted(Comparator.comparingDouble(var1x -> var1x.method_5858(var0.field_1724)))
            .limit(256L)
            .forEach(var1x -> var10.add(var1x.method_5667().toString()));
         var3.add("badgeCandidates", var10);
      }

      boolean var13 = var0.field_1687 != null && var0.field_1724 != null;
      if (var7) {
         var3.addProperty("activity", var13 ? "in_game" : "online");
      }

      if (var13 && (var7 || var9 && var1 != null)) {
         var3.addProperty("playerUuid", var0.field_1724.method_5667().toString());
         var3.addProperty("playerName", var0.field_1724.method_7334().name());
         class_642 var11 = var0.method_1558();
         if (var7 && var8 && var11 != null && var11.field_3761 != null) {
            String var12 = var11.field_3761.strip();
            if (!var12.isEmpty() && var12.length() <= 512 && !byewxecleomryqdddkx.matcher(var12).find()) {
               var3.addProperty("serverAddress", var12);
            }
         }
      }

      return var3;
   }

   private static bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw bkctflqpmnptkckehdv(JsonObject var0, long var1) {
      String var3 = bgwhwihbukxgcmfkmlw(var0, "code");
      if (!bfrhdpstfrkuuegfxap.matcher(var3).matches()) {
         throw new IllegalArgumentException("Invalid social code");
      } else {
         ArrayList var4 = new ArrayList();
         JsonArray var5 = var0.getAsJsonArray("friends");

         for (int var6 = 0; var6 < Math.min(var5.size(), 64); var6++) {
            JsonObject var7 = var5.get(var6).getAsJsonObject();
            String var8 = bgwhwihbukxgcmfkmlw(var7, "code");
            if (bfrhdpstfrkuuegfxap.matcher(var8).matches()) {
               bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm var9 = bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.valueOf(
                  bgwhwihbukxgcmfkmlw(var7, "relation").toUpperCase(Locale.ROOT)
               );
               String var10 = bgwhwihbukxgcmfkmlw(var7, "activity");
               var4.add(
                  new bnfiksxhvqhbkefhdec.bvvjsfohvxmiundfxqx(var8, bgwhwihbukxgcmfkmlw(var7, "name"), var9, var10, bgwhwihbukxgcmfkmlw(var7, "serverAddress"))
               );
            }
         }

         return new bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw(
            var3,
            var0.get("shareActivity").getAsBoolean(),
            var0.get("shareServer").getAsBoolean(),
            var0.has("displayLogo") && var0.get("displayLogo").getAsBoolean(),
            List.copyOf(var4),
            var1
         );
      }
   }

   private static Set<UUID> barmyywqevseuzkmjfd(JsonObject var0) {
      JsonArray var1 = var0.getAsJsonArray("visibleLogos");
      if (var1 != null && var1.size() <= 256) {
         HashSet var2 = new HashSet();

         for (JsonElement var4 : var1) {
            var2.add(UUID.fromString(var4.getAsString()));
         }

         return Set.copyOf(var2);
      } else {
         return Set.of();
      }
   }

   private static String bgwhwihbukxgcmfkmlw(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : "";
   }

   private static String bxmscqsqtifqreiblga(String var0) {
      return switch (var0) {
         case "FRIEND_CODE_NOT_FOUND" -> "This Bullet friend code was not found.";
         case "FRIEND_REQUEST_NOT_FOUND" -> "This invitation is no longer available.";
         case "FRIENDS_LIMIT_REACHED" -> "One of these accounts has reached the friends limit.";
         case "RATE_LIMITED" -> "Please wait before making another request.";
         default -> "Bullet Friends is currently unavailable.";
      };
   }

   public static boolean bygcbzhhqfasvdhrspw(class_1657 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null
         && var0.method_73183() == var1.field_1687
         && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()
         && !StreamProofOverlay.bavhimnlfcrmflefsyc()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         long var2 = System.nanoTime();
         if (var0 == var1.field_1724) {
            bnfiksxhvqhbkefhdec.bgwhwihbukxgcmfkmlw var5 = blaufvvemoggehbjdvc;
            return var5 != null && var5.displayLogo() && var2 - var5.receivedAt() < 55000000000L;
         } else {
            bnfiksxhvqhbkefhdec.bfxqezogxjgsojjjzvw var4 = bjqsdwvwqxxikpsxgdi;
            return var4 != null
               && var4.scene().level() == var1.field_1687
               && var2 - var4.receivedAt() < 35000000000L
               && var4.players().contains(var0.method_5667())
               && !var0.method_5756(var1.field_1724);
         }
      } else {
         return false;
      }
   }

   public static class_2561 bzkstwxwvmfnbzwwxya(class_2561 var0) {
      return class_2561.method_43473().method_10852(bopmzvzavhchvoqbdzw).method_27693(" ").method_10852(var0);
   }

   public static void bhuxhnxxrbwerwqeisb() {
      if (bnmyxavqidrlscjhubh != null) {
         bnmyxavqidrlscjhubh.cancel(true);
      }

      if (bzibgagomqbhdrsrbcu != null) {
         bzibgagomqbhdrsrbcu.shutdownNow();
      }

      bzibgagomqbhdrsrbcu = null;
      bnmyxavqidrlscjhubh = null;
      bwqpzdvpuauzwylcdgs = null;
      bdgpggbohboiyeziwox = null;
      bjqsdwvwqxxikpsxgdi = null;
      brubmgqlrwrkhivsdxb = null;
      blaufvvemoggehbjdvc = null;
      bknarefskmyahkdytgb = "";
      bmreegnbrqhaoouzlvh = false;
      bugjpjfvubtdaxqfcjh = 0L;
      account = Long.MIN_VALUE;
   }

   private record benumylyzzmtucdkghr(class_638 level, String address, String realm) {
   }

   private record bfxqezogxjgsojjjzvw(bnfiksxhvqhbkefhdec.benumylyzzmtucdkghr scene, Set<UUID> players, long receivedAt) {
   }

   public record bgwhwihbukxgcmfkmlw(
      String code, boolean shareActivity, boolean shareServer, boolean displayLogo, List<bnfiksxhvqhbkefhdec.bvvjsfohvxmiundfxqx> friends, long receivedAt
   ) {
   }

   private record bkctflqpmnptkckehdv(String op, String code, boolean shareActivity, boolean shareServer, boolean displayLogo) {
   }

   public static enum bsxubcxqdnuuobulofm {
      FRIEND,
      INCOMING,
      OUTGOING;
   }

   public record bvvjsfohvxmiundfxqx(String code, String name, bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm relation, String activity, String serverAddress) {
      public String status() {
         if (this.relation == bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.INCOMING) {
            return "Invitation received";
         } else if (this.relation == bnfiksxhvqhbkefhdec.bsxubcxqdnuuobulofm.OUTGOING) {
            return "Invitation sent";
         } else {
            String var1 = this.activity;

            return switch (var1) {
               case "in_game" -> this.serverAddress.isEmpty() ? "In game" : "In game · " + this.serverAddress;
               case "online" -> "Online";
               default -> "Activity unavailable";
            };
         }
      }
   }
}
