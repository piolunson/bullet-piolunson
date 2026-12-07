package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.BlockItemPlacementAccessor;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bfagnvyzusedcvvwpho;
import com.bulletclient.client.util.bixuykhuwvjsdcaxaeb;
import com.bulletclient.client.util.bjjgvjuycdfylyejgkz;
import com.bulletclient.client.util.bkmmzepuxmyrrxkhvvj;
import com.bulletclient.client.util.bmthgmwfgwnulgfkqus;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1701;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2885;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bupjcdexpmkvgzzrtxp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements bwyxqucrouvbvtureoc {
   private static volatile bupjcdexpmkvgzzrtxp bkirhobnllvmhzdjejn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsvyacvxyckcihquccn = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Threat Range", 10.0, 3.0, 16.0, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw beybycpfvondznhayja = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Own Carts", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjcbpyfwlykhumdxbqq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Stationary Carts", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzqzuliprrpmgezajzh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Moving Carts", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbyiqwbfdpqqhocmfbq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Moving Speed", 0.25, 0.05, 2.0, false), this.bzqzuliprrpmgezajzh::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxwtabnilkrvlnaayia = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Conservative Blast", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boqrucioiddyuiqfozi = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Lethal", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bngbbpcwkggdtzjisaf = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Damage", 4.0, 0.0, 30.0, false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcjwfvcbcrxzwmrdyad = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Saved", 2.0, 0.5, 20.0, false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqkejvyjmkxyzszfwlm = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Cover Block", "Obsidian", "Obsidian", "Blast resistant")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bflmciidpbtwjfytipp = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Rotation", "Visible", "Visible", "Crosshair only")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bedegqalroapnrsqidd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Turn Speed", 35.0, 5.0, 90.0, false),
      () -> this.bflmciidpbtwjfytipp.bzasaihdbjxonxhsoky("Visible")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdjzmtqqjbglxrsosct = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Retry Ticks", 8.0, 4.0, 20.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcvkckrnswiovvfptmk = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Attempts Per Cart", 2.0, 1.0, 3.0, true)
   );
   private final bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx bquzjyagslmdolarjxn = new bmthgmwfgwnulgfkqus.bvvjsfohvxmiundfxqx();
   private final bixuykhuwvjsdcaxaeb bdmjvdejhdymmjqagsb = new bixuykhuwvjsdcaxaeb();
   private final ThreadLocal<bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr> bgrqgbkhmrpwblhebmo = new ThreadLocal();
   private final HashMap<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx, bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv> bqzfakbbmxmobqdhbtk = new HashMap();
   private bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw bfmsfqjaabqndfovgzl;
   private long bhchzcpptyvoksmewkr;
   private long bgdpelifmklerlxwklf;
   private int bsutzrurtcocubptkxt = Integer.MIN_VALUE;
   private int bbfqhbjjqbvdzkrkzwb;
   private int bxbbegmzldthrvgdavm;
   private bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw bafaubpzhyzjuwaywsp;
   private bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv bspepnotpvvtfiipdow;
   private int bnrobkroshavjyhqvwj;
   private String bhoqwapqimbfmsydqhi = "Ready";
   private boolean bhsmyntrxhftjyyqpiq;

   public bupjcdexpmkvgzzrtxp() {
      super(
         "CartProtection",
         "Place blast-resistant cover against nearby foreign TNT carts",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CART,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      bkirhobnllvmhzdjejn = this;
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bhoqwapqimbfmsydqhi;
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 28;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.blnkycjhotsdbmeggss()
         && this.bafaubpzhyzjuwaywsp != null
         && !this.bhsmyntrxhftjyyqpiq
         && this.bflmciidpbtwjfytipp.bzasaihdbjxonxhsoky("Visible")
         && this.bmwywisrjgaatiwhcka()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bsutzrurtcocubptkxt = Integer.MIN_VALUE;
      this.bnmypvphzaofmqsedww();
      this.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl);
      this.bgrqgbkhmrpwblhebmo.remove();
      this.bhoqwapqimbfmsydqhi = "Ready";
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bafaubpzhyzjuwaywsp = null;
      this.bltjjrnevtkrjwakqho();
      this.bgrqgbkhmrpwblhebmo.remove();
      this.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(null);
      this.bflqochndygnkrpulco();
      this.bhoqwapqimbfmsydqhi = this.bquzjyagslmdolarjxn.owned() ? "Waiting to return cover slot" : "Off";
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      bncgnuaxbnazyyfttez();
   }

   public static void bncgnuaxbnazyyfttez() {
      bupjcdexpmkvgzzrtxp var0 = bkirhobnllvmhzdjejn;
      if (var0 != null) {
         var0.tick();
      }
   }

   private void tick() {
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bnmypvphzaofmqsedww();
         if (this.bmwywisrjgaatiwhcka()) {
            int var1 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            if (this.bsutzrurtcocubptkxt != var1) {
               this.bsutzrurtcocubptkxt = var1;
               if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
                  this.bujycfiliikfbeelnde();
               } else {
                  com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var2 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
                  this.bhsmyntrxhftjyyqpiq = briqjsvflebwnawlima.bgemblwshnypeptdttb() || var2 != null && var2.bxvrbfbzqidksgmjvzy();
                  if (this.bhsmyntrxhftjyyqpiq) {
                     this.bafaubpzhyzjuwaywsp = null;
                     this.bhoqwapqimbfmsydqhi = "Emergency owner";
                  } else {
                     if (this.bspepnotpvvtfiipdow != null) {
                        this.bafaubpzhyzjuwaywsp = null;
                        if (bfagnvyzusedcvvwpho.brtrqdjaojhkiehriqq(this.bspepnotpvvtfiipdow) || var1 - this.bnrobkroshavjyhqvwj >= 10) {
                           this.bltjjrnevtkrjwakqho();
                        }
                     }

                     this.bflqochndygnkrpulco();
                     if (this.blnkycjhotsdbmeggss()) {
                        List var3 = this.carts();
                        Set var4 = this.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl, bobwzwehhhdsnmvhjhg(var3), var1, System.nanoTime());
                        if (this.beybycpfvondznhayja.bmwcsftxhkayxvxszyk()) {
                           var4 = this.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl, var4);
                        }

                        if (!this.bquzjyagslmdolarjxn.owned() && this.bspepnotpvvtfiipdow == null) {
                           String var5 = this.bdbypwtjgwzfcsdlfqe();
                           if (var5 != null) {
                              this.bafaubpzhyzjuwaywsp = null;
                              this.bhoqwapqimbfmsydqhi = var5;
                           } else {
                              this.bqzfakbbmxmobqdhbtk.keySet().removeIf(var1x -> var3.stream().noneMatch(var1xx -> var1x.equals(bkctflqpmnptkckehdv(var1xx))));
                              if (this.bafaubpzhyzjuwaywsp != null && var1 - this.bxbbegmzldthrvgdavm > 12) {
                                 this.bafaubpzhyzjuwaywsp = null;
                              }

                              if (this.bafaubpzhyzjuwaywsp == null) {
                                 if (var1 < this.bbfqhbjjqbvdzkrkzwb) {
                                    return;
                                 }

                                 this.bbfqhbjjqbvdzkrkzwb = var1 + 2;
                                 this.bafaubpzhyzjuwaywsp = this.bkctflqpmnptkckehdv(var3, var4);
                                 this.bxbbegmzldthrvgdavm = var1;
                              }

                              if (this.bafaubpzhyzjuwaywsp == null) {
                                 this.bhoqwapqimbfmsydqhi = "No useful reachable cover";
                              } else {
                                 class_1701 var6 = (class_1701)var3.stream()
                                    .filter(var1x -> this.bafaubpzhyzjuwaywsp.cart.equals(bkctflqpmnptkckehdv(var1x)))
                                    .findFirst()
                                    .orElse(null);
                                 if (var6 != null && this.bkctflqpmnptkckehdv(var6, var4) && this.bkctflqpmnptkckehdv(this.bafaubpzhyzjuwaywsp)) {
                                    if (this.bflmciidpbtwjfytipp.bzasaihdbjxonxhsoky("Visible")) {
                                       if (!bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this) || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null) {
                                          this.bhoqwapqimbfmsydqhi = "Rotation owner";
                                          return;
                                       }

                                       class_243 var7 = this.bafaubpzhyzjuwaywsp
                                          .hit
                                          .method_17784()
                                          .method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_33571());
                                       float var8 = (float)Math.toDegrees(Math.atan2(var7.field_1350, var7.field_1352)) - 90.0F;
                                       float var9 = (float)(-Math.toDegrees(Math.atan2(var7.field_1351, Math.hypot(var7.field_1352, var7.field_1350))));
                                       this.bxlmatrogqhhngijwkl
                                          .field_1724
                                          .method_36456(
                                             bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(
                                                this.bxlmatrogqhhngijwkl.field_1724.method_36454()
                                                   + class_3532.method_15363(
                                                      class_3532.method_15393(var8 - this.bxlmatrogqhhngijwkl.field_1724.method_36454()),
                                                      -((float)this.bedegqalroapnrsqidd.bhjfvyxsgudcgswdbor()),
                                                      (float)this.bedegqalroapnrsqidd.bhjfvyxsgudcgswdbor()
                                                   )
                                             )
                                          );
                                       this.bxlmatrogqhhngijwkl
                                          .field_1724
                                          .method_36457(
                                             bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(
                                                this.bxlmatrogqhhngijwkl.field_1724.method_36455()
                                                   + class_3532.method_15363(
                                                      var9 - this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
                                                      -((float)this.bedegqalroapnrsqidd.bhjfvyxsgudcgswdbor()),
                                                      (float)this.bedegqalroapnrsqidd.bhjfvyxsgudcgswdbor()
                                                   )
                                             )
                                          );
                                    }

                                    if (this.bvgzgwrclrwtmyyzdmz(this.bafaubpzhyzjuwaywsp.hit)
                                       && bdouxrpiozhfqfxdiem.bhvdvppnlbjgaonttre(
                                          this.bxlmatrogqhhngijwkl.field_1724.method_36454(), this.bxlmatrogqhhngijwkl.field_1724.method_36455()
                                       )) {
                                       double var13 = bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr(
                                          var6.method_18798().method_37267(), this.bxwtabnilkrvlnaayia.bmwcsftxhkayxvxszyk()
                                       );
                                       double var14 = bkmmzepuxmyrrxkhvvj.benumylyzzmtucdkghr(
                                          this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var6.method_73189(), var13
                                       );
                                       double var11 = this.bkctflqpmnptkckehdv(
                                          var6.method_73189(),
                                          var13,
                                          new bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(
                                             this.bafaubpzhyzjuwaywsp.target.method_10263(),
                                             this.bafaubpzhyzjuwaywsp.target.method_10264(),
                                             this.bafaubpzhyzjuwaywsp.target.method_10260()
                                          )
                                       );
                                       if (!bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(
                                          var14,
                                          var11,
                                          this.bxlmatrogqhhngijwkl.field_1724.method_6032() + this.bxlmatrogqhhngijwkl.field_1724.method_6067(),
                                          this.bngbbpcwkggdtzjisaf.bhjfvyxsgudcgswdbor(),
                                          this.bcjwfvcbcrxzwmrdyad.bhjfvyxsgudcgswdbor(),
                                          this.boqrucioiddyuiqfozi.bmwcsftxhkayxvxszyk(),
                                          false
                                       )) {
                                          this.bafaubpzhyzjuwaywsp = null;
                                       } else {
                                          this.bfxqezogxjgsojjjzvw(this.bafaubpzhyzjuwaywsp);
                                       }
                                    } else {
                                       this.bhoqwapqimbfmsydqhi = "Waiting for native cover aim";
                                    }
                                 } else {
                                    this.bafaubpzhyzjuwaywsp = null;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void bnmypvphzaofmqsedww() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      if (this.bfmsfqjaabqndfovgzl == null
         || this.bfmsfqjaabqndfovgzl.player() != this.bxlmatrogqhhngijwkl.field_1724
         || this.bfmsfqjaabqndfovgzl.world() != this.bxlmatrogqhhngijwkl.field_1687
         || this.bfmsfqjaabqndfovgzl.connection() != var1) {
         this.bujycfiliikfbeelnde();
         if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && var1 != null) {
            this.bfmsfqjaabqndfovgzl = new bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1, ++this.bhchzcpptyvoksmewkr
            );
            this.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl);
         }
      }
   }

   private boolean bmwywisrjgaatiwhcka() {
      return this.bfmsfqjaabqndfovgzl != null
         && this.bfmsfqjaabqndfovgzl.player() == this.bxlmatrogqhhngijwkl.field_1724
         && this.bfmsfqjaabqndfovgzl.world() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bfmsfqjaabqndfovgzl.connection() == this.bxlmatrogqhhngijwkl.method_1562().method_48296()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805();
   }

   private void bujycfiliikfbeelnde() {
      this.bltjjrnevtkrjwakqho();
      this.bquzjyagslmdolarjxn.bupjcdexpmkvgzzrtxp();
      this.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(null);
      this.bgrqgbkhmrpwblhebmo.remove();
      this.bqzfakbbmxmobqdhbtk.clear();
      this.bfmsfqjaabqndfovgzl = null;
      this.bafaubpzhyzjuwaywsp = null;
      this.bhsmyntrxhftjyyqpiq = false;
      this.bsutzrurtcocubptkxt = Integer.MIN_VALUE;
      this.bbfqhbjjqbvdzkrkzwb = 0;
   }

   private String bdbypwtjgwzfcsdlfqe() {
      if (!this.bxlmatrogqhhngijwkl.method_1569() || this.bxlmatrogqhhngijwkl.method_1493()) {
         return "Window focus or pause changed";
      } else if (this.bmwywisrjgaatiwhcka()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()) {
         String var1 = brrfswgehnjyvsidgjf.bylqppvrivjcegolaag(this);
         if (var1 != null) {
            return var1;
         } else if (this.bxlmatrogqhhngijwkl.field_1724.method_6115()
            || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
            || this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()) {
            return "Held native action";
         } else {
            return !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
                  && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                     this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
                  )
                  && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()
               ? null
               : "Native action boundary";
         }
      } else {
         return "Native player inventory required";
      }
   }

   private void bflqochndygnkrpulco() {
      if (this.bquzjyagslmdolarjxn.owned()) {
         if (!this.bmwywisrjgaatiwhcka()) {
            this.bquzjyagslmdolarjxn.bupjcdexpmkvgzzrtxp();
         } else {
            int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
            boolean var2 = this.bxlmatrogqhhngijwkl.field_1755 == null
               && !this.bhsmyntrxhftjyyqpiq
               && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
               && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
               && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec()
               && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
               && !briqjsvflebwnawlima.active()
               && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
               )
               && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bfmsfqjaabqndfovgzl.connection()
               );
            int var3 = this.bquzjyagslmdolarjxn.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl, var1, this.bgdpelifmklerlxwklf, var2);
            if (var3 >= 0) {
               this.bcelhfldkdfsqcoxrsm(var3);
            }
         }
      }
   }

   private void bcelhfldkdfsqcoxrsm(int var1) {
      try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var2 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("CartProtection")) {
         byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1, "CartProtection");
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var1);
      }
   }

   private List<class_1701> carts() {
      return !this.bmwywisrjgaatiwhcka()
         ? List.of()
         : this.bxlmatrogqhhngijwkl
            .field_1687
            .method_18467(class_1701.class, this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_1014(this.bsvyacvxyckcihquccn.bhjfvyxsgudcgswdbor()));
   }

   private static bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_1701 var0) {
      return new bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx(var0.method_5628(), var0.method_5667());
   }

   private static List<bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr> bobwzwehhhdsnmvhjhg(List<class_1701> var0) {
      return var0.stream()
         .map(
            var0x -> new bixuykhuwvjsdcaxaeb.benumylyzzmtucdkghr(bkctflqpmnptkckehdv(var0x), var0x.method_23317(), var0x.method_23318(), var0x.method_23321())
         )
         .toList();
   }

   private boolean bkctflqpmnptkckehdv(class_1701 var1, Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> var2) {
      double var3 = var1.method_18798().method_37267();
      return var1.method_5858(this.bxlmatrogqhhngijwkl.field_1724)
            <= this.bsvyacvxyckcihquccn.bhjfvyxsgudcgswdbor() * this.bsvyacvxyckcihquccn.bhjfvyxsgudcgswdbor()
         && bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(
            var1.method_5805(),
            var1.method_31481(),
            var2.contains(bkctflqpmnptkckehdv(var1)),
            this.beybycpfvondznhayja.bmwcsftxhkayxvxszyk(),
            var1.method_7578() || this.bjcbpyfwlykhumdxbqq.bmwcsftxhkayxvxszyk() && var3 <= 0.02,
            var1.method_5809(),
            var3,
            this.bzqzuliprrpmgezajzh.bmwcsftxhkayxvxszyk(),
            this.bbyiqwbfdpqqhocmfbq.bhjfvyxsgudcgswdbor()
         );
   }

   private bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(List<class_1701> var1, Set<bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx> var2) {
      if (var1.size() > 64) {
         return null;
      } else {
         bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var3 = null;
         boolean var4 = false;
         int var5 = 16;
         Comparator var6 = Comparator.comparing(var0 -> !benumylyzzmtucdkghr(var0))
            .thenComparingDouble(var1x -> var1x.method_5858(this.bxlmatrogqhhngijwkl.field_1724));

         for (class_1701 var8 : var1.stream().filter(var2x -> this.bkctflqpmnptkckehdv(var2x, var2)).sorted(var6).limit(6L).toList()) {
            boolean var9 = benumylyzzmtucdkghr(var8);
            if (var4 && !var9) {
               break;
            }

            bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var10 = (bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv)this.bqzfakbbmxmobqdhbtk.get(bkctflqpmnptkckehdv(var8));
            if (var10 == null
               || var10.count < (int)this.bcvkckrnswiovvfptmk.bhjfvyxsgudcgswdbor()
                  && !(this.bxlmatrogqhhngijwkl.field_1724.field_6012 - var10.tick < this.bdjzmtqqjbglxrsosct.bhjfvyxsgudcgswdbor())) {
               double var11 = bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr(var8.method_18798().method_37267(), this.bxwtabnilkrvlnaayia.bmwcsftxhkayxvxszyk());
               double var13 = bkmmzepuxmyrrxkhvvj.benumylyzzmtucdkghr(
                  this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var8.method_73189(), var11
               );
               if (Double.isFinite(var13) && !(var13 < this.bngbbpcwkggdtzjisaf.bhjfvyxsgudcgswdbor())) {
                  int var15 = 0;

                  for (bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv var17 : bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(
                     bhxqotgssmnhsolyerz(this.bxlmatrogqhhngijwkl.field_1724.method_73189()), bhxqotgssmnhsolyerz(var8.method_73189())
                  )) {
                     if (++var15 > 12) {
                        break;
                     }

                     class_2338 var18 = new class_2338(var17.x(), var17.y(), var17.z());
                     bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var19 = this.bkctflqpmnptkckehdv(var8, var18, var13);
                     if (var19 != null) {
                        if (--var5 < 0) {
                           return var3;
                        }

                        double var20 = this.bkctflqpmnptkckehdv(var8.method_73189(), var11, var17);
                        if (bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(
                           var13,
                           var20,
                           this.bxlmatrogqhhngijwkl.field_1724.method_6032() + this.bxlmatrogqhhngijwkl.field_1724.method_6067(),
                           this.bngbbpcwkggdtzjisaf.bhjfvyxsgudcgswdbor(),
                           this.bcjwfvcbcrxzwmrdyad.bhjfvyxsgudcgswdbor(),
                           this.boqrucioiddyuiqfozi.bmwcsftxhkayxvxszyk(),
                           false
                        )) {
                           var19 = new bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw(var19.cart, var18, var19.hit, var19.slot, var13, var13 - var20);
                           if (var3 == null || var19.saved > var3.saved) {
                              var3 = var19;
                              var4 = var9;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   private static boolean benumylyzzmtucdkghr(class_1701 var0) {
      return var0.method_7578() || var0.method_5809();
   }

   private bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(class_1701 var1, class_2338 var2, double var3) {
      if (this.bxlmatrogqhhngijwkl.field_1687.method_22340(var2)
         && !this.bxlmatrogqhhngijwkl.field_1687.method_31606(var2)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8621().method_11952(var2)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8320(var2).method_45474()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8316(var2).method_15769()) {
         double var5 = this.bxlmatrogqhhngijwkl.field_1724.method_55754();
         if (Double.isFinite(var5) && !(var5 <= 0.0) && !(var5 > 32.0)) {
            for (class_2350 var10 : class_2350.values()) {
               class_2338 var11 = var2.method_10093(var10.method_10153());
               if (this.bxlmatrogqhhngijwkl.field_1687.method_22340(var11)) {
                  class_2680 var12 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var11);
                  if (var12.method_26234(this.bxlmatrogqhhngijwkl.field_1687, var11) && bxncoqjatpdqxpxgouc(var12)) {
                     class_243 var13 = class_243.method_24953(var11)
                        .method_1031(var10.method_10148() * 0.5, var10.method_10164() * 0.5, var10.method_10165() * 0.5);
                     if (!(this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1025(var13) > var5 * var5)) {
                        class_3965 var14 = new class_3965(var13, var10, var11, false);
                        if (this.bqvfnbleutdmpguxhqn(var14)) {
                           for (int var15 = 0; var15 < 9; var15++) {
                              class_1799 var16 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var15);
                              if (var16.method_7909() instanceof class_1747 var17
                                 && !var16.method_7960()
                                 && (
                                    !this.bqkejvyjmkxyzszfwlm.bzasaihdbjxonxhsoky("Obsidian")
                                       || var16.method_31574(class_1802.field_8281)
                                       || var16.method_31574(class_1802.field_22421)
                                 )
                                 && !(var17.method_7711().method_9520() < 600.0F)) {
                                 class_1750 var20 = var17.method_16356(new class_1750(this.bxlmatrogqhhngijwkl.field_1724, class_1268.field_5808, var16, var14));
                                 if (var20 != null && var20.method_8037().equals(var2) && var20.method_7716()) {
                                    class_2680 var19 = ((BlockItemPlacementAccessor)var17).bullet$nativePlacementState(var20);
                                    if (var19 != null
                                       && var19.method_26227().method_15769()
                                       && var19.method_26234(this.bxlmatrogqhhngijwkl.field_1687, var2)
                                       && var19.method_26184(this.bxlmatrogqhhngijwkl.field_1687, var2)
                                       && this.bxlmatrogqhhngijwkl.field_1687.method_8628(var19, var2, class_3726.method_16194())) {
                                       return new bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw(bkctflqpmnptkckehdv(var1), var2, var14, var15, var3, 0.0);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean bxncoqjatpdqxpxgouc(class_2680 var0) {
      return var0.method_26204().getClass() == class_2248.class
         || var0.method_27852(class_2246.field_10219)
         || var0.method_27852(class_2246.field_10102)
         || var0.method_27852(class_2246.field_10534)
         || var0.method_27852(class_2246.field_10255);
   }

   private boolean bqvfnbleutdmpguxhqn(class_3965 var1) {
      class_3965 var2 = this.bxlmatrogqhhngijwkl
         .field_1687
         .method_17742(
            new class_3959(
               this.bxlmatrogqhhngijwkl.field_1724.method_33571(),
               var1.method_17784()
                  .method_1031(
                     var1.method_17780().method_10148() * -0.001, var1.method_17780().method_10164() * -0.001, var1.method_17780().method_10165() * -0.001
                  ),
               class_3960.field_17558,
               class_242.field_1348,
               this.bxlmatrogqhhngijwkl.field_1724
            )
         );
      return var2.method_17783() == class_240.field_1332 && var2.method_17777().equals(var1.method_17777()) && var2.method_17780() == var1.method_17780();
   }

   private boolean bvgzgwrclrwtmyyzdmz(class_3965 var1) {
      double var2 = this.bxlmatrogqhhngijwkl.field_1724.method_55754();
      class_3965 var4 = this.bxlmatrogqhhngijwkl
         .field_1687
         .method_17742(
            new class_3959(
               this.bxlmatrogqhhngijwkl.field_1724.method_33571(),
               this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1019(this.bxlmatrogqhhngijwkl.field_1724.method_5720().method_1021(var2)),
               class_3960.field_17559,
               class_242.field_1348,
               this.bxlmatrogqhhngijwkl.field_1724
            )
         );
      return var4.method_17783() == class_240.field_1332 && var4.method_17777().equals(var1.method_17777()) && var4.method_17780() == var1.method_17780();
   }

   private boolean bkctflqpmnptkckehdv(bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var1) {
      if (this.bdbypwtjgwzfcsdlfqe() == null && var1.slot >= 0 && var1.slot <= 8) {
         bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var2 = this.benumylyzzmtucdkghr(var1);
         return var2 != null
            && var2.slot == var1.slot
            && var2.hit.method_17777().equals(var1.hit.method_17777())
            && var2.hit.method_17780() == var1.hit.method_17780();
      } else {
         return false;
      }
   }

   private bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var1) {
      class_1701 var2 = (class_1701)this.carts().stream().filter(var1x -> var1.cart.equals(bkctflqpmnptkckehdv(var1x))).findFirst().orElse(null);
      return var2 == null ? null : this.bkctflqpmnptkckehdv(var2, var1.target, var1.damage);
   }

   private void bfxqezogxjgsojjjzvw(bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var1) {
      if (this.bkctflqpmnptkckehdv(var1)
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bfmsfqjaabqndfovgzl.connection()
         )) {
         int var2 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
         this.bquzjyagslmdolarjxn.bkctflqpmnptkckehdv(this.bfmsfqjaabqndfovgzl, var2, var1.slot, this.bgdpelifmklerlxwklf);
         this.bcelhfldkdfsqcoxrsm(var1.slot);
         this.bspepnotpvvtfiipdow = bfagnvyzusedcvvwpho.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bfmsfqjaabqndfovgzl.connection(),
            var1.hit.method_17777().method_10063(),
            var1.hit.method_17780().method_10146()
         );

         try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var3 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("CartProtection")) {
            bjjgvjuycdfylyejgkz.bjbuqboszjjecjhwvtr(var1.hit);
         } finally {
            bfagnvyzusedcvvwpho.bsxubcxqdnuuobulofm(this.bspepnotpvvtfiipdow);
         }

         boolean var13 = bfagnvyzusedcvvwpho.bgwhwihbukxgcmfkmlw(this.bspepnotpvvtfiipdow);
         bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv var4 = (bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv)this.bqzfakbbmxmobqdhbtk.get(var1.cart);
         this.bqzfakbbmxmobqdhbtk
            .put(var1.cart, new bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(var4 == null ? 1 : var4.count + 1, this.bxlmatrogqhhngijwkl.field_1724.field_6012));
         this.bnrobkroshavjyhqvwj = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         this.bafaubpzhyzjuwaywsp = null;
         this.bhoqwapqimbfmsydqhi = var13 ? "Cover requested; waiting for native receipt" : "Native cover request not admitted";
         if (!var13) {
            this.bltjjrnevtkrjwakqho();
         }
      } else {
         this.bafaubpzhyzjuwaywsp = null;
      }
   }

   private double bkctflqpmnptkckehdv(class_243 var1, double var2, bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv var4) {
      class_238 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_5829();
      double var6 = 1.0 / ((var5.field_1320 - var5.field_1323) * 2.0 + 1.0);
      double var8 = 1.0 / ((var5.field_1325 - var5.field_1322) * 2.0 + 1.0);
      double var10 = 1.0 / ((var5.field_1324 - var5.field_1321) * 2.0 + 1.0);
      double var12 = (1.0 - Math.floor(1.0 / var6) * var6) / 2.0;
      double var14 = (1.0 - Math.floor(1.0 / var10) * var10) / 2.0;
      int var16 = 0;
      int var17 = 0;

      for (double var18 = 0.0; var18 <= 1.0; var18 += var6) {
         for (double var20 = 0.0; var20 <= 1.0; var20 += var8) {
            for (double var22 = 0.0; var22 <= 1.0; var22 += var10) {
               if (++var17 > 256) {
                  return Double.NaN;
               }

               class_243 var24 = new class_243(
                  class_3532.method_16436(var18, var5.field_1323, var5.field_1320) + var12,
                  class_3532.method_16436(var20, var5.field_1322, var5.field_1325),
                  class_3532.method_16436(var22, var5.field_1321, var5.field_1324) + var14
               );
               if (!bmthgmwfgwnulgfkqus.bkctflqpmnptkckehdv(var4, bhxqotgssmnhsolyerz(var24), bhxqotgssmnhsolyerz(var1))
                  && this.bxlmatrogqhhngijwkl
                        .field_1687
                        .method_17742(new class_3959(var24, var1, class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724))
                        .method_17783()
                     == class_240.field_1333) {
                  var16++;
               }
            }
         }
      }

      double var25 = bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, var1, (double)var16 / var17, var2 * 2.0);
      return bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.field_1724,
         bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var25)
      );
   }

   private static bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr bhxqotgssmnhsolyerz(class_243 var0) {
      return new bmthgmwfgwnulgfkqus.benumylyzzmtucdkghr(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private void bltjjrnevtkrjwakqho() {
      if (this.bspepnotpvvtfiipdow != null) {
         bfagnvyzusedcvvwpho.bqvfnbleutdmpguxhqn(this.bspepnotpvvtfiipdow);
      }

      this.bspepnotpvvtfiipdow = null;
   }

   public static boolean bbtvrttvahvdqcervva() {
      return bkirhobnllvmhzdjejn != null && bkirhobnllvmhzdjejn.bquzjyagslmdolarjxn.owned();
   }

   public static boolean bfnkwwwhfdcyoszhmlh() {
      String var0 = byulykeufmoxkldhaiw.owner();
      return bbtvrttvahvdqcervva()
         && !byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "CartProtection")
         && !byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "AutoMLG")
         && !byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "AutoTotem")
         && !byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "AutoDoubleHand");
   }

   public static void bpwkpivezyyzwpyoxfq() {
      if (bkirhobnllvmhzdjejn != null && bkirhobnllvmhzdjejn.bxlmatrogqhhngijwkl.method_18854()) {
         bkirhobnllvmhzdjejn.bafaubpzhyzjuwaywsp = null;
         bkirhobnllvmhzdjejn.bhsmyntrxhftjyyqpiq = true;
      }
   }

   public static int bztadlqujknlfqntywz(int var0) {
      bupjcdexpmkvgzzrtxp var1 = bkirhobnllvmhzdjejn;
      if (var1 != null && var1.bxlmatrogqhhngijwkl.method_18854()) {
         var1.bafaubpzhyzjuwaywsp = null;
         var1.bhsmyntrxhftjyyqpiq = true;
         if (!var1.bmwywisrjgaatiwhcka()) {
            var1.bquzjyagslmdolarjxn.bupjcdexpmkvgzzrtxp();
            return var0;
         } else {
            return var1.bquzjyagslmdolarjxn.benumylyzzmtucdkghr(var1.bfmsfqjaabqndfovgzl, var0, var1.bgdpelifmklerlxwklf);
         }
      } else {
         return var0;
      }
   }

   public static void brfbfuvabklfvlzwdct() {
      bupjcdexpmkvgzzrtxp var0 = bkirhobnllvmhzdjejn;
      if (var0 != null && var0.bxlmatrogqhhngijwkl.method_18854()) {
         var0.bafaubpzhyzjuwaywsp = null;
         var0.bflqochndygnkrpulco();
         if (!var0.bquzjyagslmdolarjxn.owned()) {
            var0.bgdpelifmklerlxwklf++;
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_1268 var0, class_3965 var1) {
      bupjcdexpmkvgzzrtxp var2 = bkirhobnllvmhzdjejn;
      if (var2 != null && var2.bxlmatrogqhhngijwkl.method_18854()) {
         var2.bgrqgbkhmrpwblhebmo.remove();
         var2.bdmjvdejhdymmjqagsb.byrwhmzbjomexggsddl();
         if (var2.blnkycjhotsdbmeggss() && var0 != null && var1 != null) {
            var2.bnmypvphzaofmqsedww();
            if (var2.bmwywisrjgaatiwhcka() && var2.bxlmatrogqhhngijwkl.field_1724.method_5998(var0).method_31574(class_1802.field_8069)) {
               bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr var3 = new bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr(
                  var2.bfmsfqjaabqndfovgzl, var1.method_17777().method_10063(), var0.ordinal()
               );
               var2.bgrqgbkhmrpwblhebmo.set(var3);
               List var4 = var2.bxlmatrogqhhngijwkl
                  .field_1687
                  .method_18467(
                     class_1701.class,
                     var2.bxlmatrogqhhngijwkl.field_1724.method_5829().method_1014(Math.max(8.0, var2.bsvyacvxyckcihquccn.bhjfvyxsgudcgswdbor()))
                  );
               if (var4.size() > 256) {
                  var2.bgrqgbkhmrpwblhebmo.remove();
               } else {
                  var2.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(var2.bfmsfqjaabqndfovgzl, var3.block, var3.hand, bobwzwehhhdsnmvhjhg(var4), System.nanoTime());
               }
            }
         }
      }
   }

   public static void bdrrsdojwrmuwdkbfyn() {
      bupjcdexpmkvgzzrtxp var0 = bkirhobnllvmhzdjejn;
      if (var0 != null && var0.bxlmatrogqhhngijwkl.method_18854()) {
         var0.bgrqgbkhmrpwblhebmo.remove();
         var0.bdmjvdejhdymmjqagsb.byrwhmzbjomexggsddl();
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_2596<?> var1) {
      bupjcdexpmkvgzzrtxp var2 = bkirhobnllvmhzdjejn;
      if (var2 != null && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bqsnigicpxetdqmcice() && var1 instanceof class_2885 var3) {
         bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr var4 = (bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr)var2.bgrqgbkhmrpwblhebmo.get();
         if (var4 != null
            && var4.scene.connection() == var0
            && var4.hand == var3.method_12546().ordinal()
            && var4.block == var3.method_12543().method_17777().method_10063()) {
            var2.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(var0, var4.block, var4.hand, var1, System.nanoTime());
            var2.bgrqgbkhmrpwblhebmo.remove();
         }
      }
   }

   public static void benumylyzzmtucdkghr(Object var0, class_2596<?> var1) {
      bupjcdexpmkvgzzrtxp var2 = bkirhobnllvmhzdjejn;
      if (var2 != null && var1 instanceof class_2885) {
         var2.bdmjvdejhdymmjqagsb.bkctflqpmnptkckehdv(var0, var1, System.nanoTime());
      }
   }

   private record benumylyzzmtucdkghr(bmthgmwfgwnulgfkqus.bfxqezogxjgsojjjzvw scene, long block, int hand) {
   }

   private record bfxqezogxjgsojjjzvw(bixuykhuwvjsdcaxaeb.bvvjsfohvxmiundfxqx cart, class_2338 target, class_3965 hit, int slot, double damage, double saved) {
   }

   private record bkctflqpmnptkckehdv(int count, int tick) {
   }
}
