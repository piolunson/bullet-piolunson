package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bjbuqboszjjecjhwvtr extends bvgzgwrclrwtmyyzdmz {
   private static final int blaxinuwrvabzhhuoxu = 10;
   private static final int bvttblmzsdjncdrjcmj = 9;
   private static final int bejkycckekimrdwdsdj = 2;
   private static final int bvszmkmxzgewyzvegol = 3;
   private static final int brfwztrguahnntzpsoz = -1;
   private static final float bhfbjkryufndricvhrv = 1.0E-4F;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx baeuhilqzkqgsocdxhk;
   private float bkccwbbhpvrywzqaxce;
   private boolean bzhkndmmbkjlwxupdht;

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.baeuhilqzkqgsocdxhk;
   }

   public bjbuqboszjjecjhwvtr(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var1) {
      this.baeuhilqzkqgsocdxhk = var1;
      this.bkccwbbhpvrywzqaxce = this.bjhwiovwzumxeixzasy();
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 17;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = this.x + 9;
      int var6 = this.bvplzfyhscpbgidrgit();
      int var7 = this.y + 2;
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var5 - 1, var7 - 1, var6 + 2, 12, bxlrbwggitbjmynjyzm.bcylwizizcgheuwuaoh);

      for (int var8 = 0; var8 < var6; var8++) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var5 + var8, var7, 1, 10, bssjifcbliuubueddkh((float)var8 / var6, 1.0F, 1.0F));
      }

      int var10 = var5 + Math.min(var6 - 1, (int)(this.bjhwiovwzumxeixzasy() * var6));
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var10, var7, 1, 10, -1);

      for (int var9 = 0; var9 < 3; var9++) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var10 - var9, var7 + 10 + var9, 1 + var9 * 2, 1, -1);
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.bzhkndmmbkjlwxupdht = true;
         this.bmcblrgjpntwwfbjydt(var1);
      }

      return true;
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bzhkndmmbkjlwxupdht) {
         this.bmcblrgjpntwwfbjydt(var1);
      }

      super.bgwhohbsujpuiemlvcw(var1, var2);
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bzhkndmmbkjlwxupdht = false;
      super.bjuvotlyyzjjymyspgr();
   }

   private int bvplzfyhscpbgidrgit() {
      return Math.max(1, this.bwubobsbbfussgcskut - 18);
   }

   private void bmcblrgjpntwwfbjydt(int var1) {
      this.bkccwbbhpvrywzqaxce = (float)bzujzkwqutjsgvveokp.bhlnjkjecynkkuuajfo(var1, this.x + 9, this.bvplzfyhscpbgidrgit());
      float var2 = this.baeuhilqzkqgsocdxhk.bpvqghyyqcbnbqxnzhb();
      float var3 = this.baeuhilqzkqgsocdxhk.bdbvqfgrrnlykvtdejv();
      float var4 = this.baeuhilqzkqgsocdxhk.bceshbgawqaxmizvrdy();
      float var5 = Math.max(var2, Math.max(var3, var4));
      float var6 = Math.min(var2, Math.min(var3, var4));
      float var7 = var5 <= 1.0E-4F ? 1.0F : var5;
      float var8 = var5 <= 1.0E-4F ? 1.0F : (var5 - var6) / var5;
      if (var8 <= 1.0E-4F) {
         var8 = 1.0F;
      }

      int var9 = bssjifcbliuubueddkh(this.bkccwbbhpvrywzqaxce, var8, var7);
      this.baeuhilqzkqgsocdxhk.bsxubcxqdnuuobulofm((var9 >> 16 & 0xFF) / 255.0F);
      this.baeuhilqzkqgsocdxhk.bgwhwihbukxgcmfkmlw((var9 >> 8 & 0xFF) / 255.0F);
      this.baeuhilqzkqgsocdxhk.brtrqdjaojhkiehriqq((var9 & 0xFF) / 255.0F);
      bmwotcneisoiblmrzis.bkctflqpmnptkckehdv(this, var9);
   }

   private float bjhwiovwzumxeixzasy() {
      float var1 = this.baeuhilqzkqgsocdxhk.bpvqghyyqcbnbqxnzhb();
      float var2 = this.baeuhilqzkqgsocdxhk.bdbvqfgrrnlykvtdejv();
      float var3 = this.baeuhilqzkqgsocdxhk.bceshbgawqaxmizvrdy();
      float var4 = Math.max(var1, Math.max(var2, var3));
      float var5 = Math.min(var1, Math.min(var2, var3));
      float var6 = var4 - var5;
      if (var6 <= 1.0E-4F) {
         return this.bkccwbbhpvrywzqaxce;
      } else {
         float var7;
         if (var4 == var1) {
            var7 = (var2 - var3) / var6 % 6.0F;
         } else if (var4 == var2) {
            var7 = (var3 - var1) / var6 + 2.0F;
         } else {
            var7 = (var1 - var2) / var6 + 4.0F;
         }

         var7 /= 6.0F;
         return var7 < 0.0F ? var7 + 1.0F : var7;
      }
   }

   private static int bssjifcbliuubueddkh(float var0, float var1, float var2) {
      int var3 = (int)(var0 * 6.0F);
      float var4 = var0 * 6.0F - var3;
      float var5 = var2 * (1.0F - var1);
      float var6 = var2 * (1.0F - var4 * var1);
      float var7 = var2 * (1.0F - (1.0F - var4) * var1);
      float var8;
      float var9;
      float var10;
      switch (var3 % 6) {
         case 0:
            var8 = var2;
            var9 = var7;
            var10 = var5;
            break;
         case 1:
            var8 = var6;
            var9 = var2;
            var10 = var5;
            break;
         case 2:
            var8 = var5;
            var9 = var2;
            var10 = var7;
            break;
         case 3:
            var8 = var5;
            var9 = var6;
            var10 = var2;
            break;
         case 4:
            var8 = var7;
            var9 = var5;
            var10 = var2;
            break;
         default:
            var8 = var2;
            var9 = var5;
            var10 = var6;
      }

      return 0xFF000000 | (int)(var8 * 255.0F) << 16 | (int)(var9 * 255.0F) << 8 | (int)(var10 * 255.0F);
   }
}
