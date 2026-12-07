package com.bulletclient.client.ui.component;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.lwjgl.glfw.GLFW;

public class brdmrfeixepxqautxdi extends bvgzgwrclrwtmyyzdmz {
   private static final int bmuanrabjtsonfltopf = 62;
   private static final int bhwwfxptttcuxvxyunm = 256;
   private static final int bcfsjsdarlpgbszzhla = 257;
   private static final int btrzuaqhesejxjqleov = 259;
   private static final int bcyhihmbunnartwhsne = 335;
   private static final int bwakyydpuomkgthkqjh = 86;
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bovrmoxaroboxwlzrwg;

   public brdmrfeixepxqautxdi(com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr var1) {
      this.bovrmoxaroboxwlzrwg = var1;
   }

   @Override
   protected com.bulletclient.client.module.setting.bssjifcbliuubueddkh baglgqsvrgymlpkjrmm() {
      return this.bovrmoxaroboxwlzrwg;
   }

   @Override
   public int brtrqdjaojhkiehriqq(class_327 var1) {
      return 13 + var1.method_1727(this.bovrmoxaroboxwlzrwg.bbmhjtpwzmcvrguvfwy()) + 8 + 62 + 5;
   }

   @Override
   protected int bjwiiolnicrdwwyuetv() {
      return 12;
   }

   @Override
   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      boolean var5 = this.byyxuzphsgvbsexojtu();
      float var6 = this.bwhkeubfxxvlrrnioru(this.bdratrbhkavtflktchi(var3, var4) && bdluwaykotlusfilabl.bcifyccxyqvmcodcekh(var3, var4));
      if (var6 > 0.01F) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1,
            this.x,
            this.y,
            this.bwubobsbbfussgcskut,
            this.bhfuvhyftwmtzjuykhj,
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd(), 0.4F * var6),
            bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(bxlrbwggitbjmynjyzm.bkhlcytzkpbfgqrczvs, var6)
         );
      }

      int var7 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.y, this.bhfuvhyftwmtzjuykhj);
      int var8 = Math.max(62, (this.bwubobsbbfussgcskut - 10) / 2);
      int var9 = this.x + this.bwubobsbbfussgcskut - 5 - var8;
      int var10 = this.x + 5 + 8;
      int var11 = var9 - 4 - var10;
      if (var11 > 0) {
         bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var10, this.y, var11, this.bhfuvhyftwmtzjuykhj);
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(
            var1,
            var2,
            this.bovrmoxaroboxwlzrwg.bbmhjtpwzmcvrguvfwy(),
            var10,
            var7,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, var6)
         );
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var9, this.y + 1, var8, this.bhfuvhyftwmtzjuykhj - 2, 452984831);
      bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var9, this.y + 1, var8, this.bhfuvhyftwmtzjuykhj - 2, var5 ? bxlrbwggitbjmynjyzm.accent() : 587202559);
      int var12 = var9 + 3;
      int var13 = var8 - 6;
      String var14 = bqvfnbleutdmpguxhqn(var2, this.bovrmoxaroboxwlzrwg.bftnhtyrririhlmzfns(), var13 - (var5 ? 2 : 0));
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var12, this.y + 1, var13, this.bhfuvhyftwmtzjuykhj - 2);
      if (var14.isEmpty() && !var5) {
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, "-", var12, var7, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      } else {
         bvkwmhzeisgjkjysjrl.bvgzgwrclrwtmyyzdmz(var1, var2, var14, var12, var7, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
      }

      if (var5) {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
            var1, var12 + var2.method_1727(var14), this.y + 2, 1, this.bhfuvhyftwmtzjuykhj - 4, bxlrbwggitbjmynjyzm.accent()
         );
      }

      bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
   }

   private static String bqvfnbleutdmpguxhqn(class_327 var0, String var1, int var2) {
      if (var2 > 0 && !var1.isEmpty()) {
         int var3 = 0;

         while (var3 < var1.length() && var0.method_1727(var1.substring(var3)) > var2) {
            var3++;
         }

         return var1.substring(var3);
      } else {
         return "";
      }
   }

   @Override
   protected boolean bylqppvrivjcegolaag(int var1, int var2, int var3) {
      if (var3 == 0) {
         bvgzgwrclrwtmyyzdmz.bkctflqpmnptkckehdv(this);
      }

      return true;
   }

   @Override
   public boolean bcyeaqzclempixplgps(int var1) {
      if (!this.byyxuzphsgvbsexojtu()) {
         return false;
      } else {
         switch (var1) {
            case 86:
               if (bnobzeuyjpgnwdjhgdg()) {
                  this.bhmdkyotdvzqexmpjtb();
               }

               return true;
            case 256:
            case 257:
            case 335:
               bvgzgwrclrwtmyyzdmz.bzsivlwhapknimpxakl();
               return true;
            case 259:
               String var2 = this.bovrmoxaroboxwlzrwg.bftnhtyrririhlmzfns();
               if (!var2.isEmpty()) {
                  this.bovrmoxaroboxwlzrwg.bxlrbwggitbjmynjyzm(var2.substring(0, var2.length() - 1));
               }

               return true;
            default:
               return true;
         }
      }
   }

   @Override
   public boolean bemadpbezbjpanvlflj(String var1) {
      if (this.byyxuzphsgvbsexojtu() && var1 != null && !var1.isEmpty()) {
         StringBuilder var2 = new StringBuilder(this.bovrmoxaroboxwlzrwg.bftnhtyrririhlmzfns());

         for (int var3 = 0; var3 < var1.length() && var2.length() < this.bovrmoxaroboxwlzrwg.bfhbngzmpyblyxhetmu(); var3++) {
            char var4 = var1.charAt(var3);
            if (var4 >= ' ' && var4 != 127) {
               var2.append(var4);
            }
         }

         this.bovrmoxaroboxwlzrwg.bxlrbwggitbjmynjyzm(var2.toString());
         return true;
      } else {
         return false;
      }
   }

   private static boolean bnobzeuyjpgnwdjhgdg() {
      try {
         long var0 = class_310.method_1551().method_22683().method_4490();
         return GLFW.glfwGetKey(var0, 341) == 1 || GLFW.glfwGetKey(var0, 345) == 1;
      } catch (Throwable var2) {
         return false;
      }
   }

   private void bhmdkyotdvzqexmpjtb() {
      try {
         if (!(Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor) instanceof String var2 && !var2.isEmpty())) {
            return;
         }

         StringBuilder var3 = new StringBuilder(this.bovrmoxaroboxwlzrwg.bftnhtyrririhlmzfns());

         for (int var4 = 0; var4 < var2.length() && var3.length() < this.bovrmoxaroboxwlzrwg.bfhbngzmpyblyxhetmu(); var4++) {
            char var5 = var2.charAt(var4);
            if (var5 >= ' ' && var5 != 127) {
               var3.append(var5);
            }
         }

         this.bovrmoxaroboxwlzrwg.bxlrbwggitbjmynjyzm(var3.toString());
      } catch (Throwable var6) {
      }
   }
}
