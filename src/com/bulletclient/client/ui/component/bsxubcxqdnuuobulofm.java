package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bsxubcxqdnuuobulofm extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btrvwpkdsykcbputmcs;
   private float boaracprzduqjjktuid;

   public bsxubcxqdnuuobulofm(com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var1) {
      this.btrvwpkdsykcbputmcs = var1;
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.btrvwpkdsykcbputmcs;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 13 + var1.method_1727(this.btrvwpkdsykcbputmcs.bbmhjtpwzmcvrguvfwy()) + 8 + 16 + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      float var5 = this.bwhkeubfxxvlrrnioru(this.bdratrbhkavtflktchi(var3, var4) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4));
      this.boaracprzduqjjktuid = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(
         this.boaracprzduqjjktuid, this.btrvwpkdsykcbputmcs.bmwcsftxhkayxvxszyk() ? 1.0F : 0.0F, 160.0F
      );
      if (var5 > 0.01F) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1,
            this.x,
            this.y,
            this.bwubobsbbfussgcskut,
            this.bhfuvhyftwmtzjuykhj,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.4F * var5),
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs, var5)
         );
      }

      int var6 = this.x + 5 + 8;
      int var7 = this.x + this.bwubobsbbfussgcskut - 5 - 16 - 4 - var6;
      int var8 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var5);
      int var9 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y, this.bhfuvhyftwmtzjuykhj);
      if (var7 > 0 && var2.method_1727(this.btrvwpkdsykcbputmcs.bbmhjtpwzmcvrguvfwy()) > var7) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var6, this.y, var7, this.bhfuvhyftwmtzjuykhj);
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, this.btrvwpkdsykcbputmcs.bbmhjtpwzmcvrguvfwy(), var6, var9, var8);
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      } else {
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, this.btrvwpkdsykcbputmcs.bbmhjtpwzmcvrguvfwy(), var6, var9, var8);
      }

      bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
         var1, this.x + this.bwubobsbbfussgcskut - 5 - 16, this.y + (this.bhfuvhyftwmtzjuykhj - 8) / 2, this.boaracprzduqjjktuid, bxlrbwggitbjmynjyzm.accent()
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.btrvwpkdsykcbputmcs.bcrjzecsrhrdfmjliwi();
         bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(this.btrvwpkdsykcbputmcs.bmwcsftxhkayxvxszyk());
      }

      return true;
   }
}
