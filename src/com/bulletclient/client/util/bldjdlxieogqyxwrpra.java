package com.bulletclient.client.util;

import com.bulletclient.client.config.ConfigManager;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy;
import java.util.function.Consumer;
import net.minecraft.class_310;

public final class bldjdlxieogqyxwrpra {
   private static final String bmdnrqmkktlebnugodq = "license-v2.dat";
   private static final String btfiztksypgyyxvfuso = "v2";
   private static final long bxucxgstyduyubmmmmj = 30L;
   private static final long bxoetwxnbjfqjhsmlgp = 15000L;
   private static final String bjlfxawehhjgdwcchle = "Reconnect to verify your license";
   private static volatile boolean bwnnxuqrajblgcnrbsh = false;
   private static volatile String bbmhofgbxmjebqafxoe = "Not activated";
   private static long brslhacffotbdawzalf = 0L;
   private static volatile String bigofloejihjeuwnycs = null;
   private static String bvxurqjujqefcxjtgmu = null;
   private static String bihqqrvmwmgewdgftuu = null;
   private static volatile bsbkrnouqymfxuvyujk bhiesqepvruvrnsqmhl = null;
   private static final bafluthstrmsbqamxgj bfmjjqpvnmrdnhmvkuv = new bafluthstrmsbqamxgj();
   private static final Object bcbcskojapafkdykovo = new Object();
   private static final bucehmglgsczgfdltwa bnwgksnhldouewacush = new bucehmglgsczgfdltwa();
   private static ThreadPoolExecutor balumvoswnggeedzzrx;
   private static volatile boolean bcufhfocmwbhgytwhgh;
   private static Thread baxvfbpkdnuiexgihhp = null;
   private static long boapwlzsmrylikfikwn = 0L;
   private static final bldjdlxieogqyxwrpra.bsxubcxqdnuuobulofm btaovdtumqxqnabezxl = new bldjdlxieogqyxwrpra.bsxubcxqdnuuobulofm(
      false, null, 0L, 0L, 0L, null, null
   );
   private static final Object bdzwcnhufmuddhehtqs = new Object();
   private static volatile boolean bndawrrskyvvdpfvbiy;
   private static long bchcerczulouzocmybm;
   private static long bcarhrxifjntlfmyasn = 1L;
   private static long bhdadvrxiemyrlylmxd;
   private static long btverzzrarxdxpgywxp;
   private static long bkryrssossjecaptior;
   private static bldjdlxieogqyxwrpra.benumylyzzmtucdkghr bvayekjgxoameecljgz;
   private static bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv bkwxioxfkzxnycwoukq = new bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(
      0L, bldjdlxieogqyxwrpra.bfxqezogxjgsojjjzvw.IDLE, "", null, 1L
   );

   private bldjdlxieogqyxwrpra() {
   }

   public static String bbommqicrrgcgiwqodo(String var0) {
      return com.bulletclient.client.util.bkctflqpmnptkckehdv.brnavjyuyalholsdzul(var0);
   }

   public static synchronized long bbfmppvievssttpasef() {
      brsvbtckjyswyxljdqk();
      return bcarhrxifjntlfmyasn;
   }

   static bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr bkctflqpmnptkckehdv(String var0, JsonObject var1, long var2) {
      bldjdlxieogqyxwrpra.benumylyzzmtucdkghr var4;
      String var5;
      synchronized (bldjdlxieogqyxwrpra.class) {
         brsvbtckjyswyxljdqk();
         if (bcufhfocmwbhgytwhgh || !bmhamemlnzsgtvxwgsc() || bvayekjgxoameecljgz == null) {
            return bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("ACCOUNT_UNVERIFIED");
         }

         if (var2 != bcarhrxifjntlfmyasn) {
            return bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("ACCOUNT_CHANGED");
         }

         var4 = bvayekjgxoameecljgz;
         var5 = bagcqakzyzyuhkdqlkv.sessionId();
      }

      bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr var11 = bagcqakzyzyuhkdqlkv.bkctflqpmnptkckehdv(
         var0, var4.licenseId, var4.deviceId, var4.deviceSecret, var5, bagcqakzyzyuhkdqlkv.bwwqpvttbiuxascwqzs(), var1
      );
      synchronized (bldjdlxieogqyxwrpra.class) {
         brsvbtckjyswyxljdqk();
         return !bcufhfocmwbhgytwhgh
               && bmhamemlnzsgtvxwgsc()
               && var2 == bcarhrxifjntlfmyasn
               && var4.equals(bvayekjgxoameecljgz)
               && var5.equals(bagcqakzyzyuhkdqlkv.sessionId())
            ? var11
            : bagcqakzyzyuhkdqlkv.benumylyzzmtucdkghr.bshxgnxuijttnwgyqct("ACCOUNT_CHANGED");
      }
   }

   public static synchronized bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv buhqohrubjiyeiwepcr() {
      brsvbtckjyswyxljdqk();
      return bkwxioxfkzxnycwoukq;
   }

   public static synchronized long bwxijxppfvdbiqososj(String var0) {
      brsvbtckjyswyxljdqk();
      return bssjifcbliuubueddkh(var0, bcarhrxifjntlfmyasn);
   }

   public static synchronized long bssjifcbliuubueddkh(String var0, long var1) {
      String var3 = bbommqicrrgcgiwqodo(var0);
      return var3 == null ? 0L : benumylyzzmtucdkghr(var3, false, var1);
   }

   public static synchronized long botqlxfrlbbnzvefcsr() {
      brsvbtckjyswyxljdqk();
      return bagrdiehfoleyifnkvk(bcarhrxifjntlfmyasn);
   }

   public static synchronized long bagrdiehfoleyifnkvk(long var0) {
      return benumylyzzmtucdkghr(null, true, var0);
   }

   private static void brsvbtckjyswyxljdqk() {
      bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
      bldjdlxieogqyxwrpra.benumylyzzmtucdkghr var1 = !bcufhfocmwbhgytwhgh && var0 != null && brslhacffotbdawzalf > 0L && bigofloejihjeuwnycs != null
         ? new bldjdlxieogqyxwrpra.benumylyzzmtucdkghr(brslhacffotbdawzalf, var0.bohzklwovlshwetweaa, var0.bcgzlvbddxllzbpcylf, bigofloejihjeuwnycs)
         : null;
      if (!Objects.equals(var1, bvayekjgxoameecljgz)) {
         bvayekjgxoameecljgz = var1;
         bhipfanbeqmjdmvzltq();
      }
   }

   private static void bhipfanbeqmjdmvzltq() {
      if (++bcarhrxifjntlfmyasn == 0L) {
         bcarhrxifjntlfmyasn++;
      }

      bkwxioxfkzxnycwoukq = new bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(0L, bldjdlxieogqyxwrpra.bfxqezogxjgsojjjzvw.IDLE, "", null, bcarhrxifjntlfmyasn);
   }

   private static long benumylyzzmtucdkghr(String var0, boolean var1, long var2) {
      brsvbtckjyswyxljdqk();
      if (var2 == bcarhrxifjntlfmyasn
         && btverzzrarxdxpgywxp == 0L
         && bmhamemlnzsgtvxwgsc()
         && bvayekjgxoameecljgz != null
         && bvayekjgxoameecljgz.owner != null
         && brslhacffotbdawzalf >= 4000000000L) {
         long var4 = System.nanoTime();
         if (bkryrssossjecaptior != 0L && var4 - bkryrssossjecaptior < 15000000000L) {
            return 0L;
         } else {
            bkryrssossjecaptior = var4;
            if (++bhdadvrxiemyrlylmxd == 0L) {
               bhdadvrxiemyrlylmxd++;
            }

            bldjdlxieogqyxwrpra.bvvjsfohvxmiundfxqx var6 = new bldjdlxieogqyxwrpra.bvvjsfohvxmiundfxqx(
               bhdadvrxiemyrlylmxd, bcarhrxifjntlfmyasn, bvayekjgxoameecljgz, bagcqakzyzyuhkdqlkv.sessionId(), var0, var1
            );
            btverzzrarxdxpgywxp = var6.requestId;
            bkwxioxfkzxnycwoukq = new bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(
               var6.requestId,
               bldjdlxieogqyxwrpra.bfxqezogxjgsojjjzvw.PENDING,
               var1 ? "Resetting account name..." : "Saving account name...",
               null,
               var6.contextId
            );
            Thread var7 = new Thread(() -> benumylyzzmtucdkghr(var6), "bullet-account-name");
            var7.setDaemon(true);

            try {
               var7.start();
            } catch (LinkageError | RuntimeException var9) {
               btverzzrarxdxpgywxp = 0L;
               bkctflqpmnptkckehdv(var6, "Could not start the name change. Please try again.");
            }

            return var6.requestId;
         }
      } else {
         return 0L;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bldjdlxieogqyxwrpra.bvvjsfohvxmiundfxqx var0) {
      brsvbtckjyswyxljdqk();
      return !bcufhfocmwbhgytwhgh
         && var0.contextId == bcarhrxifjntlfmyasn
         && Objects.equals(var0.identity, bvayekjgxoameecljgz)
         && var0.sessionId.equals(bagcqakzyzyuhkdqlkv.sessionId());
   }

   private static void bkctflqpmnptkckehdv(bldjdlxieogqyxwrpra.bvvjsfohvxmiundfxqx var0, String var1) {
      if (bkctflqpmnptkckehdv(var0)) {
         bkwxioxfkzxnycwoukq = new bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(
            var0.requestId, bldjdlxieogqyxwrpra.bfxqezogxjgsojjjzvw.ERROR, var1, null, var0.contextId
         );
      }
   }

   private static void benumylyzzmtucdkghr(bldjdlxieogqyxwrpra.bvvjsfohvxmiundfxqx var0) {
      try {
         synchronized (bcbcskojapafkdykovo) {
            synchronized (bldjdlxieogqyxwrpra.class) {
               if (!bkctflqpmnptkckehdv(var0)) {
                  return;
               }

               if (!bmhamemlnzsgtvxwgsc()) {
                  bkctflqpmnptkckehdv(var0, "Account verification expired. Refresh your account before changing the name.");
                  return;
               }
            }

            bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var62 = bmbgtfexqjmlowzobzx.bjwsmbgtsvumzxlghis();
            String var3 = var62.nonce();
            long var4 = var62.startedAt();
            bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var6 = bagcqakzyzyuhkdqlkv.bkctflqpmnptkckehdv(
               var0.identity.licenseId, var0.identity.deviceId, var0.identity.deviceSecret, var0.sessionId, var3, var0.submittedName
            );
            if (!var6.bbgfzfwhjhoeyyibukk) {
               synchronized (bldjdlxieogqyxwrpra.class) {
                  bkctflqpmnptkckehdv(var0, bzxzbctpbvwkebephnx(var6.blixfxrsmmxtnmlyqdc));
                  return;
               }
            }

            bsbkrnouqymfxuvyujk var7 = bsbkrnouqymfxuvyujk.bvaostvfijgvljikbyh(var6.bqaelfxgminarayfaup);
            bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr var8 = bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv(var62, var6.bqaelfxgminarayfaup, var0.identity.licenseId);
            synchronized (bldjdlxieogqyxwrpra.class) {
               if (!bkctflqpmnptkckehdv(var0)) {
                  return;
               }

               long var10 = var7 == null ? 0L : Math.max(briqbvvfayxgrhhvjon(), var7.buesjrobizwfydsvhgk + bafluthstrmsbqamxgj.bjiyifoxqitfnmmvpoz(var4));
               if (var7 == null
                  || !bfmjjqpvnmrdnhmvkuv.byrvqokxuminwmkfmqs(var7.buesjrobizwfydsvhgk)
                  || var6.brslhacffotbdawzalf != var0.identity.licenseId
                  || !var7.bkctflqpmnptkckehdv(var0.identity.licenseId, var0.identity.deviceId, var0.sessionId, var3, var10)
                  || !var0.identity.owner.equals(var7.bcgzlvbddxllzbpcylf)
                  || !var0.reset && !var0.submittedName.equals(var7.btzdvkiiynsmcmeusax)
                  || var8 == null
                  || !var8.boxsdkdrwrgnczklwic()) {
                  bkctflqpmnptkckehdv(var0, "The signed name response was rejected. Refresh your account and try again.");
                  return;
               }

               bsbkrnouqymfxuvyujk var12 = bhiesqepvruvrnsqmhl;
               String var13 = bvxurqjujqefcxjtgmu;
               String var14 = bihqqrvmwmgewdgftuu;
               String var15 = bbmhofgbxmjebqafxoe;
               boolean var16 = bwnnxuqrajblgcnrbsh;
               boolean var17 = false;

               try {
                  bvxurqjujqefcxjtgmu = var6.bqaelfxgminarayfaup;
                  bihqqrvmwmgewdgftuu = var3;
                  bkctflqpmnptkckehdv(var7, var62, var8);
                  var17 = bwnnxuqrajblgcnrbsh;
               } catch (LinkageError | RuntimeException var54) {
               }

               if (!var17) {
                  bhiesqepvruvrnsqmhl = var12;
                  bvxurqjujqefcxjtgmu = var13;
                  bihqqrvmwmgewdgftuu = var14;
                  bwnnxuqrajblgcnrbsh = var16;
                  bbmhofgbxmjebqafxoe = var15;
                  bkctflqpmnptkckehdv(var0, "The signed name response expired. Refresh your account and try again.");
                  return;
               }

               if (!var16) {
                  class_310.method_1551().execute(() -> {
                     if (bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh) {
                        ConfigManager.basqxdqdlvrszfjmgxh();
                     }
                  });
               }
            }

            boolean var64 = bjnmhyeebbuilcgexup();
            synchronized (bldjdlxieogqyxwrpra.class) {
               if (!bkctflqpmnptkckehdv(var0)) {
                  return;
               }

               if (!var64) {
                  bkctflqpmnptkckehdv(var0, "Name changed online, but local license storage could not be updated. Refresh your account.");
               } else {
                  bkwxioxfkzxnycwoukq = new bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(
                     var0.requestId,
                     bldjdlxieogqyxwrpra.bfxqezogxjgsojjjzvw.SUCCESS,
                     var0.reset ? "Name reset. Your Discord nickname appears when available." : "Account name saved.",
                     var7.btzdvkiiynsmcmeusax,
                     var0.contextId
                  );
                  return;
               }
            }
         }
      } catch (LinkageError | RuntimeException var59) {
         synchronized (bldjdlxieogqyxwrpra.class) {
            bkctflqpmnptkckehdv(var0, "Could not change the name. Refresh your account and try again.");
            return;
         }
      } finally {
         synchronized (bldjdlxieogqyxwrpra.class) {
            if (btverzzrarxdxpgywxp == var0.requestId) {
               btverzzrarxdxpgywxp = 0L;
            }
         }
      }
   }

   private static String bzxzbctpbvwkebephnx(String var0) {
      if ("RATE_LIMITED".equals(var0)) {
         return "Too many name changes. Please wait and try again.";
      } else if ("INVALID_ACCOUNT_NAME".equals(var0)) {
         return "Name rejected. Use 1-64 safe characters.";
      } else if ("NETWORK_DNS".equals(var0)) {
         return "License server DNS lookup failed. Check your connection and retry.";
      } else if ("NETWORK_TIMEOUT".equals(var0)) {
         return "The license server connection timed out. Please retry.";
      } else if ("NETWORK_CONNECT".equals(var0)) {
         return "Could not connect to the license server. Please retry.";
      } else if ("NETWORK_TLS".equals(var0)) {
         return "The license server TLS check failed. Check your connection and system clock.";
      } else if ("NETWORK_RESPONSE".equals(var0)) {
         return "The license server response was incomplete. Please retry.";
      } else {
         return "NO_CONNECTION".equals(var0)
            ? "Could not reach the account service. Check your connection and try again."
            : "Name could not be changed. Refresh your account and try again.";
      }
   }

   public static boolean bmhamemlnzsgtvxwgsc() {
      if (bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh) {
         bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
         return var0 != null
            && var0.bkctflqpmnptkckehdv(
               brslhacffotbdawzalf, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bagcqakzyzyuhkdqlkv.sessionId(), bihqqrvmwmgewdgftuu, briqbvvfayxgrhhvjon()
            );
      } else {
         return false;
      }
   }

   public static String bpmttsruzouikjziskp() {
      bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
      if (bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh && var0 != null) {
         if (!var0.bkctflqpmnptkckehdv(
            brslhacffotbdawzalf, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bagcqakzyzyuhkdqlkv.sessionId(), bihqqrvmwmgewdgftuu, briqbvvfayxgrhhvjon()
         )) {
            return "";
         } else {
            String var1 = var0.bhntzilmaklwqoiwlhb;
            if (var1 != null && var1.matches("[0-9a-fA-F]{64}") && buuuwxrkhcvqfgqfdsm.bqnvbbhbajjolugjfmr(var0.bshfwncbgwbuqkqdycw)) {
               return var0 == bhiesqepvruvrnsqmhl && bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh ? var1.toLowerCase(Locale.ROOT) : "";
            } else {
               return "";
            }
         }
      } else {
         return "";
      }
   }

   public static String bujkdfwrenkdywsprpe() {
      bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
      if (bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh && var0 != null) {
         if (!var0.bkctflqpmnptkckehdv(
            brslhacffotbdawzalf, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bagcqakzyzyuhkdqlkv.sessionId(), bihqqrvmwmgewdgftuu, briqbvvfayxgrhhvjon()
         )) {
            return "";
         } else {
            String var1 = var0.bhntzilmaklwqoiwlhb;
            if (var1 != null
               && var1.matches("[0-9a-fA-F]{64}")
               && buuuwxrkhcvqfgqfdsm.bqnvbbhbajjolugjfmr(var0.bshfwncbgwbuqkqdycw)
               && bsnsgoscledcgljnroo.benumylyzzmtucdkghr(var1, var0.bshfwncbgwbuqkqdycw, var0.bxbxoagtntyyoqvktnp)) {
               return var0 == bhiesqepvruvrnsqmhl && bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh ? var1.toLowerCase(Locale.ROOT) : "";
            } else {
               return "";
            }
         }
      } else {
         return "";
      }
   }

   public static bldjdlxieogqyxwrpra.bsxubcxqdnuuobulofm beyslfqxvvvkwthazxe() {
      bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
      if (bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh && var0 != null) {
         long var1 = briqbvvfayxgrhhvjon();
         return var0.bkctflqpmnptkckehdv(
                  brslhacffotbdawzalf, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bagcqakzyzyuhkdqlkv.sessionId(), bihqqrvmwmgewdgftuu, var1
               )
               && var0 == bhiesqepvruvrnsqmhl
               && bwnnxuqrajblgcnrbsh
               && !bcufhfocmwbhgytwhgh
            ? new bldjdlxieogqyxwrpra.bsxubcxqdnuuobulofm(
               true,
               var0.bwhascyavvovunxigfd,
               var0.briqjsvflebwnawlima(var1),
               var0.brhhpdxbartwqmixcmt,
               var0.bgrlttlynxckraoevhv,
               var0.bcgzlvbddxllzbpcylf,
               var0.btzdvkiiynsmcmeusax
            )
            : btaovdtumqxqnabezxl;
      } else {
         return btaovdtumqxqnabezxl;
      }
   }

   public static String bxrifyqmlmtsjorjmgs() {
      return bbmhofgbxmjebqafxoe;
   }

   public static synchronized boolean baeoghecprgjbneuvyd() {
      bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
      if (bmhamemlnzsgtvxwgsc()
         && var0 != null
         && var0.bcgzlvbddxllzbpcylf != null
         && bigofloejihjeuwnycs != null
         && brslhacffotbdawzalf > 0L
         && !bcufhfocmwbhgytwhgh) {
         long var1 = System.nanoTime();
         if (bchcerczulouzocmybm != 0L && var1 - bchcerczulouzocmybm < 15000000000L) {
            return false;
         } else {
            bchcerczulouzocmybm = var1;
            synchronized (bdzwcnhufmuddhehtqs) {
               bndawrrskyvvdpfvbiy = true;
               bdzwcnhufmuddhehtqs.notifyAll();
            }

            bmsqfntmurtwjggbedd();
            return true;
         }
      } else {
         return false;
      }
   }

   public static void shutdown() {
      long var0;
      synchronized (bldjdlxieogqyxwrpra.class) {
         bcufhfocmwbhgytwhgh = true;
         bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
         var0 = bnwgksnhldouewacush.brekeriokywmzermwhk();
         if (balumvoswnggeedzzrx != null) {
            balumvoswnggeedzzrx.shutdownNow();
         }

         bwnnxuqrajblgcnrbsh = false;
         bndawrrskyvvdpfvbiy = false;
         bvayekjgxoameecljgz = null;
         bhipfanbeqmjdmvzltq();
      }

      if (baxvfbpkdnuiexgihhp != null) {
         baxvfbpkdnuiexgihhp.interrupt();
      }

      Thread var6 = new Thread(() -> {
         synchronized (bcbcskojapafkdykovo) {
            long var3;
            String var5;
            synchronized (bldjdlxieogqyxwrpra.class) {
               if (!bcufhfocmwbhgytwhgh || !bnwgksnhldouewacush.bjribsytoelitunvykw(var0)) {
                  return;
               }

               var3 = brslhacffotbdawzalf;
               var5 = bigofloejihjeuwnycs;
            }

            if (var3 > 0L && var5 != null) {
               bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw(var3, var5);
            }
         }
      }, "bullet-license-close");
      var6.setDaemon(true);
      var6.start();

      try {
         var6.join(1500L);
      } catch (InterruptedException var4) {
         Thread.currentThread().interrupt();
      }
   }

   public static String bvhfpbexaazoswqnvon() {
      return bjofgnzdvnlhkoztyzp.btnlnmeuhwfnkmrnyxd();
   }

   public static String biludoigsjffyqemkua() {
      bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
      if (var0 == null) {
         return "Unavailable";
      } else {
         long var1 = var0.briqjsvflebwnawlima(briqbvvfayxgrhhvjon());
         if (var1 == Long.MAX_VALUE) {
            return "Lifetime";
         } else if (var1 <= 0L) {
            return "0m";
         } else {
            long var3 = var1 / 86400L;
            long var5 = var1 % 86400L / 3600L;
            long var7 = var1 % 3600L / 60L;
            if (var3 > 0L) {
               return var3 + "d " + var5 + "h";
            } else {
               return var5 > 0L ? var5 + "h " + var7 + "m" : var7 + "m";
            }
         }
      }
   }

   public static boolean btepknchpbeytybygdg() {
      if (bmhamemlnzsgtvxwgsc()) {
         return false;
      } else {
         long var0 = System.currentTimeMillis();
         if (var0 - boapwlzsmrylikfikwn < 15000L) {
            return false;
         } else {
            boapwlzsmrylikfikwn = var0;
            return true;
         }
      }
   }

   public static synchronized boolean bwlnkrwlkguvkysoxue() {
      bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
      bwnnxuqrajblgcnrbsh = false;
      bhiesqepvruvrnsqmhl = null;
      bvayekjgxoameecljgz = null;
      bhipfanbeqmjdmvzltq();
      bcufhfocmwbhgytwhgh = false;
      bxbdvieequmfdykcxnx();
      return bwnnxuqrajblgcnrbsh;
   }

   private static synchronized void bxbdvieequmfdykcxnx() {
      if (!bcufhfocmwbhgytwhgh) {
         long var0 = bnwgksnhldouewacush.bympmmfejkiupmgcybq();
         bbmhofgbxmjebqafxoe = "Checking secure license storage...";
         if (balumvoswnggeedzzrx == null || balumvoswnggeedzzrx.isShutdown()) {
            balumvoswnggeedzzrx = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(1), var0x -> {
               Thread var1 = new Thread(var0x, "bullet-license-storage");
               var1.setDaemon(true);
               return var1;
            }, new DiscardOldestPolicy());
            balumvoswnggeedzzrx.allowCoreThreadTimeOut(true);
         }

         balumvoswnggeedzzrx.getQueue().clear();
         balumvoswnggeedzzrx.execute(
            () -> {
               synchronized (bcbcskojapafkdykovo) {
                  synchronized (bldjdlxieogqyxwrpra.class) {
                     if (bcufhfocmwbhgytwhgh || !bnwgksnhldouewacush.bcagoqqwlnidbzurbkg(var0)) {
                        return;
                     }
                  }

                  try {
                     bqobixepechtghxyufu var15 = befahvctqfvunqoiiqy();
                     long var16 = 0L;
                     if (var15 != null && var15.serverTime() > 0L) {
                        bsbkrnouqymfxuvyujk var6 = bsbkrnouqymfxuvyujk.bvaostvfijgvljikbyh(var15.raw());
                        if (var6 != null
                           && "lease".equals(var6.bttohchxhimejerlthd)
                           && var6.brslhacffotbdawzalf > 0L
                           && var6.brslhacffotbdawzalf == var15.id()
                           && var6.bohzklwovlshwetweaa.equals(bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns())) {
                           var16 = Math.min(var15.serverTime(), var6.buesjrobizwfydsvhgk);
                        }
                     }

                     synchronized (bldjdlxieogqyxwrpra.class) {
                        if (bcufhfocmwbhgytwhgh || !bnwgksnhldouewacush.bcagoqqwlnidbzurbkg(var0)) {
                           return;
                        }

                        if (var15 != null) {
                           brslhacffotbdawzalf = var15.id();
                           bigofloejihjeuwnycs = var15.secret();
                           bvxurqjujqefcxjtgmu = var15.raw();
                           bihqqrvmwmgewdgftuu = var15.nonce();
                           bfmjjqpvnmrdnhmvkuv.bixuykhuwvjsdcaxaeb(var16);
                        }

                        bnwgksnhldouewacush.bvghaodnnuvasfdzzux(var0);
                        bbmhofgbxmjebqafxoe = brslhacffotbdawzalf > 0L && bigofloejihjeuwnycs != null ? "Checking license online..." : "Not activated";
                        bmsqfntmurtwjggbedd();
                     }
                  } catch (LinkageError | Exception var12) {
                     synchronized (bldjdlxieogqyxwrpra.class) {
                        if (!bcufhfocmwbhgytwhgh && bnwgksnhldouewacush.bcagoqqwlnidbzurbkg(var0)) {
                           bbmhofgbxmjebqafxoe = "Saved activation is locked or unreadable - unlock system storage and retry";
                        }
                     }
                  }
               }
            }
         );
      }
   }

   public static synchronized void bxhpiayosbraqqjxldr() {
      if (bwnnxuqrajblgcnrbsh) {
         bsbkrnouqymfxuvyujk var0 = bhiesqepvruvrnsqmhl;
         long var1 = briqbvvfayxgrhhvjon();
         if (var0 == null || !var0.blzwjbidsahzvdrmsfc(var1)) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = var0 != null && var0.briqjsvflebwnawlima(var1) == 0L ? "License expired" : "Reconnect to verify your license";
         }
      }
   }

   public static String birkdwfmnwcvxwshjft(String var0) {
      synchronized (bldjdlxieogqyxwrpra.class) {
         if (bcufhfocmwbhgytwhgh) {
            return "Client is closing";
         }

         if (!bnwgksnhldouewacush.ready()) {
            bxbdvieequmfdykcxnx();
            return "Checking saved activation - unlock system storage and try again";
         }
      }

      synchronized (bcbcskojapafkdykovo) {
         return btzynjtrztptxqdxcdo(var0);
      }
   }

   private static String btzynjtrztptxqdxcdo(String var0) {
      if (bcufhfocmwbhgytwhgh) {
         return "Client is closing";
      } else {
         long var1 = bnwgksnhldouewacush.bwzecmljqjdfnrcvoqe();
         if (var1 == 0L) {
            return "Checking secure license storage - try again";
         } else {
            String var3 = bisctjrvekexcwnromw.normalize(var0);
            if (var3.isEmpty()) {
               return "Enter your code";
            } else {
               if (bigofloejihjeuwnycs == null) {
                  bigofloejihjeuwnycs = bagcqakzyzyuhkdqlkv.bbvsepohjkhaaynmsvt();
               }

               String var4 = bpdmarwefhmvkszqumr();
               if (var4 != null) {
                  return var4 + " - activation was not sent";
               } else if (!bcufhfocmwbhgytwhgh && bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var1)) {
                  bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var5 = bmbgtfexqjmlowzobzx.bjwsmbgtsvumzxlghis();
                  String var6 = var5.nonce();
                  long var7 = var5.startedAt();
                  bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var9 = bagcqakzyzyuhkdqlkv.bfxqezogxjgsojjjzvw(var3, bigofloejihjeuwnycs, var6);
                  if (!var9.bbgfzfwhjhoeyyibukk) {
                     return blqnxlzmljxnpwphjcs(var9.blixfxrsmmxtnmlyqdc);
                  } else {
                     bsbkrnouqymfxuvyujk var10 = bsbkrnouqymfxuvyujk.bvaostvfijgvljikbyh(var9.bqaelfxgminarayfaup);
                     if (var10 != null && var10.bulrescvoowqyfcpmnp.isEmpty()) {
                        return "License server update required - contact support";
                     } else if (var10 != null
                        && bigofloejihjeuwnycs.equals(var9.bigofloejihjeuwnycs)
                        && var10.bkctflqpmnptkckehdv(
                           var9.brslhacffotbdawzalf,
                           bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(),
                           bagcqakzyzyuhkdqlkv.sessionId(),
                           var6,
                           var10.buesjrobizwfydsvhgk + bafluthstrmsbqamxgj.bjiyifoxqitfnmmvpoz(var7)
                        )) {
                        bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr var11 = bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv(
                           var5, var9.bqaelfxgminarayfaup, var9.brslhacffotbdawzalf
                        );
                        String var12;
                        synchronized (bldjdlxieogqyxwrpra.class) {
                           if (bcufhfocmwbhgytwhgh || !bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var1)) {
                              return "Client session changed - try again";
                           }

                           if (!bfmjjqpvnmrdnhmvkuv.byrvqokxuminwmkfmqs(var10.buesjrobizwfydsvhgk)) {
                              return "Server response rejected — try again";
                           }

                           brslhacffotbdawzalf = var9.brslhacffotbdawzalf;
                           bigofloejihjeuwnycs = var9.bigofloejihjeuwnycs;
                           bvxurqjujqefcxjtgmu = var9.bqaelfxgminarayfaup;
                           bihqqrvmwmgewdgftuu = var6;
                           bkctflqpmnptkckehdv(var10, var5, var11);
                           if (!bwnnxuqrajblgcnrbsh) {
                              bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
                           }

                           var12 = bdhthwqupmhulquexpi();
                           bmsqfntmurtwjggbedd();
                        }

                        bjnmhyeebbuilcgexup();
                        return var12;
                     } else {
                        return "Server response rejected — try again";
                     }
                  }
               } else {
                  return "Client session changed - activation was not sent";
               }
            }
         }
      }
   }

   private static String bdhthwqupmhulquexpi() {
      if (bmhamemlnzsgtvxwgsc()) {
         return "";
      } else {
         String var0 = bbmhofgbxmjebqafxoe;
         return var0 != null && !var0.isBlank() ? var0 : "License verification failed — try again";
      }
   }

   public static void bkctflqpmnptkckehdv(String var0, Consumer<String> var1) {
      Thread var2 = new Thread(() -> {
         String var2x = var0;

         try {
            var1.accept(birkdwfmnwcvxwshjft(bisctjrvekexcwnromw.normalize(var2x)));
         } catch (Exception var4) {
            var1.accept("Activation failed. Check your connection and try again.");
         }
      }, "bullet-activate");
      var2.setDaemon(true);
      var2.start();
   }

   private static void bkctflqpmnptkckehdv(bsbkrnouqymfxuvyujk var0, bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var1, bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr var2) {
      long var3 = var1.startedAt();
      if (var0 == null) {
         bwnnxuqrajblgcnrbsh = false;
         bbmhofgbxmjebqafxoe = bvxurqjujqefcxjtgmu == null ? "Not activated — use !activate <code>" : "License data damaged";
      } else {
         bhiesqepvruvrnsqmhl = var0;
         long var5 = Math.max(briqbvvfayxgrhhvjon(), var0.buesjrobizwfydsvhgk + bafluthstrmsbqamxgj.bjiyifoxqitfnmmvpoz(var3));
         if (!var0.bohzklwovlshwetweaa.equals(bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns())) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = "This license belongs to another PC";
         } else if (var0.brslhacffotbdawzalf != brslhacffotbdawzalf
            || !bagcqakzyzyuhkdqlkv.sessionId().equals(var0.bulrescvoowqyfcpmnp)
            || bihqqrvmwmgewdgftuu == null
            || !bihqqrvmwmgewdgftuu.equals(var0.bkohlznhsdzmohiftro)) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = "License data damaged";
         } else if (!var0.blzwjbidsahzvdrmsfc(var5)) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = "Reconnect to verify your license";
         } else if (!var0.bkctflqpmnptkckehdv(
            brslhacffotbdawzalf, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bagcqakzyzyuhkdqlkv.sessionId(), bihqqrvmwmgewdgftuu, var5
         )) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = "License data damaged";
         } else if (var2 != null && !var2.boxsdkdrwrgnczklwic()) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = "Update Bullet Client: this build is outdated or modified";
         } else if (!bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv(var2, var0.bydrjvpkqjtakpldrhm, brslhacffotbdawzalf)) {
            bwnnxuqrajblgcnrbsh = false;
            bbmhofgbxmjebqafxoe = "Reconnect to verify your license";
         } else {
            bfmjjqpvnmrdnhmvkuv.batqmzqcbmuzfjtbnmu(var0.buesjrobizwfydsvhgk, var3);
            bwnnxuqrajblgcnrbsh = true;
            bbmhofgbxmjebqafxoe = "";
         }

         brsvbtckjyswyxljdqk();
      }
   }

   private static long briqbvvfayxgrhhvjon() {
      return bfmjjqpvnmrdnhmvkuv.bbddbjsdejmpxqyokhn();
   }

   private static synchronized void bmsqfntmurtwjggbedd() {
      if ((baxvfbpkdnuiexgihhp == null || !baxvfbpkdnuiexgihhp.isAlive())
         && bigofloejihjeuwnycs != null
         && brslhacffotbdawzalf > 0L
         && !bcufhfocmwbhgytwhgh
         && bnwgksnhldouewacush.ready()) {
         baxvfbpkdnuiexgihhp = new Thread(bldjdlxieogqyxwrpra::bimdclufrsmtfdxznmv, "bullet-license");
         baxvfbpkdnuiexgihhp.setDaemon(true);
         baxvfbpkdnuiexgihhp.start();
      }
   }

   private static void bimdclufrsmtfdxznmv() {
      try {
         while (!bcufhfocmwbhgytwhgh) {
            long var0 = 30L;

            try {
               if (bigofloejihjeuwnycs == null) {
                  return;
               }

               boolean var2;
               synchronized (bdzwcnhufmuddhehtqs) {
                  var2 = bndawrrskyvvdpfvbiy;
                  bndawrrskyvvdpfvbiy = false;
               }

               bsbkrnouqymfxuvyujk var28 = bhiesqepvruvrnsqmhl;
               long var4 = var28 == null ? 0L : Math.min(var28.bdibkflugbrhaxkgdyk, var28.buesjrobizwfydsvhgk + 30L) - briqbvvfayxgrhhvjon();
               if (!var2 && bwnnxuqrajblgcnrbsh && var4 > 0L) {
                  var0 = Math.min(var0, var4);
               } else {
                  buatdszknszvpwcqgei();
               }
            } catch (Throwable var25) {
            }

            try {
               synchronized (bdzwcnhufmuddhehtqs) {
                  if (!bndawrrskyvvdpfvbiy && !bcufhfocmwbhgytwhgh) {
                     bdzwcnhufmuddhehtqs.wait(var0 * 1000L);
                  }
               }
            } catch (InterruptedException var24) {
               return;
            }
         }
      } finally {
         synchronized (bldjdlxieogqyxwrpra.class) {
            if (baxvfbpkdnuiexgihhp == Thread.currentThread()) {
               baxvfbpkdnuiexgihhp = null;
               if (!bcufhfocmwbhgytwhgh && bnwgksnhldouewacush.ready()) {
                  bmsqfntmurtwjggbedd();
               }
            }
         }
      }
   }

   private static void buatdszknszvpwcqgei() {
      synchronized (bcbcskojapafkdykovo) {
         brkotujjbvgiycdvver();
      }
   }

   private static void brkotujjbvgiycdvver() {
      long var0 = bnwgksnhldouewacush.bwzecmljqjdfnrcvoqe();
      if (!bcufhfocmwbhgytwhgh && var0 != 0L && bigofloejihjeuwnycs != null && brslhacffotbdawzalf > 0L) {
         bmbgtfexqjmlowzobzx.bfxqezogxjgsojjjzvw var2 = bmbgtfexqjmlowzobzx.bjwsmbgtsvumzxlghis();
         String var3 = var2.nonce();
         long var4 = var2.startedAt();
         bagcqakzyzyuhkdqlkv.bvvjsfohvxmiundfxqx var6 = bagcqakzyzyuhkdqlkv.bkctflqpmnptkckehdv(brslhacffotbdawzalf, bigofloejihjeuwnycs, var3);
         if (!bcufhfocmwbhgytwhgh && bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var0)) {
            if (var6.bbgfzfwhjhoeyyibukk) {
               bsbkrnouqymfxuvyujk var19 = bsbkrnouqymfxuvyujk.bvaostvfijgvljikbyh(var6.bqaelfxgminarayfaup);
               if (var19 != null && var19.bulrescvoowqyfcpmnp.isEmpty()) {
                  synchronized (bldjdlxieogqyxwrpra.class) {
                     if (!bcufhfocmwbhgytwhgh && bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var0)) {
                        bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
                        bwnnxuqrajblgcnrbsh = false;
                        bbmhofgbxmjebqafxoe = "License server update required - contact support";
                     }
                  }
               } else if (var19 != null
                  && var19.bkctflqpmnptkckehdv(
                     brslhacffotbdawzalf,
                     bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(),
                     bagcqakzyzyuhkdqlkv.sessionId(),
                     var3,
                     var19.buesjrobizwfydsvhgk + bafluthstrmsbqamxgj.bjiyifoxqitfnmmvpoz(var4)
                  )) {
                  bmbgtfexqjmlowzobzx.benumylyzzmtucdkghr var8 = bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv(var2, var6.bqaelfxgminarayfaup, brslhacffotbdawzalf);
                  synchronized (bldjdlxieogqyxwrpra.class) {
                     if (bcufhfocmwbhgytwhgh
                        || !bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var0)
                        || !bfmjjqpvnmrdnhmvkuv.byrvqokxuminwmkfmqs(var19.buesjrobizwfydsvhgk)) {
                        return;
                     }

                     boolean var10 = !bwnnxuqrajblgcnrbsh;
                     bvxurqjujqefcxjtgmu = var6.bqaelfxgminarayfaup;
                     bihqqrvmwmgewdgftuu = var3;
                     bkctflqpmnptkckehdv(var19, var2, var8);
                     if (!bwnnxuqrajblgcnrbsh) {
                        bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
                     }

                     if (var10 && bwnnxuqrajblgcnrbsh) {
                        class_310.method_1551().execute(() -> {
                           if (bwnnxuqrajblgcnrbsh && !bcufhfocmwbhgytwhgh) {
                              ConfigManager.basqxdqdlvrszfjmgxh();
                           }
                        });
                     }
                  }

                  bjnmhyeebbuilcgexup();
               }
            } else {
               if (var6.bgdjvlmqcoxnoclrmxc()) {
                  synchronized (bldjdlxieogqyxwrpra.class) {
                     if (bcufhfocmwbhgytwhgh || !bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var0)) {
                        return;
                     }

                     bwnnxuqrajblgcnrbsh = false;
                     bbmhofgbxmjebqafxoe = blqnxlzmljxnpwphjcs(var6.blixfxrsmmxtnmlyqdc);
                     behnxwqwkpcbruvlbwe();
                  }
               } else {
                  synchronized (bldjdlxieogqyxwrpra.class) {
                     if (bcufhfocmwbhgytwhgh || !bnwgksnhldouewacush.bwneuuknicpsalbtyhj(var0)) {
                        return;
                     }

                     if (!bwnnxuqrajblgcnrbsh
                        || "SESSION_IN_USE".equals(var6.blixfxrsmmxtnmlyqdc)
                        || "SESSION_REQUIRED".equals(var6.blixfxrsmmxtnmlyqdc)
                        || var6.bouycvdjxqpywblzlci()
                        || var6.bttsadoucdswlwvbfvy == 400 && "BALANCE_PAYMENT_REVERSED".equals(var6.blixfxrsmmxtnmlyqdc)) {
                        bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
                        bwnnxuqrajblgcnrbsh = false;
                        bbmhofgbxmjebqafxoe = blqnxlzmljxnpwphjcs(var6.blixfxrsmmxtnmlyqdc);
                     }
                  }
               }
            }
         }
      }
   }

   private static Path bphmmalycteetgxrtkn() {
      return ConfigManager.bplvcsrhljnbrdcrqen().resolve("license-v2.dat");
   }

   private static Path bxqknexmvkvssqxduhe() {
      try {
         return bayjjqcaktckhxonvqg();
      } catch (LinkageError | Exception var1) {
         return null;
      }
   }

   private static Path bayjjqcaktckhxonvqg() throws Exception {
      if (bzmjafghqhyoewxwcdt.bqicpcwmyxltdyluuvw()) {
         return bzmjafghqhyoewxwcdt.bxqknexmvkvssqxduhe();
      } else if (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC
         && bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu() != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX) {
         String var0 = System.getenv("LOCALAPPDATA");
         if (var0 == null || var0.isEmpty()) {
            var0 = System.getProperty("user.home");
         }

         if (var0 != null && !var0.isEmpty()) {
            return Paths.get(var0, ".bulletclient", "state.dat");
         } else {
            throw new IOException("License mirror directory unavailable");
         }
      } else {
         return byisrsvtgxhvdrxvson.bxqknexmvkvssqxduhe();
      }
   }

   private static bqobixepechtghxyufu befahvctqfvunqoiiqy() throws Exception {
      return bqobixepechtghxyufu.recover(bphmmalycteetgxrtkn(), bldjdlxieogqyxwrpra::bayjjqcaktckhxonvqg, bldjdlxieogqyxwrpra::read, "v2");
   }

   private static boolean bjnmhyeebbuilcgexup() {
      return bpdmarwefhmvkszqumr() == null;
   }

   private static String bpdmarwefhmvkszqumr() {
      String var0 = "v2\n"
         + brslhacffotbdawzalf
         + "\n"
         + (bigofloejihjeuwnycs == null ? "" : bigofloejihjeuwnycs)
         + "\n"
         + (bvxurqjujqefcxjtgmu == null ? "" : bvxurqjujqefcxjtgmu)
         + "\n"
         + (bihqqrvmwmgewdgftuu == null ? "" : bihqqrvmwmgewdgftuu)
         + "\n"
         + bfmjjqpvnmrdnhmvkuv.bysnnkagepfixpyfgfi()
         + "\n";
      byte[] var1 = var0.getBytes(StandardCharsets.UTF_8);

      byte[] var2;
      label76: {
         String var4;
         try {
            var2 = bljlricbmdzbpkbielw.bvgzgwrclrwtmyyzdmz(var1);
            break label76;
         } catch (Exception var10) {
            var4 = bljlricbmdzbpkbielw.benumylyzzmtucdkghr(var10);
         } finally {
            Arrays.fill(var1, (byte)0);
         }

         return var4;
      }

      if (var2.length > 16384) {
         return "License state exceeds the secure storage limit";
      } else {
         try {
            boolean var3 = benumylyzzmtucdkghr(bphmmalycteetgxrtkn(), var2);
            boolean var12 = benumylyzzmtucdkghr(bxqknexmvkvssqxduhe(), var2);
            return !var3 && !var12 ? "License file storage is not writable" : null;
         } catch (Exception var9) {
            return "License file storage is not writable";
         }
      }
   }

   private static void behnxwqwkpcbruvlbwe() {
      bmbgtfexqjmlowzobzx.bupjcdexpmkvgzzrtxp();
      brslhacffotbdawzalf = 0L;
      bigofloejihjeuwnycs = null;
      bvxurqjujqefcxjtgmu = null;
      bihqqrvmwmgewdgftuu = null;
      bhiesqepvruvrnsqmhl = null;
      bduerghvnfxovuowvek(bphmmalycteetgxrtkn());
      bduerghvnfxovuowvek(bxqknexmvkvssqxduhe());
   }

   private static String read(Path var0) throws Exception {
      if (var0 == null) {
         throw new IOException("License path unavailable");
      } else {
         BasicFileAttributes var1;
         try {
            var1 = Files.readAttributes(var0, BasicFileAttributes.class);
         } catch (NoSuchFileException var13) {
            return null;
         }

         if (var1.isRegularFile() && var1.size() <= 16384L) {
            byte[] var2;
            try {
               InputStream var3 = Files.newInputStream(var0);

               try {
                  var2 = var3.readNBytes(16385);
               } catch (Throwable var14) {
                  if (var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var12) {
                        var14.addSuppressed(var12);
                     }
                  }

                  throw var14;
               }

               if (var3 != null) {
                  var3.close();
               }
            } catch (NoSuchFileException var15) {
               return null;
            }

            String var18;
            try {
               if (var2.length > 16384) {
                  throw new IOException("License state is too large");
               }

               if (bljlricbmdzbpkbielw.bhchzcpptyvoksmewkr(var2)) {
                  byte[] var17 = var2;
                  var2 = bljlricbmdzbpkbielw.bssjifcbliuubueddkh(var2);
                  Arrays.fill(var17, (byte)0);
               } else if (com.bulletclient.client.config.bkctflqpmnptkckehdv.bfxqezogxjgsojjjzvw(var2)) {
                  var2 = com.bulletclient.client.config.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm(var2);
                  if (var2 == null) {
                     throw new IOException("Legacy state decryption failed");
                  }
               }

               var18 = new String(var2, StandardCharsets.UTF_8);
            } finally {
               if (var2 != null) {
                  Arrays.fill(var2, (byte)0);
               }
            }

            return var18;
         } else {
            throw new IOException("Invalid license state file");
         }
      }
   }

   private static boolean benumylyzzmtucdkghr(Path var0, byte[] var1) {
      if (var0 == null) {
         return false;
      } else {
         try {
            Files.createDirectories(var0.getParent());
            Path var2 = Files.createTempFile(var0.getParent(), "license-", ".tmp");

            try {
               Files.write(var2, var1, new OpenOption[0]);
               Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } finally {
               Files.deleteIfExists(var2);
            }

            return true;
         } catch (Exception var7) {
            return false;
         }
      }
   }

   private static void bduerghvnfxovuowvek(Path var0) {
      if (var0 != null) {
         try {
            Files.deleteIfExists(var0);
         } catch (Throwable var2) {
         }
      }
   }

   private static String brrfswgehnjyvsidgjf(String var0) {
      return var0.isEmpty() ? null : var0;
   }

   private static String blqnxlzmljxnpwphjcs(String var0) {
      if (var0 == null) {
         return "Activation failed";
      } else {
         switch (var0) {
            case "CODE_INVALID":
               return "Invalid code";
            case "CODE_USED":
               return "This code has already been used";
            case "CODE_EXPIRED":
               return "This code has expired — request a new one";
            case "TRIAL_ALREADY_USED_ON_THIS_PC":
               return "A free trial has already been used on this PC";
            case "DEVICE_LIMIT":
               return "This license is linked to another PC - reset device through support";
            case "DEVICE_PROOF_REQUIRED":
               return "Saved device proof is missing - request a device reset";
            case "SESSION_IN_USE":
               return "Another session is active - close it or wait up to 5 minutes";
            case "SESSION_REQUIRED":
               return "Update Bullet Client to use this license server";
            case "REVOKED":
            case "DEVICE_REVOKED":
               return "This license has been revoked";
            case "EXPIRED":
               return "This license has expired";
            case "UNAUTHORIZED":
            case "UNKNOWN_DEVICE":
            case "UNKNOWN_LICENSE":
               return "Device access removed - request a device reset";
            case "RATE_LIMITED":
               return "Too many attempts — wait an hour";
            case "NETWORK_DNS":
               return "License server DNS lookup failed";
            case "NETWORK_TIMEOUT":
               return "License server connection timed out";
            case "NETWORK_CONNECT":
               return "Could not connect to the license server";
            case "NETWORK_TLS":
               return "License server TLS check failed";
            case "NETWORK_RESPONSE":
               return "License server response was incomplete";
            case "NO_CONNECTION":
               return "No connection to the license server";
            case "UNAPPROVED_BUILD":
               return "This version is unavailable for activation. Check for an update.";
            case "DEVICE_NOT_AUTHORIZED":
               return "Computer credentials changed. Get a new code from your account";
            case "DEVICE_TICKET_REQUIRED":
               return "Open a support ticket to change computers";
            case "LICENSE_NOT_OWNED":
               return "Get your activation code from bulletclient.fun";
            case "COMPUTER_TRIAL_ALREADY_USED":
               return "A trial has already been used on this computer";
            case "LICENSE_OWNER_MISMATCH":
               return "Get your activation code from bulletclient.fun";
            case "BALANCE_PAYMENT_REVERSED":
               return "A balance payment was reversed. Contact support.";
            case "PAIRING_EXPIRED":
               return "Connection expired. Get a code from bulletclient.fun";
            case "PAIRING_REVOKED":
               return "Computer assignment changed. Get a new activation code";
            case "LEGACY_LICENSES_RETIRED":
               return "Get a new activation code from bulletclient.fun";
            case "INVALID_ACTIVATION_CODE":
               return "Invalid activation code. Copy it from your Bullet account";
            case "ACTIVATION_CODE_USED":
               return "This activation code has already been used";
            case "ACTIVATION_CODE_REPLACED":
               return "This code was replaced. Copy the new code from your account";
            case "REQUEST_CONFLICT":
               return "This code is already linked to another computer or installation";
            default:
               return "Activation failed (" + var0 + ")";
         }
      }
   }

   private record benumylyzzmtucdkghr(long licenseId, String deviceId, String owner, String deviceSecret) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      IDLE,
      PENDING,
      SUCCESS,
      ERROR;
   }

   public record bkctflqpmnptkckehdv(long requestId, bldjdlxieogqyxwrpra.bfxqezogxjgsojjjzvw phase, String message, String confirmedName, long contextId) {
   }

   public record bsxubcxqdnuuobulofm(
      boolean verified,
      brldcjxawxwtrmxcasb profile,
      long licenseSecondsLeft,
      long licenseStartedAt,
      long licenseExpiresAt,
      String linkedDiscordId,
      String accountName
   ) {
      public boolean discordLinked() {
         return this.verified && this.linkedDiscordId != null;
      }
   }

   private record bvvjsfohvxmiundfxqx(
      long requestId, long contextId, bldjdlxieogqyxwrpra.benumylyzzmtucdkghr identity, String sessionId, String submittedName, boolean reset
   ) {
   }
}
