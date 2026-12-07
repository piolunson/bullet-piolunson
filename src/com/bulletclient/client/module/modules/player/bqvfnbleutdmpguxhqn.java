package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.ui.bdratrbhkavtflktchi;
import com.bulletclient.client.ui.buyqnnfipfccvsmjvwp;
import com.bulletclient.client.util.bvzgyzjmcuzfmfsvxpr;
import com.bulletclient.client.util.bytimnvlaavncqdpmdv;
import java.util.Arrays;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

public final class bqvfnbleutdmpguxhqn extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bthqrntuyhusdoacrju = 44;
   private static final long bgxeajcbzpdfghoyklf = 5000000000L;
   private static final long bpjhomrtdrgqhwwsgpa = 30000000000L;
   private static final String[] bjqfvlegohhzntlhxyc = bytimnvlaavncqdpmdv.btruvfewodgiwgnkxeh();
   private static final long beecudewuzujvoyezpd = 55L;
   private static bqvfnbleutdmpguxhqn bhnuulshworujvqweaq;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bgwejpjzqjdlscwlepa;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw behnpjhkurgeybrpivo;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bexwjbcfnhtjhfmuure;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bokiaqhciyxzhuhwpxt;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvusejebuggnabqaseo;
   private class_1703 bllaegrlnungicelois;
   private class_1703 btafbnfmnsmjewwbogh;
   private class_746 bourprkffrprzjomcos;
   private class_437 blfplzmtthvbnnqfxru;
   private class_490 btrrpdfpjjtxgpkvuhm;
   private class_638 bzelbzfyyfqpeyocbcu;
   private bvzgyzjmcuzfmfsvxpr<class_1799> buxzukwyswwtshytqsk;
   private bytimnvlaavncqdpmdv.bfxqezogxjgsojjjzvw bcfktycyrrspzfxodfu;
   private final class_1735[] bwkxahkhvuwpydjlooj = new class_1735[45];
   private int bgptfjdrkeovtongkbm = -1;
   private long brlkukecarbvporglrj;
   private boolean bskychzqqcbanosgzbu;
   private boolean beliynpslevvwkkxzuv;
   private String bionfeexyhaekslvlsj = "Ready: drops selected Trash Items once";

   public bqvfnbleutdmpguxhqn() {
      super(
         "InventorySorter",
         "Drops selected trash from the open player inventory once",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.bgwejpjzqjdlscwlepa = this.add(new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Items to Drop", bjqfvlegohhzntlhxyc) {
         @Override
         public String id() {
            return "trash_items_v2";
         }

         @Override
         public String brsscgfakuaavfclqov() {
            return "Items to Drop";
         }
      });
      this.behnpjhkurgeybrpivo = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Include Hotbar", false));
      this.bexwjbcfnhtjhfmuure = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Preserve Selected", true));
      this.bexwjbcfnhtjhfmuure.benumylyzzmtucdkghr(this.behnpjhkurgeybrpivo::bmwcsftxhkayxvxszyk);
      this.bokiaqhciyxzhuhwpxt = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Protect Special Items", true));
      this.bvusejebuggnabqaseo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 100.0, 50.0, 500.0, true));
      bhnuulshworujvqweaq = this;
   }

   public static boolean bgafwcsukwxkllegmpn() {
      bqvfnbleutdmpguxhqn var0 = bhnuulshworujvqweaq;
      return var0 != null && var0.blnkycjhotsdbmeggss() && !var0.beliynpslevvwkkxzuv && var0.bxlrbwggitbjmynjyzm(System.nanoTime());
   }

   public static void btfmionoxclyfeaudfd() {
      bqvfnbleutdmpguxhqn var0 = bhnuulshworujvqweaq;
      if (var0 != null && var0.blnkycjhotsdbmeggss() && !var0.bskychzqqcbanosgzbu) {
         var0.beliynpslevvwkkxzuv = true;
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bugxbcuoyyqdwvqspud();
      if (!this.bofusxufyvstwiccsdu()) {
         this.bimobfjadcpavqmkrgb(
            this.bgwejpjzqjdlscwlepa.bfiabldqeypceaupexb().isEmpty()
               ? "Select at least one item type in Items to Drop"
               : "A living player in a world is required"
         );
      } else if (this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bxlmatrogqhhngijwkl.field_1724.field_7498) {
         this.bimobfjadcpavqmkrgb("Close the current container before cleaning your inventory");
      } else if (!this.bsxubcxqdnuuobulofm(this.bxlmatrogqhhngijwkl.field_1755)) {
         this.bimobfjadcpavqmkrgb("Open the player inventory or activate InventorySorter from the client GUI");
      } else {
         this.bourprkffrprzjomcos = this.bxlmatrogqhhngijwkl.field_1724;
         this.bzelbzfyyfqpeyocbcu = this.bxlmatrogqhhngijwkl.field_1687;
         this.btafbnfmnsmjewwbogh = this.bxlmatrogqhhngijwkl.field_1724.field_7498;
         this.blfplzmtthvbnnqfxru = this.bxlmatrogqhhngijwkl.field_1755;
         this.brlkukecarbvporglrj = System.nanoTime() + 5000000000L;
         this.bionfeexyhaekslvlsj = "Preparing the inventory; only Items to Drop types will be discarded";
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bugxbcuoyyqdwvqspud();
   }

   @Override
   public void bwuobihozjoggitclih() {
      long var1 = System.nanoTime();
      if (!this.bxlrbwggitbjmynjyzm(var1)) {
         this.bimobfjadcpavqmkrgb(var1 > this.brlkukecarbvporglrj ? "Stopped: session timed out" : "Stopped: player or world changed");
      } else if (this.beliynpslevvwkkxzuv) {
         this.bimobfjadcpavqmkrgb("Stopped: another inventory action occurred");
      } else {
         if (this.bllaegrlnungicelois == null) {
            if (this.bxlmatrogqhhngijwkl.field_1755 != this.blfplzmtthvbnnqfxru) {
               this.bimobfjadcpavqmkrgb("Stopped: screen changed before cleaning started");
               return;
            }

            if (!(this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490)) {
               this.bxlmatrogqhhngijwkl.method_1507(new class_490(this.bxlmatrogqhhngijwkl.field_1724));
               this.blfplzmtthvbnnqfxru = this.bxlmatrogqhhngijwkl.field_1755;
            }

            if (!this.bqxsflxqfxassmhtdkz(var1)) {
               if (this.bxlmatrogqhhngijwkl.field_1755 != null && this.bxlmatrogqhhngijwkl.field_1755.getClass() == class_490.class) {
                  this.bionfeexyhaekslvlsj = "Waiting: put the held stack back in the inventory";
               } else {
                  this.bimobfjadcpavqmkrgb("Stopped: the player inventory is unavailable");
               }

               return;
            }
         }

         if (!this.bojizcggckxtxosxvkl()) {
            this.bimobfjadcpavqmkrgb("Stopped: inventory context changed");
         } else if (this.btryjpgxjriogqmfpkd()) {
            this.bionfeexyhaekslvlsj = "Waiting: release movement keys and stop sprinting";
         } else {
            bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv var3 = this.buxzukwyswwtshytqsk.bbzzhrjaquwmebajxfo();
            if (var3 == null) {
               this.bimobfjadcpavqmkrgb(
                  this.buxzukwyswwtshytqsk.completed() == 0
                     ? this.bcfktycyrrspzfxodfu.bjkmskpllaomkbxbxin(this.bgwejpjzqjdlscwlepa.bfiabldqeypceaupexb().size())
                     : "Finished: " + this.buxzukwyswwtshytqsk.completed() + " drop actions"
               );
            } else if (this.buxzukwyswwtshytqsk.bqvfnbleutdmpguxhqn(var1, this.bxlmatrogqhhngijwkl.field_1724.field_6012)) {
               if (!this.bfxqezogxjgsojjjzvw(var3.menuSlot(), (class_1799)var3.snapshot())) {
                  this.bimobfjadcpavqmkrgb("Stopped: drop was blocked or the slot changed");
               } else {
                  this.buxzukwyswwtshytqsk
                     .bkctflqpmnptkckehdv(
                        var1, this.bxlmatrogqhhngijwkl.field_1724.field_6012, Math.max(55L, this.bvusejebuggnabqaseo.bgchnprwtirmjdwzuhn()) * 1000000L
                     );
                  this.bionfeexyhaekslvlsj = "Cleaning: " + this.buxzukwyswwtshytqsk.completed() + " drop actions";
               }
            }
         }
      }
   }

   private boolean bsxubcxqdnuuobulofm(class_437 var1) {
      return var1 == null
         || var1.getClass() == class_490.class
         || var1 instanceof com.bulletclient.client.ui.bqvfnbleutdmpguxhqn
         || var1 instanceof buyqnnfipfccvsmjvwp
         || var1 instanceof bdratrbhkavtflktchi;
   }

   private boolean bofusxufyvstwiccsdu() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bgwejpjzqjdlscwlepa.bfiabldqeypceaupexb().isEmpty();
   }

   private boolean bxlrbwggitbjmynjyzm(long var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bourprkffrprzjomcos
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bzelbzfyyfqpeyocbcu
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498 == this.btafbnfmnsmjewwbogh
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.btafbnfmnsmjewwbogh
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bgwejpjzqjdlscwlepa.bfiabldqeypceaupexb().isEmpty()
         && var1 <= this.brlkukecarbvporglrj;
   }

   private boolean bqxsflxqfxassmhtdkz(long var1) {
      if (this.bxlmatrogqhhngijwkl.field_1755 != null && this.bxlmatrogqhhngijwkl.field_1755.getClass() == class_490.class) {
         class_1723 var3 = this.bxlmatrogqhhngijwkl.field_1724.field_7498;
         if (this.bxlmatrogqhhngijwkl.field_1724.field_7512 == var3 && var3.field_7761.size() > 44 && var3.method_34255().method_7960()) {
            this.bllaegrlnungicelois = var3;
            this.btrrpdfpjjtxgpkvuhm = (class_490)this.bxlmatrogqhhngijwkl.field_1755;
            this.bgptfjdrkeovtongkbm = var3.field_7763;
            int var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
            class_1799[] var5 = new class_1799[45];
            this.bcfktycyrrspzfxodfu = new bytimnvlaavncqdpmdv.bfxqezogxjgsojjjzvw();

            for (int var6 = 5; var6 <= Math.min(45, var3.field_7761.size() - 1); var6++) {
               class_1735 var7 = (class_1735)var3.field_7761.get(var6);
               bytimnvlaavncqdpmdv.benumylyzzmtucdkghr var8 = this.bvophianfmxfommakaa(var7.method_7677());
               bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv var9;
               if (var6 < 9 || var6 > 44) {
                  var9 = bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.EQUIPPED;
               } else if (var6 >= 36 && !this.behnpjhkurgeybrpivo.bmwcsftxhkayxvxszyk()) {
                  var9 = bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.HOTBAR;
               } else if (var6 == 36 + var4 && this.bexwjbcfnhtjhfmuure.bmwcsftxhkayxvxszyk()) {
                  var9 = bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.SELECTED;
               } else if (this.bkctflqpmnptkckehdv(var6, var7) && var7.method_7674(this.bxlmatrogqhhngijwkl.field_1724)) {
                  var9 = bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.NONE;
               } else {
                  var9 = bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.UNAVAILABLE;
               }

               this.bcfktycyrrspzfxodfu.bkctflqpmnptkckehdv(var8, var9);
               if (var8 == bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.DROP && var9 == bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv.NONE) {
                  this.bwkxahkhvuwpydjlooj[var6] = var7;
                  var5[var6] = var7.method_7677().method_7972();
               }
            }

            this.buxzukwyswwtshytqsk = bvzgyzjmcuzfmfsvxpr.bkctflqpmnptkckehdv(
               this.behnpjhkurgeybrpivo.bmwcsftxhkayxvxszyk(), this.bexwjbcfnhtjhfmuure.bmwcsftxhkayxvxszyk(), var4, var1x -> var5[var1x]
            );
            this.brlkukecarbvporglrj = var1 + 30000000000L;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bojizcggckxtxosxvkl() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bourprkffrprzjomcos
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bzelbzfyyfqpeyocbcu
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && this.bxlmatrogqhhngijwkl.field_1755 == this.btrrpdfpjjtxgpkvuhm
         && this.bxlmatrogqhhngijwkl.field_1755 != null
         && this.bxlmatrogqhhngijwkl.field_1755.getClass() == class_490.class
         && this.bxlmatrogqhhngijwkl.field_1724.field_7498 == this.bllaegrlnungicelois
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bllaegrlnungicelois
         && this.bllaegrlnungicelois.field_7763 == this.bgptfjdrkeovtongkbm
         && this.bllaegrlnungicelois.field_7761.size() > 44
         && this.bllaegrlnungicelois.method_34255().method_7960();
   }

   private boolean bkctflqpmnptkckehdv(int var1, class_1735 var2) {
      return var2.field_7871 == this.bxlmatrogqhhngijwkl.field_1724.method_31548() && var2.method_34266() == bvzgyzjmcuzfmfsvxpr.bdejksrmwayuyclfdun(var1);
   }

   private boolean bfxqezogxjgsojjjzvw(int var1, class_1799 var2) {
      if (this.bojizcggckxtxosxvkl() && !this.beliynpslevvwkkxzuv && !this.btryjpgxjriogqmfpkd() && this.bixdjmcqmjqfaeqceiz(var1)) {
         class_1735 var3 = (class_1735)this.bllaegrlnungicelois.field_7761.get(var1);
         if (var3 == this.bwkxahkhvuwpydjlooj[var1] && this.bkctflqpmnptkckehdv(var1, var3) && var3.method_7674(this.bxlmatrogqhhngijwkl.field_1724)) {
            class_1799 var4 = var3.method_7677();
            if (class_1799.method_7973(var4, var2) && this.bcudvbdttacvnqiwvuu(var4)) {
               this.bskychzqqcbanosgzbu = true;

               try {
                  this.bxlmatrogqhhngijwkl
                     .field_1761
                     .method_2906(this.bgptfjdrkeovtongkbm, var1, 1, class_1713.field_7795, this.bxlmatrogqhhngijwkl.field_1724);
               } finally {
                  this.bskychzqqcbanosgzbu = false;
               }

               return this.bllaegrlnungicelois.method_34255().method_7960()
                  && ((class_1735)this.bllaegrlnungicelois.field_7761.get(var1)).method_7677().method_7960();
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bixdjmcqmjqfaeqceiz(int var1) {
      return bvzgyzjmcuzfmfsvxpr.benumylyzzmtucdkghr(
         var1,
         this.behnpjhkurgeybrpivo.bmwcsftxhkayxvxszyk(),
         this.bexwjbcfnhtjhfmuure.bmwcsftxhkayxvxszyk(),
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
      );
   }

   private boolean bcudvbdttacvnqiwvuu(class_1799 var1) {
      return this.bvophianfmxfommakaa(var1) == bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.DROP;
   }

   private bytimnvlaavncqdpmdv.benumylyzzmtucdkghr bvophianfmxfommakaa(class_1799 var1) {
      if (var1.method_7960()) {
         return bytimnvlaavncqdpmdv.benumylyzzmtucdkghr.EMPTY;
      } else {
         class_2960 var2 = class_7923.field_41178.method_10221(var1.method_7909());
         class_9290 var3 = (class_9290)var1.method_58694(class_9334.field_49632);
         return bytimnvlaavncqdpmdv.bkctflqpmnptkckehdv(
            false,
            var2 != null && this.bgwejpjzqjdlscwlepa.bxchgglfuquhpchhwhf(var2.method_12832()),
            var1.method_7942(),
            var1.method_57826(class_9334.field_49631),
            var3 == null ? 0 : var3.comp_2400().size(),
            this.bokiaqhciyxzhuhwpxt.bmwcsftxhkayxvxszyk()
         );
      }
   }

   private boolean btryjpgxjriogqmfpkd() {
      com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
      if (var1 == null || !var1.blnkycjhotsdbmeggss()) {
         return false;
      } else {
         return var1.bekojfbgwtaepmklxhk(this.bxlmatrogqhhngijwkl.field_1724)
            ? true
            : this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1894)
               || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1881)
               || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1913)
               || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1849)
               || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1903)
               || this.bvgzgwrclrwtmyyzdmz(this.bxlmatrogqhhngijwkl.field_1690.field_1832);
      }
   }

   private boolean bvgzgwrclrwtmyyzdmz(class_304 var1) {
      int var2 = ((KeyMappingAccessor)var1).getKey().method_1444();
      return var2 >= 0 && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2);
   }

   private void bimobfjadcpavqmkrgb(String var1) {
      this.bionfeexyhaekslvlsj = var1;
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("[InventorySorter] " + var1));
      }

      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bionfeexyhaekslvlsj;
   }

   private void bugxbcuoyyqdwvqspud() {
      this.bllaegrlnungicelois = null;
      this.btafbnfmnsmjewwbogh = null;
      this.bourprkffrprzjomcos = null;
      this.blfplzmtthvbnnqfxru = null;
      this.btrrpdfpjjtxgpkvuhm = null;
      this.bzelbzfyyfqpeyocbcu = null;
      this.bgptfjdrkeovtongkbm = -1;
      this.buxzukwyswwtshytqsk = null;
      this.bcfktycyrrspzfxodfu = null;
      Arrays.fill(this.bwkxahkhvuwpydjlooj, null);
      this.brlkukecarbvporglrj = 0L;
      this.bskychzqqcbanosgzbu = false;
      this.beliynpslevvwkkxzuv = false;
   }
}
