package com.bulletclient.client.ui.component;

import com.bulletclient.client.module.modules.render.bszckwcugsbsuzhekpq;
import com.bulletclient.client.module.modules.render.bylqppvrivjcegolaag;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bhxqotgssmnhsolyerz extends bvgzgwrclrwtmyyzdmz {
   public static final int buaoyhbqseurgtaklil = 336;
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bjbbbdshrjuflrbvimw;
   private final Runnable bdvsspgdzavdnqyalcf;
   private final bimobfjadcpavqmkrgb biljnkuenrbpyqtxswh;

   public bhxqotgssmnhsolyerz(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      this(var1, com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg::bqrxhpsaozpwxzounvn);
   }

   public bhxqotgssmnhsolyerz(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1, Runnable var2) {
      this.bjbbbdshrjuflrbvimw = var1;
      this.bdvsspgdzavdnqyalcf = var2;
      this.biljnkuenrbpyqtxswh = var1 instanceof bszckwcugsbsuzhekpq var3 ? new bimobfjadcpavqmkrgb(var3) : null;
   }

   public bimobfjadcpavqmkrgb bqyodzgymilkptufdrf() {
      return this.biljnkuenrbpyqtxswh;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return this.biljnkuenrbpyqtxswh != null ? 336 : 184;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return this.bjbbbdshrjuflrbvimw instanceof bszckwcugsbsuzhekpq ? 296 : 292;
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
      boolean var5 = this.biljnkuenrbpyqtxswh != null;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1, var2, var5 ? "Player preview" : "HUD Preview", this.x + 12, this.y + 12, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, false
      );
      com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg.bsxubcxqdnuuobulofm(var1, var2, this.x + this.bwubobsbbfussgcskut - 10, this.y + 6, var3, var4);
      if (this.biljnkuenrbpyqtxswh != null) {
         this.biljnkuenrbpyqtxswh.benumylyzzmtucdkghr(var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, var3, var4);
      } else {
         int var6 = this.x + 10;
         int var7 = this.y + 33;
         int var8 = this.bwubobsbbfussgcskut - 20;
         int var9 = this.bhfuvhyftwmtzjuykhj - 57;
         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var6, var7, var8, var9, 7, -14999510, -15592161, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var6, var7, var8, var9);

         try {
            if (this.bjbbbdshrjuflrbvimw instanceof bylqppvrivjcegolaag var10) {
               var10.bkctflqpmnptkckehdv(var1, var2, var6, var7, var8, var9);
            }
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }

         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var2,
            "Live preview · Edit HUD to move and resize",
            this.x,
            this.bwubobsbbfussgcskut,
            this.y + this.bhfuvhyftwmtzjuykhj - 16,
            bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (this.biljnkuenrbpyqtxswh != null && this.biljnkuenrbpyqtxswh.bygcbzhhqfasvdhrspw(var1, var2, var3)) {
         return true;
      } else if (var3 == 0
         && com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg.bgwhwihbukxgcmfkmlw(this.x + this.bwubobsbbfussgcskut - 10, this.y + 6, var1, var2)) {
         if (com.bulletclient.client.ui.bobwzwehhhdsnmvhjhg.available() && this.bdvsspgdzavdnqyalcf != null) {
            this.bdvsspgdzavdnqyalcf.run();
         }

         return true;
      } else {
         return false;
      }
   }
}
