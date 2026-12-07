package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bajokeoqjahhbsxurqe;
import com.bulletclient.client.util.bcpyxyuobgyvcxqhceh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;

public final class bcifyccxyqvmcodcekh extends baujssbvnzajnkdgfwt implements bvvjsfohvxmiundfxqx {
   private static final int beqwudvuxthmrdayfnm = 112;
   private static final int bxbaimnsuacavtdtaym = 8;
   private static final int bbbfmdgzvnoysdhulzh = 8;
   private static final int buafdmjckapbarulxlc = 15;
   private static final String bbnsnczjhxivwdajdfn = "Two columns";
   private static final String bfwkzgpbjsbddhakmzc = "Wide list";
   private static final float bodyhopbhoobjbgfrhn = 0.06F;
   private static int beeujpkybkmdkjsqiro;
   private static int brpncsqtacwjvzxnyur = 2;
   private static String search = "";
   private final bqyxddazzmwxujpdztu bqknsuhxhpowmvnkpaf = new bqyxddazzmwxujpdztu();
   private final bqyxddazzmwxujpdztu bqnmdohexfyqlfrrjng = new bqyxddazzmwxujpdztu();
   private final Map<com.bulletclient.client.module.bvvjsfohvxmiundfxqx, boqdqcsleionnxvtguc> bjlztbrruhgglcuvhry = new HashMap();
   private final Map<com.bulletclient.client.module.bvvjsfohvxmiundfxqx, boqdqcsleionnxvtguc> bouwbdtusnxmjizrbij = new HashMap();
   private final Map<com.bulletclient.client.module.bkctflqpmnptkckehdv, boqdqcsleionnxvtguc> bnndnyqoterylhstrsx = new HashMap();
   private final List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> bbukufyyfctiectngxu = new ArrayList();
   private final boqdqcsleionnxvtguc bwbcrpcgynpjuhhchwo = new boqdqcsleionnxvtguc(0.0F);
   private class_327 bemobrpepxvhshflchq;
   private class_327 bqpbvtemyxjkrfyiblb;
   private class_327 bqrnszhsfvppdqexqyk;
   private biwzzcptwarlwsbpttu bnsdiewkhcchboqpwfx = biwzzcptwarlwsbpttu.CLASSIC;
   private bhlnjkjecynkkuuajfo bcnalsjjnjswumsceck;
   private float bsdabtfcdwuoqwspxus = 1.0F;
   private int x;
   private int y;
   private int bwubobsbbfussgcskut;
   private int bhfuvhyftwmtzjuykhj;
   private int logicalWidth;
   private int bgbzzekdewqwfftsiym;
   private int bhgvicztkhmnhcjgncv;
   private int bzfuhbxvxcpbedbzapc;
   private int bvycwhvxpiwwbhxwolp;
   private float bwukngdxhqtcdiyyjzt;
   private int bydvwjnronmyedhfprf = -1;
   private com.bulletclient.client.module.bvvjsfohvxmiundfxqx bwbjfmgfqxykcdqpruu;

   @Override
   protected void method_25426() {
      this.bnsdiewkhcchboqpwfx = bxlrbwggitbjmynjyzm.bgrsrlhvyxgecxxfslv();
      this.bemobrpepxvhshflchq = bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(9.0F, this.field_22793);
      this.bqpbvtemyxjkrfyiblb = bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(12.0F, this.field_22793);
      this.bqrnszhsfvppdqexqyk = bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(8.0F, this.field_22793);
      this.bcnalsjjnjswumsceck = null;
      this.bwukngdxhqtcdiyyjzt = this.bhgvicztkhmnhcjgncv;
      this.bqknsuhxhpowmvnkpaf.baovcowfjpcojvdwkez();
      this.bqnmdohexfyqlfrrjng.baovcowfjpcojvdwkez();
      this.bydvwjnronmyedhfprf = -1;
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      com.bulletclient.client.ui.component.bduerghvnfxovuowvek.bwbjfmgfqxykcdqpruu = null;
   }

   private int bszckwcugsbsuzhekpq(double var1) {
      return this.bqknsuhxhpowmvnkpaf.bgwhwihbukxgcmfkmlw(var1, this.bsdabtfcdwuoqwspxus, this.logicalWidth * 0.5);
   }

   private int byjelzpbojcrbjcccwc(double var1) {
      return this.bqknsuhxhpowmvnkpaf.brtrqdjaojhkiehriqq(var1, this.bsdabtfcdwuoqwspxus, this.bgbzzekdewqwfftsiym * 0.5);
   }

   private com.bulletclient.client.module.bkctflqpmnptkckehdv bhngyyrzbkcsfwgqvwr() {
      com.bulletclient.client.module.bkctflqpmnptkckehdv[] var1 = com.bulletclient.client.module.bkctflqpmnptkckehdv.bekhfizzszzowbgsven();
      beeujpkybkmdkjsqiro = Math.floorMod(beeujpkybkmdkjsqiro, var1.length);
      return var1[beeujpkybkmdkjsqiro];
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      int var5 = bzasaihdbjxonxhsoky.height() + 8 + 8;
      this.bsdabtfcdwuoqwspxus = bppcmjrmxvophcgjrur.benumylyzzmtucdkghr(
         this.field_22787,
         var1.method_51421(),
         var1.method_51443(),
         this.bnsdiewkhcchboqpwfx.windowWidth + 92 + 16,
         this.bnsdiewkhcchboqpwfx.windowHeight + 42 + 16 + var5
      );
      this.logicalWidth = (int)(var1.method_51421() / this.bsdabtfcdwuoqwspxus);
      this.bgbzzekdewqwfftsiym = (int)(var1.method_51443() / this.bsdabtfcdwuoqwspxus);
      this.bwubobsbbfussgcskut = Math.min(this.bnsdiewkhcchboqpwfx.windowWidth + 312, this.logicalWidth - 16);
      this.bhfuvhyftwmtzjuykhj = Math.min(this.bnsdiewkhcchboqpwfx.windowHeight + 116, this.bgbzzekdewqwfftsiym - var5 - 16);
      this.x = (this.logicalWidth - this.bwubobsbbfussgcskut) / 2;
      this.y = (this.bgbzzekdewqwfftsiym - var5 - this.bhfuvhyftwmtzjuykhj) / 2;
      this.bqknsuhxhpowmvnkpaf.bkqwgsrictoqtiazwbn(false);
      this.bqnmdohexfyqlfrrjng.bkqwgsrictoqtiazwbn(false);
      int var6 = this.bszckwcugsbsuzhekpq(var2);
      int var7 = this.byjelzpbojcrbjcccwc(var3);
      int var8 = bxlrbwggitbjmynjyzm.accent();
      this.bpbchpfjalkkqeeadyu();
      int var9 = this.x + 112 + 14;
      int var10 = this.bwubobsbbfussgcskut - 112 - 28;
      int var11 = this.y + 68;
      int var12 = bylqppvrivjcegolaag.bvzncaqippgtpxglfhg(this.y + this.bhfuvhyftwmtzjuykhj);
      int var13 = Math.max(this.bnsdiewkhcchboqpwfx.windowRow, var12 - 8 - var11);
      this.bcnalsjjnjswumsceck = bhlnjkjecynkkuuajfo.window(this.bnsdiewkhcchboqpwfx, var9, var11, var10 - 4, var13, brpncsqtacwjvzxnyur);
      this.bzfuhbxvxcpbedbzapc = this.bcnalsjjnjswumsceck.maxScroll(this.bbukufyyfctiectngxu.size());
      this.bhgvicztkhmnhcjgncv = Math.clamp(this.bhgvicztkhmnhcjgncv, 0, this.bzfuhbxvxcpbedbzapc);
      this.bwukngdxhqtcdiyyjzt = Math.clamp(this.bwukngdxhqtcdiyyjzt, 0.0F, this.bzfuhbxvxcpbedbzapc);
      this.bwukngdxhqtcdiyyjzt = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(this.bwukngdxhqtcdiyyjzt, this.bhgvicztkhmnhcjgncv, 160.0F);
      float var14 = this.bqnmdohexfyqlfrrjng.bobwzwehhhdsnmvhjhg(0.03F, 0.25F);
      this.bvycwhvxpiwwbhxwolp = Math.round(this.bwukngdxhqtcdiyyjzt - 18.0F * (1.0F - var14));
      if (this.bydvwjnronmyedhfprf < 0) {
         this.bydvwjnronmyedhfprf = Math.max(0, this.bvycwhvxpiwwbhxwolp / this.bcnalsjjnjswumsceck.stride() * this.bcnalsjjnjswumsceck.columns());
      }

      Matrix3x2fStack var15 = var1.method_51448();
      var15.pushMatrix();
      var15.scale(this.bsdabtfcdwuoqwspxus, this.bsdabtfcdwuoqwspxus);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var1,
         0,
         0,
         this.logicalWidth,
         this.bgbzzekdewqwfftsiym,
         bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(this.bqknsuhxhpowmvnkpaf.bobwzwehhhdsnmvhjhg(0.0F, 0.24F), this.bkikcdizjwztqldggtu)
      );
      this.bqknsuhxhpowmvnkpaf.bkctflqpmnptkckehdv(var15, this.logicalWidth * 0.5F, this.bgbzzekdewqwfftsiym * 0.5F);

      try {
         int var16 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc() | 0xFF000000, var8, 0.1F);
         this.bdyoawrbljahdmcyqqi(var1, var8, var16);
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, this.x + 14, this.y + 10, 84, 38, 1.0F);
         this.bvvjsfohvxmiundfxqx(var1, var6, var7, var8);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, this.bqpbvtemyxjkrfyiblb, this.bhngyyrzbkcsfwgqvwr().displayName, var9, this.y + 15, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         int var17 = this.x + this.bwubobsbbfussgcskut - 29;
         int var18 = this.y + 10;
         boolean var19 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var6, var7, var17, var18, 16, 16);
         bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
            var1,
            var17,
            var18,
            16,
            16,
            8,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.botxgrqcogytllcvcrl(), var8, var19 ? 0.17F : 0.0F),
            var16
         );
         bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var1, var17 + 6, var18 + 6, var17 + 10, var18 + 10, -5593681);
         bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var1, var17 + 10, var18 + 6, var17 + 6, var18 + 10, -5593681);
         bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
            var1,
            var9,
            this.y + 37,
            var10,
            22,
            10,
            bvkwmhzeisgjkjysjrl.botxgrqcogytllcvcrl(),
            search.isEmpty() ? var16 : bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var8, 0.6F)
         );
         String var20 = search.isEmpty() ? "Search modules..." : bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(this.bemobrpepxvhshflchq, search, var10 - 19);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.bemobrpepxvhshflchq,
            var20,
            var9 + 9,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(this.bemobrpepxvhshflchq, this.y + 37, 22),
            search.isEmpty() ? -5593681 : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var9, var11, var10, var13);

         try {
            for (int var21 = 0; var21 < this.bbukufyyfctiectngxu.size(); var21++) {
               int var22 = this.bcnalsjjnjswumsceck.cellY(var21, this.bvycwhvxpiwwbhxwolp);
               if (var22 + this.bcnalsjjnjswumsceck.rowHeight() > var11 && var22 < var11 + var13) {
                  float var23 = this.bnfiksxhvqhbkefhdec(var21);
                  if (!(var23 < 0.06F)) {
                     this.bkctflqpmnptkckehdv(
                        var1,
                        (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)this.bbukufyyfctiectngxu.get(var21),
                        this.bcnalsjjnjswumsceck.cellX(var21),
                        var22,
                        this.bcnalsjjnjswumsceck.cellWidth(var21),
                        var6,
                        var7,
                        var8,
                        var16,
                        var23
                     );
                  }
               }
            }
         } finally {
            bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
         }

         if (this.bzfuhbxvxcpbedbzapc > 0) {
            float var32 = (float)var13 / (this.bzfuhbxvxcpbedbzapc + var13);
            int var34 = Math.max(16, (int)(var13 * var32));
            int var36 = var11 + Math.round((var13 - var34) * this.bwukngdxhqtcdiyyjzt / this.bzfuhbxvxcpbedbzapc);
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var9 + var10 - 2, var36, 2, var34, 1, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var8, 0.7F));
         }

         if (this.bbukufyyfctiectngxu.isEmpty()) {
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.bemobrpepxvhshflchq, "No matching modules", var9 + 8, var11 + 12, -5593681);
         }

         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var9, var12 - 4, var10, 1, var16);
         String var33 = this.bwbjfmgfqxykcdqpruu == null ? "Right click to configure" : "Press a key or Delete to clear";
         int var35 = bylqppvrivjcegolaag.bmpfzqxlgwzkovccidr(this.x + this.bwubobsbbfussgcskut) - var9 - 8;
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.bemobrpepxvhshflchq,
            bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(this.bemobrpepxvhshflchq, var33, var35),
            var9,
            this.y + this.bhfuvhyftwmtzjuykhj - 17,
            -5593681
         );
         bylqppvrivjcegolaag.bsxubcxqdnuuobulofm(
            var1, this.bemobrpepxvhshflchq, this.x + this.bwubobsbbfussgcskut, this.y + this.bhfuvhyftwmtzjuykhj, var6, var7
         );
         String var37 = "Menu: " + bajokeoqjahhbsxurqe.bvcrqbtnfivqwvjnrtb();
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.bemobrpepxvhshflchq,
            var37,
            this.x + 12,
            this.y + this.bhfuvhyftwmtzjuykhj - 17,
            bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd() ? var8 : -5593681
         );
         bzasaihdbjxonxhsoky.benumylyzzmtucdkghr(var1, this.bemobrpepxvhshflchq, this.bgbzzekdewqwfftsiym, var6, var7, true);
         this.bqvfnbleutdmpguxhqn(var1, var6, var7, var8, var16);
      } finally {
         var15.popMatrix();
      }
   }

   private void bdyoawrbljahdmcyqqi(class_332 var1, int var2, int var3) {
      int var4 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-16119282, bxlrbwggitbjmynjyzm.bolrjnocnzxfxqddgpu | 0xFF000000, 0.52F);
      int var5 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var4, var2, 0.065F);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 9, 1744830464, 15);
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 15, var4);
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, this.x + 1, this.y + 1, 111, this.bhfuvhyftwmtzjuykhj - 2);

      try {
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, this.x + 1, this.y + 1, this.bwubobsbbfussgcskut - 2, this.bhfuvhyftwmtzjuykhj - 2, 14, var5);
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      bhvdvppnlbjgaonttre.bfxqezogxjgsojjjzvw(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, var2);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
         var1, this.x + 112, this.y + 1, 1, this.bhfuvhyftwmtzjuykhj - 2, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var3, 0.66F)
      );
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 15, var3);
   }

   private int bysekwmayefgwikzyuu() {
      return bzasaihdbjxonxhsoky.bssjifcbliuubueddkh(this.bemobrpepxvhshflchq) + 8;
   }

   private int bghotiehdzdzpgpihdj() {
      return Math.max(this.bemobrpepxvhshflchq.method_1727("Two columns"), this.bemobrpepxvhshflchq.method_1727("Wide list")) + 20;
   }

   private int bqyxddazzmwxujpdztu(int var1, int var2) {
      int var3 = this.bysekwmayefgwikzyuu();
      int var4 = this.bghotiehdzdzpgpihdj();
      if (!bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, var3, bzasaihdbjxonxhsoky.y(this.bgbzzekdewqwfftsiym), var4 * 2, bzasaihdbjxonxhsoky.height())) {
         return 0;
      } else {
         return var1 < var3 + var4 ? 2 : 1;
      }
   }

   private void bqvfnbleutdmpguxhqn(class_332 var1, int var2, int var3, int var4, int var5) {
      int var6 = this.bysekwmayefgwikzyuu();
      int var7 = bzasaihdbjxonxhsoky.y(this.bgbzzekdewqwfftsiym);
      int var8 = this.bghotiehdzdzpgpihdj();
      int var9 = bzasaihdbjxonxhsoky.height();
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var1, var6, var7, var8 * 2, var9, 7, bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, var5);
      int var10 = this.bqyxddazzmwxujpdztu(var2, var3);

      for (int var11 = 2; var11 >= 1; var11--) {
         int var12 = var6 + (2 - var11) * var8;
         boolean var13 = brpncsqtacwjvzxnyur == var11;
         if (var13 || var10 == var11) {
            int var14 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, var4, var13 ? 0.22F : 0.1F);
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var12 + 3, var7 + 3, var8 - 6, var9 - 6, 5, var14);
         }

         String var15 = var11 == 2 ? "Two columns" : "Wide list";
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.bemobrpepxvhshflchq,
            var15,
            var12 + (var8 - this.bemobrpepxvhshflchq.method_1727(var15)) / 2,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(this.bemobrpepxvhshflchq, var7, var9),
            var13 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : -5593681
         );
      }
   }

   private void bpbchpfjalkkqeeadyu() {
      this.bbukufyyfctiectngxu.clear();

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bkctflqpmnptkckehdv(this.bhngyyrzbkcsfwgqvwr())) {
         if (search.isEmpty()
            || var2.bbmhjtpwzmcvrguvfwy().toLowerCase(Locale.ROOT).contains(search)
            || com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var2.bbmhjtpwzmcvrguvfwy()).toLowerCase(Locale.ROOT).contains(search)
            || var2.btxzuiqqmmlveplkuvt() != null && var2.btxzuiqqmmlveplkuvt().toLowerCase(Locale.ROOT).contains(search)) {
            this.bbukufyyfctiectngxu.add(var2);
         }
      }
   }

   private float bnfiksxhvqhbkefhdec(int var1) {
      int var2 = Math.clamp((var1 - this.bydvwjnronmyedhfprf) / this.bcnalsjjnjswumsceck.columns(), 0, 6);
      return this.bqnmdohexfyqlfrrjng.bobwzwehhhdsnmvhjhg(0.035F + var2 * 0.037F, 0.19F);
   }

   private int boljlrncitutrnbthlr() {
      int var1 = this.bhfuvhyftwmtzjuykhj - 76 - 56;
      return Math.min(27, Math.max(16, var1 / com.bulletclient.client.module.bkctflqpmnptkckehdv.bekhfizzszzowbgsven().length));
   }

   private void bvvjsfohvxmiundfxqx(class_332 var1, int var2, int var3, int var4) {
      com.bulletclient.client.module.bkctflqpmnptkckehdv[] var5 = com.bulletclient.client.module.bkctflqpmnptkckehdv.bekhfizzszzowbgsven();
      int var6 = this.boljlrncitutrnbthlr();
      int var7 = this.y + 56;
      float var8 = beeujpkybkmdkjsqiro * var6;
      float var9 = this.bwbcrpcgynpjuhhchwo.bkctflqpmnptkckehdv(var8, 160L, false);
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
         var1,
         this.x + 7,
         var7 + Math.round(var9),
         98,
         var6 - 3,
         8,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.botxgrqcogytllcvcrl(), var4, 0.23F), 0.94F),
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var4, 0.34F)
      );

      for (int var10 = 0; var10 < var5.length; var10++) {
         int var11 = var7 + var10 * var6;
         boolean var12 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var2, var3, this.x + 7, var11, 98, var6 - 3);
         float var13 = ((boqdqcsleionnxvtguc)this.bnndnyqoterylhstrsx.computeIfAbsent(var5[var10], var0 -> new boqdqcsleionnxvtguc(0.0F)))
            .bkctflqpmnptkckehdv(var10 == beeujpkybkmdkjsqiro ? 1.0F : (var12 ? 0.5F : 0.0F), 160L, false);
         String var14 = var5[var10].displayName;
         bibtpzeosqcslbgzcnv.benumylyzzmtucdkghr(var1, var5[var10], this.x + 12, var11 + (var6 - 14) / 2, 14);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1,
            this.bemobrpepxvhshflchq,
            var14,
            this.x + 34,
            var11 + (var6 - 10) / 2,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-5593681, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao(), var13)
         );
      }

      int var15 = this.y + this.bhfuvhyftwmtzjuykhj - 74;
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.bemobrpepxvhshflchq, "Appearance", this.x + 15, var15 + 5, -5593681);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, this.bemobrpepxvhshflchq, "Profiles", this.x + 15, var15 + 25, -5593681);
   }

   private void bkctflqpmnptkckehdv(
      class_332 var1,
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      float var10
   ) {
      int var11 = this.bcnalsjjnjswumsceck.rowHeight();
      boolean var12 = this.bcnalsjjnjswumsceck.contains(var6, var7) && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var6, var7, var3, var4, var5, var11);
      float var13 = ((boqdqcsleionnxvtguc)this.bouwbdtusnxmjizrbij.computeIfAbsent(var2, var0 -> new boqdqcsleionnxvtguc(0.0F)))
         .bkctflqpmnptkckehdv(var12 ? 1.0F : 0.0F, 145L, false);
      float var14 = ((boqdqcsleionnxvtguc)this.bjlztbrruhgglcuvhry
            .computeIfAbsent(var2, var0 -> new boqdqcsleionnxvtguc(var0.bevhdrdxcaanqqemhim() ? 1.0F : 0.0F)))
         .bkctflqpmnptkckehdv(var2.bevhdrdxcaanqqemhim() ? 1.0F : 0.0F, 170L, false);
      int var15 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.botxgrqcogytllcvcrl(), var8, var13 * 0.1F);
      int var16 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var9, var8, Math.max(var14 * 0.4F, var13 * 0.24F));
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
         var1, var3, var4, var5, var11, 9, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var15, var10 * 0.92F), bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var16, var10)
      );
      int var17 = var3 + var5 - 32;
      int var18 = var4 + 7;
      int var19 = Math.max(0, var17 - var3 - 14);
      String var20 = bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(
         this.bemobrpepxvhshflchq, com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var2.bbmhjtpwzmcvrguvfwy()), var19
      );
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, this.bemobrpepxvhshflchq, var20, var3 + 8, var4 + 7, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao(), var10)
      );
      String var21 = var2.btxzuiqqmmlveplkuvt();
      if (var21 != null && !var21.isBlank()) {
         String var22 = bylqppvrivjcegolaag.bvvjsfohvxmiundfxqx(this.bqrnszhsfvppdqexqyk, var21, var5 - 18);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, this.bqrnszhsfvppdqexqyk, var22, var3 + 8, var4 + 22, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-5593681, var10)
         );
      }

      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
         var1,
         var17,
         var18,
         22,
         12,
         6,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.bjrnfrqvsmpvjlanzfw, bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), var14), var10
         )
      );
      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
         var1,
         var17 + 2 + Math.round(10.0F * var14),
         var18 + 2,
         8,
         8,
         4,
         bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-5593681, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao(), var14), var10)
      );
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      int var3 = this.bszckwcugsbsuzhekpq(var1.comp_4798());
      int var4 = this.byjelzpbojcrbjcccwc(var1.comp_4799());
      if (this.bcnalsjjnjswumsceck == null) {
         return false;
      } else if (var1.method_74245() == 0 && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 29, this.y + 10, 16, 16)) {
         this.method_25419();
         return true;
      } else {
         int var5 = this.bqyxddazzmwxujpdztu(var3, var4);
         if (var1.method_74245() == 0 && var5 != 0) {
            if (brpncsqtacwjvzxnyur != var5) {
               brpncsqtacwjvzxnyur = var5;
               this.bhgvicztkhmnhcjgncv = 0;
               this.bwukngdxhqtcdiyyjzt = 0.0F;
               this.bydvwjnronmyedhfprf = -1;
               this.bqnmdohexfyqlfrrjng.baovcowfjpcojvdwkez();
               this.bcnalsjjnjswumsceck = null;
               bmwotcneisoiblmrzis.tick();
            }

            return true;
         } else if (var1.method_74245() == 0
            && bylqppvrivjcegolaag.bqvfnbleutdmpguxhqn(var3, var4, this.x + this.bwubobsbbfussgcskut, this.y + this.bhfuvhyftwmtzjuykhj)) {
            this.bwbjfmgfqxykcdqpruu = null;
            com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
            bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
            this.field_22787.method_1507(new bsnsgoscledcgljnroo(this));
            return true;
         } else if (var1.method_74245() == 0 && bzasaihdbjxonxhsoky.bkctflqpmnptkckehdv(var3, var4, this.bgbzzekdewqwfftsiym, this.bemobrpepxvhshflchq)) {
            if (bmxhdmsyyewusypwexs.allowed()) {
               bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
               this.field_22787.method_1507(new bvdpwmeksstpuskuqac(this));
            }

            return true;
         } else if (var1.method_74245() == 0 && bzasaihdbjxonxhsoky.benumylyzzmtucdkghr(var3, var4, this.bgbzzekdewqwfftsiym, this.bemobrpepxvhshflchq)) {
            bzasaihdbjxonxhsoky.bedesezgmlntnrpnxzb();
            return true;
         } else {
            int var6 = this.boljlrncitutrnbthlr();
            int var7 = this.y + 56;

            for (int var8 = 0; var8 < com.bulletclient.client.module.bkctflqpmnptkckehdv.bekhfizzszzowbgsven().length; var8++) {
               if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + 7, var7 + var8 * var6, 98, var6 - 3)) {
                  if (beeujpkybkmdkjsqiro != var8) {
                     this.bqnmdohexfyqlfrrjng.baovcowfjpcojvdwkez();
                     this.bydvwjnronmyedhfprf = -1;
                  }

                  beeujpkybkmdkjsqiro = var8;
                  this.bhgvicztkhmnhcjgncv = 0;
                  this.bwukngdxhqtcdiyyjzt = 0.0F;
                  search = "";
                  this.bcnalsjjnjswumsceck = null;
                  bmwotcneisoiblmrzis.tick();
                  return true;
               }
            }

            if (var3 >= this.x && var3 < this.x + 112 && var1.method_74245() == 0) {
               if (var4 >= this.y + this.bhfuvhyftwmtzjuykhj - 25 && var4 < this.y + this.bhfuvhyftwmtzjuykhj) {
                  bajokeoqjahhbsxurqe.bupjcdexpmkvgzzrtxp(this);
                  return true;
               }

               if (var4 >= this.y + this.bhfuvhyftwmtzjuykhj - 56 && var4 < this.y + this.bhfuvhyftwmtzjuykhj - 36) {
                  this.field_22787.method_1507(bsnsgoscledcgljnroo.bvgzgwrclrwtmyyzdmz(this));
                  return true;
               }

               if (var4 >= this.y + this.bhfuvhyftwmtzjuykhj - 76 && var4 < this.y + this.bhfuvhyftwmtzjuykhj - 56) {
                  this.field_22787.method_1507(new bsnsgoscledcgljnroo(this));
                  return true;
               }
            }

            int var10 = this.bcnalsjjnjswumsceck.hit(var3, var4, this.bvycwhvxpiwwbhxwolp, this.bbukufyyfctiectngxu.size());
            if (var10 >= 0 && this.bnfiksxhvqhbkefhdec(var10) >= 0.06F) {
               com.bulletclient.client.module.bvvjsfohvxmiundfxqx var9 = (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)this.bbukufyyfctiectngxu
                  .get(var10);
               if (var1.method_74245() == 1) {
                  bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
                  this.field_22787.method_1507(buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(var9, this));
               } else if (var1.method_74245() == 2) {
                  this.bwbjfmgfqxykcdqpruu = var9;
               } else if (var1.method_74245() == 0) {
                  var9.bcrjzecsrhrdfmjliwi();
                  bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(var9.bevhdrdxcaanqqemhim());
                  ConfigManager.save();
               }

               return true;
            } else {
               return false;
            }
         }
      }
   }

   @Override
   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (bppcmjrmxvophcgjrur.bmmkgxmjvlxlvmqsszn(var7)) {
         return true;
      } else if (this.bcnalsjjnjswumsceck != null && this.bcnalsjjnjswumsceck.contains(this.bszckwcugsbsuzhekpq(var1), this.byjelzpbojcrbjcccwc(var3))) {
         this.bhgvicztkhmnhcjgncv = Math.clamp(this.bhgvicztkhmnhcjgncv - (int)(var7 * this.bcnalsjjnjswumsceck.stride() * 2.0), 0, this.bzfuhbxvxcpbedbzapc);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (bajokeoqjahhbsxurqe.bfbtcioyyxfaftizqqf(var2)) {
         return true;
      } else if (this.bwbjfmgfqxykcdqpruu != null) {
         this.bsmeqzoihnuefmyjogr(var2);
         return true;
      } else if (var2 == 256) {
         if (!search.isEmpty()) {
            search = "";
            this.bhgvicztkhmnhcjgncv = 0;
         } else {
            this.method_25419();
         }

         return true;
      } else if (var2 == 259 && !search.isEmpty()) {
         search = search.substring(0, search.offsetByCodePoints(search.length(), -1));
         this.bhgvicztkhmnhcjgncv = 0;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean method_25400(class_11905 var1) {
      String var2 = var1.method_74226();
      if (!this.bmrnedzqxyqkpollxku() && !var2.isEmpty() && var2.codePointAt(0) >= 32 && search.length() < 64) {
         search = search + var2.toLowerCase(Locale.ROOT);
         this.bhgvicztkhmnhcjgncv = 0;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean bmrnedzqxyqkpollxku() {
      return this.bwbjfmgfqxykcdqpruu != null || bajokeoqjahhbsxurqe.bqelqxkcvprkwmttokd();
   }

   @Override
   public void bsmeqzoihnuefmyjogr(int var1) {
      if (!bajokeoqjahhbsxurqe.bfbtcioyyxfaftizqqf(var1)) {
         if (this.bwbjfmgfqxykcdqpruu != null) {
            if (var1 == 256) {
               this.bwbjfmgfqxykcdqpruu = null;
            } else {
               if (var1 != 259 && var1 != 261) {
                  if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.bqxsflxqfxassmhtdkz(var1)) {
                     return;
                  }

                  this.bwbjfmgfqxykcdqpruu.bxlrbwggitbjmynjyzm(var1);
               } else {
                  this.bwbjfmgfqxykcdqpruu.bxlrbwggitbjmynjyzm(-1);
               }

               this.bwbjfmgfqxykcdqpruu = null;
               ConfigManager.save();
            }
         }
      }
   }

   @Override
   public void method_25419() {
      this.bgwhwihbukxgcmfkmlw(null);
   }

   @Override
   public void bgwhwihbukxgcmfkmlw(class_437 var1) {
      this.bwbjfmgfqxykcdqpruu = null;
      bajokeoqjahhbsxurqe.boewcknyjsrrvspbaed();
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      ConfigManager.save();
      bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
      bygcbzhhqfasvdhrspw.close();
      this.field_22787.method_1507(var1);
   }

   public void method_25432() {
      this.bwbjfmgfqxykcdqpruu = null;
      bajokeoqjahhbsxurqe.boewcknyjsrrvspbaed();
      com.bulletclient.client.ui.component.bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
      ConfigManager.save();
   }

   @Override
   public boolean method_25421() {
      return false;
   }
}
