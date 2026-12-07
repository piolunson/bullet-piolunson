package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.Set;
import net.minecraft.class_1309;
import net.minecraft.class_1753;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3481;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.slf4j.LoggerFactory;

public final class bqvfnbleutdmpguxhqn extends com.bulletclient.client.util.cart.benumylyzzmtucdkghr implements bwyxqucrouvbvtureoc {
   private static final Set<String> bouleepqclkwuvrubig = Set.of(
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
   private static bqvfnbleutdmpguxhqn bkxuwhhzqafbbdtxsec;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsdxyariogyzyqjflvk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Rail", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnfpdsexmajwddpgmkv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Cart", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwpafkljuwyhygpojzm = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Place Cover", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw budasbeqxckzzvorotz = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Return Item", "Bow", "Bow", "Slot")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgemblwshnypeptdttb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Return Slot", 1.0, 1.0, 9.0, true),
      () -> this.budasbeqxckzzvorotz.bzasaihdbjxonxhsoky("Slot")
   );
   private final com.bulletclient.client.util.cart.btewvctgzwuxdhjclwb bfxbelhrweqodgiqxdn = new com.bulletclient.client.util.cart.btewvctgzwuxdhjclwb(
      this, var1 -> this.add(var1)
   );
   private final com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw bhoieyajvuojncgnudy = new com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw(
      new bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv()
   );
   private final com.bulletclient.client.util.cart.bssjifcbliuubueddkh bevgxaccbnkrjdacekc = new com.bulletclient.client.util.cart.bssjifcbliuubueddkh(
      "AutoCart", this::boutjetoseqbzlyuikw, this::bdfnjbzvbabjyfsolbg
   );
   private class_746 bzovqxpfdeampmnceco;
   private class_638 bhycbvmsjclzqlyrmmk;
   private Object bssjifcbliuubueddkh;
   private com.bulletclient.client.util.cart.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv byrwhmzbjomexggsddl;
   private int bhyjbvmdbusyktsroac = -1;
   private int bccaxcjiisxpwvakpdx = Integer.MIN_VALUE;
   private int brezkovgatbmtfoeabb = Integer.MIN_VALUE;
   private boolean bqdyjafioxmoymenwwz;
   private String bhoqwapqimbfmsydqhi = "Waiting for a Flame-bow release";

   public bqvfnbleutdmpguxhqn() {
      super("AutoCart", "Place a rail and TNT cart after releasing a Flame bow");
      bkxuwhhzqafbbdtxsec = this;
      bdouxrpiozhfqfxdiem.benumylyzzmtucdkghr(this);
   }

   public static bqvfnbleutdmpguxhqn bvtgwzojxqffyjfyqjj() {
      return bkxuwhhzqafbbdtxsec;
   }

   public static boolean bubxsitratdojyuppqh() {
      return false;
   }

   public boolean bsgjhcgcrotdlheiueq() {
      return this.bhoieyajvuojncgnudy.active() || this.bhoieyajvuojncgnudy.btttpkbdnryhprgnjan() >= 0;
   }

   public boolean bunokvyogiufdmobzwy() {
      return this.bsgjhcgcrotdlheiueq() && this.sameContext();
   }

   public boolean bxncoqjatpdqxpxgouc(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      return var1 != null
         && var1 != this
         && (var1 instanceof com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr || bouleepqclkwuvrubig.contains(var1.bdfnjbzvbabjyfsolbg()));
   }

   public void bpcbkftkfbsefexicuo() {
      this.bvzncaqippgtpxglfhg("Totem priority");
   }

   public void bnxogeinsoxepwjjoqw() {
      this.bvzncaqippgtpxglfhg("Manual action");
   }

   public void blcwdvpxlckicsblkrx() {
      this.bvzncaqippgtpxglfhg("Server selection changed");
   }

   @Override
   protected void bwozmanekcobhsxrjcd() {
      if (!this.bsgjhcgcrotdlheiueq() && !briqjsvflebwnawlima.bwpafkljuwyhygpojzm()) {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6030();
         if (var1.method_31574(class_1802.field_8102)
            && byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var1, class_1893.field_9126, this.bxlmatrogqhhngijwkl.field_1687) > 0
            && !this.bxlmatrogqhhngijwkl.field_1724.method_18808(var1).method_7960()
            && !(class_1753.method_7722(this.bxlmatrogqhhngijwkl.field_1724.method_6048()) < 0.1F)) {
            String var2 = briqjsvflebwnawlima.bhoieyajvuojncgnudy();
            if (!this.bxlmatrogqhhngijwkl.field_1761.method_2923() && (var2 == null || var2.equals("item use"))) {
               this.bxlmatrogqhhngijwkl.field_1761.method_2897(this.bxlmatrogqhhngijwkl.field_1724);
               if (!this.bsgjhcgcrotdlheiueq()) {
                  this.bdbogxrrtsmjzecmpcg(this.bhoqwapqimbfmsydqhi);
               }
            } else {
               this.bdbogxrrtsmjzecmpcg("Finish the current action first");
            }
         } else {
            this.bhoqwapqimbfmsydqhi = "Release a drawn Flame bow toward nearby ground";
            this.bdbogxrrtsmjzecmpcg(this.bhoqwapqimbfmsydqhi);
         }
      }
   }

   public void bkctflqpmnptkckehdv(class_1799 var1, class_1937 var2, class_1309 var3, int var4) {
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.method_18854()
         && var3 == this.bxlmatrogqhhngijwkl.field_1724
         && var2 == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && !this.bsgjhcgcrotdlheiueq()
         && !briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
         && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && var1.method_31574(class_1802.field_8102)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_18808(var1).method_7960()
         && byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var1, class_1893.field_9126, this.bxlmatrogqhhngijwkl.field_1687) > 0) {
         float var5 = class_1753.method_7722(var1.method_7935(var3) - var4);
         if (!(var5 < 0.1F)) {
            String var6 = briqjsvflebwnawlima.bhoieyajvuojncgnudy();
            if (var6 != null && !var6.equals("item use")) {
               this.bhoqwapqimbfmsydqhi = "Waiting for " + var6;
            } else {
               float var7 = this.bxlmatrogqhhngijwkl.field_1724.method_36454();
               float var8 = this.bxlmatrogqhhngijwkl.field_1724.method_36455();
               com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var9 = com.bulletclient.client.util.cart.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var5, var7, var8
               );
               if (var9 != null && this.bhoieyajvuojncgnudy.bhchzcpptyvoksmewkr(var9)) {
                  int var10 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                  if (!class_1799.method_7973(var1, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var10))) {
                     var10 = -1;

                     for (int var11 = 0; var11 < 9; var11++) {
                        if (class_1799.method_7973(var1, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var11))) {
                           var10 = var11;
                           break;
                        }
                     }
                  }

                  this.bzovqxpfdeampmnceco = this.bxlmatrogqhhngijwkl.field_1724;
                  this.bhycbvmsjclzqlyrmmk = this.bxlmatrogqhhngijwkl.field_1687;
                  this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
                  this.bhyjbvmdbusyktsroac = this.bzovqxpfdeampmnceco.method_31548().method_67532();
                  if (!this.bhoieyajvuojncgnudy.bkctflqpmnptkckehdv(var9, var10)) {
                     this.bkuzetgloyqnyldiljs();
                  } else {
                     this.bhoqwapqimbfmsydqhi = "Preparing cart";
                  }
               } else {
                  this.bhoqwapqimbfmsydqhi = "No usable rail position in the arrow path";
               }
            }
         }
      }
   }

   private boolean sameContext() {
      return this.bzovqxpfdeampmnceco != null
         && this.bzovqxpfdeampmnceco == this.bxlmatrogqhhngijwkl.field_1724
         && this.bhycbvmsjclzqlyrmmk == this.bxlmatrogqhhngijwkl.field_1687
         && this.bssjifcbliuubueddkh == this.bxlmatrogqhhngijwkl.method_1562()
         && this.bxlmatrogqhhngijwkl.field_1761 != null;
   }

   public void bncgnuaxbnazyyfttez() {
      int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (this.bccaxcjiisxpwvakpdx != var1) {
         this.bccaxcjiisxpwvakpdx = var1;
         if (!this.bsgjhcgcrotdlheiueq()
            || this.sameContext()
               && this.blnkycjhotsdbmeggss()
               && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
            if (this.bsgjhcgcrotdlheiueq() && briqjsvflebwnawlima.bgemblwshnypeptdttb()) {
               this.bvzncaqippgtpxglfhg("Totem priority");
            } else if (this.bsgjhcgcrotdlheiueq() && this.bzovqxpfdeampmnceco.method_31548().method_67532() != this.bhyjbvmdbusyktsroac) {
               this.bvzncaqippgtpxglfhg("Selection changed");
            } else {
               if (this.sameContext()) {
                  this.bhoieyajvuojncgnudy.btktsyzjpevueiiqpxe();
               }

               this.byhvlcqodmxdyseynel();
               this.bfxbelhrweqodgiqxdn.tick();
               if (!this.bsgjhcgcrotdlheiueq() && this.sameContext()) {
                  this.bfxbelhrweqodgiqxdn.bupjcdexpmkvgzzrtxp();
                  this.bkuzetgloyqnyldiljs();
               }
            }
         } else {
            this.bvzncaqippgtpxglfhg("Context ended");
         }
      }
   }

   public void bugimznfmffoxmhhdcy() {
      this.bncgnuaxbnazyyfttez();
      this.byhvlcqodmxdyseynel();
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      return this.bunokvyogiufdmobzwy();
   }

   public void bhdgvqetsdzqplrfmnx() {
      int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      if (this.brezkovgatbmtfoeabb != var1 && this.sameContext() && this.blnkycjhotsdbmeggss()) {
         this.brezkovgatbmtfoeabb = var1;
         this.bqdyjafioxmoymenwwz = true;

         try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var2 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(this.bbmhjtpwzmcvrguvfwy())) {
            this.byhvlcqodmxdyseynel();
            this.bhoieyajvuojncgnudy.bluuiquyrxnbqhimaxv();
            this.bhoqwapqimbfmsydqhi = this.bhoieyajvuojncgnudy.active()
               ? this.bhoieyajvuojncgnudy.bhvdmfnoujbsnergooc().name().replace('_', ' ')
               : "Waiting for a Flame-bow release";
         } catch (RuntimeException var12) {
            LoggerFactory.getLogger("BulletCart").warn("Cart Assist native action stopped", var12);
            this.bvzncaqippgtpxglfhg("Native action stopped");
         } finally {
            this.bqdyjafioxmoymenwwz = false;
            if (this.bhoieyajvuojncgnudy.bhvdmfnoujbsnergooc() != com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PROTECT) {
               this.bfxbelhrweqodgiqxdn.bvikeqqfbhhcdpzhkss();
            }
         }
      }
   }

   private boolean boutjetoseqbzlyuikw() {
      return this.bqdyjafioxmoymenwwz
         && this.sameContext()
         && this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
         && !this.bzovqxpfdeampmnceco.method_6115()
         && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
         && !briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()
         && bdouxrpiozhfqfxdiem.bfxqezogxjgsojjjzvw(this);
   }

   private void byhvlcqodmxdyseynel() {
      if (this.sameContext() && this.bhoieyajvuojncgnudy.active()) {
         class_243 var1 = this.bhoieyajvuojncgnudy.aim();
         if (var1 == null) {
            this.bfxbelhrweqodgiqxdn.bupjcdexpmkvgzzrtxp();
         } else {
            this.bfxbelhrweqodgiqxdn
               .benumylyzzmtucdkghr(
                  var1,
                  this.bhoieyajvuojncgnudy.bhvdmfnoujbsnergooc() == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PROTECT
                     && this.bwpafkljuwyhygpojzm.bmwcsftxhkayxvxszyk()
                     && this.byrwhmzbjomexggsddl != null
               );
         }
      } else {
         this.bfxbelhrweqodgiqxdn.bupjcdexpmkvgzzrtxp();
      }
   }

   private boolean bdfnjbzvbabjyfsolbg(int var1) {
      if (!this.sameContext()
         || var1 < 0
         || var1 > 8
         || this.bzovqxpfdeampmnceco.method_31548().method_67532() != this.bhyjbvmdbusyktsroac
         || briqjsvflebwnawlima.bgemblwshnypeptdttb()) {
         return false;
      } else if (var1 == this.bhyjbvmdbusyktsroac) {
         return true;
      } else {
         class_634 var2 = this.bxlmatrogqhhngijwkl.method_1562();
         if (var2 != null && bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(this.bzovqxpfdeampmnceco, this.bhycbvmsjclzqlyrmmk, var2.method_48296())) {
            byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(this.bzovqxpfdeampmnceco, this.bhycbvmsjclzqlyrmmk, var1, this.bbmhjtpwzmcvrguvfwy());
            this.bzovqxpfdeampmnceco.method_31548().method_61496(var1);
            this.bhyjbvmdbusyktsroac = var1;
            return true;
         } else {
            return false;
         }
      }
   }

   private void bkuzetgloyqnyldiljs() {
      this.bzovqxpfdeampmnceco = null;
      this.bhycbvmsjclzqlyrmmk = null;
      this.bssjifcbliuubueddkh = null;
      this.bhyjbvmdbusyktsroac = -1;
      this.byrwhmzbjomexggsddl = null;
   }

   private void bvzncaqippgtpxglfhg(String var1) {
      try {
         this.bhoieyajvuojncgnudy.bobwzwehhhdsnmvhjhg();
      } finally {
         this.bfxbelhrweqodgiqxdn.bobwzwehhhdsnmvhjhg();
         this.bkuzetgloyqnyldiljs();
         this.bhoqwapqimbfmsydqhi = var1;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bncgnuaxbnazyyfttez();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bvzncaqippgtpxglfhg("Disabled");
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bhoqwapqimbfmsydqhi;
   }

   @Override
   public boolean bokmuatvkkcujorshaq() {
      return this.bunokvyogiufdmobzwy() && this.bfxbelhrweqodgiqxdn.active();
   }

   @Override
   public int bhsjrhnqjzlkchufiwx() {
      return 33;
   }

   @Override
   public boolean bdgvtigfgiazuracmya() {
      return this.bunokvyogiufdmobzwy() && this.bhoieyajvuojncgnudy.active();
   }

   private static com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm bkctflqpmnptkckehdv(
      com.bulletclient.client.util.cart.bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var0
   ) {
      return switch (var0) {
         case ACCEPTED -> com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.ACCEPTED;
         case WITHHELD -> com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.WITHHELD;
         case MISSING_ITEM -> com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.UNAVAILABLE;
      };
   }

   private final class bkctflqpmnptkckehdv implements com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr {
      @Override
      public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv bkvseunbazagkyitxet() {
         return new com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(
            bqvfnbleutdmpguxhqn.this.bsdxyariogyzyqjflvk.bmwcsftxhkayxvxszyk(),
            bqvfnbleutdmpguxhqn.this.bnfpdsexmajwddpgmkv.bmwcsftxhkayxvxszyk(),
            bqvfnbleutdmpguxhqn.this.bwpafkljuwyhygpojzm.bmwcsftxhkayxvxszyk()
         );
      }

      @Override
      public boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         return bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687 != null
            && bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.rail()).method_26164(class_3481.field_15463);
      }

      @Override
      public boolean busugkvussucgmynkpp() {
         return bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724 != null
            && com.bulletclient.client.util.cart.bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var0 -> var0.method_31574(class_1802.field_8129)
            );
      }

      @Override
      public boolean bqghrenjwlsjecvluoa() {
         return bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724 != null
            && com.bulletclient.client.util.cart.bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var0 -> var0.method_31574(class_1802.field_8069)
            );
      }

      @Override
      public float bainwxwcedlnuphqfxy() {
         return bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687 == null
            ? 20.0F
            : bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687.method_54719().method_54748();
      }

      @Override
      public boolean bofrwejyqwmbvjwzmja() {
         return !bqvfnbleutdmpguxhqn.this.boutjetoseqbzlyuikw();
      }

      @Override
      public boolean btewvctgzwuxdhjclwb(class_243 var1) {
         return bqvfnbleutdmpguxhqn.this.bfxbelhrweqodgiqxdn.bxqegnymqbwnrqvpjqo(var1);
      }

      @Override
      public class_243 benumylyzzmtucdkghr(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         class_3965 var2 = com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
            bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687, bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var1.rail()
         );
         return var2 == null ? null : var2.method_17784();
      }

      @Override
      public void bfxqezogxjgsojjjzvw(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         if (!bqvfnbleutdmpguxhqn.this.bwpafkljuwyhygpojzm.bmwcsftxhkayxvxszyk()) {
            bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl = null;
         } else {
            class_243 var2 = this.bvvjsfohvxmiundfxqx(var1);
            bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl = com.bulletclient.client.util.cart.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687,
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724,
               var2,
               Set.of(var1.rail()),
               true,
               (var2x, var3) -> com.bulletclient.client.util.cart.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
                  bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687, var1.path(), var2x, var3
               ),
               (var2x, var3) -> com.bulletclient.client.util.cart.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
                  bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724.method_73189(), var2, class_243.method_24953(var2x)
               )
            );
         }
      }

      private class_243 bvvjsfohvxmiundfxqx(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         return com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bqvfnbleutdmpguxhqn(
            var1.rail(), bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var1.rail())
         );
      }

      @Override
      public class_243 bsxubcxqdnuuobulofm(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         return bqvfnbleutdmpguxhqn.this.bwpafkljuwyhygpojzm.bmwcsftxhkayxvxszyk() && bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl != null
            ? bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl.hit().method_17784()
            : null;
      }

      @Override
      public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm bgwhwihbukxgcmfkmlw(
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1
      ) {
         return bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
            bqvfnbleutdmpguxhqn.this.bevgxaccbnkrjdacekc
               .bkctflqpmnptkckehdv(
                  var0 -> var0.method_31574(class_1802.field_8129),
                  com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
                     bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687, bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var1.rail()
                  )
               )
               .submission()
         );
      }

      @Override
      public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm brtrqdjaojhkiehriqq(
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1
      ) {
         return bqvfnbleutdmpguxhqn.this.bwpafkljuwyhygpojzm.bmwcsftxhkayxvxszyk()
               && bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl != null
               && com.bulletclient.client.util.cart.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(
                  bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724.method_73189(),
                  this.bvvjsfohvxmiundfxqx(var1),
                  class_243.method_24953(bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl.cell())
               )
            ? bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
               bqvfnbleutdmpguxhqn.this.bevgxaccbnkrjdacekc
                  .bkctflqpmnptkckehdv(
                     var1x -> var1x.method_31574(bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl.item()), bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl.hit()
                  )
                  .submission()
            )
            : com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.UNAVAILABLE;
      }

      @Override
      public boolean bqvfnbleutdmpguxhqn(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         return com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687, bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var1.rail()
            )
            != null;
      }

      @Override
      public boolean bvgzgwrclrwtmyyzdmz(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
         return this.bkctflqpmnptkckehdv(var1)
            && !com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1687, bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var1.rail()
            )
            && com.bulletclient.client.util.cart.bhxqotgssmnhsolyerz.bvvjsfohvxmiundfxqx(
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724, var1.cartHit().method_17784()
            );
      }

      @Override
      public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm bssjifcbliuubueddkh(
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1
      ) {
         return bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
            bqvfnbleutdmpguxhqn.this.bevgxaccbnkrjdacekc.bkctflqpmnptkckehdv(var0 -> var0.method_31574(class_1802.field_8069), var1.cartHit()).submission()
         );
      }

      @Override
      public int selectedSlot() {
         return bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724 == null
            ? -1
            : bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      }

      @Override
      public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw bdtifylaajxtdxasmjx() {
         return new com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(
            bqvfnbleutdmpguxhqn.this.budasbeqxckzzvorotz.bzasaihdbjxonxhsoky("Slot"), bqvfnbleutdmpguxhqn.this.bgemblwshnypeptdttb.bgchnprwtirmjdwzuhn()
         );
      }

      @Override
      public boolean btzuxfyrwyxpksgampv() {
         return bqvfnbleutdmpguxhqn.this.sameContext()
               && bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1755 == null
               && !bqvfnbleutdmpguxhqn.this.bzovqxpfdeampmnceco.method_6115()
               && !briqjsvflebwnawlima.bgemblwshnypeptdttb()
               && bqvfnbleutdmpguxhqn.this.bzovqxpfdeampmnceco.method_31548().method_67532() == bqvfnbleutdmpguxhqn.this.bhyjbvmdbusyktsroac
               && bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.method_1562() != null
               && !bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434()
               && !bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
            ? bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
               bqvfnbleutdmpguxhqn.this.bzovqxpfdeampmnceco,
               bqvfnbleutdmpguxhqn.this.bhycbvmsjclzqlyrmmk,
               bqvfnbleutdmpguxhqn.this.bxlmatrogqhhngijwkl.method_1562().method_48296()
            )
            : false;
      }

      @Override
      public void beheuaxlkpyhciqcmqx(int var1) {
         bqvfnbleutdmpguxhqn.this.bdfnjbzvbabjyfsolbg(var1);
      }

      @Override
      public void bmeeinhdenlmfdppqus() {
         bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl = null;
      }

      @Override
      public void bzntfopokkcwqcswbtz() {
         bqvfnbleutdmpguxhqn.this.byrwhmzbjomexggsddl = null;
      }
   }
}
