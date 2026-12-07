package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import java.util.function.Consumer;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;

public final class btewvctgzwuxdhjclwb {
   private final class_310 bkypgsntfngvwjkqpje = class_310.method_1551();
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx baxdgtagifclkotroqs;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bdkvyhgluralvtxtgjg = new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz(
      "Horizontal Turn", 180.0, 180.0, 0.0, 180.0, false, 0.1
   );
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bbwdrwwucwtqklzmnkv = new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz(
      "Vertical Turn", 180.0, 180.0, 0.0, 180.0, false, 0.1
   );
   private class_243 point;
   private boolean bhujfxclinrnfylafhp;
   private int bzjuateqznocofsxwpv = Integer.MIN_VALUE;

   public btewvctgzwuxdhjclwb(
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, Consumer<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> var2
   ) {
      this.baxdgtagifclkotroqs = var1;
      var2.accept(this.bdkvyhgluralvtxtgjg);
      var2.accept(this.bbwdrwwucwtqklzmnkv);
   }

   public void bwbfwjpdzjbljkjxmxl() {
      com.bulletclient.client.module.setting.bssjifcbliuubueddkh[] var1 = new com.bulletclient.client.module.setting.bssjifcbliuubueddkh[]{
         this.bdkvyhgluralvtxtgjg, this.bbwdrwwucwtqklzmnkv
      };

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var5 : var1) {
         this.baxdgtagifclkotroqs.brunfjlqjtmxsooqzzx().remove(var5);
      }

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var9 : var1) {
         this.baxdgtagifclkotroqs.brunfjlqjtmxsooqzzx().add(var9);
      }
   }

   public boolean active() {
      return this.point != null;
   }

   public void bvophianfmxfommakaa(class_243 var1) {
      this.benumylyzzmtucdkghr(var1, false);
   }

   public void benumylyzzmtucdkghr(class_243 var1, boolean var2) {
      if (bhxqotgssmnhsolyerz.bsnsgoscledcgljnroo(var1) && this.bkypgsntfngvwjkqpje.field_1724 != null) {
         if (!var2) {
            this.bvikeqqfbhhcdpzhkss();
         }

         this.bhujfxclinrnfylafhp = var2;
         this.point = var1;
         this.bluuiquyrxnbqhimaxv();
      } else {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   public void tick() {
      if (this.bkypgsntfngvwjkqpje.field_1724 != null && this.bkypgsntfngvwjkqpje.field_1687 != null && this.baxdgtagifclkotroqs.blnkycjhotsdbmeggss()) {
         if (this.point != null) {
            this.bluuiquyrxnbqhimaxv();
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private void bluuiquyrxnbqhimaxv() {
      if (this.point != null
         && this.bkypgsntfngvwjkqpje.field_1724 != null
         && this.bkypgsntfngvwjkqpje.field_1687 != null
         && this.baxdgtagifclkotroqs.blnkycjhotsdbmeggss()
         && this.bkypgsntfngvwjkqpje.method_1569()
         && !this.bkypgsntfngvwjkqpje.method_1493()
         && this.bkypgsntfngvwjkqpje.field_1755 == null
         && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == this.baxdgtagifclkotroqs
         && this.bzjuateqznocofsxwpv != bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc()) {
         this.bzjuateqznocofsxwpv = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
         if (!this.bhujfxclinrnfylafhp) {
            bfxqezogxjgsojjjzvw.bvvjsfohvxmiundfxqx(this.baxdgtagifclkotroqs, this.bkypgsntfngvwjkqpje.field_1724);
         }

         float var1 = this.bkypgsntfngvwjkqpje.field_1724.method_36454();
         float var2 = this.bkypgsntfngvwjkqpje.field_1724.method_36455();
         class_243 var3 = this.point.method_1020(this.bkypgsntfngvwjkqpje.field_1724.method_33571());
         float var4 = (float)Math.toDegrees(Math.atan2(var3.field_1350, var3.field_1352)) - 90.0F;
         float var5 = (float)(-Math.toDegrees(Math.atan2(var3.field_1351, Math.hypot(var3.field_1352, var3.field_1350))));
         float var6 = class_3532.method_15393(var4 - var1);
         float var7 = var5 - var2;
         double var8 = this.bdkvyhgluralvtxtgjg.bowcxqfcmiqxuqqpbbc(Math.min(1.0F, Math.abs(var6) / 180.0F));
         double var10 = this.bbwdrwwucwtqklzmnkv.bowcxqfcmiqxuqqpbbc(Math.min(1.0F, Math.abs(var7) / 180.0F));
         var1 += (float)class_3532.method_15350(var6, -var8, var8);
         var2 = class_3532.method_15363(var2 + (float)class_3532.method_15350(var7, -var10, var10), -90.0F, 90.0F);
         if (this.bhujfxclinrnfylafhp) {
            bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(this.baxdgtagifclkotroqs, this.bkypgsntfngvwjkqpje.field_1724);
         }

         try {
            this.bkypgsntfngvwjkqpje.field_1724.method_36456(var1);
            this.bkypgsntfngvwjkqpje.field_1724.method_36457(var2);
            this.bkypgsntfngvwjkqpje.field_1724.field_5982 = var1;
            this.bkypgsntfngvwjkqpje.field_1724.field_6004 = var2;
            this.bkypgsntfngvwjkqpje.field_1724.method_5847(var1);
         } finally {
            if (this.bhujfxclinrnfylafhp) {
               bfxqezogxjgsojjjzvw.bfxqezogxjgsojjjzvw(this.baxdgtagifclkotroqs, this.bkypgsntfngvwjkqpje.field_1724);
            }
         }
      }
   }

   public boolean bxqegnymqbwnrqvpjqo(class_243 var1) {
      return this.bkypgsntfngvwjkqpje.field_1724 == null
         ? false
         : bhxqotgssmnhsolyerz.bkctflqpmnptkckehdv(
            this.bkypgsntfngvwjkqpje.field_1724, var1, this.bkypgsntfngvwjkqpje.field_1724.method_36454(), this.bkypgsntfngvwjkqpje.field_1724.method_36455()
         );
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bvikeqqfbhhcdpzhkss();
      this.point = null;
   }

   public void bvikeqqfbhhcdpzhkss() {
      if (this.bhujfxclinrnfylafhp) {
         this.bhujfxclinrnfylafhp = false;
         bfxqezogxjgsojjjzvw.bsxubcxqdnuuobulofm(this.baxdgtagifclkotroqs, this.bkypgsntfngvwjkqpje.field_1724);
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bupjcdexpmkvgzzrtxp();
      this.bzjuateqznocofsxwpv = Integer.MIN_VALUE;
   }
}
