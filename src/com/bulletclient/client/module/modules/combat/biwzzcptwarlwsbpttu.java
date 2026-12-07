package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10590;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3675;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_3675.class_306;

public class biwzzcptwarlwsbpttu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static biwzzcptwarlwsbpttu buuyagddjwpkfeigago;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw berqbnnjkrobqfrswht = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq biccmydgzhtalamaebv = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bzvzjgmfhttmfvmuwqf = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Always", "Always", "Hold Key")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bizfvdqclwlawpemnvo = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Axe Hold Delay", 4.0, 0.0, 20.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boidurxiybjjwsrlwnj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Prefer Breach", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfisdynedlycpaathng = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Breach Min Armor", 8.0, 0.0, 30.0, true), this.boidurxiybjjwsrlwnj::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blogxsanzfhycfrwwxg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Swap Back", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjaayisppmzoofqdohj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Back Delay", 0.0, 0.0, 5.0, true), this.blogxsanzfhycfrwwxg::bmwcsftxhkayxvxszyk
   );
   private static final int bsprzdmasxvpjimurea = 0;
   private static final int btfpqpcwqmxzbhzbfgu = 1;
   private static final int buowjglelbtvnuzgfrf = 2;
   private int btotothfsargccwmkuz = 0;
   private class_1297 bhbgqneaqspfrftvgjd = null;
   private int bxkagzohvosysrxtrge = 0;
   private int bzbjoxsksylgbyyyhqr = 0;
   private int bwypmopgmmpkhxynwtg = -1;
   private int bttyykaquvwfjsoncto = -1;
   private int breaobwkbkatzyiagkb = -1;
   private int bzyagshizlzjlfwqpby = -1;
   private int bobkvzzyhqobtygjdzm = -1;
   private int bzkmozpariqenfmwulk = 0;
   private boolean bvebcjrphvedoxyismv = false;
   private int bgvdrgdcazczfgdobto = 0;

   public biwzzcptwarlwsbpttu() {
      super(
         "StunSlam",
         "Axe hit to disable the shield, then the mace into the same target",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      buuyagddjwpkfeigago = this;
   }

   public static biwzzcptwarlwsbpttu bouwatznuumxijlihbu() {
      return buuyagddjwpkfeigago;
   }

   public static boolean bgsmzwijcvevbsosoiu() {
      return buuyagddjwpkfeigago != null && buuyagddjwpkfeigago.blnkycjhotsdbmeggss();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.breaobwkbkatzyiagkb = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bzkmozpariqenfmwulk = 0;
      this.bvebcjrphvedoxyismv = false;
      this.bgvdrgdcazczfgdobto = 0;
      this.bbichfgnxicfpvdtduu();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.restore();
      this.buugcbsiqaozrzfviwm();
      this.bbichfgnxicfpvdtduu();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bvebcjrphvedoxyismv) {
            this.bvebcjrphvedoxyismv = false;
            this.bckiukythwjhnbwpjoh();
         }

         if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzkmozpariqenfmwulk == 0 && this.blogxsanzfhycfrwwxg.bmwcsftxhkayxvxszyk()) {
            this.restore();
         }

         if (this.bzkmozpariqenfmwulk > 0 && --this.bzkmozpariqenfmwulk == 0) {
            this.restore();
         }

         this.breaobwkbkatzyiagkb = bygcbzhhqfasvdhrspw(this.bxlmatrogqhhngijwkl.field_1724);
         if (this.btotothfsargccwmkuz == 1) {
            this.bewmfkodkdacimwbcwl();
         }
      }
   }

   private void bewmfkodkdacimwbcwl() {
      if (this.bhbgqneaqspfrftvgjd != null && this.bhbgqneaqspfrftvgjd.method_5805()) {
         if (this.bhbgqneaqspfrftvgjd.method_5858(this.bxlmatrogqhhngijwkl.field_1724) > 36.0) {
            this.bwtdjrzcbwzxlhnzeze();
         } else if (++this.bxkagzohvosysrxtrge > 60) {
            this.bwtdjrzcbwzxlhnzeze();
         } else if (this.bzbjoxsksylgbyyyhqr > 0) {
            this.bzbjoxsksylgbyyyhqr--;
         } else if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1 && var1.method_17782() == this.bhbgqneaqspfrftvgjd) {
            int var4 = this.bvkwmhzeisgjkjysjrl(this.bhbgqneaqspfrftvgjd);
            if (var4 >= 0 && this.bobkvzzyhqobtygjdzm < 0 && this.bxlmatrogqhhngijwkl.field_1761 != null) {
               this.bttyykaquvwfjsoncto = var4;
               this.btotothfsargccwmkuz = 2;
               class_1297 var3 = this.bhbgqneaqspfrftvgjd;
               this.bxlmatrogqhhngijwkl.field_1761.method_2918(this.bxlmatrogqhhngijwkl.field_1724, var3);
               this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
               if (this.btotothfsargccwmkuz == 2) {
                  this.bwtdjrzcbwzxlhnzeze();
               }
            } else {
               this.bwtdjrzcbwzxlhnzeze();
            }
         }
      } else {
         this.bwtdjrzcbwzxlhnzeze();
      }
   }

   public void borvalxlozrjhuuxjgq(class_1297 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1761 != null) {
         if (this.bobkvzzyhqobtygjdzm < 0) {
            if (this.btotothfsargccwmkuz == 2) {
               if (this.bttyykaquvwfjsoncto >= 0) {
                  this.bylqppvrivjcegolaag(
                     this.bttyykaquvwfjsoncto,
                     this.bwypmopgmmpkhxynwtg >= 0 ? this.bwypmopgmmpkhxynwtg : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
                  );
                  this.bgvdrgdcazczfgdobto = 2;
               }
            } else if (this.btotothfsargccwmkuz == 0) {
               bsnsgoscledcgljnroo var2 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
               if (var2 == null || !var2.blnkycjhotsdbmeggss() || !var2.buwzispvqkjblldhina()) {
                  if (this.breaobwkbkatzyiagkb >= 0) {
                     if (!this.berqbnnjkrobqfrswht.bmwcsftxhkayxvxszyk() || var1 instanceof class_1657) {
                        if (btaykxshdwqketntxcm(var1)) {
                           if (this.boyqsccijamlqoolnmx()) {
                              int var3 = this.biccmydgzhtalamaebv.bgchnprwtirmjdwzuhn();
                              if (var3 >= 100 || ThreadLocalRandom.current().nextInt(100) < var3) {
                                 int var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                                 this.bylqppvrivjcegolaag(this.breaobwkbkatzyiagkb, var4);
                                 this.bhbgqneaqspfrftvgjd = var1;
                                 this.bwypmopgmmpkhxynwtg = var4;
                                 this.bgvdrgdcazczfgdobto = 1;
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

   public void bxgvbciobrmehilaocd() {
      if (this.bgvdrgdcazczfgdobto == 1) {
         this.btotothfsargccwmkuz = 1;
         this.bzbjoxsksylgbyyyhqr = this.bizfvdqclwlawpemnvo.bgchnprwtirmjdwzuhn();
         this.bxkagzohvosysrxtrge = 0;
         this.bobkvzzyhqobtygjdzm = -1;
         this.bzyagshizlzjlfwqpby = -1;
         this.bgvdrgdcazczfgdobto = 0;
      } else if (this.bgvdrgdcazczfgdobto == 2) {
         this.bgvdrgdcazczfgdobto = 0;
         this.byapfhwiarpvkghietl();
         this.bbichfgnxicfpvdtduu();
      } else {
         this.bgvdrgdcazczfgdobto = 0;
         this.byapfhwiarpvkghietl();
      }
   }

   private void byapfhwiarpvkghietl() {
      if (this.bobkvzzyhqobtygjdzm >= 0) {
         if (!this.blogxsanzfhycfrwwxg.bmwcsftxhkayxvxszyk()) {
            this.bobkvzzyhqobtygjdzm = -1;
            this.bzyagshizlzjlfwqpby = -1;
         } else {
            int var1 = this.bjaayisppmzoofqdohj.bgchnprwtirmjdwzuhn();
            if (var1 <= 0) {
               this.buksvanaaozleohecoc();
            } else {
               this.bzkmozpariqenfmwulk = var1;
            }
         }
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.btotothfsargccwmkuz == 0 ? null : String.format(Locale.ROOT, "§7stun §f%dt", Math.max(this.bzbjoxsksylgbyyyhqr, 0));
   }

   private int bvkwmhzeisgjkjysjrl(class_1297 var1) {
      class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
      if (var2 == null) {
         return -1;
      } else {
         int var3 = -1;
         int var4 = -1;
         float var5 = 0.0F;

         for (int var6 = 0; var6 < 9; var6++) {
            class_1799 var7 = var2.method_31548().method_5438(var6);
            if (var7.method_31574(class_1802.field_49814)) {
               if (var3 < 0) {
                  var3 = var6;
               }

               float var8 = byqzdheuyjzuyzckwpi.benumylyzzmtucdkghr(var7, var2.method_73183());
               if (var8 < var5) {
                  var5 = var8;
                  var4 = var6;
               }
            }
         }

         return this.boidurxiybjjwsrlwnj.bmwcsftxhkayxvxszyk()
               && var4 >= 0
               && var1 instanceof class_1309 var9
               && byqzdheuyjzuyzckwpi.bhvdvppnlbjgaonttre(var9) >= this.bfisdynedlycpaathng.bhjfvyxsgudcgswdbor()
            ? var4
            : var3;
      }
   }

   private boolean boyqsccijamlqoolnmx() {
      if (!this.bzvzjgmfhttmfvmuwqf.bzasaihdbjxonxhsoky("Hold Key")) {
         return true;
      } else if (this.bxlmatrogqhhngijwkl.field_1690 != null && this.bxlmatrogqhhngijwkl.field_1690.field_1886 != null) {
         class_306 var1 = ((KeyMappingAccessor)this.bxlmatrogqhhngijwkl.field_1690.field_1886).getKey();
         if (var1 != null && !var1.equals(class_3675.field_16237)) {
            int var2 = var1.method_1444();
            return var2 < 0 ? false : class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static int bygcbzhhqfasvdhrspw(class_746 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         class_10590 var2 = (class_10590)var0.method_31548().method_5438(var1).method_58694(class_9334.field_55878);
         if (var2 != null && var2.comp_3602() > 0.0F) {
            return var1;
         }
      }

      return -1;
   }

   private static boolean btaykxshdwqketntxcm(class_1297 var0) {
      if (var0 instanceof class_1309 var1) {
         return var1.method_6039() ? true : var1.method_6115() && var1.method_6030().method_58694(class_9334.field_56396) != null;
      } else {
         return false;
      }
   }

   private void bbichfgnxicfpvdtduu() {
      this.btotothfsargccwmkuz = 0;
      this.bhbgqneaqspfrftvgjd = null;
      this.bxkagzohvosysrxtrge = 0;
      this.bzbjoxsksylgbyyyhqr = 0;
      this.bwypmopgmmpkhxynwtg = -1;
      this.bttyykaquvwfjsoncto = -1;
   }

   private void bwtdjrzcbwzxlhnzeze() {
      this.buugcbsiqaozrzfviwm();
      this.bbichfgnxicfpvdtduu();
   }

   private void buugcbsiqaozrzfviwm() {
      if (this.bwypmopgmmpkhxynwtg >= 0 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() != this.bwypmopgmmpkhxynwtg) {
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bwypmopgmmpkhxynwtg);
            this.bckiukythwjhnbwpjoh();
         }

         this.bwypmopgmmpkhxynwtg = -1;
      }
   }

   private void bylqppvrivjcegolaag(int var1, int var2) {
      int var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      if (var3 != var1) {
         this.bzyagshizlzjlfwqpby = var2;
         this.bobkvzzyhqobtygjdzm = var1;
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var1);
         this.bckiukythwjhnbwpjoh();
      }
   }

   private void restore() {
      if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzyagshizlzjlfwqpby >= 0 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bzyagshizlzjlfwqpby);
         this.bckiukythwjhnbwpjoh();
      }

      this.bobkvzzyhqobtygjdzm = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bzkmozpariqenfmwulk = 0;
   }

   private void buksvanaaozleohecoc() {
      if (this.bobkvzzyhqobtygjdzm >= 0 && this.bzyagshizlzjlfwqpby >= 0 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bzyagshizlzjlfwqpby);
         this.bvebcjrphvedoxyismv = true;
      }

      this.bobkvzzyhqobtygjdzm = -1;
      this.bzyagshizlzjlfwqpby = -1;
      this.bzkmozpariqenfmwulk = 0;
   }

   private void bckiukythwjhnbwpjoh() {
      if (this.bxlmatrogqhhngijwkl.field_1761 != null) {
         ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$ensureHasSentCarriedItem();
      }
   }
}
