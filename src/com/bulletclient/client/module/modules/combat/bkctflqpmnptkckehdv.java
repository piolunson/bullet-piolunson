package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import java.util.ArrayList;
import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_7923;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bkctflqpmnptkckehdv extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bghotiehdzdzpgpihdj = 128;
   private static bkctflqpmnptkckehdv bpbchpfjalkkqeeadyu;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boljlrncitutrnbthlr;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfzokqpmqhxxxzttyfw;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bapgfgafxbewaedpzqm;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bihneqchoevdngvgbqb;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bsbsfgxodnquxoxhplr;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bussjtllxefmgtrrmin;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqrgukopogkdooqzefu;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bktzrmjhyxipbkgohbc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvyzndavbvstnrkbgcg;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxudidcmgdqoyjtrsqi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgroprpjjowvmltakwc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbjjsjnzyqnsdeiobti;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brnfjuguebynmpjigzo;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcokznnuidxremyfozr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw binctkacgphwtyugrwj;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxiiwilzluecuzowieb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsbuihdmcxbpgiaplce;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxgvgcxphnyvcqyejkb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhsxhdvwnofogullngf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkrjvjafjvtrtoggfxt;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgqwmmwspjnzmjqupfp;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bywbxpdfloxjywenjhk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdwypmppicbjwvqjsfo;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqearpinofjmczdaqau;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm brasdpwkndfohmqqixk;
   private final com.bulletclient.client.util.bdyoawrbljahdmcyqqi biohlooxupwqgrguozd = new com.bulletclient.client.util.bdyoawrbljahdmcyqqi();
   private class_1297 blermuwqwglifbydryh;
   private Object bymervjplwcdklytlot;
   private class_1309 berrngmdgxksiozpbkt;
   private boolean bfsmnjplwugazreflyd;
   private float bbknooczreppbzqrbjh;
   private float bohztshchapngihytad;
   private double buawoxauzknrwnompbn;
   private double btacxhfeiymzdbfhvjv;
   private String bnfiksxhvqhbkefhdec = "Disabled";
   private double bkkazwuyezfrfdmugbz;
   private double bxpwazcmobbtpdgztaw;
   private int bdkkhsuteathgvnoqcl;
   private int buzrurjxjffiljatvbg;
   private boolean buzmnfaasukeviomwdm;
   private long bnerxchybovfqfmgdaf;

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.boljlrncitutrnbthlr.bftnhtyrririhlmzfns();
   }

   public static bkctflqpmnptkckehdv bjcrziyjvlrbrxhqnou() {
      return bpbchpfjalkkqeeadyu;
   }

   public bkctflqpmnptkckehdv() {
      super(
         "AimAssist",
         "Visible camera assistance; separate axis speeds and optional On Click",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bpbchpfjalkkqeeadyu = this;
      this.boljlrncitutrnbthlr = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Math", "Smooth", "Smooth", "Linear"));
      this.bfzokqpmqhxxxzttyfw = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Vector", "Direct", "Direct", "Lead"));
      this.brnfjuguebynmpjigzo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Prediction ms", 40.0, 0.0, 100.0, false, 5.0),
         () -> this.bfzokqpmqhxxxzttyfw.bzasaihdbjxonxhsoky("Lead")
      );
      this.bapgfgafxbewaedpzqm = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Point", "Body", "Body", "Head", "Closest"));
      this.bussjtllxefmgtrrmin = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Multipoint %", "multipoint_v3", 50.0, 0.0, 100.0, false, 1.0)
      );
      this.bihneqchoevdngvgbqb = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Target Priority", "Crosshair", "Crosshair", "Nearest", "Health")
      );
      this.bqrgukopogkdooqzefu = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 4.5, 1.0, 8.0, false, 0.1));
      this.bsbsfgxodnquxoxhplr = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("FOV Mode", "Single", "Single", "Split"));
      this.bktzrmjhyxipbkgohbc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("FOV", 90.0, 5.0, 360.0, false, 1.0),
         () -> this.bsbsfgxodnquxoxhplr.bzasaihdbjxonxhsoky("Single")
      );
      this.bvyzndavbvstnrkbgcg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Horizontal FOV", 90.0, 5.0, 360.0, false, 1.0),
         () -> this.bsbsfgxodnquxoxhplr.bzasaihdbjxonxhsoky("Split")
      );
      this.bxudidcmgdqoyjtrsqi = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical FOV", 60.0, 5.0, 180.0, false, 1.0),
         () -> this.bsbsfgxodnquxoxhplr.bzasaihdbjxonxhsoky("Split")
      );
      this.bgroprpjjowvmltakwc = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Horizontal Speed deg/s", "horizontal_speed_v3", 120.0, 0.0, 360.0, false, 5.0)
      );
      this.bbjjsjnzyqnsdeiobti = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Speed deg/s", "vertical_speed_v3", 75.0, 0.0, 240.0, false, 5.0)
      );
      this.bcokznnuidxremyfozr = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("On Click", "on_click_v3", false));
      this.brasdpwkndfohmqqixk = this.add(new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Item Whitelist"));
      this.binctkacgphwtyugrwj = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", false));
      this.bxiiwilzluecuzowieb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sticky Target", true));
      this.bsbuihdmcxbpgiaplce = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Players", true));
      this.bxgvgcxphnyvcqyejkb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Target Hostile Mobs", "target_mobs", false));
      this.bhsxhdvwnofogullngf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Teammates", true));
      this.bkrjvjafjvtrtoggfxt = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Invisible", true));
      this.bgqwmmwspjnzmjqupfp = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause While Mining", true));
      this.bywbxpdfloxjywenjhk = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause While Using Item", true));
      this.bdwypmppicbjwvqjsfo = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Respect Mouse", true));
      this.bqearpinofjmczdaqau = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug HUD", false));
   }

   public boolean bzczwtgioeqvyxrgpkr() {
      return this.bdbypwtjgwzfcsdlfqe() == null;
   }

   private String bdbypwtjgwzfcsdlfqe() {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return "Paused: AutoBuilder setup";
      } else if (!this.blnkycjhotsdbmeggss()) {
         return "Disabled or license not verified";
      } else if (this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 == null || this.bxlmatrogqhhngijwkl.field_1761 == null) {
         return "No active world";
      } else if (this.bxlmatrogqhhngijwkl.field_1755 != null || this.bxlmatrogqhhngijwkl.method_1493()) {
         return "Paused: menu or game paused";
      } else if (!this.bxlmatrogqhhngijwkl.method_1569()) {
         return "Paused: game unfocused";
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_5805() && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()) {
         if (this.bxlmatrogqhhngijwkl.method_1560() != this.bxlmatrogqhhngijwkl.field_1724) {
            return "Paused: another camera entity";
         } else {
            com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var1 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
            if (var1 != null && var1.blnkycjhotsdbmeggss()) {
               return "Blocked: Freecam";
            } else {
               com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi var2 = com.bulletclient.client.module.modules.render.bdyoawrbljahdmcyqqi.btscrllywmtuiyionwn();
               if (var2 != null && var2.bzczwtgioeqvyxrgpkr()) {
                  return "Blocked: FreeLook";
               } else if (bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr() || btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo() != null) {
                  return "Blocked: another rotation controller";
               } else if (this.bcokznnuidxremyfozr.bmwcsftxhkayxvxszyk() && !this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()) {
                  return "Waiting for held attack (On Click)";
               } else if (this.bgqwmmwspjnzmjqupfp.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1761.method_2923()) {
                  return "Paused while mining";
               } else if (this.bywbxpdfloxjywenjhk.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
                  return "Paused while using item";
               } else if (!this.bsbuihdmcxbpgiaplce.bmwcsftxhkayxvxszyk() && !this.bxgvgcxphnyvcqyejkb.bmwcsftxhkayxvxszyk()) {
                  return "Blocked: both target types disabled";
               } else if (this.bgroprpjjowvmltakwc.bhjfvyxsgudcgswdbor() <= 0.0 && this.bbjjsjnzyqnsdeiobti.bhjfvyxsgudcgswdbor() <= 0.0) {
                  return "Blocked: both axis speeds zero";
               } else {
                  if (!this.brasdpwkndfohmqqixk.bfiabldqeypceaupexb().isEmpty()) {
                     class_2960 var3 = class_7923.field_41178.method_10221(this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909());
                     if (var3 == null || !this.brasdpwkndfohmqqixk.bxchgglfuquhpchhwhf(var3.method_12832())) {
                        return "Blocked: held item whitelist";
                     }
                  }

                  return null;
               }
            }
         }
      } else {
         return "Paused: dead or spectator";
      }
   }

   public void bsxubcxqdnuuobulofm(float var1, float var2) {
      this.bfsmnjplwugazreflyd = this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1755 == null;
      this.bbknooczreppbzqrbjh = var1;
      this.bohztshchapngihytad = var2;
   }

   public void bgwhwihbukxgcmfkmlw(float var1, float var2) {
      if (this.bfsmnjplwugazreflyd) {
         this.bfsmnjplwugazreflyd = false;
         if (Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(this.bbknooczreppbzqrbjh) && Float.isFinite(this.bohztshchapngihytad)) {
            this.buawoxauzknrwnompbn = this.buawoxauzknrwnompbn + ((double)var1 - this.bbknooczreppbzqrbjh);
            this.btacxhfeiymzdbfhvjv = this.btacxhfeiymzdbfhvjv + ((double)var2 - this.bohztshchapngihytad);
         }
      }
   }

   public void bcejmfqorgdenoemocy(String var1) {
      this.bobwzwehhhdsnmvhjhg();
      this.bnfiksxhvqhbkefhdec = var1;
   }

   public void bxdqzobyltkxlokvcvp(float var1) {
      String var2 = this.bdbypwtjgwzfcsdlfqe();
      if (var2 != null) {
         this.bobwzwehhhdsnmvhjhg();
         this.bnfiksxhvqhbkefhdec = var2;
      } else {
         if (this.blermuwqwglifbydryh != this.bxlmatrogqhhngijwkl.field_1724 || this.bymervjplwcdklytlot != this.bxlmatrogqhhngijwkl.field_1687) {
            this.bobwzwehhhdsnmvhjhg();
            this.blermuwqwglifbydryh = this.bxlmatrogqhhngijwkl.field_1724;
            this.bymervjplwcdklytlot = this.bxlmatrogqhhngijwkl.field_1687;
         }

         long var3 = Double.doubleToLongBits(this.bgroprpjjowvmltakwc.bhjfvyxsgudcgswdbor())
            ^ Long.rotateLeft(Double.doubleToLongBits(this.bbjjsjnzyqnsdeiobti.bhjfvyxsgudcgswdbor()), 17)
            ^ this.boljlrncitutrnbthlr.bftnhtyrririhlmzfns().hashCode()
            ^ (this.bdwypmppicbjwvqjsfo.bmwcsftxhkayxvxszyk() ? 1L : 0L);
         if (var3 != this.bnerxchybovfqfmgdaf) {
            this.biohlooxupwqgrguozd.bobwzwehhhdsnmvhjhg();
            this.bnerxchybovfqfmgdaf = var3;
         }

         double var5 = this.buawoxauzknrwnompbn;
         double var7 = this.btacxhfeiymzdbfhvjv;
         this.buawoxauzknrwnompbn = this.btacxhfeiymzdbfhvjv = 0.0;
         float var9 = Float.isFinite(var1) ? class_3532.method_15363(var1, 0.0F, 1.0F) : 1.0F;
         class_243 var10 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(var9);
         float var11 = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
         float var12 = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
         if (Float.isFinite(var11) && Float.isFinite(var12)) {
            com.bulletclient.client.util.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var13 = this.bkctflqpmnptkckehdv(var10, var11, var12, var9);
            if (var13 == null) {
               this.biohlooxupwqgrguozd.bobwzwehhhdsnmvhjhg();
               this.berrngmdgxksiozpbkt = null;
               this.bkkazwuyezfrfdmugbz = this.bxpwazcmobbtpdgztaw = 0.0;
               this.bnfiksxhvqhbkefhdec = this.buzmnfaasukeviomwdm
                  ? "Visibility budget reached; narrow Range / FOV in crowded areas"
                  : (
                     this.bdkkhsuteathgvnoqcl == 0
                        ? "No eligible targets in range (check Target Players / Hostile Mobs)"
                        : "No point inside range/FOV with a clear path"
                  );
            } else {
               if (this.berrngmdgxksiozpbkt != var13.target()) {
                  this.biohlooxupwqgrguozd.bobwzwehhhdsnmvhjhg();
                  this.berrngmdgxksiozpbkt = (class_1309)var13.target();
               }

               com.bulletclient.client.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var14 = var13.aim();
               com.bulletclient.client.util.bdyoawrbljahdmcyqqi.bfxqezogxjgsojjjzvw var15 = this.biohlooxupwqgrguozd
                  .bkctflqpmnptkckehdv(
                     System.nanoTime(),
                     var14.yawError(),
                     var14.pitchError(),
                     var5,
                     var7,
                     this.bgroprpjjowvmltakwc.bhjfvyxsgudcgswdbor(),
                     this.bbjjsjnzyqnsdeiobti.bhjfvyxsgudcgswdbor(),
                     bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                     this.boljlrncitutrnbthlr.bzasaihdbjxonxhsoky("Linear")
                        ? com.bulletclient.client.util.bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr.LINEAR
                        : com.bulletclient.client.util.bdyoawrbljahdmcyqqi.benumylyzzmtucdkghr.SMOOTH,
                     this.bdwypmppicbjwvqjsfo.bmwcsftxhkayxvxszyk()
                  );
               float var16 = var11 + (float)var15.yaw();
               float var17 = class_3532.method_15363(var12 + (float)var15.pitch(), -90.0F, 90.0F);
               this.bkkazwuyezfrfdmugbz = var16 - var11;
               this.bxpwazcmobbtpdgztaw = var17 - var12;
               this.bxlmatrogqhhngijwkl.field_1724.method_36456(var16);
               this.bxlmatrogqhhngijwkl.field_1724.method_36457(var17);
               this.bxlmatrogqhhngijwkl.field_1724.field_5982 = this.bxlmatrogqhhngijwkl.field_1724.field_5982 + (float)this.bkkazwuyezfrfdmugbz;
               this.bxlmatrogqhhngijwkl.field_1724.field_6004 = class_3532.method_15363(
                  this.bxlmatrogqhhngijwkl.field_1724.field_6004 + (float)this.bxpwazcmobbtpdgztaw, -90.0F, 90.0F
               );
               this.bnfiksxhvqhbkefhdec = var15.yielding()
                  ? "Yielding to mouse"
                  : (
                     var15.seconds() == 0.0
                        ? "Target acquired"
                        : (this.bkkazwuyezfrfdmugbz == 0.0 && this.bxpwazcmobbtpdgztaw == 0.0 ? "On target / accumulating mouse quantum" : "Tracking")
                  );
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
            this.bnfiksxhvqhbkefhdec = "Paused: invalid view angles";
         }
      }
   }

   private com.bulletclient.client.util.bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<class_1309> bkctflqpmnptkckehdv(
      class_243 var1, float var2, float var3, float var4
   ) {
      ArrayList var5 = new ArrayList();
      this.bdkkhsuteathgvnoqcl = 0;
      double var6 = this.bqrgukopogkdooqzefu.bhjfvyxsgudcgswdbor() * this.bqrgukopogkdooqzefu.bhjfvyxsgudcgswdbor();

      for (class_1297 var9 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
         if (var9 instanceof class_1309 var10 && this.bkctflqpmnptkckehdv(var10)) {
            class_243 var11 = new class_243(
               class_3532.method_16436(var4, var10.field_6038, var10.method_23317()),
               class_3532.method_16436(var4, var10.field_5971, var10.method_23318()),
               class_3532.method_16436(var4, var10.field_5989, var10.method_23321())
            );
            class_238 var12 = var10.method_5829().method_997(var11.method_1020(var10.method_73189()));
            if (!(var12.method_17939() <= 0.0) && !(var12.method_17940() <= 0.0) && !(var12.method_17941() <= 0.0)) {
               class_243 var13 = new class_243(
                  class_3532.method_15350(var1.field_1352, var12.field_1323, var12.field_1320),
                  class_3532.method_15350(var1.field_1351, var12.field_1322, var12.field_1325),
                  class_3532.method_15350(var1.field_1350, var12.field_1321, var12.field_1324)
               );
               if (!(var1.method_1025(var13) > var6)) {
                  this.bdkkhsuteathgvnoqcl++;
                  com.bulletclient.client.util.btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm var14 = new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bsxubcxqdnuuobulofm(
                     bqvfnbleutdmpguxhqn(var1),
                     var2,
                     var3,
                     this.bqrgukopogkdooqzefu.bhjfvyxsgudcgswdbor(),
                     this.bsbsfgxodnquxoxhplr.bzasaihdbjxonxhsoky("Split"),
                     this.bsbsfgxodnquxoxhplr.bzasaihdbjxonxhsoky("Split")
                        ? this.bvyzndavbvstnrkbgcg.bhjfvyxsgudcgswdbor()
                        : this.bktzrmjhyxipbkgohbc.bhjfvyxsgudcgswdbor(),
                     this.bsbsfgxodnquxoxhplr.bzasaihdbjxonxhsoky("Split") ? this.bxudidcmgdqoyjtrsqi.bhjfvyxsgudcgswdbor() : 180.0,
                     this.bxslcncnohwmqkuabeq(),
                     this.bussjtllxefmgtrrmin.bhjfvyxsgudcgswdbor(),
                     this.bssjifcbliuubueddkh(var10)
                  );
                  var5.add(
                     new com.bulletclient.client.util.bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr<>(
                        var10,
                        var10.method_5628(),
                        new com.bulletclient.client.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(
                           var12.field_1323, var12.field_1322, var12.field_1321, var12.field_1320, var12.field_1325, var12.field_1324
                        ),
                        var14,
                        var10.method_6032() + var10.method_6067()
                     )
                  );
               }
            }
         }
      }

      com.bulletclient.client.util.bupjcdexpmkvgzzrtxp.bfxqezogxjgsojjjzvw var15 = com.bulletclient.client.util.bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(
         var5,
         this.berrngmdgxksiozpbkt == null ? Integer.MIN_VALUE : this.berrngmdgxksiozpbkt.method_5628(),
         this.brtwzfwzsuffpfcmwal(),
         this.bxiiwilzluecuzowieb.bmwcsftxhkayxvxszyk(),
         this.binctkacgphwtyugrwj.bmwcsftxhkayxvxszyk(),
         128,
         (var2x, var3x) -> this.bkctflqpmnptkckehdv(var1, var3x)
      );
      this.buzrurjxjffiljatvbg = var15.casts();
      this.buzmnfaasukeviomwdm = var15.limited();
      return var15.selected();
   }

   private boolean bkctflqpmnptkckehdv(class_1309 var1) {
      if (var1 != this.bxlmatrogqhhngijwkl.field_1724
         && !var1.method_31481()
         && var1.method_5805()
         && !var1.method_7325()
         && var1.method_5863()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)) {
         if (var1 instanceof class_1657
            ? this.bsbuihdmcxbpgiaplce.bmwcsftxhkayxvxszyk()
            : var1 instanceof class_1588 && this.bxgvgcxphnyvcqyejkb.bmwcsftxhkayxvxszyk()) {
            return this.bkrjvjafjvtrtoggfxt.bmwcsftxhkayxvxszyk() && var1.method_5767()
               ? false
               : !this.bhsxhdvwnofogullngf.bmwcsftxhkayxvxszyk() || !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_243 var1, com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw var2) {
      return this.binctkacgphwtyugrwj.bmwcsftxhkayxvxszyk()
         ? true
         : this.bxlmatrogqhhngijwkl
               .field_1687
               .method_17742(
                  new class_3959(
                     var1, new class_243(var2.x(), var2.y(), var2.z()), class_3960.field_17558, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724
                  )
               )
               .method_17783()
            == class_240.field_1333;
   }

   private com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bssjifcbliuubueddkh(class_1297 var1) {
      if (!this.bfzokqpmqhxxxzttyfw.bzasaihdbjxonxhsoky("Lead")) {
         return new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(0.0, 0.0, 0.0);
      } else {
         double var2 = this.brnfjuguebynmpjigzo.bhjfvyxsgudcgswdbor() / 50.0;
         return new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(
            class_3532.method_15350((var1.method_23317() - var1.field_6014) * var2, -0.3, 0.3),
            class_3532.method_15350((var1.method_23318() - var1.field_6036) * var2, -0.3, 0.3),
            class_3532.method_15350((var1.method_23321() - var1.field_5969) * var2, -0.3, 0.3)
         );
      }
   }

   private com.bulletclient.client.util.btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx bxslcncnohwmqkuabeq() {
      return this.bapgfgafxbewaedpzqm.bzasaihdbjxonxhsoky("Head")
         ? com.bulletclient.client.util.btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.HEAD
         : (
            this.bapgfgafxbewaedpzqm.bzasaihdbjxonxhsoky("Closest")
               ? com.bulletclient.client.util.btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.CLOSEST
               : com.bulletclient.client.util.btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx.BODY
         );
   }

   private com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr brtwzfwzsuffpfcmwal() {
      return this.bihneqchoevdngvgbqb.bzasaihdbjxonxhsoky("Nearest")
         ? com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr.NEAREST
         : (
            this.bihneqchoevdngvgbqb.bzasaihdbjxonxhsoky("Health")
               ? com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr.HEALTH
               : com.bulletclient.client.util.bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr.CROSSHAIR
         );
   }

   private static com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw bqvfnbleutdmpguxhqn(class_243 var0) {
      return new com.bulletclient.client.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.biohlooxupwqgrguozd.bobwzwehhhdsnmvhjhg();
      this.blermuwqwglifbydryh = null;
      this.bymervjplwcdklytlot = null;
      this.berrngmdgxksiozpbkt = null;
      this.bfsmnjplwugazreflyd = false;
      this.buawoxauzknrwnompbn = this.btacxhfeiymzdbfhvjv = this.bkkazwuyezfrfdmugbz = this.bxpwazcmobbtpdgztaw = 0.0;
      this.bdkkhsuteathgvnoqcl = 0;
      this.buzrurjxjffiljatvbg = 0;
      this.buzmnfaasukeviomwdm = false;
      this.bnerxchybovfqfmgdaf = 0L;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
      this.bnfiksxhvqhbkefhdec = "Waiting for world / frame";
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
      this.bnfiksxhvqhbkefhdec = "Disabled";
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      String var1 = this.bdbypwtjgwzfcsdlfqe();
      if (var1 != null) {
         this.bobwzwehhhdsnmvhjhg();
         this.bnfiksxhvqhbkefhdec = var1;
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (this.bqearpinofjmczdaqau.bmwcsftxhkayxvxszyk()) {
         String var3 = this.bdbypwtjgwzfcsdlfqe();
         String[] var4 = new String[]{
            "AimAssist: " + (var3 == null ? this.bnfiksxhvqhbkefhdec : var3),
            "Target: "
               + (this.berrngmdgxksiozpbkt == null ? "none" : this.berrngmdgxksiozpbkt.method_5477().getString())
               + " | Eligible nearby: "
               + this.bdkkhsuteathgvnoqcl,
            String.format(
               Locale.ROOT,
               "Yaw %.3f / Pitch %.3f deg | On Click: %s",
               this.bkkazwuyezfrfdmugbz,
               this.bxpwazcmobbtpdgztaw,
               this.bcokznnuidxremyfozr.bmwcsftxhkayxvxszyk() ? "on" : "off"
            ),
            "Visibility casts: " + this.buzrurjxjffiljatvbg + "/128" + (this.buzmnfaasukeviomwdm ? " (limited)" : "")
         };
         byte var5 = 48;

         for (String var9 : var4) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 2, var5 - 2, this.bxlmatrogqhhngijwkl.field_1772.method_1727(var9) + 4, 12, Integer.MIN_VALUE);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.bxlmatrogqhhngijwkl.field_1772, var9, 4, var5, -1);
            var5 += 13;
         }
      }
   }
}
