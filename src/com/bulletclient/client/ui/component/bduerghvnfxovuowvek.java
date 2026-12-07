package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.buyqnnfipfccvsmjvwp;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxanmmhnpahbrczmxmt;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import com.bulletclient.client.util.bsuarjermwysahufyfd;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_3675.class_307;

public class bduerghvnfxovuowvek extends bvgzgwrclrwtmyyzdmz {
   public static com.bulletclient.client.module.bvvjsfohvxmiundfxqx bwbjfmgfqxykcdqpruu;
   private static final int bzecdimkwfxyrazshae = 9;
   private static final String bwidcobnmnkknnpmxif = "...";
   private static final String baiyjyrmnlwcnhiixgm = "...";
   private static final String bmjngnlpgfhqhpjdhms = "-";
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx brboekwuxcpjvabrlgz;
   private float boaracprzduqjjktuid;
   private float bzavdxfexyasaghwkwe;
   private int bighrteslmnnqaisjev;
   private int bdidmvquxuixxixeeed;
   private int bvvbxjudxsknkpufwnd = Integer.MIN_VALUE;
   private String bbcxhykicpzaaxjcpoq = "-";
   private int bthitdwbgxrwykfasja = -1;
   private String bbulonhmzltkjlfexfl = "";
   private class_327 brdmhhskummbxchimsj;

   public bduerghvnfxovuowvek(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1) {
      this.brboekwuxcpjvabrlgz = var1;
   }

   @Override
   public boolean byujcccqxqocacdifvs() {
      return com.bulletclient.client.ui.bssjifcbliuubueddkh.bvyqvzzkmkcvmcmkapj(this.brboekwuxcpjvabrlgz.bbmhjtpwzmcvrguvfwy())
         || com.bulletclient.client.ui.bssjifcbliuubueddkh.bvyqvzzkmkcvmcmkapj(
            com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.brboekwuxcpjvabrlgz.bbmhjtpwzmcvrguvfwy())
         );
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      class_327 var2 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(9.0F, var1);
      int var3 = 10
         + var2.method_1727(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.brboekwuxcpjvabrlgz.bbmhjtpwzmcvrguvfwy()))
         + 5
         + var1.method_1727(this.btrlyikymzvdtcpbxvc())
         + 6
         + 5;
      return Math.max(var3, super.brtrqdjaojhkiehriqq(var1));
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return bxlrbwggitbjmynjyzm.bgrsrlhvyxgecxxfslv().panelRow;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = bxlrbwggitbjmynjyzm.accent();
      boolean var6 = this.brboekwuxcpjvabrlgz.bevhdrdxcaanqqemhim();
      boolean var7 = this.bdratrbhkavtflktchi(var3, var4) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4);
      float var8 = this.bwhkeubfxxvlrrnioru(var7);
      this.boaracprzduqjjktuid = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.boaracprzduqjjktuid, var6 ? 1.0F : 0.0F, 160.0F);
      this.bzavdxfexyasaghwkwe = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.bzavdxfexyasaghwkwe, 0.0F, 260.0F);
      int var9 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(
         bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.3F * this.boaracprzduqjjktuid
      );
      var9 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var9, bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs, 0.68F * var8);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
         var1, this.x + 4, this.y + 2, Math.max(1, this.bwubobsbbfussgcskut - 8), Math.max(1, this.bhfuvhyftwmtzjuykhj - 4), 4, var9
      );
      if (this.bzavdxfexyasaghwkwe > 0.01F) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1,
            this.x + 5,
            this.y + 3,
            Math.max(1, this.bwubobsbbfussgcskut - 10),
            Math.max(1, this.bhfuvhyftwmtzjuykhj - 6),
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var5, 0.22F * this.bzavdxfexyasaghwkwe),
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var5, 0.05F * this.bzavdxfexyasaghwkwe)
         );
      }

      if (this.boaracprzduqjjktuid > 0.01F || this.bzavdxfexyasaghwkwe > 0.01F) {
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var1,
            this.x + 4,
            this.y + 5,
            2,
            Math.max(1, this.bhfuvhyftwmtzjuykhj - 10),
            1,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var5, Math.max(this.boaracprzduqjjktuid, this.bzavdxfexyasaghwkwe))
         );
      }

      boolean var10 = this.brboekwuxcpjvabrlgz.bfyoefwtzwryvbrwncu() != -1 || bwbjfmgfqxykcdqpruu == this.brboekwuxcpjvabrlgz;
      String var11 = this.btrlyikymzvdtcpbxvc();
      int var12 = this.x + this.bwubobsbbfussgcskut - 5;
      this.bdidmvquxuixxixeeed = var2.method_1727(var11) + 6;
      this.bighrteslmnnqaisjev = var12 - this.bdidmvquxuixxixeeed;
      class_327 var13 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(9.0F, var2);
      int var14 = this.x + 10;
      int var15 = var12;
      if (!var10 && !var7) {
         this.bighrteslmnnqaisjev = Integer.MIN_VALUE;
      } else {
         int var16 = this.y + (this.bhfuvhyftwmtzjuykhj - 9) / 2;
         boolean var17 = var7
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bighrteslmnnqaisjev, this.y, this.bdidmvquxuixxixeeed, this.bhfuvhyftwmtzjuykhj);
         int var18 = bwbjfmgfqxykcdqpruu != this.brboekwuxcpjvabrlgz && !var17 ? (this.bvertmkktvzkcnspgry() ? -3384758 : 587202559) : var5;
         bqvdvpmbaqjnapcphxm.bkctflqpmnptkckehdv(
            var1,
            var2,
            this.bighrteslmnnqaisjev,
            var16,
            this.bdidmvquxuixxixeeed,
            9,
            var11,
            452984831,
            var18,
            bwbjfmgfqxykcdqpruu == this.brboekwuxcpjvabrlgz ? var5 : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
         var15 = this.bighrteslmnnqaisjev - 3;
      }

      int var21 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, this.y, this.bhfuvhyftwmtzjuykhj);
      if (var8 > 0.01F) {
         int var22 = var15 - var2.method_1727("...");
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, var2, "...", var22, var21, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), var8)
         );
         var15 = var22 - 3;
      }

      int var23 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, this.boaracprzduqjjktuid),
         bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc,
         var8
      );
      int var24 = var15 - var14;
      if (var24 > 0) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var14 - 1, this.y, var24 + 1, this.bhfuvhyftwmtzjuykhj);
         bsuarjermwysahufyfd.bhchzcpptyvoksmewkr(
            var1,
            var13,
            this.brtrqdjaojhkiehriqq(
               var13,
               com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.brboekwuxcpjvabrlgz.bbmhjtpwzmcvrguvfwy()),
               Math.max(0, var24 - 1)
            ),
            var14,
            var21,
            var23
         );
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      if (var7 && var3 < var15) {
         String var19 = com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bupjcdexpmkvgzzrtxp(this.brboekwuxcpjvabrlgz);
         if (var19 != null && !var19.isEmpty()) {
            bxanmmhnpahbrczmxmt.benumylyzzmtucdkghr(var19, var3, var4);
         }
      }
   }

   private String brtrqdjaojhkiehriqq(class_327 var1, String var2, int var3) {
      if (this.brdmhhskummbxchimsj != var1) {
         this.brdmhhskummbxchimsj = var1;
         this.bthitdwbgxrwykfasja = -1;
      }

      if (var1.method_1727(var2) <= var3) {
         return var2;
      } else if (var3 == this.bthitdwbgxrwykfasja) {
         return this.bbulonhmzltkjlfexfl;
      } else {
         int var4 = var1.method_1727("..");
         StringBuilder var5 = new StringBuilder(var2.length());

         for (int var6 = 0; var6 < var2.length(); var6++) {
            int var7 = var1.method_1727(String.valueOf(var2.charAt(var6)));
            if (var4 + var7 > var3) {
               break;
            }

            var4 += var7;
            var5.append(var2.charAt(var6));
         }

         this.bthitdwbgxrwykfasja = var3;
         this.bbulonhmzltkjlfexfl = var5.append("..").toString();
         return this.bbulonhmzltkjlfexfl;
      }
   }

   private String btrlyikymzvdtcpbxvc() {
      if (bwbjfmgfqxykcdqpruu == this.brboekwuxcpjvabrlgz) {
         return "...";
      } else {
         int var1 = this.brboekwuxcpjvabrlgz.bfyoefwtzwryvbrwncu();
         if (var1 != this.bvvbxjudxsknkpufwnd) {
            this.bvvbxjudxsknkpufwnd = var1;
            this.bbcxhykicpzaaxjcpoq = var1 == -1 ? "-" : bjqlglmjxmipccyptea(var1);
         }

         return this.bbcxhykicpzaaxjcpoq;
      }
   }

   private boolean bvertmkktvzkcnspgry() {
      int var1 = this.brboekwuxcpjvabrlgz.bfyoefwtzwryvbrwncu();
      if (var1 == -1) {
         return false;
      } else {
         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var3 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            if (var3 != this.brboekwuxcpjvabrlgz && var3.bfyoefwtzwryvbrwncu() == var1) {
               return true;
            }
         }

         return false;
      }
   }

   private static String bjqlglmjxmipccyptea(int var0) {
      if (bdbvqfgrrnlykvtdejv.bjderaggywsykvvhajg(var0)) {
         return "M" + (bdbvqfgrrnlykvtdejv.btwockaufchpbzjhfrp(var0) + 1);
      } else {
         String var1 = class_307.field_1668.method_1447(var0).method_27445().getString();
         return var1.length() > 6 ? var1.substring(0, 6) : var1;
      }
   }

   private static boolean boxcxynjbugzzocnzvg() {
      class_1041 var0 = class_310.method_1551().method_22683();
      return class_3675.method_15987(var0, 340) || class_3675.method_15987(var0, 344);
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (this.bighrteslmnnqaisjev != Integer.MIN_VALUE
         && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bighrteslmnnqaisjev - 1, this.y, this.bdidmvquxuixxixeeed + 2, this.bhfuvhyftwmtzjuykhj)) {
         if (var3 == 0 || var3 == 2) {
            bwbjfmgfqxykcdqpruu = bwbjfmgfqxykcdqpruu == this.brboekwuxcpjvabrlgz ? null : this.brboekwuxcpjvabrlgz;
            bmwotcneisoiblmrzis.tick();
         }

         return true;
      } else if (var3 == 0 && boxcxynjbugzzocnzvg()) {
         this.brboekwuxcpjvabrlgz.bxncoqjatpdqxpxgouc(!this.brboekwuxcpjvabrlgz.bpzyyauqciiiyumfkiv());
         return true;
      } else {
         if (var3 == 2) {
            bwbjfmgfqxykcdqpruu = bwbjfmgfqxykcdqpruu == this.brboekwuxcpjvabrlgz ? null : this.brboekwuxcpjvabrlgz;
            bmwotcneisoiblmrzis.tick();
         } else if (var3 == 0) {
            this.brboekwuxcpjvabrlgz.bcrjzecsrhrdfmjliwi();
            this.bzavdxfexyasaghwkwe = 1.0F;
            bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(this.brboekwuxcpjvabrlgz.bevhdrdxcaanqqemhim());
         } else if (var3 == 1) {
            bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
            class_310 var4 = class_310.method_1551();
            var4.method_1507(buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(this.brboekwuxcpjvabrlgz, var4.field_1755));
         }

         return true;
      }
   }
}
