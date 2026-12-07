package com.bulletclient.client.util;

import com.bulletclient.client.release.TrustedReleaseCrypto;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public final class bsbkrnouqymfxuvyujk {
   private static final long bwkaxsgnclhiikpbkyk = 90L;
   private static final long bnvtfsfxnpwffroohbk = 9007199254740991L;
   private static final String bpfpbbivfwrlbrifhas = "MCowBQYDK2VwAyEAnwV4HgkvQIEYY18tNjT2oGs/YWJ7iR+QM9f110YifG4=";
   public final String bydrjvpkqjtakpldrhm;
   public final String bttohchxhimejerlthd;
   public final String bhntzilmaklwqoiwlhb;
   public final String bshfwncbgwbuqkqdycw;
   private final boolean bzrenaowwmemhbsfrip;
   public final long brslhacffotbdawzalf;
   public final String bohzklwovlshwetweaa;
   public final String bxbxoagtntyyoqvktnp;
   public final long buesjrobizwfydsvhgk;
   public final long bdibkflugbrhaxkgdyk;
   public final long bgrlttlynxckraoevhv;
   public final long brhhpdxbartwqmixcmt;
   public final String bcgzlvbddxllzbpcylf;
   public final brldcjxawxwtrmxcasb bwhascyavvovunxigfd;
   public final String btzdvkiiynsmcmeusax;
   public final String bkohlznhsdzmohiftro;
   public final String bulrescvoowqyfcpmnp;
   final long btpoziypwrjkfmedzft;

   private bsbkrnouqymfxuvyujk(String var1, JsonObject var2) {
      this.bydrjvpkqjtakpldrhm = var1;
      this.bttohchxhimejerlthd = brtrqdjaojhkiehriqq(var2, "typ");
      this.bhntzilmaklwqoiwlhb = brtrqdjaojhkiehriqq(var2, "sha256");
      this.bshfwncbgwbuqkqdycw = brtrqdjaojhkiehriqq(var2, "mc");
      this.brslhacffotbdawzalf = bqvfnbleutdmpguxhqn(var2, "lid");
      this.btpoziypwrjkfmedzft = benumylyzzmtucdkghr(var2, this.brslhacffotbdawzalf);
      this.bohzklwovlshwetweaa = brtrqdjaojhkiehriqq(var2, "did");
      this.bxbxoagtntyyoqvktnp = brtrqdjaojhkiehriqq(var2, "tier");
      this.buesjrobizwfydsvhgk = bqvfnbleutdmpguxhqn(var2, "iat");
      this.bdibkflugbrhaxkgdyk = bqvfnbleutdmpguxhqn(var2, "exp");
      if (!var2.has("lexp")) {
         throw new IllegalArgumentException("Missing signed license expiry");
      } else {
         this.bgrlttlynxckraoevhv = var2.get("lexp").isJsonNull() ? -1L : bqvfnbleutdmpguxhqn(var2, "lexp");
         boolean var3 = "trial".equals(this.bxbxoagtntyyoqvktnp)
            || "premium".equals(this.bxbxoagtntyyoqvktnp)
            || "development".equals(this.bxbxoagtntyyoqvktnp);
         boolean var4 = this.buesjrobizwfydsvhgk > 0L
            && this.bdibkflugbrhaxkgdyk > this.buesjrobizwfydsvhgk
            && this.bdibkflugbrhaxkgdyk - this.buesjrobizwfydsvhgk <= 300L
            && this.buesjrobizwfydsvhgk <= 9007199254740901L
            && (var2.get("lexp").isJsonNull() || this.bgrlttlynxckraoevhv > 0L);
         this.bzrenaowwmemhbsfrip = var3
            && var4
            && "lease".equals(this.bttohchxhimejerlthd)
            && buuuwxrkhcvqfgqfdsm.bqnvbbhbajjolugjfmr(this.bshfwncbgwbuqkqdycw)
            && (
               this.bhntzilmaklwqoiwlhb.matches("[0-9a-f]{64}")
                  || "development".equals(this.bxbxoagtntyyoqvktnp) && "development".equals(this.bhntzilmaklwqoiwlhb)
            );
         this.brhhpdxbartwqmixcmt = bfxqezogxjgsojjjzvw(var2, this.buesjrobizwfydsvhgk);
         this.bcgzlvbddxllzbpcylf = brdmrfeixepxqautxdi(var2);
         this.bwhascyavvovunxigfd = brldcjxawxwtrmxcasb.fromSignedPayload(var2);
         this.btzdvkiiynsmcmeusax = bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var2, this.bwhascyavvovunxigfd);
         this.bkohlznhsdzmohiftro = brtrqdjaojhkiehriqq(var2, "nonce");
         this.bulrescvoowqyfcpmnp = brtrqdjaojhkiehriqq(var2, "sid");
      }
   }

   private static String brtrqdjaojhkiehriqq(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isString()) {
         return var2.getAsString();
      } else {
         throw new IllegalArgumentException("Invalid signed string claim: " + var1);
      }
   }

   private static long bqvfnbleutdmpguxhqn(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
         long var3 = var2.getAsBigDecimal().longValueExact();
         if (var3 >= -9007199254740991L && var3 <= 9007199254740991L) {
            return var3;
         } else {
            throw new IllegalArgumentException("Signed integer claim exceeds the server range: " + var1);
         }
      } else {
         throw new IllegalArgumentException("Invalid signed integer claim: " + var1);
      }
   }

   private static long benumylyzzmtucdkghr(JsonObject var0, long var1) {
      if (!var0.has("generation") && !bagcqakzyzyuhkdqlkv.bxespupezflugvkonkt(var1)) {
         return 0L;
      } else {
         long var3 = bqvfnbleutdmpguxhqn(var0, "generation");
         if (var3 <= 0L) {
            throw new IllegalArgumentException("Invalid signed license generation");
         } else {
            return var3;
         }
      }
   }

   private static String brdmrfeixepxqautxdi(JsonObject var0) {
      try {
         JsonElement var1 = var0.get("discord_id");
         if (var1 != null && var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isString()) {
            String var2 = var1.getAsString();
            if (!var2.matches("[1-9][0-9]{16,19}")) {
               return null;
            } else {
               Long.parseUnsignedLong(var2);
               return var2;
            }
         } else {
            return null;
         }
      } catch (RuntimeException var3) {
         return null;
      }
   }

   private static long bfxqezogxjgsojjjzvw(JsonObject var0, long var1) {
      try {
         JsonElement var3 = var0.get("lstart");
         if (var3 != null && var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isNumber()) {
            long var4 = var3.getAsBigDecimal().longValueExact();
            return var4 > 0L && var4 <= var1 ? var4 : 0L;
         } else {
            return 0L;
         }
      } catch (RuntimeException var6) {
         return 0L;
      }
   }

   public static bsbkrnouqymfxuvyujk bvaostvfijgvljikbyh(String var0) {
      if (var0 != null && var0.length() <= 32768) {
         try {
            int var1 = var0.indexOf(46);
            if (var1 > 0 && var1 != var0.length() - 1) {
               String var2 = var0.substring(0, var1);
               byte[] var3 = Base64.getUrlDecoder().decode(var0.substring(var1 + 1));
               if (!TrustedReleaseCrypto.verifyLease(
                  var2.getBytes(StandardCharsets.US_ASCII), var3, Base64.getDecoder().decode("MCowBQYDK2VwAyEAnwV4HgkvQIEYY18tNjT2oGs/YWJ7iR+QM9f110YifG4=")
               )) {
                  return null;
               } else {
                  String var4 = new String(Base64.getUrlDecoder().decode(var2), StandardCharsets.UTF_8);
                  JsonObject var5 = JsonParser.parseString(var4).getAsJsonObject();
                  return bqvfnbleutdmpguxhqn(var5, "v") != 2L ? null : new bsbkrnouqymfxuvyujk(var0, var5);
               }
            } else {
               return null;
            }
         } catch (Throwable var6) {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean bkctflqpmnptkckehdv(long var1, String var3, String var4, String var5, long var6) {
      if (!this.bzrenaowwmemhbsfrip) {
         return false;
      } else if (this.brslhacffotbdawzalf != var1 || this.brslhacffotbdawzalf <= 0L) {
         return false;
      } else if (!this.bohzklwovlshwetweaa.equals(var3)) {
         return false;
      } else if (var4 == null || var4.isEmpty() || !var4.equals(this.bulrescvoowqyfcpmnp)) {
         return false;
      } else {
         return var5 != null && !var5.isEmpty() && var5.equals(this.bkohlznhsdzmohiftro)
            ? this.blzwjbidsahzvdrmsfc(var6)
               && this.bdibkflugbrhaxkgdyk - this.buesjrobizwfydsvhgk <= 300L
               && (!"trial".equals(this.bxbxoagtntyyoqvktnp) || this.bgrlttlynxckraoevhv > 0L)
               && (this.bgrlttlynxckraoevhv < 0L || this.bdibkflugbrhaxkgdyk <= this.bgrlttlynxckraoevhv)
            : false;
      }
   }

   boolean blzwjbidsahzvdrmsfc(long var1) {
      return this.buesjrobizwfydsvhgk > 0L && var1 >= this.buesjrobizwfydsvhgk && var1 < this.btnjsdbyfhklzbboygu();
   }

   long btnjsdbyfhklzbboygu() {
      return Math.min(this.bdibkflugbrhaxkgdyk, this.buesjrobizwfydsvhgk + 90L);
   }

   public long briqjsvflebwnawlima(long var1) {
      return this.bgrlttlynxckraoevhv < 0L ? Long.MAX_VALUE : Math.max(0L, this.bgrlttlynxckraoevhv - var1);
   }

   private static PublicKey buvohddzxiujpifcbhd() throws Exception {
      byte[] var0 = Base64.getDecoder().decode("MCowBQYDK2VwAyEAnwV4HgkvQIEYY18tNjT2oGs/YWJ7iR+QM9f110YifG4=");
      return TrustedReleaseCrypto.ed25519Keys().generatePublic(new X509EncodedKeySpec(var0));
   }
}
