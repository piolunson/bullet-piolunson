package com.bulletclient.client.util.accounts;

import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import net.lenni0451.commons.httpclient.HttpClient;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_442;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.java.JavaAuthManager;
import net.raphimc.minecraftauth.java.model.MinecraftProfile;
import net.raphimc.minecraftauth.java.model.MinecraftToken;
import net.raphimc.minecraftauth.msa.service.impl.DeviceCodeMsaAuthService;

public final class bvvjsfohvxmiundfxqx {
   private static final com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx bjolkzfwhswkxtwgbtc = new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx();
   private final AtomicLong bnzgztgdpndvrlnomlf = new AtomicLong();
   private volatile Map<UUID, com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr> bcdmvhmwvqbbgphyyqi = Map.of();
   private volatile com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw bqqwkolebgppkezwbrl = new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(
      List.of(), "", "", "", false, false
   );
   private volatile Thread btscrllywmtuiyionwn;
   private volatile boolean btvrwoatcobuqfvjbvg;
   private final com.bulletclient.client.util.accounts.benumylyzzmtucdkghr bhxbgdaeigenazuppqp;

   public static com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx bmohynuqbgulvzoqwdi() {
      return bjolkzfwhswkxtwgbtc;
   }

   private com.bulletclient.client.util.accounts.benumylyzzmtucdkghr blgltqbwetrxgchqtev() {
      return (com.bulletclient.client.util.accounts.benumylyzzmtucdkghr)(this.bhxbgdaeigenazuppqp != null
         ? this.bhxbgdaeigenazuppqp
         : new com.bulletclient.client.util.accounts.bfxqezogxjgsojjjzvw(
            Path.of((String)System.getenv().getOrDefault("LOCALAPPDATA", System.getProperty("java.io.tmpdir")), "BulletClient", "accounts")
         ));
   }

   private bvvjsfohvxmiundfxqx() {
      this(null);
   }

   bvvjsfohvxmiundfxqx(com.bulletclient.client.util.accounts.benumylyzzmtucdkghr var1) {
      this.bhxbgdaeigenazuppqp = var1;
   }

   public com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw bsbrthwrukrxzgybucy() {
      return this.bqqwkolebgppkezwbrl;
   }

   public static boolean bvvnfqgeosrpuksupcb(String var0) {
      return var0 != null && var0.matches("[A-Za-z0-9_]{1,16}");
   }

   public static UUID bbsmojtzibeqfrlrbii(String var0) {
      if (!bvvnfqgeosrpuksupcb(var0)) {
         throw new IllegalArgumentException("Use 1–16 letters, digits or underscores.");
      } else {
         return UUID.nameUUIDFromBytes(("OfflinePlayer:" + var0).getBytes(StandardCharsets.UTF_8));
      }
   }

   private synchronized void bkctflqpmnptkckehdv(String var1, String var2, String var3, boolean var4) {
      this.bqqwkolebgppkezwbrl = new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(
         this.bcdmvhmwvqbbgphyyqi.values().stream().map(com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr::entry).toList(),
         var1,
         var2,
         var3,
         var4,
         this.btvrwoatcobuqfvjbvg
      );
   }

   private synchronized void bkctflqpmnptkckehdv(long var1, String var3, String var4, String var5, boolean var6) {
      if (this.bcagoqqwlnidbzurbkg(var1)) {
         this.bkctflqpmnptkckehdv(var3, var4, var5, var6);
      }
   }

   private synchronized void bkctflqpmnptkckehdv(String var1, com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var2) {
      if (!bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && (this.btscrllywmtuiyionwn == null || !this.btscrllywmtuiyionwn.isAlive())) {
         long var3 = this.bnzgztgdpndvrlnomlf.incrementAndGet();
         this.bkctflqpmnptkckehdv(var1, "", "", true);
         this.btscrllywmtuiyionwn = new Thread(
            () -> {
               try {
                  var2.run(var3);
               } catch (InterruptedException var21) {
                  Thread.currentThread().interrupt();
               } catch (Exception var22) {
                  this.bkctflqpmnptkckehdv(
                     var3,
                     var22 instanceof IOException
                        ? "Account connection or secure storage failed. Try again."
                        : "Sign-in could not finish. Check account ownership and try again.",
                     "",
                     "",
                     false
                  );
               } finally {
                  synchronized (this) {
                     if (this.bcagoqqwlnidbzurbkg(var3)) {
                        com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var11 = this.bqqwkolebgppkezwbrl;
                        this.bkctflqpmnptkckehdv(var11.status(), var11.code(), var11.verificationUri(), false);
                     }
                  }
               }
            },
            "Bullet-account-operation"
         );
         this.btscrllywmtuiyionwn.setDaemon(true);
         this.btscrllywmtuiyionwn.start();
      }
   }

   private boolean bcagoqqwlnidbzurbkg(long var1) {
      return this.bnzgztgdpndvrlnomlf.get() == var1
         && !Thread.currentThread().isInterrupted()
         && !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();
   }

   private void btbcbyfsotqsqmllqba(long var1) throws InterruptedException {
      if (!this.bcagoqqwlnidbzurbkg(var1)) {
         throw new InterruptedException();
      }
   }

   public void bbjjsjnzyqnsdeiobti() {
      if (!this.bqqwkolebgppkezwbrl.loaded()) {
         this.bkctflqpmnptkckehdv("Opening protected accounts…", var1 -> {
            this.bxchgglfuquhpchhwhf(var1);
            this.bkctflqpmnptkckehdv(var1, "Choose an account or add one.", "", "", false);
         });
      }
   }

   private void bxchgglfuquhpchhwhf(long var1) throws Exception {
      if (!this.btvrwoatcobuqfvjbvg) {
         JsonObject var3 = this.blgltqbwetrxgchqtev().btbulivlcthwnrfbooq();
         this.btbcbyfsotqsqmllqba(var1);
         LinkedHashMap var4 = new LinkedHashMap();
         if (var3.has("version") && var3.get("version").getAsInt() != 1) {
            throw new IOException("Unknown account store version.");
         } else {
            if (var3.has("accounts")) {
               JsonArray var5 = var3.getAsJsonArray("accounts");
               if (var5.size() > 64) {
                  throw new IOException("Too many stored accounts.");
               }

               for (JsonElement var7 : var5) {
                  JsonObject var8 = var7.getAsJsonObject();
                  String var9 = var8.get("name").getAsString();
                  UUID var10 = UUID.fromString(var8.get("id").getAsString());
                  if (!bvvnfqgeosrpuksupcb(var9)) {
                     throw new IOException("Invalid stored profile.");
                  }

                  boolean var11 = var8.has("auth");
                  if (!var11 && !bbsmojtzibeqfrlrbii(var9).equals(var10)) {
                     throw new IOException("Invalid offline identity.");
                  }

                  var4.put(
                     var10,
                     new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                        new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var10, var9, var11),
                        var11 ? var8.getAsJsonObject("auth").deepCopy() : null
                     )
                  );
               }
            }

            synchronized (this) {
               this.btbcbyfsotqsqmllqba(var1);
               this.bcdmvhmwvqbbgphyyqi = Collections.unmodifiableMap(var4);
               this.btvrwoatcobuqfvjbvg = true;
            }
         }
      }
   }

   private void bfxqezogxjgsojjjzvw(Map<UUID, com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr> var1, long var2) throws Exception {
      this.btbcbyfsotqsqmllqba(var2);
      JsonObject var4 = new JsonObject();
      var4.addProperty("version", 1);
      JsonArray var5 = new JsonArray();

      for (com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var7 : var1.values()) {
         JsonObject var8 = new JsonObject();
         var8.addProperty("id", var7.entry().id().toString());
         var8.addProperty("name", var7.entry().name());
         if (var7.auth() != null) {
            var8.add("auth", var7.auth().deepCopy());
         }

         var5.add(var8);
      }

      var4.add("accounts", var5);
      this.blgltqbwetrxgchqtev().bkctflqpmnptkckehdv(var4, () -> this.bcagoqqwlnidbzurbkg(var2));
      synchronized (this) {
         this.btbcbyfsotqsqmllqba(var2);
         this.bcdmvhmwvqbbgphyyqi = Collections.unmodifiableMap(new LinkedHashMap(var1));
      }
   }

   public void bpbataxrwzefbfgjros(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (!bvvnfqgeosrpuksupcb(var2)) {
         this.bkctflqpmnptkckehdv("Use 1–16 letters, digits or underscores.", "", "", false);
      } else {
         this.bkctflqpmnptkckehdv(
            "Saving offline profile…",
            var2x -> {
               this.bxchgglfuquhpchhwhf(var2x);
               this.btbcbyfsotqsqmllqba(var2x);
               UUID var4 = bbsmojtzibeqfrlrbii(var2);
               if (this.bcdmvhmwvqbbgphyyqi.size() >= 64 && !this.bcdmvhmwvqbbgphyyqi.containsKey(var4)) {
                  throw new IOException("Account limit reached.");
               } else {
                  LinkedHashMap var5 = new LinkedHashMap(this.bcdmvhmwvqbbgphyyqi);
                  var5.put(
                     var4,
                     new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                        new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var4, var2, false), null
                     )
                  );
                  this.bfxqezogxjgsojjjzvw(var5, var2x);
                  this.bkctflqpmnptkckehdv(var2x, "Offline profile saved. Select Use to switch.", "", "", false);
               }
            }
         );
      }
   }

   private static HttpClient bmkmrzretqiqknqqxrv() {
      return MinecraftAuth.createHttpClient("BulletClient/1.21.11 accounts").setConnectTimeout(10000).setReadTimeout(15000);
   }

   public void bgumosfudmkbzachrvx() {
      this.bkctflqpmnptkckehdv(
         "Waiting for Microsoft…",
         var1 -> {
            this.bxchgglfuquhpchhwhf(var1);
            JavaAuthManager var3 = JavaAuthManager.create(bmkmrzretqiqknqqxrv()).login(DeviceCodeMsaAuthService::new, (Consumer)var3x -> {
               if (this.bcagoqqwlnidbzurbkg(var1)) {
                  String var4x = var3x.getVerificationUri();
                  if (btxhdppbeafwgddtjvc(var4x)) {
                     this.bkctflqpmnptkckehdv(var1, "Open Microsoft and enter this code.", var3x.getUserCode(), var4x, true);
                  }
               }
            });
            this.btbcbyfsotqsqmllqba(var1);
            MinecraftProfile var4 = (MinecraftProfile)var3.getMinecraftProfile().getUpToDate();
            var3.getMinecraftToken().getUpToDate();
            this.btbcbyfsotqsqmllqba(var1);
            if (this.bcdmvhmwvqbbgphyyqi.size() >= 64 && !this.bcdmvhmwvqbbgphyyqi.containsKey(var4.getId())) {
               throw new IOException("Account limit reached.");
            } else {
               LinkedHashMap var5 = new LinkedHashMap(this.bcdmvhmwvqbbgphyyqi);
               var5.put(
                  var4.getId(),
                  new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                     new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var4.getId(), var4.getName(), true),
                     JavaAuthManager.toJson(var3)
                  )
               );
               this.bfxqezogxjgsojjjzvw(var5, var1);
               this.bkctflqpmnptkckehdv(var1, "Microsoft account saved. Select Use to switch.", "", "", false);
            }
         }
      );
   }

   public static boolean btxhdppbeafwgddtjvc(String var0) {
      try {
         URI var1 = URI.create(var0);
         String var2 = var1.getHost();
         return "https".equalsIgnoreCase(var1.getScheme())
            && var1.getUserInfo() == null
            && var2 != null
            && (
               var2.equals("microsoft.com")
                  || var2.endsWith(".microsoft.com")
                  || var2.equals("microsoftonline.com")
                  || var2.endsWith(".microsoftonline.com")
                  || var2.equals("live.com")
                  || var2.endsWith(".live.com")
            );
      } catch (RuntimeException var3) {
         return false;
      }
   }

   public void bxncoqjatpdqxpxgouc(UUID var1) {
      this.bkctflqpmnptkckehdv("Removing saved account…", var2 -> {
         this.bxchgglfuquhpchhwhf(var2);
         this.btbcbyfsotqsqmllqba(var2);
         LinkedHashMap var4 = new LinkedHashMap(this.bcdmvhmwvqbbgphyyqi);
         var4.remove(var1);
         this.bfxqezogxjgsojjjzvw(var4, var2);
         this.bkctflqpmnptkckehdv(var2, "Removed from saved accounts. Current session is unchanged.", "", "", false);
      });
   }

   public void bkctflqpmnptkckehdv(UUID var1, com.bulletclient.client.ui.bkctflqpmnptkckehdv var2) {
      class_310 var3 = class_310.method_1551();
      class_638 var4 = var3.field_1687;
      class_634 var5 = var3.method_1562();
      this.bkctflqpmnptkckehdv(
         "Preparing account…",
         var5x -> {
            this.bxchgglfuquhpchhwhf(var5x);
            com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var7;
            synchronized (this) {
               var7 = (com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr)this.bcdmvhmwvqbbgphyyqi.get(var1);
            }

            if (var7 != null) {
               class_310 var8 = class_310.method_1551();
               com.bulletclient.client.util.accounts.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var9;
               if (!var7.entry().microsoft()) {
                  var9 = new com.bulletclient.client.util.accounts.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     new class_320(var7.entry().name(), var1, "0", Optional.empty(), Optional.empty()),
                     UserApiService.OFFLINE,
                     null,
                     UserApiService.OFFLINE_PROPERTIES,
                     true
                  );
               } else {
                  JavaAuthManager var10 = JavaAuthManager.fromJson(bmkmrzretqiqknqqxrv(), var7.auth().deepCopy());
                  MinecraftProfile var11 = (MinecraftProfile)var10.getMinecraftProfile().getUpToDate();
                  String var12 = ((MinecraftToken)var10.getMinecraftToken().getUpToDate()).getToken();
                  if (!var11.getId().equals(var1)) {
                     throw new IOException("Account identity changed.");
                  }

                  UserApiService var13 = new YggdrasilAuthenticationService(var8.method_1487()).createUserApiService(var12);
                  ProfileResult var14 = var8.method_73361().comp_837().fetchProfile(var1, true);
                  UserProperties var15 = var13.fetchProperties();
                  if (var14 == null || !var14.profile().id().equals(var1)) {
                     throw new IOException("Account profile is unavailable.");
                  }

                  this.btbcbyfsotqsqmllqba(var5x);
                  var9 = new com.bulletclient.client.util.accounts.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     new class_320(var11.getName(), var1, var12, Optional.empty(), Optional.empty()), var13, var14, var15, false
                  );
                  LinkedHashMap var16 = new LinkedHashMap(this.bcdmvhmwvqbbgphyyqi);
                  var16.put(
                     var1,
                     new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                        new com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var1, var11.getName(), true),
                        JavaAuthManager.toJson(var10)
                     )
                  );
                  this.bfxqezogxjgsojjjzvw(var16, var5x);
               }

               this.btbcbyfsotqsqmllqba(var5x);
               this.bkctflqpmnptkckehdv(var5x, "Account ready.", "", "", false);
               var8.execute(
                  () -> {
                     if (this.bcagoqqwlnidbzurbkg(var5x) && var8.field_1755 == var2) {
                        AtomicReference var8x = new AtomicReference(var2);
                        var2.bzkstwxwvmfnbzwwxya(
                           () -> {
                              var8.method_44377()
                                 .method_46552(
                                    var8,
                                    var2,
                                    () -> var2.bzkstwxwvmfnbzwwxya(
                                       () -> {
                                          if (this.bcagoqqwlnidbzurbkg(var5x)
                                             && (var8.field_1755 == var2 || var8.field_1755 == var8x.get())
                                             && var8.field_1687 == var4
                                             && var8.method_1562() == var5) {
                                             if (var8.field_1687 != null || var8.method_1562() != null) {
                                                var8.method_73360(class_2561.method_43470("Switching account"));
                                             }

                                             if (this.bcagoqqwlnidbzurbkg(var5x)) {
                                                try {
                                                   com.bulletclient.client.util.accounts.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var8, var9);
                                                } catch (LinkageError | RuntimeException var11x) {
                                                   var8.method_1507(var2);
                                                   this.bkctflqpmnptkckehdv(
                                                      var5x, "Could not switch this launcher session. The previous account was restored.", "", "", false
                                                   );
                                                   return;
                                                }

                                                try {
                                                   var8.method_1507(new class_442());
                                                } catch (LinkageError | RuntimeException var10x) {
                                                   var8.method_1507(var2);
                                                }

                                                this.bkctflqpmnptkckehdv(var5x, "Using " + var9.user().method_1676(), "", "", false);
                                             }
                                          }
                                       }
                                    ),
                                    false
                                 );
                              var8x.set(var8.field_1755);
                           }
                        );
                     }
                  }
               );
            }
         }
      );
   }

   public Thread bminlslusnmyfwkgmyk() {
      this.bnzgztgdpndvrlnomlf.incrementAndGet();
      Thread var1 = this.btscrllywmtuiyionwn;
      if (var1 != null) {
         var1.interrupt();
      }

      synchronized (this) {
         this.bcdmvhmwvqbbgphyyqi = Map.of();
         this.btvrwoatcobuqfvjbvg = false;
         this.bkctflqpmnptkckehdv("", "", "", false);
         return var1;
      }
   }

   private record benumylyzzmtucdkghr(com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv entry, JsonObject auth) {
   }

   public record bfxqezogxjgsojjjzvw(
      List<com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv> entries,
      String status,
      String code,
      String verificationUri,
      boolean busy,
      boolean loaded
   ) {
   }

   public record bkctflqpmnptkckehdv(UUID id, String name, boolean microsoft) {
   }

   @FunctionalInterface
   private interface bvvjsfohvxmiundfxqx {
      void run(long var1) throws Exception;
   }
}
