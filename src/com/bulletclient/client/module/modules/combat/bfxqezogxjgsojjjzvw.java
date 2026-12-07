package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.LivingEntityAccessor;
import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.bpgdndbyyponrgxylnc;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.btbcbyfsotqsqmllqba;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public class bfxqezogxjgsojjjzvw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   public static final int bevffpasdvocwfswozj = 5;
   private static bfxqezogxjgsojjjzvw bxvijvaqvhefruntrzu;
   private static boolean bzsivlwhapknimpxakl;
   private static long byyxuzphsgvbsexojtu;
   private static final double bqsfqrvzqntlwsxbczs = 2.95;
   private final class_310 bbmuotknuyliutayajf = class_310.method_1551();
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhwugwsoizbmvdpnluv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Auto Jump", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bunynvlmtnfbynacpcf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Smart Hits", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpsjhrnpskioxoihela = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Stop Sprint", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bydprjhlgupahcdbgqu = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hit After Damage", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btgechhxwxxznrdwnuj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false)
   );
   private final com.bulletclient.client.util.bzujzkwqutjsgvveokp bzdomlhvsucyhiwwiln = new com.bulletclient.client.util.bzujzkwqutjsgvveokp();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfitqxakzgaocxkrafc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Silent FOV", 90.0, 1.0, 360.0, true)
   );
   private final com.bulletclient.client.util.bsxubcxqdnuuobulofm bcdbwvowpwbfoawlvcs = new com.bulletclient.client.util.bsxubcxqdnuuobulofm();
   private final bpgdndbyyponrgxylnc bgzajyietucivxcqkjt = new bpgdndbyyponrgxylnc();
   private class_1309 bsodwdcrpxgduxsysfq;
   private boolean byrxkkkhzwzvcyldkhc;
   private boolean bbbxhzsczlvmsgyalqs;
   private boolean bpmajrzbjwcbsvtddmt;
   private boolean biwpdynqparjrbxklud;
   private boolean busegzusiydpjvdnuap;
   private boolean bprowyvevvnsmbosjpw;
   private class_746 buhxkjcusxdwwypsawb;
   private long bnipoknexcdrvjkxhgy;
   private long bqyodzgymilkptufdrf;
   private float bvplzfyhscpbgidrgit;
   private float bjhwiovwzumxeixzasy;
   private String bionfeexyhaekslvlsj = "";
   private String bevkvacordrtbjuzmnr = "waiting for sent aim";

   private bfxqezogxjgsojjjzvw() {
      super(
         "AlwaysCrit",
         "Queues charged attacks for a native jump critical",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      throw new UnsupportedOperationException("AlwaysCrit was removed");
   }

   public static bfxqezogxjgsojjjzvw bvoaxlyklarcevjsybq() {
      return bxvijvaqvhefruntrzu;
   }

   public static long brwrzqwbwwtknezdnzv() {
      return byyxuzphsgvbsexojtu;
   }

   public static void bvxzuoiqpouizmicdwh() {
      bzsivlwhapknimpxakl = true;
   }

   public static void brpoawinnkytsoouugd() {
      bzsivlwhapknimpxakl = false;
   }

   public static boolean bgwhwihbukxgcmfkmlw(class_1657 var0) {
      return var0.method_7261(0.5F) > 0.9F;
   }

   static float bkyvbvsrcgqutuatnyq() {
      return bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq();
   }

   static float bduerghvnfxovuowvek(float var0) {
      return bdouxrpiozhfqfxdiem.bduerghvnfxovuowvek(var0);
   }

   public static void bqvfnbleutdmpguxhqn(float var0, float var1) {
      bdouxrpiozhfqfxdiem.bvdpwmeksstpuskuqac(var0, var1);
   }

   public static void bibtpzeosqcslbgzcnv(int var0) {
      bfxqezogxjgsojjjzvw var1 = bxvijvaqvhefruntrzu;
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bbmuotknuyliutayajf.field_1724 != null
         && var1.bbmuotknuyliutayajf.field_1724.method_5628() == var0) {
         var1.buhxkjcusxdwwypsawb = var1.bbmuotknuyliutayajf.field_1724;
         var1.bqyodzgymilkptufdrf = var1.bnipoknexcdrvjkxhgy;
         if (var1.bzdomlhvsucyhiwwiln.active()) {
            var1.bprowyvevvnsmbosjpw = true;
         }
      }
   }

   public static boolean bsxbmuiesuzzynliroy() {
      bfxqezogxjgsojjjzvw var0 = bxvijvaqvhefruntrzu;
      if (var0 == null) {
         return false;
      } else {
         boolean var1 = var0.byrxkkkhzwzvcyldkhc;
         var0.byrxkkkhzwzvcyldkhc = false;
         return var1;
      }
   }

   public boolean bjriiuymtuhhvicugdj() {
      return this.blnkycjhotsdbmeggss() && this.busegzusiydpjvdnuap;
   }

   public boolean bddgyvvhbsumknsavhh() {
      return this.blnkycjhotsdbmeggss() && (this.bzdomlhvsucyhiwwiln.active() || this.biwpdynqparjrbxklud);
   }

   public boolean bjbuqboszjjecjhwvtr(class_1297 var1) {
      return this.bfnsuzvcsbyccduijpu() && this.bsodwdcrpxgduxsysfq == var1;
   }

   public void bupjcdexpmkvgzzrtxp(class_1297 var1) {
   }

   public boolean bfwnowqfvyryzkyaosh() {
      return this.blnkycjhotsdbmeggss() && this.bzdomlhvsucyhiwwiln.active();
   }

   public boolean bjsfxglyackdpbaeiux() {
      boolean var1 = this.bpmajrzbjwcbsvtddmt;
      this.bpmajrzbjwcbsvtddmt = false;
      return var1;
   }

   public void bewbmnbtsaohduqnjet() {
      if (this.bzdomlhvsucyhiwwiln.active() && this.bbmuotknuyliutayajf.field_1690 != null && !this.biwpdynqparjrbxklud) {
         if (!this.bbmuotknuyliutayajf.field_1690.field_1903.method_1434()) {
            this.bbmuotknuyliutayajf.field_1690.field_1903.method_23481(true);
            this.biwpdynqparjrbxklud = true;
         }
      }
   }

   public void byxfavzbtydhvewjyqh() {
      this.bpmajrzbjwcbsvtddmt = false;
      this.brekuijckhbotgwznao();
      class_746 var1 = this.bbmuotknuyliutayajf.field_1724;
      if (!this.bzdomlhvsucyhiwwiln.active()
         || !this.benumylyzzmtucdkghr(var1, this.bsodwdcrpxgduxsysfq)
         || !this.btktsyzjpevueiiqpxe(var1)
         || var1.method_24828() && !(var1.method_18798().field_1351 > 0.0)) {
         this.bvndcteukjafoabmecx("Jump could not start");
      } else {
         this.bsmeqzoihnuefmyjogr("Using the current flight");
      }
   }

   private void brekuijckhbotgwznao() {
      if (this.biwpdynqparjrbxklud && this.bbmuotknuyliutayajf.field_1690 != null) {
         this.bbmuotknuyliutayajf.field_1690.field_1903.method_23481(false);
      }

      this.biwpdynqparjrbxklud = false;
   }

   public boolean bxncoqjatpdqxpxgouc(class_1297 var1) {
      if (bpzotoruksazpirqayu.beheuaxlkpyhciqcmqx(var1)) {
         this.byrxkkkhzwzvcyldkhc = false;
         return false;
      } else {
         return this.bvvjsfohvxmiundfxqx(var1, null);
      }
   }

   public boolean bxdqzobyltkxlokvcvp(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss() && !this.bbbxhzsczlvmsgyalqs && !bzsivlwhapknimpxakl) {
         class_746 var2 = this.bbmuotknuyliutayajf.field_1724;
         if (!(var1 instanceof class_1309 var3 && this.benumylyzzmtucdkghr(var2, var3))) {
            return true;
         } else if (this.bzdomlhvsucyhiwwiln.active()) {
            return false;
         } else {
            return bkctflqpmnptkckehdv(var2.method_5836(1.0F), bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var3)) > 2.95
               ? true
               : this.bdyoawrbljahdmcyqqi(var2)
                  && this.bzkstwxwvmfnbzwwxya(var2)
                  && bgwhwihbukxgcmfkmlw(var2)
                  && var3.field_6235 == 0
                  && this.benumylyzzmtucdkghr(var2, (class_1297)var3);
         }
      } else {
         return true;
      }
   }

   public boolean bkctflqpmnptkckehdv(class_1297 var1, bpzotoruksazpirqayu var2) {
      return bzsivlwhapknimpxakl ? false : var2 != null && var2.blnkycjhotsdbmeggss() && this.bvvjsfohvxmiundfxqx(var1, var2);
   }

   public void benumylyzzmtucdkghr(class_1297 var1, bpzotoruksazpirqayu var2) {
      class_746 var3 = this.bbmuotknuyliutayajf.field_1724;
      if (this.blnkycjhotsdbmeggss() && var2 != null && var2.blnkycjhotsdbmeggss() && var1 instanceof class_1309 var4 && this.benumylyzzmtucdkghr(var3, var4)) {
         this.bkctflqpmnptkckehdv(var3, var4);
      }
   }

   public boolean bfxqezogxjgsojjjzvw(class_1297 var1, bpzotoruksazpirqayu var2) {
      class_746 var3 = this.bbmuotknuyliutayajf.field_1724;
      if (this.blnkycjhotsdbmeggss()
         && !bzsivlwhapknimpxakl
         && !this.bzdomlhvsucyhiwwiln.active()
         && var2 != null
         && var2.blnkycjhotsdbmeggss()
         && var1 instanceof class_1309 var4
         && this.benumylyzzmtucdkghr(var3, var4)) {
         this.bkctflqpmnptkckehdv(var3, var4);
         if (var3.method_24828() && !this.btewvctgzwuxdhjclwb(var3)
            || !this.bpsjhrnpskioxoihela.bmwcsftxhkayxvxszyk() && var3.method_5624()
            || bkctflqpmnptkckehdv(var3.method_5836(1.0F), bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var4)) > 2.95) {
            return false;
         } else if (this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk() && var3.method_24828()) {
            btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv var5 = this.bfxqezogxjgsojjjzvw(var3, 1);
            return !this.bssjifcbliuubueddkh(var3)
               && this.bkctflqpmnptkckehdv(var5)
               && btbcbyfsotqsqmllqba.bvvjsfohvxmiundfxqx(this.bkctflqpmnptkckehdv(var3, var2, var5.ticks()), var5.ticks(), 2, !this.bzkstwxwvmfnbzwwxya(var3));
         } else {
            return var3.method_7261(5.5F) > 0.9F && var2.bgfnbmapexybopiwsny(5);
         }
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(bpzotoruksazpirqayu var1) {
      return this.blnkycjhotsdbmeggss() && this.bzdomlhvsucyhiwwiln.buyqnnfipfccvsmjvwp(var1);
   }

   public void benumylyzzmtucdkghr(bpzotoruksazpirqayu var1) {
      if (this.bzdomlhvsucyhiwwiln.buyqnnfipfccvsmjvwp(var1)) {
         this.bvndcteukjafoabmecx("TriggerBot disabled");
      }
   }

   private boolean bvvjsfohvxmiundfxqx(class_1297 var1, bpzotoruksazpirqayu var2) {
      this.byrxkkkhzwzvcyldkhc = false;
      if (this.bbbxhzsczlvmsgyalqs) {
         return false;
      } else if (bzsivlwhapknimpxakl) {
         bzsivlwhapknimpxakl = false;
         this.bvndcteukjafoabmecx("Explicit attack override");
         return false;
      } else {
         class_746 var3 = this.bbmuotknuyliutayajf.field_1724;
         if (this.blnkycjhotsdbmeggss() && var1 instanceof class_1309 var4 && this.benumylyzzmtucdkghr(var3, var4)) {
            if (this.bzdomlhvsucyhiwwiln.active()) {
               if (var4 == this.bsodwdcrpxgduxsysfq && this.btktsyzjpevueiiqpxe(var3)) {
                  this.byrxkkkhzwzvcyldkhc = true;
                  return true;
               }

               this.bvndcteukjafoabmecx("Attack context changed");
            }

            if (this.bdyoawrbljahdmcyqqi(var3)
               && this.bzkstwxwvmfnbzwwxya(var3)
               && bgwhwihbukxgcmfkmlw(var3)
               && var4.field_6235 == 0
               && this.benumylyzzmtucdkghr(var3, (class_1297)var4)) {
               return false;
            } else {
               if (!this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk()) {
                  if (!this.bhwugwsoizbmvdpnluv.bmwcsftxhkayxvxszyk() && var3.method_24828()
                     || !this.bpsjhrnpskioxoihela.bmwcsftxhkayxvxszyk() && var3.method_5624()) {
                     return false;
                  }

                  if (var3.method_24828() && !this.btewvctgzwuxdhjclwb(var3)) {
                     return false;
                  }
               }

               if (bkctflqpmnptkckehdv(var3.method_5836(1.0F), bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var4)) > 2.95) {
                  return false;
               } else {
                  this.bcdbwvowpwbfoawlvcs.bobwzwehhhdsnmvhjhg();
                  this.bkctflqpmnptkckehdv(var3, var4);
                  if (this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk()) {
                     boolean var5 = bgwhwihbukxgcmfkmlw(var3)
                        && this.benumylyzzmtucdkghr(var3, (class_1297)var4)
                        && (var2 == null ? var4.field_6235 == 0 : var2.bcrzzofeumkoltukdab(var4));
                     com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var6 = this.bkctflqpmnptkckehdv(
                        var3, var2, var5, this.bssjifcbliuubueddkh(var3), 1
                     );
                     if (var6 == com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.CRIT_NOW
                        || var6 == com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.NORMAL_NOW) {
                        this.bsmeqzoihnuefmyjogr(
                           var6 == com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.CRIT_NOW
                              ? "Smart: critical selected"
                              : "Smart: normal selected"
                        );
                        return false;
                     }
                  }

                  this.bsodwdcrpxgduxsysfq = var4;
                  if (!this.bzdomlhvsucyhiwwiln.bkctflqpmnptkckehdv(this.bvgzgwrclrwtmyyzdmz(var3), var2)) {
                     this.bsodwdcrpxgduxsysfq = null;
                     return false;
                  } else {
                     this.bprowyvevvnsmbosjpw = this.bssjifcbliuubueddkh(var3);
                     this.bionfeexyhaekslvlsj = "";
                     this.bhxqotgssmnhsolyerz(var3);
                     this.byrxkkkhzwzvcyldkhc = true;
                     this.bsmeqzoihnuefmyjogr("Attack queued");
                     return true;
                  }
               }
            }
         } else {
            this.bvndcteukjafoabmecx("Attack context unavailable");
            return false;
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bnipoknexcdrvjkxhgy++;
      if (this.bzdomlhvsucyhiwwiln.active()) {
         class_746 var1 = this.bbmuotknuyliutayajf.field_1724;
         if (!this.benumylyzzmtucdkghr(var1, this.bsodwdcrpxgduxsysfq)) {
            this.bvndcteukjafoabmecx("Attack context unavailable");
         } else if (!this.btktsyzjpevueiiqpxe(var1)) {
            this.bvndcteukjafoabmecx("Attack context changed");
         } else {
            bpzotoruksazpirqayu var2 = this.bzdomlhvsucyhiwwiln.owner() instanceof bpzotoruksazpirqayu var3 ? var3 : null;
            if (var2 != null && !var2.blnkycjhotsdbmeggss()) {
               this.bvndcteukjafoabmecx("TriggerBot disabled");
            } else {
               this.bkctflqpmnptkckehdv(var1, this.bsodwdcrpxgduxsysfq);
               boolean var15 = this.benumylyzzmtucdkghr(var1, (class_1297)this.bsodwdcrpxgduxsysfq);
               boolean var16 = bgwhwihbukxgcmfkmlw(var1);
               com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var5 = null;
               if (this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk()) {
                  boolean var6 = var16
                     && var15
                     && (var2 == null ? this.bsodwdcrpxgduxsysfq.field_6235 == 0 : var2.bcrzzofeumkoltukdab(this.bsodwdcrpxgduxsysfq));
                  var5 = this.bkctflqpmnptkckehdv(var1, var2, var6, this.bprowyvevvnsmbosjpw, 0);
                  this.busegzusiydpjvdnuap = this.bpsjhrnpskioxoihela.bmwcsftxhkayxvxszyk()
                     && !var1.method_24828()
                     && (
                        var5 == com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.WAIT_FOR_CRIT
                           || var5 == com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.CRIT_NOW
                     );
               } else {
                  this.busegzusiydpjvdnuap = this.bpsjhrnpskioxoihela.bmwcsftxhkayxvxszyk()
                     && (!var1.method_24828() || this.bprowyvevvnsmbosjpw && this.bydprjhlgupahcdbgqu.bmwcsftxhkayxvxszyk());
               }

               if (!var1.method_24828() || this.bprowyvevvnsmbosjpw && this.bydprjhlgupahcdbgqu.bmwcsftxhkayxvxszyk()) {
                  this.brekuijckhbotgwznao();
               }

               if (this.busegzusiydpjvdnuap) {
                  var1.method_5728(false);
               }

               this.bhxqotgssmnhsolyerz(var1);
               boolean var17 = this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk()
                  ? var5 == com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv.PREPARE_JUMP
                  : var1.method_7261(5.5F) > 0.9F && (var2 == null || var2.bgfnbmapexybopiwsny(5));
               com.bulletclient.client.util.bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv var7 = this.bzdomlhvsucyhiwwiln
                  .bkctflqpmnptkckehdv(
                     new com.bulletclient.client.util.bzujzkwqutjsgvveokp.bfxqezogxjgsojjjzvw(
                        this.bvgzgwrclrwtmyyzdmz(var1),
                        var1.method_24828(),
                        this.bdyoawrbljahdmcyqqi(var1),
                        var16,
                        this.bzkstwxwvmfnbzwwxya(var1),
                        var15,
                        var2 == null ? this.bsodwdcrpxgduxsysfq.field_6235 == 0 : var2.bgvhmxwsciufdwwectb(this.bsodwdcrpxgduxsysfq),
                        this.btewvctgzwuxdhjclwb(var1),
                        var17,
                        this.bprowyvevvnsmbosjpw,
                        this.bydprjhlgupahcdbgqu.bmwcsftxhkayxvxszyk(),
                        var5
                     )
                  );
               switch (var7) {
                  case JUMP:
                     this.bpmajrzbjwcbsvtddmt = true;
                     break;
                  case ATTACK:
                  case NORMAL_ATTACK:
                     if (var2 != null && !var2.bxbnogimqepjhflxfya()) {
                        this.bvndcteukjafoabmecx("Action delay active");
                        return;
                     }

                     if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var1, this.bbmuotknuyliutayajf.field_1687, var1.field_6012)) {
                        this.bsmeqzoihnuefmyjogr("Attack already sent");
                        this.blqgidzkiaxjwoteesc();
                        return;
                     }

                     class_1309 var8 = this.bsodwdcrpxgduxsysfq;
                     if (!this.bduerghvnfxovuowvek(var8)
                        || !this.bvgzgwrclrwtmyyzdmz(bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum(), bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda())) {
                        this.bvndcteukjafoabmecx("Target outside Silent FOV");
                        return;
                     }

                     this.bbbxhzsczlvmsgyalqs = true;
                     int var9 = 0;
                     bpzotoruksazpirqayu var10 = var2;
                     boolean var11 = false;

                     try {
                        if (var10 != null) {
                           var9 = var10.bkctflqpmnptkckehdv(true, var8);
                        }

                        this.bbmuotknuyliutayajf.field_1761.method_2918(var1, var8);
                        if (!bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var1, this.bbmuotknuyliutayajf.field_1687, var1.field_6012)) {
                           this.bsmeqzoihnuefmyjogr("Attack blocked");
                           return;
                        }

                        var1.method_6104(class_1268.field_5808);
                        byyxuzphsgvbsexojtu = System.currentTimeMillis();
                        this.bsmeqzoihnuefmyjogr(
                           var7 == com.bulletclient.client.util.bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv.ATTACK
                              ? "Critical attack released"
                              : (this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk() ? "Smart: charged normal hit" : "Charged hit after damage")
                        );
                     } finally {
                        if (var2 != null) {
                           var11 = var2.bbcnwnsagshdshpfueg(var9);
                        }

                        this.bbbxhzsczlvmsgyalqs = false;
                        this.blqgidzkiaxjwoteesc();
                     }

                     if (var2 != null) {
                        var2.bzmjafghqhyoewxwcdt(var11);
                     }
                     break;
                  case CANCEL:
                     this.bsmeqzoihnuefmyjogr(this.bzdomlhvsucyhiwwiln.reason());
                     this.blqgidzkiaxjwoteesc();
                     break;
                  case WAIT:
                     this.bsmeqzoihnuefmyjogr(
                        "waiting for sent aim".equals(this.bzdomlhvsucyhiwwiln.reason()) ? this.bevkvacordrtbjuzmnr : this.bzdomlhvsucyhiwwiln.reason()
                     );
               }
            }
         }
      }
   }

   private com.bulletclient.client.util.bzujzkwqutjsgvveokp.benumylyzzmtucdkghr bvgzgwrclrwtmyyzdmz(class_746 var1) {
      return new com.bulletclient.client.util.bzujzkwqutjsgvveokp.benumylyzzmtucdkghr(
         var1, this.bbmuotknuyliutayajf.field_1687, this.bsodwdcrpxgduxsysfq, var1.method_31548().method_67532(), var1.method_6047().method_7909()
      );
   }

   private boolean bssjifcbliuubueddkh(class_746 var1) {
      return this.buhxkjcusxdwwypsawb == var1 && this.bnipoknexcdrvjkxhgy - this.bqyodzgymilkptufdrf <= 2L;
   }

   private void bkctflqpmnptkckehdv(class_746 var1, class_1309 var2) {
      class_238 var3 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var2);
      class_243 var4 = var1.method_73189();
      this.bgzajyietucivxcqkjt
         .bkctflqpmnptkckehdv(
            new bpgdndbyyponrgxylnc.bkctflqpmnptkckehdv(
               var1,
               this.bbmuotknuyliutayajf.field_1687,
               var2,
               this.bnipoknexcdrvjkxhgy,
               var4.field_1352,
               var4.field_1351,
               var4.field_1350,
               (var3.field_1323 + var3.field_1320) * 0.5,
               var3.field_1322,
               (var3.field_1321 + var3.field_1324) * 0.5,
               var3.field_1322,
               var3.field_1325,
               (var3.field_1320 - var3.field_1323) * 0.5,
               (var3.field_1324 - var3.field_1321) * 0.5,
               var1.method_5836(1.0F).field_1351 - var4.field_1351,
               var1.method_18798().field_1351,
               var1.method_24828()
            )
         );
   }

   private com.bulletclient.client.util.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_746 var1, bpzotoruksazpirqayu var2, boolean var3, boolean var4, int var5
   ) {
      btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv var6 = this.bfxqezogxjgsojjjzvw(var1, var5);
      boolean var7 = (this.bpsjhrnpskioxoihela.bmwcsftxhkayxvxszyk() || !var1.method_5624()) && this.bkctflqpmnptkckehdv(var6);
      boolean var8 = var1.method_24828()
         && btbcbyfsotqsqmllqba.bvvjsfohvxmiundfxqx(this.bkctflqpmnptkckehdv(var1, var2, var6.ticks()), var6.ticks(), 2, !this.bzkstwxwvmfnbzwwxya(var1));
      return this.bcdbwvowpwbfoawlvcs
         .bkctflqpmnptkckehdv(
            new com.bulletclient.client.util.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(
               this.bnipoknexcdrvjkxhgy,
               var3,
               this.bdyoawrbljahdmcyqqi(var1) && this.bzkstwxwvmfnbzwwxya(var1),
               var1.method_24828(),
               this.btewvctgzwuxdhjclwb(var1),
               var8,
               var4,
               var6.ticks(),
               var7
            )
         );
   }

   private int bkctflqpmnptkckehdv(class_746 var1, bpzotoruksazpirqayu var2, int var3) {
      if (var3 >= 0 && var3 <= 40) {
         if (var2 != null) {
            return var2.blyosljivckuietwish(var3);
         } else {
            for (int var4 = 0; var4 <= var3; var4++) {
               if (var1.method_7261(0.5F + var4) > 0.9F) {
                  return var4;
               }
            }

            return Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(class_746 var1, int var2) {
      if (this.bhchzcpptyvoksmewkr(var1)
         && !var1.method_5771()
         && !var1.method_35053()
         && !var1.method_6059(class_1294.field_5902)
         && !var1.method_6059(class_1294.field_5906)) {
         double var3 = var1.method_56989();
         return var1.method_24828()
            ? btbcbyfsotqsqmllqba.bsxubcxqdnuuobulofm(((LivingEntityAccessor)var1).bullet$getJumpPower(), var3, var2)
            : btbcbyfsotqsqmllqba.bygcbzhhqfasvdhrspw(var1.method_18798().field_1351, var3);
      } else {
         return btbcbyfsotqsqmllqba.buprbnyhedvsnqbcwvm;
      }
   }

   private boolean bkctflqpmnptkckehdv(btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv var1) {
      return var1.ticks() <= 40 && this.bgzajyietucivxcqkjt.bsxubcxqdnuuobulofm(var1.ticks(), 2.95, var1.eyeRise());
   }

   private boolean bhchzcpptyvoksmewkr(class_746 var1) {
      return !var1.method_5799() && !var1.method_6101() && !var1.method_74025();
   }

   private boolean btktsyzjpevueiiqpxe(class_746 var1) {
      return this.bzdomlhvsucyhiwwiln.benumylyzzmtucdkghr(this.bvgzgwrclrwtmyyzdmz(var1));
   }

   private boolean bduerghvnfxovuowvek(class_1297 var1) {
      if (this.bbmuotknuyliutayajf.field_1724 != null && var1 != null) {
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var2 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         class_243 var3 = this.bbmuotknuyliutayajf.field_1724.method_33571();
         class_243 var4 = var1.method_5829().method_1005();
         return bscesnbzsvqjaftmpal.bkctflqpmnptkckehdv(
            var2.yaw(),
            var2.pitch(),
            var3.field_1352,
            var3.field_1351,
            var3.field_1350,
            var4.field_1352,
            var4.field_1351,
            var4.field_1350,
            this.bfitqxakzgaocxkrafc.bhjfvyxsgudcgswdbor()
         );
      } else {
         return false;
      }
   }

   private boolean bvgzgwrclrwtmyyzdmz(float var1, float var2) {
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var3 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      return bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var3.yaw(), var3.pitch(), var1, var2, this.bfitqxakzgaocxkrafc.bhjfvyxsgudcgswdbor());
   }

   private boolean benumylyzzmtucdkghr(class_746 var1, class_1309 var2) {
      com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var3 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
      return var1 != null
         && this.bbmuotknuyliutayajf.field_1687 != null
         && this.bbmuotknuyliutayajf.field_1761 != null
         && this.bbmuotknuyliutayajf.field_1755 == null
         && (var3 == null || !var3.blnkycjhotsdbmeggss())
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6115()
         && !var1.method_31549().field_7479
         && !var1.method_6128()
         && !var1.method_5765()
         && (this.bunynvlmtnfbynacpcf.bmwcsftxhkayxvxszyk() || this.bhchzcpptyvoksmewkr(var1))
         && var2 != null
         && var2.method_5805()
         && this.bbmuotknuyliutayajf.field_1687.method_8469(var2.method_5628()) == var2
         && this.bduerghvnfxovuowvek(var2);
   }

   private boolean btewvctgzwuxdhjclwb(class_746 var1) {
      return this.bhwugwsoizbmvdpnluv.bmwcsftxhkayxvxszyk()
         && var1.method_24828()
         && var1.method_18798().field_1351 <= 0.0
         && this.bhchzcpptyvoksmewkr(var1)
         && !var1.method_6059(class_1294.field_5902)
         && !var1.method_6059(class_1294.field_5906)
         && this.bbmuotknuyliutayajf.field_1687.method_8587(var1, var1.method_5829().method_989(0.0, 0.6, 0.0));
   }

   private boolean bdyoawrbljahdmcyqqi(class_746 var1) {
      LocalPlayerSentStateAccessor var2 = (LocalPlayerSentStateAccessor)var1;
      return var1.field_6017 > 0.0
         && !var1.method_24828()
         && !var2.bullet$getLastOnGround()
         && !var1.method_6101()
         && !var1.method_5799()
         && !var1.method_74025()
         && !var1.method_5765()
         && !var1.method_5624();
   }

   private boolean bzkstwxwvmfnbzwwxya(class_746 var1) {
      return !var1.method_5624() && !((LocalPlayerSentStateAccessor)var1).bullet$getWasSprinting();
   }

   private boolean benumylyzzmtucdkghr(class_746 var1, class_1297 var2) {
      if (!this.bduerghvnfxovuowvek(var2)) {
         this.bevkvacordrtbjuzmnr = "Target outside Silent FOV";
         return false;
      } else {
         float var3 = bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum();
         float var4 = bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda();
         if (!Float.isFinite(var3) || !Float.isFinite(var4)) {
            this.bevkvacordrtbjuzmnr = "Waiting for the first sent rotation";
            return false;
         } else if (!this.bvgzgwrclrwtmyyzdmz(var3, var4)) {
            this.bevkvacordrtbjuzmnr = "Waiting for a sent rotation inside Silent FOV";
            return false;
         } else {
            class_243 var5 = var1.method_5836(1.0F);
            double var6 = Math.toRadians(var3);
            double var8 = Math.toRadians(var4);
            class_243 var10 = new class_243(-Math.sin(var6) * Math.cos(var8), -Math.sin(var8), Math.cos(var6) * Math.cos(var8));
            class_238 var11 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var2);
            class_243 var12 = var11.method_1006(var5) ? var5 : (class_243)var11.method_992(var5, var5.method_1019(var10.method_1021(2.95))).orElse(null);
            if (var12 == null) {
               this.bevkvacordrtbjuzmnr = bkctflqpmnptkckehdv(var5, var11) > 2.95 ? "Target outside attack reach" : "Sent rotation misses target";
               return false;
            } else if (this.bbmuotknuyliutayajf
                  .field_1687
                  .method_17742(new class_3959(var5, var12, class_3960.field_17558, class_242.field_1348, var1))
                  .method_17783()
               != class_240.field_1333) {
               this.bevkvacordrtbjuzmnr = "Attack line is blocked";
               return false;
            } else {
               return true;
            }
         }
      }
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, class_238 var1) {
      return var0.method_1022(
         new class_243(
            class_3532.method_15350(var0.field_1352, var1.field_1323, var1.field_1320),
            class_3532.method_15350(var0.field_1351, var1.field_1322, var1.field_1325),
            class_3532.method_15350(var0.field_1350, var1.field_1321, var1.field_1324)
         )
      );
   }

   private void bhxqotgssmnhsolyerz(class_746 var1) {
      class_238 var2 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(this.bsodwdcrpxgduxsysfq);
      class_243 var3 = var1.method_5836(1.0F);
      double var4 = Math.min(0.15, (var2.field_1325 - var2.field_1322) * 0.25);
      class_243 var6 = new class_243(
         (var2.field_1323 + var2.field_1320) * 0.5,
         class_3532.method_15350(var3.field_1351, var2.field_1322 + var4, var2.field_1325 - var4),
         (var2.field_1321 + var2.field_1324) * 0.5
      );
      class_243 var7 = var6.method_1020(var3);
      float var8 = (float)Math.toDegrees(Math.atan2(var7.field_1350, var7.field_1352)) - 90.0F;
      float var9 = (float)(-Math.toDegrees(Math.atan2(var7.field_1351, Math.hypot(var7.field_1352, var7.field_1350))));
      float var10 = bdouxrpiozhfqfxdiem.bwleoywiofjzywbxvum();
      float var11 = bdouxrpiozhfqfxdiem.bjbxqmevnksivfxyfda();
      if (!Float.isFinite(var10)) {
         var10 = var1.method_36454();
      }

      if (!Float.isFinite(var11)) {
         var11 = var1.method_36455();
      }

      this.bvplzfyhscpbgidrgit = bdouxrpiozhfqfxdiem.bcfpuxispeuznnnukaq(var10 + class_3532.method_15363(class_3532.method_15393(var8 - var10), -45.0F, 45.0F));
      this.bjhwiovwzumxeixzasy = class_3532.method_15363(
         bdouxrpiozhfqfxdiem.bhcptxmfkkfatanvrjg(var11 + class_3532.method_15363(var9 - var11, -30.0F, 30.0F)), -90.0F, 90.0F
      );
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.blnkycjhotsdbmeggss()
         && this.bzdomlhvsucyhiwwiln.active()
         && this.bsodwdcrpxgduxsysfq != null
         && this.bsodwdcrpxgduxsysfq.method_5805()
         && this.bduerghvnfxovuowvek(this.bsodwdcrpxgduxsysfq);
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bvplzfyhscpbgidrgit;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bjhwiovwzumxeixzasy;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 11;
   }

   private void bsmeqzoihnuefmyjogr(String var1) {
      if (this.btgechhxwxxznrdwnuj.bmwcsftxhkayxvxszyk()
         && this.bbmuotknuyliutayajf.field_1724 != null
         && var1 != null
         && !var1.equals(this.bionfeexyhaekslvlsj)) {
         this.bionfeexyhaekslvlsj = var1;
         this.bbmuotknuyliutayajf.field_1705.method_1758(class_2561.method_43470("[AlwaysCrit] " + var1), false);
      }
   }

   private void bvndcteukjafoabmecx(String var1) {
      if (this.bzdomlhvsucyhiwwiln.active()) {
         this.bsmeqzoihnuefmyjogr(var1);
      }

      this.bzdomlhvsucyhiwwiln.bqkygwxqiuclgvfqitn();
      this.blqgidzkiaxjwoteesc();
   }

   private void blqgidzkiaxjwoteesc() {
      this.brekuijckhbotgwznao();
      this.bpmajrzbjwcbsvtddmt = false;
      this.busegzusiydpjvdnuap = false;
      this.bprowyvevvnsmbosjpw = false;
      this.bsodwdcrpxgduxsysfq = null;
      this.bcdbwvowpwbfoawlvcs.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bvndcteukjafoabmecx("Disabled");
      this.buhxkjcusxdwwypsawb = null;
      this.bgzajyietucivxcqkjt.bobwzwehhhdsnmvhjhg();
      this.byrxkkkhzwzvcyldkhc = false;
      bzsivlwhapknimpxakl = false;
   }
}
