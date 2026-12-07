package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bboeiojkcfzgqgycngt;
import java.util.Locale;
import net.minecraft.class_327;
import net.minecraft.class_332;

public class bowcxqfcmiqxuqqpbbc extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bpuiuqohvsolmulsbep;
   private boolean bzhkndmmbkjlwxupdht;
   private final bboeiojkcfzgqgycngt bjwtqpjalhpnlcxwarj = new bboeiojkcfzgqgycngt();

   public bowcxqfcmiqxuqqpbbc(com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var1) {
      this.bpuiuqohvsolmulsbep = var1;
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.bpuiuqohvsolmulsbep;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 13 + var1.method_1727(this.bpuiuqohvsolmulsbep.bbmhjtpwzmcvrguvfwy()) + 6 + var1.method_1727("100.0 - 100.0") + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12;
   }

   private double bhlnjkjecynkkuuajfo(double var1) {
      double var3 = this.bpuiuqohvsolmulsbep.bltbyttwngqgzxowjpf();
      double var5 = this.bpuiuqohvsolmulsbep.bytteyvhngibwugnnoe();
      double var7 = var5 > var3 ? (var1 - var3) / (var5 - var3) : 0.0;
      return Math.max(0.0, Math.min(1.0, var7));
   }

   private String brjmflnnuwtobramjjj(double var1) {
      return this.bpuiuqohvsolmulsbep.bkrdhceilmpkebderhj() ? Integer.toString((int)Math.round(var1)) : String.format(Locale.ROOT, "%.1f", var1);
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = bxlrbwggitbjmynjyzm.accent();
      int var6 = bzujzkwqutjsgvveokp.boaaprbgylwfknkioeb(this.x);
      int var7 = bzujzkwqutjsgvveokp.bgjteigzdwujuwlzuto(this.bwubobsbbfussgcskut);
      int var8 = this.y + this.bhfuvhyftwmtzjuykhj - 4;
      byte var9 = 2;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var6, var8, var7, var9, 1, 872415231);
      int var10 = (int)(var7 * this.bhlnjkjecynkkuuajfo(this.bpuiuqohvsolmulsbep.bssqwvmfvyzmqkwuelc()));
      int var11 = (int)(var7 * this.bhlnjkjecynkkuuajfo(this.bpuiuqohvsolmulsbep.bvxiifkhmtbttqinsio()));
      if (var11 > var10) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1, var6 + var10, var8, var11 - var10, var9, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
         );
      }

      this.btewvctgzwuxdhjclwb(var1, var6, var7, var8, var10);
      this.btewvctgzwuxdhjclwb(var1, var6, var7, var8, var11);
      String var12 = this.brjmflnnuwtobramjjj(this.bpuiuqohvsolmulsbep.bssqwvmfvyzmqkwuelc())
         + " - "
         + this.brjmflnnuwtobramjjj(this.bpuiuqohvsolmulsbep.bvxiifkhmtbttqinsio());
      int var13 = var2.method_1727(var12);
      String var14 = this.bpuiuqohvsolmulsbep.bbmhjtpwzmcvrguvfwy();
      int var15 = this.x + this.bwubobsbbfussgcskut - 5 - var13 - 4 - var6;
      if (var15 > 0 && var2.method_1727(var14) > var15) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var6, this.y, var15, this.bhfuvhyftwmtzjuykhj);
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, var14, var6, this.y + 1, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify);
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      } else {
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, var14, var6, this.y + 1, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify);
      }

      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
         var1,
         var2,
         var12,
         this.x + this.bwubobsbbfussgcskut - 5,
         this.y + 1,
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var5, 0.35F)
      );
   }

   private void btewvctgzwuxdhjclwb(class_332 var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.max(var2, Math.min(var2 + var5 - 2, var2 + var3 - 4));
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var6, var4 - 1, 4, 4, 1, -1);
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         double var4 = bzujzkwqutjsgvveokp.bhlnjkjecynkkuuajfo(var1, this.x, this.bwubobsbbfussgcskut);
         this.bjwtqpjalhpnlcxwarj
            .bmxhdmsyyewusypwexs(
               var4,
               this.bhlnjkjecynkkuuajfo(this.bpuiuqohvsolmulsbep.bssqwvmfvyzmqkwuelc()),
               this.bhlnjkjecynkkuuajfo(this.bpuiuqohvsolmulsbep.bvxiifkhmtbttqinsio())
            );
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
      this.bjwtqpjalhpnlcxwarj.bgouqhcggbvykbsyhaa();
      super.bjuvotlyyzjjymyspgr();
   }

   private void bmcblrgjpntwwfbjydt(int var1) {
      double var2 = this.bpuiuqohvsolmulsbep.bssqwvmfvyzmqkwuelc();
      double var4 = this.bpuiuqohvsolmulsbep.bvxiifkhmtbttqinsio();
      double var6 = bzujzkwqutjsgvveokp.bhlnjkjecynkkuuajfo(var1, this.x, this.bwubobsbbfussgcskut);
      double var8 = this.bpuiuqohvsolmulsbep.bltbyttwngqgzxowjpf()
         + var6 * (this.bpuiuqohvsolmulsbep.bytteyvhngibwugnnoe() - this.bpuiuqohvsolmulsbep.bltbyttwngqgzxowjpf());
      bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv var10 = this.bjwtqpjalhpnlcxwarj.baujssbvnzajnkdgfwt(var6);
      if (var10 == bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER) {
         this.bpuiuqohvsolmulsbep.btaomodwytqnozbssan(var8);
      } else if (var10 == bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.LOWER) {
         this.bpuiuqohvsolmulsbep.bobwzwehhhdsnmvhjhg(var8);
      }

      if (Double.compare(var2, this.bpuiuqohvsolmulsbep.bssqwvmfvyzmqkwuelc()) != 0
         || Double.compare(var4, this.bpuiuqohvsolmulsbep.bvxiifkhmtbttqinsio()) != 0) {
         bmwotcneisoiblmrzis.bkctflqpmnptkckehdv(
            this,
            var10 == bboeiojkcfzgqgycngt.bkctflqpmnptkckehdv.UPPER
               ? this.bpuiuqohvsolmulsbep.bvxiifkhmtbttqinsio()
               : this.bpuiuqohvsolmulsbep.bssqwvmfvyzmqkwuelc()
         );
      }
   }
}
