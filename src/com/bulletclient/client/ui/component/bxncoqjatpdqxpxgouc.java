package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bxncoqjatpdqxpxgouc extends bvgzgwrclrwtmyyzdmz {
   private static final int bvpprmjeqchxtjehvho = 7;
   private final com.bulletclient.client.module.setting.benumylyzzmtucdkghr bxowtbwmcoytmdnqpsk;
   private final String bzydoycgstxyxaqbtak;

   public bxncoqjatpdqxpxgouc(com.bulletclient.client.module.setting.benumylyzzmtucdkghr var1, String var2) {
      this.bxowtbwmcoytmdnqpsk = var1;
      this.bzydoycgstxyxaqbtak = var2;
   }

   public String bionfeexyhaekslvlsj() {
      return this.bzydoycgstxyxaqbtak;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12;
   }

   private int bevkvacordrtbjuzmnr() {
      return this.x + this.bwubobsbbfussgcskut - 5 - 7;
   }

   private int bsacoqbfnqzfrsdwscw() {
      return this.y + (this.bhfuvhyftwmtzjuykhj - 7) / 2;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      if (this.bdratrbhkavtflktchi(var3, var4)) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs
         );
      }

      int var5 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y, this.bhfuvhyftwmtzjuykhj);
      var1.method_25294(this.x + 5, var5, this.x + 5 + 2, this.y + this.bhfuvhyftwmtzjuykhj - 2, bxlrbwggitbjmynjyzm.bxnyntnzjxkugzqzbhv);
      int var6 = this.bevkvacordrtbjuzmnr();
      int var7 = this.bsacoqbfnqzfrsdwscw();
      String var8 = bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var2, this.bzydoycgstxyxaqbtak, var6 - (this.x + 5 + 5) - 2);
      bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, var8, this.x + 5 + 5, var5, bxlrbwggitbjmynjyzm.bxlfjdloqnygmvtycjf);
      boolean var9 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var6, var7, 7, 7);
      int var10 = bxlrbwggitbjmynjyzm.accent();
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var6, var7, 7, 7, var9 ? var10 : bxlrbwggitbjmynjyzm.bcylwizizcgheuwuaoh);
      bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, "x", var6 + 2, var7 - 1, var9 ? var10 : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0 && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bevkvacordrtbjuzmnr(), this.bsacoqbfnqzfrsdwscw(), 7, 7)) {
         this.bxowtbwmcoytmdnqpsk.bowbyjwdlahookjtrcy(this.bzydoycgstxyxaqbtak);
      }

      return true;
   }
}
