package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.Locale;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public class bobwzwehhhdsnmvhjhg extends bvgzgwrclrwtmyyzdmz {
   private static final int btbnrdotoeriadrover = 6;
   private final com.bulletclient.client.module.bkctflqpmnptkckehdv bcmudmytzutxniujztk;
   private final String bshtlafwdeimqcqhkmy;
   private final String bohhdbwukiekrjoysur;
   private int bhgvicztkhmnhcjgncv;
   private boolean benudavvmzajketubjb;
   private int bzfuhbxvxcpbedbzapc;
   private int brkxgfyzqtpeschwskz = -1;

   public bobwzwehhhdsnmvhjhg(com.bulletclient.client.module.bkctflqpmnptkckehdv var1) {
      this.bcmudmytzutxniujztk = var1;
      this.bshtlafwdeimqcqhkmy = var1.displayName.toUpperCase(Locale.ROOT);

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var3 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bkctflqpmnptkckehdv(var1)) {
         this.bxhlusesrxwgzhvyfwg.add(new bduerghvnfxovuowvek(var3));
      }

      this.bohhdbwukiekrjoysur = Integer.toString(this.bxhlusesrxwgzhvyfwg.size());
   }

   public com.bulletclient.client.module.bkctflqpmnptkckehdv btdhuxcmuxpnhrtwtix() {
      return this.bcmudmytzutxniujztk;
   }

   public boolean bwbhiooggjmylvjnqjc() {
      return this.benudavvmzajketubjb;
   }

   public void bdratrbhkavtflktchi(boolean var1) {
      this.benudavvmzajketubjb = var1;
      if (var1) {
         this.brkxgfyzqtpeschwskz = -1;
      }
   }

   public void btknkkglospukutjhdk() {
      this.bdratrbhkavtflktchi(!this.benudavvmzajketubjb);
   }

   public void byzxukxffcelginougi() {
      this.bhgvicztkhmnhcjgncv = 0;
      this.brkxgfyzqtpeschwskz = -1;
   }

   public boolean bugptsrfgstbxbcnduf() {
      return this.brkxgfyzqtpeschwskz >= 0;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      int var2 = 5 + var1.method_1727(this.bshtlafwdeimqcqhkmy) + 12 + var1.method_1727(this.bohhdbwukiekrjoysur) + 9 + 5;
      return Math.max(var2, super.brtrqdjaojhkiehriqq(var1));
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return bxlrbwggitbjmynjyzm.bgrsrlhvyxgecxxfslv().panelHeader;
   }

   @Override
   protected boolean bqsfqrvzqntlwsxbczs() {
      return !this.benudavvmzajketubjb;
   }

   @Override
   protected boolean bbmuotknuyliutayajf() {
      return this.bzfuhbxvxcpbedbzapc > 0;
   }

   private int bfeqrdvonlirzpmauzq() {
      return Math.max(bxlrbwggitbjmynjyzm.bgrsrlhvyxgecxxfslv().panelRow, bxlrbwggitbjmynjyzm.bvuthlhqzmkbognqlgg - this.bjwiiolnicrdwwyuetv());
   }

   @Override
   public int bunynvlmtnfbynacpcf() {
      return this.benudavvmzajketubjb
         ? this.bjwiiolnicrdwwyuetv()
         : Math.min(this.bfvfuwtpvvswhxkmedd, this.bjwiiolnicrdwwyuetv() + this.bfeqrdvonlirzpmauzq());
   }

   @Override
   public int bcbqlqxprgilaoyqcgq(int var1, int var2) {
      this.x = var1;
      this.y = var2;
      this.bwubobsbbfussgcskut = bxlrbwggitbjmynjyzm.bddrhirednhnmbcjafu;
      this.bhfuvhyftwmtzjuykhj = this.bjwiiolnicrdwwyuetv();
      int var3 = this.bqsfqrvzqntlwsxbczs()
         ? this.bxrkehpoffnnhtwvapd(var2 + this.bhfuvhyftwmtzjuykhj - this.bhgvicztkhmnhcjgncv)
         : var2 + this.bhfuvhyftwmtzjuykhj - this.bhgvicztkhmnhcjgncv;
      this.bfvfuwtpvvswhxkmedd = var3 - var2 + this.bhgvicztkhmnhcjgncv;
      if (this.bqsfqrvzqntlwsxbczs() && !this.bxhlusesrxwgzhvyfwg.isEmpty()) {
         this.bfvfuwtpvvswhxkmedd += 4;
      }

      this.bzfuhbxvxcpbedbzapc = Math.max(0, this.bfvfuwtpvvswhxkmedd - this.bjwiiolnicrdwwyuetv() - this.bfeqrdvonlirzpmauzq());
      if (this.bhgvicztkhmnhcjgncv > this.bzfuhbxvxcpbedbzapc) {
         this.bhgvicztkhmnhcjgncv = this.bzfuhbxvxcpbedbzapc;
         if (this.bqsfqrvzqntlwsxbczs()) {
            this.bxrkehpoffnnhtwvapd(var2 + this.bhfuvhyftwmtzjuykhj - this.bhgvicztkhmnhcjgncv);
         }
      }

      if (this.bzfuhbxvxcpbedbzapc == 0) {
         this.brkxgfyzqtpeschwskz = -1;
      }

      return this.bfvfuwtpvvswhxkmedd;
   }

   private int bxrkehpoffnnhtwvapd(int var1) {
      for (bvgzgwrclrwtmyyzdmz var3 : this.bxhlusesrxwgzhvyfwg) {
         if (var3.byujcccqxqocacdifvs()) {
            var1 += var3.bcbqlqxprgilaoyqcgq(this.x, var1);
         }
      }

      return var1;
   }

   @Override
   public boolean bdmvtagzavpyabgrtov(int var1, int var2, int var3) {
      if (!this.botfyukitwjxupepajb(var1, var2)) {
         return super.bdmvtagzavpyabgrtov(var1, var2, var3);
      } else {
         if (var3 == 0) {
            int var4 = this.bxbuibsmgvqrfzzntbk();
            int var5 = var2 - this.bmegmxzxbybfytrxykn();
            this.brkxgfyzqtpeschwskz = var5 >= 0 && var5 < var4 ? var5 : var4 / 2;
            this.bjqyaidicnmfcmgbrib(var2);
         }

         return true;
      }
   }

   public void bjqyaidicnmfcmgbrib(int var1) {
      int var2 = this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj - this.bxbuibsmgvqrfzzntbk();
      if (var2 > 0 && this.bugptsrfgstbxbcnduf()) {
         double var3 = Math.clamp((double)(var1 - this.y - this.bhfuvhyftwmtzjuykhj - this.brkxgfyzqtpeschwskz) / var2, 0.0, 1.0);
         this.bhgvicztkhmnhcjgncv = (int)Math.round(var3 * this.bzfuhbxvxcpbedbzapc);
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.brkxgfyzqtpeschwskz = -1;
      super.bjuvotlyyzjjymyspgr();
   }

   private boolean botfyukitwjxupepajb(int var1, int var2) {
      return !this.benudavvmzajketubjb
         && this.bzfuhbxvxcpbedbzapc > 0
         && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var1, var2, this.x + this.bwubobsbbfussgcskut - 6, this.y + this.bhfuvhyftwmtzjuykhj, 6, this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj
         );
   }

   private int bxbuibsmgvqrfzzntbk() {
      int var1 = this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj;
      return Math.min(var1, Math.max(10, var1 * var1 / Math.max(1, this.bfvfuwtpvvswhxkmedd - this.bhfuvhyftwmtzjuykhj)));
   }

   private int bmegmxzxbybfytrxykn() {
      int var1 = this.bunynvlmtnfbynacpcf() - this.bhfuvhyftwmtzjuykhj - this.bxbuibsmgvqrfzzntbk();
      return this.y + this.bhfuvhyftwmtzjuykhj + (this.bzfuhbxvxcpbedbzapc > 0 ? this.bhgvicztkhmnhcjgncv * var1 / this.bzfuhbxvxcpbedbzapc : 0);
   }

   public boolean bxjhsnyjtpyjapqaewa(int var1, int var2) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, this.bjwiiolnicrdwwyuetv());
   }

   @Override
   public boolean bkctflqpmnptkckehdv(int var1, int var2, double var3) {
      if (super.bkctflqpmnptkckehdv(var1, var2, var3)) {
         return true;
      } else if (this.bzfuhbxvxcpbedbzapc > 0
         && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.bwubobsbbfussgcskut, this.bunynvlmtnfbynacpcf())) {
         this.bhgvicztkhmnhcjgncv -= (int)(var3 * 14.0);
         if (this.bhgvicztkhmnhcjgncv < 0) {
            this.bhgvicztkhmnhcjgncv = 0;
         }

         if (this.bhgvicztkhmnhcjgncv > this.bzfuhbxvxcpbedbzapc) {
            this.bhgvicztkhmnhcjgncv = this.bzfuhbxvxcpbedbzapc;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      float var5 = this.bwhkeubfxxvlrrnioru(this.bxjhsnyjtpyjapqaewa(var3, var4));
      int var6 = bxlrbwggitbjmynjyzm.accent();
      int var7 = this.bunynvlmtnfbynacpcf();
      int var8 = bxlrbwggitbjmynjyzm.bzlqnganxudhbiknfbu();
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, this.x - 1, this.y + 2, this.bwubobsbbfussgcskut + 2, var7 + 2, var8 + 1, 805306368);
      bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
         var1,
         this.x,
         this.y,
         this.bwubobsbbfussgcskut,
         var7,
         var8,
         bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb,
         bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo,
         true,
         true
      );
      bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
         var1,
         this.x,
         this.y,
         this.bwubobsbbfussgcskut,
         this.bhfuvhyftwmtzjuykhj,
         var8,
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bcmzbqrchftbbvgmkwh, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.06F + 0.1F * var5),
         bxlrbwggitbjmynjyzm.blspwgfkgznpvjrbziw,
         true,
         this.benudavvmzajketubjb
      );
      int var9 = this.benudavvmzajketubjb ? Math.min(var8, Math.min(this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj) / 2) : 0;
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var1,
         this.x + var9,
         this.y + this.bhfuvhyftwmtzjuykhj - 1,
         this.bwubobsbbfussgcskut - var9 * 2,
         1,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, 0.16F)
      );
      int var10 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj);
      int var11 = this.x + this.bwubobsbbfussgcskut - 5;
      int var12 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml, var6, var5);
      if (this.benudavvmzajketubjb) {
         bqvdvpmbaqjnapcphxm.benumylyzzmtucdkghr(var1, var11 - 4, this.y + (this.bhfuvhyftwmtzjuykhj - 5) / 2, false, var12);
      } else {
         bqvdvpmbaqjnapcphxm.benumylyzzmtucdkghr(var1, var11 - 5, this.y + (this.bhfuvhyftwmtzjuykhj - 3) / 2, true, var12);
      }

      bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(var1, var2, this.bohhdbwukiekrjoysur, var11 - 9, var10, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      int var13 = this.x + 5;
      int var14 = var11 - 9 - var2.method_1727(this.bohhdbwukiekrjoysur) - 3 - var13;
      String var15 = com.bulletclient.client.ui.bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var2, this.bshtlafwdeimqcqhkmy, var14);
      if (!var15.isEmpty()) {
         Matrix3x2fStack var16 = var1.method_51448();
         var16.pushMatrix();

         try {
            bvkwmhzeisgjkjysjrl.bjbuqboszjjecjhwvtr(var1, var13, var10);
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1, var2, var15, var13, var10, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var6, var5), false
            );
         } finally {
            var16.popMatrix();
         }
      }
   }

   public void bzkstwxwvmfnbzwwxya(class_332 var1) {
      int var2 = this.bunynvlmtnfbynacpcf();
      bqvdvpmbaqjnapcphxm.bfxqezogxjgsojjjzvw(var1, this.x, this.y, this.bwubobsbbfussgcskut, var2, bxlrbwggitbjmynjyzm.bzlqnganxudhbiknfbu(), 352321535);
      if (!this.benudavvmzajketubjb && this.bzfuhbxvxcpbedbzapc > 0) {
         int var3 = this.x + this.bwubobsbbfussgcskut - 2 - 2;
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var1,
            var3,
            this.y + this.bhfuvhyftwmtzjuykhj,
            2,
            var2 - this.bhfuvhyftwmtzjuykhj,
            1,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bdocporhjjgtgqwxlxs, 0.2F)
         );
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var1, var3, this.bmegmxzxbybfytrxykn(), 2, this.bxbuibsmgvqrfzzntbk(), 1, bxlrbwggitbjmynjyzm.bdocporhjjgtgqwxlxs
         );
      }
   }
}
