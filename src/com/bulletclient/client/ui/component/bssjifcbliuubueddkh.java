package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bssjifcbliuubueddkh extends bvgzgwrclrwtmyyzdmz {
   private static final int bwpvjlkxxlgohtqgbmv = 11;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgnvlriobfesmxcdlak;
   private boolean bdswrhqeryoaxretbyy;
   private float bhbqpdhiiowpbemfkck;

   public bssjifcbliuubueddkh(com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var1) {
      this.bgnvlriobfesmxcdlak = var1;
   }

   private int btgechhxwxxznrdwnuj() {
      return Math.round(this.bhbqpdhiiowpbemfkck * this.bgnvlriobfesmxcdlak.bvgkcivcsphmfabycgo().length * 11.0F);
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      int var2 = 0;

      for (String var6 : this.bgnvlriobfesmxcdlak.bvgkcivcsphmfabycgo()) {
         var2 = Math.max(var2, var1.method_1727(var6));
      }

      return 13 + var1.method_1727(this.bgnvlriobfesmxcdlak.bbmhjtpwzmcvrguvfwy()) + 6 + var2 + 16 + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12 + this.btgechhxwxxznrdwnuj();
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      boolean var5 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, this.y, this.bwubobsbbfussgcskut, 12)
         && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4);
      float var6 = this.bwhkeubfxxvlrrnioru(var5);
      this.bhbqpdhiiowpbemfkck = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.bhbqpdhiiowpbemfkck, this.bdswrhqeryoaxretbyy ? 1.0F : 0.0F, 160.0F);
      int var7 = bxlrbwggitbjmynjyzm.accent();
      if (var6 > 0.01F) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1,
            this.x,
            this.y,
            this.bwubobsbbfussgcskut,
            12,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.4F * var6),
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs, var6)
         );
      }

      String var8 = this.bgnvlriobfesmxcdlak.bftnhtyrririhlmzfns();
      byte var9 = 9;
      int var10 = var2.method_1727(var8) + 16;
      int var11 = this.x + this.bwubobsbbfussgcskut - 5 - var10;
      int var12 = this.y + (12 - var9) / 2;
      int var13 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y, 12);
      int var14 = this.x + 5 + 8;
      int var15 = var11 - 4 - var14;
      int var16 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var6);
      if (var15 > 0 && var2.method_1727(this.bgnvlriobfesmxcdlak.bbmhjtpwzmcvrguvfwy()) > var15) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var14, this.y, var15, 12);
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, this.bgnvlriobfesmxcdlak.bbmhjtpwzmcvrguvfwy(), var14, var13, var16);
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      } else {
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, this.bgnvlriobfesmxcdlak.bbmhjtpwzmcvrguvfwy(), var14, var13, var16);
      }

      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var11, var12, var10, var9, 5, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(587202559, var7, var6));
      bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(var1, var11 + 1, var12 + 1, var10 - 2, var9 - 2, 4, 620756991, 268435456, true, true);
      bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(
         var1, var2, var8, var11 + 4, bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, var12, var9), bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
      );
      if (this.bhbqpdhiiowpbemfkck > 0.5F) {
         bqvdvpmbaqjnapcphxm.benumylyzzmtucdkghr(var1, var11 + var10 - 8, var12 + (var9 - 5) / 2, false, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      } else {
         bqvdvpmbaqjnapcphxm.benumylyzzmtucdkghr(var1, var11 + var10 - 9, var12 + (var9 - 3) / 2, true, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      }

      int var17 = this.btgechhxwxxznrdwnuj();
      if (var17 > 0) {
         String[] var18 = this.bgnvlriobfesmxcdlak.bvgkcivcsphmfabycgo();
         int var19 = this.y + 12;
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x, var19, this.bwubobsbbfussgcskut, var17, bxlrbwggitbjmynjyzm.btliwmdhugeyluupibm);
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x, var19, this.bwubobsbbfussgcskut, var17);
         int var20 = var19;

         for (String var24 : var18) {
            boolean var25 = this.bgnvlriobfesmxcdlak.bzasaihdbjxonxhsoky(var24);
            if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x, var20, this.bwubobsbbfussgcskut, 11)
               && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4)) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x, var20, this.bwubobsbbfussgcskut, 11, bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs);
            }

            if (var25) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x, var20, 2, 11, var7);
            }

            bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(
               var1,
               var2,
               var24,
               this.x + 5 + 10,
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, var20, 11),
               var25 ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
            );
            var20 += 11;
         }

         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.bdswrhqeryoaxretbyy ? null : this.bgnvlriobfesmxcdlak;
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, 12)) {
         this.bdswrhqeryoaxretbyy = !this.bdswrhqeryoaxretbyy;
         if (this.bdswrhqeryoaxretbyy) {
            bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
         } else {
            bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
         }

         return true;
      } else {
         if (this.bdswrhqeryoaxretbyy && var2 < this.y + 12 + this.btgechhxwxxznrdwnuj()) {
            String[] var4 = this.bgnvlriobfesmxcdlak.bvgkcivcsphmfabycgo();
            int var5 = (var2 - (this.y + 12)) / 11;
            if (var5 >= 0 && var5 < var4.length) {
               this.bgnvlriobfesmxcdlak.bxlrbwggitbjmynjyzm(var4[var5]);
               bmwotcneisoiblmrzis.tick();
            }

            this.bdswrhqeryoaxretbyy = false;
         }

         return true;
      }
   }
}
