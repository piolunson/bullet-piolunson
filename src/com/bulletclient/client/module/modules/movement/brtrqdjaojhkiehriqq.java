package com.bulletclient.client.module.modules.movement;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdhquxqlcfgsqorvjia;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bkaofnzgxkgroplfqym;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_3675;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.lwjgl.glfw.GLFW;

public class brtrqdjaojhkiehriqq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bwyxqucrouvbvtureoc {
   private static brtrqdjaojhkiehriqq bopoglkwtynghzlrcox;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bzvgwgfrdkogymmfxyq = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Assist", "Assist", "Silent")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwojnlfutnnotdzwctl = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Timing", "Auto", "Auto", "Manual")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcnfoyhhpnjwumpwwnw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 1.0, 0.0, 4.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjiziiucmknwmafjqwx = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Window", 2.0, 0.0, 4.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgbxcuuejqsxivhdils = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Down Pitch", 85.5, 80.0, 90.0, false)
   );
   private final bshxgnxuijttnwgyqct bbtdkpcxadrpzjoemav = new bshxgnxuijttnwgyqct();
   private class_746 bssjkldqswifxzkiafo;
   private Object btdcujinjzudppvcyrq;
   private Object behdfvxwhbqjouvevsw;
   private Object babxdzrzqwtqczrwkft;
   private boolean bcnchywrfcguykvqkql;
   private boolean bzyxxmdhdcaamzvolqn;
   private boolean babnhywfodgoukgefdb;
   private boolean btpnrbkkioyjjycalht;
   private int bxigywwkqvidytqdsqs;
   private int bmebjmwapyboebgdcgv;
   private int besuykzyiqywytkddkh;
   private boolean bfylvpoblkiqrvnhiio;
   private boolean bcgrtwgsdhlbuuquwcn;
   private boolean brdozurdzhdaiixbnnt;
   private boolean birnyjemlfmequrcswq;
   private boolean bscjxglzhldnogbwkci;
   private boolean bwihoczmcnyrajpkysu;
   private long bhchzcpptyvoksmewkr;
   private int bwjapxdenljczyvpsqj;
   private float bpbckjnjkmjpfubpxwx;
   private class_1799 bsmtpduhnxcfocumwen;

   public brtrqdjaojhkiehriqq() {
      super(
         "WindChargeJump",
         "Timed native Wind Charge jumps and one-press silent launches",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      this.bcnfoyhhpnjwumpwwnw.benumylyzzmtucdkghr(() -> this.bwojnlfutnnotdzwctl.bzasaihdbjxonxhsoky("Manual"));
      this.bjiziiucmknwmafjqwx.benumylyzzmtucdkghr(() -> this.bwojnlfutnnotdzwctl.bzasaihdbjxonxhsoky("Manual"));
      this.bgbxcuuejqsxivhdils.benumylyzzmtucdkghr(() -> this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Assist"));
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv((btaomodwytqnozbssan)this);
      bopoglkwtynghzlrcox = this;
   }

   public static brtrqdjaojhkiehriqq blhftfkoyvpmlpiwwnd() {
      return bopoglkwtynghzlrcox;
   }

   public boolean bpeddxlxajflmttphcs() {
      return this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent");
   }

   public boolean bddgyvvhbsumknsavhh() {
      return this.bcnchywrfcguykvqkql || this.bzyxxmdhdcaamzvolqn || this.babnhywfodgoukgefdb || this.bcgrtwgsdhlbuuquwcn;
   }

   public boolean byxikebgcfmfulpjato() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && (
            this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49098)
               || this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_49098)
         );
   }

   public void bbwsqhnbxgzxwhfqwew() {
      if (this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent") && this.bxlmatrogqhhngijwkl.method_18854()) {
         if (this.bxinoqzkznlxrsfwpll()) {
            if (this.bcgrtwgsdhlbuuquwcn || this.bcnchywrfcguykvqkql || this.bzyxxmdhdcaamzvolqn || this.babnhywfodgoukgefdb) {
               return;
            }

            this.setEnabled(false);
         }

         this.bfylvpoblkiqrvnhiio = true;

         try {
            this.setEnabled(true);
         } finally {
            this.bfylvpoblkiqrvnhiio = false;
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bmazrlrdiqozxtaepey();
      if (this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent")) {
         if (this.bfylvpoblkiqrvnhiio && this.available() && this.grounded()) {
            this.bpxvngkgbryxkmddubt();
            this.bwjapxdenljczyvpsqj = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            this.bcgrtwgsdhlbuuquwcn = true;
            this.brdozurdzhdaiixbnnt = false;
         } else {
            this.setEnabled(false);
         }
      }
   }

   private boolean available() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      return this.bxlmatrogqhhngijwkl.method_18854()
         && var1 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1690 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_5765()
         && !var1.method_31549().field_7479
         && !var1.method_6128()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569();
   }

   private boolean grounded() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      return var1 != null
         && var1.method_24828()
         && !var1.method_5799()
         && !var1.method_5771()
         && !var1.method_6101()
         && Double.isFinite(var1.method_18798().field_1351)
         && var1.method_18798().field_1351 <= 0.0;
   }

   private void bpxvngkgbryxkmddubt() {
      this.bssjkldqswifxzkiafo = this.bxlmatrogqhhngijwkl.field_1724;
      this.btdcujinjzudppvcyrq = this.bxlmatrogqhhngijwkl.field_1687;
      this.babxdzrzqwtqczrwkft = this.bxlmatrogqhhngijwkl.field_1761;
      this.behdfvxwhbqjouvevsw = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private boolean sameScene() {
      return this.available()
         && this.bssjkldqswifxzkiafo == this.bxlmatrogqhhngijwkl.field_1724
         && this.btdcujinjzudppvcyrq == this.bxlmatrogqhhngijwkl.field_1687
         && this.babxdzrzqwtqczrwkft == this.bxlmatrogqhhngijwkl.field_1761
         && this.behdfvxwhbqjouvevsw == this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private boolean bpgdsetsrtqrhxelrkt() {
      return !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bqsnigicpxetdqmcice();
   }

   public brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1657 var1, class_1268 var2) {
      boolean var3 = this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent") && this.birnyjemlfmequrcswq && this.bcgrtwgsdhlbuuquwcn;
      if (this.blnkycjhotsdbmeggss()
         && this.available()
         && var1 == this.bxlmatrogqhhngijwkl.field_1724
         && var2 != null
         && this.grounded()
         && (this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Assist") || this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent"))
         && (this.bwojnlfutnnotdzwctl.bzasaihdbjxonxhsoky("Auto") || this.bwojnlfutnnotdzwctl.bzasaihdbjxonxhsoky("Manual"))
         && !this.bcnchywrfcguykvqkql
         && !this.bzyxxmdhdcaamzvolqn
         && !this.babnhywfodgoukgefdb
         && this.bpgdsetsrtqrhxelrkt()
         && (!this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent") || var3)
         && (var3 ? "WindChargeJump" : "Vanilla / unknown").equals(byulykeufmoxkldhaiw.owner())) {
         if ((bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this)
            && (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this)) {
            class_1799 var4 = var1.method_5998(var2);
            float var5 = var1.method_36455();
            double var6 = var3 ? 80.0 : this.bgbxcuuejqsxivhdils.bhjfvyxsgudcgswdbor();
            if (var4.method_31574(class_1802.field_49098)
               && !var1.method_7357().method_7904(var4)
               && Float.isFinite(var5)
               && Double.isFinite(var6)
               && !(var6 < 80.0)
               && !(var6 > 90.0)
               && !(var5 < var6)
               && !(var5 > 90.0F)) {
               int var8 = this.byrpccqgcqvghqmgfaw();
               return var8 >= 0
                     && Double.isFinite(this.bcnfoyhhpnjwumpwwnw.bhjfvyxsgudcgswdbor())
                     && !(this.bcnfoyhhpnjwumpwwnw.bhjfvyxsgudcgswdbor() < 0.0)
                     && !(this.bcnfoyhhpnjwumpwwnw.bhjfvyxsgudcgswdbor() > 4.0)
                     && Double.isFinite(this.bjiziiucmknwmafjqwx.bhjfvyxsgudcgswdbor())
                     && !(this.bjiziiucmknwmafjqwx.bhjfvyxsgudcgswdbor() < 0.0)
                     && !(this.bjiziiucmknwmafjqwx.bhjfvyxsgudcgswdbor() > 4.0)
                  ? new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1724,
                     this.bxlmatrogqhhngijwkl.field_1687,
                     this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
                     this.bxlmatrogqhhngijwkl.field_1761,
                     this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                     this.bwojnlfutnnotdzwctl.bzasaihdbjxonxhsoky("Manual") ? this.bcnfoyhhpnjwumpwwnw.bgchnprwtirmjdwzuhn() : var8,
                     this.bzvgwgfrdkogymmfxyq.bftnhtyrririhlmzfns(),
                     this.bhchzcpptyvoksmewkr
                  )
                  : null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private int byrpccqgcqvghqmgfaw() {
      return this.bdweqfedteebsuatzjt(false);
   }

   private int bdweqfedteebsuatzjt(boolean var1) {
      class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
      class_243 var3 = var2.method_33571();
      class_243 var4 = (var1 ? new class_243(0.0, -1.5, 0.0) : var2.method_5720().method_1021(1.5))
         .method_1031(var2.method_18798().field_1352, 0.0, var2.method_18798().field_1350);
      if (Double.isFinite(var3.field_1352 + var3.field_1351 + var3.field_1350 + var4.field_1352 + var4.field_1351 + var4.field_1350)
         && !(var4.field_1351 >= 0.0)) {
         class_3965 var5 = this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(new class_3959(var3, var3.method_1019(var4.method_1021(4.0)), class_3960.field_17558, class_242.field_1348, var2));
         return var5.method_17783() == class_240.field_1332 && var5.method_17780() == class_2350.field_11036
            ? bdhquxqlcfgsqorvjia.bsxpjigvdpogcwoeawd(var3.field_1351 - var5.method_17784().field_1351, -var4.field_1351)
            : -1;
      } else {
         return -1;
      }
   }

   public void bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1, class_1269 var2) {
      if (var1 != null && !var1.bbglrtlipbekfoorinl) {
         var1.bbglrtlipbekfoorinl = true;
         if (var2 instanceof class_9860
            && this.blnkycjhotsdbmeggss()
            && this.available()
            && this.bpgdsetsrtqrhxelrkt()
            && var1.bcjmeyyybwuhmjyalwv == this.bhchzcpptyvoksmewkr
            && var1.bdmmzpwhkafjyweuekj.equals(this.bzvgwgfrdkogymmfxyq.bftnhtyrririhlmzfns())
            && var1.bcvysidfceqjbxqddcd == this.bxlmatrogqhhngijwkl.field_1724
            && var1.bpditodgtwdujqnebuz == this.bxlmatrogqhhngijwkl.field_1687
            && var1.bocndghnihztwrscjne == this.bxlmatrogqhhngijwkl.field_1761
            && var1.bbgdsqxqrgmdftnfvct == this.bxlmatrogqhhngijwkl.method_1562().method_48296()
            && var1.beflzklaafdldxhybto == this.bxlmatrogqhhngijwkl.field_1724.field_6012
            && !this.bcnchywrfcguykvqkql
            && !this.bzyxxmdhdcaamzvolqn
            && !this.babnhywfodgoukgefdb) {
            this.bpxvngkgbryxkmddubt();
            this.bmebjmwapyboebgdcgv = var1.bygetaxjkfnrxqiggsj;
            this.bcnchywrfcguykvqkql = true;
         }
      }
   }

   public boolean btyorqtqmaknxpxhbyd() {
      if (!this.sameScene()) {
         this.bmazrlrdiqozxtaepey();
         return false;
      } else {
         boolean var1 = this.bcnchywrfcguykvqkql;
         this.bcnchywrfcguykvqkql = false;
         if (var1) {
            this.bzyxxmdhdcaamzvolqn = true;
            this.bxigywwkqvidytqdsqs = 0;
         } else if (this.bzyxxmdhdcaamzvolqn) {
            this.bxigywwkqvidytqdsqs++;
         }

         if (this.bzyxxmdhdcaamzvolqn && this.bxigywwkqvidytqdsqs >= this.bmebjmwapyboebgdcgv) {
            int var2 = this.bwojnlfutnnotdzwctl.bzasaihdbjxonxhsoky("Manual") ? this.bjiziiucmknwmafjqwx.bgchnprwtirmjdwzuhn() : 1;
            if (this.bxigywwkqvidytqdsqs > this.bmebjmwapyboebgdcgv + var2) {
               this.bmazrlrdiqozxtaepey();
               return false;
            } else {
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public void bewbmnbtsaohduqnjet() {
      if (this.sameScene() && this.bzyxxmdhdcaamzvolqn && this.grounded()) {
         this.bzyxxmdhdcaamzvolqn = false;
         if (this.babnhywfodgoukgefdb || !this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434()) {
            if (!this.babnhywfodgoukgefdb) {
               this.btpnrbkkioyjjycalht = this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434();
               this.babnhywfodgoukgefdb = true;
            }

            this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_23481(true);
            this.besuykzyiqywytkddkh = 0;
         }
      } else {
         this.bmazrlrdiqozxtaepey();
      }
   }

   private void brekuijckhbotgwznao() {
      if (this.babnhywfodgoukgefdb) {
         this.babnhywfodgoukgefdb = false;
         if (this.bxlmatrogqhhngijwkl.field_1690 != null) {
            boolean var1 = false;
            if (this.bxlmatrogqhhngijwkl.field_1755 == null && this.bxlmatrogqhhngijwkl.method_1569()) {
               class_306 var2 = ((KeyMappingAccessor)this.bxlmatrogqhhngijwkl.field_1690.field_1903).getKey();
               if (var2.method_1442() == class_307.field_1672 && var2.method_1444() >= 0 && var2.method_1444() <= 7) {
                  var1 = GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var2.method_1444()) == 1;
               } else if (var2.method_1442() == class_307.field_1668 && var2.method_1444() >= 0) {
                  var1 = class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2.method_1444());
               } else {
                  var1 = this.btpnrbkkioyjjycalht;
               }
            }

            this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_23481(var1);
         }
      }
   }

   private void bmazrlrdiqozxtaepey() {
      this.bhchzcpptyvoksmewkr++;
      this.brekuijckhbotgwznao();
      this.bcnchywrfcguykvqkql = this.bzyxxmdhdcaamzvolqn = false;
      this.bxigywwkqvidytqdsqs = this.besuykzyiqywytkddkh = 0;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if ((this.bcnchywrfcguykvqkql || this.bzyxxmdhdcaamzvolqn || this.babnhywfodgoukgefdb || this.bcgrtwgsdhlbuuquwcn) && !this.sameScene()) {
         this.bjehuxksrbxogsmmiji();
         this.bmazrlrdiqozxtaepey();
      } else {
         if (this.babnhywfodgoukgefdb && (!this.bxlmatrogqhhngijwkl.field_1724.method_24828() || ++this.besuykzyiqywytkddkh >= 2)) {
            this.brekuijckhbotgwznao();
         }

         if (this.bcgrtwgsdhlbuuquwcn) {
            if (!this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent") || this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.bwjapxdenljczyvpsqj > 20) {
               this.bjehuxksrbxogsmmiji();
            } else if (!this.brdozurdzhdaiixbnnt) {
               this.bcwvkyjyoiuqvroeqas();
            } else {
               this.begwtsjhpjfbmsqdinn();
               if (!this.bcnchywrfcguykvqkql && !this.bzyxxmdhdcaamzvolqn && !this.babnhywfodgoukgefdb && this.bsmtpduhnxcfocumwen == null) {
                  this.bjehuxksrbxogsmmiji();
               }
            }
         }
      }
   }

   private boolean buildzptucejjuytrjl(class_1799 var1) {
      return var1.method_31574(class_1802.field_49098) && !this.bxlmatrogqhhngijwkl.field_1724.method_7357().method_7904(var1);
   }

   private void bcwvkyjyoiuqvroeqas() {
      if (!this.sameScene()
         || !this.grounded()
         || this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         || !this.bpgdsetsrtqrhxelrkt()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()) {
         this.bjehuxksrbxogsmmiji();
      } else if (bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
         if (this.bsmtpduhnxcfocumwen != null && !this.bytuwlonxondifmypnq()) {
            this.bjehuxksrbxogsmmiji();
         } else {
            class_1268 var1 = class_1268.field_5808;
            if (!this.buildzptucejjuytrjl(this.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
               if (this.buildzptucejjuytrjl(this.bxlmatrogqhhngijwkl.field_1724.method_6079())) {
                  var1 = class_1268.field_5810;
               } else {
                  int var2 = -1;

                  for (int var3 = 0; var3 < 9; var3++) {
                     if (this.buildzptucejjuytrjl(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3))) {
                        var2 = var3;
                        break;
                     }
                  }

                  if (var2 < 0) {
                     this.bjehuxksrbxogsmmiji();
                     return;
                  }

                  int var34 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                  this.bbtdkpcxadrpzjoemav.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var34, var2);
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
                  this.bsmtpduhnxcfocumwen = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
               }
            }

            this.bpbckjnjkmjpfubpxwx = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
            this.bwihoczmcnyrajpkysu = this.bdweqfedteebsuatzjt(true) >= 0;
            if (!this.bwihoczmcnyrajpkysu) {
               this.bjehuxksrbxogsmmiji();
            } else {
               this.bscjxglzhldnogbwkci = true;
               if (!bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this)) {
                  this.bjehuxksrbxogsmmiji();
               } else if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this) {
                  Object var32 = null;
                  Object var35 = null;
                  boolean var4 = false;

                  try (bkaofnzgxkgroplfqym var5 = bkaofnzgxkgroplfqym.bkctflqpmnptkckehdv(this, var1)) {
                     if (!var5.ready()) {
                        return;
                     }

                     this.birnyjemlfmequrcswq = true;

                     try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var6 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("WindChargeJump")) {
                        var32 = this.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, var1);
                        if (var32 == null) {
                           this.bjehuxksrbxogsmmiji();
                           return;
                        }

                        this.brdozurdzhdaiixbnnt = true;
                        var35 = this.bxlmatrogqhhngijwkl.field_1761.method_2919(this.bxlmatrogqhhngijwkl.field_1724, var1);
                        var5.beppmhnazakghhpwses();
                        var4 = var5.bfeijmrwwlyndpafaxn();
                     } finally {
                        this.birnyjemlfmequrcswq = false;
                     }
                  } catch (RuntimeException var30) {
                     this.bjehuxksrbxogsmmiji();
                     return;
                  } finally {
                     if (this.brdozurdzhdaiixbnnt || !this.bcgrtwgsdhlbuuquwcn) {
                        this.bscjxglzhldnogbwkci = this.bwihoczmcnyrajpkysu = false;
                     }
                  }

                  if (this.bsmtpduhnxcfocumwen != null
                     && this.bbtdkpcxadrpzjoemav
                        .btktsyzjpevueiiqpxe(
                           this.bxlmatrogqhhngijwkl.field_1724,
                           this.bxlmatrogqhhngijwkl.field_1687,
                           this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
                        )) {
                     class_1799 var38 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
                     if ((!var38.method_7960() || this.bsmtpduhnxcfocumwen.method_7947() != 1)
                        && (
                           !class_1799.method_31577(this.bsmtpduhnxcfocumwen, var38)
                              || var38.method_7947() < this.bsmtpduhnxcfocumwen.method_7947() - 1
                              || var38.method_7947() > this.bsmtpduhnxcfocumwen.method_7947()
                        )) {
                        this.bbtdkpcxadrpzjoemav.bupjcdexpmkvgzzrtxp();
                        this.bsmtpduhnxcfocumwen = null;
                     } else {
                        this.bsmtpduhnxcfocumwen = var38.method_7972();
                     }
                  }

                  if (var4) {
                     this.bkctflqpmnptkckehdv((brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv)var32, (class_1269)var35);
                  }

                  if (!this.bcnchywrfcguykvqkql) {
                     this.bjehuxksrbxogsmmiji();
                  }
               }
            }
         }
      }
   }

   private boolean bytuwlonxondifmypnq() {
      return this.sameScene()
         && this.bbtdkpcxadrpzjoemav
            .btktsyzjpevueiiqpxe(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
            )
         && this.bsmtpduhnxcfocumwen != null
         && class_1799.method_7973(this.bsmtpduhnxcfocumwen, this.bxlmatrogqhhngijwkl.field_1724.method_6047());
   }

   private void begwtsjhpjfbmsqdinn() {
      if (this.bsmtpduhnxcfocumwen != null) {
         if (!this.bytuwlonxondifmypnq()) {
            this.bbtdkpcxadrpzjoemav.bupjcdexpmkvgzzrtxp();
            this.bsmtpduhnxcfocumwen = null;
         } else {
            int var1 = this.bbtdkpcxadrpzjoemav
               .btewvctgzwuxdhjclwb(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
               );
            if (var1 >= 0) {
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var1);
            }

            this.bsmtpduhnxcfocumwen = null;
         }
      }
   }

   private void bjehuxksrbxogsmmiji() {
      this.bmazrlrdiqozxtaepey();
      this.bscjxglzhldnogbwkci = this.birnyjemlfmequrcswq = this.bwihoczmcnyrajpkysu = false;
      this.begwtsjhpjfbmsqdinn();
      this.bbtdkpcxadrpzjoemav.bupjcdexpmkvgzzrtxp();
      this.bsmtpduhnxcfocumwen = null;
      this.bcgrtwgsdhlbuuquwcn = this.brdozurdzhdaiixbnnt = false;
      if (this.bzvgwgfrdkogymmfxyq.bzasaihdbjxonxhsoky("Silent") && this.bxinoqzkznlxrsfwpll()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bmazrlrdiqozxtaepey();
      this.bscjxglzhldnogbwkci = this.birnyjemlfmequrcswq = this.bwihoczmcnyrajpkysu = false;
      this.begwtsjhpjfbmsqdinn();
      this.bbtdkpcxadrpzjoemav.bupjcdexpmkvgzzrtxp();
      this.bsmtpduhnxcfocumwen = null;
      this.bcgrtwgsdhlbuuquwcn = this.brdozurdzhdaiixbnnt = false;
      this.bssjkldqswifxzkiafo = null;
      this.btdcujinjzudppvcyrq = this.behdfvxwhbqjouvevsw = this.babxdzrzqwtqczrwkft = null;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.blnkycjhotsdbmeggss() && this.bcgrtwgsdhlbuuquwcn && this.bscjxglzhldnogbwkci && this.sameScene() && this.grounded();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 32;
   }

   @Override
   public btaomodwytqnozbssan bhzfnyqukgwuzvpwkpy() {
      return this;
   }

   @Override
   public boolean bvlryzrvlewenyzzfba() {
      return this.bokmuatvkkcujorshaq() && this.bwihoczmcnyrajpkysu;
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bokmuatvkkcujorshaq();
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bpbckjnjkmjpfubpxwx;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return 90.0F;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return this.bhsjrhnqjzlkchufiwx();
   }

   public static final class bkctflqpmnptkckehdv {
      private final class_746 bcvysidfceqjbxqddcd;
      private final Object bpditodgtwdujqnebuz;
      private final Object bbgdsqxqrgmdftnfvct;
      private final Object bocndghnihztwrscjne;
      private final int beflzklaafdldxhybto;
      private final int bygetaxjkfnrxqiggsj;
      private final String bdmmzpwhkafjyweuekj;
      private final long bcjmeyyybwuhmjyalwv;
      private boolean bbglrtlipbekfoorinl;

      private bkctflqpmnptkckehdv(class_746 var1, Object var2, Object var3, Object var4, int var5, int var6, String var7, long var8) {
         this.bcvysidfceqjbxqddcd = var1;
         this.bpditodgtwdujqnebuz = var2;
         this.bbgdsqxqrgmdftnfvct = var3;
         this.bocndghnihztwrscjne = var4;
         this.beflzklaafdldxhybto = var5;
         this.bygetaxjkfnrxqiggsj = var6;
         this.bdmmzpwhkafjyweuekj = var7;
         this.bcjmeyyybwuhmjyalwv = var8;
      }
   }
}
