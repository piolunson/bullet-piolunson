package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bmwlpdkoghfgobfipdi;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.busbuyzahblgicbusjp;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_268;
import net.minecraft.class_638;

public final class brtrqdjaojhkiehriqq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bdmjklmiihrhhwgpxsm;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bbtqykmlubxrlibdqle;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byputoubhglecsrvkzd;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsokhceyksyxtpzsvub;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcxvyitsgenlfqkwdqz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bunhswigdzqwzvepizy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btofbtgqxhviniqxybz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byrkdrbpizuynwvjjdi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbqchgpufxydazrabps;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bninrblbdcfmyvluzwg;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bcdwgevjmyudnkrowyh;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfrpperolijczuannbe;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkvvvezggukzvckdisl;
   private class_638 bqobudfsnjpbyqxmvee;
   private double bfzmvzoygufkguixvit = Double.NaN;

   private brtrqdjaojhkiehriqq() {
      super(
         "Chams",
         "Gradient silhouette outlines, body fill and soft glow",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bdmjklmiihrhhwgpxsm = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color 1", 0.0F, 0.2784314F, 1.0F));
      this.bbtqykmlubxrlibdqle = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color 2", 0.015686275F, 0.16470589F, 0.47843137F));
      this.byputoubhglecsrvkzd = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", "outline_width_pixels", 0.5, 0.5, 6.0, false, 0.1)
      );
      this.bsokhceyksyxtpzsvub = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Alpha", 1.0, 0.0, 1.0, false, 0.05));
      this.bcxvyitsgenlfqkwdqz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Alpha", 0.6, 0.0, 1.0, false, 0.05));
      this.bunhswigdzqwzvepizy = this.add(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Radius", "glow_radius_pixels", 18.5, 0.0, 32.0, false, 0.5)
      );
      this.btofbtgqxhviniqxybz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Glow Intensity", 1.05, 0.0, 2.0, false, 0.05));
      this.byrkdrbpizuynwvjjdi = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Gradient Scale", 4.0, 0.25, 4.0, false, 0.05));
      this.bbqchgpufxydazrabps = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed", 1.85, 0.0, 3.0, false, 0.05));
      this.bninrblbdcfmyvluzwg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Team Colors", false));
      this.bcdwgevjmyudnkrowyh = this.add(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targets", "Any", "Any", "Players", "Hostile", "Passive")
      );
      this.bfrpperolijczuannbe = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Render Self", false));
      this.bkvvvezggukzvckdisl = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      throw new UnsupportedOperationException("Retired module");
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bwifmgrvlwuvclayism();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bwifmgrvlwuvclayism();
   }

   public static brtrqdjaojhkiehriqq beoxdgfxvqxqbqcxylh() {
      return null;
   }

   public busbuyzahblgicbusjp.benumylyzzmtucdkghr bigjymcbvfatzkisakq() {
      int var1 = busbuyzahblgicbusjp.bfxqezogxjgsojjjzvw(
         this.bdmjklmiihrhhwgpxsm.bpvqghyyqcbnbqxnzhb(), this.bdmjklmiihrhhwgpxsm.bdbvqfgrrnlykvtdejv(), this.bdmjklmiihrhhwgpxsm.bceshbgawqaxmizvrdy(), 36095
      );
      int var2 = busbuyzahblgicbusjp.bfxqezogxjgsojjjzvw(
         this.bbtqykmlubxrlibdqle.bpvqghyyqcbnbqxnzhb(), this.bbtqykmlubxrlibdqle.bdbvqfgrrnlykvtdejv(), this.bbtqykmlubxrlibdqle.bceshbgawqaxmizvrdy(), 273018
      );
      return new busbuyzahblgicbusjp.benumylyzzmtucdkghr(
         var1,
         var2,
         (float)this.byputoubhglecsrvkzd.bhjfvyxsgudcgswdbor(),
         (float)this.bsokhceyksyxtpzsvub.bhjfvyxsgudcgswdbor(),
         (float)this.bcxvyitsgenlfqkwdqz.bhjfvyxsgudcgswdbor(),
         (float)this.bunhswigdzqwzvepizy.bhjfvyxsgudcgswdbor(),
         (float)this.btofbtgqxhviniqxybz.bhjfvyxsgudcgswdbor(),
         (float)this.byrkdrbpizuynwvjjdi.bhjfvyxsgudcgswdbor(),
         (float)this.bbqchgpufxydazrabps.bhjfvyxsgudcgswdbor(),
         this.bninrblbdcfmyvluzwg.bmwcsftxhkayxvxszyk(),
         this.bkvvvezggukzvckdisl.bmwcsftxhkayxvxszyk()
      );
   }

   public boolean bnpljpcmjbfqvzuxwpm(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != null) {
         boolean var2 = var1 == this.bxlmatrogqhhngijwkl.field_1724;
         bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr var3 = this.bcdwgevjmyudnkrowyh.bzasaihdbjxonxhsoky("Players")
            ? bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr.PLAYERS
            : (
               this.bcdwgevjmyudnkrowyh.bzasaihdbjxonxhsoky("Hostile")
                  ? bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr.HOSTILE
                  : (
                     this.bcdwgevjmyudnkrowyh.bzasaihdbjxonxhsoky("Passive")
                        ? bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr.PASSIVE
                        : bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr.ANY
                  )
            );
         return bmwlpdkoghfgobfipdi.bkctflqpmnptkckehdv(
            var3,
            this.bfrpperolijczuannbe.bmwcsftxhkayxvxszyk(),
            new bmwlpdkoghfgobfipdi.bkctflqpmnptkckehdv(
               var1 instanceof class_1309,
               var1 instanceof class_1657,
               var1 instanceof class_1569,
               var2,
               var1 == this.bxlmatrogqhhngijwkl.method_1560(),
               this.bxlmatrogqhhngijwkl.field_1690 == null || this.bxlmatrogqhhngijwkl.field_1690.method_31044().method_31034(),
               var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687,
               var1.method_5805(),
               var1.method_31481(),
               var1.method_7325(),
               var1.method_5767(),
               !var2 && btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
            )
         );
      } else {
         return false;
      }
   }

   public busbuyzahblgicbusjp.bkctflqpmnptkckehdv benumylyzzmtucdkghr(class_1297 var1, float var2) {
      if (!this.bnpljpcmjbfqvzuxwpm(var1)) {
         return null;
      } else {
         busbuyzahblgicbusjp.benumylyzzmtucdkghr var3 = this.bigjymcbvfatzkisakq();
         return busbuyzahblgicbusjp.bkctflqpmnptkckehdv(var3, this.brdmrfeixepxqautxdi(var2), this.bbmcqzmcnkdjquxjuuo(var1));
      }
   }

   private Integer bbmcqzmcnkdjquxjuuo(class_1297 var1) {
      if (!this.bninrblbdcfmyvluzwg.bmwcsftxhkayxvxszyk()) {
         return null;
      } else {
         class_268 var2 = var1.method_5781();
         if (var2 != null && var2.method_1202() != null && var2.method_1202().method_532() != null) {
            int var3 = var1.method_22861();
            return var3 >= 0 && var3 <= 16777215 ? var3 : null;
         } else {
            return null;
         }
      }
   }

   private double brdmrfeixepxqautxdi(float var1) {
      float var2 = Float.isFinite(var1) ? Math.max(0.0F, Math.min(1.0F, var1)) : 0.0F;
      double var3 = ((double)this.bxlmatrogqhhngijwkl.field_1687.method_75260() + var2) / 20.0;
      if (this.bqobudfsnjpbyqxmvee != this.bxlmatrogqhhngijwkl.field_1687) {
         this.bqobudfsnjpbyqxmvee = this.bxlmatrogqhhngijwkl.field_1687;
         this.bfzmvzoygufkguixvit = var3;
      } else if (!this.bxlmatrogqhhngijwkl.method_1493() || !Double.isFinite(this.bfzmvzoygufkguixvit)) {
         this.bfzmvzoygufkguixvit = var3;
      }

      return this.bfzmvzoygufkguixvit;
   }

   private void bwifmgrvlwuvclayism() {
      this.bqobudfsnjpbyqxmvee = null;
      this.bfzmvzoygufkguixvit = Double.NaN;
   }

   public boolean bsumddixxysifxhusmn() {
      return false;
   }

   public boolean ballyhnrumwajbdtwnr() {
      return false;
   }

   public boolean bvaiteusbtsmtcvhana() {
      return false;
   }

   public boolean burberrllcvtesdnzaf() {
      return false;
   }

   public int bfagnvyzusedcvvwpho(class_1297 var1) {
      return 0;
   }
}
