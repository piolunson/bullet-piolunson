package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bgwhohbsujpuiemlvcw;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bxmdowyeecwedtuyzil;
import net.minecraft.class_327;
import net.minecraft.class_332;

final class bhchzcpptyvoksmewkr {
   static final int byuqxnggoooyckihsoc = 166;
   private static final int boagyhagowxzkyxnxht = 10;
   private static final int bsvrcyyfbisdyazhamd = 146;
   private static final int bbnaqdpphxrocbhaadn = 100;
   private static final int bsqfpnrjugrivnabady = 246;
   private static final int bmhnlbtfuxtbrmxxrsk = 28;
   private static final int bakftgfnniipofjqinb = -856587;
   private static final int byzenpebfxkmkocoprb = -4476223;
   private final com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw bxroeibfuoeqliuuhtz;
   private final int[] bavvlvaybcforywgrat = new int[]{-15527658, -13349377, -15277201, -6330, -48823, -7612166, -5545729, -10132774, -46203};
   private bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw bwatakivujhnbbqjedf;
   private bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx brrucfadneryygzrjji;
   private boolean bogvifmascrlfbtjbvx;
   private float bpeouueyossqmmlavys;
   private float bpfhwnxvntiwtqkaxou;
   private float bvavwznwdtyeencniaa;
   private int x;
   private int y;
   private bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv bwrdrvhbemrepocheor;

   bhchzcpptyvoksmewkr(com.bulletclient.client.module.modules.render.bprnrggxkjavxdbroxw var1) {
      this.bxroeibfuoeqliuuhtz = var1;
   }

   void bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var1, bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var2) {
      this.bwatakivujhnbbqjedf = var1;
      this.brrucfadneryygzrjji = var2;
      this.bogvifmascrlfbtjbvx = false;
      this.bwrdrvhbemrepocheor = null;
      this.bgzajyietucivxcqkjt();
   }

   boolean bvupntqbdptekuledig() {
      return this.brrucfadneryygzrjji != null;
   }

   void close() {
      this.brrucfadneryygzrjji = null;
      this.bwrdrvhbemrepocheor = null;
   }

   void bekojfbgwtaepmklxhk() {
      this.bwrdrvhbemrepocheor = null;
   }

   boolean bzdomlhvsucyhiwwiln() {
      return this.bwrdrvhbemrepocheor != null;
   }

   int height() {
      if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME) {
         return 389;
      } else if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME) {
         return 347;
      } else {
         return this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH ? 332 : 279;
      }
   }

   void bmwotcneisoiblmrzis(int var1, int var2) {
      this.x = var1;
      this.y = var2;
   }

   boolean contains(int var1, int var2) {
      return this.bvupntqbdptekuledig() && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, 166, this.height());
   }

   private bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm bfitqxakzgaocxkrafc() {
      return this.bxroeibfuoeqliuuhtz.bdaglgwmuxvjbbxzfsk().bsxubcxqdnuuobulofm(this.bwatakivujhnbbqjedf);
   }

   private bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw bcdbwvowpwbfoawlvcs() {
      return this.bfitqxakzgaocxkrafc().benumylyzzmtucdkghr(this.brrucfadneryygzrjji);
   }

   private com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx color() {
      return this.bogvifmascrlfbtjbvx ? this.bfitqxakzgaocxkrafc().boydvgwesphvxfzbnzq() : this.bcdbwvowpwbfoawlvcs().tint();
   }

   private com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq opacity() {
      return this.bogvifmascrlfbtjbvx ? this.bfitqxakzgaocxkrafc().bgunqpefsatwjsyaxyg() : this.bcdbwvowpwbfoawlvcs().opacity();
   }

   private void bgzajyietucivxcqkjt() {
      int var1 = switch (this.brrucfadneryygzrjji) {
         case FRAME -> this.bxroeibfuoeqliuuhtz.bkctflqpmnptkckehdv(6.2, 1.0F, "Box");
         case HEALTH -> bxlrbwggitbjmynjyzm.accent();
         case ARMOR -> -658948;
         default -> -1;
      };
      float[] var2 = bgwhohbsujpuiemlvcw.bxespupezflugvkonkt(
         this.bogvifmascrlfbtjbvx ? bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.color()) : this.bcdbwvowpwbfoawlvcs().color(var1, 1.0F)
      );
      this.bpeouueyossqmmlavys = var2[0];
      this.bpfhwnxvntiwtqkaxou = var2[1];
      this.bvavwznwdtyeencniaa = var2[2];
   }

   void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      if (this.bvupntqbdptekuledig()) {
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, this.x, this.y, 166, this.height(), 10, 1744830464);
         bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
            var1, this.x, this.y, 166, this.height(), bxlrbwggitbjmynjyzm.bwktssblxjidiusrrdb, bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo
         );
         int var5 = this.x + 10;
         int var6 = this.y + 12;

         for (int var7 = 0; var7 < 100; var7++) {
            int var8 = byjelzpbojcrbjcccwc(var7, 100, 7);
            float var9 = 1.0F - var7 / 99.0F;
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1,
               var5 + var8,
               var6 + var7,
               146 - var8 * 2,
               1,
               bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, 1.0F, var9),
               bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, 0.0F, var9)
            );
         }

         bupjcdexpmkvgzzrtxp(var1, var5 + Math.round((1.0F - this.bpfhwnxvntiwtqkaxou) * 145.0F), var6 + Math.round((1.0F - this.bvavwznwdtyeencniaa) * 99.0F));
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Hue", var5, this.y + 122, -4476223);

         for (int var11 = 0; var11 < 6; var11++) {
            int var14 = var11 * 146 / 6;
            int var18 = (var11 + 1) * 146 / 6;
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1,
               var5 + var14,
               this.y + 135,
               var18 - var14,
               15,
               bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(var11 / 6.0F, 1.0F, 1.0F),
               bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq((var11 + 1) / 6.0F, 1.0F, 1.0F)
            );
         }

         bupjcdexpmkvgzzrtxp(var1, var5 + Math.round(this.bpeouueyossqmmlavys * 145.0F), this.y + 142);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, "Opacity", var5, this.y + 158, -4476223);

         for (int var12 = 0; var12 < 2; var12++) {
            for (byte var15 = 0; var15 < 146; var15 += 7) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
                  var1, var5 + var15, this.y + 171 + var12 * 7, Math.min(7, 146 - var15), 7, (var15 / 7 + var12 & 1) == 0 ? -14540761 : -13225670
               );
            }
         }

         int var13 = bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, this.bpfhwnxvntiwtqkaxou, this.bvavwznwdtyeencniaa);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var5, this.y + 171, 146, 14, var13 & 16777215, var13);
         bupjcdexpmkvgzzrtxp(var1, var5 + (int)Math.round(this.opacity().bhjfvyxsgudcgswdbor() * 145.0), this.y + 178);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var5, this.y + 191, 39, 39, 7, var13);

         for (int var16 = 0; var16 < this.bavvlvaybcforywgrat.length; var16++) {
            int var19 = this.x + 57 + var16 % 5 * 21;
            int var10 = this.y + 192 + var16 / 5 * 21;
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var19, var10, 14, 14, 7, this.bavvlvaybcforywgrat[var16]);
         }

         bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(var1, var2, "+", this.x + 141, 14, this.y + 214, -856587);
         if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME) {
            this.bkctflqpmnptkckehdv(var1, var2, 0, "Font", this.bfitqxakzgaocxkrafc().bfejtfwtmldhhbnbouj() + "  ›");
            this.bkctflqpmnptkckehdv(var1, var2, 1, "Format", this.bfitqxakzgaocxkrafc().bfymdghnhfybkvxctqm() + "  ›");
            this.bkctflqpmnptkckehdv(var1, var2, 2, "Background", this.bfitqxakzgaocxkrafc().brbxjsycimscrplzccr());
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1, this.x + 104, this.y + 246 + 56 + 5, 14, 12, 3, bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bfitqxakzgaocxkrafc().boydvgwesphvxfzbnzq())
            );
            this.bkctflqpmnptkckehdv(var1, var2, 3, "Draw Avatar", this.bfitqxakzgaocxkrafc().biitcyrefznlujeymqq());
            this.bkctflqpmnptkckehdv(var1, var2, 4, "Hide Original", this.bfitqxakzgaocxkrafc().bfxdbajhgtvowinbjtr());
         } else {
            this.bkctflqpmnptkckehdv(var1, var2, 0, "Style", (this.bcdbwvowpwbfoawlvcs().palette().bzasaihdbjxonxhsoky("Theme") ? "Theme" : "Solid") + "  ›");
            if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME) {
               this.bkctflqpmnptkckehdv(var1, var2, 1, "Box Style", this.bxroeibfuoeqliuuhtz.btejupasbixlvxxuvxs() + "  ›");
               this.bkctflqpmnptkckehdv(var1, var2, 2, "Rounding", Math.round(this.bfitqxakzgaocxkrafc().radius() * 100.0F / 30.0F) + "%");
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var5, this.y + 330, 146, 3, 1, -13028547);
               int var17 = Math.round(146 * this.bfitqxakzgaocxkrafc().radius() / 30.0F);
               if (var17 > 0) {
                  bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var5, this.y + 330, var17, 3, 1, bxlrbwggitbjmynjyzm.accent());
               }

               bupjcdexpmkvgzzrtxp(var1, var5 + var17, this.y + 331);
            } else if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH) {
               this.bkctflqpmnptkckehdv(var1, var2, 1, "Position", this.bxroeibfuoeqliuuhtz.bkctflqpmnptkckehdv(this.bwatakivujhnbbqjedf) + "  ›");
               this.bkctflqpmnptkckehdv(var1, var2, 2, "Value", this.bfitqxakzgaocxkrafc().bfnutuajeiqmrkjlxpo());
            }
         }
      }
   }

   private static int byjelzpbojcrbjcccwc(int var0, int var1, int var2) {
      int var3 = Math.min(var0, var1 - var0 - 1);
      if (var3 >= var2) {
         return 0;
      } else {
         double var4 = var2 - var3 - 0.5;
         return (int)Math.ceil(var2 - Math.sqrt(var2 * var2 - var4 * var4));
      }
   }

   private static void bupjcdexpmkvgzzrtxp(class_332 var0, int var1, int var2) {
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var0, var1 - 5, var2 - 5, 11, 11, 5, -132097);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, String var4, String var5) {
      int var6 = this.y + 246 + var3 * 28;
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, var4, this.x + 12, var6 + 7, -856587);
      bvkwmhzeisgjkjysjrl.bqvfnbleutdmpguxhqn(var1, var2, var5, this.x + 166 - 12, var6 + 7, -4476223);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, String var4, boolean var5) {
      this.bkctflqpmnptkckehdv(var1, var2, var3, var4, "");
      int var6 = this.y + 246 + var3 * 28 + 6;
      int var7 = this.x + 166 - 36;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var7, var6, 24, 11, 5, var5 ? bxlrbwggitbjmynjyzm.accent() : -13028547);
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var7 + (var5 ? 14 : 2), var6 + 2, 7, 7, 3, -856587);
   }

   boolean bygcbzhhqfasvdhrspw(int var1, int var2, int var3) {
      if (!this.contains(var1, var2)) {
         return false;
      } else if (var3 != 0) {
         return true;
      } else {
         int var4 = var2 - this.y;
         if (var4 >= 12 && var4 < 112) {
            this.bwrdrvhbemrepocheor = bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.SATURATION;
         } else if (var4 >= 133 && var4 < 151) {
            this.bwrdrvhbemrepocheor = bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.HUE;
         } else if (var4 >= 169 && var4 < 189) {
            this.bwrdrvhbemrepocheor = bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.OPACITY;
         } else if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME && var4 >= 325 && var4 < 342) {
            this.bwrdrvhbemrepocheor = bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.ROUNDNESS;
         }

         if (this.bwrdrvhbemrepocheor != null) {
            this.bxroeibfuoeqliuuhtz.btduwmbnwoezimthojt();
            this.bxdxajmsfkjpujdopoo(var1, var2);
            return true;
         } else if (var4 >= 190 && var4 < 231 && var1 >= this.x + 57) {
            int var7 = Math.min(4, (var1 - this.x - 57) / 21);
            int var6 = var7 + (var4 >= 211 ? 5 : 0);
            if (var6 < this.bavvlvaybcforywgrat.length) {
               this.bmwlpdkoghfgobfipdi(this.bavvlvaybcforywgrat[var6]);
               this.bgzajyietucivxcqkjt();
               this.bxroeibfuoeqliuuhtz.btduwmbnwoezimthojt();
            } else {
               System.arraycopy(this.bavvlvaybcforywgrat, 6, this.bavvlvaybcforywgrat, 5, 3);
               this.bavvlvaybcforywgrat[8] = bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(
                  this.bpeouueyossqmmlavys, this.bpfhwnxvntiwtqkaxou, this.bvavwznwdtyeencniaa
               );
            }

            return true;
         } else {
            int var5 = (var4 - 246) / 28;
            if (var4 < 246) {
               return true;
            } else {
               if (var5
                  < (
                     this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME
                        ? 5
                        : (
                           this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME
                              ? 2
                              : (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH ? 3 : 1)
                        )
                  )) {
                  this.bxroeibfuoeqliuuhtz.btduwmbnwoezimthojt();
               }

               if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME) {
                  switch (var5) {
                     case 0:
                        this.bfitqxakzgaocxkrafc().bposufbwkfhmxnxgkkz();
                        break;
                     case 1:
                        this.bfitqxakzgaocxkrafc().bfqukfhlibgxxyqnnrw();
                        break;
                     case 2:
                        if (var1 >= this.x + 99 && var1 < this.x + 123) {
                           if (!this.bfitqxakzgaocxkrafc().brbxjsycimscrplzccr()) {
                              this.bfitqxakzgaocxkrafc().bgteajzhhvieipdsswi();
                           }

                           this.bogvifmascrlfbtjbvx = !this.bogvifmascrlfbtjbvx;
                           this.bgzajyietucivxcqkjt();
                        } else {
                           this.bfitqxakzgaocxkrafc().bgteajzhhvieipdsswi();
                        }
                        break;
                     case 3:
                        this.bfitqxakzgaocxkrafc().bxbtyramwyxmvlmwllh();
                        break;
                     case 4:
                        this.bfitqxakzgaocxkrafc().bqtoadcmjhdkvznmhzl();
                  }
               } else if (var5 == 0) {
                  if (this.bcdbwvowpwbfoawlvcs().palette().bzasaihdbjxonxhsoky("Theme")) {
                     this.bmwlpdkoghfgobfipdi(bxlrbwggitbjmynjyzm.accent());
                  } else {
                     this.bcdbwvowpwbfoawlvcs().palette().bxlrbwggitbjmynjyzm("Theme");
                     this.bgzajyietucivxcqkjt();
                  }
               } else if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.FRAME && var5 == 1) {
                  this.bxroeibfuoeqliuuhtz.bhystmpyjlfkuxhafng();
               } else if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH && var5 == 1) {
                  this.bxroeibfuoeqliuuhtz.benumylyzzmtucdkghr(this.bwatakivujhnbbqjedf);
               } else if (this.brrucfadneryygzrjji == bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH && var5 == 2) {
                  this.bfitqxakzgaocxkrafc().bujuulysnwpvgiznhxq();
               }

               return true;
            }
         }
      }
   }

   void bxdxajmsfkjpujdopoo(int var1, int var2) {
      if (this.bwrdrvhbemrepocheor != null && this.bvupntqbdptekuledig()) {
         float var3 = bgwhohbsujpuiemlvcw.bhvdvppnlbjgaonttre(var1, this.x + 10, 146);
         switch (this.bwrdrvhbemrepocheor) {
            case SATURATION:
               this.bpfhwnxvntiwtqkaxou = 1.0F - var3;
               this.bvavwznwdtyeencniaa = 1.0F - bgwhohbsujpuiemlvcw.bhvdvppnlbjgaonttre(var2, this.y + 12, 100);
               this.bmwlpdkoghfgobfipdi(bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, this.bpfhwnxvntiwtqkaxou, this.bvavwznwdtyeencniaa));
               break;
            case HUE:
               this.bpeouueyossqmmlavys = var3;
               this.bmwlpdkoghfgobfipdi(bgwhohbsujpuiemlvcw.brtrqdjaojhkiehriqq(this.bpeouueyossqmmlavys, this.bpfhwnxvntiwtqkaxou, this.bvavwznwdtyeencniaa));
               break;
            case OPACITY:
               this.opacity().bvgzgwrclrwtmyyzdmz(var3);
               break;
            case ROUNDNESS:
               this.bfitqxakzgaocxkrafc().beoczkrztkeqinsydnn(Math.round(var3 * 30.0F));
         }
      }
   }

   private void bmwlpdkoghfgobfipdi(int var1) {
      com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var2 = this.color();
      var2.bsxubcxqdnuuobulofm((var1 >> 16 & 0xFF) / 255.0F);
      var2.bgwhwihbukxgcmfkmlw((var1 >> 8 & 0xFF) / 255.0F);
      var2.brtrqdjaojhkiehriqq((var1 & 0xFF) / 255.0F);
      if (!this.bogvifmascrlfbtjbvx) {
         this.bcdbwvowpwbfoawlvcs().palette().bxlrbwggitbjmynjyzm("Custom");
      }
   }

   private static enum bkctflqpmnptkckehdv {
      SATURATION,
      HUE,
      OPACITY,
      ROUNDNESS;
   }
}
