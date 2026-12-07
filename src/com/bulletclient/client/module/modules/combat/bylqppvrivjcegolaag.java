package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bdpykvmljmmlycimotc;
import com.bulletclient.client.util.bftvfpnltsoprdkybff;
import com.bulletclient.client.util.bgtrrkxcduceepwytlp;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bjvoniwwlmsgwheisag;
import com.bulletclient.client.util.bkaofnzgxkgroplfqym;
import com.bulletclient.client.util.bltvwyjyoacovhekmeu;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.bnytkrackcmtpdcpful;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bsjkwhcsboophojdsub;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.btpkmxecjrciiqegmmu;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bylqppvrivjcegolaag extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static final int bnkrqghlqpksymnrgvc = 48;
   private static final double bmvuemlvsgljfdcbvpd = 0.1F;
   private static bylqppvrivjcegolaag beuvmklqyigbvnjqfzh;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnpeyosajmbavxgvrlw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Target Range", 28.0, 4.0, 48.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhnbaosukqadfsjtfeg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Auto Hotbar Pearl", "auto_swap", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqrawtfpevdwemasdmv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Feedback", true)
   );
   private final bgtrrkxcduceepwytlp bwvbfhwwkqksqgqhcxa = new bgtrrkxcduceepwytlp();
   private final bftvfpnltsoprdkybff bycvlugqxbgcctbxzqi = new bftvfpnltsoprdkybff();
   private final bshxgnxuijttnwgyqct byopkihvgfjhyjhakux = new bshxgnxuijttnwgyqct();
   private class_746 bqiqwgcwfiqfcqiznbm;
   private class_638 bsgjhcgcrotdlheiueq;
   private Object bssjifcbliuubueddkh;
   private class_1657 target;
   private bylqppvrivjcegolaag.benumylyzzmtucdkghr bpgzmiibcpzsgbglcun = bylqppvrivjcegolaag.benumylyzzmtucdkghr.IDLE;
   private class_1268 bjkmpkumihhcmjvyqmd;
   private class_1799 bolbrxnhqeecbvbbrnh = class_1799.field_8037;
   private int bhyjbvmdbusyktsroac = -1;
   private int bdfsrbfvshksoddmncj = -1;
   private int bnfyzpqfcnwrgisclox;
   private float bminlslusnmyfwkgmyk;
   private float bviurfmbtqwmmbqixyp;
   private boolean blinkfsiqasmzxsynbj;
   private boolean bfylvpoblkiqrvnhiio;
   private boolean bydaecpdhevjeruicpz;
   private boolean bkfltxsnnyyfltopxdw;
   private boolean bolksjalsodjuhgiytk;
   private String bkcfwufbsqqnrzzxtod;
   private bylqppvrivjcegolaag.bfxqezogxjgsojjjzvw bdalvgitgwzfoxvpswj;
   private long blhvcizlcbaeseyhyoa;
   private com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv bpezdujbwnhatchftmy;
   private int bxcmzwtescimhyxpjlm;
   private bsjkwhcsboophojdsub.benumylyzzmtucdkghr bkwjkhuwruzwnrmsynf;
   private btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw bwpzofoshymoslchkgz;
   private String bnfiksxhvqhbkefhdec = "Press the bind to calculate one pearl throw";
   private String bgunqpefsatwjsyaxyg;
   private int bruxnzeufbjchjrjvpg = Integer.MIN_VALUE;

   private bylqppvrivjcegolaag() {
      super(
         "PearlStrike",
         "Each bind press tries one waist pearl; attempt numbers always show, Feedback adds analysis",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      throw new UnsupportedOperationException("PearlStrike was removed");
   }

   public static bylqppvrivjcegolaag buotqjgwwzmqrrvmudm() {
      return beuvmklqyigbvnjqfzh;
   }

   public static void bvadtgpruvqrxlsqmkd(String var0) {
      bylqppvrivjcegolaag var1 = beuvmklqyigbvnjqfzh;
      if (var1 != null && var1.bqrawtfpevdwemasdmv.bmwcsftxhkayxvxszyk() && var1.bxlmatrogqhhngijwkl.field_1724 != null && var0 != null) {
         var1.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470(var0), false);
      }
   }

   public static void bxlraztmllphwtpnrkh(String var0) {
      bylqppvrivjcegolaag var1 = beuvmklqyigbvnjqfzh;
      if (var1 != null && var1.bxlmatrogqhhngijwkl.field_1724 != null && var0 != null) {
         try {
            var1.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470(var0), false);
         } catch (RuntimeException var3) {
         }
      }
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return false;
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return false;
   }

   @Override
   public void bkctflqpmnptkckehdv(boolean var1, boolean var2) {
   }

   public void bbwsqhnbxgzxwhfqwew() {
      long var1 = bltvwyjyoacovhekmeu.birqkdxmdcrmeumeazn();
      if (this.bxlmatrogqhhngijwkl.method_18854()
         && !this.bydaecpdhevjeruicpz
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()) {
         if (this.bxinoqzkznlxrsfwpll()) {
            this.bimobfjadcpavqmkrgb("Superseded by a newer physical press");
         }

         this.blhvcizlcbaeseyhyoa = var1;
         this.bfylvpoblkiqrvnhiio = true;

         try {
            this.setEnabled(true);
         } finally {
            this.bfylvpoblkiqrvnhiio = false;
         }
      } else {
         bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(
            var1, false, "Input unavailable or native use is already in progress", this.bqrawtfpevdwemasdmv.bmwcsftxhkayxvxszyk()
         );
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      boolean var1 = this.bfylvpoblkiqrvnhiio;
      this.bfylvpoblkiqrvnhiio = false;
      if (var1 && this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bqiqwgcwfiqfcqiznbm = this.bxlmatrogqhhngijwkl.field_1724;
         this.bsgjhcgcrotdlheiueq = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
         if (this.bqiqwgcwfiqfcqiznbm != null
            && this.bsgjhcgcrotdlheiueq != null
            && this.bssjifcbliuubueddkh != null
            && this.bwvbfhwwkqksqgqhcxa
               .bsxubcxqdnuuobulofm(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bssjifcbliuubueddkh, this.bqiqwgcwfiqfcqiznbm.field_6012)) {
            this.bycvlugqxbgcctbxzqi.bobwzwehhhdsnmvhjhg();
            if (!this.bycvlugqxbgcctbxzqi.bpzotoruksazpirqayu(this.bedcfyfrsffjtekvrji(), this.bkbywhjeernwrivvvnq())) {
               this.bimobfjadcpavqmkrgb("Camera unavailable");
            } else {
               String var2 = this.bnnnoytwcnmxymkltxr();
               if (var2 != null) {
                  this.bimobfjadcpavqmkrgb(var2);
               } else {
                  this.target = this.bhbqzxdcvvkmyqbswvm();
                  if (this.target != null && !this.bwvbfhwwkqksqgqhcxa.bghnyqmsipbfbcztnyh(this.target)) {
                     this.bimobfjadcpavqmkrgb("Target identity unavailable");
                  } else {
                     brtrqdjaojhkiehriqq var3 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
                     if (var3 != null) {
                        var3.boqnikmeyawofemsnxu();
                     }

                     if (!this.bkgeluitqbpurbzsbug()) {
                        this.bimobfjadcpavqmkrgb(this.boeazmtevcrgseuuotw());
                     } else {
                        this.bpgzmiibcpzsgbglcun = bylqppvrivjcegolaag.benumylyzzmtucdkghr.SAMPLE;
                        this.bnfyzpqfcnwrgisclox = this.bqiqwgcwfiqfcqiznbm.field_6012;
                        com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bpmgpfogmmzpjwglhuk();
                        this.bnfiksxhvqhbkefhdec = this.target == null
                           ? "Preparing current-view pearl"
                           : "Calculating " + this.target.method_5477().getString() + " waist intercept";
                     }
                  }
               }
            }
         } else {
            this.bimobfjadcpavqmkrgb("Input unavailable");
         }
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bhexrfkyafohqgfmjum();
   }

   private void bhexrfkyafohqgfmjum() {
      this.bnpljpcmjbfqvzuxwpm("Pearl action cancelled");
      this.bvlhzsoviylguilwldn();
      this.bwvbfhwwkqksqgqhcxa.baslxqtbkepyphpwjjd();
      this.bycvlugqxbgcctbxzqi.bekojfbgwtaepmklxhk();
      this.bpgzmiibcpzsgbglcun = bylqppvrivjcegolaag.benumylyzzmtucdkghr.IDLE;
      this.blinkfsiqasmzxsynbj = false;
      this.bkfltxsnnyyfltopxdw = false;
      this.bwpzofoshymoslchkgz = null;
      this.target = null;
      this.bolbrxnhqeecbvbbrnh = class_1799.field_8037;
      this.bjkmpkumihhcmjvyqmd = null;
      this.bdfsrbfvshksoddmncj = this.bhyjbvmdbusyktsroac = -1;
      this.bfylvpoblkiqrvnhiio = false;
      this.bqiqwgcwfiqfcqiznbm = null;
      this.bsgjhcgcrotdlheiueq = null;
      this.bssjifcbliuubueddkh = null;
      this.bpezdujbwnhatchftmy = null;
      this.bkwjkhuwruzwnrmsynf = null;
      this.bxcmzwtescimhyxpjlm = 0;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      String var1 = this.bxmccfiqvdzqvvncsef();
      if (var1 != null) {
         this.bimobfjadcpavqmkrgb(var1);
      } else {
         this.bnfyzpqfcnwrgisclox = this.bqiqwgcwfiqfcqiznbm.field_6012;
         this.bycvlugqxbgcctbxzqi.brtrqdjaojhkiehriqq(this.bnfyzpqfcnwrgisclox, this.bedcfyfrsffjtekvrji(), this.bkbywhjeernwrivvvnq());
         com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bpmgpfogmmzpjwglhuk();
         if (this.bpgzmiibcpzsgbglcun == bylqppvrivjcegolaag.benumylyzzmtucdkghr.SAMPLE) {
            bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var2 = this.bvvjsfohvxmiundfxqx(
               this.bqiqwgcwfiqfcqiznbm.method_73189(), this.bqiqwgcwfiqfcqiznbm.method_5751()
            );
            if (!this.bkctflqpmnptkckehdv(var2)) {
               return;
            }

            this.bpgzmiibcpzsgbglcun = bylqppvrivjcegolaag.benumylyzzmtucdkghr.AIM;
         }

         if (this.bpgzmiibcpzsgbglcun == bylqppvrivjcegolaag.benumylyzzmtucdkghr.AIM && this.bwpzofoshymoslchkgz != null) {
            if (!bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
               this.bimobfjadcpavqmkrgb("Yielding to another rotation owner");
            } else {
               this.blneyvaqkxgxolstwbd();
               this.bnfiksxhvqhbkefhdec = "Preparing one native pearl use";
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var1) {
      if (!this.bwvbfhwwkqksqgqhcxa.bdqkywrfjwjfpcefuki()) {
         this.bimobfjadcpavqmkrgb("Pearl calculation budget exhausted");
         return false;
      } else {
         bdpykvmljmmlycimotc.bsxubcxqdnuuobulofm var2 = var1 == null ? null : bdpykvmljmmlycimotc.benumylyzzmtucdkghr(var1);
         this.bwpzofoshymoslchkgz = var2 == null ? null : var2.plan();
         this.bolksjalsodjuhgiytk = this.bwpzofoshymoslchkgz != null;
         this.bkcfwufbsqqnrzzxtod = this.bolksjalsodjuhgiytk
            ? "Calculated clear waist route"
            : (var2 == null ? "Current observation best effort" : var2.reason());
         if (this.bwpzofoshymoslchkgz == null) {
            class_1657 var3 = this.bjbuqboszjjecjhwvtr(this.target) ? this.target : null;
            class_243 var4 = this.bqiqwgcwfiqfcqiznbm.method_60478();
            class_243 var5 = new class_243(var4.field_1352, this.bqiqwgcwfiqfcqiznbm.method_24828() ? 0.0 : var4.field_1351, var4.field_1350);
            class_640 var6 = this.bxlmatrogqhhngijwkl.method_1562().method_2871(this.bqiqwgcwfiqfcqiznbm.method_5667());
            double var7 = Math.min(500, var6 == null ? 100 : Math.max(0, var6.method_2959())) / 50.0;
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var9 = befdkyxdvwlsgqbwruu(
               this.bqiqwgcwfiqfcqiznbm.method_73189().method_1031(0.0, this.bqiqwgcwfiqfcqiznbm.method_5751() - 0.1F, 0.0)
            );
            bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv var10 = bjvoniwwlmsgwheisag.bkctflqpmnptkckehdv(
               new bjvoniwwlmsgwheisag.benumylyzzmtucdkghr(
                  var9,
                  befdkyxdvwlsgqbwruu(var5),
                  var3 == null ? null : bvvjsfohvxmiundfxqx(var3.method_5829()),
                  var3 == null ? null : befdkyxdvwlsgqbwruu(var3.method_60478()),
                  var7,
                  var1 == null ? null : var1.future(),
                  this.bedcfyfrsffjtekvrji(),
                  this.bkbywhjeernwrivvvnq()
               )
            );
            this.bwpzofoshymoslchkgz = new btpkmxecjrciiqegmmu.bgwhwihbukxgcmfkmlw(var10.yaw(), var10.pitch(), var10.flightTicks(), var9, List.of(var9), 0.0, 0);
            if (var3 == null) {
               this.bkcfwufbsqqnrzzxtod = "No available duel opponent; current view";
            }
         }

         return true;
      }
   }

   private void blneyvaqkxgxolstwbd() {
      this.bminlslusnmyfwkgmyk = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(this.bwpzofoshymoslchkgz.yaw());
      this.bviurfmbtqwmmbqixyp = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(this.bwpzofoshymoslchkgz.pitch());
      this.blinkfsiqasmzxsynbj = Float.isFinite(this.bminlslusnmyfwkgmyk) && Float.isFinite(this.bviurfmbtqwmmbqixyp);
   }

   @Override
   public void bwuobihozjoggitclih() {
      if (this.bpgzmiibcpzsgbglcun == bylqppvrivjcegolaag.benumylyzzmtucdkghr.AIM && this.bwpzofoshymoslchkgz != null && this.blinkfsiqasmzxsynbj) {
         this.bycvlugqxbgcctbxzqi.brtrqdjaojhkiehriqq(this.bnfyzpqfcnwrgisclox, this.bedcfyfrsffjtekvrji(), this.bkbywhjeernwrivvvnq());
         String var1 = this.bxmccfiqvdzqvvncsef();
         if (var1 != null) {
            this.bimobfjadcpavqmkrgb(var1);
         } else {
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            if (var2 != null && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
               bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx var3 = this.bvvjsfohvxmiundfxqx(
                  this.bqiqwgcwfiqfcqiznbm.method_73189(), this.bqiqwgcwfiqfcqiznbm.method_5751()
               );
               if (this.bwvbfhwwkqksqgqhcxa.bkfdahrdplrmgfkndry() < 2) {
                  if (!this.bkctflqpmnptkckehdv(var3)) {
                     return;
                  }

                  this.blneyvaqkxgxolstwbd();
               }

               if (this.bolksjalsodjuhgiytk
                  && (var3 == null || bdpykvmljmmlycimotc.bkctflqpmnptkckehdv(var3, this.bminlslusnmyfwkgmyk, this.bviurfmbtqwmmbqixyp).plan() == null)) {
                  this.bolksjalsodjuhgiytk = false;
                  this.bkcfwufbsqqnrzzxtod = "Final native aim is best effort";
               }

               if (!this.bazozqypdihimvrxngf()) {
                  this.bimobfjadcpavqmkrgb("Pearl or manual slot changed");
               } else {
                  String var4 = "Native pearl use was unavailable";
                  this.bkfltxsnnyyfltopxdw = true;

                  try (bkaofnzgxkgroplfqym var5 = bkaofnzgxkgroplfqym.bkctflqpmnptkckehdv(this, this.bjkmpkumihhcmjvyqmd)) {
                     if (var5.ready()
                        && this.bhvdvppnlbjgaonttre(this.buaayhobqjvmoubvpzy())
                        && class_1799.method_7973(this.buaayhobqjvmoubvpzy(), this.bolbrxnhqeecbvbbrnh)
                        && this.bwvbfhwwkqksqgqhcxa
                           .bfxqezogxjgsojjjzvw(
                              this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bssjifcbliuubueddkh, this.target, this.bqiqwgcwfiqfcqiznbm.field_6012
                           )) {
                        this.bydaecpdhevjeruicpz = true;
                        bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(
                           this.blhvcizlcbaeseyhyoa,
                           this.bolksjalsodjuhgiytk,
                           this.bkcfwufbsqqnrzzxtod,
                           this.bqiqwgcwfiqfcqiznbm.method_36454(),
                           this.bqiqwgcwfiqfcqiznbm.method_36455()
                        );
                        bltvwyjyoacovhekmeu.bjqlglmjxmipccyptea(this.blhvcizlcbaeseyhyoa);
                        boolean var7 = false;
                        bdouxrpiozhfqfxdiem.bkctflqpmnptkckehdv var8 = bdouxrpiozhfqfxdiem.bgsqklnbowfskghjmzy();

                        class_1269 var6;
                        try {
                           var6 = this.bxlmatrogqhhngijwkl.field_1761.method_2919(this.bqiqwgcwfiqfcqiznbm, this.bjkmpkumihhcmjvyqmd);
                           var7 = true;
                           if (this.sameContext()) {
                              this.bdalvgitgwzfoxvpswj = new bylqppvrivjcegolaag.bfxqezogxjgsojjjzvw(
                                 this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bssjifcbliuubueddkh, var8 == null ? -1L : var8.sequence()
                              );
                           }
                        } finally {
                           if (var7) {
                              var5.beppmhnazakghhpwses();
                           }
                        }

                        if (var6 instanceof class_9860) {
                           bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(
                              this.blhvcizlcbaeseyhyoa,
                              this.bqiqwgcwfiqfcqiznbm,
                              this.bsgjhcgcrotdlheiueq,
                              this.bssjifcbliuubueddkh,
                              this.bjbuqboszjjecjhwvtr(this.target) ? this.target : null,
                              this.bkwjkhuwruzwnrmsynf,
                              this.bpezdujbwnhatchftmy,
                              this.bqiqwgcwfiqfcqiznbm.field_6012,
                              this.bxcmzwtescimhyxpjlm,
                              this.bqrawtfpevdwemasdmv.bmwcsftxhkayxvxszyk()
                           );
                           this.blhvcizlcbaeseyhyoa = 0L;
                        }

                        if (var6 instanceof class_9860 var9 && var9.comp_2909() == class_9861.field_52427) {
                           this.bqiqwgcwfiqfcqiznbm.method_6104(this.bjkmpkumihhcmjvyqmd);
                        }

                        var4 = var6 instanceof class_9860 ? "Native pearl use accepted; observing waist intercept" : "Native pearl use rejected";
                     }
                  } catch (RuntimeException var24) {
                     var4 = "Native pearl attempt stopped";
                  } finally {
                     this.bkfltxsnnyyfltopxdw = false;
                     this.bydaecpdhevjeruicpz = false;
                     this.bvlhzsoviylguilwldn();
                     this.bimobfjadcpavqmkrgb(var4);
                  }
               }
            }
         }
      }
   }

   public boolean bfatqxrsgwaxcpapxre() {
      return this.blnkycjhotsdbmeggss()
         && this.bwvbfhwwkqksqgqhcxa.active()
         && this.sameContext()
         && this.bpgzmiibcpzsgbglcun != bylqppvrivjcegolaag.benumylyzzmtucdkghr.IDLE;
   }

   public boolean bagwytfhleawkxnkliu() {
      return this.bfatqxrsgwaxcpapxre() && this.bjkmpkumihhcmjvyqmd == class_1268.field_5808;
   }

   public void bvgvjwjtkdzfjrbbbsd() {
      if (this.bfatqxrsgwaxcpapxre()) {
         this.bimobfjadcpavqmkrgb("Yielding to healing");
      }
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      this.blmbclkzocstjvrqigb();
      return this.bfatqxrsgwaxcpapxre() && this.bpgzmiibcpzsgbglcun == bylqppvrivjcegolaag.benumylyzzmtucdkghr.AIM && this.bwpzofoshymoslchkgz != null
         || this.bbdkopomyxfqgdiyzeu();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 29;
   }

   @Override
   public btaomodwytqnozbssan bhzfnyqukgwuzvpwkpy() {
      return this.bfnsuzvcsbyccduijpu() ? this : null;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bokmuatvkkcujorshaq() && (this.blinkfsiqasmzxsynbj || this.bbdkopomyxfqgdiyzeu());
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      this.blmbclkzocstjvrqigb();
      return this.bkfltxsnnyyfltopxdw ? this.bminlslusnmyfwkgmyk : this.physicalYaw();
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      this.blmbclkzocstjvrqigb();
      return this.bkfltxsnnyyfltopxdw ? this.bviurfmbtqwmmbqixyp : this.bxlvoogdfotthcfybyp();
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return this.bhsjrhnqjzlkchufiwx();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   @Override
   public boolean bdgvtigfgiazuracmya() {
      if (this.bfatqxrsgwaxcpapxre()
         && this.bpgzmiibcpzsgbglcun == bylqppvrivjcegolaag.benumylyzzmtucdkghr.AIM
         && this.blinkfsiqasmzxsynbj
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() == this.bssjifcbliuubueddkh
         && !this.bqiqwgcwfiqfcqiznbm.method_6115()
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && this.bwvbfhwwkqksqgqhcxa
            .benumylyzzmtucdkghr(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bssjifcbliuubueddkh, this.target, this.bqiqwgcwfiqfcqiznbm.field_6012)
         && this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() == this.bhyjbvmdbusyktsroac) {
         com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq.blhftfkoyvpmlpiwwnd();
         if (var1 != null && var1.bddgyvvhbsumknsavhh()) {
            return false;
         } else {
            class_1799 var2 = this.buaayhobqjvmoubvpzy();
            return this.bhvdvppnlbjgaonttre(var2) && class_1799.method_7973(var2, this.bolbrxnhqeecbvbbrnh);
         }
      } else {
         return false;
      }
   }

   private String bnnnoytwcnmxymkltxr() {
      if (!this.sameContext() || this.bxlmatrogqhhngijwkl.field_1761 == null) {
         return "No live player connection";
      } else if (this.bxlmatrogqhhngijwkl.field_1755 != null
         || !this.bxlmatrogqhhngijwkl.method_1569()
         || !this.bqiqwgcwfiqfcqiznbm.method_5805()
         || this.bqiqwgcwfiqfcqiznbm.method_7325()) {
         return "Input unavailable";
      } else if (this.bqiqwgcwfiqfcqiznbm.method_6115()) {
         return "Yielding to active item use";
      } else if (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
         return "Waiting for native packet delivery";
      } else {
         com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq.blhftfkoyvpmlpiwwnd();
         if (var1 != null && var1.bddgyvvhbsumknsavhh()) {
            return "Yielding to wind-charge jump";
         } else {
            com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var2 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
            com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var3 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
            if ((var2 == null || !var2.blnkycjhotsdbmeggss()) && (var3 == null || !var3.bzczwtgioeqvyxrgpkr())) {
               com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var4 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
               if (var4 != null && var4.bagwytfhleawkxnkliu()) {
                  return "Yielding to totem action";
               } else {
                  bsnsgoscledcgljnroo var5 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
                  if (var5 == null || !var5.blnkycjhotsdbmeggss() || !var5.buwzispvqkjblldhina() && !var5.bokmuatvkkcujorshaq()) {
                     bdmvtagzavpyabgrtov var6 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
                     if (var6 != null && var6.bfatqxrsgwaxcpapxre()) {
                        return "Another pearl action is active";
                     } else {
                        bvdpwmeksstpuskuqac var7 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
                        if (var7 != null && var7.bfatqxrsgwaxcpapxre()) {
                           return "Another pearl dive is active";
                        } else {
                           bwyxqucrouvbvtureoc var8 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
                           btaomodwytqnozbssan var9 = btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo();
                           bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw var10 = bnytkrackcmtpdcpful.bkctflqpmnptkckehdv(
                              this,
                              this.bhsjrhnqjzlkchufiwx(),
                              var8 == null ? null : new bnytkrackcmtpdcpful.benumylyzzmtucdkghr(var8, var8.bhsjrhnqjzlkchufiwx()),
                              var9 == null ? null : new bnytkrackcmtpdcpful.benumylyzzmtucdkghr(var9, var9.bpgdohrmawfvejvhjpy()),
                              new bnytkrackcmtpdcpful.bkctflqpmnptkckehdv(
                                 false,
                                 bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs(),
                                 bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                                    this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bqiqwgcwfiqfcqiznbm.field_6012
                                 ),
                                 barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp() || brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk()
                              )
                           );
                           return var10 == bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.ALLOW ? null : "Yielding to another native action";
                        }
                     }
                  } else {
                     return "Yielding to healing";
                  }
               }
            } else {
               return "Camera owned by another module";
            }
         }
      }
   }

   private String bxmccfiqvdzqvvncsef() {
      if (!this.sameContext()) {
         return "Player, world, or connection changed";
      } else if (!this.bwvbfhwwkqksqgqhcxa
         .benumylyzzmtucdkghr(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bssjifcbliuubueddkh, this.target, this.bqiqwgcwfiqfcqiznbm.field_6012)) {
         return "Pearl attempt timed out";
      } else {
         String var1 = this.bnnnoytwcnmxymkltxr();
         if (var1 != null) {
            return var1;
         } else if (this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() != this.bhyjbvmdbusyktsroac) {
            return "Manual slot change cancelled the pearl";
         } else if (this.buaayhobqjvmoubvpzy().method_31574(class_1802.field_8634)
            && this.bqiqwgcwfiqfcqiznbm.method_7357().method_7904(this.buaayhobqjvmoubvpzy())) {
            return "Pearl is on cooldown";
         } else {
            return this.bhvdvppnlbjgaonttre(this.buaayhobqjvmoubvpzy()) && class_1799.method_7973(this.buaayhobqjvmoubvpzy(), this.bolbrxnhqeecbvbbrnh)
               ? null
               : "Pearl changed or is unavailable";
         }
      }
   }

   private boolean sameContext() {
      return this.bqiqwgcwfiqfcqiznbm != null
         && this.bsgjhcgcrotdlheiueq != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bqiqwgcwfiqfcqiznbm
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bsgjhcgcrotdlheiueq
         && this.bssjifcbliuubueddkh != null
         && this.bxlmatrogqhhngijwkl.method_1562() == this.bssjifcbliuubueddkh;
   }

   private void blmbclkzocstjvrqigb() {
      bylqppvrivjcegolaag.bfxqezogxjgsojjjzvw var1 = this.bdalvgitgwzfoxvpswj;
      if (var1 != null && this.bxlmatrogqhhngijwkl.method_18854()) {
         if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
            && this.bxlmatrogqhhngijwkl.field_1724 == var1.player()
            && this.bxlmatrogqhhngijwkl.field_1687 == var1.level()
            && this.bxlmatrogqhhngijwkl.method_1562() == var1.connection()) {
            bdouxrpiozhfqfxdiem.bkctflqpmnptkckehdv var2 = bdouxrpiozhfqfxdiem.bgsqklnbowfskghjmzy();
            if (var2 != null
               && var2.sequence() > var1.afterMove()
               && var2.player() == var1.player()
               && var2.level() == var1.level()
               && var2.connection() == this.bxlmatrogqhhngijwkl.method_1562().method_48296()
               && var2.pose() != null
               && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == var2.pose()
               && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
               float var3 = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(this.physicalYaw());
               float var4 = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(this.bxlvoogdfotthcfybyp());
               if (bdouxrpiozhfqfxdiem.bhvdvppnlbjgaonttre(var3, var4)
                  && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                     var2.pose(),
                     var2.connection(),
                     var1.player(),
                     var1.level(),
                     var1.player().method_23317(),
                     var1.player().method_23318(),
                     var1.player().method_23321(),
                     var1.player().method_5751()
                  )) {
                  this.bdalvgitgwzfoxvpswj = null;
               }
            }
         } else {
            this.bdalvgitgwzfoxvpswj = null;
         }
      }
   }

   private boolean bbdkopomyxfqgdiyzeu() {
      if (this.bdalvgitgwzfoxvpswj != null
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bdalvgitgwzfoxvpswj.player()
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bdalvgitgwzfoxvpswj.level()
         && this.bxlmatrogqhhngijwkl.method_1562() == this.bdalvgitgwzfoxvpswj.connection()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
         com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
         bsnsgoscledcgljnroo var2 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var3 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var4 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
         return (var1 == null || !var1.bagwytfhleawkxnkliu())
            && (var2 == null || !var2.buwzispvqkjblldhina())
            && (var3 == null || !var3.blnkycjhotsdbmeggss())
            && (var4 == null || !var4.bzczwtgioeqvyxrgpkr())
            && !barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()
            && !brtrqdjaojhkiehriqq.bvyofmnwozeeismxipk()
            && Float.isFinite(this.physicalYaw())
            && Float.isFinite(this.bxlvoogdfotthcfybyp());
      } else {
         return false;
      }
   }

   private float physicalYaw() {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()
         ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji()
         : (this.bxlmatrogqhhngijwkl.field_1724 == null ? 0.0F : this.bxlmatrogqhhngijwkl.field_1724.method_36454());
   }

   private float bxlvoogdfotthcfybyp() {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()
         ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq()
         : (this.bxlmatrogqhhngijwkl.field_1724 == null ? 0.0F : this.bxlmatrogqhhngijwkl.field_1724.method_36455());
   }

   private boolean bkgeluitqbpurbzsbug() {
      this.bhyjbvmdbusyktsroac = this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532();
      this.bdfsrbfvshksoddmncj = this.bhyjbvmdbusyktsroac;
      if (this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_6047())) {
         this.bjkmpkumihhcmjvyqmd = class_1268.field_5808;
      } else if (this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_6079())) {
         this.bjkmpkumihhcmjvyqmd = class_1268.field_5810;
      } else if (this.bhnbaosukqadfsjtfeg.bmwcsftxhkayxvxszyk()) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (this.bhvdvppnlbjgaonttre(this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var1))) {
               this.bdfsrbfvshksoddmncj = var1;
               this.bjkmpkumihhcmjvyqmd = class_1268.field_5808;
               break;
            }
         }
      }

      if (this.bjkmpkumihhcmjvyqmd == null) {
         return false;
      } else {
         this.bolbrxnhqeecbvbbrnh = this.buaayhobqjvmoubvpzy().method_7972();
         return this.bhvdvppnlbjgaonttre(this.bolbrxnhqeecbvbbrnh);
      }
   }

   private class_1799 buaayhobqjvmoubvpzy() {
      if (this.bqiqwgcwfiqfcqiznbm == null) {
         return class_1799.field_8037;
      } else {
         return this.bjkmpkumihhcmjvyqmd == class_1268.field_5810
            ? this.bqiqwgcwfiqfcqiznbm.method_6079()
            : (
               this.bdfsrbfvshksoddmncj >= 0 && this.bdfsrbfvshksoddmncj < 9
                  ? this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(this.bdfsrbfvshksoddmncj)
                  : class_1799.field_8037
            );
      }
   }

   private boolean bhvdvppnlbjgaonttre(class_1799 var1) {
      return this.bqiqwgcwfiqfcqiznbm != null && var1.method_31574(class_1802.field_8634) && !this.bqiqwgcwfiqfcqiznbm.method_7357().method_7904(var1);
   }

   private String boeazmtevcrgseuuotw() {
      boolean var1 = false;

      for (int var2 = -1; var2 < 9; var2++) {
         class_1799 var3 = var2 < 0 ? this.bqiqwgcwfiqfcqiznbm.method_6079() : this.bqiqwgcwfiqfcqiznbm.method_31548().method_5438(var2);
         if (var3.method_31574(class_1802.field_8634)) {
            if (this.bqiqwgcwfiqfcqiznbm.method_7357().method_7904(var3)) {
               return "Pearl is on cooldown";
            }

            var1 = true;
         }
      }

      return var1 ? "Select a pearl or enable Auto Hotbar Pearl" : "No pearl in hand or hotbar";
   }

   private boolean bazozqypdihimvrxngf() {
      if (this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() == this.bhyjbvmdbusyktsroac
         && this.bhvdvppnlbjgaonttre(this.buaayhobqjvmoubvpzy())
         && class_1799.method_7973(this.buaayhobqjvmoubvpzy(), this.bolbrxnhqeecbvbbrnh)) {
         if (this.bjkmpkumihhcmjvyqmd == class_1268.field_5808) {
            this.byopkihvgfjhyjhakux
               .bfxqezogxjgsojjjzvw(this.bqiqwgcwfiqfcqiznbm, this.bsgjhcgcrotdlheiueq, this.bhyjbvmdbusyktsroac, this.bdfsrbfvshksoddmncj);
            this.bqiqwgcwfiqfcqiznbm.method_31548().method_61496(this.bdfsrbfvshksoddmncj);
            this.bhyjbvmdbusyktsroac = this.bdfsrbfvshksoddmncj;
         }

         return true;
      } else {
         return false;
      }
   }

   private void bvlhzsoviylguilwldn() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      int var2 = this.byopkihvgfjhyjhakux.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
      if (this.sameContext() && var2 >= 0) {
         this.bqiqwgcwfiqfcqiznbm.method_31548().method_61496(var2);
      }
   }

   private boolean bjbuqboszjjecjhwvtr(class_1657 var1) {
      return var1 != null
         && var1 != this.bqiqwgcwfiqfcqiznbm
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && this.bsgjhcgcrotdlheiueq.method_8469(var1.method_5628()) == var1
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
         && this.bqiqwgcwfiqfcqiznbm.method_5858(var1) <= this.bnpeyosajmbavxgvrlw.bhjfvyxsgudcgswdbor() * this.bnpeyosajmbavxgvrlw.bhjfvyxsgudcgswdbor();
   }

   private class_1657 bhbqzxdcvvkmyqbswvm() {
      class_1657 var1 = null;
      double var2 = Double.POSITIVE_INFINITY;

      for (class_1657 var5 : this.bsgjhcgcrotdlheiueq.method_18456()) {
         if (this.bjbuqboszjjecjhwvtr(var5)) {
            class_243 var6 = var5.method_73189().method_1020(this.bqiqwgcwfiqfcqiznbm.method_73189());
            double var7 = Math.toDegrees(Math.atan2(-var6.field_1352, var6.field_1350));
            double var9 = bgtrrkxcduceepwytlp.bkctflqpmnptkckehdv(
               this.bqiqwgcwfiqfcqiznbm.method_5858(var5),
               var6.field_1351,
               class_3532.method_15393((float)var7 - this.bedcfyfrsffjtekvrji()),
               false,
               this.bxlmatrogqhhngijwkl.field_1692 == var5
            );
            if (var9 < var2 || var9 == var2 && (var1 == null || var5.method_5628() < var1.method_5628())) {
               var2 = var9;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx bvvjsfohvxmiundfxqx(class_243 var1, double var2) {
      if (this.sameContext() && Double.isFinite(var2) && !(var2 < 0.0)) {
         this.bpezdujbwnhatchftmy = null;
         this.bxcmzwtescimhyxpjlm = 0;
         this.bkwjkhuwruzwnrmsynf = bltvwyjyoacovhekmeu.bekojfbgwtaepmklxhk(this.bjbuqboszjjecjhwvtr(this.target) ? this.target : null);
         if (!this.bjbuqboszjjecjhwvtr(this.target)) {
            return null;
         } else {
            final com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4 = com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bmxhdmsyyewusypwexs(
               this.target
            );
            if (var4 != null && com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var4) && var4.usable()) {
               int var5 = this.bqiqwgcwfiqfcqiznbm.field_6012 - var4.observedTick();
               class_640 var6 = this.bxlmatrogqhhngijwkl.method_1562().method_2871(this.bqiqwgcwfiqfcqiznbm.method_5667());
               final double var7 = bdpykvmljmmlycimotc.bhchzcpptyvoksmewkr(var5, var6 == null ? 100.0 : Math.max(0, var6.method_2959()));
               if (!Double.isFinite(var7)) {
                  return null;
               } else {
                  final bsjkwhcsboophojdsub.benumylyzzmtucdkghr var9 = bltvwyjyoacovhekmeu.bekojfbgwtaepmklxhk(this.target);
                  this.bpezdujbwnhatchftmy = var4;
                  this.bxcmzwtescimhyxpjlm = var5;
                  this.bkwjkhuwruzwnrmsynf = var9;
                  btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx var10 = new btpkmxecjrciiqegmmu.bvvjsfohvxmiundfxqx() {
                     @Override
                     public btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bdyoawrbljahdmcyqqi(double var1) {
                        btpkmxecjrciiqegmmu.benumylyzzmtucdkghr var3 = bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(var4.buyqnnfipfccvsmjvwp(var7 + var1));
                        if (var3 == null) {
                           return null;
                        } else {
                           bsjkwhcsboophojdsub.bvgzgwrclrwtmyyzdmz var4x = bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(var9, Math.min(40.0, var7 + var1));
                           return new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(
                              var3.minX() + var4x.x(),
                              var3.minY() + var4x.y(),
                              var3.minZ() + var4x.z(),
                              var3.maxX() + var4x.x(),
                              var3.maxY() + var4x.y(),
                              var3.maxZ() + var4x.z()
                           );
                        }
                     }

                     @Override
                     public btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz bzkstwxwvmfnbzwwxya(double var1) {
                        com.bulletclient.client.util.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var3 = var4.uncertaintyAt(var7 + var1);
                        return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var3.x(), var3.y(), var3.z());
                     }
                  };
                  class_243 var11 = this.bqiqwgcwfiqfcqiznbm.method_60478();
                  class_243 var12 = new class_243(var11.field_1352, this.bqiqwgcwfiqfcqiznbm.method_24828() ? 0.0 : var11.field_1351, var11.field_1350);
                  return new bdpykvmljmmlycimotc.bvvjsfohvxmiundfxqx(
                     befdkyxdvwlsgqbwruu(var1.method_1031(0.0, var2 - 0.1F, 0.0)),
                     befdkyxdvwlsgqbwruu(var12),
                     var10,
                     this.bsvrofljygtsnpdtfdc(),
                     var4.confidence()
                  );
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private btpkmxecjrciiqegmmu.bssjifcbliuubueddkh bsvrofljygtsnpdtfdc() {
      final ArrayList var1 = new ArrayList();
      final boolean var2 = false;

      for (class_1297 var4 : this.bsgjhcgcrotdlheiueq.method_18112()) {
         if (var4 != this.bqiqwgcwfiqfcqiznbm && var4 != this.target && !var4.method_31481() && var4.method_49108()) {
            if (var1.size() == 48) {
               var2 = true;
               break;
            }

            var1.add(new bylqppvrivjcegolaag.bkctflqpmnptkckehdv(var4.method_5829(), var4.method_60478()));
         }
      }

      final class_238 var6 = this.bqiqwgcwfiqfcqiznbm.method_5829();
      final class_243 var5 = this.bqiqwgcwfiqfcqiznbm.method_60478();
      return new btpkmxecjrciiqegmmu.bssjifcbliuubueddkh() {
         @Override
         public double bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1x, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2x, int var3) {
            class_243 var4x = bylqppvrivjcegolaag.bkctflqpmnptkckehdv(var1x);
            class_243 var5x = bylqppvrivjcegolaag.bkctflqpmnptkckehdv(var2x);
            if (!var2 && bylqppvrivjcegolaag.this.bsxubcxqdnuuobulofm(var4x, var5x)) {
               class_3965 var6x = bylqppvrivjcegolaag.this.bsgjhcgcrotdlheiueq
                  .method_17742(new class_3959(var4x, var5x, class_3960.field_17558, class_242.field_1348, bylqppvrivjcegolaag.this.bqiqwgcwfiqfcqiznbm));
               double var7 = var5x.method_1020(var4x).method_1033();
               double var9 = var6x.method_17783() == class_240.field_1333
                  ? -1.0
                  : (var7 <= 1.0E-8 ? 0.0 : class_3532.method_15350(var6x.method_17784().method_1022(var4x) / var7, 0.0, 1.0));

               for (bylqppvrivjcegolaag.bkctflqpmnptkckehdv var12 : var1) {
                  double var13 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(
                     var1x,
                     var2x,
                     bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(var12.box.method_997(var12.movement.method_1021(var3)))
                        .inflate(btpkmxecjrciiqegmmu.bqrxejadqphhzhnpirb(var3))
                  );
                  if (var13 >= 0.0 && (var9 < 0.0 || var13 < var9)) {
                     var9 = var13;
                  }
               }

               return var9;
            } else {
               return 0.0;
            }
         }

         @Override
         public boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1x) {
            class_2338 var2x = class_2338.method_49637(var1x.x(), var1x.y(), var1x.z());
            return bylqppvrivjcegolaag.this.bsgjhcgcrotdlheiueq.method_22340(var2x)
               && bylqppvrivjcegolaag.this.bsgjhcgcrotdlheiueq.method_8316(var2x).method_15767(class_3486.field_15517);
         }

         @Override
         public btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bhxqotgssmnhsolyerz(double var1x) {
            return bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(var6.method_997(var5.method_1021(var1x)));
         }
      };
   }

   private boolean bsxubcxqdnuuobulofm(class_243 var1, class_243 var2) {
      if (this.bsgjhcgcrotdlheiueq.method_8621().method_61115(var1) && this.bsgjhcgcrotdlheiueq.method_8621().method_61115(var2)) {
         int var3 = Math.max(1, (int)Math.ceil(var1.method_1022(var2) * 2.0));
         if (var3 > 32) {
            return false;
         } else {
            for (int var4 = 0; var4 <= var3; var4++) {
               if (!this.bsgjhcgcrotdlheiueq.method_22340(class_2338.method_49638(var1.method_1019(var2.method_1020(var1).method_1021((double)var4 / var3))))) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private float bedcfyfrsffjtekvrji() {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() : this.bqiqwgcwfiqfcqiznbm.method_36454();
   }

   private float bkbywhjeernwrivvvnq() {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq() : this.bqiqwgcwfiqfcqiznbm.method_36455();
   }

   private void bimobfjadcpavqmkrgb(String var1) {
      this.bnpljpcmjbfqvzuxwpm(var1);
      this.bnfiksxhvqhbkefhdec = var1;
      if (this.bqrawtfpevdwemasdmv.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         int var2 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         if (!var1.equals(this.bgunqpefsatwjsyaxyg) || var2 < this.bruxnzeufbjchjrjvpg || (long)var2 - this.bruxnzeufbjchjrjvpg >= 40L) {
            this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[PearlStrike] " + var1), false);
            this.bgunqpefsatwjsyaxyg = var1;
            this.bruxnzeufbjchjrjvpg = var2;
         }
      }

      if (this.bxinoqzkznlxrsfwpll()) {
         this.setEnabled(false);
      } else {
         this.bhexrfkyafohqgfmjum();
      }
   }

   private void bnpljpcmjbfqvzuxwpm(String var1) {
      if (this.blhvcizlcbaeseyhyoa != 0L) {
         bltvwyjyoacovhekmeu.bkctflqpmnptkckehdv(
            this.blhvcizlcbaeseyhyoa, var1 != null && var1.startsWith("No clear "), var1, this.bqrawtfpevdwemasdmv.bmwcsftxhkayxvxszyk()
         );
         this.blhvcizlcbaeseyhyoa = 0L;
      }
   }

   private static btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz befdkyxdvwlsgqbwruu(class_243 var0) {
      return new btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private static class_243 bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0) {
      return new class_243(var0.x(), var0.y(), var0.z());
   }

   private static btpkmxecjrciiqegmmu.benumylyzzmtucdkghr bvvjsfohvxmiundfxqx(class_238 var0) {
      return var0 == null
         ? null
         : new btpkmxecjrciiqegmmu.benumylyzzmtucdkghr(var0.field_1323, var0.field_1322, var0.field_1321, var0.field_1320, var0.field_1325, var0.field_1324);
   }

   private static enum benumylyzzmtucdkghr {
      IDLE,
      SAMPLE,
      AIM;
   }

   private record bfxqezogxjgsojjjzvw(class_746 player, class_638 level, Object connection, long afterMove) {
   }

   private record bkctflqpmnptkckehdv(class_238 box, class_243 movement) {
   }
}
