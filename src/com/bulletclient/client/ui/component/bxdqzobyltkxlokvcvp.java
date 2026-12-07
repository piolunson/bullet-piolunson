package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bxdqzobyltkxlokvcvp extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.benumylyzzmtucdkghr btahkaubnsahyjdduva;

   public bxdqzobyltkxlokvcvp(com.bulletclient.client.module.setting.benumylyzzmtucdkghr var1) {
      this.btahkaubnsahyjdduva = var1;
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.btahkaubnsahyjdduva;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      boolean var5 = this.bdratrbhkavtflktchi(var3, var4);
      int var6 = bxlrbwggitbjmynjyzm.accent();
      String var7 = this.btahkaubnsahyjdduva.brsscgfakuaavfclqov() + " (" + this.btahkaubnsahyjdduva.bfiabldqeypceaupexb().size() + ")";
      int var8 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y, this.bhfuvhyftwmtzjuykhj);
      bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(
         var1, var2, this.btahkaubnsahyjdduva.bbmhjtpwzmcvrguvfwy(), this.x + 5, var8, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      int var9 = var2.method_1727(var7) + 12;
      int var10 = this.x + this.bwubobsbbfussgcskut - 5 - var9;
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var1, var10, this.y + 2, var9, this.bhfuvhyftwmtzjuykhj - 4, var5 ? var6 : bxlrbwggitbjmynjyzm.bfzaqaqibaldjmbrcfk
      );
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var10, this.y + 2, var9, this.bhfuvhyftwmtzjuykhj - 4, var6);
      bvkwmhzeisgjkjysjrl.bsxubcxqdnuuobulofm(
         var1,
         var2,
         var7,
         var10,
         var9,
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y + 2, this.bhfuvhyftwmtzjuykhj - 4),
         var5 ? bxlrbwggitbjmynjyzm.blktdosfysnupllobwi : bxlrbwggitbjmynjyzm.bxlfjdloqnygmvtycjf
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         class_310.method_1551().method_1507(new com.bulletclient.client.ui.bgwhwihbukxgcmfkmlw(this.btahkaubnsahyjdduva));
      }

      return true;
   }
}
