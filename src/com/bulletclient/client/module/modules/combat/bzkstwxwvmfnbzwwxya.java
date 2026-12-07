package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcnwnsagshdshpfueg;
import com.bulletclient.client.util.bckkgzckssokflycpoy;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.blyosljivckuietwish;
import com.bulletclient.client.util.bmwraxgyuiwnbsjnghv;
import com.bulletclient.client.util.bohghbawvtoqsfyvaxk;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.bxjhsnyjtpyjapqaewa;
import net.minecraft.class_10584;
import net.minecraft.class_1297;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_1753;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class bzkstwxwvmfnbzwwxya extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static bzkstwxwvmfnbzwwxya bkgstfxepejjjbyoefg;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmzpsiutftyginpgylr;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq begsekxpwckjemdfwak;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbhsonzwijorxyprpko;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkpjlqbgfcljkvburvi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzvbrqxictkuqohwupw;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgbevycifwvphgfapsi;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfdotvrtazxxcjeqlmn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmitbzvluchisqgswtm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqrbjtmpnwcibkibgol;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfdrasixerahihrpeeo;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbcycpjijygbzniwvnu;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boffkovmtvifdxtfqei;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfhxvrrifuulwdccdzb;
   private final bohghbawvtoqsfyvaxk bpypfuhccvbkmobpwqo = new bohghbawvtoqsfyvaxk();
   private boolean bxryywwofbdhwcudvqo;
   private static final double balgbuysceczjjxopha = 4.0;
   private static final int bczohwjdlvyyqossojj = 3;
   private static final double brghkinlqfrntnelzko = 1.0E-4;
   private static final double bowyriipswxmkiddtqd = 3.0;
   private static final double bahasvojnfoeyrmephg = 128.0;
   private class_1297 bgwhiyfnosuygcpdvza;
   private class_1297 bvcqwhzwzpdwfnyhiqt;
   private int bualgxdzqotuonbnnab;
   private final bxjhsnyjtpyjapqaewa bnkmqjmoegjganrosow = new bxjhsnyjtpyjapqaewa();
   private Object bgzxtxglarkaevurudn;
   private Object burxgnnbjxvqlsgnfix;
   private class_1297 bavhimnlfcrmflefsyc;
   private class_243 bawlwlossxhpwemchrl;
   private bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv bcmljxkytnaffjbvgdd;
   private float bpqjauxnumfjeemlgor;
   private float bqikqhkxfujiytohack;
   private boolean bmysfpsiojptucrpjfk;
   private boolean bfrbcjsmldtmrmijycz;
   private int boqcaczyihwafulhhfx = -1;

   public static bzkstwxwvmfnbzwwxya brudlfwzpghapzuzjgw() {
      return bkgstfxepejjjbyoefg;
   }

   public bzkstwxwvmfnbzwwxya() {
      super(
         "BowAimbot",
         "Visible or silent bow aim with trajectory prediction",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bkgstfxepejjjbyoefg = this;
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv((btaomodwytqnozbssan)this);
      this.bxlrbwggitbjmynjyzm(-1);
      this.bmzpsiutftyginpgylr = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 128.0, 8.0, 128.0, false));
      this.begsekxpwckjemdfwak = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("MinCharge", 0.35, 0.1, 1.0, false, 0.05));
      this.bbhsonzwijorxyprpko = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Lead", 1.0, 0.0, 1.2, false, 0.05));
      this.bkpjlqbgfcljkvburvi = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("FOV", 90.0, 10.0, 180.0, false, 5.0));
      this.bzvbrqxictkuqohwupw = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Acquire Turn Speed", 900.0, 20.0, 3600.0, false));
      this.bgbevycifwvphgfapsi = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Track Turn Speed", 540.0, 20.0, 3600.0, false));
      this.bfdotvrtazxxcjeqlmn = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Response", "Exponential", "Exponential", "Linear"));
      this.bmitbzvluchisqgswtm = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Response Time (ms)", 75.0, 0.0, 500.0, true));
      this.bqrbjtmpnwcibkibgol = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Turn Acceleration", 18000.0, 0.0, 72000.0, true));
      this.bfdrasixerahihrpeeo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Yield To Mouse", 1.2, 0.0, 10.0, false));
      this.bbcycpjijygbzniwvnu = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("TargetPlayers", true));
      this.boffkovmtvifdxtfqei = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("StillOnly", false));
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Aim Revision", "bow_aim_revision", 1.0, 0.0, 1.0, true, 1.0), () -> false
      );
      this.bfhxvrrifuulwdccdzb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent Aim", false));
      this.bfdrasixerahihrpeeo.bfxqezogxjgsojjjzvw(() -> !this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk());
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxryywwofbdhwcudvqo != this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
         this.bobwzwehhhdsnmvhjhg();
         this.bxryywwofbdhwcudvqo = this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk();
      }

      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         com.bulletclient.client.util.bqvfnbleutdmpguxhqn.bpmgpfogmmzpjwglhuk();
         if (this.bxlmatrogqhhngijwkl.field_1724.method_6115() && this.bxlmatrogqhhngijwkl.field_1724.method_6030().method_7909() instanceof class_1753) {
            if (this.bxlmatrogqhhngijwkl.field_1724.method_5805()
               && this.bxlmatrogqhhngijwkl.method_1569()
               && this.bxlmatrogqhhngijwkl.field_1755 == null
               && (!this.boffkovmtvifdxtfqei.bmwcsftxhkayxvxszyk() || !this.bfmmcptfbfkaemjtwgv())
               && !this.bxlmatrogqhhngijwkl.field_1724.method_5869()) {
               double var1 = com.bulletclient.client.util.bbcnwnsagshdshpfueg.bqkqvgrdkneczhplnqo(this.bxlmatrogqhhngijwkl.field_1724.method_6048());
               if (var1 < this.begsekxpwckjemdfwak.bhjfvyxsgudcgswdbor()) {
                  this.bobwzwehhhdsnmvhjhg();
               } else {
                  this.bmysfpsiojptucrpjfk = true;
                  this.bisztlferoxubfflrmk();
                  double var3 = com.bulletclient.client.util.bbcnwnsagshdshpfueg.bqkqvgrdkneczhplnqo(this.bxlmatrogqhhngijwkl.field_1724.method_6048() + 1);
                  class_243 var5 = new class_243(
                     this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_23320() - 0.1F,
                     this.bxlmatrogqhhngijwkl.field_1724.method_23321()
                  );
                  bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var6 = this.benumylyzzmtucdkghr(var5, var3);
                  if (var6 != null && this.byokmorwprkulzrjlla()) {
                     if (this.bgzxtxglarkaevurudn != this.bxlmatrogqhhngijwkl.field_1724
                        || this.burxgnnbjxvqlsgnfix != this.bxlmatrogqhhngijwkl.field_1687
                        || this.bavhimnlfcrmflefsyc != this.bgwhiyfnosuygcpdvza) {
                        this.bnkmqjmoegjganrosow.bobwzwehhhdsnmvhjhg();
                        this.bfrbcjsmldtmrmijycz = false;
                        this.boqcaczyihwafulhhfx = -1;
                     }

                     if (this.boqcaczyihwafulhhfx != this.bxlmatrogqhhngijwkl.field_1724.field_6012) {
                        float var7 = this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()
                           ? this.bpypfuhccvbkmobpwqo.sourceYaw()
                           : this.bxlmatrogqhhngijwkl.field_1724.method_36454();
                        float var8 = this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()
                           ? this.bpypfuhccvbkmobpwqo.sourcePitch()
                           : this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                        double var9 = class_3532.method_15393(var6.yaw() - var7);
                        double var11 = var6.pitch() - var8;
                        double var13 = !this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk() && this.bfrbcjsmldtmrmijycz
                           ? bxjhsnyjtpyjapqaewa.bvvjsfohvxmiundfxqx(
                              var9,
                              var11,
                              class_3532.method_15393(this.bxlmatrogqhhngijwkl.field_1724.method_36454() - this.bpqjauxnumfjeemlgor),
                              this.bxlmatrogqhhngijwkl.field_1724.method_36455() - this.bqikqhkxfujiytohack,
                              this.bfdrasixerahihrpeeo.bhjfvyxsgudcgswdbor()
                           )
                           : 1.0;
                        this.bnkmqjmoegjganrosow
                           .bkctflqpmnptkckehdv(
                              var9,
                              var11,
                              this.burcymgiritxpsimjcp(),
                              new bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv(
                                 this.bzvbrqxictkuqohwupw.bhjfvyxsgudcgswdbor(),
                                 this.bgbevycifwvphgfapsi.bhjfvyxsgudcgswdbor(),
                                 this.bfdotvrtazxxcjeqlmn.bzasaihdbjxonxhsoky("Linear"),
                                 this.bmitbzvluchisqgswtm.bhjfvyxsgudcgswdbor(),
                                 this.bqrbjtmpnwcibkibgol.bhjfvyxsgudcgswdbor()
                              ),
                              var13
                           );
                        if (this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
                           boolean var15 = this.bnkmqjmoegjganrosow.bwjwkoffcxofktdzgqf();
                           if (var15) {
                              this.bnkmqjmoegjganrosow.bxxahpbipmllcftmlok(this.burcymgiritxpsimjcp());
                           }

                           com.bulletclient.client.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var16 = com.bulletclient.client.util.bxdqzobyltkxlokvcvp.bfxqezogxjgsojjjzvw(
                              var9,
                              var11,
                              var15 ? this.bnkmqjmoegjganrosow.baduajfdrsvzooabwbm() : 0.0,
                              var15 ? this.bnkmqjmoegjganrosow.bwuudpiqjvylltcherl() : 0.0,
                              this.burcymgiritxpsimjcp()
                           );
                           this.bpypfuhccvbkmobpwqo
                              .benumylyzzmtucdkghr(
                                 this.bgwhiyfnosuygcpdvza, (float)(var7 + var16.yaw()), class_3532.method_15363((float)(var8 + var16.pitch()), -90.0F, 90.0F)
                              );
                           this.bnkmqjmoegjganrosow.bmgbfqezujyzcrhylwe();
                        }

                        this.bgzxtxglarkaevurudn = this.bxlmatrogqhhngijwkl.field_1724;
                        this.burxgnnbjxvqlsgnfix = this.bxlmatrogqhhngijwkl.field_1687;
                        this.bavhimnlfcrmflefsyc = this.bgwhiyfnosuygcpdvza;
                        this.bawlwlossxhpwemchrl = var5;
                        this.bcmljxkytnaffjbvgdd = var6;
                        this.boqcaczyihwafulhhfx = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
                        this.bpqjauxnumfjeemlgor = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
                        this.bqikqhkxfujiytohack = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
                        this.bfrbcjsmldtmrmijycz = true;
                     }
                  } else {
                     this.bobwzwehhhdsnmvhjhg();
                  }
               }
            } else {
               this.bobwzwehhhdsnmvhjhg();
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1297 var1, class_243 var2, double var3) {
      class_243 var5 = class_243.field_1353;
      class_243 var6 = var1.method_18798();
      if (var1 instanceof class_1657 var7) {
         class_243 var8 = com.bulletclient.client.util.bqvfnbleutdmpguxhqn.brdmrfeixepxqautxdi(var7);
         var6 = var8 == null ? class_243.field_1353 : var8;
         class_10584 var9 = var7.method_66233();
         if (var9 != null && var9.method_66270()) {
            class_243 var10 = var9.method_66265().method_1020(var7.method_73189());
            double var11 = var10.method_1027();
            if (!Double.isFinite(var11) || var11 > 64.0) {
               return null;
            }

            var5 = var10;
         }
      }

      if (var1.method_24828()) {
         var6 = new class_243(var6.field_1352, 0.0, var6.field_1350);
      }

      class_243 var15 = this.bxlmatrogqhhngijwkl.field_1724.method_60478();
      if (this.bxlmatrogqhhngijwkl.field_1724.method_24828()) {
         var15 = new class_243(var15.field_1352, 0.0, var15.field_1350);
      }

      class_243 var16 = var2.method_1019(var15);
      class_243 var17 = var6;
      class_243 var18 = var15;
      class_243 var19 = var5;
      class_238 var12 = var1.method_5829();
      bbcnwnsagshdshpfueg.benumylyzzmtucdkghr[] var13 = bckkgzckssokflycpoy.bsxubcxqdnuuobulofm(
         var12.field_1323, var12.field_1322, var12.field_1321, var12.field_1320, var12.field_1325, var12.field_1324
      );
      bckkgzckssokflycpoy.bkctflqpmnptkckehdv var14 = bckkgzckssokflycpoy.bkctflqpmnptkckehdv(
         var13,
         this.bvcqwhzwzpdwfnyhiqt == var1 ? this.bualgxdzqotuonbnnab : 0,
         var7x -> {
            class_243 var8x = new class_243(var7x.x(), var7x.y(), var7x.z()).method_1019(var19);
            if (!this.bvvjsfohvxmiundfxqx(var16, var8x)) {
               return null;
            } else {
               class_243 var9x = var8x.method_1019(var17.method_1021(this.bbhsonzwijorxyprpko.bhjfvyxsgudcgswdbor()));
               bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var10x = com.bulletclient.client.util.bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv(
                  bzkstwxwvmfnbzwwxya(var16),
                  bzkstwxwvmfnbzwwxya(var9x),
                  bzkstwxwvmfnbzwwxya(var17),
                  bzkstwxwvmfnbzwwxya(var18),
                  var3 * 3.0,
                  this.bbhsonzwijorxyprpko.bhjfvyxsgudcgswdbor()
               );
               return var10x != null && this.bkctflqpmnptkckehdv(var16, var10x) ? var10x : null;
            }
         }
      );
      if (var14 == null) {
         return null;
      } else {
         this.bvcqwhzwzpdwfnyhiqt = var1;
         this.bualgxdzqotuonbnnab = var14.index();
         return var14.solution();
      }
   }

   private boolean bvvjsfohvxmiundfxqx(class_243 var1, class_243 var2) {
      return this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(new class_3959(var1, var2, class_3960.field_17558, class_242.field_1347, this.bxlmatrogqhhngijwkl.field_1724))
            .method_17783()
         == class_240.field_1333;
   }

   private boolean bxepgesjmwldrnvdgji() {
      if (this.bvcqwhzwzpdwfnyhiqt == this.bgwhiyfnosuygcpdvza && this.bgwhiyfnosuygcpdvza != null) {
         class_238 var1 = this.bgwhiyfnosuygcpdvza.method_5829();
         bbcnwnsagshdshpfueg.benumylyzzmtucdkghr[] var2 = bckkgzckssokflycpoy.bsxubcxqdnuuobulofm(
            var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1324
         );
         if (this.bualgxdzqotuonbnnab >= 0 && this.bualgxdzqotuonbnnab < var2.length) {
            bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var3 = var2[this.bualgxdzqotuonbnnab];
            class_243 var4 = new class_243(var3.x(), var3.y(), var3.z());
            if (this.bgwhiyfnosuygcpdvza instanceof class_1657 var5) {
               class_10584 var8 = var5.method_66233();
               if (var8 != null && var8.method_66270()) {
                  class_243 var7 = var8.method_66265().method_1020(var5.method_73189());
                  if (!Double.isFinite(var7.method_1027()) || var7.method_1027() > 64.0) {
                     return false;
                  }

                  var4 = var4.method_1019(var7);
               }
            }

            return this.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F), var4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static bbcnwnsagshdshpfueg.benumylyzzmtucdkghr bzkstwxwvmfnbzwwxya(class_243 var0) {
      return new bbcnwnsagshdshpfueg.benumylyzzmtucdkghr(var0.field_1352, var0.field_1351, var0.field_1350);
   }

   private boolean bkctflqpmnptkckehdv(class_243 var1, bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var2) {
      class_243 var3 = var1;

      for (int var4 = 1; var4 <= Math.ceil(var2.flightTicks()); var4++) {
         bbcnwnsagshdshpfueg.benumylyzzmtucdkghr var5 = com.bulletclient.client.util.bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv(
            bzkstwxwvmfnbzwwxya(var1), var2.launchVelocity(), Math.min(var4, var2.flightTicks())
         );
         class_243 var6 = new class_243(var5.x(), var5.y(), var5.z());
         if (this.bxlmatrogqhhngijwkl
               .field_1687
               .method_17742(new class_3959(var3, var6, class_3960.field_17558, class_242.field_1347, this.bxlmatrogqhhngijwkl.field_1724))
               .method_17783()
            != class_240.field_1333) {
            return false;
         }

         var3 = var6;
      }

      return true;
   }

   private class_243 bdluwaykotlusfilabl(class_1297 var1) {
      class_238 var2 = var1.method_5829();
      return new class_243(
         (var2.field_1323 + var2.field_1320) * 0.5, var2.field_1322 + (var2.field_1325 - var2.field_1322) * 0.5, (var2.field_1321 + var2.field_1324) * 0.5
      );
   }

   private bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_243 var1, double var2) {
      class_243 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      double var5 = this.bmzpsiutftyginpgylr.bhjfvyxsgudcgswdbor();
      double var7 = var5 * var5;
      double var9 = 16.0;
      class_1297[] var11 = new class_1297[3];
      int var12 = 0;
      if (this.bzkstwxwvmfnbzwwxya(this.bgwhiyfnosuygcpdvza)) {
         double var13 = this.bgwhiyfnosuygcpdvza.method_5649(var4.field_1352, var4.field_1351, var4.field_1350);
         if (var13 >= var9 && var13 <= var7 && this.benumylyzzmtucdkghr(this.bgwhiyfnosuygcpdvza, var4) <= this.bkpjlqbgfcljkvburvi.bhjfvyxsgudcgswdbor() * 0.5
            )
          {
            bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var15 = this.bkctflqpmnptkckehdv(this.bgwhiyfnosuygcpdvza, var1, var2);
            if (var15 != null) {
               return var15;
            }

            var11[var12++] = this.bgwhiyfnosuygcpdvza;
         }
      }

      this.bgwhiyfnosuygcpdvza = null;

      while (var12 < 3) {
         class_1297 var24 = null;
         double var14 = Double.MAX_VALUE;

         for (class_1297 var17 : this.bxlmatrogqhhngijwkl.field_1687.method_18112()) {
            if (this.bzkstwxwvmfnbzwwxya(var17)) {
               double var18 = var17.method_5649(var4.field_1352, var4.field_1351, var4.field_1350);
               if (!(var18 < var9) && !(var18 > var7) && !bkctflqpmnptkckehdv(var11, var12, var17)) {
                  double var20 = this.benumylyzzmtucdkghr(var17, var4);
                  if (!(var20 > this.bkpjlqbgfcljkvburvi.bhjfvyxsgudcgswdbor() * 0.5)) {
                     double var22 = var20 + Math.sqrt(var18) * 0.05;
                     if (!(var22 >= var14)) {
                        var14 = var22;
                        var24 = var17;
                     }
                  }
               }
            }
         }

         if (var24 == null) {
            return null;
         }

         bbcnwnsagshdshpfueg.bkctflqpmnptkckehdv var25 = this.bkctflqpmnptkckehdv(var24, var1, var2);
         if (var25 != null) {
            this.bgwhiyfnosuygcpdvza = var24;
            return var25;
         }

         var11[var12++] = var24;
      }

      return null;
   }

   private static boolean bkctflqpmnptkckehdv(class_1297[] var0, int var1, class_1297 var2) {
      for (int var3 = 0; var3 < var1; var3++) {
         if (var0[var3] == var2) {
            return true;
         }
      }

      return false;
   }

   private double benumylyzzmtucdkghr(class_1297 var1, class_243 var2) {
      class_243 var3 = this.bdluwaykotlusfilabl(var1).method_1020(var2);
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var4 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      if (var4 != null
         && Float.isFinite(var4.yaw())
         && Float.isFinite(var4.pitch())
         && Double.isFinite(var3.field_1352)
         && Double.isFinite(var3.field_1351)
         && Double.isFinite(var3.field_1350)) {
         double var5 = blyosljivckuietwish.bkctflqpmnptkckehdv(var4.yaw(), var4.pitch(), var3.field_1352, var3.field_1351, var3.field_1350);
         return Double.isFinite(var5) ? var5 : Double.POSITIVE_INFINITY;
      } else {
         return Double.POSITIVE_INFINITY;
      }
   }

   private boolean bzkstwxwvmfnbzwwxya(class_1297 var1) {
      if (var1 != null && var1 != this.bxlmatrogqhhngijwkl.field_1724) {
         if (!var1.method_5805() || var1.method_7325() || var1.method_31481() || var1.method_73183() != this.bxlmatrogqhhngijwkl.field_1687) {
            return false;
         } else if (btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)) {
            return false;
         } else {
            return var1 instanceof class_1657 ? this.bbcycpjijygbzniwvnu.bmwcsftxhkayxvxszyk() : var1 instanceof class_1588;
         }
      } else {
         return false;
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bpypfuhccvbkmobpwqo.bupjcdexpmkvgzzrtxp();
      this.bgwhiyfnosuygcpdvza = null;
      this.bvcqwhzwzpdwfnyhiqt = null;
      this.bualgxdzqotuonbnnab = 0;
      this.bnkmqjmoegjganrosow.bobwzwehhhdsnmvhjhg();
      this.bgzxtxglarkaevurudn = this.burxgnnbjxvqlsgnfix = null;
      this.bavhimnlfcrmflefsyc = null;
      this.bawlwlossxhpwemchrl = null;
      this.bcmljxkytnaffjbvgdd = null;
      this.bmysfpsiojptucrpjfk = this.bfrbcjsmldtmrmijycz = false;
      this.boqcaczyihwafulhhfx = -1;
   }

   public void beuxqywbomkfcjwigim() {
      this.bmysfpsiojptucrpjfk = false;
   }

   private double burcymgiritxpsimjcp() {
      return com.bulletclient.client.util.barmyywqevseuzkmjfd.boywqhgueiwfaisthrc((Double)this.bxlmatrogqhhngijwkl.field_1690.method_42495().method_41753());
   }

   private boolean bzzhyusywwdpqqwosgx() {
      if (this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk() || this.bxryywwofbdhwcudvqo != this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
         this.bnkmqjmoegjganrosow.bobwzwehhhdsnmvhjhg();
         return false;
      } else if (this.bmysfpsiojptucrpjfk
         && this.bokmuatvkkcujorshaq()
         && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)
         && this.bgzxtxglarkaevurudn == this.bxlmatrogqhhngijwkl.field_1724
         && this.burxgnnbjxvqlsgnfix == this.bxlmatrogqhhngijwkl.field_1687
         && this.bavhimnlfcrmflefsyc == this.bgwhiyfnosuygcpdvza
         && this.bawlwlossxhpwemchrl != null
         && this.bcmljxkytnaffjbvgdd != null) {
         class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
         double var2 = this.bgwhiyfnosuygcpdvza.method_5649(var1.field_1352, var1.field_1351, var1.field_1350);
         if (!(var2 < 16.0)
            && !(var2 > this.bmzpsiutftyginpgylr.bhjfvyxsgudcgswdbor() * this.bmzpsiutftyginpgylr.bhjfvyxsgudcgswdbor())
            && !(this.benumylyzzmtucdkghr(this.bgwhiyfnosuygcpdvza, var1) > this.bkpjlqbgfcljkvburvi.bhjfvyxsgudcgswdbor() * 0.5)
            && this.bxepgesjmwldrnvdgji()
            && this.bkctflqpmnptkckehdv(this.bawlwlossxhpwemchrl, this.bcmljxkytnaffjbvgdd)) {
            if (this.bfrbcjsmldtmrmijycz
               && bxjhsnyjtpyjapqaewa.bvvjsfohvxmiundfxqx(
                     class_3532.method_15393(this.bcmljxkytnaffjbvgdd.yaw() - this.bxlmatrogqhhngijwkl.field_1724.method_36454()),
                     this.bcmljxkytnaffjbvgdd.pitch() - this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
                     class_3532.method_15393(this.bxlmatrogqhhngijwkl.field_1724.method_36454() - this.bpqjauxnumfjeemlgor),
                     this.bxlmatrogqhhngijwkl.field_1724.method_36455() - this.bqikqhkxfujiytohack,
                     this.bfdrasixerahihrpeeo.bhjfvyxsgudcgswdbor()
                  )
                  <= 0.0) {
               this.bnkmqjmoegjganrosow.bobwzwehhhdsnmvhjhg();
               return false;
            } else {
               return true;
            }
         } else {
            this.bnkmqjmoegjganrosow.bobwzwehhhdsnmvhjhg();
            return false;
         }
      } else {
         this.bnkmqjmoegjganrosow.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   private void bisztlferoxubfflrmk() {
      if (!this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
         if (this.bnkmqjmoegjganrosow.bdrhgcnqhabkaxhaczf() && this.bzzhyusywwdpqqwosgx()) {
            if (this.bnkmqjmoegjganrosow.bxxahpbipmllcftmlok(this.burcymgiritxpsimjcp())) {
               this.bsxubcxqdnuuobulofm(this.bnkmqjmoegjganrosow.baduajfdrsvzooabwbm(), this.bnkmqjmoegjganrosow.bwuudpiqjvylltcherl());
            }

            this.bnkmqjmoegjganrosow.bmgbfqezujyzcrhylwe();
         }
      }
   }

   public void bimcyupcecvifdwopoe() {
      if (!this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
         if (!this.bzzhyusywwdpqqwosgx()) {
            this.bnkmqjmoegjganrosow.bvihasdfavzrquznzvy();
         } else {
            this.bnkmqjmoegjganrosow.bwjwkoffcxofktdzgqf();
         }
      }
   }

   public void bkpefkmgeeakteiscpn() {
      if (!this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
         if (this.bnkmqjmoegjganrosow.bdrhgcnqhabkaxhaczf() && this.bzzhyusywwdpqqwosgx()) {
            if (this.bnkmqjmoegjganrosow.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.method_61966().method_60637(false), this.burcymgiritxpsimjcp())) {
               this.bsxubcxqdnuuobulofm(this.bnkmqjmoegjganrosow.baduajfdrsvzooabwbm(), this.bnkmqjmoegjganrosow.bwuudpiqjvylltcherl());
            }
         }
      }
   }

   private void bsxubcxqdnuuobulofm(double var1, double var3) {
      com.bulletclient.client.util.bxdqzobyltkxlokvcvp.bkctflqpmnptkckehdv var5 = com.bulletclient.client.util.bxdqzobyltkxlokvcvp.bfxqezogxjgsojjjzvw(
         class_3532.method_15393(this.bcmljxkytnaffjbvgdd.yaw() - this.bxlmatrogqhhngijwkl.field_1724.method_36454()),
         this.bcmljxkytnaffjbvgdd.pitch() - this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
         var1,
         var3,
         this.burcymgiritxpsimjcp()
      );
      var1 = var5.yaw();
      var3 = var5.pitch();
      this.bxlmatrogqhhngijwkl.field_1724.method_36456((float)(this.bxlmatrogqhhngijwkl.field_1724.method_36454() + var1));
      this.bxlmatrogqhhngijwkl.field_1724.field_5982 += (float)var1;
      float var6 = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
      float var7 = class_3532.method_15363(var6 + (float)var3, -90.0F, 90.0F);
      this.bxlmatrogqhhngijwkl.field_1724.method_36457(var7);
      this.bxlmatrogqhhngijwkl.field_1724.field_6004 += var7 - var6;
      this.bpqjauxnumfjeemlgor += (float)var1;
      this.bqikqhkxfujiytohack += var7 - var6;
   }

   private boolean bfmmcptfbfkaemjtwgv() {
      class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_18798();
      return var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350 > 1.0E-4;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return !this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk() && this.bqikluekyxlqqoxjaiv();
   }

   private boolean bqikluekyxlqqoxjaiv() {
      return this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bzkstwxwvmfnbzwwxya(this.bgwhiyfnosuygcpdvza)
         && this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && this.bxlmatrogqhhngijwkl.field_1724.method_6030().method_7909() instanceof class_1753
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5869()
         && (!this.boffkovmtvifdxtfqei.bmwcsftxhkayxvxszyk() || !this.bfmmcptfbfkaemjtwgv())
         && com.bulletclient.client.util.bbcnwnsagshdshpfueg.bqkqvgrdkneczhplnqo(this.bxlmatrogqhhngijwkl.field_1724.method_6048())
            >= this.begsekxpwckjemdfwak.bhjfvyxsgudcgswdbor();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 20;
   }

   private boolean byokmorwprkulzrjlla() {
      if (!this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()) {
         return bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this);
      } else {
         btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         return bmwraxgyuiwnbsjnghv.bkctflqpmnptkckehdv(
            bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr(), var1 != null, var1 == this, var1 == null ? 0 : var1.bpgdohrmawfvejvhjpy(), this.bpgdohrmawfvejvhjpy()
         );
      }
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bfhxvrrifuulwdccdzb.bmwcsftxhkayxvxszyk()
         && this.bqikluekyxlqqoxjaiv()
         && this.bpypfuhccvbkmobpwqo.active()
         && this.bpypfuhccvbkmobpwqo.target() == this.bgwhiyfnosuygcpdvza
         && this.bavhimnlfcrmflefsyc == this.bgwhiyfnosuygcpdvza
         && this.bgwhiyfnosuygcpdvza.method_5707(this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F))
            <= this.bmzpsiutftyginpgylr.bhjfvyxsgudcgswdbor() * this.bmzpsiutftyginpgylr.bhjfvyxsgudcgswdbor()
         && this.benumylyzzmtucdkghr(this.bgwhiyfnosuygcpdvza, this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F))
            <= this.bkpjlqbgfcljkvburvi.bhjfvyxsgudcgswdbor() * 0.5;
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpypfuhccvbkmobpwqo.yaw();
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bpypfuhccvbkmobpwqo.pitch();
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 3;
   }
}
