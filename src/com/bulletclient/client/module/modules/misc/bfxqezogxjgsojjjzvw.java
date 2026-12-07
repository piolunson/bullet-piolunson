package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd;
import com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov;
import com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo;
import com.bulletclient.client.module.modules.combat.bygcbzhhqfasvdhrspw;
import com.bulletclient.client.module.modules.combat.bylqppvrivjcegolaag;
import com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bsxpjigvdpogcwoeawd;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_3489;
import net.minecraft.class_7923;
import net.minecraft.class_9334;

public final class bfxqezogxjgsojjjzvw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final bhchzcpptyvoksmewkr bkpswxgljqutdiqdpot = this.add(new bhchzcpptyvoksmewkr("Sword Config", "", 128));
   private final bhchzcpptyvoksmewkr byqsupdgqwmrctkoqrj = this.add(new bhchzcpptyvoksmewkr("Mace Config", "", 128));
   private final bhchzcpptyvoksmewkr baojwcgsdgovoydrbvs = this.add(new bhchzcpptyvoksmewkr("Crystal Config", "", 128));
   private final bhchzcpptyvoksmewkr bqanyqfvjvcevqbivwo = this.add(new bhchzcpptyvoksmewkr("Pot Config", "", 128));
   private final bhchzcpptyvoksmewkr bwrcgdajzfbhjladsia = this.add(new bhchzcpptyvoksmewkr("UHC Config", "", 128));
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmyrybtivafkawxkbax = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 20.0, 5.0, 100.0, true, 5.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhyzgzatjyybqbwjbiv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw buflzdaigitekehwrpt = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Wait While Busy", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqzcskptmxvjgdejbhv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Retry Delay", 40.0, 20.0, 200.0, true, 20.0), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhqbtyqefhzbtmdmwkv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Feedback", true), () -> true
   );
   private final bsxpjigvdpogcwoeawd bwcqaamukdpyqzieorq = new bsxpjigvdpogcwoeawd();
   private Object brtrqdjaojhkiehriqq;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private String bubxsitratdojyuppqh = "";
   private String bnfiksxhvqhbkefhdec = "Waiting for a kit";
   private long bwsnwkypnsextlptkrd = Long.MIN_VALUE;
   private long bqfehowlvdoavuqqwui = Long.MIN_VALUE;

   public bfxqezogxjgsojjjzvw() {
      super(
         "AutoConfig",
         "Loads the assigned local profile after a stable inventory kit; samples every 10 ticks",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
         long var2 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         if (this.brtrqdjaojhkiehriqq != this.bxlmatrogqhhngijwkl.field_1724
            || this.bqvfnbleutdmpguxhqn != this.bxlmatrogqhhngijwkl.field_1687
            || this.bssjifcbliuubueddkh != var1
            || this.bqfehowlvdoavuqqwui != Long.MIN_VALUE && var2 < this.bqfehowlvdoavuqqwui) {
            this.bobwzwehhhdsnmvhjhg();
            this.brtrqdjaojhkiehriqq = this.bxlmatrogqhhngijwkl.field_1724;
            this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
            this.bssjifcbliuubueddkh = var1;
         }

         this.bqfehowlvdoavuqqwui = var2;
         if (Math.floorMod(var2, 10) == 0) {
            bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr var4 = this.bbfokwozuipleybboqy();
            String var5 = this.bkctflqpmnptkckehdv(var4);
            boolean var6 = this.bndfncoypfrxebrbwvm() || this.buflzdaigitekehwrpt.bmwcsftxhkayxvxszyk() && this.blixfxrsmmxtnmlyqdc();
            bsxpjigvdpogcwoeawd.bkctflqpmnptkckehdv var7 = this.bwcqaamukdpyqzieorq
               .bkctflqpmnptkckehdv(var2, var4, var5, this.bmyrybtivafkawxkbax.bgchnprwtirmjdwzuhn(), var6);
            this.bnfiksxhvqhbkefhdec = var4 == null
               ? "Waiting for a kit"
               : (var5.isBlank() ? "Assign a " + var4.label() + " profile" : (var6 ? "Waiting for the current action" : var4.label() + ": " + var5));
            if (var4 != null && var5.isBlank()) {
               this.brtrqdjaojhkiehriqq(this.bnfiksxhvqhbkefhdec, var2);
            }

            if (var7 != null) {
               boolean var8 = ConfigManager.bkctflqpmnptkckehdv(var7.profile(), this);
               if (!this.blnkycjhotsdbmeggss()
                  || this.bxlmatrogqhhngijwkl.field_1724 != this.brtrqdjaojhkiehriqq
                  || this.bxlmatrogqhhngijwkl.field_1687 != this.bqvfnbleutdmpguxhqn
                  || this.bxlmatrogqhhngijwkl.method_1562() == null
                  || this.bxlmatrogqhhngijwkl.method_1562().method_48296() != this.bssjifcbliuubueddkh
                  || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
                  this.bobwzwehhhdsnmvhjhg();
               } else if (this.bwcqaamukdpyqzieorq.bkctflqpmnptkckehdv(var7, var8, var2, this.bqzcskptmxvjgdejbhv.bgchnprwtirmjdwzuhn())) {
                  this.bnfiksxhvqhbkefhdec = var8
                     ? "Loaded " + var7.kit().label() + " profile: " + var7.profile()
                     : "Cannot load local profile: " + var7.profile() + "; retrying later";
                  this.brtrqdjaojhkiehriqq(this.bnfiksxhvqhbkefhdec, var2);
               }
            }
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr bbfokwozuipleybboqy() {
      boolean var1 = false;
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      boolean var5 = false;
      boolean var6 = false;
      boolean var7 = false;
      int var8 = 0;
      class_1661 var9 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();

      for (int var10 = 0; var10 < var9.method_5439(); var10++) {
         class_1799 var11 = var9.method_5438(var10);
         if (!var11.method_7960()) {
            var1 |= var11.method_31573(class_3489.field_42611);
            var2 |= var11.method_31574(class_1802.field_49814);
            var3 |= var11.method_31574(class_1802.field_8301);
            var4 |= var11.method_31574(class_1802.field_8281);
            var5 |= var11.method_31574(class_1802.field_8786);
            var6 |= var11.method_31574(class_1802.field_8705);
            var7 |= var11.method_31574(class_1802.field_8187);
            if (boywqhgueiwfaisthrc(var11)) {
               var8++;
            }
         }
      }

      return bsxpjigvdpogcwoeawd.bkctflqpmnptkckehdv(new bsxpjigvdpogcwoeawd.bfxqezogxjgsojjjzvw(var1, var2, var3, var4, var5, var6, var7, var8));
   }

   private static boolean boywqhgueiwfaisthrc(class_1799 var0) {
      if (!var0.method_31574(class_1802.field_8574) && !var0.method_31574(class_1802.field_8436) && !var0.method_31574(class_1802.field_8150)) {
         return false;
      } else {
         class_1844 var1 = (class_1844)var0.method_58694(class_9334.field_49651);
         return var1 == null
            ? false
            : (Boolean)var1.comp_2378()
               .map(var0x -> class_7923.field_41179.method_10221((class_1842)var0x.comp_349()))
               .map(var0x -> var0x.method_12832().contains("healing"))
               .orElse(false);
      }
   }

   private String bkctflqpmnptkckehdv(bsxpjigvdpogcwoeawd.benumylyzzmtucdkghr var1) {
      if (var1 == null) {
         return "";
      } else {
         String var2 = switch (var1) {
            case SWORD -> this.bkpswxgljqutdiqdpot.bftnhtyrririhlmzfns();
            case MACE -> this.byqsupdgqwmrctkoqrj.bftnhtyrririhlmzfns();
            case CRYSTAL -> this.baojwcgsdgovoydrbvs.bftnhtyrririhlmzfns();
            case POT -> this.bqanyqfvjvcevqbivwo.bftnhtyrririhlmzfns();
            case UHC -> this.bwrcgdajzfbhjladsia.bftnhtyrririhlmzfns();
         };
         return var2 == null ? "" : var2.strip();
      }
   }

   private boolean bndfncoypfrxebrbwvm() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      bdmvtagzavpyabgrtov var2 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
      bylqppvrivjcegolaag var3 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
      bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      return this.bxlmatrogqhhngijwkl.field_1755 != null
         || this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bxlmatrogqhhngijwkl.field_1724.field_7498
         || !bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(this)
         || briqjsvflebwnawlima.active()
         || var1 != null && var1.bykvcgbspnnsftomkng()
         || com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
         || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         || com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         || barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()
         || bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         || com.bulletclient.client.module.modules.combat.bvvjsfohvxmiundfxqx.bbtvrttvahvdqcervva()
         || bygcbzhhqfasvdhrspw.bbtvrttvahvdqcervva()
         || var2 != null && var2.bagwytfhleawkxnkliu()
         || var3 != null && var3.bfatqxrsgwaxcpapxre()
         || var4 != null && var4.blnkycjhotsdbmeggss() && var4.buwzispvqkjblldhina();
   }

   private boolean blixfxrsmmxtnmlyqdc() {
      return this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         || this.bxlmatrogqhhngijwkl.field_1724.field_6235 > 0
         || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012 - 1
         );
   }

   private void brtrqdjaojhkiehriqq(String var1, long var2) {
      if (this.bhqbtyqefhzbtmdmwkv.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (!var1.equals(this.bubxsitratdojyuppqh) || this.bwsnwkypnsextlptkrd == Long.MIN_VALUE || var2 - this.bwsnwkypnsextlptkrd >= 200L) {
            if (this.bwsnwkypnsextlptkrd == Long.MIN_VALUE || var2 < this.bwsnwkypnsextlptkrd || var2 - this.bwsnwkypnsextlptkrd >= 40L) {
               this.bubxsitratdojyuppqh = var1;
               this.bwsnwkypnsextlptkrd = var2;
               this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[Bullet] AutoConfig: " + var1), false);
            }
         }
      }
   }

   public String bkorovqxmhhcqhbzquo() {
      return this.bnfiksxhvqhbkefhdec;
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bwcqaamukdpyqzieorq.bobwzwehhhdsnmvhjhg();
      this.brtrqdjaojhkiehriqq = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = null;
      this.bubxsitratdojyuppqh = "";
      this.bwsnwkypnsextlptkrd = Long.MIN_VALUE;
      this.bqfehowlvdoavuqqwui = Long.MIN_VALUE;
      this.bnfiksxhvqhbkefhdec = "Waiting for a kit";
   }
}
