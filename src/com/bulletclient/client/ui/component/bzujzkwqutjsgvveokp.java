package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.Locale;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bzujzkwqutjsgvveokp extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxgsxxayrmvbmyllupa;
   private boolean bzhkndmmbkjlwxupdht;

   public bzujzkwqutjsgvveokp(com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var1) {
      this.bxgsxxayrmvbmyllupa = var1;
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.bxgsxxayrmvbmyllupa;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 13 + var1.method_1727(this.bxgsxxayrmvbmyllupa.bbmhjtpwzmcvrguvfwy()) + 6 + var1.method_1727("100.0") + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12;
   }

   public static int boaaprbgylwfknkioeb(int var0) {
      return var0 + 5 + 8;
   }

   public static int bgjteigzdwujuwlzuto(int var0) {
      return var0 - 13 - 5;
   }

   public static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, int var2, int var3, int var4, int var5, String var6, String var7, double var8) {
      var8 = Math.max(0.0, Math.min(1.0, var8));
      int var10 = bxlrbwggitbjmynjyzm.accent();
      int var11 = boaaprbgylwfknkioeb(var2);
      int var12 = bgjteigzdwujuwlzuto(var4);
      int var13 = var3 + var5 - 4;
      byte var14 = 2;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var11, var13, var12, var14, 1, 872415231);
      int var15 = (int)(var12 * var8);
      if (var15 > 0) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var0, var11, var13, var15, var14, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
         );
      }

      int var16 = Math.max(var11, Math.min(var11 + var15 - 2, var11 + var12 - 4));
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, var16, var13 - 1, 4, 4, 1, -1);
      int var17 = var1.method_1727(var7);
      int var18 = var2 + var4 - 5 - var17 - 4 - var11;
      if (var18 > 0 && var1.method_1727(var6) > var18) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var0, var11, var3, var18, var5);
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var0, var1, var6, var11, var3 + 1, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify);
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var0);
      } else {
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var0, var1, var6, var11, var3 + 1, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify);
      }

      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
         var0, var1, var7, var2 + var4 - 5, var3 + 1, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var10, 0.35F)
      );
   }

   public static double bhlnjkjecynkkuuajfo(int var0, int var1, int var2) {
      int var3 = bgjteigzdwujuwlzuto(var2);
      double var4 = var3 > 0 ? (double)(var0 - boaaprbgylwfknkioeb(var1)) / var3 : 0.0;
      return Math.max(0.0, Math.min(1.0, var4));
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      double var5 = this.bxgsxxayrmvbmyllupa.bltbyttwngqgzxowjpf();
      double var7 = this.bxgsxxayrmvbmyllupa.bytteyvhngibwugnnoe();
      double var9 = var7 > var5 ? (this.bxgsxxayrmvbmyllupa.bhjfvyxsgudcgswdbor() - var5) / (var7 - var5) : 0.0;
      String var11 = this.bxgsxxayrmvbmyllupa.bkrdhceilmpkebderhj()
         ? Integer.toString(this.bxgsxxayrmvbmyllupa.bgchnprwtirmjdwzuhn())
         : String.format(Locale.ROOT, "%.1f", this.bxgsxxayrmvbmyllupa.bhjfvyxsgudcgswdbor());
      bkctflqpmnptkckehdv(
         var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, this.bxgsxxayrmvbmyllupa.bbmhjtpwzmcvrguvfwy(), var11, var9
      );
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

   private void bmcblrgjpntwwfbjydt(int var1) {
      double var2 = bhlnjkjecynkkuuajfo(var1, this.x, this.bwubobsbbfussgcskut);
      double var4 = this.bxgsxxayrmvbmyllupa.bhjfvyxsgudcgswdbor();
      this.bxgsxxayrmvbmyllupa
         .bvgzgwrclrwtmyyzdmz(
            this.bxgsxxayrmvbmyllupa.bltbyttwngqgzxowjpf()
               + var2 * (this.bxgsxxayrmvbmyllupa.bytteyvhngibwugnnoe() - this.bxgsxxayrmvbmyllupa.bltbyttwngqgzxowjpf())
         );
      if (Double.compare(var4, this.bxgsxxayrmvbmyllupa.bhjfvyxsgudcgswdbor()) != 0) {
         bmwotcneisoiblmrzis.bkctflqpmnptkckehdv(this, this.bxgsxxayrmvbmyllupa.bhjfvyxsgudcgswdbor());
      }
   }
}
