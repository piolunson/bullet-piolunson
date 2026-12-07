package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bgwhohbsujpuiemlvcw;
import com.bulletclient.client.ui.blklinadntqrwjehngz;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bwhkeubfxxvlrrnioru;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bprnrggxkjavxdbroxw extends bvgzgwrclrwtmyyzdmz {
   private static final int[] bjdvtxhfvqemrqfrflh = new int[]{1493938, 7911841, 15759680, 16777215, 1382428, 16172099, 15545155, 12150471, 6449619};
   private final List<com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx> bbjmvfcfblbeltscduf = new ArrayList();
   private final List<bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv> bgrxduobpvikdpckixi = new ArrayList();
   private final Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> btcklmlmcjjtqeqbftz;
   private com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bnszuzuxjrxyprriqqb;
   private class_327 balpuxmefrenkqccvhr = class_310.method_1551().field_1772;
   private int bsqvwotglupbswvynon;
   private int bvognkbrblrrobietgv;
   private int bjlpnxdpdqpavwpsskd;
   private int bxzswbtnkroxvtvecvv;
   private float bpeouueyossqmmlavys;
   private float bpfhwnxvntiwtqkaxou;
   private float bvavwznwdtyeencniaa;
   private String bcehdilnygiilscdpch = "FFFFFF";
   private String bgqtknigguqbujogbbt = "";
   private boolean bugiubgcnzxnuwitlsg;

   public bprnrggxkjavxdbroxw(Supplier<bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw> var1) {
      this.btcklmlmcjjtqeqbftz = var1;
   }

   public void brtrqdjaojhkiehriqq(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var1) {
      this.bbjmvfcfblbeltscduf.add(var1);
   }

   public boolean bwsrjvjsfweibunzlcu() {
      return this.bbjmvfcfblbeltscduf.isEmpty();
   }

   @Override
   public boolean byujcccqxqocacdifvs() {
      return this.bbjmvfcfblbeltscduf.stream().anyMatch(com.bulletclient.client.module.setting.bssjifcbliuubueddkh::byujcccqxqocacdifvs);
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return this.bsqvwotglupbswvynon + this.bvognkbrblrrobietgv + 92;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      this.balpuxmefrenkqccvhr = var1;
      return 292;
   }

   @Override
   public int bcbqlqxprgilaoyqcgq(int var1, int var2) {
      this.x = var1;
      this.y = var2;
      this.bwubobsbbfussgcskut = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;
      if (this.bnszuzuxjrxyprriqqb == null || !this.bnszuzuxjrxyprriqqb.byujcccqxqocacdifvs()) {
         this.bnszuzuxjrxyprriqqb = (com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx)this.bbjmvfcfblbeltscduf
            .stream()
            .filter(com.bulletclient.client.module.setting.bssjifcbliuubueddkh::byujcccqxqocacdifvs)
            .findFirst()
            .orElse(null);
         this.bjlpnxdpdqpavwpsskd = 0;
         this.bxzswbtnkroxvtvecvv = 0;
         if (bxvijvaqvhefruntrzu() == this) {
            bzsivlwhapknimpxakl();
         }
      }

      this.bgrxduobpvikdpckixi.clear();
      int var3 = 2;
      byte var4 = 2;

      for (com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var6 : this.bbjmvfcfblbeltscduf) {
         if (var6.byujcccqxqocacdifvs()) {
            int var7 = Math.min(this.bwubobsbbfussgcskut - 4, this.balpuxmefrenkqccvhr.method_1727(blklinadntqrwjehngz.btktsyzjpevueiiqpxe(var6)) + 28);
            if (var3 > 2 && var3 + var7 > this.bwubobsbbfussgcskut - 2) {
               var3 = 2;
               var4 += 26;
            }

            this.bgrxduobpvikdpckixi.add(new bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv(var6, var3, var4, var7));
            var3 += var7 + 6;
         }
      }

      this.bsqvwotglupbswvynon = var4 + 32;
      this.bvognkbrblrrobietgv = this.btcklmlmcjjtqeqbftz.get() == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.COMPACT
         ? 100
         : (this.btcklmlmcjjtqeqbftz.get() == bwhkeubfxxvlrrnioru.bfxqezogxjgsojjjzvw.STUDIO ? 152 : 136);
      this.bhfuvhyftwmtzjuykhj = this.bfvfuwtpvvswhxkmedd = this.bjwiiolnicrdwwyuetv();
      return this.bfvfuwtpvvswhxkmedd;
   }

   private void bawmntxpdmsogmqpveh() {
      if (this.bnszuzuxjrxyprriqqb != null) {
         int var1 = bgwhohbsujpuiemlvcw.bqvfnbleutdmpguxhqn(
            this.bnszuzuxjrxyprriqqb.bpvqghyyqcbnbqxnzhb(), this.bnszuzuxjrxyprriqqb.bdbvqfgrrnlykvtdejv(), this.bnszuzuxjrxyprriqqb.bceshbgawqaxmizvrdy()
         );
         if (var1 != this.bjlpnxdpdqpavwpsskd) {
            float[] var2 = bgwhohbsujpuiemlvcw.bxespupezflugvkonkt(var1);
            if (var2[1] > 0.0F && var2[2] > 0.0F) {
               this.bpeouueyossqmmlavys = var2[0];
            }

            this.bpfhwnxvntiwtqkaxou = var2[1];
            this.bvavwznwdtyeencniaa = var2[2];
            this.bqwldmlztkweodsmmvg(var1);
         }
      }
   }

   private void bqwldmlztkweodsmmvg(int var1) {
      this.bjlpnxdpdqpavwpsskd = var1;
      this.bcehdilnygiilscdpch = String.format(Locale.ROOT, "%06X", var1 & 16777215);
   }

   private void bmwlpdkoghfgobfipdi(int var1) {
      if (this.bnszuzuxjrxyprriqqb != null && this.bnszuzuxjrxyprriqqb.byujcccqxqocacdifvs()) {
         this.bnszuzuxjrxyprriqqb.bsxubcxqdnuuobulofm((var1 >> 16 & 0xFF) / 255.0F);
         this.bnszuzuxjrxyprriqqb.bgwhwihbukxgcmfkmlw((var1 >> 8 & 0xFF) / 255.0F);
         this.bnszuzuxjrxyprriqqb.brtrqdjaojhkiehriqq((var1 & 0xFF) / 255.0F);
         this.bqwldmlztkweodsmmvg(var1 | 0xFF000000);
      }
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      this.bawmntxpdmsogmqpveh();
      if (this.bnszuzuxjrxyprriqqb != null) {
         for (bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var6 : this.bgrxduobpvikdpckixi) {
            boolean var7 = var6.color == this.bnszuzuxjrxyprriqqb;
            boolean var8 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + var6.x, this.y + var6.y, var6.width, 22);
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.x + var6.x, this.y + var6.y, var6.width, 22, var7, var8);
            int var9 = bgwhohbsujpuiemlvcw.bqvfnbleutdmpguxhqn(
               var6.color.bpvqghyyqcbnbqxnzhb(), var6.color.bdbvqfgrrnlykvtdejv(), var6.color.bceshbgawqaxmizvrdy()
            );
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x + var6.x + 6, this.y + var6.y + 6, 10, 10, var9);
            bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, this.x + var6.x + 6, this.y + var6.y + 6, 10, 10, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
            bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x + var6.x + 20, this.y + var6.y, var6.width - 24, 22);

            try {
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
                  var1,
                  var2,
                  blklinadntqrwjehngz.btktsyzjpevueiiqpxe(var6.color),
                  this.x + var6.x + 20,
                  bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y + var6.y, 22),
                  var7 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
               );
            } finally {
               bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
            }
         }

         int var19 = this.y + this.bsqvwotglupbswvynon;
         int var20 = Math.max(2, this.bwubobsbbfussgcskut - 4);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1, this.x + 2, var19, var20, this.bvognkbrblrrobietgv, -1, bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, 1.0F, 1.0F)
         );
         bdluwaykotlusfilabl.bvvjsfohvxmiundfxqx(var1, this.x + 2, var19, var20, this.bvognkbrblrrobietgv, 0, -16777216);
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(
            var1, this.x + 1, var19 - 1, var20 + 2, this.bvognkbrblrrobietgv + 2, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
         );
         int var21 = this.x + 2 + Math.round(this.bpfhwnxvntiwtqkaxou * (var20 - 1));
         int var22 = var19 + Math.round((1.0F - this.bvavwznwdtyeencniaa) * (this.bvognkbrblrrobietgv - 1));
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var21 - 4, var22 - 4, 9, 9, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var21 - 3, var22 - 3, 7, 7, -1);
         int var23 = var19 + this.bvognkbrblrrobietgv + 12;

         for (int var10 = 0; var10 < 6; var10++) {
            int var11 = var10 * var20 / 6;
            int var12 = (var10 + 1) * var20 / 6;
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1,
               this.x + 2 + var11,
               var23,
               var12 - var11,
               8,
               bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(var10 / 6.0F, 1.0F, 1.0F),
               bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq((var10 + 1) / 6.0F, 1.0F, 1.0F)
            );
         }

         int var24 = this.x + 2 + Math.round(this.bpeouueyossqmmlavys * (var20 - 1));
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var24 - 3, var23 - 2, 6, 12, -657673);
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var24 - 3, var23 - 2, 6, 12, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var24 - 1, var23, 2, 8, -14407635);
         int var25 = var23 + 18;
         boolean var26 = bxvijvaqvhefruntrzu() == this;
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, this.x + 2, var25, var20, 24, var26, bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + 2, var25, var20, 24)
         );
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x + 8, var25 + 6, 12, 12, this.bjlpnxdpdqpavwpsskd);
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, this.x + 8, var25 + 6, 12, 12, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
         String var13 = var26 ? this.bgqtknigguqbujogbbt : this.bcehdilnygiilscdpch;
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            var2,
            "#" + var13 + (var26 && System.currentTimeMillis() / 500L % 2L == 0L ? "|" : ""),
            this.x + 28,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var25, 24),
            var26 && bgwhohbsujpuiemlvcw.brldcjxawxwtrmxcasb(this.bgqtknigguqbujogbbt) == null ? -1072221 : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(
            var1,
            var2,
            var26 ? "Enter to apply" : "HEX",
            this.x + this.bwubobsbbfussgcskut - 10,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var25, 24),
            bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
         int var14 = var25 + 35;

         for (int var15 = 0; var15 < bjdvtxhfvqemrqfrflh.length; var15++) {
            int var16 = this.x + 4 + var15 * 24;
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var16, var14, 16, 16, bjdvtxhfvqemrqfrflh[var15] | 0xFF000000);
            bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var16, var14, 16, 16, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
            if ((this.bjlpnxdpdqpavwpsskd & 16777215) == bjdvtxhfvqemrqfrflh[var15]
               || bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var16, var14, 16, 16)) {
               bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var16 - 2, var14 - 2, 20, 20, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
            }
         }
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      for (bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var5 : this.bgrxduobpvikdpckixi) {
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + var5.x, this.y + var5.y, var5.width, 22)) {
            if (var3 == 1) {
               var5.color.bobwzwehhhdsnmvhjhg();
            } else if (var3 == 0) {
               this.bnszuzuxjrxyprriqqb = var5.color;
               this.bjlpnxdpdqpavwpsskd = 0;
               this.bxzswbtnkroxvtvecvv = 0;
               bzsivlwhapknimpxakl();
            }

            return true;
         }
      }

      if (this.bnszuzuxjrxyprriqqb == null || !this.bnszuzuxjrxyprriqqb.byujcccqxqocacdifvs()) {
         return true;
      } else if (var3 == 1) {
         this.bnszuzuxjrxyprriqqb.bobwzwehhhdsnmvhjhg();
         this.bjlpnxdpdqpavwpsskd = 0;
         this.bxzswbtnkroxvtvecvv = 0;
         bzsivlwhapknimpxakl();
         return true;
      } else if (var3 != 0) {
         return true;
      } else {
         int var8 = this.y + this.bsqvwotglupbswvynon;
         int var9 = var8 + this.bvognkbrblrrobietgv + 12;
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 2, var8, this.bwubobsbbfussgcskut - 4, this.bvognkbrblrrobietgv)) {
            this.bxzswbtnkroxvtvecvv = 1;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 2, var9 - 3, this.bwubobsbbfussgcskut - 4, 14)) {
            this.bxzswbtnkroxvtvecvv = 2;
         } else {
            if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 2, var9 + 18, this.bwubobsbbfussgcskut - 4, 24)) {
               bkctflqpmnptkckehdv(this);
               this.bgqtknigguqbujogbbt = this.bcehdilnygiilscdpch;
               this.bugiubgcnzxnuwitlsg = true;
               return true;
            }

            int var6 = var9 + 53;

            for (int var7 = 0; var7 < bjdvtxhfvqemrqfrflh.length; var7++) {
               if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 4 + var7 * 24, var6, 16, 16)) {
                  this.bmwlpdkoghfgobfipdi(bjdvtxhfvqemrqfrflh[var7]);
                  this.bjlpnxdpdqpavwpsskd = 0;
                  this.bawmntxpdmsogmqpveh();
                  return true;
               }
            }
         }

         if (this.bxzswbtnkroxvtvecvv != 0) {
            this.bxdxajmsfkjpujdopoo(var1, var2);
         }

         return true;
      }
   }

   private void bxdxajmsfkjpujdopoo(int var1, int var2) {
      if (this.bnszuzuxjrxyprriqqb != null && this.bnszuzuxjrxyprriqqb.byujcccqxqocacdifvs()) {
         if (this.bxzswbtnkroxvtvecvv == 1) {
            this.bpfhwnxvntiwtqkaxou = bgwhohbsujpuiemlvcw.bhvdvppnlbjgaonttre(var1, this.x + 2, this.bwubobsbbfussgcskut - 4);
            this.bvavwznwdtyeencniaa = 1.0F - bgwhohbsujpuiemlvcw.bhvdvppnlbjgaonttre(var2, this.y + this.bsqvwotglupbswvynon, this.bvognkbrblrrobietgv);
         } else if (this.bxzswbtnkroxvtvecvv == 2) {
            this.bpeouueyossqmmlavys = bgwhohbsujpuiemlvcw.bhvdvppnlbjgaonttre(var1, this.x + 2, this.bwubobsbbfussgcskut - 4);
         }

         if (this.bxzswbtnkroxvtvecvv != 0) {
            this.bmwlpdkoghfgobfipdi(bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, this.bpfhwnxvntiwtqkaxou, this.bvavwznwdtyeencniaa));
         }
      } else {
         this.bxzswbtnkroxvtvecvv = 0;
      }
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      this.bxdxajmsfkjpujdopoo(var1, var2);
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bxzswbtnkroxvtvecvv = 0;
   }

   @Override
   public boolean bcyeaqzclempixplgps(int var1) {
      if (bxvijvaqvhefruntrzu() != this) {
         return false;
      } else if (var1 != 256 && this.byujcccqxqocacdifvs() && this.bnszuzuxjrxyprriqqb != null && this.bnszuzuxjrxyprriqqb.byujcccqxqocacdifvs()) {
         if (var1 == 257 || var1 == 335) {
            Integer var5 = bgwhohbsujpuiemlvcw.brldcjxawxwtrmxcasb(this.bgqtknigguqbujogbbt);
            if (var5 != null) {
               this.bmwlpdkoghfgobfipdi(var5);
               this.bjlpnxdpdqpavwpsskd = 0;
               this.bawmntxpdmsogmqpveh();
               bzsivlwhapknimpxakl();
            }
         } else if (bdmvtagzavpyabgrtov.bdlrbfksaqgarvwrrrp() && var1 == 65) {
            this.bugiubgcnzxnuwitlsg = true;
         } else if (bdmvtagzavpyabgrtov.bdlrbfksaqgarvwrrrp() && var1 == 86) {
            try {
               if (Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor) instanceof String var3
                  && bgwhohbsujpuiemlvcw.brldcjxawxwtrmxcasb(var3) != null) {
                  this.bgqtknigguqbujogbbt = var3.trim().replace("#", "").toUpperCase(Locale.ROOT);
                  this.bugiubgcnzxnuwitlsg = false;
               }
            } catch (Exception var4) {
            }
         } else if (var1 == 259) {
            this.bgqtknigguqbujogbbt = this.bugiubgcnzxnuwitlsg
               ? ""
               : this.bgqtknigguqbujogbbt.substring(0, Math.max(0, this.bgqtknigguqbujogbbt.length() - 1));
            this.bugiubgcnzxnuwitlsg = false;
         }

         return true;
      } else {
         bzsivlwhapknimpxakl();
         return true;
      }
   }

   @Override
   public boolean bemadpbezbjpanvlflj(String var1) {
      if (bxvijvaqvhefruntrzu() != this) {
         return false;
      } else {
         if (!bdmvtagzavpyabgrtov.bdlrbfksaqgarvwrrrp()) {
            String var2 = var1.toUpperCase(Locale.ROOT).replaceAll("[^0-9A-F]", "");
            if (!var2.isEmpty()) {
               if (this.bugiubgcnzxnuwitlsg) {
                  this.bgqtknigguqbujogbbt = "";
                  this.bugiubgcnzxnuwitlsg = false;
               }

               this.bgqtknigguqbujogbbt = this.bgqtknigguqbujogbbt + var2.substring(0, Math.min(var2.length(), 6 - this.bgqtknigguqbujogbbt.length()));
            }
         }

         return true;
      }
   }

   private record bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx color, int x, int y, int width) {
   }
}
