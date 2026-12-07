package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.balanpoilkqqzfqcwkg;
import com.bulletclient.client.util.bbqzlhkrjgxbleusvui;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static benumylyzzmtucdkghr brstfzvdpwrrcqbkksi;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdkzorzgbvefwndxngq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfizikpncmpkzhizulh;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkeqhavhxmhshpwfldc;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bfgzzrdupmmghsrujnz;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bvuwyewbtczprjtguxc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq barhhtebfrqbdrdssqk;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdkvcaoqewhjmltzbbo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkeawickqtgfkxqsluq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpsjalzwbrpytimwnxg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnnsroteyziejjedbox;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkuywfbjmsntgmgbzir;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blatnurhzxgcjxrpxsw;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brewkvdkiitwjeqaxug;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmsvpmsiwpbebjmpuaf;
   private final balanpoilkqqzfqcwkg bfzmyvfugbbqwpdstnb = new balanpoilkqqzfqcwkg();
   private boolean boqkobffgzxmvcuylwd = false;
   private boolean bexthdqbxmmidlbxjxy = false;
   private Object brrtufkqopvfwrapssa;
   private Object bcsayptmquteobpkgqc;

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk()
         ? bbqzlhkrjgxbleusvui.bkctflqpmnptkckehdv(this.bfgzzrdupmmghsrujnz.bssqwvmfvyzmqkwuelc(), this.bfgzzrdupmmghsrujnz.bvxiifkhmtbttqinsio(), "cps")
         : bbqzlhkrjgxbleusvui.bmxhdmsyyewusypwexs(this.bfizikpncmpkzhizulh.bhjfvyxsgudcgswdbor()) + "cps";
   }

   public benumylyzzmtucdkghr() {
      super(
         "AutoClicker",
         "Clicks while attack is held, or on its own",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(74);
      this.bdkzorzgbvefwndxngq = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Hold", "Hold", "Auto"));
      this.bfizikpncmpkzhizulh = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("CPS", 12.0, 1.0, 20.0, false, 0.5));
      this.bkeqhavhxmhshpwfldc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Randomize", true));
      this.bfgzzrdupmmghsrujnz = this.add(new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("CPS Range", 8.0, 12.0, 1.0, 20.0, false, 0.5));
      this.bvuwyewbtczprjtguxc = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Timing Pattern", "Uniform", "Uniform", "Smooth"));
      this.barhhtebfrqbdrdssqk = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rhythm Drift", 25.0, 0.0, 100.0, true));
      this.bdkvcaoqewhjmltzbbo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Interval Jitter (ms)", 50.0, 0.0, 250.0, true));
      this.bkeawickqtgfkxqsluq = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pause Chance", 0.0, 0.0, 10.0, false, 0.5));
      this.bpsjalzwbrpytimwnxg = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Pause Length", 100.0, 50.0, 500.0, true));
      this.bnnsroteyziejjedbox = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Respect Cooldown", true));
      this.bkuywfbjmsntgmgbzir = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cooldown %", 95.0, 0.0, 100.0, true));
      this.blatnurhzxgcjxrpxsw = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Weapons Only", false));
      this.brewkvdkiitwjeqaxug = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Players Only", false));
      this.bmsvpmsiwpbebjmpuaf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Swing In Air", true));
      this.bfizikpncmpkzhizulh.benumylyzzmtucdkghr(() -> !this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk());
      this.bfgzzrdupmmghsrujnz.benumylyzzmtucdkghr(this.bkeqhavhxmhshpwfldc::bmwcsftxhkayxvxszyk);
      this.bvuwyewbtczprjtguxc.benumylyzzmtucdkghr(this.bkeqhavhxmhshpwfldc::bmwcsftxhkayxvxszyk);
      this.barhhtebfrqbdrdssqk
         .benumylyzzmtucdkghr(() -> this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk() && this.bvuwyewbtczprjtguxc.bzasaihdbjxonxhsoky("Smooth"));
      this.bdkvcaoqewhjmltzbbo.benumylyzzmtucdkghr(this.bkeqhavhxmhshpwfldc::bmwcsftxhkayxvxszyk);
      this.bkeawickqtgfkxqsluq.benumylyzzmtucdkghr(this.bkeqhavhxmhshpwfldc::bmwcsftxhkayxvxszyk);
      this.bpsjalzwbrpytimwnxg
         .benumylyzzmtucdkghr(() -> this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk() && this.bkeawickqtgfkxqsluq.bhjfvyxsgudcgswdbor() > 0.0);
      this.bkuywfbjmsntgmgbzir.benumylyzzmtucdkghr(this.bnnsroteyziejjedbox::bmwcsftxhkayxvxszyk);
      brstfzvdpwrrcqbkksi = this;
   }

   public static benumylyzzmtucdkghr bcydsseiocsvyolilxl() {
      return brstfzvdpwrrcqbkksi;
   }

   public int beehllndibqiyelatke() {
      return (int)Math.round(
         this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk()
            ? (this.bfgzzrdupmmghsrujnz.bssqwvmfvyzmqkwuelc() + this.bfgzzrdupmmghsrujnz.bvxiifkhmtbttqinsio()) * 0.5
            : this.bfizikpncmpkzhizulh.bhjfvyxsgudcgswdbor()
      );
   }

   public void becwcijvkntprarvpxs(int var1) {
      this.bfizikpncmpkzhizulh.bvgzgwrclrwtmyyzdmz(var1);
      this.bkeqhavhxmhshpwfldc.bdyoawrbljahdmcyqqi(false);
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.boqkobffgzxmvcuylwd = false;
      this.bexthdqbxmmidlbxjxy = false;
      this.bfzmyvfugbbqwpdstnb.bobwzwehhhdsnmvhjhg();
      this.brrtufkqopvfwrapssa = this.bcsayptmquteobpkgqc = null;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (!this.bvenaeqfhxhgykdonsx()) {
         this.bucesqkqtpivjgfahau();
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.blnkycjhotsdbmeggss() && this.bvenaeqfhxhgykdonsx()) {
         if (this.brrtufkqopvfwrapssa != this.bxlmatrogqhhngijwkl.field_1724 || this.bcsayptmquteobpkgqc != this.bxlmatrogqhhngijwkl.field_1687) {
            this.bucesqkqtpivjgfahau();
            this.brrtufkqopvfwrapssa = this.bxlmatrogqhhngijwkl.field_1724;
            this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
         }

         boolean var1 = this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434();
         boolean var2 = this.bdkzorzgbvefwndxngq.bzasaihdbjxonxhsoky("Auto");
         boolean var3 = var2 || var1;
         this.boqkobffgzxmvcuylwd = var3;
         if (!var3) {
            this.bucesqkqtpivjgfahau();
            return false;
         } else {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var4 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (var4 != null && var4.bwxbdufrcrtxbotjxpi()) {
               return false;
            } else if (btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo() != null) {
               this.bucesqkqtpivjgfahau();
               return false;
            } else {
               long var5 = System.nanoTime();
               balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var7 = this.bviaqbjsfofaonbfwma();
               if (!this.bexthdqbxmmidlbxjxy) {
                  this.bexthdqbxmmidlbxjxy = true;
                  if (!var2 || var1) {
                     this.bfzmyvfugbbqwpdstnb.benumylyzzmtucdkghr(var5, var7);
                     return false;
                  }
               }

               if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
               )) {
                  this.bfzmyvfugbbqwpdstnb.benumylyzzmtucdkghr(var5, var7);
                  return false;
               } else if (this.bxlmatrogqhhngijwkl.field_1724.method_6115() || this.bxlmatrogqhhngijwkl.field_1761.method_2923()) {
                  return false;
               } else if (this.blatnurhzxgcjxrpxsw.bmwcsftxhkayxvxszyk() && !this.buumwhulkuevzvybuto()) {
                  return false;
               } else if (this.bnnsroteyziejjedbox.bmwcsftxhkayxvxszyk()
                  && this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F) < this.bkuywfbjmsntgmgbzir.bhjfvyxsgudcgswdbor() / 100.0) {
                  this.bfzmyvfugbbqwpdstnb.bodabpczduvejphnxlz();
                  return false;
               } else {
                  if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var8) {
                     class_1297 var12 = var8.method_17782();
                     double var10 = this.bxlmatrogqhhngijwkl.field_1724.method_55755();
                     if (var12 == this.bxlmatrogqhhngijwkl.field_1724
                        || !var12.method_5805()
                        || var12.method_7325()
                        || this.brewkvdkiitwjeqaxug.bmwcsftxhkayxvxszyk() && !(var12 instanceof class_1657)
                        || !this.bxlmatrogqhhngijwkl.field_1724.method_6057(var12)
                        || this.bxlmatrogqhhngijwkl.field_1724.method_33571().method_1025(var8.method_17784()) > var10 * var10) {
                        return false;
                     }

                     if (!this.bkctflqpmnptkckehdv(var5, var7)) {
                        return false;
                     }

                     this.bxlmatrogqhhngijwkl.field_1761.method_2918(this.bxlmatrogqhhngijwkl.field_1724, var12);
                     if (com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bsxbmuiesuzzynliroy()) {
                        return false;
                     }

                     if (!bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                        this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
                     )) {
                        return false;
                     }

                     this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
                  } else {
                     if (this.bxlmatrogqhhngijwkl.field_1765 == null
                        || this.bxlmatrogqhhngijwkl.field_1765.method_17783() != class_240.field_1333
                        || !this.bmsvpmsiwpbebjmpuaf.bmwcsftxhkayxvxszyk()) {
                        return false;
                     }

                     if (!this.bkctflqpmnptkckehdv(var5, var7)) {
                        return false;
                     }

                     this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
                     bbyqkpbgykuxfyclqxa.bvgzgwrclrwtmyyzdmz(
                        this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
                     );
                  }

                  return true;
               }
            }
         }
      } else {
         this.bucesqkqtpivjgfahau();
         return false;
      }
   }

   private boolean bvenaeqfhxhgykdonsx() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325();
   }

   private boolean buumwhulkuevzvybuto() {
      class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      return var1.method_31573(class_3489.field_42611)
         || var1.method_31573(class_3489.field_42612)
         || var1.method_31573(class_3489.field_63257)
         || var1.method_31574(class_1802.field_49814);
   }

   private balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv bviaqbjsfofaonbfwma() {
      return new balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv(
         this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk() ? this.bfgzzrdupmmghsrujnz.bssqwvmfvyzmqkwuelc() : this.bfizikpncmpkzhizulh.bhjfvyxsgudcgswdbor(),
         this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk() ? this.bfgzzrdupmmghsrujnz.bvxiifkhmtbttqinsio() : this.bfizikpncmpkzhizulh.bhjfvyxsgudcgswdbor(),
         this.bkeqhavhxmhshpwfldc.bmwcsftxhkayxvxszyk(),
         this.bvuwyewbtczprjtguxc.bzasaihdbjxonxhsoky("Smooth"),
         this.barhhtebfrqbdrdssqk.bhjfvyxsgudcgswdbor(),
         this.bkeawickqtgfkxqsluq.bhjfvyxsgudcgswdbor(),
         (long)(this.bpsjalzwbrpytimwnxg.bhjfvyxsgudcgswdbor() * 1000000.0),
         0L,
         (long)(this.bdkvcaoqewhjmltzbbo.bhjfvyxsgudcgswdbor() * 1000000.0)
      );
   }

   private boolean bkctflqpmnptkckehdv(long var1, balanpoilkqqzfqcwkg.bkctflqpmnptkckehdv var3) {
      return this.bnnsroteyziejjedbox.bmwcsftxhkayxvxszyk()
         ? this.bfzmyvfugbbqwpdstnb.bvvjsfohvxmiundfxqx(var1, var3)
         : this.bfzmyvfugbbqwpdstnb.bfxqezogxjgsojjjzvw(var1, var3);
   }

   public boolean bjbfqhshbqlvdlvvusl() {
      return this.boqkobffgzxmvcuylwd;
   }
}
