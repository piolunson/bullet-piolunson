package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bupjcdexpmkvgzzrtxp extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bdozdgylnfiecjxtmmc;

   public bupjcdexpmkvgzzrtxp(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      this.bdozdgylnfiecjxtmmc = var1;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      String var2 = this.bdozdgylnfiecjxtmmc.bmvzrzkeketbzabjbig();
      return var2 == null ? 0 : 13 + var1.method_1727(var2) + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return this.bdozdgylnfiecjxtmmc.bmvzrzkeketbzabjbig() == null ? 0 : 12;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      String var5 = this.bdozdgylnfiecjxtmmc.bmvzrzkeketbzabjbig();
      if (var5 != null) {
         int var6 = this.x + 5 + 8;
         int var7 = this.x + this.bwubobsbbfussgcskut - 5 - var6;
         if (var7 > 0) {
            bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var6, this.y, var7, this.bhfuvhyftwmtzjuykhj);
            bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(
               var1, var2, var5, var6, bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y, this.bhfuvhyftwmtzjuykhj), bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
            );
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      return true;
   }
}
