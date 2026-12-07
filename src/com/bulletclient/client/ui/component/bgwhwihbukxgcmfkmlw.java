package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bgwhwihbukxgcmfkmlw extends bvgzgwrclrwtmyyzdmz {
   private static final long blgoqtcjekedfscsnhf = 2000L;
   private static final int bzmgphpaxtzbhivantm = 8;
   private final String btfhkfpeoajznwqlkhz;
   private final String bgjmnkvxrfoifgsgdwp;
   private final Runnable bexruauzwlsppyunnzt;
   private long bmputoqlmdwcnrbehya;

   public bgwhwihbukxgcmfkmlw(String var1, Runnable var2) {
      this(var1, null, var2);
   }

   public bgwhwihbukxgcmfkmlw(String var1, String var2, Runnable var3) {
      this.btfhkfpeoajznwqlkhz = var1;
      this.bgjmnkvxrfoifgsgdwp = var2;
      this.bexruauzwlsppyunnzt = var3;
   }

   private boolean bzacldyxbaxxkkcnuli() {
      return this.bgjmnkvxrfoifgsgdwp != null && System.currentTimeMillis() - this.bmputoqlmdwcnrbehya < 2000L;
   }

   private String bkvrzmufmycmqvemhjl() {
      return this.bzacldyxbaxxkkcnuli() ? this.bgjmnkvxrfoifgsgdwp : this.btfhkfpeoajznwqlkhz;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      int var2 = Math.max(var1.method_1727(this.btfhkfpeoajznwqlkhz), this.bgjmnkvxrfoifgsgdwp == null ? 0 : var1.method_1727(this.bgjmnkvxrfoifgsgdwp));
      return 13 + var2 + 24 + 8 + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 16;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      float var5 = this.bwhkeubfxxvlrrnioru(this.bdratrbhkavtflktchi(var3, var4) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4));
      boolean var6 = this.bzacldyxbaxxkkcnuli();
      int var7 = this.x + 5 + 8;
      int var8 = this.bwubobsbbfussgcskut - 26;
      int var9 = this.y + 2;
      int var10 = this.bhfuvhyftwmtzjuykhj - 4;
      if (var8 > 0 && var10 > 0) {
         int var11 = var6
            ? bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), 0.3F)
            : bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs, 0.55F);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var7,
            var9,
            var8,
            var10,
            3,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var11, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.55F), var5)
         );
         bqvdvpmbaqjnapcphxm.bfxqezogxjgsojjjzvw(
            var1, var7, var9, var8, var10, 3, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.accent(), var6 ? 0.9F : 0.35F + 0.45F * var5)
         );
         int var12 = var6
            ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
            : bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var5);
         bvkwmhzeisgjkjysjrl.bsxubcxqdnuuobulofm(
            var1, var2, this.bkvrzmufmycmqvemhjl(), var7, var8, bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, var9, var10), var12
         );
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      if (var3 != 0) {
         return true;
      } else {
         bmwotcneisoiblmrzis.tick();
         if (this.bgjmnkvxrfoifgsgdwp != null && !this.bzacldyxbaxxkkcnuli()) {
            this.bmputoqlmdwcnrbehya = System.currentTimeMillis();
            return true;
         } else {
            this.bmputoqlmdwcnrbehya = 0L;
            this.bexruauzwlsppyunnzt.run();
            return true;
         }
      }
   }
}
