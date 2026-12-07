package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class barmyywqevseuzkmjfd extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek buxbxckmbgesudoxwnp;
   private final Runnable bqldegggblyfvyqpvvb;
   private long brmfmyfyfcyzopnqvaj = com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bqbzgavkvbetmivgtsf();

   public barmyywqevseuzkmjfd(com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek var1) {
      this(var1, com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg::bqrxhpsaozpwxzounvn);
   }

   public barmyywqevseuzkmjfd(com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek var1, Runnable var2) {
      this.buxbxckmbgesudoxwnp = var1;
      this.bqldegggblyfvyqpvvb = var2;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 260;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 320;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         this.x,
         this.y,
         this.bwubobsbbfussgcskut,
         this.bhfuvhyftwmtzjuykhj,
         9,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var2, "Module List", this.x + 10, this.y + 12, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
      com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg.bsxubcxqdnuuobulofm(var1, var2, this.x + this.bwubobsbbfussgcskut - 10, this.y + 6, var3, var4);
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var1, var2, this.buxbxckmbgesudoxwnp.bezifswryfxacvljtaa(), this.x + 10, this.y + 29, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      int var5 = this.x + 10;
      int var6 = this.y + 47;
      int var7 = Math.max(1, this.bwubobsbbfussgcskut - 20);
      short var8 = 169;
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var5 - 1, var6 - 1, var7 + 2, var8 + 2, 5, -14998740, -15656930, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var5, var6, var7, var8);

      try {
         bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var1, var5, var6, var7, var8, -14998740, -15656930);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var5 + var7 / 2 - 2, var6 + var8 / 2, 5, 1, 1358954495);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var5 + var7 / 2, var6 + var8 / 2 - 2, 1, 5, 1358954495);
         int var9 = var5 + (var7 - 107) / 2;

         for (int var10 = 0; var10 < 9; var10++) {
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var9 + var10 * 12, var6 + var8 - 15, 11, 11, var10 == 0 ? 1711276031 : 637534207);
         }

         this.buxbxckmbgesudoxwnp
            .bkctflqpmnptkckehdv(
               var1,
               var2,
               var5,
               var6,
               var7,
               var8,
               Math.max(0L, com.bulletclient.client.ui.befdkyxdvwlsgqbwruu.bqbzgavkvbetmivgtsf() - this.brmfmyfyfcyzopnqvaj)
            );
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var1, var2, "Live color, spacing and motion", this.x + 10, this.y + this.bhfuvhyftwmtzjuykhj - 33, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var1, var2, "Edit HUD to move and resize Module List", this.x + 10, this.y + this.bhfuvhyftwmtzjuykhj - 18, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0 && com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg.bgwhwihbukxgcmfkmlw(this.x + this.bwubobsbbfussgcskut - 10, this.y + 6, var1, var2)) {
         if (com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg.available() && this.bqldegggblyfvyqpvvb != null) {
            this.bqldegggblyfvyqpvvb.run();
         }

         return true;
      } else {
         return false;
      }
   }
}
