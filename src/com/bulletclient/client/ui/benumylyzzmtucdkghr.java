package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bisctjrvekexcwnromw;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import com.bulletclient.client.util.bsuarjermwysahufyfd;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class benumylyzzmtucdkghr extends class_437 {
   private static final int bdvrcbkqiikeguvbtel = 252;
   private static final int bkjonmjgaqkoxhplrew = 202;
   private static final int bnyvjtiycjffssnytcw = 17;
   private static final int buuaolwqapgbwxguduu = 26;
   private static final int blbsucgqubrbuvogqcm = 27;
   private static final int bajbmtcpibzhejpolfr = 40;
   private static final int bjxwzkvyisccsvehamu = -658443;
   private static final int bbascpjnkmoxebmtgxc = -5593681;
   private static final int bdlxatpinuwjpndmvar = -13424594;
   private static final int bxficcheoqglubrctbu = -25444;
   private static final int byzeavdiqqtnemsweja = -7807316;
   private final class_437 bbsxoduvkbqcjathcvy;
   private String bqpyznhwlmapahaklew = "";
   private boolean bfvyndxgnslgeatqoin = true;
   private boolean bcncsfjmrbfvahikciq;
   private volatile boolean boszedivspialgvzxad;
   private String bnfiksxhvqhbkefhdec = "";
   private int bnlagczrvfguqkrzeci = -5593681;
   private final long bsmzcpzpochfoowixlx = System.currentTimeMillis();
   private long bdohiemhdonvoxjgmrq = System.currentTimeMillis();

   public benumylyzzmtucdkghr(class_437 var1) {
      super(class_2561.method_43470("Bullet Client - Activate License"));
      this.bbsxoduvkbqcjathcvy = var1;
   }

   private static int bfxqezogxjgsojjjzvw(int var0, float var1) {
      int var2 = (int)((var0 >>> 24 & 0xFF) * Math.max(0.0F, Math.min(1.0F, var1)));
      return var2 << 24 | var0 & 16777215;
   }

   private void bsxubcxqdnuuobulofm(String var1, int var2) {
      this.bnfiksxhvqhbkefhdec = var1;
      this.bnlagczrvfguqkrzeci = var2;
      this.bdohiemhdonvoxjgmrq = System.currentTimeMillis();
   }

   private float bybqzzbkkyavwzlaqkb() {
      return Math.min(1.0F, Math.min(Math.max(1, this.field_22789) / 276.0F, Math.max(1, this.field_22790) / 218.0F));
   }

   private int bwhkeubfxxvlrrnioru() {
      return Math.round(this.field_22789 / this.bybqzzbkkyavwzlaqkb());
   }

   private int contentHeight() {
      return Math.round(this.field_22790 / this.bybqzzbkkyavwzlaqkb());
   }

   private int bazhmtixmgvbojllxhv() {
      return Math.min(252, this.bwhkeubfxxvlrrnioru() - 24);
   }

   private int bikzwwpgzncpchfmber() {
      return (this.bwhkeubfxxvlrrnioru() - this.bazhmtixmgvbojllxhv()) / 2;
   }

   private int bscgsqpmyzgjueteqrl() {
      return (this.contentHeight() - 202) / 2;
   }

   private int bxhmdhavztixobwgvif() {
      return this.bazhmtixmgvbojllxhv() - 34;
   }

   private int bhqxyedlerhskgevlxm() {
      return this.bikzwwpgzncpchfmber() + 17;
   }

   private int btvtbyldkuzunbispdw() {
      return this.bscgsqpmyzgjueteqrl() + 89;
   }

   private int byftnixexxuskznkysx() {
      return this.bhqxyedlerhskgevlxm() + this.bxhmdhavztixobwgvif() - 40 - 4;
   }

   private int blzkfmzlqeayttomlpj() {
      return this.btvtbyldkuzunbispdw() + 26 + 8;
   }

   private boolean btaykxshdwqketntxcm(int var1, int var2) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bhqxyedlerhskgevlxm(), this.btvtbyldkuzunbispdw(), this.bxhmdhavztixobwgvif(), 26);
   }

   private boolean boywqhgueiwfaisthrc(int var1, int var2) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.byftnixexxuskznkysx(), this.btvtbyldkuzunbispdw() + 4, 40, 18);
   }

   private boolean buildzptucejjuytrjl(int var1, int var2) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.bhqxyedlerhskgevlxm(), this.blzkfmzlqeayttomlpj(), this.bxhmdhavztixobwgvif(), 27);
   }

   private static String bkctflqpmnptkckehdv(class_327 var0, String var1, int var2) {
      while (!var1.isEmpty() && var0.method_1727(var1) > var2) {
         var1 = var1.substring(1);
      }

      return var1;
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, String var3, int var4, int var5) {
      for (int var6 = 0; var6 < 2 && !var3.isEmpty(); var6++) {
         String var7 = var2.method_27523(var3, this.bxhmdhavztixobwgvif());
         if (var7.length() < var3.length() && var7.lastIndexOf(32) > 0) {
            var7 = var7.substring(0, var7.lastIndexOf(32));
         }

         if (var7.isEmpty()) {
            return;
         }

         bkctflqpmnptkckehdv(var1, var2, var7, this.bhqxyedlerhskgevlxm(), var4 + var6 * 13, this.bxhmdhavztixobwgvif(), 12, var5);
         var3 = var3.substring(var7.length()).trim();
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6, int var7) {
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var0, var1, var2, var3 + (var5 - var1.method_1727(var2)) / 2, var4, var6, var7);
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      if (this.field_22789 > 0 && this.field_22790 > 0) {
         super.method_25394(var1, var2, var3, var4);
         long var5 = System.currentTimeMillis();
         boolean var7 = bxlrbwggitbjmynjyzm.bpjeeevzcgritffingy();
         float var8 = var7 ? Math.min(1.0F, (float)(var5 - this.bsmzcpzpochfoowixlx) / 240.0F) : 1.0F;
         if (!this.boszedivspialgvzxad) {
            boolean var9 = this.bcncsfjmrbfvahikciq;
            this.bcncsfjmrbfvahikciq = bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf() && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();
            if (var9 && !this.bcncsfjmrbfvahikciq) {
               String var10 = bldjdlxieogqyxwrpra.bxrifyqmlmtsjorjmgs();
               this.bsxubcxqdnuuobulofm(var10.isEmpty() ? "License session expired — reconnect" : var10, -25444);
               this.bfvyndxgnslgeatqoin = true;
            } else if (!var9 && this.bcncsfjmrbfvahikciq) {
               this.bsxubcxqdnuuobulofm("", -5593681);
               this.bfvyndxgnslgeatqoin = false;
            }
         }

         bhvdvppnlbjgaonttre.benumylyzzmtucdkghr(var1, 0, 0, this.field_22789, this.field_22790, -1);
         float var19 = this.bybqzzbkkyavwzlaqkb();
         class_327 var20 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(10.0F, this.field_22793);
         class_327 var11 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(16.0F, this.field_22793);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().scale(var19, var19);
            int var12 = Math.round(var2 / var19);
            int var13 = Math.round(var3 / var19);
            if (this.contentHeight() >= 246) {
               bhvdvppnlbjgaonttre.bvvjsfohvxmiundfxqx(var1, var11, 12, 10);
            }

            this.bkctflqpmnptkckehdv(var1, var11, var20, var8);
            this.bkctflqpmnptkckehdv(var1, var20, var8, this.boywqhgueiwfaisthrc(var12, var13), var5);
            this.bkctflqpmnptkckehdv(var1, var20, var8, this.buildzptucejjuytrjl(var12, var13));
            int var14 = this.blzkfmzlqeayttomlpj() + 27 + 6;
            if (!this.bnfiksxhvqhbkefhdec.isEmpty()) {
               float var15 = var7 ? Math.min(1.0F, (float)(var5 - this.bdohiemhdonvoxjgmrq) / 240.0F) : 1.0F;
               this.bkctflqpmnptkckehdv(var1, var20, this.bnfiksxhvqhbkefhdec, var14, bfxqezogxjgsojjjzvw(this.bnlagczrvfguqkrzeci, var8 * var15));
            } else {
               String var21 = this.bcncsfjmrbfvahikciq ? bldjdlxieogqyxwrpra.biludoigsjffyqemkua() + " remaining" : "";
               if (!this.bcncsfjmrbfvahikciq && !"Not activated".equals(bldjdlxieogqyxwrpra.bxrifyqmlmtsjorjmgs())) {
                  var21 = bldjdlxieogqyxwrpra.bxrifyqmlmtsjorjmgs();
               }

               if (!var21.isEmpty()) {
                  this.bkctflqpmnptkckehdv(var1, var20, var21, var14, bfxqezogxjgsojjjzvw(this.bcncsfjmrbfvahikciq ? -7807316 : -25444, var8));
               }
            }

            this.bkctflqpmnptkckehdv(var1, var20, var8);
         } finally {
            var1.method_51448().popMatrix();
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, class_327 var3, float var4) {
      int var5 = this.bikzwwpgzncpchfmber();
      int var6 = this.bscgsqpmyzgjueteqrl();
      int var7 = this.bazhmtixmgvbojllxhv();
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var5 - 2, var6 + 4, var7 + 4, 202, 17, bfxqezogxjgsojjjzvw(-2080374784, var4));
      bfxqezogxjgsojjjzvw.CARD.bkctflqpmnptkckehdv(var1, var5, var6, var7, 202, var4);
      int var8 = var5 + (var7 - 32) / 2;
      int var9 = var6 + 10;
      bfxqezogxjgsojjjzvw.BADGE.bkctflqpmnptkckehdv(var1, var8, var9, 32, 32, var4);
      brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, var8 + 6, var9 + 6, 20, var4);
      bkctflqpmnptkckehdv(
         var1, var2, this.bcncsfjmrbfvahikciq ? "Bullet is active" : "Activate Bullet", var5, var6 + 43, var7, 18, bfxqezogxjgsojjjzvw(-658443, var4)
      );
      if (!this.bcncsfjmrbfvahikciq) {
         bkctflqpmnptkckehdv(var1, var3, "Use your Bullet account code.", var5, var6 + 62, var7, 10, bfxqezogxjgsojjjzvw(-5593681, var4));
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, float var3, boolean var4, long var5) {
      int var7 = this.bhqxyedlerhskgevlxm();
      int var8 = this.btvtbyldkuzunbispdw();
      int var9 = this.bxhmdhavztixobwgvif();
      boolean var10 = this.bfvyndxgnslgeatqoin && !this.bcncsfjmrbfvahikciq && !this.boszedivspialgvzxad;
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var1, var2, "License code", var7, var8 - 13, 10, bfxqezogxjgsojjjzvw(-5593681, var3));
      (var10 ? bfxqezogxjgsojjjzvw.FIELD_FOCUSED : bfxqezogxjgsojjjzvw.FIELD).bkctflqpmnptkckehdv(var1, var7, var8, var9, 26, var3);
      int var11 = var7 + 13;
      int var12 = this.bcncsfjmrbfvahikciq ? var9 - 26 : this.byftnixexxuskznkysx() - var11 - 8;
      String var13 = bkctflqpmnptkckehdv(var2, this.bqpyznhwlmapahaklew, var12);
      String var14 = this.bcncsfjmrbfvahikciq ? "Linked to this device" : (var13.isEmpty() ? "Enter your code" : var13);
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(
         var1, var2, var14, var11, var8, 26, bfxqezogxjgsojjjzvw(!this.bcncsfjmrbfvahikciq && var13.isEmpty() ? -5593681 : -658443, var3)
      );
      if (!this.bcncsfjmrbfvahikciq) {
         (var4 && !this.boszedivspialgvzxad ? bfxqezogxjgsojjjzvw.PASTE_HOVER : bfxqezogxjgsojjjzvw.PASTE)
            .bkctflqpmnptkckehdv(var1, this.byftnixexxuskznkysx(), var8 + 4, 40, 18, var3);
         bkctflqpmnptkckehdv(
            var1, var2, "Paste", this.byftnixexxuskznkysx(), var8 + 4, 40, 18, bfxqezogxjgsojjjzvw(this.boszedivspialgvzxad ? -5593681 : -658443, var3)
         );
      }

      if (var10 && var5 / 500L % 2L == 0L) {
         int var15 = var13.isEmpty() ? var11 - 3 : var11 + var2.method_1727(var13) + 1;
         var1.method_25294(var15, var8 + 8, var15 + 1, var8 + 26 - 8, bfxqezogxjgsojjjzvw(-1623224, var3));
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, float var3, boolean var4) {
      int var5 = this.bhqxyedlerhskgevlxm();
      int var6 = this.blzkfmzlqeayttomlpj();
      int var7 = this.bxhmdhavztixobwgvif();
      bfxqezogxjgsojjjzvw var8 = this.boszedivspialgvzxad
         ? bfxqezogxjgsojjjzvw.ACTION_BUSY
         : (var4 ? bfxqezogxjgsojjjzvw.ACTION_HOVER : bfxqezogxjgsojjjzvw.ACTION);
      var8.bkctflqpmnptkckehdv(var1, var5, var6, var7, 27, var3);
      String var9 = this.bcncsfjmrbfvahikciq ? "Continue" : (this.boszedivspialgvzxad ? "Checking..." : "Activate");
      bkctflqpmnptkckehdv(var1, var2, var9, var5, var6, var7, 27, bfxqezogxjgsojjjzvw(this.boszedivspialgvzxad ? -5593681 : -658443, var3));
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, float var3) {
      int var4 = this.bhqxyedlerhskgevlxm();
      int var5 = this.bxhmdhavztixobwgvif();
      int var6 = this.bscgsqpmyzgjueteqrl() + 202 - 20;
      String var7 = "Esc to close";
      int var8 = var4 + var5 - var2.method_1727(var7);
      String var9 = var2.method_27523("Device " + bldjdlxieogqyxwrpra.bvhfpbexaazoswqnvon(), var8 - var4 - 8);
      var1.method_25294(var4, var6 - 4, var4 + var5, var6 - 3, bfxqezogxjgsojjjzvw(-13424594, var3));
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var1, var2, var9, var4, var6, 12, bfxqezogxjgsojjjzvw(-5593681, var3));
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var1, var2, var7, var8, var6, 12, bfxqezogxjgsojjjzvw(-5593681, var3));
   }

   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (var1.method_74243() && !this.bcncsfjmrbfvahikciq && !this.boszedivspialgvzxad) {
         this.bdmrguircwgjsixhhdg();
         return true;
      } else if (var2 == 256 || var2 == 345) {
         this.blitwegvlznxoevwlhr();
         return true;
      } else if (this.bcncsfjmrbfvahikciq && var2 == 257) {
         this.blitwegvlznxoevwlhr();
         return true;
      } else if (this.bfvyndxgnslgeatqoin && var2 == 257) {
         this.byymbvofsdiaiafxucy();
         return true;
      } else if (this.bfvyndxgnslgeatqoin && !this.boszedivspialgvzxad && !this.bcncsfjmrbfvahikciq && var2 == 259 && !this.bqpyznhwlmapahaklew.isEmpty()) {
         this.bqpyznhwlmapahaklew = this.bqpyznhwlmapahaklew.substring(0, this.bqpyznhwlmapahaklew.length() - 1);
         return true;
      } else {
         return super.method_25404(var1);
      }
   }

   private void bdmrguircwgjsixhhdg() {
      if (this.field_22787 != null) {
         this.bfvyndxgnslgeatqoin = true;
         String var1 = this.field_22787.field_1774.method_1460();
         if (var1 != null && !var1.isBlank()) {
            String var2 = bisctjrvekexcwnromw.bficlnrxisjppaayhil(var1);
            if (var2.isEmpty()) {
               this.bsxubcxqdnuuobulofm("Copy only the activation code.", -25444);
            } else {
               this.bqpyznhwlmapahaklew = var2;
               this.bsxubcxqdnuuobulofm("Code pasted. Select Activate.", -7807316);
            }
         } else {
            this.bsxubcxqdnuuobulofm("Clipboard is empty or unavailable.", -25444);
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (this.bfvyndxgnslgeatqoin && !this.bcncsfjmrbfvahikciq && !this.boszedivspialgvzxad) {
         String var2 = var1.method_74226();
         if (!var2.isEmpty()
            && (Character.isLetterOrDigit(var2.charAt(0)) || var2.charAt(0) == '-' || var2.charAt(0) == '_')
            && this.bqpyznhwlmapahaklew.length() < 128) {
            this.bqpyznhwlmapahaklew = this.bqpyznhwlmapahaklew + var2.charAt(0);
            return true;
         }
      }

      return super.method_25400(var1);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (var1.method_74245() == 0) {
         float var3 = this.bybqzzbkkyavwzlaqkb();
         int var4 = Math.round((float)var1.comp_4798() / var3);
         int var5 = Math.round((float)var1.comp_4799() / var3);
         this.bfvyndxgnslgeatqoin = !this.boszedivspialgvzxad && !this.bcncsfjmrbfvahikciq && this.btaykxshdwqketntxcm(var4, var5);
         if (this.bfvyndxgnslgeatqoin && this.boywqhgueiwfaisthrc(var4, var5)) {
            this.bdmrguircwgjsixhhdg();
            return true;
         }

         if (this.buildzptucejjuytrjl(var4, var5)) {
            if (this.bcncsfjmrbfvahikciq) {
               this.blitwegvlznxoevwlhr();
            } else {
               this.byymbvofsdiaiafxucy();
            }

            return true;
         }
      }

      return super.method_25402(var1, var2);
   }

   private void byymbvofsdiaiafxucy() {
      if (!this.boszedivspialgvzxad) {
         String var1 = this.bqpyznhwlmapahaklew.trim().replace(" ", "");
         if (var1.isEmpty()) {
            this.bsxubcxqdnuuobulofm("Paste the activation code from your Bullet account.", -25444);
         } else {
            this.boszedivspialgvzxad = true;
            this.bsxubcxqdnuuobulofm("Activating...", -7807316);
            bldjdlxieogqyxwrpra.bkctflqpmnptkckehdv(var1, var1x -> {
               if (this.field_22787 != null) {
                  this.field_22787.execute(() -> {
                     this.boszedivspialgvzxad = false;
                     if (!var1x.isEmpty()) {
                        this.bsxubcxqdnuuobulofm(var1x, -25444);
                     } else if (!bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()) {
                        this.bsxubcxqdnuuobulofm("Reconnect to verify your license", -25444);
                     } else {
                        this.bcncsfjmrbfvahikciq = true;
                        ConfigManager.basqxdqdlvrszfjmgxh();
                        this.bsxubcxqdnuuobulofm("Activated! " + bldjdlxieogqyxwrpra.biludoigsjffyqemkua() + " remaining", -7807316);
                        this.bfvyndxgnslgeatqoin = false;
                        new Thread(() -> {
                           try {
                              Thread.sleep(1500L);
                           } catch (Exception var2) {
                           }

                           if (this.field_22787 != null) {
                              this.field_22787.execute(() -> {
                                 if (this.field_22787.field_1755 == this) {
                                    this.blitwegvlznxoevwlhr();
                                 }
                              });
                           }
                        }, "act-close").start();
                     }
                  });
               }
            });
         }
      }
   }

   public void method_25419() {
      this.blitwegvlznxoevwlhr();
   }

   private void blitwegvlznxoevwlhr() {
      if (this.field_22787 != null) {
         boolean var1 = bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf() && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc();
         this.field_22787.method_1507(var1 && this.bbsxoduvkbqcjathcvy != null ? this.bbsxoduvkbqcjathcvy : null);
      }
   }

   public boolean method_25421() {
      return false;
   }
}
