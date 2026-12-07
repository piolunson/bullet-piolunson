package com.bulletclient.client.util.cart;

import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1661;
import net.minecraft.class_1701;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3481;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import net.minecraft.class_9334;
import org.slf4j.LoggerFactory;

public abstract class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.util.cart.benumylyzzmtucdkghr implements bwyxqucrouvbvtureoc {
   private static final Set<String> bumvxydausvfumkesce = Set.of(
      "AutoXP",
      "AutoEat",
      "AutoTool",
      "InventorySorter",
      "ChestSteal",
      "HotbarRefill",
      "FakeLag",
      "Blink",
      "Freecam",
      "FastPlace",
      "AutoArmor",
      "ElytraSwap",
      "AutoDrain"
   );
   protected final btewvctgzwuxdhjclwb bjtllsdzzkunwudexjh;
   protected final bzkstwxwvmfnbzwwxya bhwbetlomjdcihiuhwc;
   private final brtrqdjaojhkiehriqq bqotmndhtnxfhznhxnu;
   private final bssjifcbliuubueddkh bbejfeuiygmbkzufysc;
   private btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv blbvzrwyqwpuukodvvq;
   private bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bgelertwutslbsegcke;
   private int bextbsyhprdsqngrxcw;
   private class_243 btpxrrwmfadpmvtctav;
   private class_638 brxymbooqbonqogubng;
   private class_746 bzovqxpfdeampmnceco;
   private Object bssjifcbliuubueddkh;
   private int bevvifzksdojbjnjvcy = -1;
   private int bhyjbvmdbusyktsroac = -1;
   private int bgmfatzolbnkfsszaci = Integer.MIN_VALUE;
   private int brezkovgatbmtfoeabb = Integer.MIN_VALUE;
   private int bivgmijkieteppoqphj;
   private long bzjfohmuqmjgnybgapa;
   private boolean bqdyjafioxmoymenwwz;
   private boolean restorePending;
   private boolean bcufhfocmwbhgytwhgh;
   private class_1268 bqtivywenoahtapstrm;
   private class_1799 bsqjahkibmggugavpva;
   protected String bnfiksxhvqhbkefhdec = "Ready";
   private boolean bshgvdkphwswdikuxhz;

   protected bvgzgwrclrwtmyyzdmz(String var1, String var2) {
      super(var1, var2);
      this.bjtllsdzzkunwudexjh = new btewvctgzwuxdhjclwb(this, var1x -> this.add(var1x));
      this.bqotmndhtnxfhznhxnu = new brtrqdjaojhkiehriqq(new bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(), this::bhiyxfgxnkwleupdrcl);
      this.bhwbetlomjdcihiuhwc = new bzkstwxwvmfnbzwwxya(new bvgzgwrclrwtmyyzdmz.benumylyzzmtucdkghr());
      this.bbejfeuiygmbkzufysc = new bssjifcbliuubueddkh(var1, this::boutjetoseqbzlyuikw, this::bdfnjbzvbabjyfsolbg, this::bdyoawrbljahdmcyqqi);
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
      bdyoawrbljahdmcyqqi.bprnrggxkjavxdbroxw(this);
   }

   protected final boolean bkcfwufbsqqnrzzxtod() {
      return this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569();
   }

   protected final bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv bdalvgitgwzfoxvpswj() {
      return new bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
         this.bqvfnbleutdmpguxhqn(var0 -> var0.method_31574(class_1802.field_8129)), this.bqvfnbleutdmpguxhqn(var0 -> var0.method_31574(class_1802.field_8884))
      );
   }

   protected final boolean blhvcizlcbaeseyhyoa() {
      if (this.bshgvdkphwswdikuxhz) {
         return true;
      } else {
         for (bmvcicxvrzrtqyzcpvy var2 : this.bdufqhzjbgjxpbgukyb()) {
            if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var2.key())) {
               return false;
            }
         }

         return true;
      }
   }

   protected final void bhwsyceedqtibhozykq(String var1) {
      if (!this.bpezdujbwnhatchftmy()) {
         this.bshgvdkphwswdikuxhz = true;
         this.bnfiksxhvqhbkefhdec = var1;
         this.bdbogxrrtsmjzecmpcg(var1);
      }
   }

   protected final boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, int var2, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var3, int var4) {
      if (this.bkcfwufbsqqnrzzxtod()
         && var1 != null
         && !this.bhwbetlomjdcihiuhwc.active()
         && !this.restorePending
         && !briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !bixdjmcqmjqfaeqceiz.owned()
         && !com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bytiqqkkzskhbxwjkai()) {
         String var5 = briqjsvflebwnawlima.bhoieyajvuojncgnudy();
         if (var5 != null) {
            this.bnfiksxhvqhbkefhdec = "Waiting for " + var5;
            return false;
         } else if (!this.bhwbetlomjdcihiuhwc.bkctflqpmnptkckehdv(var1, var2)) {
            this.bnfiksxhvqhbkefhdec = "Missing rail, carts or ignition item";
            return false;
         } else {
            this.bzovqxpfdeampmnceco = this.bxlmatrogqhhngijwkl.field_1724;
            this.brxymbooqbonqogubng = this.bxlmatrogqhhngijwkl.field_1687;
            this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
            this.bevvifzksdojbjnjvcy = this.bhyjbvmdbusyktsroac = this.bzovqxpfdeampmnceco.method_31548().method_67532();
            this.blbvzrwyqwpuukodvvq = null;
            this.bhwbetlomjdcihiuhwc.benumylyzzmtucdkghr(var1, var2, var3, var4);
            this.bshgvdkphwswdikuxhz = false;
            this.byhvlcqodmxdyseynel();
            if (!this.bhwbetlomjdcihiuhwc.active()) {
               return false;
            } else {
               this.bnfiksxhvqhbkefhdec = "Preparing cart";
               return true;
            }
         }
      } else {
         return false;
      }
   }

   protected boolean bhiyxfgxnkwleupdrcl() {
      return true;
   }

   protected boolean biuyzvqcpwormjupytx() {
      return false;
   }

   protected boolean basehwttcmxukztdkmk() {
      return this.biuyzvqcpwormjupytx();
   }

   protected boolean brjvfagaimjddilxalu() {
      return true;
   }

   protected boolean bdyoawrbljahdmcyqqi(class_243 var1) {
      return true;
   }

   protected class_3965 bduerghvnfxovuowvek(class_2338 var1) {
      return bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var1);
   }

   public final boolean bpezdujbwnhatchftmy() {
      return this.bhwbetlomjdcihiuhwc.active() || this.restorePending;
   }

   public final boolean bxcmzwtescimhyxpjlm() {
      return this.bpezdujbwnhatchftmy() && this.sameContext();
   }

   public final boolean brjmflnnuwtobramjjj(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      return var1 != null && var1 != this
         ? var1 instanceof com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr || bumvxydausvfumkesce.contains(var1.bdfnjbzvbabjyfsolbg())
         : false;
   }

   public final boolean bkwjkhuwruzwnrmsynf() {
      return this.bhwbetlomjdcihiuhwc.active();
   }

   public final void bwpzofoshymoslchkgz() {
      this.bjbuqboszjjecjhwvtr("Totem priority", false);
   }

   public final void bruxnzeufbjchjrjvpg() {
      this.bjbuqboszjjecjhwvtr("Manual action", false);
   }

   public final void bkfqmqijedgpmktcrmm() {
      this.bjbuqboszjjecjhwvtr("Server selection changed", false);
   }

   public final void bwtghsayshivojwmokj() {
      this.bshgvdkphwswdikuxhz = false;

      try {
         this.bjbuqboszjjecjhwvtr("Session reset", false);
      } finally {
         this.bjtllsdzzkunwudexjh.bobwzwehhhdsnmvhjhg();
         this.bzrotczpxiflmprrrph();
      }
   }

   protected void bzrotczpxiflmprrrph() {
   }

   public final void bggnebwdedsewjirkpm() {
      int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (this.bgmfatzolbnkfsszaci != var1) {
         this.bgmfatzolbnkfsszaci = var1;
         if (!this.bpezdujbwnhatchftmy()
            || this.sameContext()
               && this.blnkycjhotsdbmeggss()
               && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            if (this.bhwbetlomjdcihiuhwc.active() && briqjsvflebwnawlima.bgemblwshnypeptdttb()) {
               this.bjbuqboszjjecjhwvtr("Totem priority", false);
            } else {
               if (this.restorePending && ++this.bivgmijkieteppoqphj > 20) {
                  this.bchbqtzxbhemnukkdea();
               }

               if (this.bhwbetlomjdcihiuhwc.active()) {
                  this.bhwbetlomjdcihiuhwc.btktsyzjpevueiiqpxe();
               }

               this.byhvlcqodmxdyseynel();
               this.bjtllsdzzkunwudexjh.tick();
            }
         } else {
            this.bjbuqboszjjecjhwvtr("Context ended", false);
         }
      }
   }

   public final void bbhqqosknqepkqqssgz() {
      this.bggnebwdedsewjirkpm();
      this.byhvlcqodmxdyseynel();
   }

   public final boolean bqjfyhntfjhdkjxiixk() {
      return this.bxcmzwtescimhyxpjlm();
   }

   public final void bfpgyjxsvcgzerzyqwl() {
      int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (this.brezkovgatbmtfoeabb != var1 && this.sameContext() && this.blnkycjhotsdbmeggss()) {
         this.brezkovgatbmtfoeabb = var1;
         this.bqdyjafioxmoymenwwz = true;

         try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var2 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(this.bbmhjtpwzmcvrguvfwy())) {
            if (this.restorePending) {
               this.restore();
            } else if (this.bhwbetlomjdcihiuhwc.active()) {
               if (this.bhyjbvmdbusyktsroac == this.bzovqxpfdeampmnceco.method_31548().method_67532()) {
                  this.byhvlcqodmxdyseynel();
                  if (this.bhwbetlomjdcihiuhwc.active()) {
                     this.bhwbetlomjdcihiuhwc.bluuiquyrxnbqhimaxv();
                     if (this.bhwbetlomjdcihiuhwc.bbuzvnqilfckulzoppg() != bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PROTECT) {
                        this.bjtllsdzzkunwudexjh.bvikeqqfbhhcdpzhkss();
                     }

                     this.bnfiksxhvqhbkefhdec = this.bhwbetlomjdcihiuhwc.active()
                        ? this.bhwbetlomjdcihiuhwc.bbuzvnqilfckulzoppg().name().replace('_', ' ')
                        : "Ready";
                  }
               } else {
                  this.bjbuqboszjjecjhwvtr("Selection changed", false);
               }
            }
         } catch (RuntimeException var12) {
            LoggerFactory.getLogger("BulletCart").warn("{} native cart action stopped", this.bbmhjtpwzmcvrguvfwy(), var12);
            this.bjbuqboszjjecjhwvtr("Native action stopped", false);
            long var3 = System.nanoTime();
            if (this.bxlmatrogqhhngijwkl.field_1724 != null && var3 - this.bzjfohmuqmjgnybgapa >= 1000000000L) {
               this.bzjfohmuqmjgnybgapa = var3;
               this.bxlmatrogqhhngijwkl
                  .field_1724
                  .method_7353(class_2561.method_43470("[Bullet] " + this.bbmhjtpwzmcvrguvfwy() + ": native action stopped."), false);
            }
         } finally {
            this.bqdyjafioxmoymenwwz = false;
         }
      }
   }

   private boolean sameContext() {
      return this.bzovqxpfdeampmnceco != null
         && this.bzovqxpfdeampmnceco == this.bxlmatrogqhhngijwkl.field_1724
         && this.brxymbooqbonqogubng == this.bxlmatrogqhhngijwkl.field_1687
         && this.bssjifcbliuubueddkh == this.bxlmatrogqhhngijwkl.method_1562()
         && this.bxlmatrogqhhngijwkl.field_1761 != null;
   }

   private boolean boutjetoseqbzlyuikw() {
      return this.bqdyjafioxmoymenwwz
         && this.sameContext()
         && this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
         && !briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()
         && this.brjvfagaimjddilxalu()
         && (bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this) || !this.bjtllsdzzkunwudexjh.active() && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null);
   }

   private void byhvlcqodmxdyseynel() {
      if (!this.bhwbetlomjdcihiuhwc.active() || !this.sameContext()) {
         this.bjtllsdzzkunwudexjh.bvikeqqfbhhcdpzhkss();
      } else if (this.brjvfagaimjddilxalu() && this.bdyoawrbljahdmcyqqi(this.bhwbetlomjdcihiuhwc.bggscnvkkmkqmvvsljj().cartHit().method_17784())) {
         class_243 var1 = this.bhwbetlomjdcihiuhwc.aim();
         if (var1 != null && !this.bdyoawrbljahdmcyqqi(var1)) {
            this.bjbuqboszjjecjhwvtr("The cart must stay in front of you", true);
         } else {
            if (var1 == null) {
               this.bjtllsdzzkunwudexjh.bupjcdexpmkvgzzrtxp();
            } else {
               this.bjtllsdzzkunwudexjh
                  .benumylyzzmtucdkghr(
                     var1,
                     this.bhwbetlomjdcihiuhwc.bbuzvnqilfckulzoppg() == bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PROTECT && this.blbvzrwyqwpuukodvvq != null
                  );
            }
         }
      } else {
         this.bjbuqboszjjecjhwvtr("The cart must stay in front of you", true);
      }
   }

   private boolean bdfnjbzvbabjyfsolbg(int var1) {
      if (!this.sameContext()
         || var1 < 0
         || var1 > 8
         || this.bhyjbvmdbusyktsroac != this.bzovqxpfdeampmnceco.method_31548().method_67532()
         || briqjsvflebwnawlima.bgemblwshnypeptdttb()) {
         return false;
      } else if (this.bhyjbvmdbusyktsroac == var1) {
         return true;
      } else {
         class_634 var2 = this.bxlmatrogqhhngijwkl.method_1562();
         if (var2 != null && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bzovqxpfdeampmnceco, this.brxymbooqbonqogubng, var2.method_48296())) {
            byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bzovqxpfdeampmnceco, this.brxymbooqbonqogubng, var1, this.bbmhjtpwzmcvrguvfwy());
            this.bzovqxpfdeampmnceco.method_31548().method_61496(var1);
            this.bhyjbvmdbusyktsroac = var1;
            return true;
         } else {
            return false;
         }
      }
   }

   private void restore() {
      if (!this.sameContext() || this.bhyjbvmdbusyktsroac != this.bzovqxpfdeampmnceco.method_31548().method_67532()) {
         this.bchbqtzxbhemnukkdea();
      } else if (this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()) {
         if (this.bevvifzksdojbjnjvcy >= 0 && this.bevvifzksdojbjnjvcy < 9 && this.bdfnjbzvbabjyfsolbg(this.bevvifzksdojbjnjvcy)) {
            this.bchbqtzxbhemnukkdea();
         }
      }
   }

   protected final void bjbuqboszjjecjhwvtr(String var1, boolean var2) {
      if (!this.bcufhfocmwbhgytwhgh) {
         this.bcufhfocmwbhgytwhgh = true;

         try {
            this.bhwbetlomjdcihiuhwc.bobwzwehhhdsnmvhjhg();
         } finally {
            if (!var2) {
               this.bchbqtzxbhemnukkdea();
            }

            this.bnfiksxhvqhbkefhdec = var1;
            this.bcufhfocmwbhgytwhgh = false;
         }
      }
   }

   private void bsvyhfkbtjrfxefyzpt() {
      try {
         this.bqotmndhtnxfhznhxnu.bobwzwehhhdsnmvhjhg();
      } finally {
         this.blbvzrwyqwpuukodvvq = null;
         this.bjtllsdzzkunwudexjh.bupjcdexpmkvgzzrtxp();
         this.restorePending = this.sameContext()
            && this.bevvifzksdojbjnjvcy >= 0
            && this.bhyjbvmdbusyktsroac == this.bzovqxpfdeampmnceco.method_31548().method_67532();
         this.bivgmijkieteppoqphj = 0;
         if (!this.restorePending) {
            this.bchbqtzxbhemnukkdea();
         }
      }
   }

   private void bchbqtzxbhemnukkdea() {
      this.bjtllsdzzkunwudexjh.bvikeqqfbhhcdpzhkss();
      this.bzovqxpfdeampmnceco = null;
      this.brxymbooqbonqogubng = null;
      this.bssjifcbliuubueddkh = null;
      this.bgelertwutslbsegcke = null;
      this.btpxrrwmfadpmvtctav = null;
      this.bevvifzksdojbjnjvcy = this.bhyjbvmdbusyktsroac = -1;
      this.restorePending = false;
      this.bqtivywenoahtapstrm = null;
      this.bsqjahkibmggugavpva = null;
      this.bivgmijkieteppoqphj = 0;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bshgvdkphwswdikuxhz = false;
      this.bjbuqboszjjecjhwvtr("Disabled", false);
      this.bjtllsdzzkunwudexjh.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bggnebwdedsewjirkpm();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bnfiksxhvqhbkefhdec;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.bxcmzwtescimhyxpjlm() && this.bjtllsdzzkunwudexjh.active();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 33;
   }

   @Override
   public boolean bdgvtigfgiazuracmya() {
      return this.bxcmzwtescimhyxpjlm() && this.bhwbetlomjdcihiuhwc.active();
   }

   public final btewvctgzwuxdhjclwb bpicvucflpraodippvr() {
      return this.bjtllsdzzkunwudexjh;
   }

   protected final boolean bqvfnbleutdmpguxhqn(Predicate<class_1799> var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null && bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724, var1);
   }

   public static boolean bxhalziuoxdqhqptgba(class_1799 var0) {
      return !var0.method_31574(class_1802.field_8399)
         ? false
         : ((class_9278)var0.method_58695(class_9334.field_49649, class_9278.field_49298))
            .method_57437()
            .stream()
            .anyMatch(var0x -> var0x.method_31573(class_3489.field_18317));
   }

   protected final boolean blklinadntqrwjehngz(class_1799 var1) {
      return var1.method_31574(class_1802.field_8102)
         && byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var1, class_1893.field_9126, this.bxlmatrogqhhngijwkl.field_1687) > 0
         && (!this.basehwttcmxukztdkmk() || this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != this.bxlmatrogqhhngijwkl.field_1724.method_6079());
   }

   private class_243 btewvctgzwuxdhjclwb(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
      return var1.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW
         ? bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var1, null)
         : var1.shot();
   }

   private boolean benumylyzzmtucdkghr(class_243 var1, class_2338 var2, class_3965 var3) {
      class_243 var4 = class_243.method_24953(var2);
      return this.bdyoawrbljahdmcyqqi(var4)
         && this.bdyoawrbljahdmcyqqi(var3.method_17784())
         && btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.method_73189(), var1, var4);
   }

   private boolean buuyrxecmnewlfpbuqn() {
      return this.sameContext()
         && this.bsqjahkibmggugavpva != null
         && this.bzovqxpfdeampmnceco.method_6115()
         && this.bzovqxpfdeampmnceco.method_6058() == this.bqtivywenoahtapstrm
         && this.bzovqxpfdeampmnceco.method_6030() == this.bsqjahkibmggugavpva;
   }

   private final class benumylyzzmtucdkghr implements bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw {
      @Override
      public boolean bdyoawrbljahdmcyqqi(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687 != null
            && bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.rail()).method_26164(class_3481.field_15463);
      }

      @Override
      public boolean busugkvussucgmynkpp() {
         return bvgzgwrclrwtmyyzdmz.this.bqvfnbleutdmpguxhqn(var0 -> var0.method_31574(class_1802.field_8129));
      }

      @Override
      public int bgjivjpsnibeikkbyle() {
         return bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724 == null
            ? 0
            : bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw(bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var0 -> var0.method_31574(class_1802.field_8069))
               + (
                  bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8069)
                     ? bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7947()
                     : 0
               );
      }

      @Override
      public boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bqotmndhtnxfhznhxnu.bkctflqpmnptkckehdv(var1);
      }

      @Override
      public boolean bofrwejyqwmbvjwzmja() {
         return !bvgzgwrclrwtmyyzdmz.this.boutjetoseqbzlyuikw()
            || bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724.method_6115() && !bvgzgwrclrwtmyyzdmz.this.buuyrxecmnewlfpbuqn();
      }

      @Override
      public boolean btewvctgzwuxdhjclwb(class_243 var1) {
         return bvgzgwrclrwtmyyzdmz.this.bdyoawrbljahdmcyqqi(var1) && bvgzgwrclrwtmyyzdmz.this.bjtllsdzzkunwudexjh.bxqegnymqbwnrqvpjqo(var1);
      }

      @Override
      public class_243 bzkstwxwvmfnbzwwxya(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         class_3965 var2 = bvgzgwrclrwtmyyzdmz.this.bduerghvnfxovuowvek(var1.rail());
         return var2 == null ? null : var2.method_17784();
      }

      @Override
      public class_243 bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2) {
         return bvgzgwrclrwtmyyzdmz.this.bqotmndhtnxfhznhxnu.bkctflqpmnptkckehdv(var1, var2);
      }

      @Override
      public void bhxqotgssmnhsolyerz(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         Set var2 = var1.fire() != null && !var1.rail().equals(var1.fire()) ? Set.of(var1.rail(), var1.fire()) : Set.of(var1.rail());
         class_243 var3 = bhxqotgssmnhsolyerz.bqvfnbleutdmpguxhqn(var1.rail(), bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.rail()));
         bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq = btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
            bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687,
            bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724,
            var3,
            var2,
            true,
            (var2x, var3x) -> bvgzgwrclrwtmyyzdmz.this.basehwttcmxukztdkmk() && var1.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW
               ? com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var1, var2x, var3x
               )
               : bhxqotgssmnhsolyerz.benumylyzzmtucdkghr(
                  bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var1, var2x, var3x
               ),
            (var2x, var3x) -> bvgzgwrclrwtmyyzdmz.this.benumylyzzmtucdkghr(var3, var2x, var3x)
         );
      }

      @Override
      public class_243 bjbuqboszjjecjhwvtr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         if (bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq != null) {
            class_243 var2 = bhxqotgssmnhsolyerz.bqvfnbleutdmpguxhqn(
               var1.rail(), bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.rail())
            );
            if (!bvgzgwrclrwtmyyzdmz.this.benumylyzzmtucdkghr(
               var2, bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq.cell(), bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq.hit()
            )) {
               bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq = null;
            }
         }

         return bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq == null ? null : bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq.hit().method_17784();
      }

      @Override
      public bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bupjcdexpmkvgzzrtxp(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc
            .bkctflqpmnptkckehdv(var0 -> var0.method_31574(class_1802.field_8129), bvgzgwrclrwtmyyzdmz.this.bduerghvnfxovuowvek(var1.rail()))
            .submission();
      }

      @Override
      public boolean bxncoqjatpdqxpxgouc(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bqotmndhtnxfhznhxnu.benumylyzzmtucdkghr(var1);
      }

      @Override
      public boolean bsxubcxqdnuuobulofm(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2) {
         return bvgzgwrclrwtmyyzdmz.this.bqotmndhtnxfhznhxnu.benumylyzzmtucdkghr(var1, var2);
      }

      @Override
      public boolean bxdqzobyltkxlokvcvp(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return this.bdyoawrbljahdmcyqqi(var1)
            && !bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(
               bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var1.rail()
            )
            && bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var1.cartHit().method_17784());
      }

      @Override
      public bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bduerghvnfxovuowvek(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc.bkctflqpmnptkckehdv(var0 -> var0.method_31574(class_1802.field_8069), var1.cartHit()).submission();
      }

      @Override
      public int barmyywqevseuzkmjfd(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl
            .field_1687
            .method_8390(
               class_1701.class,
               bhxqotgssmnhsolyerz.bgwhwihbukxgcmfkmlw(bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, var1.rail()),
               var0 -> var0.method_5805()
            )
            .size();
      }

      @Override
      public bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx bgqurtxjxahwllrsdlj(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         if (bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq == null) {
            return bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx.FINISHED;
         } else {
            bssjifcbliuubueddkh.bkctflqpmnptkckehdv var2 = bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc
               .bkctflqpmnptkckehdv(
                  var1x -> var1x.method_31574(bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq.item()), bvgzgwrclrwtmyyzdmz.this.blbvzrwyqwpuukodvvq.hit()
               );
            return var2.withheldBeforeUse() ? bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx.CONTINUE : bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx.FINISHED;
         }
      }

      @Override
      public void bzntfopokkcwqcswbtz() {
         bvgzgwrclrwtmyyzdmz.this.bsvyhfkbtjrfxefyzpt();
      }
   }

   private final class bkctflqpmnptkckehdv implements brtrqdjaojhkiehriqq.benumylyzzmtucdkghr {
      @Override
      public boolean bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return var1.fire() != null && bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.fire()).method_27852(class_2246.field_10036);
      }

      @Override
      public boolean byopkihvgfjhyjhakux() {
         return bvgzgwrclrwtmyyzdmz.this.bqvfnbleutdmpguxhqn(var0 -> var0.method_31574(class_1802.field_8884));
      }

      @Override
      public boolean bpgzmiibcpzsgbglcun() {
         return bvgzgwrclrwtmyyzdmz.this.bqvfnbleutdmpguxhqn(bvgzgwrclrwtmyyzdmz::bxhalziuoxdqhqptgba);
      }

      @Override
      public boolean bdfsrbfvshksoddmncj() {
         return bvgzgwrclrwtmyyzdmz.this.bqvfnbleutdmpguxhqn(bvgzgwrclrwtmyyzdmz.this::blklinadntqrwjehngz);
      }

      @Override
      public class_243 bsxubcxqdnuuobulofm(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         class_3965 var2 = bhxqotgssmnhsolyerz.benumylyzzmtucdkghr(
            bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var1.fire()
         );
         return var2 == null ? null : var2.method_17784();
      }

      @Override
      public class_243 bgwhwihbukxgcmfkmlw(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.btewvctgzwuxdhjclwb(var1);
      }

      @Override
      public class_243 brtrqdjaojhkiehriqq(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         if (!bvgzgwrclrwtmyyzdmz.this.basehwttcmxukztdkmk()) {
            return var1.shot();
         } else {
            int var2 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
            if (var1 != bvgzgwrclrwtmyyzdmz.this.bgelertwutslbsegcke || var2 != bvgzgwrclrwtmyyzdmz.this.bextbsyhprdsqngrxcw) {
               bvgzgwrclrwtmyyzdmz.this.bgelertwutslbsegcke = var1;
               bvgzgwrclrwtmyyzdmz.this.bextbsyhprdsqngrxcw = var2;
               bvgzgwrclrwtmyyzdmz.this.btpxrrwmfadpmvtctav = com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco, var1
               );
            }

            return bvgzgwrclrwtmyyzdmz.this.btpxrrwmfadpmvtctav;
         }
      }

      @Override
      public bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bqvfnbleutdmpguxhqn(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc
            .bkctflqpmnptkckehdv(
               var0 -> var0.method_31574(class_1802.field_8884),
               bhxqotgssmnhsolyerz.benumylyzzmtucdkghr(
                  bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1724, var1.fire()
               )
            )
            .submission();
      }

      @Override
      public boolean bvgzgwrclrwtmyyzdmz(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return !bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl
            .field_1687
            .method_8390(
               class_1701.class,
               bhxqotgssmnhsolyerz.bgwhwihbukxgcmfkmlw(bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, var1.rail()),
               class_1297::method_5805
            )
            .isEmpty();
      }

      @Override
      public boolean bssjifcbliuubueddkh(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.btewvctgzwuxdhjclwb(var1) != null;
      }

      @Override
      public bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bhchzcpptyvoksmewkr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc.bvgzgwrclrwtmyyzdmz(bvgzgwrclrwtmyyzdmz::bxhalziuoxdqhqptgba).submission();
      }

      @Override
      public boolean bnfyzpqfcnwrgisclox() {
         return bvgzgwrclrwtmyyzdmz.this.buuyrxecmnewlfpbuqn();
      }

      @Override
      public boolean bfylvpoblkiqrvnhiio() {
         return bvgzgwrclrwtmyyzdmz.this.buuyrxecmnewlfpbuqn()
            && bvgzgwrclrwtmyyzdmz.this.blklinadntqrwjehngz(bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco.method_6030());
      }

      @Override
      public bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bydaecpdhevjeruicpz() {
         bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1 = bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc
            .bssjifcbliuubueddkh(bvgzgwrclrwtmyyzdmz.this::blklinadntqrwjehngz);
         if (var1.accepted() && var1.activeUse() != null) {
            bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm = var1.hand();
            bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva = var1.activeUse();
         }

         return var1.submission();
      }

      @Override
      public boolean btktsyzjpevueiiqpxe(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         if (!bvgzgwrclrwtmyyzdmz.this.buuyrxecmnewlfpbuqn()) {
            return false;
         } else if (!bvgzgwrclrwtmyyzdmz.this.basehwttcmxukztdkmk()) {
            return bhxqotgssmnhsolyerz.bfxqezogxjgsojjjzvw(
               bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco, var1
            );
         } else {
            int var2 = bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco.method_6048();
            float var3 = bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco.method_36454();
            float var4 = bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco.method_36455();
            if (!bvgzgwrclrwtmyyzdmz.this.brjvfagaimjddilxalu()
               || !com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687, bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco, var1, var3, var4, var2
               )) {
               return false;
            } else if (bdouxrpiozhfqfxdiem.bhvdvppnlbjgaonttre(var3, var4)) {
               return true;
            } else {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               return var5 != null
                  && var5.pitch() >= 0.0F
                  && com.bulletclient.client.util.cart.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                     bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1687,
                     bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco,
                     var1,
                     var5.yaw(),
                     var5.pitch(),
                     var2
                  );
            }
         }
      }

      @Override
      public void bkfltxsnnyyfltopxdw() {
         boolean var1 = bvgzgwrclrwtmyyzdmz.this.buuyrxecmnewlfpbuqn()
            && bvgzgwrclrwtmyyzdmz.this.brjvfagaimjddilxalu()
            && bvgzgwrclrwtmyyzdmz.this.bhwbetlomjdcihiuhwc.bggscnvkkmkqmvvsljj() != null
            && bvgzgwrclrwtmyyzdmz.this.bdyoawrbljahdmcyqqi(bvgzgwrclrwtmyyzdmz.this.bhwbetlomjdcihiuhwc.bggscnvkkmkqmvvsljj().shot());
         if (bvgzgwrclrwtmyyzdmz.this.basehwttcmxukztdkmk() && !var1) {
            this.bolksjalsodjuhgiytk();
         } else {
            class_1268 var2 = bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm;
            class_1799 var3 = bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva;
            bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva = null;
            bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm = null;
            if (var1) {
               bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc.bkctflqpmnptkckehdv(bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco, var2, var3);
            }
         }
      }

      @Override
      public void bolksjalsodjuhgiytk() {
         if (!bvgzgwrclrwtmyyzdmz.this.basehwttcmxukztdkmk()) {
            if (bvgzgwrclrwtmyyzdmz.this.buuyrxecmnewlfpbuqn()) {
               bvgzgwrclrwtmyyzdmz.this.bbejfeuiygmbkzufysc
                  .bkctflqpmnptkckehdv(
                     bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco, bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm, bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva
                  );
            }

            bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm = null;
            bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva = null;
         } else {
            class_746 var1 = bvgzgwrclrwtmyyzdmz.this.bzovqxpfdeampmnceco;
            class_1799 var2 = bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva;
            class_1268 var3 = bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm;
            bvgzgwrclrwtmyyzdmz.this.bqtivywenoahtapstrm = null;
            bvgzgwrclrwtmyyzdmz.this.bsqjahkibmggugavpva = null;
            if (var1 != null
               && bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.method_18854()
               && var3 == class_1268.field_5808
               && var2 != null
               && var1.method_6115()
               && var1.method_6058() == var3
               && var1.method_6030() == var2) {
               var1.method_6021();
               if (bvgzgwrclrwtmyyzdmz.this.sameContext()) {
                  class_1661 var4 = var1.method_31548();
                  MultiPlayerGameModeAccessor var5 = (MultiPlayerGameModeAccessor)bvgzgwrclrwtmyyzdmz.this.bxlmatrogqhhngijwkl.field_1761;
                  int var6 = var4.method_67532();

                  try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var7 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(bvgzgwrclrwtmyyzdmz.this.bbmhjtpwzmcvrguvfwy())) {
                     if (var6 != bvgzgwrclrwtmyyzdmz.this.bhyjbvmdbusyktsroac) {
                        var5.bullet$ensureHasSentCarriedItem();
                        return;
                     }

                     int var8 = (var6 + 1) % 9;
                     byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                        var1, bvgzgwrclrwtmyyzdmz.this.brxymbooqbonqogubng, var8, bvgzgwrclrwtmyyzdmz.this.bbmhjtpwzmcvrguvfwy()
                     );
                     var4.method_61496(var8);

                     try {
                        var5.bullet$ensureHasSentCarriedItem();
                     } finally {
                        if (bvgzgwrclrwtmyyzdmz.this.sameContext() && var4.method_67532() == var8) {
                           byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                              var1, bvgzgwrclrwtmyyzdmz.this.brxymbooqbonqogubng, var6, bvgzgwrclrwtmyyzdmz.this.bbmhjtpwzmcvrguvfwy()
                           );
                           var4.method_61496(var6);
                           var5.bullet$ensureHasSentCarriedItem();
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
