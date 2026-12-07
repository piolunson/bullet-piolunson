package com.bulletclient.client.compat.anubis.module.impl.misc;

import com.bulletclient.client.compat.anubis.event.bjbuqboszjjecjhwvtr;
import com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek;
import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_370;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_370.class_9037;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class btktsyzjpevueiiqpxe extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Logger boywyniczxrvimydlrx = LoggerFactory.getLogger("Anubis");
   private static final Set<String> bkppqgcphdhhprnbave = Set.of("freecamera");
   private static final long bvtwpkdyzlsmykxocvh = 500L;
   private static final String bskxqpzieiaitnjkjgn = "\ud83d\udea8 Player Detection Alert";
   private static final int bvddehsunpkfmcwchlq = 15158332;
   private static final class_9037 bqpvaovsqrawospqdup = new class_9037();
   private static final ExecutorService bwcbhvompoziporchtu = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Anubis-PlayerDetection-Webhook");
      var1.setDaemon(true);
      return var1;
   });
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bkligjpjfgtkmmgqslp = this.bkctflqpmnptkckehdv(
      "modules-to-toggle", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Modules To Toggle", "")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bpechcjvvctcjqxvpgd = this.bkctflqpmnptkckehdv(
      "disconnect", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Disconnect", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bdwexnoacimydtratdv = this.bkctflqpmnptkckehdv(
      "notification-mode", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Notification Mode", "Both", "Chat", "Toast", "Both")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx buatzxdwfvltdntmxca = this.bkctflqpmnptkckehdv(
      "toggle-on-detect", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Toggle On Detect", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bepvmiokygtlutallbc = this.bkctflqpmnptkckehdv(
      "user-whitelist", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("User Whitelist", "")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bjqakxipjdoxnmcftxy = this.bkctflqpmnptkckehdv(
      "webhook", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Webhook", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi btabucjvfbrdmardktw = this.bkctflqpmnptkckehdv(
      "webhook-url", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Webhook URL", "")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bkrwmxkezndscuxkzui = this.bkctflqpmnptkckehdv(
      "self-ping", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Self Ping", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bijafzwxedklroiiikv = this.bkctflqpmnptkckehdv(
      "discord-id", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Discord ID", "")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx btbnjswoadviabqrqup = this.bkctflqpmnptkckehdv(
      "enable-panic-pay", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Enable Panic Pay", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bgqhyogtvrvtytzjgoc = this.bkctflqpmnptkckehdv(
      "target-player", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Target Player", "")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bzjilivfzdlsvvufuma = this.bkctflqpmnptkckehdv(
      "amount", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Amount", "")
   );
   private final Set<String> bcejjiplxbpcduyoewo = new HashSet();
   private class_638 btmvgclhmscfvbxrlxa;
   private class_2535 bwuxbapmfhfsjoesmpq;
   private Object btrjdqrwtbtofpwfgnx;
   private Object bevijdqfjwsnmdrwwna;
   private Object bvggsbqybiueyotkuce;
   private Set<String> bxvtbolkofdjbsbsozb = Set.of();
   private long brtzbjzpvxzwhddshod;
   private String bxlvoogdfotthcfybyp;
   private Set<String> bovtuleduxbceablagd = Set.of();

   public btktsyzjpevueiiqpxe() {
      super(
         "player-detection",
         "Player Detection",
         "Detects when players are in the world.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
      this.brxpnmzptdkxjeztnus();
      this.btabucjvfbrdmardktw.bkctflqpmnptkckehdv(this.bjqakxipjdoxnmcftxy::bmwcsftxhkayxvxszyk);
      this.bkrwmxkezndscuxkzui.bkctflqpmnptkckehdv(this.bjqakxipjdoxnmcftxy::bmwcsftxhkayxvxszyk);
      this.bijafzwxedklroiiikv.bkctflqpmnptkckehdv(() -> this.bjqakxipjdoxnmcftxy.bmwcsftxhkayxvxszyk() && this.bkrwmxkezndscuxkzui.bmwcsftxhkayxvxszyk());
      this.bgqhyogtvrvtytzjgoc.bkctflqpmnptkckehdv(this.btbnjswoadviabqrqup::bmwcsftxhkayxvxszyk);
      this.bzjilivfzdlsvvufuma.bkctflqpmnptkckehdv(this.btbnjswoadviabqrqup::bmwcsftxhkayxvxszyk);
      this.btabucjvfbrdmardktw.bxjhfenqzeprzohqnlr();
      this.bijafzwxedklroiiikv.bxjhfenqzeprzohqnlr();
      this.btbnjswoadviabqrqup.bxjhfenqzeprzohqnlr();
      this.bgqhyogtvrvtytzjgoc.bxjhfenqzeprzohqnlr();
      this.bzjilivfzdlsvvufuma.bxjhfenqzeprzohqnlr();
      this.bepvmiokygtlutallbc.bxjhfenqzeprzohqnlr();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bcejjiplxbpcduyoewo.clear();
      this.btmvgclhmscfvbxrlxa = null;
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya.TYPE, bjbuqboszjjecjhwvtr.POST, this::onTick);
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bcejjiplxbpcduyoewo.clear();
      this.btmvgclhmscfvbxrlxa = null;
      this.bvkoqxjmaylrctwytgg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bcejjiplxbpcduyoewo.clear();
      this.btmvgclhmscfvbxrlxa = null;
      this.bvkoqxjmaylrctwytgg();
   }

   private void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      this.bobwzwehhhdsnmvhjhg(var2);
      class_746 var3 = var2.field_1724;
      class_638 var4 = var2.field_1687;
      if (var3 != null && var4 != null) {
         if (var4 != this.btmvgclhmscfvbxrlxa) {
            this.bcejjiplxbpcduyoewo.clear();
            this.btmvgclhmscfvbxrlxa = var4;
         }

         String var5 = var3.method_7334().name();
         UUID var6 = var3.method_5667();
         Set var7 = this.bwyxqucrouvbvtureoc();
         LinkedHashSet var8 = null;

         for (class_742 var10 : var4.method_18456()) {
            String var11;
            String var12;
            if (var10 != var3
               && !var6.equals(var10.method_5667())
               && (var12 = var10.method_7334().name()) != null
               && !var12.equals(var5)
               && !bkppqgcphdhhprnbave.contains(var11 = var12.toLowerCase(Locale.ROOT))
               && !var7.contains(var11)) {
               if (var8 == null) {
                  var8 = new LinkedHashSet();
               }

               var8.add(var12);
            }
         }

         if (var8 == null) {
            this.bcejjiplxbpcduyoewo.clear();
         } else if (!var8.equals(this.bcejjiplxbpcduyoewo)) {
            this.bcejjiplxbpcduyoewo.clear();
            this.bcejjiplxbpcduyoewo.addAll(var8);
            this.bkctflqpmnptkckehdv(var8);
         }
      } else {
         this.bcejjiplxbpcduyoewo.clear();
         this.btmvgclhmscfvbxrlxa = null;
      }
   }

   private void bkctflqpmnptkckehdv(Set<String> var1) {
      class_310 var2 = class_310.method_1551();
      String var3 = this.bdwexnoacimydtratdv.bftnhtyrririhlmzfns();
      switch (var3) {
         case "Chat":
            this.benumylyzzmtucdkghr(var1);
            break;
         case "Toast":
            this.barmyywqevseuzkmjfd(var2);
            break;
         default:
            this.benumylyzzmtucdkghr(var1);
            this.barmyywqevseuzkmjfd(var2);
      }

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var6 : this.brfggrxufttcbfhfqev()) {
         var6.bcrjzecsrhrdfmjliwi();
      }

      if (this.btbnjswoadviabqrqup.bmwcsftxhkayxvxszyk()) {
         this.bgqurtxjxahwllrsdlj(var2);
      }

      if (this.bjqakxipjdoxnmcftxy.bmwcsftxhkayxvxszyk()) {
         this.bkctflqpmnptkckehdv(var2, var1);
      }

      if (this.buatzxdwfvltdntmxca.bmwcsftxhkayxvxszyk()) {
         this.bcrjzecsrhrdfmjliwi();
      }

      if (this.bpechcjvvctcjqxvpgd.bmwcsftxhkayxvxszyk()) {
         this.benumylyzzmtucdkghr(var2, var1);
      }
   }

   private void benumylyzzmtucdkghr(Set<String> var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
         this,
         bkctflqpmnptkckehdv(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bqvfnbleutdmpguxhqn(var1.size() == 1 ? "Player detected" : "Players detected")
               .bgwhwihbukxgcmfkmlw(": "),
            var1
         )
      );
   }

   private static com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var0, Collection<String> var1
   ) {
      boolean var2 = true;

      for (String var4 : var1) {
         if (!var2) {
            var0.bgwhwihbukxgcmfkmlw(", ");
         }

         var0.brtrqdjaojhkiehriqq(var4);
         var2 = false;
      }

      return var0;
   }

   private void barmyywqevseuzkmjfd(class_310 var1) {
      class_370.method_1990(
         var1.method_1566(), bqpvaovsqrawospqdup, class_2561.method_43470(this.beheuaxlkpyhciqcmqx()), class_2561.method_43470("Player Detected!")
      );
   }

   private List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> brfggrxufttcbfhfqev() {
      String var1 = this.bkligjpjfgtkmmgqslp.bftnhtyrririhlmzfns();
      if (var1.isBlank()) {
         return List.of();
      } else {
         LinkedHashSet var2 = new LinkedHashSet();

         for (String var6 : var1.split(",")) {
            String var7 = var6.trim();
            if (!var7.isEmpty()) {
               String var8 = com.bulletclient.client.compat.anubis.config.benumylyzzmtucdkghr.btktsyzjpevueiiqpxe(var7);
               if (var8 != null) {
                  var7 = var8;
               }

               String var9 = var7.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");

               for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var11 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                  .bzcgqmklwfcuxwwhrfq()) {
                  String var12 = var11 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var13
                     ? var13.bpoprtrqzpqessmnhjs()
                     : var11.bdfnjbzvbabjyfsolbg();
                  if (var12.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "").equals(var9)
                     || var11.bbmhjtpwzmcvrguvfwy().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "").equals(var9)) {
                     if (var11 != this
                        && !(var11 instanceof com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var14 && !var14.bcelhfldkdfsqcoxrsm())) {
                        var2.add(var11);
                     }
                     break;
                  }
               }
            }
         }

         return new ArrayList(var2);
      }
   }

   private Set<String> bwyxqucrouvbvtureoc() {
      String var1 = this.bepvmiokygtlutallbc.bftnhtyrririhlmzfns();
      if (!var1.equals(this.bxlvoogdfotthcfybyp)) {
         HashSet var2 = new HashSet();

         for (String var6 : var1.split(",")) {
            String var7 = var6.trim();
            if (!var7.isEmpty()) {
               var2.add(var7.toLowerCase(Locale.ROOT));
            }
         }

         this.bovtuleduxbceablagd = var2;
         this.bxlvoogdfotthcfybyp = var1;
      }

      return this.bovtuleduxbceablagd;
   }

   private void bgqurtxjxahwllrsdlj(class_310 var1) {
      String var2 = this.bgqhyogtvrvtytzjgoc.bftnhtyrririhlmzfns().trim();
      String var3 = this.bzjilivfzdlsvvufuma.bftnhtyrririhlmzfns().trim();
      if (var2.isEmpty()) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Panic pay target is ")
               .bssjifcbliuubueddkh("not set")
         );
      } else if (var3.isEmpty()) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Panic pay amount is ")
               .bssjifcbliuubueddkh("not set")
         );
      } else {
         class_634 var4 = var1.method_1562();
         if (var4 != null) {
            String var5 = String.format("/pay %s %s", var2, var3);
            if (var1.field_1705 != null) {
               var1.field_1705.method_1743().method_1803(var5);
            }

            bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this, var4, var5.substring(1));
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Panic pay ")
                  .bvgzgwrclrwtmyyzdmz("sent")
                  .bgwhwihbukxgcmfkmlw(": ")
                  .bgwhwihbukxgcmfkmlw((Object)var3)
                  .bgwhwihbukxgcmfkmlw(" to ")
                  .brtrqdjaojhkiehriqq(var2)
            );
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_310 var1, Set<String> var2) {
      bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var3 = bmbgtfexqjmlowzobzx.bxmggqplyvxurqxhhye();
      if (var3 != null) {
         String var4 = this.btabucjvfbrdmardktw.bftnhtyrririhlmzfns().trim();
         if (var4.isEmpty()) {
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Webhook URL is ")
                  .bssjifcbliuubueddkh("not set")
            );
         } else if (!bclvscjiupdqljjgubw(var4)) {
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Webhook URL is ")
                  .bqvfnbleutdmpguxhqn("invalid")
            );
         } else {
            class_642 var5 = var1.method_1558();
            String var6 = var5 != null && var5.field_3752 != null ? var5.field_3752 : "Unknown Server";
            String var7 = this.bijafzwxedklroiiikv.bftnhtyrririhlmzfns().trim();
            String var8 = this.bkrwmxkezndscuxkzui.bmwcsftxhkayxvxszyk() && !var7.isEmpty() ? "<@" + var7 + ">" : "";
            String var9 = this.bgqhyogtvrvtytzjgoc.bftnhtyrririhlmzfns().trim();
            String var10 = this.bzjilivfzdlsvvufuma.bftnhtyrririhlmzfns().trim();
            long var11 = System.currentTimeMillis() / 1000L;
            StringBuilder var13 = new StringBuilder("Player(s) detected on server!\n\n")
               .append("**Players:** ")
               .append(bziigdqomabhegwdmdh(String.join(", ", var2)))
               .append('\n')
               .append("**Server:** ")
               .append(bziigdqomabhegwdmdh(var6))
               .append('\n')
               .append("**Time:** <t:")
               .append(var11)
               .append(":R>");
            if (this.btbnjswoadviabqrqup.bmwcsftxhkayxvxszyk() && !var9.isEmpty() && !var10.isEmpty()) {
               var13.append("\n**Panic Pay:** Activated - Target: ").append(bziigdqomabhegwdmdh(var9)).append(", Amount: ").append(bziigdqomabhegwdmdh(var10));
            }

            com.bulletclient.client.compat.anubis.webhook.bfxqezogxjgsojjjzvw var14 = new com.bulletclient.client.compat.anubis.webhook.bfxqezogxjgsojjjzvw()
               .bwtmjyoodldjlwlvais(var8)
               .bkctflqpmnptkckehdv(
                  new com.bulletclient.client.compat.anubis.webhook.benumylyzzmtucdkghr(
                     "\ud83d\udea8 Player Detection Alert", var13.toString(), 15158332, null, null, "Sent by Anubis", null
                  )
               );
            com.bulletclient.client.compat.anubis.webhook.bkctflqpmnptkckehdv var15 = new com.bulletclient.client.compat.anubis.webhook.bkctflqpmnptkckehdv(
               var4
            );
            bwcbhvompoziporchtu.execute(
               () -> {
                  if (var3.bvsrsbxwseagvdixsoh()) {
                     boolean var4x;
                     try {
                        var4x = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv.bmsrminxdzdkhbnbrev.bkctflqpmnptkckehdv(var15, var14, var3);
                     } catch (RuntimeException | LinkageError var6x) {
                        boywyniczxrvimydlrx.warn("[Anubis] Player Detection webhook failed ({})", var6x.getClass().getSimpleName());
                        var4x = false;
                     }

                     if (var3.bvsrsbxwseagvdixsoh()) {
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                           this,
                           var4x
                              ? com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                                 .bgwhwihbukxgcmfkmlw("Webhook notification ")
                                 .bvgzgwrclrwtmyyzdmz("sent")
                              : com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                                 .bgwhwihbukxgcmfkmlw("Webhook notification ")
                                 .bqvfnbleutdmpguxhqn("failed")
                                 .bgwhwihbukxgcmfkmlw(" (see the log for details)")
                        );
                     }
                  }
               }
            );
         }
      }
   }

   private static boolean bclvscjiupdqljjgubw(String var0) {
      try {
         URI var1 = new URI(var0);
         String var2 = var1.getScheme();
         return var1.getHost() != null && ("https".equalsIgnoreCase(var2) || "http".equalsIgnoreCase(var2));
      } catch (URISyntaxException var3) {
         return false;
      }
   }

   private static String bziigdqomabhegwdmdh(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length() + 8);

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == '\\' || var3 == '*' || var3 == '_' || var3 == '~' || var3 == '`' || var3 == '|') {
            var1.append('\\');
         }

         var1.append(var3);
      }

      return var1.toString();
   }

   private void benumylyzzmtucdkghr(class_310 var1, Set<String> var2) {
      class_634 var3 = var1.method_1562();
      if (var3 != null) {
         this.bwuxbapmfhfsjoesmpq = var3.method_48296();
         this.btrjdqrwtbtofpwfgnx = var1.field_1724;
         this.bevijdqfjwsnmdrwwna = var1.field_1687;
         this.bvggsbqybiueyotkuce = var3;
         this.bxvtbolkofdjbsbsozb = Set.copyOf(var2);
         this.brtzbjzpvxzwhddshod = System.currentTimeMillis() + 500L;
      }
   }

   private void bobwzwehhhdsnmvhjhg(class_310 var1) {
      class_2535 var2 = this.bwuxbapmfhfsjoesmpq;
      if (var2 != null) {
         class_634 var3 = var1.method_1562();
         if (!this.blnkycjhotsdbmeggss()
            || var1.field_1724 != this.btrjdqrwtbtofpwfgnx
            || var1.field_1687 != this.bevijdqfjwsnmdrwwna
            || var3 != this.bvggsbqybiueyotkuce
            || var3 == null
            || var3.method_48296() != var2
            || !var2.method_10758()) {
            this.bvkoqxjmaylrctwytgg();
         } else if (System.currentTimeMillis() >= this.brtzbjzpvxzwhddshod) {
            Set var4 = this.bxvtbolkofdjbsbsozb;
            if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
               this, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.DISCONNECT, () -> {
                  bgwhwihbukxgcmfkmlw.bxmfywrhvajwuvhcljx();
                  var2.method_10747(class_2561.method_43470("Player(s) detected: " + String.join(", ", var4)));
               }
            )) {
               this.bvkoqxjmaylrctwytgg();
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  this,
                  bkctflqpmnptkckehdv(
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                           .bqvfnbleutdmpguxhqn("Disconnected")
                           .bgwhwihbukxgcmfkmlw(" from the server (")
                           .bgwhwihbukxgcmfkmlw(var4.size() == 1 ? "player" : "players")
                           .bgwhwihbukxgcmfkmlw(" detected: "),
                        var4
                     )
                     .bgwhwihbukxgcmfkmlw(")")
               );
            }
         }
      }
   }

   private void bvkoqxjmaylrctwytgg() {
      this.bwuxbapmfhfsjoesmpq = null;
      this.btrjdqrwtbtofpwfgnx = this.bevijdqfjwsnmdrwwna = this.bvggsbqybiueyotkuce = null;
      this.bxvtbolkofdjbsbsozb = Set.of();
      this.brtzbjzpvxzwhddshod = 0L;
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      static final com.bulletclient.client.compat.anubis.webhook.bvvjsfohvxmiundfxqx bmsrminxdzdkhbnbrev = new com.bulletclient.client.compat.anubis.webhook.bvvjsfohvxmiundfxqx();
   }
}
