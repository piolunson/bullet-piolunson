package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbavkrqgdspgwpuplyz;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bitjjyqwkvwrmqanhyo;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkmmzepuxmyrrxkhvvj;
import com.bulletclient.client.util.blcsokaikwksabgyjem;
import com.bulletclient.client.util.bmxdhxivyrbvwxcfvtr;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.bqkqvgrdkneczhplnqo;
import com.bulletclient.client.util.bqrxejadqphhzhnpirb;
import com.bulletclient.client.util.bqyxddazzmwxujpdztu;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bstanxjapjwmvqeufmk;
import com.bulletclient.client.util.bttxujkepyvlfukbpxd;
import com.bulletclient.client.util.buwpotudoctfmwsyugj;
import com.bulletclient.client.util.bvxgpcudsjjbvrwneum;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bwijabzmdztepdtymmn;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import com.bulletclient.client.util.byrhbkmhkngaviokuyx;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1268;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1511;
import net.minecraft.class_1661;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5134;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class bxdqzobyltkxlokvcvp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static final double bezwsnbookdsrpmluqu = 3.0;
   private static final int blzgqqrlvphilzmqdaf = 60;
   private static final int bhutnwxorenfsbvvtql = 4;
   private static final int busrxtosthsmjhzrmoj = 10;
   private static bxdqzobyltkxlokvcvp bxnkvxifdrrhhyxntfa;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsfnvtuvbxcgnmppgge = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bzbprfrbqpvywvyrkfz = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Auto", "Auto", "Hold Crystal", "Hold Button")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buzmzbritlakcjijnsv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Protect Friends", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbpbiajtyhhsivpmbji = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Friend Damage", 2.0, 0.0, 20.0, false, 0.5),
      () -> this.buzmzbritlakcjijnsv.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwxlpjadyuiegcacrvc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Anti Weakness", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqqbhchtoracerogkaj = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Action Delay", "Randomize", "Randomize", "Off")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcwxwcemsvrwqjpmhvr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Action Delay Min ms", 0.1, 0.0, 2000.0, false, 0.1),
      () -> this.bqqbhchtoracerogkaj.bzasaihdbjxonxhsoky("Randomize")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzhdjvdgoygypogyfil = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Action Delay Max ms", 0.8, 0.0, 2000.0, false, 0.1),
      () -> this.bqqbhchtoracerogkaj.bzasaihdbjxonxhsoky("Randomize")
   );
   private final bmxdhxivyrbvwxcfvtr bsuhueidnuktzayauev = new bmxdhxivyrbvwxcfvtr();
   private final Random bpsxlclqvopdquqblhi = new Random();
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfkclptrpfnxsrgryap = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fast Response", true)
   );
   private final bstanxjapjwmvqeufmk bqbqytwhfhsncymkzdz = this.add(new bstanxjapjwmvqeufmk());
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcwslbeynphhgsbtutj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause On Use", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbzzhrjaquwmebajxfo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause On Mine", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhscxcnhuckuqvrxczf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btruvfewodgiwgnkxeh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Crystal FOV", 30.0, 20.0, 360.0, true)
   );
   private final bbavkrqgdspgwpuplyz bdlddqefqscdvdyzotl = new bbavkrqgdspgwpuplyz(this);
   private int bgiculmmcqkrtritkka = Integer.MIN_VALUE;
   private int bzxchjszyjvfeujnfpk = Integer.MIN_VALUE;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsqhuzyfopczerqmpuy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 3.0, 1.0, 3.0, false, 0.1)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbkmdplailwqmjxjerb = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("ShapeMode", "Both", "Both", "Lines", "Sides", "None")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bdbiszdubeynnwxpfec = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("LineColor", 1.0F, 0.2F, 0.2F)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjbqqgycqyetyhngvrt = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("SideColor", 1.0F, 0.2F, 0.2F)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bipiouthhryhqrnppwe = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false)
   );
   private final bqrxejadqphhzhnpirb bkhagsltmvswkivgema = new bqrxejadqphhzhnpirb();
   private class_2338 bpuucidfnsuqqjxxocg;
   private int bgilgbzwzvrovmfnscc;
   private class_1268 blfyxynyhrtklpsjyij;
   private int bhostvwrsflqiqasijc = -1;
   private boolean bjyomqpfqavgckvahtg;
   private final bttxujkepyvlfukbpxd bmhcbnwjheuwzovigba = new bttxujkepyvlfukbpxd();
   private final bwijabzmdztepdtymmn btiplpmbfpzkkuvznqs = new bwijabzmdztepdtymmn();
   private final bitjjyqwkvwrmqanhyo boabuwsjxbzwgwwrdrs = new bitjjyqwkvwrmqanhyo();
   private final blcsokaikwksabgyjem bzwxwpnxgpjicwsakxj = new blcsokaikwksabgyjem();
   private class_1799 butoovqapujdczjmleb = class_1799.field_8037;
   private class_1799 bibrkvywtdjdxxlreku = class_1799.field_8037;
   private class_1799 bpiyjlqzrzyppghhxxb = class_1799.field_8037;
   private class_1268 bzkhjchhskszstawgtt;
   private boolean bcemeziuyorqivhyjyj;
   private boolean bgqeaujfdtyhgpfyllc;
   private double bxlboncnuxkvhabkknq;
   private double bngpubgylysrzmrqmtt = Double.NaN;
   private long bpryjopyvijrehzwtjj;
   private long bhckbifcnvrruzcpsvm;
   private Object btnjsdbyfhklzbboygu;
   private int buvohddzxiujpifcbhd = Integer.MIN_VALUE;
   private String bwwqpvttbiuxascwqzs;
   private float bpbckjnjkmjpfubpxwx;
   private float bqmydyyvhqqepkjvrfx;
   private boolean bscjxglzhldnogbwkci;
   private class_2338 bbvsepohjkhaaynmsvt;
   private int bybkwuyttaooplvwsla;
   private Object brrtufkqopvfwrapssa;
   private Object bcsayptmquteobpkgqc;

   public bxdqzobyltkxlokvcvp() {
      super(
         "AutoCrystal",
         "Point at obsidian to place and break crystals: Auto, Hold Crystal or Hold Button",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bxnkvxifdrrhhyxntfa = this;
      this.bqqbhchtoracerogkaj.bsyfbbcmziiejvzepzp(true);
      this.bcwxwcemsvrwqjpmhvr.bsyfbbcmziiejvzepzp(true);
      this.bzhdjvdgoygypogyfil.bsyfbbcmziiejvzepzp(true);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : new com.bulletclient.client.module.setting.bssjifcbliuubueddkh[]{
         this.bbkmdplailwqmjxjerb, this.bdbiszdubeynnwxpfec, this.bjbqqgycqyetyhngvrt, this.bipiouthhryhqrnppwe
      }) {
         var4.bfxqezogxjgsojjjzvw(() -> true);
      }
   }

   public static bxdqzobyltkxlokvcvp bscferwjwnntxpnxsfr() {
      return bxnkvxifdrrhhyxntfa;
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return "CrystalAura";
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return this.bzbprfrbqpvywvyrkfz.bzasaihdbjxonxhsoky("Hold Button");
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return false;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      boolean var2 = this.bskzrjfcvtzugwlbewp()
         && this.brrtufkqopvfwrapssa == this.bxlmatrogqhhngijwkl.field_1724
         && this.bcsayptmquteobpkgqc == this.bxlmatrogqhhngijwkl.field_1687
         && (this.bxlmatrogqhhngijwkl.field_1755 != null || !this.bxlmatrogqhhngijwkl.method_1569() || var1 != null && var1.bagwytfhleawkxnkliu());
      if (var2) {
         this.bzitpgrvboibwjmujdx();
      }

      this.bfnjbzeudlnnsribgcz();
      if (!var2) {
         this.bvpngsizhknutdzafhd();
         this.bmhcbnwjheuwzovigba.bobwzwehhhdsnmvhjhg();
         this.bsuhueidnuktzayauev.bobwzwehhhdsnmvhjhg();
      }

      this.biqhvdvhpxozvkromwd();
      this.bbvsepohjkhaaynmsvt = null;
      this.bybkwuyttaooplvwsla = 0;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bgiculmmcqkrtritkka = Integer.MIN_VALUE;
      if (this.brrtufkqopvfwrapssa != this.bxlmatrogqhhngijwkl.field_1724 || this.bcsayptmquteobpkgqc != this.bxlmatrogqhhngijwkl.field_1687) {
         this.boabuwsjxbzwgwwrdrs.bupjcdexpmkvgzzrtxp();
         this.bdcpycwkyrtzujohmog();
         this.bpiyjlqzrzyppghhxxb = class_1799.field_8037;
         this.btnjsdbyfhklzbboygu = null;
         this.bvpngsizhknutdzafhd();
         this.bkhagsltmvswkivgema.bobwzwehhhdsnmvhjhg();
         this.bmhcbnwjheuwzovigba.bobwzwehhhdsnmvhjhg();
         this.bsuhueidnuktzayauev.bobwzwehhhdsnmvhjhg();
         this.bbvsepohjkhaaynmsvt = null;
         this.bybkwuyttaooplvwsla = 0;
         this.brrtufkqopvfwrapssa = this.bxlmatrogqhhngijwkl.field_1724;
         this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
      }

      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1761 != null) {
         if (!this.bzbprfrbqpvywvyrkfz.bftnhtyrririhlmzfns().equals(this.bwwqpvttbiuxascwqzs)) {
            this.bfnjbzeudlnnsribgcz();
            this.bvpngsizhknutdzafhd();
            this.bmhcbnwjheuwzovigba.bobwzwehhhdsnmvhjhg();
            this.bsuhueidnuktzayauev.bobwzwehhhdsnmvhjhg();
            this.bwwqpvttbiuxascwqzs = this.bzbprfrbqpvywvyrkfz.bftnhtyrririhlmzfns();
         }

         byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv var1 = this.bxpynxggjpowgzpmxfl();
         this.bmhcbnwjheuwzovigba.bxhalziuoxdqhqptgba(true);
         this.bmhcbnwjheuwzovigba.bvkwmhzeisgjkjysjrl(var1.gentle());
         this.bmhcbnwjheuwzovigba.blklinadntqrwjehngz(var1.fast());
         this.bmhcbnwjheuwzovigba.boayzxcusktlahhgnck(System.nanoTime() / 1000000L);
         boolean var2 = com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd();
         class_634 var3 = this.bxlmatrogqhhngijwkl.method_1562();
         this.btiplpmbfpzkkuvznqs
            .bfxqezogxjgsojjjzvw(var3 == null ? null : var3.method_48296(), this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
         if (var3 != null && this.btiplpmbfpzkkuvznqs.bmpfzqxlgwzkovccidr(this.bxlmatrogqhhngijwkl.field_1724.field_6012)) {
            class_640 var4 = var3.method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
            this.btiplpmbfpzkkuvznqs.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.field_6012, var4 == null ? -1 : var4.method_2959(), var2);
         }

         this.bkhagsltmvswkivgema.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.field_6012, var2, this.btiplpmbfpzkkuvznqs.buawvymwmzzgrbetkrg());
         if (this.bxlmatrogqhhngijwkl.field_1755 == null && this.bxlmatrogqhhngijwkl.method_1569() && !this.bxlmatrogqhhngijwkl.method_1493()) {
            this.bgiculmmcqkrtritkka = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
         } else {
            this.bzitpgrvboibwjmujdx();
            this.bfnjbzeudlnnsribgcz();
            this.biqhvdvhpxozvkromwd();
         }
      } else {
         this.biqhvdvhpxozvkromwd();
      }
   }

   public void blsnnyntrptmmqnjjnx() {
      int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (this.blnkycjhotsdbmeggss()
         && this.bgiculmmcqkrtritkka == var1
         && this.bzxchjszyjvfeujnfpk != var1
         && this.brrtufkqopvfwrapssa == this.bxlmatrogqhhngijwkl.field_1724
         && this.bcsayptmquteobpkgqc == this.bxlmatrogqhhngijwkl.field_1687
         && this.bzbprfrbqpvywvyrkfz.bftnhtyrririhlmzfns().equals(this.bwwqpvttbiuxascwqzs)) {
         this.bzxchjszyjvfeujnfpk = var1;
         this.bmhcbnwjheuwzovigba.bxhalziuoxdqhqptgba(true);
         if (this.bfkclptrpfnxsrgryap.bmwcsftxhkayxvxszyk()) {
            this.bmhcbnwjheuwzovigba.bvzncaqippgtpxglfhg(System.nanoTime() / 1000000L);
         }

         this.bkctflqpmnptkckehdv(this.bxpynxggjpowgzpmxfl(), com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd(), true);
      }
   }

   private void bkctflqpmnptkckehdv(byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv var1, boolean var2, boolean var3) {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var4 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      boolean var5 = var4 != null && var4.bagwytfhleawkxnkliu();
      bdmvtagzavpyabgrtov var6 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
      boolean var7 = var6 != null && var6.bagwytfhleawkxnkliu();
      bvdpwmeksstpuskuqac var8 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
      boolean var9 = var8 != null && var8.bfatqxrsgwaxcpapxre();
      boolean var10 = bvvjsfohvxmiundfxqx.bxihzjwtrruxqqxityh();
      boolean var11 = this.bxlmatrogqhhngijwkl.field_1755 != null
         || !this.bxlmatrogqhhngijwkl.method_1569()
         || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         || this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         || this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         || var2
         || var5
         || var7
         || var9
         || var10
         || this.bcwslbeynphhgsbtutj.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         || this.bbzzhrjaquwmebajxfo.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1761.method_2923();
      if (this.bpuucidfnsuqqjxxocg != null
         && !bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bpuucidfnsuqqjxxocg.method_10074())
         && this.bkhagsltmvswkivgema.brxpnmzptdkxjeztnus(this.btaomodwytqnozbssan(this.bpuucidfnsuqqjxxocg) != null)) {
         this.bvpngsizhknutdzafhd();
      }

      if (var5 || var9) {
         this.biqhvdvhpxozvkromwd();
      } else if (var10) {
         this.binppfnnjhilyirkaqr();
      } else if (var11) {
         this.bzitpgrvboibwjmujdx();
         this.bfnjbzeudlnnsribgcz();
      } else if (bqkqvgrdkneczhplnqo.bwcbrvfhmvzyjpyvrqy() && this.bhaayzezheoeevuukuy()) {
         if (!this.bgqeaujfdtyhgpfyllc && (!this.bzwxwpnxgpjicwsakxj.active() || this.bwxlpjadyuiegcacrvc.bmwcsftxhkayxvxszyk())) {
            if (this.bxlmatrogqhhngijwkl.field_1724.field_6012 == this.buvohddzxiujpifcbhd) {
               this.biqhvdvhpxozvkromwd();
            } else {
               class_2338 var12 = this.bnufzwnnbzlqaaxiojm();
               class_1511 var13 = this.bobwzwehhhdsnmvhjhg(var12);
               if (this.bpuucidfnsuqqjxxocg != null
                  && !this.bpuucidfnsuqqjxxocg.method_10074().equals(var12)
                  && (var13 == null || !this.bpuucidfnsuqqjxxocg.equals(var13.method_24515()))
                  && !this.bipcadmneubkfaugebx()) {
                  this.bvpngsizhknutdzafhd();
               }

               if (var12 == null && var13 == null && this.bpuucidfnsuqqjxxocg == null) {
                  this.bfnjbzeudlnnsribgcz();
               } else {
                  boolean var14 = this.bzwxwpnxgpjicwsakxj.active() && this.bznqjtvlqmogephbijj();
                  if (this.bzwxwpnxgpjicwsakxj.active() && !var14) {
                     this.bssqfskmfsllaifvpzp();
                     this.biqhvdvhpxozvkromwd();
                  } else {
                     boolean var15 = var14 || this.beokplutpwrgvbmtoco();
                     class_1268 var16 = this.bugzwebfowtzwllzapk();
                     if (var16 == null && !var15 && !this.bzbprfrbqpvywvyrkfz.bzasaihdbjxonxhsoky("Hold Crystal")) {
                        int var17 = this.bxiqitpcilnglleccqc();
                        if (var17 >= 0) {
                           class_1661 var27 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
                           if (this.boabuwsjxbzwgwwrdrs
                              .bkctflqpmnptkckehdv(
                                 this.bxlmatrogqhhngijwkl.field_1724,
                                 this.bxlmatrogqhhngijwkl.field_1687,
                                 var27.method_67532(),
                                 var17,
                                 this.bxlmatrogqhhngijwkl.field_1724.field_6012
                              )) {
                              var27.method_61496(var17);
                           }

                           this.biqhvdvhpxozvkromwd();
                           return;
                        }
                     }

                     if (var16 == null && !var15) {
                        this.bvpngsizhknutdzafhd();
                        this.bfnjbzeudlnnsribgcz();
                     } else {
                        int var26 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                        if (this.boabuwsjxbzwgwwrdrs.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var26)
                           && !this.boabuwsjxbzwgwwrdrs
                              .bkctflqpmnptkckehdv(
                                 this.bxlmatrogqhhngijwkl.field_1724,
                                 this.bxlmatrogqhhngijwkl.field_1687,
                                 var26,
                                 this.bxlmatrogqhhngijwkl.field_1724.field_6012
                              )) {
                           this.biqhvdvhpxozvkromwd();
                        } else {
                           if (var13 != null && !var13.method_24515().equals(this.bpuucidfnsuqqjxxocg)) {
                              this.bowcxqfcmiqxuqqpbbc(var13.method_24515());
                              this.bkhagsltmvswkivgema.brxpnmzptdkxjeztnus(true);
                              this.bmhcbnwjheuwzovigba.bvwqtmkmqruaandthwk(var1.breakMillis());
                              this.bbvsepohjkhaaynmsvt = this.bpuucidfnsuqqjxxocg.method_10074();
                              this.bybkwuyttaooplvwsla = 10;
                              this.bmpfzqxlgwzkovccidr("resume crystal @ " + this.bpuucidfnsuqqjxxocg.method_23854());
                           }

                           if (this.bpuucidfnsuqqjxxocg != null) {
                              if (var3) {
                                 this.bgilgbzwzvrovmfnscc = this.bmhcbnwjheuwzovigba
                                    .bsxubcxqdnuuobulofm(this.bgilgbzwzvrovmfnscc, !this.bxbnogimqepjhflxfya(), false);
                              }

                              if (this.bgilgbzwzvrovmfnscc > this.btiplpmbfpzkkuvznqs.bcmpkezmwbrdupvordy()) {
                                 this.bmpfzqxlgwzkovccidr("pending timeout @ " + this.bpuucidfnsuqqjxxocg.method_23854());
                                 this.bvpngsizhknutdzafhd();
                              } else if (!this.bmhcbnwjheuwzovigba.bhgxdlwsjsohrvygakp() || !this.bxbnogimqepjhflxfya()) {
                                 this.biqhvdvhpxozvkromwd();
                              } else if (this.bqnodvmopzwjpduilws()) {
                                 this.bvpngsizhknutdzafhd();
                              }
                           } else {
                              this.biqhvdvhpxozvkromwd();
                              if (this.bmhcbnwjheuwzovigba.bjssccljqtfwbjrlwau() && this.bxbnogimqepjhflxfya() && var12 != null) {
                                 class_2338 var18 = var12.method_10084();
                                 if (this.bupjcdexpmkvgzzrtxp(new class_243(var18.method_10263() + 0.5, var18.method_10264(), var18.method_10260() + 0.5))) {
                                    if (this.bupjcdexpmkvgzzrtxp(var18)) {
                                       if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var19 && this.bssjifcbliuubueddkh(var19)) {
                                          if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var28
                                             && var28.method_17783() == class_240.field_1332
                                             && var28.method_17777().equals(var12)) {
                                             boolean var29 = this.bxlmatrogqhhngijwkl.field_1724.method_5998(var16).method_7947() == 1;
                                             int var22 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                                             byte var23 = 0;
                                             int var24 = var1.placementMillis();
                                             bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv var25 = bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(
                                                this, var28, var16, () -> this.bkctflqpmnptkckehdv(var28, var18, var16)
                                             );
                                             if (var25.attempted()) {
                                                this.bqqjhdyaixjmvawutgo();
                                                this.bmhcbnwjheuwzovigba.bvzncaqippgtpxglfhg(System.nanoTime() / 1000000L);
                                                this.bmhcbnwjheuwzovigba.bhobugchdsaaunxcako(var23, var24);
                                             }

                                             if (this.bmhcbnwjheuwzovigba.bkctflqpmnptkckehdv(var25.acceptedPrediction(), var23, var24, var1.breakMillis())) {
                                                this.bbvsepohjkhaaynmsvt = var12;
                                                this.bybkwuyttaooplvwsla = 10;
                                                this.bowcxqfcmiqxuqqpbbc(var18);
                                                if (var29 && this.bxlmatrogqhhngijwkl.field_1724.method_5998(var16).method_7960()) {
                                                   this.blfyxynyhrtklpsjyij = var16;
                                                   this.bhostvwrsflqiqasijc = var22;
                                                }

                                                this.bmpfzqxlgwzkovccidr("place " + var18.method_23854());
                                             } else {
                                                this.bmpfzqxlgwzkovccidr("place rejected locally @ " + var18.method_23854());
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
            }
         } else {
            this.bssqfskmfsllaifvpzp();
            this.biqhvdvhpxozvkromwd();
         }
      } else {
         this.biqhvdvhpxozvkromwd();
      }
   }

   @Override
   public void bwuobihozjoggitclih() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1761 != null) {
         if (this.bybkwuyttaooplvwsla > 0) {
            this.bybkwuyttaooplvwsla--;
         } else {
            this.bbvsepohjkhaaynmsvt = null;
         }
      }
   }

   private class_1511 bobwzwehhhdsnmvhjhg(class_2338 var1) {
      class_1511 var2 = null;
      if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var3 && var3.method_17782() instanceof class_1511 var4) {
         var2 = var4;
      } else if (var1 != null) {
         var2 = this.btaomodwytqnozbssan(var1.method_10084());
      }

      return var2 != null
            && var2.method_5805()
            && this.bxlmatrogqhhngijwkl.field_1687.method_8320(var2.method_24515().method_10074()).method_27852(class_2246.field_10540)
            && bfxqezogxjgsojjjzvw(var2.method_5829(), this.bxlmatrogqhhngijwkl.field_1724.method_33571()) <= 3.0
         ? var2
         : null;
   }

   private class_1511 btaomodwytqnozbssan(class_2338 var1) {
      for (class_1297 var3 : this.bxlmatrogqhhngijwkl.field_1687.method_8335((class_1297)null, new class_238(var1).method_1014(0.5))) {
         if (var3 instanceof class_1511 var4 && var4.method_5805() && var4.method_24515().equals(var1)) {
            return var4;
         }
      }

      return null;
   }

   private class_1268 bugzwebfowtzwllzapk() {
      if (this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8301)) {
         return class_1268.field_5808;
      } else {
         return this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8301) ? class_1268.field_5810 : null;
      }
   }

   private int bxiqitpcilnglleccqc() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8301)) {
            return var1;
         }
      }

      return -1;
   }

   public void boqnikmeyawofemsnxu() {
      this.binppfnnjhilyirkaqr();
   }

   public boolean binppfnnjhilyirkaqr() {
      this.bzitpgrvboibwjmujdx();
      this.brdmrfeixepxqautxdi(true);
      return this.bxlmatrogqhhngijwkl.field_1724 == null
         || this.bxlmatrogqhhngijwkl.field_1687 == null
         || !this.bzwxwpnxgpjicwsakxj.active()
            && !this.boabuwsjxbzwgwwrdrs
               .btktsyzjpevueiiqpxe(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
               );
   }

   public static void bkqwcwztlxwclxcyymk() {
      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         if (var1 instanceof bxdqzobyltkxlokvcvp var2 && !var2.blnkycjhotsdbmeggss()) {
            var2.binppfnnjhilyirkaqr();
         }
      }
   }

   private boolean bhaayzezheoeevuukuy() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && var1 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1.method_48296())
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext();
   }

   private void bzitpgrvboibwjmujdx() {
      if (!this.bzbprfrbqpvywvyrkfz.bzasaihdbjxonxhsoky("Hold Crystal") && this.blfyxynyhrtklpsjyij != null) {
         this.bjyomqpfqavgckvahtg = true;
      }

      this.biqhvdvhpxozvkromwd();
   }

   private void bfnjbzeudlnnsribgcz() {
      this.brdmrfeixepxqautxdi(false);
   }

   private void brdmrfeixepxqautxdi(boolean var1) {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var2 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      bvdpwmeksstpuskuqac var3 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         if (var1 || (var2 == null || !var2.bagwytfhleawkxnkliu()) && (var3 == null || !var3.bfatqxrsgwaxcpapxre())) {
            if (this.bzwxwpnxgpjicwsakxj.active()) {
               this.bssqfskmfsllaifvpzp();
            } else {
               class_1661 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
               if (!this.boabuwsjxbzwgwwrdrs.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var4.method_67532())
                  || this.bhaayzezheoeevuukuy()) {
                  int var5 = this.boabuwsjxbzwgwwrdrs
                     .btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var4.method_67532());
                  if (var5 >= 0 && var5 != var4.method_67532()) {
                     var4.method_61496(var5);
                  }
               }
            }
         }
      } else {
         this.boabuwsjxbzwgwwrdrs.bupjcdexpmkvgzzrtxp();
         this.bdcpycwkyrtzujohmog();
      }
   }

   private class_2338 bnufzwnnbzlqaaxiojm() {
      if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3965 var1 && var1.method_17783() == class_240.field_1332) {
         class_2338 var3 = var1.method_17777();
         if (!this.bxlmatrogqhhngijwkl.field_1687.method_8320(var3).method_27852(class_2246.field_10540)) {
            return null;
         } else {
            return this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1022(var1.method_17784()) > this.bsqhuzyfopczerqmpuy.bhjfvyxsgudcgswdbor()
               ? null
               : var3;
         }
      } else {
         return null;
      }
   }

   private boolean btewvctgzwuxdhjclwb(float var1, float var2) {
      if (!this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()) {
         return true;
      } else {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor());
      }
   }

   private boolean bjbuqboszjjecjhwvtr(class_243 var1) {
      if (!this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()) {
         return true;
      } else {
         class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return bscesnbzsvqjaftmpal.bkctflqpmnptkckehdv(
            var3.yaw(),
            var3.pitch(),
            var2.field_1352,
            var2.field_1351,
            var2.field_1350,
            var1.field_1352,
            var1.field_1351,
            var1.field_1350,
            this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor()
         );
      }
   }

   private boolean bssjifcbliuubueddkh(class_3965 var1) {
      if (!this.bjbuqboszjjecjhwvtr(var1.method_17784())) {
         this.biqhvdvhpxozvkromwd();
         return false;
      } else if (bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         return false;
      } else {
         btaomodwytqnozbssan var2 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         if (var2 != null && var2 != this) {
            return false;
         } else {
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            if (!this.bkctflqpmnptkckehdv(var3)) {
               return false;
            } else {
               class_243 var4 = new class_243(var3.x(), var3.y() + var3.eyeHeight(), var3.z());
               class_243 var5 = var4.method_1019(class_243.method_1030(var3.pitch(), var3.yaw()).method_1021(this.bsqhuzyfopczerqmpuy.bhjfvyxsgudcgswdbor()));
               class_3965 var6 = this.bxlmatrogqhhngijwkl
                  .field_1687
                  .method_17742(new class_3959(var4, var5, class_3960.field_17559, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724));
               if (var6.method_17783() == class_240.field_1332
                  && var6.method_17777().equals(var1.method_17777())
                  && var6.method_17780() == var1.method_17780()
                  && this.btewvctgzwuxdhjclwb(var3.yaw(), var3.pitch())) {
                  return true;
               } else {
                  if (this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()) {
                     this.bxncoqjatpdqxpxgouc(var1.method_17784());
                  }

                  return false;
               }
            }
         }
      }
   }

   private boolean bupjcdexpmkvgzzrtxp(class_2338 var1) {
      if (bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, var1.method_10074())) {
         return false;
      } else if (!this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1).method_26215()) {
         return false;
      } else {
         double var2 = var1.method_10263();
         double var4 = var1.method_10264();
         double var6 = var1.method_10260();
         class_238 var8 = new class_238(var2, var4, var6, var2 + 1.0, var4 + 2.0, var6 + 1.0);
         return this.bxlmatrogqhhngijwkl.field_1687.method_8335((class_1297)null, var8).isEmpty();
      }
   }

   private byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv bxpynxggjpowgzpmxfl() {
      return new byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv(this.bfkclptrpfnxsrgryap.bmwcsftxhkayxvxszyk(), false, 0, 0);
   }

   public int bwvmjwnqrjeyxonlbpw() {
      return this.btiplpmbfpzkkuvznqs.biuqbhpltgbsdwvxllu();
   }

   private boolean bkctflqpmnptkckehdv(bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1) {
      class_634 var2 = this.bxlmatrogqhhngijwkl.method_1562();
      return var2 != null
         && var1 == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
            var1,
            var2.method_48296(),
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
            this.bxlmatrogqhhngijwkl.field_1724.method_5751()
         );
   }

   private boolean bkctflqpmnptkckehdv(class_3965 var1, class_2338 var2, class_1268 var3) {
      return this.bxbnogimqepjhflxfya()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5998(var3).method_31574(class_1802.field_8301)
         && this.bupjcdexpmkvgzzrtxp(new class_243(var2.method_10263() + 0.5, var2.method_10264(), var2.method_10260() + 0.5))
         && this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.method_17777()).method_27852(class_2246.field_10540)
         && this.bupjcdexpmkvgzzrtxp(var2)
         && this.bssjifcbliuubueddkh(var1);
   }

   private void bowcxqfcmiqxuqqpbbc(class_2338 var1) {
      this.bkhagsltmvswkivgema.bkrwmxkezndscuxkzui();
      this.bbrhlcofjgjsgopdbyo();
      this.bpuucidfnsuqqjxxocg = var1;
      this.bgilgbzwzvrovmfnscc = 0;
   }

   private void bvpngsizhknutdzafhd() {
      if (this.bzwxwpnxgpjicwsakxj.active()) {
         this.bgqeaujfdtyhgpfyllc = true;
      }

      this.bkhagsltmvswkivgema.bkrwmxkezndscuxkzui();
      this.bbrhlcofjgjsgopdbyo();
      this.bpuucidfnsuqqjxxocg = null;
      this.bgilgbzwzvrovmfnscc = 0;
      this.biqhvdvhpxozvkromwd();
   }

   private boolean beokplutpwrgvbmtoco() {
      if (this.blfyxynyhrtklpsjyij == null) {
         return false;
      } else if (this.bpuucidfnsuqqjxxocg != null && this.bjyomqpfqavgckvahtg && !this.bzbprfrbqpvywvyrkfz.bzasaihdbjxonxhsoky("Hold Crystal")) {
         return true;
      } else if (this.bpuucidfnsuqqjxxocg != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == this.bhostvwrsflqiqasijc
         && this.bxlmatrogqhhngijwkl.field_1724.method_5998(this.blfyxynyhrtklpsjyij).method_7960()) {
         return true;
      } else {
         this.bbrhlcofjgjsgopdbyo();
         return false;
      }
   }

   private void bbrhlcofjgjsgopdbyo() {
      this.blfyxynyhrtklpsjyij = null;
      this.bhostvwrsflqiqasijc = -1;
      this.bjyomqpfqavgckvahtg = false;
   }

   private boolean bxbnogimqepjhflxfya() {
      return this.bsuhueidnuktzayauev.bvvjsfohvxmiundfxqx(this.bqqbhchtoracerogkaj.bzasaihdbjxonxhsoky("Randomize"), System.nanoTime());
   }

   private void bqqjhdyaixjmvawutgo() {
      this.bsuhueidnuktzayauev
         .bkctflqpmnptkckehdv(
            this.bqqbhchtoracerogkaj.bzasaihdbjxonxhsoky("Randomize"),
            this.bcwxwcemsvrwqjpmhvr.bhjfvyxsgudcgswdbor(),
            this.bzhdjvdgoygypogyfil.bhjfvyxsgudcgswdbor(),
            System.nanoTime(),
            this.bpsxlclqvopdquqblhi
         );
   }

   private boolean bqnodvmopzwjpduilws() {
      class_1511 var1 = this.btaomodwytqnozbssan(this.bpuucidfnsuqqjxxocg);
      if (var1 == null) {
         return false;
      } else if (!this.bupjcdexpmkvgzzrtxp(var1.method_73189())) {
         if (this.bzwxwpnxgpjicwsakxj.active()) {
            this.bgqeaujfdtyhgpfyllc = true;
         }

         this.biqhvdvhpxozvkromwd();
         return false;
      } else if (!this.bkhagsltmvswkivgema.bebdyrgerobonvvfukt(var1.method_5628())) {
         this.biqhvdvhpxozvkromwd();
         return false;
      } else {
         class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_238 var3 = var1.method_5829();
         if (bfxqezogxjgsojjjzvw(var3, var2) > 3.0) {
            this.biqhvdvhpxozvkromwd();
            if (this.bgilgbzwzvrovmfnscc > 4) {
               this.bmpfzqxlgwzkovccidr("break skipped — out of reach");
               return true;
            } else {
               return false;
            }
         } else if (bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
            this.biqhvdvhpxozvkromwd();
            return false;
         } else {
            btaomodwytqnozbssan var4 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (var4 != null && var4 != this) {
               this.biqhvdvhpxozvkromwd();
               return false;
            } else {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               boolean var6 = this.bkctflqpmnptkckehdv(var5)
                  && this.bkctflqpmnptkckehdv(var3, new class_243(var5.x(), var5.y() + var5.eyeHeight(), var5.z()), var5.yaw(), var5.pitch());
               beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var7 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
               float var8 = var7.yaw();
               float var9 = var7.pitch();
               if (this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()
                  && var6
                  && !byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv(true, var8, var9, var5.yaw(), var5.pitch(), this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor())) {
                  this.biqhvdvhpxozvkromwd();
                  return false;
               } else {
                  class_3966 var10;
                  if (this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()) {
                     if (!var6) {
                        bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv var11 = this.bkctflqpmnptkckehdv(var3, var2, var5 == null ? Float.NaN : var5.yaw());
                        if (var11 == null) {
                           this.biqhvdvhpxozvkromwd();
                        } else {
                           this.bkctflqpmnptkckehdv(var11);
                        }

                        return false;
                     }

                     var10 = this.bkctflqpmnptkckehdv(var1, var5);
                  } else {
                     this.bscjxglzhldnogbwkci = false;
                     this.bdlddqefqscdvdyzotl.blnkvolfmxdzzhsqkee();
                     this.bxlmatrogqhhngijwkl.field_1773.method_3190(1.0F);
                     if (!(this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var17) || var17.method_17782() != var1) {
                        bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv var19 = this.bkctflqpmnptkckehdv(var3, var2, Float.NaN);
                        if (var19 != null) {
                           class_243 var13 = var2.method_1019(class_243.method_1030(var19.pitch(), var19.yaw()).method_1021(3.0));
                           if (this.bdlddqefqscdvdyzotl
                              .bgwhwihbukxgcmfkmlw((class_243)var3.method_992(var2, var13).orElse(var13), this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor())) {
                              return false;
                           }
                        }

                        this.bdlddqefqscdvdyzotl.bsyhlvelqenpiagtptt();
                        if (this.bgilgbzwzvrovmfnscc > 4) {
                           this.bmpfzqxlgwzkovccidr("break skipped — not aiming");
                           return true;
                        } else {
                           return false;
                        }
                     }

                     this.bdlddqefqscdvdyzotl.bsyhlvelqenpiagtptt();
                     if (!var6) {
                        return false;
                     }

                     var10 = var17;
                  }

                  if (!this.benumylyzzmtucdkghr(var1)) {
                     this.biqhvdvhpxozvkromwd();
                     return false;
                  } else if (var10 == null) {
                     return false;
                  } else {
                     if (this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()) {
                        this.bpbckjnjkmjpfubpxwx = var5.yaw();
                        this.bqmydyyvhqqepkjvrfx = var5.pitch();
                        this.bscjxglzhldnogbwkci = true;
                     }

                     boolean var18;
                     try {
                        var18 = bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(this, var10, () -> this.bkctflqpmnptkckehdv(var1, var5, var8, var9));
                     } finally {
                        if (this.bzwxwpnxgpjicwsakxj.active()) {
                           this.bgqeaujfdtyhgpfyllc = true;
                        }

                        this.biqhvdvhpxozvkromwd();
                     }

                     if (var18) {
                        this.bqqjhdyaixjmvawutgo();
                        this.bkhagsltmvswkivgema
                           .bkctflqpmnptkckehdv(
                              var1.method_5628(), this.bxlmatrogqhhngijwkl.field_1724.field_6012, this.btiplpmbfpzkkuvznqs.buawvymwmzzgrbetkrg()
                           );
                        this.bmhcbnwjheuwzovigba.bvzncaqippgtpxglfhg(System.nanoTime() / 1000000L);
                        this.bmhcbnwjheuwzovigba.brhuhhrnfmdkbcfahft(0);
                     }

                     return false;
                  }
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1511 var1, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2, float var3, float var4) {
      btaomodwytqnozbssan var5 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
      return this.bxbnogimqepjhflxfya()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && var1.method_5805()
         && !var1.method_31481()
         && this.bupjcdexpmkvgzzrtxp(var1.method_73189())
         && this.bfxqezogxjgsojjjzvw(var1)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
         && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
         && (var5 == null || var5 == this)
         && this.bkctflqpmnptkckehdv(var2)
         && this.btewvctgzwuxdhjclwb(var2.yaw(), var2.pitch())
         && this.bkctflqpmnptkckehdv(var1, var2) != null;
   }

   private boolean bupjcdexpmkvgzzrtxp(class_243 var1) {
      if (!this.buzmzbritlakcjijnsv.bmwcsftxhkayxvxszyk()) {
         return true;
      } else {
         for (class_742 var3 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var3 != this.bxlmatrogqhhngijwkl.field_1724
               && var3.method_5805()
               && com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var3)
               && !(var3.method_73189().method_1025(var1) > 144.0)) {
               double var4 = bkmmzepuxmyrrxkhvvj.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, var3, var1);
               if (buwpotudoctfmwsyugj.bhxqotgssmnhsolyerz(var4, var3.method_6032() + var3.method_6067(), this.bbpbiajtyhhsivpmbji.bhjfvyxsgudcgswdbor(), 0.5)) {
                  this.bmpfzqxlgwzkovccidr("waiting — blast unsafe for friend");
                  return false;
               }
            }
         }

         return true;
      }
   }

   private Object bgjvbdxkcmdunxqzpad() {
      return this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private long bavixyuycgfebdnktfx() {
      class_1293 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6112(class_1294.field_5911);
      class_1293 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_6112(class_1294.field_5910);
      return (long)(var1 == null ? -1 : var1.method_5578()) << 32 ^ (var2 == null ? -1L : var2.method_5578()) & 4294967295L;
   }

   private int bozqxavaqfvvvercblx() {
      class_1661 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
      double var2 = byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), class_1304.field_6173, class_5134.field_23721);
      int var4 = -1;

      for (int var5 = 0; var5 < 9; var5++) {
         class_1799 var6 = var1.method_5438(var5);
         if (var5 != var1.method_67532() && !var6.method_7960() && !var6.method_61657() && var6.method_31573(class_3489.field_42611)) {
            double var7 = byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var6, class_1304.field_6173, class_5134.field_23721);
            if (Double.isFinite(var7) && var7 > var2) {
               var2 = var7;
               var4 = var5;
            }
         }
      }

      return var4;
   }

   private boolean bznqjtvlqmogephbijj() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         class_1661 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
         class_1511 var2 = this.bpuucidfnsuqqjxxocg == null ? null : this.btaomodwytqnozbssan(this.bpuucidfnsuqqjxxocg);
         boolean var3 = class_1799.method_31577(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), this.butoovqapujdczjmleb);
         class_1799 var4 = this.bzkhjchhskszstawgtt == class_1268.field_5810
            ? this.bxlmatrogqhhngijwkl.field_1724.method_6079()
            : (this.bzwxwpnxgpjicwsakxj.originalSlot() < 0 ? class_1799.field_8037 : var1.method_5438(this.bzwxwpnxgpjicwsakxj.originalSlot()));
         boolean var5 = this.bcemeziuyorqivhyjyj
            ? var4.method_7960() && this.blfyxynyhrtklpsjyij == this.bzkhjchhskszstawgtt && this.bpuucidfnsuqqjxxocg != null
            : class_1799.method_31577(var4, this.bibrkvywtdjdxxlreku) && var4.method_31574(class_1802.field_8301);
         return this.bzwxwpnxgpjicwsakxj
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bgjvbdxkcmdunxqzpad(),
               var1.method_67532(),
               this.bzbprfrbqpvywvyrkfz.bftnhtyrririhlmzfns(),
               var2,
               var3,
               var5
            );
      } else {
         return false;
      }
   }

   private boolean benumylyzzmtucdkghr(class_1511 var1) {
      if (this.bzwxwpnxgpjicwsakxj.active()) {
         if (this.bznqjtvlqmogephbijj()
            && this.bzwxwpnxgpjicwsakxj
               .benumylyzzmtucdkghr(
                  this.bxlmatrogqhhngijwkl.field_1724,
                  this.bxlmatrogqhhngijwkl.field_1687,
                  this.bgjvbdxkcmdunxqzpad(),
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012
               )) {
            double var11 = this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_23721);
            if (Double.isFinite(var11) && !(var11 <= 0.0)) {
               return true;
            } else {
               this.bpiyjlqzrzyppghhxxb = this.butoovqapujdczjmleb.method_7972();
               this.bngpubgylysrzmrqmtt = this.bxlboncnuxkvhabkknq;
               this.bhckbifcnvrruzcpsvm = this.bpryjopyvijrehzwtjj;
               this.btnjsdbyfhklzbboygu = this.bgjvbdxkcmdunxqzpad();
               this.bgqeaujfdtyhgpfyllc = true;
               this.bmpfzqxlgwzkovccidr("waiting — selected sword cannot overcome weakness");
               return false;
            }
         } else {
            return false;
         }
      } else {
         double var2 = this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_23721);
         if (!buwpotudoctfmwsyugj.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724.method_6059(class_1294.field_5911), var2)) {
            this.bpiyjlqzrzyppghhxxb = class_1799.field_8037;
            return true;
         } else if (this.bwxlpjadyuiegcacrvc.bmwcsftxhkayxvxszyk() && !this.bxlmatrogqhhngijwkl.field_1724.method_6115() && this.bhaayzezheoeevuukuy()) {
            int var4 = this.bozqxavaqfvvvercblx();
            if (var4 < 0) {
               this.bmpfzqxlgwzkovccidr("waiting — weakness needs an eligible hotbar sword");
               return false;
            } else {
               class_1661 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
               class_1799 var6 = var5.method_5438(var4);
               long var7 = this.bavixyuycgfebdnktfx();
               if (this.btnjsdbyfhklzbboygu == this.bgjvbdxkcmdunxqzpad()
                  && var7 == this.bhckbifcnvrruzcpsvm
                  && Double.compare(var2, this.bngpubgylysrzmrqmtt) == 0
                  && class_1799.method_31577(var6, this.bpiyjlqzrzyppghhxxb)) {
                  return false;
               } else {
                  class_1268 var9 = this.bugzwebfowtzwllzapk();
                  boolean var10 = var9 == null && this.beokplutpwrgvbmtoco();
                  if (var9 == null && !var10) {
                     return false;
                  } else {
                     if (var10) {
                        var9 = this.blfyxynyhrtklpsjyij;
                     }

                     if (!this.bzwxwpnxgpjicwsakxj
                        .bkctflqpmnptkckehdv(
                           this.bxlmatrogqhhngijwkl.field_1724,
                           this.bxlmatrogqhhngijwkl.field_1687,
                           this.bgjvbdxkcmdunxqzpad(),
                           var5.method_67532(),
                           var4,
                           this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                           this.bzbprfrbqpvywvyrkfz.bftnhtyrririhlmzfns(),
                           var1,
                           true
                        )) {
                        return false;
                     } else {
                        this.butoovqapujdczjmleb = var6.method_7972();
                        this.bzkhjchhskszstawgtt = var9;
                        this.bcemeziuyorqivhyjyj = var10;
                        this.bibrkvywtdjdxxlreku = this.bxlmatrogqhhngijwkl.field_1724.method_5998(var9).method_7972();
                        this.bxlboncnuxkvhabkknq = var2;
                        this.bpryjopyvijrehzwtjj = var7;
                        var5.method_61496(var4);
                        return false;
                     }
                  }
               }
            }
         } else {
            return false;
         }
      }
   }

   private boolean bfxqezogxjgsojjjzvw(class_1511 var1) {
      return !buwpotudoctfmwsyugj.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1724.method_6059(class_1294.field_5911), this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_23721)
         )
         && (
            !this.bzwxwpnxgpjicwsakxj.active()
               || this.bznqjtvlqmogephbijj()
                  && Double.isFinite(this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_23721))
                  && this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_23721) > 0.0
                  && this.bzwxwpnxgpjicwsakxj
                     .benumylyzzmtucdkghr(
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        this.bgjvbdxkcmdunxqzpad(),
                        this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                        this.bxlmatrogqhhngijwkl.field_1724.field_6012
                     )
         );
   }

   private void bssqfskmfsllaifvpzp() {
      if (!this.bzwxwpnxgpjicwsakxj.active()) {
         this.bgqeaujfdtyhgpfyllc = false;
      } else if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
         boolean var2 = class_1799.method_31577(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), this.butoovqapujdczjmleb);
         if (this.bzwxwpnxgpjicwsakxj
               .bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bgjvbdxkcmdunxqzpad(), var1)
            && var2
            && !this.bhaayzezheoeevuukuy()) {
            this.bgqeaujfdtyhgpfyllc = true;
         } else {
            int var3 = this.bzwxwpnxgpjicwsakxj
               .bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bgjvbdxkcmdunxqzpad(), var1, var2, this.boabuwsjxbzwgwwrdrs
               );
            this.bdcpycwkyrtzujohmog();
            if (var3 >= 0 && var3 != var1) {
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var3);
               this.buvohddzxiujpifcbhd = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            }
         }
      } else {
         this.boabuwsjxbzwgwwrdrs.bupjcdexpmkvgzzrtxp();
         this.bdcpycwkyrtzujohmog();
      }
   }

   private void bdcpycwkyrtzujohmog() {
      this.bzwxwpnxgpjicwsakxj.bupjcdexpmkvgzzrtxp();
      this.butoovqapujdczjmleb = this.bibrkvywtdjdxxlreku = class_1799.field_8037;
      this.bzkhjchhskszstawgtt = null;
      this.bcemeziuyorqivhyjyj = this.bgqeaujfdtyhgpfyllc = false;
      this.buvohddzxiujpifcbhd = Integer.MIN_VALUE;
   }

   private class_3966 bkctflqpmnptkckehdv(class_1511 var1, bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var2) {
      if (!this.bkctflqpmnptkckehdv(var2)) {
         return null;
      } else {
         class_243 var3 = new class_243(var2.x(), var2.y() + var2.eyeHeight(), var2.z());
         class_243 var4 = class_243.method_1030(var2.pitch(), var2.yaw()).method_1021(3.0);
         if (!this.bkctflqpmnptkckehdv(var1.method_5829(), var3, var2.yaw(), var2.pitch())) {
            return null;
         } else {
            class_3966 var5 = class_1675.method_18075(
               this.bxlmatrogqhhngijwkl.field_1724,
               var3,
               var3.method_1019(var4),
               this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_18804(var4).method_1014(1.0),
               var0 -> !var0.method_7325() && var0.method_5863(),
               9.0
            );
            return var5 != null && var5.method_17782() == var1 ? var5 : null;
         }
      }
   }

   private bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_238 var1, class_243 var2, float var3) {
      double[] var4 = new double[]{var2.field_1352, var2.field_1351, var2.field_1350};
      double[] var5 = new double[]{var1.field_1323, var1.field_1322, var1.field_1321};
      double[] var6 = new double[]{var1.field_1320, var1.field_1325, var1.field_1324};
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var7 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      float var8 = var7.yaw();
      float var9 = var7.pitch();
      bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv var10 = bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv(
         var4,
         var5,
         var6,
         var8,
         0.01,
         3.0,
         var5x -> byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv(true, var8, var9, var5x.yaw(), var5x.pitch(), this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor())
            && this.bkctflqpmnptkckehdv(var1, var2, var5x.yaw(), var5x.pitch())
      );
      if (var10 != null) {
         return var10;
      } else {
         if (Float.isFinite(var3) && var3 != var8) {
            var10 = bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv(
               var4,
               var5,
               var6,
               var3,
               0.01,
               3.0,
               var5x -> byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv(true, var8, var9, var5x.yaw(), var5x.pitch(), this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor())
                  && this.bkctflqpmnptkckehdv(var1, var2, var5x.yaw(), var5x.pitch())
            );
            if (var10 != null) {
               return var10;
            }
         }

         for (double[] var14 : bvxgpcudsjjbvrwneum.benumylyzzmtucdkghr(var4, var5, var6, 0.01)) {
            class_243 var15 = new class_243(var14[0], var14[1], var14[2]);
            class_243 var16 = var15.method_1020(var2);
            float var17 = (float)Math.toDegrees(Math.atan2(var16.field_1350, var16.field_1352)) - 90.0F;
            float var18 = class_3532.method_15363(
               (float)(-Math.toDegrees(Math.atan2(var16.field_1351, Math.sqrt(var16.field_1352 * var16.field_1352 + var16.field_1350 * var16.field_1350)))),
               -90.0F,
               90.0F
            );
            if (byrhbkmhkngaviokuyx.bkctflqpmnptkckehdv(true, var8, var9, var17, var18, this.btruvfewodgiwgnkxeh.bhjfvyxsgudcgswdbor())
               && this.bkctflqpmnptkckehdv(var1, var2, var17, var18)) {
               return new bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv(var17, var18);
            }
         }

         return null;
      }
   }

   private static double bfxqezogxjgsojjjzvw(class_238 var0, class_243 var1) {
      double var2 = class_3532.method_15350(var1.field_1352, var0.field_1323, var0.field_1320);
      double var4 = class_3532.method_15350(var1.field_1351, var0.field_1322, var0.field_1325);
      double var6 = class_3532.method_15350(var1.field_1350, var0.field_1321, var0.field_1324);
      return var1.method_1022(new class_243(var2, var4, var6));
   }

   private boolean bkctflqpmnptkckehdv(class_238 var1, class_243 var2, float var3, float var4) {
      class_243 var5 = var2.method_1019(class_243.method_1030(var4, var3).method_1021(3.0));
      class_243 var6 = var1.method_1006(var2) ? var2 : (class_243)var1.method_992(var2, var5).orElse(null);
      if (var6 == null) {
         return false;
      } else {
         class_3965 var7 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(new class_3959(var2, var6, class_3960.field_17559, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724));
         return var7.method_17783() == class_240.field_1333 || var2.method_1025(var7.method_17784()) + 1.0E-7 >= var2.method_1025(var6);
      }
   }

   private void bxncoqjatpdqxpxgouc(class_243 var1) {
      class_243 var2 = var1.method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_33571());
      double var3 = Math.sqrt(var2.field_1352 * var2.field_1352 + var2.field_1350 * var2.field_1350);
      this.bkctflqpmnptkckehdv(
         new bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv(
            (float)Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0F,
            class_3532.method_15363((float)(-Math.toDegrees(Math.atan2(var2.field_1351, var3))), -90.0F, 90.0F)
         )
      );
   }

   private void bkctflqpmnptkckehdv(bvxgpcudsjjbvrwneum.bkctflqpmnptkckehdv var1) {
      float var2 = bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum();
      float var3 = bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda();
      bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var4 = this.bdlddqefqscdvdyzotl
         .bkctflqpmnptkckehdv(
            Float.isFinite(var2) ? var2 : this.bxlmatrogqhhngijwkl.field_1724.method_36454(),
            Float.isFinite(var3) ? var3 : this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
            var1.yaw(),
            var1.pitch(),
            30.0F,
            22.0F
         );
      this.bpbckjnjkmjpfubpxwx = (float)var4.yaw();
      this.bqmydyyvhqqepkjvrfx = (float)var4.pitch();
      this.bscjxglzhldnogbwkci = Float.isFinite(this.bpbckjnjkmjpfubpxwx) && Float.isFinite(this.bqmydyyvhqqepkjvrfx);
   }

   private boolean bipcadmneubkfaugebx() {
      return !this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()
         && this.bdlddqefqscdvdyzotl.bbeclmjlnezrndupigq()
         && this.btaomodwytqnozbssan(this.bpuucidfnsuqqjxxocg) != null;
   }

   private void biqhvdvhpxozvkromwd() {
      this.bscjxglzhldnogbwkci = false;
      this.bdlddqefqscdvdyzotl.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      bvdpwmeksstpuskuqac var1 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
      return this.blnkycjhotsdbmeggss()
         && this.bhscxcnhuckuqvrxczf.bmwcsftxhkayxvxszyk()
         && this.bscjxglzhldnogbwkci
         && this.bzxchjszyjvfeujnfpk == bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc()
         && this.btewvctgzwuxdhjclwb(this.bpbckjnjkmjpfubpxwx, this.bqmydyyvhqqepkjvrfx)
         && (var1 == null || !var1.bfatqxrsgwaxcpapxre());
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
      return 25;
   }

   private void bmpfzqxlgwzkovccidr(String var1) {
      if (this.bipiouthhryhqrnppwe.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("§7[AC] §f" + var1));
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bbvsepohjkhaaynmsvt != null && this.bybkwuyttaooplvwsla > 0) {
            String var2 = this.bbkmdplailwqmjxjerb.bftnhtyrririhlmzfns();
            if (!var2.equals("None")) {
               boolean var3 = !var2.equals("Lines");
               boolean var4 = !var2.equals("Sides");
               float var5 = this.bybkwuyttaooplvwsla / 10.0F;
               float var6 = this.bdbiszdubeynnwxpfec.bpvqghyyqcbnbqxnzhb();
               float var7 = this.bdbiszdubeynnwxpfec.bdbvqfgrrnlykvtdejv();
               float var8 = this.bdbiszdubeynnwxpfec.bceshbgawqaxmizvrdy();
               float var9 = this.bjbqqgycqyetyhngvrt.bpvqghyyqcbnbqxnzhb();
               float var10 = this.bjbqqgycqyetyhngvrt.bdbvqfgrrnlykvtdejv();
               float var11 = this.bjbqqgycqyetyhngvrt.bceshbgawqaxmizvrdy();
               class_4587 var12 = var1.matrices();
               class_4597 var13 = var1.consumers();
               class_238 var14 = new class_238(this.bbvsepohjkhaaynmsvt);
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(true);
               if (var3) {
                  bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var12, var13, var14, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var9, var10, var11, 0.35F * var5));
               }

               if (var4) {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var12, var13, var14, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var6, var7, var8, var5), 2.0F);
               }

               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(false);
            }
         }
      }
   }
}
