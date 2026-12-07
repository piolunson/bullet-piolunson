package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.util.Locale;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bfxqezogxjgsojjjzvw extends bvgzgwrclrwtmyyzdmz {
   private final com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr bwylrirjchotcgsmieq;
   private final benumylyzzmtucdkghr bevqeofftskmtooegdf = new benumylyzzmtucdkghr();
   private boolean bmcoukcbjjexkbkxzxm;

   public bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.render.benumylyzzmtucdkghr var1) {
      this.bwylrirjchotcgsmieq = var1;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 280;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 320;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      String var5 = this.bwylrirjchotcgsmieq.bxxkpkayzulcntystie();
      double var6 = this.bwylrirjchotcgsmieq.bvhsxdozachtiusgkgd();
      double var8 = this.bevqeofftskmtooegdf.bkctflqpmnptkckehdv(System.nanoTime(), this.bwylrirjchotcgsmieq.bsuybibosflxwhdluau(), var6);
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         this.x,
         this.y + 3,
         this.bwubobsbbfussgcskut,
         this.bhfuvhyftwmtzjuykhj - 6,
         9,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var2, "Preview", this.x + 8, this.y + 10, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, false);
      this.bgwhwihbukxgcmfkmlw(var1, var2, this.bmcoukcbjjexkbkxzxm ? "Hand" : "Item", this.x + this.bwubobsbbfussgcskut - 164, 42, var3, var4);
      this.bgwhwihbukxgcmfkmlw(var1, var2, "Restart", this.x + this.bwubobsbbfussgcskut - 116, 60, var3, var4);
      this.bgwhwihbukxgcmfkmlw(
         var1, var2, this.bevqeofftskmtooegdf.brdqdypabyyvhnnchsf() ? "Play" : "Pause", this.x + this.bwubobsbbfussgcskut - 50, 42, var3, var4
      );
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1,
         var2,
         (var5.equals("Swing") ? "Attack" : var5) + " / " + this.bwylrirjchotcgsmieq.bkywfhgvjsedtqzyueu(),
         this.x + 8,
         this.y + 25,
         bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml,
         false
      );
      if (!com.bulletclient.client.ui.bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(
         var1, this.bwylrirjchotcgsmieq, var8, this.bmcoukcbjjexkbkxzxm, this.x + 8, this.y + 43, this.bwubobsbbfussgcskut - 16, this.bhfuvhyftwmtzjuykhj - 104
      )) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1, var2, "Join a world to preview your skin", this.x, this.bwubobsbbfussgcskut, this.y + 84, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      }

      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1,
         var2,
         this.bmcoukcbjjexkbkxzxm ? "First person / empty hand" : (var5.equals("Use") ? "First person / shield held" : "First person"),
         this.x + 8,
         this.bwubobsbbfussgcskut - 16,
         this.y + this.bhfuvhyftwmtzjuykhj - 55,
         bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
      );
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1,
         var2,
         String.format(
            Locale.ROOT, "%s  %d%%  |  %.2f s", this.bevqeofftskmtooegdf.brdqdypabyyvhnnchsf() ? "Paused" : "Playing", Math.round(var8 * 100.0), var6 * 0.05
         ),
         this.x + 12,
         this.y + this.bhfuvhyftwmtzjuykhj - 37,
         bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc,
         false
      );
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
         var1, var2, "Drag to seek", this.x + this.bwubobsbbfussgcskut - 12, this.y + this.bhfuvhyftwmtzjuykhj - 37, bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
      );
      int var10 = Math.max(1, this.bwubobsbbfussgcskut - 24);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x + 12, this.y + this.bhfuvhyftwmtzjuykhj - 18, var10, 3, 352321535);
      int var11 = (int)Math.round(var10 * var8);
      if (var11 > 0) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.x + 12, this.y + this.bhfuvhyftwmtzjuykhj - 18, var11, 3, bxlrbwggitbjmynjyzm.accent());
      }

      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var1, this.x + 10 + var11, this.y + this.bhfuvhyftwmtzjuykhj - 22, 4, 11, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
      );
   }

   private void bgwhwihbukxgcmfkmlw(class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7) {
      boolean var8 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var6, var7, var4, this.y + 7, var5, 18);
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         var4,
         this.y + 7,
         var5,
         18,
         4,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts,
         var8 ? bxlrbwggitbjmynjyzm.accent() : 352321535
      );
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1, var2, var3, var4, var5, this.y + 12, var8 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
      );
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else {
         long var4 = System.nanoTime();
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 164, this.y + 7, 42, 18)) {
            this.bmcoukcbjjexkbkxzxm = !this.bmcoukcbjjexkbkxzxm;
            this.bevqeofftskmtooegdf.bpsbszsfilaibrjmqxe(var4);
            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 50, this.y + 7, 42, 18)) {
            this.bevqeofftskmtooegdf.bskzrjfcvtzugwlbewp(var4);
            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + this.bwubobsbbfussgcskut - 116, this.y + 7, 60, 18)) {
            this.bevqeofftskmtooegdf.bpsbszsfilaibrjmqxe(var4);
            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x + 8, this.y + this.bhfuvhyftwmtzjuykhj - 25, this.bwubobsbbfussgcskut - 16, 18)) {
            this.bfxqezogxjgsojjjzvw(var1, var4);
            return true;
         } else {
            return false;
         }
      }
   }

   private void bfxqezogxjgsojjjzvw(int var1, long var2) {
      this.bevqeofftskmtooegdf.bkctflqpmnptkckehdv((var1 - this.x - 12.0) / Math.max(1, this.bwubobsbbfussgcskut - 24), var2);
   }

   @Override
   public void bgwhohbsujpuiemlvcw(int var1, int var2) {
      if (this.bevqeofftskmtooegdf.bpkhrvsgfxtouajpguu()) {
         this.bfxqezogxjgsojjjzvw(var1, System.nanoTime());
      }
   }

   @Override
   public void bjuvotlyyzjjymyspgr() {
      this.bevqeofftskmtooegdf.bekojfbgwtaepmklxhk();
   }
}
