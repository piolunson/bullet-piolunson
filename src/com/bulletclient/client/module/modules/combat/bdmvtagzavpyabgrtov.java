package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bgouqhcggbvykbsyhaa;
import com.bulletclient.client.util.brvxeocqafgvnnsoels;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.btbwiqazehzzdrdmufi;
import com.bulletclient.client.util.byeoiltwvdecfekynhv;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1684;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class bdmvtagzavpyabgrtov extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static bdmvtagzavpyabgrtov bkwzyauhyjlnkjzgwjs;
   private static bdmvtagzavpyabgrtov bxjytupgylealeqgnqx;
   private final boolean bxbvtarjoqdcijsyxkk;
   private class_746 blupaixbzhcdarmneeo;
   private class_638 bdzpdjhtgmsghiykedk;
   private int bhszpjvilutohpqakqq = -1;
   private int bdhpiovbtrtdejsnhfd = -1;
   private static final double blazwextmiltzvhnpts = 1.5;
   private static final double bgbmconqlmssyhsawun = 0.1;
   private static final double bdvfwatcwbfkpwhklsd = 0.03;
   private static final double bmdelwvhfqebqrygsvh = 0.99;
   private static final double bsnipdrmsysfmrzskwr = 1.15;
   private static final int bchxvvnhcwajrbeynlq = 100;
   private static final int bqupojcytqjabvpnlgv = 60;
   private static final int bllomvsdskxkthtqggc = 3;
   private static final int bbbwxepnowjhoisxhie = 1;
   private static final int bevboebzucfkrekjphb = 20;
   private static final int bnfeuuxrjdyzphrbqae = 6;
   private static final int bufmdubuqhcaqxphnik = 80;
   private static final float bqrtolguynwujufxuak = 3.5F;
   private static final float bsnqciqndgcdvuowpvz = 0.67F;
   private static final float brcgzyqhfxdbhqszjyv = 30.0F;
   private static final int bmzfdoliazvdrrgzgpt = 9;
   private static final int bemkckkulbugvjodetg = 3;
   private static final double bzvssbwjahiclsrzxal = 48.0;
   private static final int boewxedqlzixcdusyyf = 14;
   private static final int bjbknamfudovkaxdsbi = 48;
   private static final int bzumxvyhfknthypanmf = 3;
   private static final double buxyfycxppiodhswssr = 5.0;
   private static final int bcwlexkztmromajmlkc = 12;
   private static final int bqgurlqkznjluolajzy = 44;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmmeebuarsqfdvjgklv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Offhand First", true), () -> !this.berpmslbvvppwpulypr()
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brnneqbnmafggyreauh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Rotations", "Silent", "Silent", "Legit"), this::bqpiuenjgqvzczotldi
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bruvxhohlszpihxezct = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent FOV", 90.0, 1.0, 360.0, true), this::bnoljqgnunbybkqojcz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bboxtdnyzmdsrmaxoxk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Catch Delay (ms)", 0.0, 0.0, 500.0, true, 25.0), this::bqpiuenjgqvzczotldi
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bknmomwgunizwksewnp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Goal", "Distance", "Distance", "Height", "Above Player"), this::bqofixiqcupataciwtz
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bevvfjhkrxdvsmkbtwa = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Range", 8.0, 2.0, 40.0, false, 1.0),
      () -> this.bqofixiqcupataciwtz() && !this.bknmomwgunizwksewnp.bzasaihdbjxonxhsoky("Above Player")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bypeiqhqhovggbnbykx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Arm Ticks", 1.0, 1.0, 5.0, true), this::bqofixiqcupataciwtz
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bneexdrctytykkhpnef = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Smooth", true), this::bqofixiqcupataciwtz
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw borkkoaljszaheqpzuh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Restore", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bktnftzbgfbarvomowd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Restore Delay", 1.0, 1.0, 5.0, true),
      () -> !this.berpmslbvvppwpulypr() && this.borkkoaljszaheqpzuh.bmwcsftxhkayxvxszyk()
   );
   private final bshxgnxuijttnwgyqct bybpwosmqmwbuhwlnhk = new bshxgnxuijttnwgyqct();
   private class_746 bpuqyrfgnuklvlfbyeh;
   private class_638 bxanwbcouimjidkeoit;
   private String bepofslgqdfuulzddsl;
   private long bxnbtybjmtjnxazbsdo;
   private boolean bdhsktcanssjjnvixpo;
   private int bhqwiyhdfrfrukogdnd;
   private float buoqjmcyseuzwtzwivo;
   private float bjbqnwvtvzooxmqnjlu;
   private float bphininbczocidvalro;
   private float bqpjoingvudfcyuekal;
   private class_1657 bwevlxxgswdsnlkwckg;
   private bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx bkdfmnkzuiqmhvcczww;
   private boolean bjkpxovudkebgqmpegc;
   private boolean bkzekwvtcfqhkmouzkg;
   private boolean bflbdbqghxvzbqrzxii;
   private int bqonzdutbxjacowroxo = -1;
   private int bzwkmsbctmswmygrkat = Integer.MIN_VALUE;
   private int bwnzotlxpegscacpajl;
   private int brciwjpkokinnvlqgkr;
   private boolean bbwgriqjhlwnbkvtpmx;
   private boolean bjyyzigdjujxcsbfgzx;
   private float breusmtteqmjxzfnnqp;
   private float bdbcwkoyqwogptlxgna;
   private final Set<Integer> brgtaiuwczootugozmx = new HashSet();
   private int bbreonazfkpwrshgdqo = -1;
   private bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.START;
   private int btzyxowzpisfbfelrep;
   private int bsvxzknzgsjnmdivwmc;
   private int bevvifzksdojbjnjvcy = -1;
   private float bdrvaryqkxegyefwhqe;
   private float bhpynsgjszgeujyeqkm;
   private float beqzlgyblgzbscafqhg;
   private float bzgasdutvjbjbglzfiw;
   private boolean bscjxglzhldnogbwkci;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private float bjowlqkgxhwmrmwkkuv;
   private float bqicpcwmyxltdyluuvw;
   private int bzepnmzpvdscnzhvgpr = 1;
   private float bmdyrwaznqcyiansbpr;
   private float bkckyrzatfxkrukxooy;
   private boolean byjfqwmlpkfoknbusgx;
   private long bdmizwyjecsguokvlbl;
   private class_243 bawczokvunmkpeviihl;
   private class_243 bzjqlnaqecgmvmfogor;
   private String bnfiksxhvqhbkefhdec = "idle";

   public bdmvtagzavpyabgrtov() {
      super(
         "PearlCatch",
         "Catches your own pearl along your chosen aim",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxbvtarjoqdcijsyxkk = false;
      bkwzyauhyjlnkjzgwjs = this;
      this.buwpkpwkomhfqyhgzns();
      this.bxlrbwggitbjmynjyzm(-1);
   }

   bdmvtagzavpyabgrtov(String var1, String var2, com.bulletclient.client.module.bkctflqpmnptkckehdv var3) {
      super(var1, var2, var3, com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT);
      this.bxbvtarjoqdcijsyxkk = true;
      this.buwpkpwkomhfqyhgzns();
      this.bxlrbwggitbjmynjyzm(-1);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   public static bdmvtagzavpyabgrtov bwoysuxljpxjqwwflmq() {
      return bxjytupgylealeqgnqx != null ? bxjytupgylealeqgnqx : bkwzyauhyjlnkjzgwjs;
   }

   public static void bkqwcwztlxwclxcyymk() {
      bdmvtagzavpyabgrtov var0 = bxjytupgylealeqgnqx;
      if (var0 != null) {
         if (var0.bxinoqzkznlxrsfwpll() && !var0.sameContext()) {
            var0.bblkobqyldmotsdsxjm("context changed");
         } else {
            var0.bfoovilzhwwvxotdnmu();
         }
      }
   }

   public static void bcthoulukloxlldwtsr() {
      bdmvtagzavpyabgrtov var0 = bxjytupgylealeqgnqx;
      if (var0 != null) {
         if (var0.bxinoqzkznlxrsfwpll()) {
            var0.bblkobqyldmotsdsxjm("disconnected");
         }

         var0.baslxakgngwjlxerbkm();
      }
   }

   private void bfoovilzhwwvxotdnmu() {
      if (this.blupaixbzhcdarmneeo != null) {
         if (this.bxlmatrogqhhngijwkl.field_1724 != this.blupaixbzhcdarmneeo
            || this.bxlmatrogqhhngijwkl.field_1687 != this.bdzpdjhtgmsghiykedk
            || this.blupaixbzhcdarmneeo.method_31548().method_67532() != this.bhszpjvilutohpqakqq) {
            this.baslxakgngwjlxerbkm();
         } else if (this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && !this.blupaixbzhcdarmneeo.method_6115()
            && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
            && !this.btgnrlyyltpskunenjx()
            && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
            this.blupaixbzhcdarmneeo.method_31548().method_61496(this.bdhpiovbtrtdejsnhfd);
            this.baslxakgngwjlxerbkm();
         }
      }
   }

   private void baslxakgngwjlxerbkm() {
      this.blupaixbzhcdarmneeo = null;
      this.bdzpdjhtgmsghiykedk = null;
      this.bhszpjvilutohpqakqq = this.bdhpiovbtrtdejsnhfd = -1;
      if (bxjytupgylealeqgnqx == this && !this.bxinoqzkznlxrsfwpll()) {
         bxjytupgylealeqgnqx = null;
      }
   }

   public boolean bagwytfhleawkxnkliu() {
      return this.blnkycjhotsdbmeggss()
         && this.sameContext()
         && this.bqonzdutbxjacowroxo >= 0
         && this.bybpwosmqmwbuhwlnhk
            .btktsyzjpevueiiqpxe(this.bpuqyrfgnuklvlfbyeh, this.bxanwbcouimjidkeoit, this.bpuqyrfgnuklvlfbyeh.method_31548().method_67532());
   }

   public boolean bfatqxrsgwaxcpapxre() {
      return this.blnkycjhotsdbmeggss() && this.sameContext();
   }

   public void boqnikmeyawofemsnxu() {
      if (this.blnkycjhotsdbmeggss()) {
         this.bblkobqyldmotsdsxjm("inventory priority");
      } else {
         this.bxwjswrbhnfbwqgpoxt();
      }
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      if (bxjytupgylealeqgnqx != null) {
         this.bnfiksxhvqhbkefhdec = "another pearl action is active";
         this.baslxqtbkepyphpwjjd();
      } else {
         bxjytupgylealeqgnqx = this;
         this.bybpwosmqmwbuhwlnhk.bupjcdexpmkvgzzrtxp();
         this.bpuqyrfgnuklvlfbyeh = this.bxlmatrogqhhngijwkl.field_1724;
         this.bxanwbcouimjidkeoit = this.bxlmatrogqhhngijwkl.field_1687;
         this.bepofslgqdfuulzddsl = this.bzkxqvrlbuyglvxxsxy();
         this.bwevlxxgswdsnlkwckg = null;
         this.bkdfmnkzuiqmhvcczww = null;
         this.bjkpxovudkebgqmpegc = false;
         this.bkzekwvtcfqhkmouzkg = false;
         this.bflbdbqghxvzbqrzxii = false;
         this.bzjqlnaqecgmvmfogor = null;
         this.bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.START;
         this.btzyxowzpisfbfelrep = 0;
         this.bsvxzknzgsjnmdivwmc = 0;
         this.bzwkmsbctmswmygrkat = Integer.MIN_VALUE;
         this.bevvifzksdojbjnjvcy = -1;
         this.bqonzdutbxjacowroxo = -1;
         this.bscjxglzhldnogbwkci = false;
         this.bjyyzigdjujxcsbfgzx = false;
         this.bdhsktcanssjjnvixpo = false;
         this.bbreonazfkpwrshgdqo = -1;
         this.bbwgriqjhlwnbkvtpmx = false;
         this.brciwjpkokinnvlqgkr = 0;
         this.brgtaiuwczootugozmx.clear();
         this.bnfiksxhvqhbkefhdec = "preparing";
         if (!this.bbegijnurmuplfuhokt()) {
            this.bblkobqyldmotsdsxjm("input unavailable");
         } else {
            bxdqzobyltkxlokvcvp var1 = bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
            if (var1 != null) {
               var1.boqnikmeyawofemsnxu();
            }

            brtrqdjaojhkiehriqq var2 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (var2 != null) {
               var2.boqnikmeyawofemsnxu();
            }

            if (!this.bkfknygqovicqjpszfg()) {
               this.bblkobqyldmotsdsxjm("input unavailable");
            } else {
               this.beqzlgyblgzbscafqhg = this.bpuqyrfgnuklvlfbyeh.method_36454();
               this.bzgasdutvjbjbglzfiw = this.bpuqyrfgnuklvlfbyeh.method_36455();
               if (this.bqofixiqcupataciwtz() && this.bknmomwgunizwksewnp.bzasaihdbjxonxhsoky("Above Player")) {
                  this.bwevlxxgswdsnlkwckg = this.bhvdvppnlbjgaonttre(this.bpuqyrfgnuklvlfbyeh);
                  if (this.bwevlxxgswdsnlkwckg == null) {
                     this.bblkobqyldmotsdsxjm("no player under the crosshair");
                     return;
                  }
               }

               this.bnfiksxhvqhbkefhdec = "queued";
            }
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (bxjytupgylealeqgnqx == this) {
         this.bibsxvlzlgtktscjvou();
         this.bxwjswrbhnfbwqgpoxt();
         this.bevvifzksdojbjnjvcy = -1;
         this.bqonzdutbxjacowroxo = -1;
         this.bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.START;
         this.bpuqyrfgnuklvlfbyeh = null;
         this.bxanwbcouimjidkeoit = null;
         this.bepofslgqdfuulzddsl = null;
         this.bwevlxxgswdsnlkwckg = null;
         this.bkdfmnkzuiqmhvcczww = null;
         this.bzjqlnaqecgmvmfogor = null;
         if (this.blupaixbzhcdarmneeo == null) {
            bxjytupgylealeqgnqx = null;
         }
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (!this.sameContext() || !this.bzkxqvrlbuyglvxxsxy().equals(this.bepofslgqdfuulzddsl)) {
         this.bblkobqyldmotsdsxjm("context changed");
      } else if (++this.bsvxzknzgsjnmdivwmc > (this.bwevlxxgswdsnlkwckg == null ? 80 : 44)) {
         this.bblkobqyldmotsdsxjm("timeout");
      } else if (this.bqonzdutbxjacowroxo >= 0 && !this.bagwytfhleawkxnkliu()) {
         this.bblkobqyldmotsdsxjm("selection changed");
      } else if (this.bbzitcwvkgmrtbhynjy == bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.DONE) {
         this.baslxqtbkepyphpwjjd();
      } else if (this.bbzitcwvkgmrtbhynjy == bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.SETTLE) {
         this.bozazdxsgfmlioadscf();
      } else if (!this.bkfknygqovicqjpszfg()) {
         this.bblkobqyldmotsdsxjm("input unavailable");
      } else {
         class_746 var1 = this.bpuqyrfgnuklvlfbyeh;
         if (this.bwevlxxgswdsnlkwckg == null
            || this.bxanwbcouimjidkeoit.method_8469(this.bwevlxxgswdsnlkwckg.method_5628()) == this.bwevlxxgswdsnlkwckg
               && this.bwevlxxgswdsnlkwckg.method_5805()
               && !this.bwevlxxgswdsnlkwckg.method_7325()
               && !this.bwevlxxgswdsnlkwckg.method_5756(var1)) {
            switch (this.bbzitcwvkgmrtbhynjy) {
               case START:
                  if (!bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
                     this.bnfiksxhvqhbkefhdec = "waiting for action boundary";
                     return;
                  }

                  if (this.berpmslbvvppwpulypr()) {
                     this.bqvdvpmbaqjnapcphxm(var1);
                  } else {
                     this.brdmrfeixepxqautxdi(var1);
                  }
                  break;
               case AIM:
                  this.bmxhdmsyyewusypwexs(var1);
                  break;
               case WAIT:
                  this.bprnrggxkjavxdbroxw(var1);
                  break;
               default:
                  this.baslxqtbkepyphpwjjd();
            }

            if (this.berpmslbvvppwpulypr()) {
               this.bbsoiihiwcztjwpvilj();
            }
         } else {
            this.babahzfpygqcotfqyis("target unavailable");
         }
      }
   }

   private void bbsoiihiwcztjwpvilj() {
      if (this.berpmslbvvppwpulypr()
         && (
            this.bbzitcwvkgmrtbhynjy == bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.AIM || this.bbzitcwvkgmrtbhynjy == bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.WAIT
         )
         && this.bzwkmsbctmswmygrkat != this.bsvxzknzgsjnmdivwmc) {
         if (!bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
            this.bnfiksxhvqhbkefhdec = "waiting for action boundary";
         } else if (this.bkfknygqovicqjpszfg() && this.bagwytfhleawkxnkliu()) {
            class_746 var1 = this.bpuqyrfgnuklvlfbyeh;
            bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var2 = this.bvdpwmeksstpuskuqac(var1);
            if (var2 != null) {
               if (this.bbzitcwvkgmrtbhynjy == bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.AIM) {
                  if (this.bxbvtarjoqdcijsyxkk) {
                     this.bzepnmzpvdscnzhvgpr = 1;
                     this.bmdyrwaznqcyiansbpr = this.bpbckjnjkmjpfubpxwx;
                     this.bkckyrzatfxkrukxooy = this.bqmydyyvhqqepkjvrfx;
                  } else {
                     if (this.btzyxowzpisfbfelrep < this.bypeiqhqhovggbnbykx.bgchnprwtirmjdwzuhn()) {
                        return;
                     }

                     if (this.bwevlxxgswdsnlkwckg != null && !this.bjkpxovudkebgqmpegc) {
                        return;
                     }

                     if (this.bwevlxxgswdsnlkwckg != null && this.bvdpwmeksstpuskuqac(false) < 0) {
                        this.babahzfpygqcotfqyis("wind charge unavailable");
                        return;
                     }

                     if (!this.benumylyzzmtucdkghr(var1, var2)) {
                        if (this.bwevlxxgswdsnlkwckg != null && !this.bkzekwvtcfqhkmouzkg) {
                           this.bkzekwvtcfqhkmouzkg = true;
                           bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var6 = this.bylqppvrivjcegolaag(var1);
                           if (var6 != null) {
                              this.bkdfmnkzuiqmhvcczww = var6;
                              this.bjkpxovudkebgqmpegc = false;
                              return;
                           }
                        }

                        this.babahzfpygqcotfqyis("no predicted catch");
                        return;
                     }
                  }

                  this.brgtaiuwczootugozmx.clear();

                  for (class_1297 var4 : this.bxanwbcouimjidkeoit.method_18112()) {
                     if (var4 instanceof class_1684) {
                        this.brgtaiuwczootugozmx.add(var4.method_5628());
                     }
                  }

                  class_243 var5 = var1.method_33571().method_1031(0.0, -0.1, 0.0);
                  class_243 var7 = this.bwevlxxgswdsnlkwckg == null
                     ? null
                     : this.bzkstwxwvmfnbzwwxya(var2.yaw(), var2.pitch()).method_1021(1.5).method_1019(this.byjelzpbojcrbjcccwc(var1));
                  if (!this.bkctflqpmnptkckehdv(var1, class_1268.field_5808, class_1802.field_8634, true, var2.yaw(), var2.pitch())) {
                     this.babahzfpygqcotfqyis("pearl refused");
                  } else {
                     this.bawczokvunmkpeviihl = var5;
                     this.bzjqlnaqecgmvmfogor = var7;
                     this.bdmizwyjecsguokvlbl = System.nanoTime();
                     this.bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.WAIT;
                     this.btzyxowzpisfbfelrep = 0;
                     this.bnfiksxhvqhbkefhdec = "tracking pearl";
                  }
               } else if (this.byjfqwmlpkfoknbusgx && !this.bbwgriqjhlwnbkvtpmx) {
                  if (this.bxbvtarjoqdcijsyxkk || this.bwevlxxgswdsnlkwckg != null || this.btzyxowzpisfbfelrep + 1 >= this.bzepnmzpvdscnzhvgpr) {
                     if (!this.bxbvtarjoqdcijsyxkk || System.nanoTime() - this.bdmizwyjecsguokvlbl >= this.bboxtdnyzmdsrmaxoxk.bgchnprwtirmjdwzuhn() * 1000000L
                        )
                      {
                        if (this.bkctflqpmnptkckehdv(var1, var2)) {
                           if (!this.bkctflqpmnptkckehdv(var1, class_1268.field_5808, class_1802.field_49098, true, var2.yaw(), var2.pitch())) {
                              this.babahzfpygqcotfqyis("charge refused");
                           } else {
                              this.babahzfpygqcotfqyis("charge sent");
                           }
                        }
                     }
                  }
               }
            }
         } else {
            this.bblkobqyldmotsdsxjm("action interrupted");
         }
      }
   }

   private String bzkxqvrlbuyglvxxsxy() {
      return "Catch";
   }

   private boolean bqpiuenjgqvzczotldi() {
      return this.bxbvtarjoqdcijsyxkk;
   }

   private boolean berpmslbvvppwpulypr() {
      return true;
   }

   private boolean bqofixiqcupataciwtz() {
      return !this.bxbvtarjoqdcijsyxkk && this.berpmslbvvppwpulypr();
   }

   private boolean sameContext() {
      return this.bpuqyrfgnuklvlfbyeh != null
         && this.bxanwbcouimjidkeoit != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bpuqyrfgnuklvlfbyeh
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bxanwbcouimjidkeoit;
   }

   private boolean bbegijnurmuplfuhokt() {
      return this.sameContext()
            && this.bxlmatrogqhhngijwkl.field_1761 != null
            && this.bxlmatrogqhhngijwkl.method_1562() != null
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && this.bpuqyrfgnuklvlfbyeh.method_5805()
            && !this.bpuqyrfgnuklvlfbyeh.method_7325()
            && !this.bpuqyrfgnuklvlfbyeh.method_6115()
            && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         ? !this.btgnrlyyltpskunenjx()
         : false;
   }

   private boolean btgnrlyyltpskunenjx() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      if (var1 != null && var1.bagwytfhleawkxnkliu()) {
         return true;
      } else {
         bylqppvrivjcegolaag var2 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
         if (var2 != null && var2.bfatqxrsgwaxcpapxre()) {
            return true;
         } else {
            bvdpwmeksstpuskuqac var3 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
            if (var3 != null && var3.bfatqxrsgwaxcpapxre()) {
               return true;
            } else {
               bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
               return var4 != null && var4.blnkycjhotsdbmeggss() && var4.buwzispvqkjblldhina();
            }
         }
      }
   }

   private boolean bkfknygqovicqjpszfg() {
      return this.blupaixbzhcdarmneeo == null && this.bueriibhhcwcsxznaqt();
   }

   private boolean bueriibhhcwcsxznaqt() {
      if (this.bbegijnurmuplfuhokt() && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         btaomodwytqnozbssan var1 = btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo();
         return var1 == null
            || var1 == this
            || this.berpmslbvvppwpulypr() && this.bnoljqgnunbybkqojcz() && var1.bpgdohrmawfvejvhjpy() < this.bpgdohrmawfvejvhjpy();
      } else {
         return false;
      }
   }

   private boolean bcrjzecsrhrdfmjliwi(int var1) {
      if (this.bkfknygqovicqjpszfg() && var1 >= 0 && var1 <= 8 && (this.bqonzdutbxjacowroxo < 0 || this.bagwytfhleawkxnkliu())) {
         int var2 = this.bpuqyrfgnuklvlfbyeh.method_31548().method_67532();
         if (var2 != var1 && !bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
            return false;
         } else {
            if (this.bevvifzksdojbjnjvcy < 0) {
               this.bevvifzksdojbjnjvcy = var2;
            }

            this.bybpwosmqmwbuhwlnhk.bfxqezogxjgsojjjzvw(this.bpuqyrfgnuklvlfbyeh, this.bxanwbcouimjidkeoit, this.bevvifzksdojbjnjvcy, var1);
            this.bqonzdutbxjacowroxo = var1;
            if (var2 != var1) {
               this.bpuqyrfgnuklvlfbyeh.method_31548().method_61496(var1);
            }

            return this.bagwytfhleawkxnkliu();
         }
      } else {
         return false;
      }
   }

   private void bxwjswrbhnfbwqgpoxt() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      int var2 = this.bybpwosmqmwbuhwlnhk.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
      if (this.borkkoaljszaheqpzuh.bmwcsftxhkayxvxszyk() && this.sameContext() && var2 >= 0 && var2 != var1) {
         this.blupaixbzhcdarmneeo = this.bpuqyrfgnuklvlfbyeh;
         this.bdzpdjhtgmsghiykedk = this.bxanwbcouimjidkeoit;
         this.bhszpjvilutohpqakqq = var1;
         this.bdhpiovbtrtdejsnhfd = var2;
      }

      this.bqonzdutbxjacowroxo = -1;
      this.bevvifzksdojbjnjvcy = -1;
   }

   private void brdmrfeixepxqautxdi(class_746 var1) {
      class_1268 var2 = null;
      if (this.bmmeebuarsqfdvjgklv.bmwcsftxhkayxvxszyk() && this.bkctflqpmnptkckehdv(var1.method_6079(), class_1802.field_8634)) {
         var2 = class_1268.field_5810;
      }

      if (var2 == null && this.bkctflqpmnptkckehdv(var1.method_6047(), class_1802.field_8634)) {
         var2 = class_1268.field_5808;
      }

      if (var2 == null) {
         int var3 = this.bvdpwmeksstpuskuqac(true);
         if (var3 >= 0 && this.bcrjzecsrhrdfmjliwi(var3)) {
            var2 = class_1268.field_5808;
         }
      }

      if (var2 == null && this.bkctflqpmnptkckehdv(var1.method_6079(), class_1802.field_8634)) {
         var2 = class_1268.field_5810;
      }

      if (var2 == null) {
         this.bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.DONE;
         this.bnfiksxhvqhbkefhdec = "no ready pearl";
      } else {
         boolean var4 = this.bkctflqpmnptkckehdv(var1, var2, class_1802.field_8634, false, var1.method_36454(), var1.method_36455());
         this.babahzfpygqcotfqyis(var4 ? "pearl sent" : "pearl refused");
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1799 var1, class_1792 var2) {
      return this.sameContext() && var1.method_31574(var2) && !this.bpuqyrfgnuklvlfbyeh.method_7357().method_7904(var1);
   }

   private void bqvdvpmbaqjnapcphxm(class_746 var1) {
      int var2 = this.bvdpwmeksstpuskuqac(true);
      int var3 = this.bvdpwmeksstpuskuqac(false);
      if (var2 < 0) {
         this.bblkobqyldmotsdsxjm("no pearl");
      } else if (var3 < 0) {
         this.bblkobqyldmotsdsxjm("no wind charge");
      } else if (var1.method_7357().method_7904(var1.method_31548().method_5438(var2))) {
         this.bblkobqyldmotsdsxjm("pearl on cooldown");
      } else {
         if (this.bwevlxxgswdsnlkwckg != null) {
            this.bkdfmnkzuiqmhvcczww = this.bylqppvrivjcegolaag(var1);
            if (this.bkdfmnkzuiqmhvcczww == null) {
               this.bblkobqyldmotsdsxjm("no catch above the selected player");
               return;
            }
         }

         this.bdrvaryqkxegyefwhqe = var1.method_36454();
         this.bhpynsgjszgeujyeqkm = var1.method_36455();
         this.bevvifzksdojbjnjvcy = var1.method_31548().method_67532();
         if (this.bkdfmnkzuiqmhvcczww == null) {
            this.bkctflqpmnptkckehdv(
               var1,
               this.bxbvtarjoqdcijsyxkk ? this.bdrvaryqkxegyefwhqe : this.beqzlgyblgzbscafqhg,
               this.bxbvtarjoqdcijsyxkk ? -90.0F : this.bzgasdutvjbjbglzfiw
            );
         }

         if (!this.bcrjzecsrhrdfmjliwi(var2)) {
            this.bblkobqyldmotsdsxjm("selection unavailable");
         } else {
            this.bnfiksxhvqhbkefhdec = "arming";
            this.bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.AIM;
            this.btzyxowzpisfbfelrep = 0;
         }
      }
   }

   private void bmxhdmsyyewusypwexs(class_746 var1) {
      this.btzyxowzpisfbfelrep++;
      if (!this.bkctflqpmnptkckehdv(var1.method_6047(), class_1802.field_8634)) {
         this.babahzfpygqcotfqyis("pearl unavailable");
      } else if (this.bkdfmnkzuiqmhvcczww == null) {
         this.bkctflqpmnptkckehdv(var1, this.bpbckjnjkmjpfubpxwx, this.bqmydyyvhqqepkjvrfx);
      } else if (this.btzyxowzpisfbfelrep <= 12 && (!this.bjyyzigdjujxcsbfgzx || this.bdmvtagzavpyabgrtov(var1))) {
         if (this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk()) {
            this.bjkpxovudkebgqmpegc = this.bkctflqpmnptkckehdv(var1, this.bkdfmnkzuiqmhvcczww.yaw(), this.bkdfmnkzuiqmhvcczww.pitch(), 1, false);
         } else {
            this.bkctflqpmnptkckehdv(var1, this.bkdfmnkzuiqmhvcczww.yaw(), this.bkdfmnkzuiqmhvcczww.pitch());
            this.bjkpxovudkebgqmpegc = true;
         }
      } else {
         this.babahzfpygqcotfqyis("launch aim interrupted");
      }
   }

   private void bprnrggxkjavxdbroxw(class_746 var1) {
      this.btzyxowzpisfbfelrep++;
      boolean var2 = this.bwevlxxgswdsnlkwckg != null;
      if (this.bflbdbqghxvzbqrzxii && this.bjyyzigdjujxcsbfgzx && !this.bdmvtagzavpyabgrtov(var1)) {
         this.babahzfpygqcotfqyis("charge aim interrupted");
      } else {
         if (this.btzyxowzpisfbfelrep == 1) {
            if (!bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
               this.btzyxowzpisfbfelrep--;
               this.bnfiksxhvqhbkefhdec = "waiting for action boundary";
               return;
            }

            int var3 = this.bvdpwmeksstpuskuqac(false);
            if (var3 < 0) {
               this.babahzfpygqcotfqyis("no wind charge");
               return;
            }

            if (!this.bcrjzecsrhrdfmjliwi(var3)) {
               this.babahzfpygqcotfqyis("selection unavailable");
               return;
            }
         }

         if (!this.bkctflqpmnptkckehdv(var1.method_6047(), class_1802.field_49098)) {
            this.babahzfpygqcotfqyis("wind charge unavailable");
         } else {
            bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var6 = this.bzmjafghqhyoewxwcdt(var1);
            if (this.bbwgriqjhlwnbkvtpmx) {
               this.babahzfpygqcotfqyis("pearl ended");
            } else {
               int var4 = var2 ? 14 : 20;
               if (this.btzyxowzpisfbfelrep > var4 + 6) {
                  this.babahzfpygqcotfqyis("no verified catch");
               } else {
                  boolean var5 = !this.bxbvtarjoqdcijsyxkk
                     && this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk()
                     && this.btzyxowzpisfbfelrep <= this.bzepnmzpvdscnzhvgpr
                     && this.btzyxowzpisfbfelrep + 3 >= this.bzepnmzpvdscnzhvgpr;
                  if (var6 != null) {
                     this.bmdyrwaznqcyiansbpr = var6.yaw();
                     this.bkckyrzatfxkrukxooy = var6.pitch();
                  }

                  this.byjfqwmlpkfoknbusgx = var6 != null && var6.delay() == 0;
                  if (var2 && (var6 != null || var5) && !this.bflbdbqghxvzbqrzxii) {
                     if (this.bjyyzigdjujxcsbfgzx && !this.bdmvtagzavpyabgrtov(var1)) {
                        this.bdrvaryqkxegyefwhqe = var1.method_36454();
                        this.bhpynsgjszgeujyeqkm = var1.method_36455();
                     }

                     this.bflbdbqghxvzbqrzxii = true;
                  }

                  if (!this.byjfqwmlpkfoknbusgx) {
                     if (var6 != null) {
                        this.bsxubcxqdnuuobulofm(var1, var6.delay() + 1);
                     } else if (var5 && (var2 || this.bbreonazfkpwrshgdqo < 0)) {
                        this.bsxubcxqdnuuobulofm(var1, Math.max(1, this.bzepnmzpvdscnzhvgpr - this.btzyxowzpisfbfelrep));
                     }

                     this.bnfiksxhvqhbkefhdec = this.bbreonazfkpwrshgdqo >= 0 ? "waiting for intercept" : "waiting for own pearl";
                  } else {
                     if (!this.bxbvtarjoqdcijsyxkk && !var2) {
                        this.bsxubcxqdnuuobulofm(var1, 1);
                     } else {
                        this.bkctflqpmnptkckehdv(var1, this.bmdyrwaznqcyiansbpr, this.bkckyrzatfxkrukxooy);
                     }
                  }
               }
            }
         }
      }
   }

   private void bsxubcxqdnuuobulofm(class_746 var1, int var2) {
      if (!this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk()) {
         this.bkctflqpmnptkckehdv(var1, this.bmdyrwaznqcyiansbpr, this.bkckyrzatfxkrukxooy);
      } else {
         this.bkctflqpmnptkckehdv(
            var1, this.bmdyrwaznqcyiansbpr, this.bkckyrzatfxkrukxooy, var2, this.bqofixiqcupataciwtz() && this.bwevlxxgswdsnlkwckg == null
         );
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, float var2, float var3, int var4, boolean var5) {
      boolean var6 = !this.bnoljqgnunbybkqojcz();
      float var7 = var6 ? var1.method_36454() : this.bpbckjnjkmjpfubpxwx;
      float var8 = var6 ? var1.method_36455() : this.bqmydyyvhqqepkjvrfx;
      float var9 = class_3532.method_15381(var7, var2);
      float var10 = var3 - var8;
      float var11 = Math.max(Math.abs(var9), Math.abs(var10));
      float var12 = var11 / Math.max(1, var4);
      if (var6) {
         float var13 = var11 <= 3.5F ? var11 : Math.min(30.0F, var11 * 0.67F);
         var12 = this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk() ? var13 : var11;
      }

      float var14 = var11 <= var12 ? 1.0F : var12 / var11;
      this.bkctflqpmnptkckehdv(var1, var7 + var9 * var14, var8 + var10 * var14, var2, var3);
      return var14 == 1.0F;
   }

   private void bozazdxsgfmlioadscf() {
      int var1 = this.bsvxzknzgsjnmdivwmc - this.bwnzotlxpegscacpajl;
      if (var1 >= (this.berpmslbvvppwpulypr() ? 1 : this.bktnftzbgfbarvomowd.bgchnprwtirmjdwzuhn())) {
         if (this.bqofixiqcupataciwtz()
            && this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk()
            && this.borkkoaljszaheqpzuh.bmwcsftxhkayxvxszyk()
            && this.bjyyzigdjujxcsbfgzx) {
            class_746 var2 = this.bpuqyrfgnuklvlfbyeh;
            if (this.bqonzdutbxjacowroxo >= 0) {
               this.bxwjswrbhnfbwqgpoxt();
            }

            if (var1 <= 9
               && this.bueriibhhcwcsxznaqt()
               && this.bdmvtagzavpyabgrtov(var2)
               && !this.bkctflqpmnptkckehdv(var2, this.bdrvaryqkxegyefwhqe, this.bhpynsgjszgeujyeqkm, Math.max(1, 5 - var1), false)) {
               return;
            }

            this.bjyyzigdjujxcsbfgzx = false;
         }

         this.baslxqtbkepyphpwjjd();
      }
   }

   private void baslxqtbkepyphpwjjd() {
      this.setEnabled(false);
   }

   private void babahzfpygqcotfqyis(String var1) {
      if (var1 != null) {
         this.bnfiksxhvqhbkefhdec = var1;
      }

      this.bbzitcwvkgmrtbhynjy = bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv.SETTLE;
      this.btzyxowzpisfbfelrep = 0;
      this.bwnzotlxpegscacpajl = this.bsvxzknzgsjnmdivwmc;
   }

   private void bblkobqyldmotsdsxjm(String var1) {
      this.bnfiksxhvqhbkefhdec = var1;
      long var2 = System.nanoTime();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != null && var2 - this.bxnbtybjmtjnxazbsdo >= 1000000000L) {
         this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470(this.bbmhjtpwzmcvrguvfwy() + ": " + var1), false);
         this.bxnbtybjmtjnxazbsdo = var2;
      }

      this.setEnabled(false);
   }

   private boolean bnoljqgnunbybkqojcz() {
      return this.bxbvtarjoqdcijsyxkk && this.brnneqbnmafggyreauh.bzasaihdbjxonxhsoky("Silent");
   }

   private void bkctflqpmnptkckehdv(class_746 var1, float var2, float var3) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, var2, var3);
   }

   private void bkctflqpmnptkckehdv(class_746 var1, float var2, float var3, float var4, float var5) {
      this.bjowlqkgxhwmrmwkkuv = var4;
      this.bqicpcwmyxltdyluuvw = class_3532.method_15363(var5, -90.0F, 90.0F);
      this.bpbckjnjkmjpfubpxwx = var2;
      this.bqmydyyvhqqepkjvrfx = class_3532.method_15363(var3, -90.0F, 90.0F);
      if (this.bnoljqgnunbybkqojcz()) {
         this.bscjxglzhldnogbwkci = this.bhjizpbtgdzhfwbudto();
      } else {
         this.bscjxglzhldnogbwkci = false;
         this.breusmtteqmjxzfnnqp = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(this.bpbckjnjkmjpfubpxwx);
         this.bdbcwkoyqwogptlxgna = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(this.bqmydyyvhqqepkjvrfx);
         if (!this.bdhsktcanssjjnvixpo || this.bhqwiyhdfrfrukogdnd != this.bsvxzknzgsjnmdivwmc) {
            this.buoqjmcyseuzwtzwivo = var1.method_36454();
            this.bjbqnwvtvzooxmqnjlu = var1.method_36455();
            this.bhqwiyhdfrfrukogdnd = this.bsvxzknzgsjnmdivwmc;
            this.bdhsktcanssjjnvixpo = true;
         }

         this.bphininbczocidvalro = this.breusmtteqmjxzfnnqp;
         this.bqpjoingvudfcyuekal = this.bdbcwkoyqwogptlxgna;
         var1.method_36456(this.breusmtteqmjxzfnnqp);
         var1.method_36457(this.bdbcwkoyqwogptlxgna);
         this.bjyyzigdjujxcsbfgzx = true;
      }
   }

   private void bibsxvlzlgtktscjvou() {
      this.bdhsktcanssjjnvixpo = false;
      this.bscjxglzhldnogbwkci = false;
      if (this.bjyyzigdjujxcsbfgzx
         && this.borkkoaljszaheqpzuh.bmwcsftxhkayxvxszyk()
         && this.sameContext()
         && this.bdmvtagzavpyabgrtov(this.bpuqyrfgnuklvlfbyeh)
         && (!this.bqofixiqcupataciwtz() || !this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk())) {
         this.bxlmatrogqhhngijwkl.field_1724.method_36456(this.bdrvaryqkxegyefwhqe);
         this.bxlmatrogqhhngijwkl.field_1724.method_36457(this.bhpynsgjszgeujyeqkm);
      }

      this.bjyyzigdjujxcsbfgzx = false;
   }

   public static float[] bkctflqpmnptkckehdv(class_1297 var0, float var1) {
      bdmvtagzavpyabgrtov var2 = bxjytupgylealeqgnqx;
      if (var2 != null
         && var2.bqofixiqcupataciwtz()
         && var2.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk()
         && !var2.bnoljqgnunbybkqojcz()
         && var2.bjyyzigdjujxcsbfgzx
         && var2.bdhsktcanssjjnvixpo
         && var2.bhqwiyhdfrfrukogdnd == var2.bsvxzknzgsjnmdivwmc
         && var2.sameContext()
         && var0 == var2.bpuqyrfgnuklvlfbyeh
         && !var2.bpuqyrfgnuklvlfbyeh.method_5765()
         && var2.bueriibhhcwcsxznaqt()
         && var2.bdmvtagzavpyabgrtov(var2.bpuqyrfgnuklvlfbyeh)
         && var2.bzwkmsbctmswmygrkat != var2.bsvxzknzgsjnmdivwmc) {
         float var3 = Float.isFinite(var1) ? class_3532.method_15363(var1, 0.0F, 1.0F) : 1.0F;
         return new float[]{
            class_3532.method_17821(var3, var2.buoqjmcyseuzwtzwivo, var2.bphininbczocidvalro),
            class_3532.method_16439(var3, var2.bjbqnwvtvzooxmqnjlu, var2.bqpjoingvudfcyuekal)
         };
      } else {
         return null;
      }
   }

   private boolean bdmvtagzavpyabgrtov(class_746 var1) {
      return Float.compare(var1.method_36454(), this.breusmtteqmjxzfnnqp) == 0 && Float.compare(var1.method_36455(), this.bdbcwkoyqwogptlxgna) == 0;
   }

   private bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx bvdpwmeksstpuskuqac(class_746 var1) {
      if (!this.bkfknygqovicqjpszfg()) {
         return null;
      } else if (this.bnoljqgnunbybkqojcz() && !this.bhjizpbtgdzhfwbudto()) {
         this.bblkobqyldmotsdsxjm("Aim outside Silent FOV");
         return null;
      } else {
         btaomodwytqnozbssan var2 = btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo();
         if (!btbwiqazehzzdrdmufi.bkctflqpmnptkckehdv(this, var2, this.bnoljqgnunbybkqojcz())) {
            return null;
         } else {
            float var3 = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(this.bpbckjnjkmjpfubpxwx);
            float var4 = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(this.bqmydyyvhqqepkjvrfx);
            class_243 var5 = var1.method_33571();
            return Double.isFinite(var5.field_1352 + var5.field_1351 + var5.field_1350)
                  && Float.isFinite(var3)
                  && Float.isFinite(var4)
                  && (!this.bnoljqgnunbybkqojcz() || this.bhchzcpptyvoksmewkr(var3, var4))
               ? new bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx(var3, var4)
               : null;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var2) {
      class_243[] var3 = new class_243[101];
      class_243[] var4 = new class_243[101];
      int var5 = this.bkctflqpmnptkckehdv(var1, var3, var4);
      if (var5 < 1) {
         return false;
      } else {
         class_243 var6 = var1.method_33571();
         bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var7 = new bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw(
            var2.yaw(), var2.pitch(), var6, this.bzkstwxwvmfnbzwwxya(var2.yaw(), var2.pitch()).method_1021(1.5).method_1019(this.byjelzpbojcrbjcccwc(var1)), 1
         );
         int var8 = this.bkctflqpmnptkckehdv(var1, var7, 0, var3, var5);
         if (var8 < 1) {
            return false;
         } else {
            brvxeocqafgvnnsoels var9 = this.bvsgelactntabshuges();
            class_243 var10 = this.bkctflqpmnptkckehdv(var3, var8, var9);
            return var10.method_1022(var6) >= this.bkoelaudsqvnlwyqews() && (var9 == null || Double.isFinite(var9.score(var10, var8)));
         }
      }
   }

   private double bkoelaudsqvnlwyqews() {
      return !this.bxbvtarjoqdcijsyxkk && this.bwevlxxgswdsnlkwckg == null ? this.bevvfjhkrxdvsmkbtwa.bhjfvyxsgudcgswdbor() : 2.0;
   }

   private static bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv bduerghvnfxovuowvek(class_243 var0) {
      return new bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, class_1268 var2, class_1792 var3, boolean var4, float var5, float var6) {
      boolean var8;
      try (beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv var7 = beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv(beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai())) {
         if (var4 && this.bnoljqgnunbybkqojcz() && !this.bhjizpbtgdzhfwbudto()) {
            this.bblkobqyldmotsdsxjm("Aim outside Silent FOV");
            return false;
         }

         if (var4 && this.bnoljqgnunbybkqojcz() && !this.bhchzcpptyvoksmewkr(var5, var6)) {
            return false;
         }

         if (this.bkfknygqovicqjpszfg()
            && this.bzwkmsbctmswmygrkat != this.bsvxzknzgsjnmdivwmc
            && bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()
            && this.bkctflqpmnptkckehdv(var1.method_5998(var2), var3)) {
            btaomodwytqnozbssan var26 = btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo();
            if (!btbwiqazehzzdrdmufi.bkctflqpmnptkckehdv(this, var26, var4 && this.bnoljqgnunbybkqojcz())) {
               return false;
            }

            float var9 = var1.method_36454();
            float var10 = var1.method_36455();
            this.bzwkmsbctmswmygrkat = this.bsvxzknzgsjnmdivwmc;

            try {
               if (var4) {
                  var1.method_36456(var5);
                  var1.method_36457(var6);
               }

               class_1269 var11;
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var12 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("PearlCatch")) {
                  var11 = this.bxlmatrogqhhngijwkl.field_1761.method_2919(var1, var2);
               }

               if (var11 instanceof class_9860 var30 && var30.comp_2909() == class_9861.field_52427) {
                  var1.method_6104(var2);
               }

               return var11 instanceof class_9860;
            } finally {
               if (var4) {
                  var1.method_36456(var9);
                  var1.method_36457(var10);
               }
            }
         }

         var8 = false;
      }

      return var8;
   }

   private boolean bhchzcpptyvoksmewkr(float var1, float var2) {
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      return var3 != null && bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.bruvxhohlszpihxezct.bhjfvyxsgudcgswdbor());
   }

   private boolean bhjizpbtgdzhfwbudto() {
      return this.bhchzcpptyvoksmewkr(this.bjowlqkgxhwmrmwkkuv, this.bqicpcwmyxltdyluuvw);
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.blnkycjhotsdbmeggss() && this.berpmslbvvppwpulypr() && this.bscjxglzhldnogbwkci && this.sameContext() && this.bhjizpbtgdzhfwbudto();
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpbckjnjkmjpfubpxwx;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bqmydyyvhqqepkjvrfx;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 32;
   }

   private class_1657 bhvdvppnlbjgaonttre(class_746 var1) {
      class_243 var2 = var1.method_33571();
      class_243 var3 = this.bzkstwxwvmfnbzwwxya(this.beqzlgyblgzbscafqhg, this.bzgasdutvjbjbglzfiw).method_1021(48.0);
      class_3965 var4 = this.bxanwbcouimjidkeoit.method_61717(new class_3959(var2, var2.method_1019(var3), class_3960.field_17558, class_242.field_1348, var1));
      class_243 var5 = var4.method_17784();
      class_3966 var6 = class_1675.method_18075(
         var1,
         var2,
         var5,
         var1.method_5829().method_18804(var5.method_1020(var2)).method_1014(1.0),
         var0 -> var0.method_5863() && var0.method_5805() && !var0.method_7325(),
         var2.method_1025(var5)
      );
      return var6 != null && var6.method_17782() instanceof class_1657 var7 && !var7.method_5756(var1) ? var7 : null;
   }

   private brvxeocqafgvnnsoels bvsgelactntabshuges() {
      if (this.bwevlxxgswdsnlkwckg == null) {
         return null;
      } else {
         class_243 var1 = this.bwevlxxgswdsnlkwckg.method_60478();
         if (this.bwevlxxgswdsnlkwckg.method_24828()) {
            var1 = new class_243(var1.field_1352, 0.0, var1.field_1350);
         }

         return brvxeocqafgvnnsoels.from(this.bwevlxxgswdsnlkwckg.method_5829(), var1);
      }
   }

   private bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx bylqppvrivjcegolaag(class_746 var1) {
      brvxeocqafgvnnsoels var2 = this.bvsgelactntabshuges();
      class_243 var3 = var1.method_33571().method_1023(0.0, 0.1, 0.0);
      class_243 var4 = this.byjelzpbojcrbjcccwc(var1);
      bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var5 = null;
      double var6 = Double.NEGATIVE_INFINITY;

      for (double var11 : new double[]{0.0, 0.65, -0.65}) {
         for (class_243 var15 : byeoiltwvdecfekynhv.bkctflqpmnptkckehdv(var3, var4, var3x -> var2.pointAt(var3x, var11), 48)) {
            float var16 = this.barmyywqevseuzkmjfd(var15);
            float var17 = this.bgqurtxjxahwllrsdlj(var15);
            bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var18 = this.bkctflqpmnptkckehdv(var1, var16, var17, var2);
            if (var18 != null) {
               double var19 = this.bkctflqpmnptkckehdv(var18, var2);
               if (var19 > var6) {
                  var5 = new bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx(var16, var17);
                  var6 = var19;
               }
            }
         }
      }

      return var5;
   }

   private boolean benumylyzzmtucdkghr(class_746 var1, bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var2) {
      bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var3 = this.bkctflqpmnptkckehdv(var1, var2.yaw(), var2.pitch(), this.bvsgelactntabshuges());
      if (var3 == null) {
         return false;
      } else {
         this.bzepnmzpvdscnzhvgpr = var3.delay();
         this.bmdyrwaznqcyiansbpr = var3.yaw();
         this.bkckyrzatfxkrukxooy = var3.pitch();
         this.bnfiksxhvqhbkefhdec = String.format("catch t=%d d=%d %.1fm", var3.tick(), var3.delay(), var3.gain());
         return true;
      }
   }

   private bdmvtagzavpyabgrtov.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_746 var1, float var2, float var3, brvxeocqafgvnnsoels var4) {
      this.brciwjpkokinnvlqgkr = 0;
      class_243 var5 = this.byjelzpbojcrbjcccwc(var1);
      class_243 var6 = new class_243(var1.method_23317(), var1.method_23320(), var1.method_23321());
      class_243 var7 = var6.method_1023(0.0, 0.1, 0.0);
      class_243 var8 = this.bzkstwxwvmfnbzwwxya(var2, var3).method_1021(1.5).method_1019(var5);
      class_243[] var9 = new class_243[101];
      class_243[] var10 = new class_243[101];
      int var11 = this.bkctflqpmnptkckehdv(var7, var8, var9, var10);
      bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var12 = null;
      int var13 = Math.min(var11 - 1, var4 == null ? 60 : 48);
      int var14 = var4 == null ? 20 : 14;
      double var15 = var4 == null ? Double.POSITIVE_INFINITY : Math.max(var7.field_1351, var4.head().field_1351 + 5.0);

      for (int var17 = 3; var17 <= var13; var17++) {
         if (!(var9[var17].field_1351 > var15)) {
            bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var18 = this.bkctflqpmnptkckehdv(var6, var5, var9[var17], 1);
            if (var18 != null) {
               for (int var19 = -1; var19 <= 1; var19++) {
                  int var20 = var17 - var18.flight() + var19;
                  if (var20 >= 1 && var20 <= var14) {
                     bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var21 = this.bkctflqpmnptkckehdv(var1, var6, var5, var9, var11, var17, var20, var4);
                     if (var21 != null && (var12 == null || this.bkctflqpmnptkckehdv(var21, var4) > this.bkctflqpmnptkckehdv(var12, var4))) {
                        var12 = var21;
                     }
                  }
               }
            }
         }
      }

      return var12;
   }

   private bdmvtagzavpyabgrtov.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_746 var1, class_243 var2, class_243 var3, class_243[] var4, int var5, int var6, int var7, brvxeocqafgvnnsoels var8
   ) {
      if (var7 >= 0 && var7 < var6) {
         if (var8 != null && var8.pointAt(var6, 0.0).method_1025(var4[var6 - 1]) > 16.0) {
            return null;
         } else {
            bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var9 = this.bkctflqpmnptkckehdv(
               var2, var3, var4[var6].method_1023(0.0, bgouqhcggbvykbsyhaa.bmonvhrxhwpwkequbap(), 0.0), var7
            );
            if (var9 == null) {
               return null;
            } else {
               int var10 = this.bkctflqpmnptkckehdv(var1, var9, var7, var4, var5);
               if (var10 < 1) {
                  return null;
               } else {
                  class_243 var11 = this.bkctflqpmnptkckehdv(var4, var10, var8);
                  if (var11.method_1022(var2) < this.bkoelaudsqvnlwyqews()) {
                     return null;
                  } else {
                     double var12 = var8 == null ? this.benumylyzzmtucdkghr(var1, var11) : var8.score(var11, var10);
                     return Double.isFinite(var12) ? new bdmvtagzavpyabgrtov.benumylyzzmtucdkghr(var7, var9.yaw(), var9.pitch(), var10, var11, var12) : null;
                  }
               }
            }
         }
      } else {
         return null;
      }
   }

   private class_243 bkctflqpmnptkckehdv(class_243[] var1, int var2, brvxeocqafgvnnsoels var3) {
      return var1[var3 == null ? var2 : var2 - 1];
   }

   private double bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var1, brvxeocqafgvnnsoels var2) {
      return var2 == null ? var1.gain() : var1.gain() - 0.05 * var1.delay();
   }

   private int bkctflqpmnptkckehdv(class_746 var1, class_243[] var2, class_243[] var3) {
      class_1297 var4 = this.bszckwcugsbsuzhekpq(var1);
      if (var4 != null) {
         this.brciwjpkokinnvlqgkr = Math.max(0, var4.field_6012);
         return this.bkctflqpmnptkckehdv(var4.method_73189(), var4.method_18798(), var2, var3);
      } else {
         int var5 = this.bsvxzknzgsjnmdivwmc - this.bzwkmsbctmswmygrkat;
         if (this.bwevlxxgswdsnlkwckg != null && !this.bbwgriqjhlwnbkvtpmx && this.bzjqlnaqecgmvmfogor != null && var5 >= 1 && var5 <= 3) {
            int var6 = this.bkctflqpmnptkckehdv(this.bawczokvunmkpeviihl, this.bzjqlnaqecgmvmfogor, var2, var3);
            if (var6 <= var5) {
               return -1;
            } else {
               int var7 = var6 - var5;
               System.arraycopy(var2, var5, var2, 0, var7 + 1);
               this.brciwjpkokinnvlqgkr = var5;
               return var7;
            }
         } else {
            return -1;
         }
      }
   }

   private bdmvtagzavpyabgrtov.benumylyzzmtucdkghr bzmjafghqhyoewxwcdt(class_746 var1) {
      class_243 var2 = new class_243(var1.method_23317(), var1.method_23320(), var1.method_23321());
      class_243 var3 = this.byjelzpbojcrbjcccwc(var1);
      class_243[] var4 = new class_243[101];
      class_243[] var5 = new class_243[101];
      int var6 = this.bkctflqpmnptkckehdv(var1, var4, var5);
      if (var6 < 1) {
         return null;
      } else {
         bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var7 = null;
         brvxeocqafgvnnsoels var8 = this.bvsgelactntabshuges();
         int var9 = Math.min(var6 - 1, var8 == null ? 60 : 48);
         int var10 = var8 == null && (!this.bqofixiqcupataciwtz() || !this.bneexdrctytykkhpnef.bmwcsftxhkayxvxszyk()) ? 0 : 3;
         int var11 = this.bqofixiqcupataciwtz() && var8 == null ? Math.max(0, this.bzepnmzpvdscnzhvgpr - this.btzyxowzpisfbfelrep - 1) : 0;

         for (int var12 = var11; var12 <= var10 && var7 == null; var12++) {
            for (int var13 = var12 + 1; var13 <= var9; var13++) {
               bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var14 = this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var6, var13, var12, var8);
               if (var14 != null && (var7 == null || var14.gain() > var7.gain())) {
                  var7 = var14;
                  if (this.bxbvtarjoqdcijsyxkk) {
                     break;
                  }
               }
            }
         }

         return var7;
      }
   }

   private class_1297 bszckwcugsbsuzhekpq(class_746 var1) {
      if (this.bbreonazfkpwrshgdqo >= 0) {
         class_1297 var12 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(this.bbreonazfkpwrshgdqo);
         if (var12 instanceof class_1684 var3 && var12.method_5805() && var3.method_24921() == var1) {
            return var12;
         } else {
            this.bbwgriqjhlwnbkvtpmx = true;
            return null;
         }
      } else {
         double var2 = 1.5 * (this.btzyxowzpisfbfelrep + (int)this.bypeiqhqhovggbnbykx.bhjfvyxsgudcgswdbor() + 4) + 6.0;
         double var4 = var2 * var2;
         class_1297 var6 = null;

         for (class_1297 var8 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
            if (var8 instanceof class_1684 var9 && var8.method_5805() && var9.method_24921() == var1 && !this.brgtaiuwczootugozmx.contains(var8.method_5628())) {
               double var10 = var8.method_73189().method_1025(this.bawczokvunmkpeviihl);
               if (var10 < var4) {
                  var4 = var10;
                  var6 = var8;
               }
            }
         }

         if (var6 != null) {
            this.bbreonazfkpwrshgdqo = var6.method_5628();
         }

         return var6;
      }
   }

   private bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(class_243 var1, class_243 var2, class_243 var3, int var4) {
      class_243 var5 = var1.method_1019(var2.method_1021(var4));
      class_243 var6 = var3.method_1020(var5);
      double var7 = var6.method_1033();
      if (var7 < 1.0E-4) {
         return null;
      } else {
         class_243 var9 = var6.method_1021(1.0 / var7);
         double var10 = var9.method_1026(var2);
         double var12 = var10 * var10 + 2.25 - var2.method_1027();
         if (var12 < 0.0) {
            return null;
         } else {
            double var14 = var10 + Math.sqrt(var12);
            if (var14 < 1.0E-4) {
               return null;
            } else {
               class_243 var16 = var9.method_1021(var14);
               class_243 var17 = var16.method_1020(var2).method_1021(0.6666666666666666);
               return new bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw(
                  this.barmyywqevseuzkmjfd(var17), this.bgqurtxjxahwllrsdlj(var17), var5, var16, Math.max(1, (int)Math.round(var7 / var14))
               );
            }
         }
      }
   }

   private int bkctflqpmnptkckehdv(class_746 var1, bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var2, int var3, class_243[] var4, int var5) {
      class_243 var6 = var2.spawn();

      for (int var7 = var3 + 1; var7 <= var5; var7++) {
         if (bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(
            bduerghvnfxovuowvek(var4[var7 - 1]), bduerghvnfxovuowvek(var4[var7]), bduerghvnfxovuowvek(var6), this.brciwjpkokinnvlqgkr + var7 - 1
         )) {
            return var7;
         }

         class_243 var8 = var6.method_1019(var2.velocity());
         class_3965 var9 = this.bxlmatrogqhhngijwkl.field_1687.method_61717(new class_3959(var6, var8, class_3960.field_17558, class_242.field_1348, var1));
         if (var9.method_17783() != class_240.field_1333) {
            return -1;
         }

         var6 = var8;
      }

      return -1;
   }

   private int bkctflqpmnptkckehdv(class_243 var1, class_243 var2, class_243[] var3, class_243[] var4) {
      var3[0] = var1;
      var4[0] = var2;

      for (int var5 = 1; var5 <= 100; var5++) {
         class_243 var6 = var3[var5 - 1];
         boolean var7 = this.bxlmatrogqhhngijwkl.field_1687.method_8316(class_2338.method_49638(var6)).method_15767(class_3486.field_15517);
         bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv var8 = bgouqhcggbvykbsyhaa.bkctflqpmnptkckehdv(bduerghvnfxovuowvek(var4[var5 - 1]), var7);
         if (var8 == null) {
            return var5 - 1;
         }

         class_243 var9 = new class_243(var8.x(), var8.y(), var8.z());
         class_243 var10 = var6.method_1019(var9);
         class_3965 var11 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_61717(new class_3959(var6, var10, class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724));
         if (var11.method_17783() != class_240.field_1333) {
            var3[var5] = var11.method_17784();
            var4[var5] = class_243.field_1353;
            return var5;
         }

         var3[var5] = var10;
         var4[var5] = var9;
      }

      return 100;
   }

   private double benumylyzzmtucdkghr(class_746 var1, class_243 var2) {
      if (this.bknmomwgunizwksewnp.bzasaihdbjxonxhsoky("Height")) {
         return var2.field_1351 - var1.method_23318();
      } else {
         double var3 = var2.field_1352 - var1.method_23317();
         double var5 = var2.field_1350 - var1.method_23321();
         return Math.sqrt(var3 * var3 + var5 * var5);
      }
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, class_243 var1, class_243 var2, class_243 var3) {
      class_243 var4 = var1.method_1020(var0);
      class_243 var5 = var3.method_1020(var2);
      class_243 var6 = var0.method_1020(var2);
      double var7 = var4.method_1027();
      double var9 = var5.method_1027();
      double var11 = var5.method_1026(var6);
      if (var7 < 1.0E-8 && var9 < 1.0E-8) {
         return var6.method_1027();
      } else {
         double var13;
         double var15;
         if (var7 < 1.0E-8) {
            var13 = 0.0;
            var15 = class_3532.method_15350(var11 / var9, 0.0, 1.0);
         } else {
            double var17 = var4.method_1026(var6);
            if (var9 < 1.0E-8) {
               var15 = 0.0;
               var13 = class_3532.method_15350(-var17 / var7, 0.0, 1.0);
            } else {
               double var19 = var4.method_1026(var5);
               double var21 = var7 * var9 - var19 * var19;
               var13 = var21 > 1.0E-8 ? class_3532.method_15350((var19 * var11 - var17 * var9) / var21, 0.0, 1.0) : 0.0;
               var15 = (var19 * var13 + var11) / var9;
               if (var15 < 0.0) {
                  var15 = 0.0;
                  var13 = class_3532.method_15350(-var17 / var7, 0.0, 1.0);
               } else if (var15 > 1.0) {
                  var15 = 1.0;
                  var13 = class_3532.method_15350((var19 - var17) / var7, 0.0, 1.0);
               }
            }
         }

         return var0.method_1019(var4.method_1021(var13)).method_1020(var2.method_1019(var5.method_1021(var15))).method_1027();
      }
   }

   private class_243 byjelzpbojcrbjcccwc(class_746 var1) {
      class_243 var2 = var1.method_60478();
      return new class_243(var2.field_1352, var1.method_24828() ? 0.0 : var2.field_1351, var2.field_1350);
   }

   private class_243 bzkstwxwvmfnbzwwxya(float var1, float var2) {
      double var3 = Math.toRadians(var1);
      double var5 = Math.toRadians(var2);
      double var7 = Math.cos(var5);
      return new class_243(-Math.sin(var3) * var7, -Math.sin(var5), Math.cos(var3) * var7);
   }

   private float barmyywqevseuzkmjfd(class_243 var1) {
      return (float)Math.toDegrees(Math.atan2(-var1.field_1352, var1.field_1350));
   }

   private float bgqurtxjxahwllrsdlj(class_243 var1) {
      double var2 = Math.sqrt(var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350);
      return (float)Math.toDegrees(-Math.atan2(var1.field_1351, var2));
   }

   private int bvdpwmeksstpuskuqac(boolean var1) {
      if (!this.sameContext()) {
         return -1;
      } else {
         int var2 = this.bpuqyrfgnuklvlfbyeh.method_31548().method_67532();
         if (this.bkctflqpmnptkckehdv(this.bpuqyrfgnuklvlfbyeh.method_31548().method_5438(var2), var1 ? class_1802.field_8634 : class_1802.field_49098)) {
            return var2;
         } else {
            for (int var3 = 0; var3 < 9; var3++) {
               class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3);
               if (this.bkctflqpmnptkckehdv(var4, var1 ? class_1802.field_8634 : class_1802.field_49098)) {
                  return var3;
               }
            }

            return -1;
         }
      }
   }

   private record benumylyzzmtucdkghr(int delay, float yaw, float pitch, int tick, class_243 point, double gain) {
   }

   private record bfxqezogxjgsojjjzvw(float yaw, float pitch, class_243 spawn, class_243 velocity, int flight) {
   }

   private static enum bkctflqpmnptkckehdv {
      START,
      AIM,
      WAIT,
      SETTLE,
      DONE;
   }

   private record bvvjsfohvxmiundfxqx(float yaw, float pitch) {
   }
}
