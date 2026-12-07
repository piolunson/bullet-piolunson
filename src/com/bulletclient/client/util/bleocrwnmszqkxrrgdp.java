package com.bulletclient.client.util;

import com.bulletclient.client.config.ConfigManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import net.minecraft.class_310;

public final class bleocrwnmszqkxrrgdp {
   private static final ThreadPoolExecutor beiliiqsdojxithcysn = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue(1), var0 -> {
      Thread var1 = new Thread(var0, "bullet-public-configs");
      var1.setDaemon(true);
      return var1;
   }, new AbortPolicy());
   private static bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw bflxiojqadwaeovjnof = new bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw(
      0L, 0L, bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.IDLE, "", "", List.of(), 0, 6, 0, ""
   );
   private static long besudeemaatrifilgof;
   private static long bbqwiomkzifqftlmxrx;
   private static long bogxupfujbsglbiezht = Long.MIN_VALUE;
   private static boolean byvlroyxryexgagrkkt;
   private static Future<?> bteqygudtnxqzrdukwd;

   private bleocrwnmszqkxrrgdp() {
   }

   public static synchronized bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw bjzmtvkdifnjazyrxvm() {
      long var0 = bldjdlxieogqyxwrpra.bbfmppvievssttpasef();
      boolean var2 = bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();
      if (var0 != bogxupfujbsglbiezht || var2 != byvlroyxryexgagrkkt) {
         bogxupfujbsglbiezht = var0;
         byvlroyxryexgagrkkt = var2;
         if (bteqygudtnxqzrdukwd != null) {
            bteqygudtnxqzrdukwd.cancel(true);
         }

         beiliiqsdojxithcysn.purge();
         bteqygudtnxqzrdukwd = null;
         bflxiojqadwaeovjnof = new bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw(
            0L, ++bbqwiomkzifqftlmxrx, bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.IDLE, "", "", List.of(), 0, 6, 0, ""
         );
      }

      return bflxiojqadwaeovjnof;
   }

   public static synchronized long benumylyzzmtucdkghr(String var0, int var1, boolean var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, "");
   }

   public static synchronized long bkctflqpmnptkckehdv(String var0, int var1, boolean var2, String var3) {
      if (bjzmtvkdifnjazyrxvm().busy()) {
         return 0L;
      } else if (var0 != null && var0.codePointCount(0, var0.length()) <= 80 && var1 >= 0 && var1 <= 100000) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("q", var0);
         var4.addProperty("page", var1);
         var4.addProperty("pageSize", 6);
         var4.addProperty("ownOnly", var2);
         if (var3 != null && !var3.isEmpty()) {
            if (!com.bulletclient.client.config.benumylyzzmtucdkghr.bapaeqawaqkrfczvifo(var3)) {
               return bgchnprwtirmjdwzuhn("Choose a supported config category.");
            }

            var4.addProperty("purpose", var3);
         }

         return bsxubcxqdnuuobulofm("list", var4);
      } else {
         return bgchnprwtirmjdwzuhn("Search must contain at most 80 characters.");
      }
   }

   public static synchronized long bgwhwihbukxgcmfkmlw(String var0, String var1, String var2) {
      if (bjzmtvkdifnjazyrxvm().busy()) {
         return 0L;
      } else if (bfxqezogxjgsojjjzvw(var1, 1, 48) && bfxqezogxjgsojjjzvw(var2, 0, 160)) {
         JsonObject var3 = ConfigManager.bnrixwrapfitbahpkvn(var0);
         if (var3 == null) {
            return bgchnprwtirmjdwzuhn("Could not read a supported saved profile. Save it first or reduce its size.");
         } else {
            JsonObject var4 = new JsonObject();
            var4.addProperty("title", var1.strip());
            var4.addProperty("description", var2.strip());
            var4.add("profile", var3);
            return bsxubcxqdnuuobulofm("publish", var4);
         }
      } else {
         return bgchnprwtirmjdwzuhn("Use a title of 1–48 characters and a description of at most 160 characters.");
      }
   }

   public static synchronized long brlqdiqbzxptcpxnwgb(String var0) {
      return bylqppvrivjcegolaag("download", var0);
   }

   public static synchronized long bhjfvyxsgudcgswdbor(String var0) {
      return bylqppvrivjcegolaag("delete", var0);
   }

   private static long bylqppvrivjcegolaag(String var0, String var1) {
      if (bjzmtvkdifnjazyrxvm().busy()) {
         return 0L;
      } else if (var1 != null && var1.matches("[a-f0-9]{32}")) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("id", var1);
         return bsxubcxqdnuuobulofm(var0, var2);
      } else {
         return bgchnprwtirmjdwzuhn("That public profile is unavailable.");
      }
   }

   private static long bgchnprwtirmjdwzuhn(String var0) {
      bflxiojqadwaeovjnof = new bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw(
         ++besudeemaatrifilgof,
         bflxiojqadwaeovjnof.contextId(),
         bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.ERROR,
         "",
         var0,
         bflxiojqadwaeovjnof.entries(),
         bflxiojqadwaeovjnof.page(),
         6,
         bflxiojqadwaeovjnof.total(),
         ""
      );
      return 0L;
   }

   private static long bsxubcxqdnuuobulofm(String var0, JsonObject var1) {
      if (!byvlroyxryexgagrkkt) {
         return bgchnprwtirmjdwzuhn("Verify your Bullet account before using public profiles.");
      } else {
         long var2 = ++besudeemaatrifilgof;
         long var4 = bflxiojqadwaeovjnof.contextId();
         long var6 = bogxupfujbsglbiezht;
         bflxiojqadwaeovjnof = new bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw(
            var2,
            var4,
            bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.PENDING,
            var0,
            "Working...",
            bflxiojqadwaeovjnof.entries(),
            bflxiojqadwaeovjnof.page(),
            6,
            bflxiojqadwaeovjnof.total(),
            ""
         );

         try {
            bteqygudtnxqzrdukwd = beiliiqsdojxithcysn.submit(() -> {
               bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var8;
               try {
                  var8 = bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(var0, var1, var6);
               } catch (LinkageError | RuntimeException var10) {
                  var8 = bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("BAD_RESPONSE");
               }

               bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var9x = var8;
               class_310.method_1551().execute(() -> bkctflqpmnptkckehdv(var2, var4, var6, var0, var1, var9x));
            });
            return var2;
         } catch (RejectedExecutionException var9) {
            return bgchnprwtirmjdwzuhn("Please wait for the previous request to finish.");
         }
      }
   }

   private static synchronized void bkctflqpmnptkckehdv(
      long var0, long var2, long var4, String var6, JsonObject var7, bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var8
   ) {
      bjzmtvkdifnjazyrxvm();
      if (bflxiojqadwaeovjnof.requestId() == var0 && bflxiojqadwaeovjnof.contextId() == var2) {
         synchronized (bldjdlxieogqyxwrpra.class) {
            if (!bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc() || var4 != bldjdlxieogqyxwrpra.bbfmppvievssttpasef()) {
               bjzmtvkdifnjazyrxvm();
            } else if (!var8.bbgfzfwhjhoeyyibukk) {
               bkctflqpmnptkckehdv(
                  bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.ERROR,
                  bmwcsftxhkayxvxszyk(var8.blixfxrsmmxtnmlyqdc),
                  bflxiojqadwaeovjnof.entries(),
                  bflxiojqadwaeovjnof.page(),
                  bflxiojqadwaeovjnof.total(),
                  ""
               );
            } else {
               try {
                  JsonObject var10 = var8.bfextttkikciqcxuiuo;
                  if (var6.equals("list")) {
                     int var22 = bfxqezogxjgsojjjzvw(var10, "page", 100000);
                     int var23 = bfxqezogxjgsojjjzvw(var10, "pageSize", 12);
                     int var24 = bfxqezogxjgsojjjzvw(var10, "total", Integer.MAX_VALUE);
                     int var14 = var24 == 0 ? 0 : Math.min(var7.get("page").getAsInt(), (var24 - 1) / 6);
                     if (var22 != var14 || var23 != 6 || !var10.get("configs").isJsonArray()) {
                        throw new IllegalArgumentException();
                     }

                     JsonArray var15 = var10.getAsJsonArray("configs");
                     if (var15.size() > var23) {
                        throw new IllegalArgumentException();
                     }

                     ArrayList var16 = new ArrayList();

                     for (JsonElement var18 : var15) {
                        var16.add(bszckwcugsbsuzhekpq(var18.getAsJsonObject()));
                     }

                     bkctflqpmnptkckehdv(
                        bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.SUCCESS,
                        var16.isEmpty() ? "No public profiles found." : "Public profiles updated.",
                        var16,
                        var22,
                        var24,
                        ""
                     );
                  } else if (var6.equals("download")) {
                     bleocrwnmszqkxrrgdp.bkctflqpmnptkckehdv var11 = bszckwcugsbsuzhekpq(var10.getAsJsonObject("config"));
                     if (!var11.id().equals(var7.get("id").getAsString())) {
                        throw new IllegalArgumentException();
                     }

                     JsonObject var12 = biqmuhnvkioxrlpgymu.byjelzpbojcrbjcccwc(var10.getAsJsonObject("profile"));
                     String var13 = ConfigManager.benumylyzzmtucdkghr(var12, var11.id());
                     if (var13 == null) {
                        bkctflqpmnptkckehdv(
                           bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.ERROR,
                           "Could not save the downloaded profile. Your existing profiles were kept.",
                           bflxiojqadwaeovjnof.entries(),
                           bflxiojqadwaeovjnof.page(),
                           bflxiojqadwaeovjnof.total(),
                           ""
                        );
                     } else {
                        bkctflqpmnptkckehdv(
                           bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.SUCCESS,
                           "Saved as " + var13 + ". Load it from Personal when ready.",
                           bflxiojqadwaeovjnof.entries(),
                           bflxiojqadwaeovjnof.page(),
                           bflxiojqadwaeovjnof.total(),
                           var13
                        );
                     }
                  } else {
                     if (var6.equals("publish") && !bszckwcugsbsuzhekpq(var10.getAsJsonObject("config")).mine()) {
                        throw new IllegalArgumentException();
                     }

                     bkctflqpmnptkckehdv(
                        bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.SUCCESS,
                        var6.equals("publish") ? "Your profile is now public." : "Your public profile was deleted.",
                        bflxiojqadwaeovjnof.entries(),
                        bflxiojqadwaeovjnof.page(),
                        bflxiojqadwaeovjnof.total(),
                        ""
                     );
                  }
               } catch (RuntimeException var20) {
                  bkctflqpmnptkckehdv(
                     bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.ERROR,
                     "The server returned an unsupported public profile response.",
                     bflxiojqadwaeovjnof.entries(),
                     bflxiojqadwaeovjnof.page(),
                     bflxiojqadwaeovjnof.total(),
                     ""
                  );
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(
      bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr var0, String var1, List<bleocrwnmszqkxrrgdp.bkctflqpmnptkckehdv> var2, int var3, int var4, String var5
   ) {
      bteqygudtnxqzrdukwd = null;
      bflxiojqadwaeovjnof = new bleocrwnmszqkxrrgdp.bfxqezogxjgsojjjzvw(
         bflxiojqadwaeovjnof.requestId(), bflxiojqadwaeovjnof.contextId(), var0, bflxiojqadwaeovjnof.action(), var1, var2, var3, 6, var4, var5
      );
   }

   private static bleocrwnmszqkxrrgdp.bkctflqpmnptkckehdv bszckwcugsbsuzhekpq(JsonObject var0) {
      String var1 = benumylyzzmtucdkghr(var0, "id", 32, 32);
      String var2 = benumylyzzmtucdkghr(var0, "title", 1, 48);
      String var3 = benumylyzzmtucdkghr(var0, "description", 0, 160);
      String var4 = benumylyzzmtucdkghr(var0, "author", 1, 96);
      String var5 = benumylyzzmtucdkghr(var0, "minecraft", 1, 24);
      if (var1.matches("[a-f0-9]{32}")
         && var5.equals(bagcqakzyzyuhkdqlkv.bjihiaqmruypcxsgtcj())
         && var0.get("mine").isJsonPrimitive()
         && var0.get("mine").getAsJsonPrimitive().isBoolean()) {
         long var6 = bssjifcbliuubueddkh(var0, "createdAt");
         long var8 = bssjifcbliuubueddkh(var0, "downloads");
         String var10 = var0.has("purpose") ? benumylyzzmtucdkghr(var0, "purpose", 1, 24) : "overall";
         if (!com.bulletclient.client.config.benumylyzzmtucdkghr.bapaeqawaqkrfczvifo(var10)) {
            throw new IllegalArgumentException();
         } else {
            return new bleocrwnmszqkxrrgdp.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6, var8, var0.get("mine").getAsBoolean(), var10);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static String benumylyzzmtucdkghr(JsonObject var0, String var1, int var2, int var3) {
      JsonElement var4 = var0.get(var1);
      if (var4 != null && var4.isJsonPrimitive() && var4.getAsJsonPrimitive().isString() && bfxqezogxjgsojjjzvw(var4.getAsString(), var2, var3)) {
         return var4.getAsString();
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(String var0, int var1, int var2) {
      return var0 != null
         && var0.strip().codePointCount(0, var0.strip().length()) >= var1
         && var0.codePointCount(0, var0.length()) <= var2
         && var0.codePoints().noneMatch(Character::isISOControl);
   }

   private static long bssjifcbliuubueddkh(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
         long var3 = Long.parseLong(var2.getAsString());
         if (var3 < 0L) {
            throw new IllegalArgumentException();
         } else {
            return var3;
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int bfxqezogxjgsojjjzvw(JsonObject var0, String var1, int var2) {
      long var3 = bssjifcbliuubueddkh(var0, var1);
      if (var3 > var2) {
         throw new IllegalArgumentException();
      } else {
         return (int)var3;
      }
   }

   private static String bmwcsftxhkayxvxszyk(String var0) {
      if (var0 == null) {
         return "Public profiles are temporarily unavailable.";
      } else {
         return switch (var0) {
            case "NO_CONNECTION" -> "Could not reach public profiles. Please try again.";
            case "ACCOUNT_UNVERIFIED", "UNAPPROVED_BUILD" -> "Verify your Bullet account and use an approved client build.";
            case "ACCOUNT_CHANGED", "CANCELLED" -> "The account changed. Please try again.";
            case "PUBLIC_CONFIG_TOO_LARGE" -> "This profile is too large to share.";
            case "PUBLIC_CONFIG_INVALID" -> "The title, description or profile settings are unsupported.";
            case "PUBLIC_CONFIG_NOT_FOUND" -> "That public profile was removed. Refresh the list.";
            case "PUBLIC_CONFIG_LIMIT" -> "Your public profile limit was reached. Delete an older publication first.";
            case "FORBIDDEN" -> "Only the author can delete this public profile.";
            case "RATE_LIMITED" -> "Too many requests. Please wait and try again.";
            default -> "Public profiles are temporarily unavailable. Please try again.";
         };
      }
   }

   public static enum benumylyzzmtucdkghr {
      IDLE,
      PENDING,
      SUCCESS,
      ERROR;
   }

   public record bfxqezogxjgsojjjzvw(
      long requestId,
      long contextId,
      bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr phase,
      String action,
      String message,
      List<bleocrwnmszqkxrrgdp.bkctflqpmnptkckehdv> entries,
      int page,
      int pageSize,
      int total,
      String downloadedProfileName
   ) {
      public bfxqezogxjgsojjjzvw(
         long requestId,
         long contextId,
         bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr phase,
         String action,
         String message,
         List<bleocrwnmszqkxrrgdp.bkctflqpmnptkckehdv> entries,
         int page,
         int pageSize,
         int total,
         String downloadedProfileName
      ) {
         entries = List.copyOf(entries);
         this.requestId = requestId;
         this.contextId = contextId;
         this.phase = phase;
         this.action = action;
         this.message = message;
         this.entries = entries;
         this.page = page;
         this.pageSize = pageSize;
         this.total = total;
         this.downloadedProfileName = downloadedProfileName;
      }

      public boolean busy() {
         return this.phase == bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.PENDING;
      }

      public boolean success() {
         return this.phase == bleocrwnmszqkxrrgdp.benumylyzzmtucdkghr.SUCCESS;
      }
   }

   public record bkctflqpmnptkckehdv(
      String id, String title, String description, String author, String minecraft, long createdAt, long downloads, boolean mine, String purpose
   ) {
      public bkctflqpmnptkckehdv(String var1, String var2, String var3, String var4, String var5, long var6, long var8, boolean var10) {
         this(var1, var2, var3, var4, var5, var6, var8, var10, "overall");
      }
   }
}
