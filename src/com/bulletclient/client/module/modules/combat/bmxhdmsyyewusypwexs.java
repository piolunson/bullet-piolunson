package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bhapaoucoksdlnuxexu;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.bltbyttwngqgzxowjpf;
import com.bulletclient.client.util.bnngitpsxpsnrdtodub;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btaeezyvjthnyopwyhc;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bxomnupkwzkrcmkfbih;
import net.minecraft.class_10185;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bmxhdmsyyewusypwexs extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static bmxhdmsyyewusypwexs brgpsbijptaqcclodwr;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bldzqamghmfzqkhgiuf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Rotation", "Rotation", "Strafe")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boqvuhazvxdpnncqsdk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Side", "Left", "Left", "Right")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxfqbueejfkyxzdtwah = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Angle", 45.0, 0.0, 90.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhovaistjwuymwxyqmc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 3.5, 1.0, 4.5, false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw beicjxixzdhgixagorv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only While Attacking", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpoznkrnbieaxcuohek = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Air Strafe", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvydzemmnzndbimepcp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only With Knockback", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfizqiymsdnzzwofdcj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false)
   );
   private final bnngitpsxpsnrdtodub bzejhfijuphazplitgu = new bnngitpsxpsnrdtodub();
   private Object blcuianxrokctuxrgfl;
   private Object bmazwgvaeunimdqtjsq;
   private String bionfeexyhaekslvlsj = "";
   private long brmlpplxpdavmymuart = -2147483648L;
   private class_1309 bnhjuuzbtwpnyqsllju;
   private class_746 bjgpiuyxzfxfoicnnsy;
   private Object bsurgomfizoeapuuanf;
   private class_1799 bkdofoiebojynzflwtr;
   private int bjkwdtvdtospucxqaol;
   private int bbekixwyvnlgbdnhkoi;
   private float bscltemywvgotemlctz;
   private float blgjpfqxnvloppxrcnh;
   private boolean bvmhmhohuesxapplsjp;

   public bmxhdmsyyewusypwexs() {
      super(
         "KnockbackDistribution",
         "Direct sprint-hit knockback with hidden rotation; angle is limited by valid native contact",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      this.bxlrbwggitbjmynjyzm(-1);
      brgpsbijptaqcclodwr = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
      this.bpoznkrnbieaxcuohek.benumylyzzmtucdkghr(() -> this.bldzqamghmfzqkhgiuf.bzasaihdbjxonxhsoky("Strafe"));
      this.beicjxixzdhgixagorv.benumylyzzmtucdkghr(() -> this.bldzqamghmfzqkhgiuf.bzasaihdbjxonxhsoky("Strafe"));
      this.bvydzemmnzndbimepcp.benumylyzzmtucdkghr(() -> this.bldzqamghmfzqkhgiuf.bzasaihdbjxonxhsoky("Rotation"));
   }

   public static bmxhdmsyyewusypwexs bxbgjzkthtxdwvqsnan() {
      return brgpsbijptaqcclodwr;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bvgdjktdjonuuqeepei();
      if (this.bldzqamghmfzqkhgiuf.bzasaihdbjxonxhsoky("Rotation") && this.bhvrpsougwlodkjwdup()) {
         if (!bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr() && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
            class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
            float var2 = this.batqmzqcbmuzfjtbnmu(var1);
            float var3 = this.bzujzkwqutjsgvveokp(var1);
            if (this.bdyoawrbljahdmcyqqi(var2, var3) instanceof class_1309 var5
               && this.bdyoawrbljahdmcyqqi(var5)
               && !(
                  var1.method_5836(1.0F).method_1025(var5.method_5829().method_1005())
                     > this.bhovaistjwuymwxyqmc.bhjfvyxsgudcgswdbor() * this.bhovaistjwuymwxyqmc.bhjfvyxsgudcgswdbor()
               )) {
               if (!this.bbdcyqtbxjprdsznmaq()) {
                  this.bsmeqzoihnuefmyjogr("Paused: sprint and a charged hit are required for directional knockback");
               } else {
                  float var6 = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var2);
                  float var7 = bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var3);
                  double var8 = (this.boqvuhazvxdpnncqsdk.bzasaihdbjxonxhsoky("Left") ? -1 : 1) * this.bxfqbueejfkyxzdtwah.bhjfvyxsgudcgswdbor();
                  double var10 = bltbyttwngqgzxowjpf.bkctflqpmnptkckehdv(
                     var6, var8, var0 -> bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq((float)var0), var3x -> this.bdyoawrbljahdmcyqqi((float)var3x, var7) == var5
                  );
                  if (Double.isFinite(var10) && !(Math.abs(Math.IEEEremainder(var10 - var6, 360.0)) < 0.05)) {
                     this.bjgpiuyxzfxfoicnnsy = var1;
                     this.bsurgomfizoeapuuanf = this.bxlmatrogqhhngijwkl.field_1687;
                     this.bnhjuuzbtwpnyqsllju = var5;
                     this.bkdofoiebojynzflwtr = var1.method_6047().method_7972();
                     this.bjkwdtvdtospucxqaol = var1.method_31548().method_67532();
                     this.bbekixwyvnlgbdnhkoi = var1.field_6012;
                     this.bscltemywvgotemlctz = (float)var10;
                     this.blgjpfqxnvloppxrcnh = var7;
                     this.bvmhmhohuesxapplsjp = true;
                     this.bsmeqzoihnuefmyjogr("Ready: hidden hit rotation; actual knockback remains server-controlled");
                  } else {
                     this.bsmeqzoihnuefmyjogr("Paused: no directional angle preserves native contact");
                  }
               }
            }
         } else {
            this.bsmeqzoihnuefmyjogr("Paused: another action owns rotation");
         }
      }
   }

   private boolean bhvrpsougwlodkjwdup() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      return this.blnkycjhotsdbmeggss()
         && var1 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_5765()
         && !var1.method_6128()
         && !var1.method_5681()
         && !var1.method_6115()
         && !this.bllkcguuenhxypmoyyg("Freecam");
   }

   private boolean bbdcyqtbxjprdsznmaq() {
      return !this.bvydzemmnzndbimepcp.bmwcsftxhkayxvxszyk()
         || this.bxlmatrogqhhngijwkl.field_1724.method_5624() && this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F) > 0.9F;
   }

   private class_1297 bdyoawrbljahdmcyqqi(float var1, float var2) {
      class_746 var3 = this.bxlmatrogqhhngijwkl.field_1724;
      float var4 = var3.method_36454();
      float var5 = var3.method_36455();
      float var6 = var3.method_5791();

      class_1297 var17;
      try (bhapaoucoksdlnuxexu var7 = bhapaoucoksdlnuxexu.bqzfakbbmxmobqdhbtk()) {
         var3.method_36456(var1);
         var3.method_36457(var2);
         var3.method_5847(var1);
         var17 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var3, var3.method_6047()).method_76733(var3, 1.0F, var0 -> !var0.method_7325() && var0.method_5863()) instanceof class_3966 var9
            ? var9.method_17782()
            : null;
      } finally {
         var3.method_36456(var4);
         var3.method_36457(var5);
         var3.method_5847(var6);
      }

      return var17;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      batqmzqcbmuzfjtbnmu var1 = batqmzqcbmuzfjtbnmu.bcejjiplxbpcduyoewo();
      return this.bvmhmhohuesxapplsjp
         && this.bldzqamghmfzqkhgiuf.bzasaihdbjxonxhsoky("Rotation")
         && this.bhvrpsougwlodkjwdup()
         && this.bjgpiuyxzfxfoicnnsy == this.bxlmatrogqhhngijwkl.field_1724
         && this.bsurgomfizoeapuuanf == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 >= this.bbekixwyvnlgbdnhkoi
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.bbekixwyvnlgbdnhkoi <= 1
         && this.bnhjuuzbtwpnyqsllju != null
         && this.bdyoawrbljahdmcyqqi(this.bnhjuuzbtwpnyqsllju)
         && this.bkdofoiebojynzflwtr != null
         && class_1799.method_7973(this.bkdofoiebojynzflwtr, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
         && this.bjkwdtvdtospucxqaol == this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
         && this.bbdcyqtbxjprdsznmaq()
         && (var1 == null || !var1.bfnsuzvcsbyccduijpu());
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bscltemywvgotemlctz;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.blgjpfqxnvloppxrcnh;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 0;
   }

   public class_1297 bdjcnpfhswrxpzaoxmo() {
      return this.bfnsuzvcsbyccduijpu() ? this.bnhjuuzbtwpnyqsllju : null;
   }

   private void bvgdjktdjonuuqeepei() {
      this.bvmhmhohuesxapplsjp = false;
      this.bnhjuuzbtwpnyqsllju = null;
      this.bjgpiuyxzfxfoicnnsy = null;
      this.bsurgomfizoeapuuanf = null;
      this.bkdofoiebojynzflwtr = null;
   }

   public class_10185 bkctflqpmnptkckehdv(class_10185 var1) {
      if (!this.bldzqamghmfzqkhgiuf.bzasaihdbjxonxhsoky("Strafe")) {
         return var1;
      } else {
         class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
         if (this.blnkycjhotsdbmeggss() && var2 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1761 != null) {
            if (this.blcuianxrokctuxrgfl != var2 || this.bmazwgvaeunimdqtjsq != this.bxlmatrogqhhngijwkl.field_1687) {
               this.bobwzwehhhdsnmvhjhg();
               this.blcuianxrokctuxrgfl = var2;
               this.bmazwgvaeunimdqtjsq = this.bxlmatrogqhhngijwkl.field_1687;
            }

            this.bzejhfijuphazplitgu
               .bvvjsfohvxmiundfxqx(
                  var0 -> var0 instanceof class_1309 var1x
                     && (var1x.method_6032() <= 0.0F || var1x.method_35049() == class_5529.field_26998 || var1x.method_35049() == class_5529.field_26999)
               );
            if (this.bxlmatrogqhhngijwkl.field_1755 != null || !this.bxlmatrogqhhngijwkl.method_1569() || !var2.method_5805() || var2.method_7325()) {
               this.bsmeqzoihnuefmyjogr("Paused: screen open, window unfocused, or player unavailable");
               return var1;
            } else if (this.bpikhreimleimdmpnwi()) {
               this.bsmeqzoihnuefmyjogr("Paused: another controller owns movement or rotation");
               return var1;
            } else {
               class_1309 var3 = this.bowcxqfcmiqxuqqpbbc(var2);
               if (var3 != null && this.bdyoawrbljahdmcyqqi(var3) && var2.method_6057(var3)) {
                  bfxqezogxjgsojjjzvw var4 = bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
                  if (var4 != null && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == var4 && !var4.bjbuqboszjjecjhwvtr(var3)) {
                     this.bsmeqzoihnuefmyjogr("Paused: AlwaysCrit is committed to another target");
                     return var1;
                  } else {
                     class_238 var5 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var3);
                     double var6 = (var5.field_1323 + var5.field_1320) * 0.5;
                     double var8 = (var5.field_1321 + var5.field_1324) * 0.5;
                     double var10 = Math.hypot(var6 - var2.method_23317(), var8 - var2.method_23321());
                     double var12 = !var2.method_24828() && this.bpoznkrnbieaxcuohek.bmwcsftxhkayxvxszyk() ? 1.5 : 1.0;
                     if (Double.isFinite(var10) && !(var10 < 0.7) && !(Math.abs(var5.field_1322 - var2.method_23318()) > var12)) {
                        boolean var14 = this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434();
                        boolean var15 = var14 || this.bzujzkwqutjsgvveokp(var3);
                        bxomnupkwzkrcmkfbih var16 = this.bzejhfijuphazplitgu
                           .bkctflqpmnptkckehdv(
                              var3.method_5667(),
                              var3,
                              var2.field_6012,
                              var2.method_23317(),
                              var2.method_23321(),
                              var6,
                              var8,
                              this.boqvuhazvxdpnncqsdk.bzasaihdbjxonxhsoky("Left")
                                 ? bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr.LEFT
                                 : bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr.RIGHT,
                              this.bxfqbueejfkyxzdtwah.bhjfvyxsgudcgswdbor(),
                              var15
                           );
                        if (var16 == null) {
                           if (!var15) {
                              this.bsmeqzoihnuefmyjogr("Paused: aim and attack once to start positioning");
                           }

                           return var1;
                        } else {
                           if (var14) {
                              this.bzejhfijuphazplitgu.bkctflqpmnptkckehdv(var3.method_5667(), var3, var2.field_6012);
                           }

                           if (!var15) {
                              this.bsmeqzoihnuefmyjogr("Paused: aim and attack once to start positioning");
                              return var1;
                           } else if (!this.befdkyxdvwlsgqbwruu(var2)) {
                              this.bsmeqzoihnuefmyjogr("Paused: requires ordinary movement near safe ground without fluid or item use");
                              return var1;
                           } else if (!var1.comp_3160()
                              && !var1.comp_3161()
                              && !var1.comp_3162()
                              && !var1.comp_3164()
                              && !this.bxlmatrogqhhngijwkl.field_1690.field_1913.method_1434()
                              && !this.bxlmatrogqhhngijwkl.field_1690.field_1849.method_1434()
                              && !this.bxlmatrogqhhngijwkl.field_1690.field_1881.method_1434()
                              && (!var2.method_24828() || !var1.comp_3163() && !this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434())) {
                              if (var2.method_5624() && !var1.comp_3159()) {
                                 this.bsmeqzoihnuefmyjogr("Paused: let vanilla end sprint after forward is released");
                                 return var1;
                              } else {
                                 class_243 var17 = var2.method_18798();
                                 double var18 = Math.max(0.18, Math.min(0.5, var17.method_37267() + 0.12));
                                 bxomnupkwzkrcmkfbih.bkctflqpmnptkckehdv var20 = var16.bkctflqpmnptkckehdv(
                                    var2.method_23317(),
                                    var2.method_23321(),
                                    var6,
                                    var8,
                                    this.batqmzqcbmuzfjtbnmu(var2),
                                    this.bimobfjadcpavqmkrgb(var2),
                                    var1.comp_3159(),
                                    var18
                                 );
                                 if (var20.strafe() == bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.NONE) {
                                    this.bsmeqzoihnuefmyjogr(var20.settled() ? "Requested side reached" : "Waiting for a useful strafe angle");
                                    return var1;
                                 } else {
                                    boolean var21 = var20.strafe() == bxomnupkwzkrcmkfbih.bfxqezogxjgsojjjzvw.LEFT;
                                    btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv var22 = btaeezyvjthnyopwyhc.benumylyzzmtucdkghr(
                                       this.batqmzqcbmuzfjtbnmu(var2), this.bimobfjadcpavqmkrgb(var2), var1.comp_3159(), false, var21, !var21
                                    );
                                    if (var2.method_5624() && var1.comp_3159() && !var22.forward()) {
                                       this.bsmeqzoihnuefmyjogr("Paused: chosen ghost-basis strafe would release forward while sprinting");
                                       return var1;
                                    } else if (!this.bkctflqpmnptkckehdv(var2, var1.comp_3159(), var21, var18)) {
                                       this.bsmeqzoihnuefmyjogr("Steering paused by obstruction, unsupported ground, hazard, or slippery block");
                                       return var1;
                                    } else {
                                       this.bsmeqzoihnuefmyjogr(
                                          "Positioning "
                                             + (var21 ? "left" : "right")
                                             + " toward the initial "
                                             + this.boqvuhazvxdpnncqsdk.bftnhtyrririhlmzfns().toLowerCase()
                                             + " world heading"
                                       );
                                       return new class_10185(
                                          var1.comp_3159(), var1.comp_3160(), var21, !var21, var1.comp_3163(), var1.comp_3164(), var1.comp_3165()
                                       );
                                    }
                                 }
                              }
                           } else {
                              this.bsmeqzoihnuefmyjogr("Paused: manual strafe, backward, jump, or sneak input");
                              return var1;
                           }
                        }
                     } else {
                        return var1;
                     }
                  }
               } else {
                  return var1;
               }
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
            return var1;
         }
      }
   }

   private boolean bdyoawrbljahdmcyqqi(class_1309 var1) {
      return var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && !var1.method_7325()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1;
   }

   private boolean bzujzkwqutjsgvveokp(class_1309 var1) {
      if (this.beicjxixzdhgixagorv.bmwcsftxhkayxvxszyk()
         && !this.bzejhfijuphazplitgu.benumylyzzmtucdkghr(var1.method_5667(), var1, this.bxlmatrogqhhngijwkl.field_1724.field_6012)) {
         bpzotoruksazpirqayu var2 = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
         return var2 != null && var2.bepdoysokkaokjgcnpg(var1);
      } else {
         return true;
      }
   }

   private class_1309 bowcxqfcmiqxuqqpbbc(class_746 var1) {
      class_243 var2 = var1.method_5836(1.0F);
      class_243 var3 = class_243.method_1030(this.bzujzkwqutjsgvveokp(var1), this.batqmzqcbmuzfjtbnmu(var1));
      class_243 var4 = var2.method_1019(var3.method_1021(this.bhovaistjwuymwxyqmc.bhjfvyxsgudcgswdbor()));
      class_3965 var5 = this.bxlmatrogqhhngijwkl.field_1687.method_17742(new class_3959(var2, var4, class_3960.field_17558, class_242.field_1348, var1));
      double var6 = var5.method_17783() == class_240.field_1333
         ? this.bhovaistjwuymwxyqmc.bhjfvyxsgudcgswdbor() * this.bhovaistjwuymwxyqmc.bhjfvyxsgudcgswdbor()
         : var2.method_1025(var5.method_17784());
      class_1297 var8 = null;

      for (class_1297 var10 : this.bxlmatrogqhhngijwkl
         .field_1687
         .method_8333(var1, new class_238(var2, var4).method_1014(1.0), var0 -> var0.method_5805() && !var0.method_7325() && var0.method_5863())) {
         class_238 var11 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var10);
         class_243 var12 = var11.method_1006(var2) ? var2 : (class_243)var11.method_992(var2, var4).orElse(null);
         if (var12 != null && var2.method_1025(var12) < var6) {
            var6 = var2.method_1025(var12);
            var8 = var10;
         }
      }

      return var8 instanceof class_1309 var13 ? var13 : null;
   }

   private boolean befdkyxdvwlsgqbwruu(class_746 var1) {
      class_243 var2 = var1.method_18798();
      return (var1.method_24828() || this.bpoznkrnbieaxcuohek.bmwcsftxhkayxvxszyk())
         && !var1.method_5799()
         && !var1.method_5771()
         && !var1.method_6101()
         && !var1.method_5765()
         && !var1.method_6128()
         && !var1.method_31549().field_7479
         && !var1.method_6115()
         && !var1.method_74025()
         && !var1.method_6059(class_1294.field_5902)
         && !var1.method_6059(class_1294.field_5906)
         && Double.isFinite(var2.field_1352)
         && Double.isFinite(var2.field_1351)
         && Double.isFinite(var2.field_1350)
         && Math.abs(var2.field_1351) <= 0.5
         && var2.method_37267() <= 0.6;
   }

   private boolean bpikhreimleimdmpnwi() {
      if (bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()) {
         return true;
      } else {
         btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         bfxqezogxjgsojjjzvw var2 = bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
         if ((var1 == null || var1 == var2) && (!bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() || var2 != null && var1 == var2)) {
            com.bulletclient.client.module.modules.movement.bkctflqpmnptkckehdv var3 = com.bulletclient.client.module.modules.movement.bkctflqpmnptkckehdv.byqbyoewfqfaabljzxx();
            if (var3 != null && var3.blnkycjhotsdbmeggss() && var3.brkeabyhgtmrgayvcce() > 0) {
               return true;
            } else {
               bucoluonrhhcgfjnzzy var4 = bucoluonrhhcgfjnzzy.bjsedkchztnigjpcqxa();
               if (var4 != null && var4.bfbzcpjschbfgcnbsib()) {
                  return true;
               } else {
                  bzujzkwqutjsgvveokp var5 = bzujzkwqutjsgvveokp.byhqcxvpxogaveiinnb();
                  if (var5 != null && var5.blnkycjhotsdbmeggss() && var5.bddgyvvhbsumknsavhh()) {
                     return true;
                  } else {
                     com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq var6 = com.bulletclient.client.module.modules.movement.brtrqdjaojhkiehriqq.blhftfkoyvpmlpiwwnd();
                     if (var6 != null && var6.blnkycjhotsdbmeggss() && var6.bddgyvvhbsumknsavhh()) {
                        return true;
                     } else {
                        bsnsgoscledcgljnroo var7 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
                        if (var7 == null || !var7.blnkycjhotsdbmeggss() || !var7.buwzispvqkjblldhina() && !var7.brudulaqgmqbneocawe()) {
                           bqvfnbleutdmpguxhqn var8 = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
                           return var8 != null && var8.blnkycjhotsdbmeggss() && var8.bsgjhcgcrotdlheiueq()
                              ? true
                              : this.bllkcguuenhxypmoyyg("Freecam") || this.bllkcguuenhxypmoyyg("Strafe");
                        } else {
                           return true;
                        }
                     }
                  }
               }
            }
         } else {
            return true;
         }
      }
   }

   private boolean bllkcguuenhxypmoyyg(String var1) {
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu(var1);
      return var2 != null && var2.blnkycjhotsdbmeggss();
   }

   private float batqmzqcbmuzfjtbnmu(class_746 var1) {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() : var1.method_36454();
   }

   private float bzujzkwqutjsgvveokp(class_746 var1) {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq() : var1.method_36455();
   }

   private float bimobfjadcpavqmkrgb(class_746 var1) {
      return bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp() : var1.method_36454();
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, boolean var2, boolean var3, double var4) {
      btaeezyvjthnyopwyhc.bkctflqpmnptkckehdv var6 = btaeezyvjthnyopwyhc.benumylyzzmtucdkghr(
         this.batqmzqcbmuzfjtbnmu(var1), this.bimobfjadcpavqmkrgb(var1), var2, false, var3, !var3
      );
      double var7 = var6.worldX() * var4;
      double var9 = var6.worldZ() * var4;
      class_243 var11 = var1.method_18798();
      return this.bkctflqpmnptkckehdv(var1, var7 * 1.5, var9 * 1.5)
         && this.bkctflqpmnptkckehdv(var1, var11.field_1352 * 1.5 + var7, var11.field_1350 * 1.5 + var9);
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, double var2, double var4) {
      if (Double.isFinite(var2) && Double.isFinite(var4)) {
         class_238 var6 = var1.method_5829();
         double var7 = var1.method_24828() ? 0.0 : var1.method_18798().field_1351 * 1.5;
         class_238 var9 = new class_238(
            Math.min(var6.field_1323, var6.field_1323 + var2),
            var6.field_1322 + Math.min(0.0, var7) + 0.001,
            Math.min(var6.field_1321, var6.field_1321 + var4),
            Math.max(var6.field_1320, var6.field_1320 + var2),
            var6.field_1325 + Math.max(0.0, var7),
            Math.max(var6.field_1324, var6.field_1324 + var4)
         );
         double var10 = var1.method_24828() ? 0.1 : 1.5;
         class_238 var12 = new class_238(
            var9.field_1323, Math.min(var9.field_1322, var6.field_1322 - var10), var9.field_1321, var9.field_1320, var9.field_1325, var9.field_1324
         );
         if (this.bfxqezogxjgsojjjzvw(var12) && this.bxlmatrogqhhngijwkl.field_1687.method_8587(var1, var9)) {
            int var13 = Math.max(1, (int)Math.ceil(Math.hypot(var2, var4) / 0.1));

            for (int var14 = 0; var14 <= var13; var14++) {
               double var15 = var2 * var14 / var13;
               double var17 = var4 * var14 / var13;
               if (!this.bkctflqpmnptkckehdv(var1, var6.field_1323 + 0.05 + var15, var6.field_1322, var6.field_1321 + 0.05 + var17)
                  || !this.bkctflqpmnptkckehdv(var1, var6.field_1320 - 0.05 + var15, var6.field_1322, var6.field_1321 + 0.05 + var17)
                  || !this.bkctflqpmnptkckehdv(var1, var6.field_1323 + 0.05 + var15, var6.field_1322, var6.field_1324 - 0.05 + var17)
                  || !this.bkctflqpmnptkckehdv(var1, var6.field_1320 - 0.05 + var15, var6.field_1322, var6.field_1324 - 0.05 + var17)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, double var2, double var4, double var6) {
      double var8 = var1.method_24828() ? 0.1 : 1.5;
      class_238 var10 = new class_238(var2 - 0.02, var4 - var8, var6 - 0.02, var2 + 0.02, var4 - 0.001, var6 + 0.02);
      return this.bxlmatrogqhhngijwkl.field_1687.method_20812(var1, var10).iterator().hasNext();
   }

   private boolean bfxqezogxjgsojjjzvw(class_238 var1) {
      class_2338 var2 = class_2338.method_49637(var1.field_1323 + 1.0E-6, var1.field_1322, var1.field_1321 + 1.0E-6);
      class_2338 var3 = class_2338.method_49637(var1.field_1320 - 1.0E-6, var1.field_1325 - 1.0E-6, var1.field_1324 - 1.0E-6);

      for (class_2338 var5 : class_2338.method_10097(var2, var3)) {
         if (this.bxlmatrogqhhngijwkl.field_1687.method_22340(var5) && this.bxlmatrogqhhngijwkl.field_1687.method_8316(var5).method_15769()) {
            class_2680 var6 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var5);
            if (!var6.method_27852(class_2246.field_10036)
               && !var6.method_27852(class_2246.field_22089)
               && !var6.method_27852(class_2246.field_10343)
               && !var6.method_27852(class_2246.field_16999)
               && !var6.method_27852(class_2246.field_27879)
               && !var6.method_27852(class_2246.field_10092)
               && !var6.method_27852(class_2246.field_10029)
               && !var6.method_27852(class_2246.field_17350)
               && !var6.method_27852(class_2246.field_23860)
               && !var6.method_27852(class_2246.field_10295)
               && !var6.method_27852(class_2246.field_10225)
               && !var6.method_27852(class_2246.field_10384)
               && !var6.method_27852(class_2246.field_10110)
               && !var6.method_27852(class_2246.field_10030)
               && !var6.method_27852(class_2246.field_21211)) {
               continue;
            }

            return false;
         }

         return false;
      }

      return true;
   }

   private void bsmeqzoihnuefmyjogr(String var1) {
      if (this.bfizqiymsdnzzwofdcj.bmwcsftxhkayxvxszyk() && !var1.equals(this.bionfeexyhaekslvlsj) && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var2 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         if (var2 < this.brmlpplxpdavmymuart || var2 - this.brmlpplxpdavmymuart >= 40L) {
            this.bionfeexyhaekslvlsj = var1;
            this.brmlpplxpdavmymuart = var2;
            this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("[KnockbackDistribution] " + var1));
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bvgdjktdjonuuqeepei();
      this.bzejhfijuphazplitgu.bobwzwehhhdsnmvhjhg();
      this.blcuianxrokctuxrgfl = null;
      this.bmazwgvaeunimdqtjsq = null;
      this.bionfeexyhaekslvlsj = "";
      this.brmlpplxpdavmymuart = -2147483648L;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }
}
