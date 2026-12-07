package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.lang.ref.WeakReference;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;

public class brdmrfeixepxqautxdi extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brdmrfeixepxqautxdi bgrgeqmgrbgpmuewmog;
   private static brdmrfeixepxqautxdi bjthayiohnzcrccuews;
   private static WeakReference<class_746> bmawvqpwdozbvrnreai = new WeakReference(null);
   private static int bzwkmsbctmswmygrkat = Integer.MIN_VALUE;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwghwelqtsccihxuthz = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Offhand First", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbgjebozcuzgkmsecbg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Restore", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bupygvyzoqrnereiahd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Restore Delay", 1.0, 1.0, 5.0, true), this.bbgjebozcuzgkmsecbg::bmwcsftxhkayxvxszyk
   );
   private brdmrfeixepxqautxdi.bkctflqpmnptkckehdv bwlkxycgpojgweyueds = brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.IDLE;
   private int bevvifzksdojbjnjvcy = -1;
   private int bobkvzzyhqobtygjdzm = -1;
   private int bigksugghqvyflzsbai = -1;
   private int byebjhxwxuuhhohvhji;
   private class_746 bpuqyrfgnuklvlfbyeh;
   private class_638 bxanwbcouimjidkeoit;
   private class_634 bstwjckmfdbcnraegbs;
   private class_636 bucvhtfzklkhjcenoby;
   private long beiyjcgmxtijnqqvift;
   private String bnfiksxhvqhbkefhdec = "Ready";

   public brdmrfeixepxqautxdi() {
      super(
         "KeyPearl",
         "Throws an ender pearl with the key",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      this.buwpkpwkomhfqyhgzns();
      bgrgeqmgrbgpmuewmog = this;
      this.bxlrbwggitbjmynjyzm(-1);
   }

   protected brdmrfeixepxqautxdi(String var1, String var2, com.bulletclient.client.module.bkctflqpmnptkckehdv var3) {
      super(var1, var2, var3, com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT);
      this.buwpkpwkomhfqyhgzns();
      this.bxlrbwggitbjmynjyzm(-1);
   }

   public static brdmrfeixepxqautxdi blcnrnbnrcazchcrytv() {
      return bgrgeqmgrbgpmuewmog;
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return "KeyPearlOneShot";
   }

   @Override
   protected boolean bpsbszsfilaibrjmqxe() {
      return false;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return "Native uses: " + this.beiyjcgmxtijnqqvift + " | " + this.bnfiksxhvqhbkefhdec;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bpuqyrfgnuklvlfbyeh = this.bxlmatrogqhhngijwkl.field_1724;
      this.bxanwbcouimjidkeoit = this.bxlmatrogqhhngijwkl.field_1687;
      this.bstwjckmfdbcnraegbs = this.bxlmatrogqhhngijwkl.method_1562();
      this.bucvhtfzklkhjcenoby = this.bxlmatrogqhhngijwkl.field_1761;
      this.bevvifzksdojbjnjvcy = -1;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bigksugghqvyflzsbai = this.bpuqyrfgnuklvlfbyeh == null ? -1 : this.bpuqyrfgnuklvlfbyeh.method_31548().method_67532();
      this.bwlkxycgpojgweyueds = brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.THROW;
      this.bnfiksxhvqhbkefhdec = "Ready";
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bxwjswrbhnfbwqgpoxt();
      if (bjthayiohnzcrccuews == this) {
         bjthayiohnzcrccuews = null;
      }

      this.bwlkxycgpojgweyueds = brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.IDLE;
      this.bevvifzksdojbjnjvcy = -1;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bigksugghqvyflzsbai = -1;
      this.bpuqyrfgnuklvlfbyeh = null;
      this.bxanwbcouimjidkeoit = null;
      this.bstwjckmfdbcnraegbs = null;
      this.bucvhtfzklkhjcenoby = null;
   }

   @Override
   public void bdtapkohozqndhtcbog() {
      this.setEnabled(false);
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bwlkxycgpojgweyueds != brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.IDLE) {
         if (!this.sameContext()) {
            this.bimobfjadcpavqmkrgb("Context changed");
         } else {
            String var1 = this.bqyiorbjvhwpgkckwia();
            if (var1 != null) {
               this.bvndcteukjafoabmecx(var1);
            } else {
               if (this.bwlkxycgpojgweyueds == brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.THROW) {
                  this.brijjijposylgrxkiut();
               } else {
                  this.bhqbiejbhbqgjufwdqs();
               }
            }
         }
      }
   }

   private void brijjijposylgrxkiut() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      if (var1 != this.bigksugghqvyflzsbai) {
         this.bvndcteukjafoabmecx("Selected slot changed");
      } else if (bmawvqpwdozbvrnreai.get() == this.bxlmatrogqhhngijwkl.field_1724 && bzwkmsbctmswmygrkat == this.bxlmatrogqhhngijwkl.field_1724.field_6012) {
         this.bvndcteukjafoabmecx("Pearl already requested this tick");
      } else {
         int var2 = this.bsqhaoiqnwghtvpvoce();
         boolean var3 = this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8634)
            && (this.bwghwelqtsccihxuthz.bmwcsftxhkayxvxszyk() || var2 < 0);
         if (!var3 && var2 < 0) {
            this.bvndcteukjafoabmecx("No pearl in the hotbar or offhand");
         } else {
            class_1268 var4 = var3 ? class_1268.field_5810 : class_1268.field_5808;
            class_1799 var5 = var3 ? this.bxlmatrogqhhngijwkl.field_1724.method_6079() : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2);
            if (this.bxlmatrogqhhngijwkl.field_1724.method_7357().method_7904(var5)) {
               this.bvndcteukjafoabmecx("Pearl cooldown is active");
            } else if (!this.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
               this.bvndcteukjafoabmecx("No reachable player");
            } else {
               if (!var3 && var2 != var1) {
                  this.bevvifzksdojbjnjvcy = var1;
                  this.bobkvzzyhqobtygjdzm = var2;
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
               }

               this.byebjhxwxuuhhohvhji = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
               bmawvqpwdozbvrnreai = new WeakReference(this.bxlmatrogqhhngijwkl.field_1724);
               bzwkmsbctmswmygrkat = this.byebjhxwxuuhhohvhji;
               this.bwlkxycgpojgweyueds = this.bevvifzksdojbjnjvcy >= 0 && this.bbgjebozcuzgkmsecbg.bmwcsftxhkayxvxszyk()
                  ? brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.RESTORE
                  : brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.IDLE;
               if (this.bwlkxycgpojgweyueds == brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.RESTORE) {
                  bjthayiohnzcrccuews = this;
               }

               class_746 var6 = this.bxlmatrogqhhngijwkl.field_1724;

               class_1269 var7;
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var8 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(this.bbmhjtpwzmcvrguvfwy())) {
                  var7 = this.bxlmatrogqhhngijwkl.field_1761.method_2919(var6, var4);
               } catch (RuntimeException var13) {
                  this.btaomodwytqnozbssan(var6);
                  this.bnfiksxhvqhbkefhdec = "Native pearl use failed";
                  if (this.bwlkxycgpojgweyueds != brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.RESTORE) {
                     this.bimobfjadcpavqmkrgb(this.bnfiksxhvqhbkefhdec);
                  }

                  throw var13;
               }

               if (!this.sameContext()) {
                  this.bimobfjadcpavqmkrgb("Context changed");
               } else {
                  if (var7 instanceof class_9860 var14) {
                     this.beiyjcgmxtijnqqvift++;
                     this.bnfiksxhvqhbkefhdec = "Native use accepted";
                     if (var14.comp_2909() == class_9861.field_52427) {
                        this.bxlmatrogqhhngijwkl.field_1724.method_6104(var4);
                     }
                  } else {
                     this.btaomodwytqnozbssan(var6);
                     this.bnfiksxhvqhbkefhdec = "Native pearl use was not accepted";
                  }

                  if (this.bevvifzksdojbjnjvcy >= 0 && this.bbgjebozcuzgkmsecbg.bmwcsftxhkayxvxszyk()) {
                     this.bwlkxycgpojgweyueds = brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.RESTORE;
                  } else {
                     this.bimobfjadcpavqmkrgb(this.bnfiksxhvqhbkefhdec);
                  }
               }
            }
         }
      }
   }

   protected boolean bkctflqpmnptkckehdv(class_746 var1, class_638 var2) {
      return true;
   }

   protected void btaomodwytqnozbssan(class_746 var1) {
   }

   private void bhqbiejbhbqgjufwdqs() {
      if (!this.bbgjebozcuzgkmsecbg.bmwcsftxhkayxvxszyk()) {
         this.bimobfjadcpavqmkrgb(this.bnfiksxhvqhbkefhdec);
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() != this.bobkvzzyhqobtygjdzm) {
         this.bimobfjadcpavqmkrgb("Selected slot changed");
      } else if ((long)this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.byebjhxwxuuhhohvhji >= (int)this.bupygvyzoqrnereiahd.bhjfvyxsgudcgswdbor()) {
         this.bxwjswrbhnfbwqgpoxt();
         this.bimobfjadcpavqmkrgb(this.bnfiksxhvqhbkefhdec);
      }
   }

   private void bimobfjadcpavqmkrgb(String var1) {
      this.bnfiksxhvqhbkefhdec = var1;
      this.bevvifzksdojbjnjvcy = -1;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bwlkxycgpojgweyueds = brdmrfeixepxqautxdi.bkctflqpmnptkckehdv.IDLE;
      this.setEnabled(false);
   }

   private int bsqhaoiqnwghtvpvoce() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      if (var1 >= 0 && var1 < 9 && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8634)) {
         return var1;
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            if (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2).method_31574(class_1802.field_8634)) {
               return var2;
            }
         }

         return -1;
      }
   }

   private void bvndcteukjafoabmecx(String var1) {
      this.bxwjswrbhnfbwqgpoxt();
      this.bimobfjadcpavqmkrgb(var1);
   }

   private void bxwjswrbhnfbwqgpoxt() {
      if (this.bbgjebozcuzgkmsecbg.bmwcsftxhkayxvxszyk()
         && this.bevvifzksdojbjnjvcy >= 0
         && this.sameContext()
         && this.bqyiorbjvhwpgkckwia() == null
         && (long)this.bxlmatrogqhhngijwkl.field_1724.field_6012 - this.byebjhxwxuuhhohvhji >= (int)this.bupygvyzoqrnereiahd.bhjfvyxsgudcgswdbor()
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == this.bobkvzzyhqobtygjdzm) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(this.bevvifzksdojbjnjvcy);
      }
   }

   private boolean sameContext() {
      return this.bpuqyrfgnuklvlfbyeh != null
         && this.bxanwbcouimjidkeoit != null
         && this.bstwjckmfdbcnraegbs != null
         && this.bucvhtfzklkhjcenoby != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.bpuqyrfgnuklvlfbyeh
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bxanwbcouimjidkeoit
         && this.bxlmatrogqhhngijwkl.method_1562() == this.bstwjckmfdbcnraegbs
         && this.bxlmatrogqhhngijwkl.field_1761 == this.bucvhtfzklkhjcenoby;
   }

   private String bqyiorbjvhwpgkckwia() {
      if (this.bxlmatrogqhhngijwkl.field_1755 != null || !this.bxlmatrogqhhngijwkl.method_1569()) {
         return "Game is not ready for an item use";
      } else if (bjthayiohnzcrccuews != null && bjthayiohnzcrccuews != this && bjthayiohnzcrccuews.sameContext()) {
         return "Another pearl action owns the hotbar";
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
         if (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
            || !bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bstwjckmfdbcnraegbs.method_48296()
            )) {
            return "Waiting for a native action boundary";
         } else if (bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr() || btaomodwytqnozbssan.bzmsllbjpgwqjcipvyo() != null) {
            return "Another action owns the rotation";
         } else {
            return this.btgnrlyyltpskunenjx() ? "Another action owns the hotbar" : null;
         }
      } else {
         return "Player is not ready for an item use";
      }
   }

   private boolean btgnrlyyltpskunenjx() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      bdmvtagzavpyabgrtov var2 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
      bylqppvrivjcegolaag var3 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
      bvdpwmeksstpuskuqac var4 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
      bsnsgoscledcgljnroo var5 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      bqvfnbleutdmpguxhqn var6 = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
      brtrqdjaojhkiehriqq var7 = brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var1 != null && var1.bagwytfhleawkxnkliu()
         || var2 != null && (var2.bfatqxrsgwaxcpapxre() || var2.bagwytfhleawkxnkliu())
         || var3 != null && var3.bfatqxrsgwaxcpapxre()
         || var4 != null && var4.bfatqxrsgwaxcpapxre()
         || var5 != null && var5.blnkycjhotsdbmeggss() && var5.buwzispvqkjblldhina()
         || var6 != null && var6.bsgjhcgcrotdlheiueq()
         || barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx()
         || var7 != null && (var7.bgrqwfubfiviudzpilp() || var7.bwxbdufrcrtxbotjxpi() || var7.bcemvkesfeamijzwbec());
   }

   private static enum bkctflqpmnptkckehdv {
      IDLE,
      THROW,
      RESTORE;
   }
}
