package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bdejksrmwayuyclfdun;
import com.bulletclient.client.util.bjkmskpllaomkbxbxin;
import com.bulletclient.client.util.bpcylktsnloejmpukwm;
import com.bulletclient.client.util.bwjlffzemnhnupsisbb;
import com.bulletclient.client.util.bxmscqsqtifqreiblga;
import com.bulletclient.client.util.bytteyvhngibwugnnoe;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2806;
import net.minecraft.class_3675;
import net.minecraft.class_744;
import net.minecraft.class_746;

public class bzkstwxwvmfnbzwwxya extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bzkstwxwvmfnbzwwxya bsxaokbgvpgkpaecyey;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bohkulrdxcngayftpsn = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed", 12.0, 1.0, 100.0, false, 1.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq busxkoqubeeycbncnlc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Sprint Multiplier", 3.0, 1.0, 5.0, false, 0.25)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bszlrplwaxdnxxrpqtp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Horizontal Flight", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpoyzykksnzpirvwmsc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Loaded Chunks Only", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnuqjuvjpypqjycpbtx = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Reveal Loaded Terrain", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bacvsfxdigufjjcoxse = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Navigation Keys", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bslqgheymdigpdnqzao = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Copy Marker", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfcmyeoxligjjsqedaf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Known Container Preview", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnusdvqajngtaerzjxh = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Preview Range", 24.0, 4.0, 64.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq busfxjywvqnxnezuaec = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Snapshot Max Age", 300.0, 30.0, 600.0, true)
   );
   private final bwjlffzemnhnupsisbb bpbawhdskdxklldcxkf = new bwjlffzemnhnupsisbb();
   private final bxmscqsqtifqreiblga brxzpennsuhvknlevyl = new bxmscqsqtifqreiblga();
   private boolean bedwfwlrmriopxkstpw;
   private boolean bgsnaqzghpjgauoyxdv;
   private bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bnpmjzrfjvzwixauhvz = new bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(0.0, 0.0, 0.0);
   private bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bsdnziyewztztfijwqw = this.bnpmjzrfjvzwixauhvz;
   private float bujfjpvrwnznjrbkmfy;
   private float bdjxsmftknxiizfnnof;
   private class_746 bwezphhczodcrxsrjgh;
   private class_744 brfnvjvmsbxmfgqtpgo;
   private class_744 bozwfwkpnwdwfobfbkj;

   public bzkstwxwvmfnbzwwxya() {
      super(
         "Freecam",
         "Scouts loaded terrain; Home returns, End marks, Delete clears",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bsxaokbgvpgkpaecyey = this;
   }

   public static bzkstwxwvmfnbzwwxya bxdfvtivpaltiqrlwzt() {
      return bsxaokbgvpgkpaecyey;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      if (super.blnkycjhotsdbmeggss() && this.bvrrnaswuaqwpbhyjnj()) {
         this.bpbawhdskdxklldcxkf
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321()
            );
         this.bujfjpvrwnznjrbkmfy = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
         this.bdjxsmftknxiizfnnof = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
         this.bsdnziyewztztfijwqw = new bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23320(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23321()
         );
         this.bnpmjzrfjvzwixauhvz = this.bsdnziyewztztfijwqw;
         this.brxzpennsuhvknlevyl.bvvjsfohvxmiundfxqx(this.bsdnziyewztztfijwqw);
         this.brxzpennsuhvknlevyl.bxncoqjatpdqxpxgouc(this.bxqjqstwyocacyxosdc(), false);
         this.bwezphhczodcrxsrjgh = this.bxlmatrogqhhngijwkl.field_1724;
         this.brfnvjvmsbxmfgqtpgo = this.bwezphhczodcrxsrjgh.field_3913;
         this.bozwfwkpnwdwfobfbkj = new class_744();
         this.bwezphhczodcrxsrjgh.field_3913 = this.bozwfwkpnwdwfobfbkj;
         this.buyiggqurhbqdviqcab();
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bpcylktsnloejmpukwm.bkrwmxkezndscuxkzui();
      this.btpfesuibqdfndjvtxi();
      if (this.bwezphhczodcrxsrjgh != null && this.bozwfwkpnwdwfobfbkj != null && this.bwezphhczodcrxsrjgh.field_3913 == this.bozwfwkpnwdwfobfbkj) {
         this.bwezphhczodcrxsrjgh.field_3913 = this.brfnvjvmsbxmfgqtpgo;
      }

      this.bwezphhczodcrxsrjgh = null;
      this.brfnvjvmsbxmfgqtpgo = null;
      this.bozwfwkpnwdwfobfbkj = null;
      this.bpbawhdskdxklldcxkf.bupjcdexpmkvgzzrtxp();
      this.brxzpennsuhvknlevyl.bupjcdexpmkvgzzrtxp();
      this.bnpmjzrfjvzwixauhvz = this.bsdnziyewztztfijwqw;
   }

   @Override
   public boolean blnkycjhotsdbmeggss() {
      if (!super.blnkycjhotsdbmeggss()) {
         if (this.bozwfwkpnwdwfobfbkj != null) {
            this.setEnabled(false);
         }

         return false;
      } else if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1724.field_3913 == this.bozwfwkpnwdwfobfbkj
         && this.bpbawhdskdxklldcxkf
            .benumylyzzmtucdkghr(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321()
            )
         && this.bvrrnaswuaqwpbhyjnj()) {
         this.buyiggqurhbqdviqcab();
         return true;
      } else {
         this.setEnabled(false);
         return false;
      }
   }

   public boolean bvgzgwrclrwtmyyzdmz(double var1, double var3) {
      if (!this.blnkycjhotsdbmeggss()) {
         return false;
      } else {
         this.bujfjpvrwnznjrbkmfy = bjkmskpllaomkbxbxin.benumylyzzmtucdkghr(this.bujfjpvrwnznjrbkmfy, var1);
         this.bdjxsmftknxiizfnnof = bjkmskpllaomkbxbxin.bfxqezogxjgsojjjzvw(this.bdjxsmftknxiizfnnof, var3);
         return true;
      }
   }

   private boolean bvrrnaswuaqwpbhyjnj() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724.field_3913 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5799()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5771()) {
         class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_18798();
         if (!bwjlffzemnhnupsisbb.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724.method_24828(), var1.field_1352, var1.field_1351, var1.field_1350)) {
            return false;
         } else {
            class_238 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5829();
            class_238 var3 = new class_238(var2.field_1323, var2.field_1322 - 0.01, var2.field_1321, var2.field_1320, var2.field_1322, var2.field_1324);
            return this.bxlmatrogqhhngijwkl.field_1687.method_20812(this.bxlmatrogqhhngijwkl.field_1724, var3).iterator().hasNext();
         }
      } else {
         return false;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.blnkycjhotsdbmeggss()) {
         this.bnpmjzrfjvzwixauhvz = this.bsdnziyewztztfijwqw;
         boolean var1 = this.bxlmatrogqhhngijwkl.field_1690 != null
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && !this.bxlmatrogqhhngijwkl.method_1493()
            && this.bxlmatrogqhhngijwkl.method_1569();
         int var2 = this.brxzpennsuhvknlevyl.bxncoqjatpdqxpxgouc(this.bxqjqstwyocacyxosdc(), var1 && this.bacvsfxdigufjjcoxse.bmwcsftxhkayxvxszyk());
         if (var1) {
            if ((var2 & 1) != 0) {
               this.benhjrtzcdmrcxdtuoj();
            } else {
               if ((var2 & 2) != 0 && this.bkctflqpmnptkckehdv(this.bsdnziyewztztfijwqw)) {
                  this.brxzpennsuhvknlevyl.bsxubcxqdnuuobulofm(this.bsdnziyewztztfijwqw);
                  if (this.bslqgheymdigpdnqzao.bmwcsftxhkayxvxszyk()) {
                     this.bxlmatrogqhhngijwkl.field_1774.method_1455(benumylyzzmtucdkghr(this.bsdnziyewztztfijwqw));
                  }
               }

               if ((var2 & 4) != 0) {
                  this.brxzpennsuhvknlevyl.bmysfpsiojptucrpjfk();
               }

               if (this.bpoyzykksnzpirvwmsc.bmwcsftxhkayxvxszyk() && !this.bkctflqpmnptkckehdv(this.bsdnziyewztztfijwqw)) {
                  this.benhjrtzcdmrcxdtuoj();
               } else {
                  double var3 = 0.0;
                  double var5 = 0.0;
                  double var7 = 0.0;
                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1894.method_1434()) {
                     var3++;
                  }

                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1881.method_1434()) {
                     var3--;
                  }

                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1913.method_1434()) {
                     var5++;
                  }

                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1849.method_1434()) {
                     var5--;
                  }

                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434()) {
                     var7++;
                  }

                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1832.method_1434()) {
                     var7--;
                  }

                  double var9 = this.bohkulrdxcngayftpsn.bhjfvyxsgudcgswdbor()
                     * (this.bxlmatrogqhhngijwkl.field_1690.field_1867.method_1434() ? this.busxkoqubeeycbncnlc.bhjfvyxsgudcgswdbor() : 1.0)
                     / 20.0;
                  bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var11 = bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(
                     this.bsdnziyewztztfijwqw,
                     this.bujfjpvrwnznjrbkmfy,
                     this.bszlrplwaxdnxxrpqtp.bmwcsftxhkayxvxszyk() ? 0.0F : this.bdjxsmftknxiizfnnof,
                     var3,
                     var5,
                     var7,
                     var9
                  );
                  if (this.bpoyzykksnzpirvwmsc.bmwcsftxhkayxvxszyk()) {
                     bdejksrmwayuyclfdun.benumylyzzmtucdkghr var12 = bdejksrmwayuyclfdun.bkctflqpmnptkckehdv(
                        this.bsdnziyewztztfijwqw, var11, this::brjmflnnuwtobramjjj
                     );
                     this.bsdnziyewztztfijwqw = var12.position();
                  } else {
                     this.bsdnziyewztztfijwqw = var11;
                  }
               }
            }
         }
      }
   }

   private int bxqjqstwyocacyxosdc() {
      if (this.bxlmatrogqhhngijwkl.method_22683() == null) {
         return 0;
      } else {
         byte var1 = 0;
         if (class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 268)) {
            var1 |= 1;
         }

         if (class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 269)) {
            var1 |= 2;
         }

         if (class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 261)) {
            var1 |= 4;
         }

         return var1;
      }
   }

   private void buyiggqurhbqdviqcab() {
      if (!this.bnuqjuvjpypqjycpbtx.bmwcsftxhkayxvxszyk()) {
         this.btpfesuibqdfndjvtxi();
      } else if (!this.bedwfwlrmriopxkstpw) {
         this.bgsnaqzghpjgauoyxdv = this.bxlmatrogqhhngijwkl.field_1730;
         this.bedwfwlrmriopxkstpw = true;
         this.bxlmatrogqhhngijwkl.field_1730 = false;
      }
   }

   private void btpfesuibqdfndjvtxi() {
      if (this.bedwfwlrmriopxkstpw && !this.bxlmatrogqhhngijwkl.field_1730) {
         this.bxlmatrogqhhngijwkl.field_1730 = this.bgsnaqzghpjgauoyxdv;
      }

      this.bedwfwlrmriopxkstpw = false;
   }

   private boolean brjmflnnuwtobramjjj(int var1, int var2) {
      return this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1687.method_2935().method_2857(var1, var2, class_2806.field_12803, false) != null;
   }

   private boolean bkctflqpmnptkckehdv(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var1) {
      return bdejksrmwayuyclfdun.bfxqezogxjgsojjjzvw(var1)
         && this.brjmflnnuwtobramjjj(bdejksrmwayuyclfdun.bgwhohbsujpuiemlvcw(var1.x()), bdejksrmwayuyclfdun.bgwhohbsujpuiemlvcw(var1.z()));
   }

   private void benhjrtzcdmrcxdtuoj() {
      this.bsdnziyewztztfijwqw = this.brxzpennsuhvknlevyl.bpqjauxnumfjeemlgor();
      this.bnpmjzrfjvzwixauhvz = this.bsdnziyewztztfijwqw;
      this.bujfjpvrwnznjrbkmfy = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
      this.bdjxsmftknxiizfnnof = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
   }

   private static String benumylyzzmtucdkghr(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var0) {
      return (int)Math.floor(var0.x()) + " " + (int)Math.floor(var0.y()) + " " + (int)Math.floor(var0.z());
   }

   public double bsgvsttdzverhfibtwh() {
      return this.bsdnziyewztztfijwqw.x();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      bytteyvhngibwugnnoe.initialize();
      bobwzwehhhdsnmvhjhg var2 = bobwzwehhhdsnmvhjhg.bpyikqyccwtxvjswhbn();
      if (var2 == null || !var2.blnkycjhotsdbmeggss()) {
         bpcylktsnloejmpukwm.brtrqdjaojhkiehriqq(var1);
      }
   }

   public boolean bpwqfydrhmhnudjwfqc() {
      return this.blnkycjhotsdbmeggss() && this.bfcmyeoxligjjsqedaf.bmwcsftxhkayxvxszyk();
   }

   public double bklnzpbmquwoprekcrs() {
      return this.bnusdvqajngtaerzjxh.bhjfvyxsgudcgswdbor();
   }

   public double bvdujjggabhqfpgivik() {
      return this.busfxjywvqnxnezuaec.bhjfvyxsgudcgswdbor();
   }

   public double bythtudjsybtryelwud() {
      return this.bsdnziyewztztfijwqw.y();
   }

   public double buwbsxxemxfxosttuap() {
      return this.bsdnziyewztztfijwqw.z();
   }

   public bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bqvdvpmbaqjnapcphxm(float var1) {
      return bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv(this.bnpmjzrfjvzwixauhvz, this.bsdnziyewztztfijwqw, var1);
   }

   public float bfvpiiyqivdlacirlnb() {
      return this.bujfjpvrwnznjrbkmfy;
   }

   public float bozgtuqsciwaxlezjmf() {
      return this.bdjxsmftknxiizfnnof;
   }
}
