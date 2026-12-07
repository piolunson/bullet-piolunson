package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bqvfnbleutdmpguxhqn extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjzhclohofyweogomzo;
   private int bfknfympmolggchhbuf = -1;

   public bqvfnbleutdmpguxhqn(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var1) {
      this.bjzhclohofyweogomzo = var1;
      this.bxhlusesrxwgzhvyfwg.add(new bjbuqboszjjecjhwvtr(var1));
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.bjzhclohofyweogomzo;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 36;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      for (int var5 = 0; var5 < 3; var5++) {
         float var6 = this.bobizisocmaoizclpec(var5);
         String var7 = this.bjzhclohofyweogomzo.bbmhjtpwzmcvrguvfwy() + " " + "RGB".charAt(var5);
         bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv(
            var1, var2, this.x, this.y + var5 * 12, this.bwubobsbbfussgcskut, 12, var7, Integer.toString((int)(var6 * 255.0F)), var6
         );
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.bfknfympmolggchhbuf = Math.max(0, Math.min(2, (var2 - this.y) / 12));
         this.bmcblrgjpntwwfbjydt(var1);
      }

      return true;
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bfknfympmolggchhbuf >= 0) {
         this.bmcblrgjpntwwfbjydt(var1);
      }

      super.bgwhohbsujpuiemlvcw(var1, var2);
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bfknfympmolggchhbuf = -1;
      super.bjuvotlyyzjjymyspgr();
   }

   private void bmcblrgjpntwwfbjydt(int var1) {
      float var2 = this.bobizisocmaoizclpec(this.bfknfympmolggchhbuf);
      float var3 = (float)bzujzkwqutjsgvveokp.bhlnjkjecynkkuuajfo(var1, this.x, this.bwubobsbbfussgcskut);
      switch (this.bfknfympmolggchhbuf) {
         case 0:
            this.bjzhclohofyweogomzo.bsxubcxqdnuuobulofm(var3);
            break;
         case 1:
            this.bjzhclohofyweogomzo.bgwhwihbukxgcmfkmlw(var3);
            break;
         case 2:
            this.bjzhclohofyweogomzo.brtrqdjaojhkiehriqq(var3);
      }

      if (Float.compare(var2, this.bobizisocmaoizclpec(this.bfknfympmolggchhbuf)) != 0) {
         bmwotcneisoiblmrzis.bkctflqpmnptkckehdv(this, this.bobizisocmaoizclpec(this.bfknfympmolggchhbuf));
      }
   }

   private float bobizisocmaoizclpec(int var1) {
      return switch (var1) {
         case 0 -> this.bjzhclohofyweogomzo.bpvqghyyqcbnbqxnzhb();
         case 1 -> this.bjzhclohofyweogomzo.bdbvqfgrrnlykvtdejv();
         default -> this.bjzhclohofyweogomzo.bceshbgawqaxmizvrdy();
      };
   }
}
