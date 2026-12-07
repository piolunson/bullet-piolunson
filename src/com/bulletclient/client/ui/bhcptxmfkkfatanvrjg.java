package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import com.bulletclient.client.util.brnzslnirpznmwvrbev;
import com.bulletclient.client.util.brqxymwzqqbcxguwrbl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class bhcptxmfkkfatanvrjg extends class_437 implements bqvfnbleutdmpguxhqn {
   private final class_437 bbvlfaapcjsamsdnmmg;
   private final com.bulletclient.client.module.bvvjsfohvxmiundfxqx bhqcoqmyactdcrzwvnd;
   private final com.bulletclient.client.module.setting.bssjifcbliuubueddkh bglzhawotqaofgrkwqz;
   private final List<brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv> byrimunvjmmkrswauok;
   private int boljlhjiimdwikvyhvc;
   private int borgznkespmrufqcuot;
   private int bhgvicztkhmnhcjgncv;
   private int buuidxucwqyvgibijjr;
   private int bjfpudyxvnqhiybrqxr;
   private int bzhwlpgfvogelbgsxkt = -2;
   private List<brqxymwzqqbcxguwrbl> bisbmpjbhmqeqmymopg = List.of();
   private boolean bvogidfektngvqkfjua;
   private boolean bhlxkbrymfstfwakwgh;
   private String baximyspzyldfuwvmab;
   private String bknarefskmyahkdytgb = "One step per press. Escape closes this editor.";

   public bhcptxmfkkfatanvrjg(
      class_437 var1, com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2, com.bulletclient.client.module.setting.bssjifcbliuubueddkh var3
   ) {
      super(class_2561.method_43470("Setting bindings"));
      this.bbvlfaapcjsamsdnmmg = var1;
      this.bhqcoqmyactdcrzwvnd = var2;
      this.bglzhawotqaofgrkwqz = var3;
      this.byrimunvjmmkrswauok = brqxymwzqqbcxguwrbl.actions(var3);
      if (!this.byrimunvjmmkrswauok.isEmpty() && brqxymwzqqbcxguwrbl.resolve(var2.brunfjlqjtmxsooqzzx(), var3.id()) == var3) {
         double var4 = var3 instanceof com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var7
            ? (var7.bkrdhceilmpkebderhj() ? 1.0 : var7.bvfdkggjqddsjbfwtoe())
            : (
               var3 instanceof com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var6
                  ? (var6.bkrdhceilmpkebderhj() ? 1.0 : var6.bvfdkggjqddsjbfwtoe())
                  : 1.0
            );
         this.baximyspzyldfuwvmab = bvkwmhzeisgjkjysjrl.bmxhdmsyyewusypwexs(var4 > 0.0 ? var4 : 0.1);
         if (var3 instanceof com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var8) {
            this.borgznkespmrufqcuot = Math.max(0, Arrays.asList(var8.bvgkcivcsphmfabycgo()).indexOf(var8.bftnhtyrririhlmzfns()));
         }
      } else {
         throw new IllegalArgumentException("Setting cannot be bound unambiguously");
      }
   }

   private int bihneqchoevdngvgbqb() {
      return Math.max(1, Math.min(440, this.field_22789 - 24));
   }

   private int bsbsfgxodnquxoxhplr() {
      return Math.max(1, Math.min(374, this.field_22790 - 24));
   }

   private int left() {
      return (this.field_22789 - this.bihneqchoevdngvgbqb()) / 2;
   }

   private int top() {
      return (this.field_22790 - this.bsbsfgxodnquxoxhplr()) / 2;
   }

   private int bussjtllxefmgtrrmin() {
      return Math.max(1, (this.bsbsfgxodnquxoxhplr() - 194) / 28);
   }

   private int bqrgukopogkdooqzefu() {
      int var1 = this.top() + (this.buuidxucwqyvgibijjr == 1 ? 79 : 109);
      return Math.min(Math.min(6, this.bktzrmjhyxipbkgohbc().size()), Math.max(1, (this.field_22790 - var1 - 8) / 24));
   }

   private brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv action() {
      return (brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv)this.byrimunvjmmkrswauok.get(this.boljlhjiimdwikvyhvc);
   }

   private List<brqxymwzqqbcxguwrbl> rows() {
      return brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd)
         .stream()
         .filter(var1 -> var1.setting().equals(this.bglzhawotqaofgrkwqz.id()))
         .toList();
   }

   private boolean bkctflqpmnptkckehdv(double var1, double var3, int var5, int var6, int var7, int var8) {
      return var1 >= var5 && var1 < var5 + var7 && var3 >= var6 && var3 < var6 + var8;
   }

   private void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, int var7) {
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var2, var2.method_27523(var3, Math.max(1, var6)), var4, var5, var7);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, String var3, int var4, int var5, int var6, boolean var7, int var8, int var9) {
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var4, var5, var6, 24, var7, this.bkctflqpmnptkckehdv(var8, var9, var4, var5, var6, 24));
      this.bfxqezogxjgsojjjzvw(
         var1,
         var2,
         var3,
         var4 + 8,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var5, 24),
         var6 - 16,
         var7 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      this.bbvlfaapcjsamsdnmmg.method_25394(var1, var2, var3, var4);
      var1.method_25294(0, 0, this.field_22789, this.field_22790, bxlrbwggitbjmynjyzm.bojhnlioptmdeivewmd);
      class_327 var5 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(10.5F, this.field_22793);
      int var6 = this.left();
      int var7 = this.top();
      int var8 = this.bihneqchoevdngvgbqb();
      int var9 = this.bsbsfgxodnquxoxhplr();
      bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(var1, var6, var7, var8, var9, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts);
      this.bfxqezogxjgsojjjzvw(
         var1, var5, this.bglzhawotqaofgrkwqz.bbmhjtpwzmcvrguvfwy() + " bindings", var6 + 16, var7 + 14, var8 - 64, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      this.bfxqezogxjgsojjjzvw(
         var1,
         var5,
         com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.bhqcoqmyactdcrzwvnd.bbmhjtpwzmcvrguvfwy()),
         var6 + 16,
         var7 + 31,
         var8 - 64,
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      this.bkctflqpmnptkckehdv(var1, var5, "X", var6 + var8 - 40, var7 + 12, 24, false, var2, var3);
      this.bkctflqpmnptkckehdv(var1, var5, this.action().label(), var6 + 16, var7 + 53, var8 - 32, this.buuidxucwqyvgibijjr == 1, var2, var3);
      if (this.action().bommwdpovazjvazlbxa()) {
         this.bkctflqpmnptkckehdv(
            var1,
            var5,
            "Step: " + this.baximyspzyldfuwvmab + (this.bvogidfektngvqkfjua ? "|" : ""),
            var6 + 16,
            var7 + 83,
            var8 - 32,
            this.bvogidfektngvqkfjua,
            var2,
            var3
         );
      } else if (this.action() == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT) {
         String[] var10 = ((com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)this.bglzhawotqaofgrkwqz).bvgkcivcsphmfabycgo();
         this.bkctflqpmnptkckehdv(
            var1,
            var5,
            var10.length == 0 ? "No modes available" : var10[Math.min(this.borgznkespmrufqcuot, var10.length - 1)],
            var6 + 16,
            var7 + 83,
            var8 - 32,
            this.buuidxucwqyvgibijjr == 2,
            var2,
            var3
         );
      } else {
         this.bfxqezogxjgsojjjzvw(
            var1, var5, "Choose a key below. Existing values stay unchanged.", var6 + 16, var7 + 90, var8 - 32, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }

      this.bkctflqpmnptkckehdv(
         var1,
         var5,
         this.bmrnedzqxyqkpollxku() && this.bzhwlpgfvogelbgsxkt == -1 ? "Press a key...  Esc cancels" : "+ Assign key",
         var6 + 16,
         var7 + 116,
         var8 - 32,
         this.bmrnedzqxyqkpollxku() && this.bzhwlpgfvogelbgsxkt == -1,
         var2,
         var3
      );
      List var17 = this.rows();
      this.bhgvicztkhmnhcjgncv = Math.max(0, Math.min(this.bhgvicztkhmnhcjgncv, Math.max(0, var17.size() - this.bussjtllxefmgtrrmin())));
      String var11 = this.bknarefskmyahkdytgb;

      for (int var12 = this.bhgvicztkhmnhcjgncv; var12 < Math.min(var17.size(), this.bhgvicztkhmnhcjgncv + this.bussjtllxefmgtrrmin()); var12++) {
         brqxymwzqqbcxguwrbl var13 = (brqxymwzqqbcxguwrbl)var17.get(var12);
         int var14 = var7 + 150 + (var12 - this.bhgvicztkhmnhcjgncv) * 28;
         this.bfxqezogxjgsojjjzvw(
            var1,
            var5,
            var13.label(),
            var6 + 16,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var5, var14, 24),
            Math.max(1, var8 - 174),
            bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
         );
         int var15 = brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd).indexOf(var13);
         this.bkctflqpmnptkckehdv(
            var1,
            var5,
            this.bmrnedzqxyqkpollxku() && this.bzhwlpgfvogelbgsxkt == var15 ? "Press key..." : bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(var13.key()),
            var6 + var8 - 150,
            var14,
            100,
            this.bmrnedzqxyqkpollxku() && this.bzhwlpgfvogelbgsxkt == var15,
            var2,
            var3
         );
         this.bkctflqpmnptkckehdv(var1, var5, "X", var6 + var8 - 44, var14, 28, false, var2, var3);
         if (this.bkctflqpmnptkckehdv(var2, var3, var6 + 16, var14, var8 - 32, 24)) {
            String var16 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
               .bkctflqpmnptkckehdv(var13.key(), this.bhqcoqmyactdcrzwvnd, var13);
            var11 = var16.isEmpty() ? "Click the key to rebind. X removes this binding." : var16;
         }
      }

      this.bfxqezogxjgsojjjzvw(
         var1,
         var5,
         var17.isEmpty() ? "No keys assigned to this setting." : var17.size() + " / 10 bindings  |  Scroll for more",
         var6 + 16,
         var7 + var9 - 36,
         var8 - 32,
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
      this.bfxqezogxjgsojjjzvw(var1, var5, var11, var6 + 16, var7 + var9 - 20, var8 - 32, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
      if (this.buuidxucwqyvgibijjr != 0) {
         List var18 = this.bktzrmjhyxipbkgohbc();
         int var19 = var7 + (this.buuidxucwqyvgibijjr == 1 ? 79 : 109);
         int var20 = this.bqrgukopogkdooqzefu();
         this.bjfpudyxvnqhiybrqxr = Math.max(0, Math.min(this.bjfpudyxvnqhiybrqxr, Math.max(0, var18.size() - var20)));
         bvkwmhzeisgjkjysjrl.bssjifcbliuubueddkh(
            var1, var6 + 16, var19, var8 - 32, var20 * 24 + 4, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts, bxlrbwggitbjmynjyzm.boaaqpmhqicitvpglts
         );

         for (int var21 = 0; var21 < var20; var21++) {
            this.bkctflqpmnptkckehdv(
               var1, var5, (String)var18.get(var21 + this.bjfpudyxvnqhiybrqxr), var6 + 18, var19 + 2 + var21 * 24, var8 - 36, false, var2, var3
            );
         }
      }
   }

   private List<String> bktzrmjhyxipbkgohbc() {
      return this.buuidxucwqyvgibijjr == 1
         ? this.byrimunvjmmkrswauok.stream().map(brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv::label).toList()
         : Arrays.asList(((com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)this.bglzhawotqaofgrkwqz).bvgkcivcsphmfabycgo());
   }

   private boolean bvyzndavbvstnrkbgcg() {
      if (this.action() == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT
         && ((com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)this.bglzhawotqaofgrkwqz).bvgkcivcsphmfabycgo().length == 0) {
         this.bknarefskmyahkdytgb = "No modes are available for this setting.";
         return false;
      } else if (!this.action().bommwdpovazjvazlbxa()) {
         return true;
      } else {
         try {
            double var1 = Double.parseDouble(this.baximyspzyldfuwvmab);
            if (Double.isFinite(var1) && var1 > 0.0) {
               return true;
            }
         } catch (NumberFormatException var3) {
         }

         this.bknarefskmyahkdytgb = "Enter a finite step greater than zero.";
         return false;
      }
   }

   private void briqjsvflebwnawlima(int var1) {
      this.buuidxucwqyvgibijjr = 0;
      this.bvogidfektngvqkfjua = false;
      if (brqxymwzqqbcxguwrbl.resolve(this.bhqcoqmyactdcrzwvnd.brunfjlqjtmxsooqzzx(), this.bglzhawotqaofgrkwqz.id()) != this.bglzhawotqaofgrkwqz) {
         this.bknarefskmyahkdytgb = "Setting changed. Reopen its binding editor.";
      } else if (var1 != -1 || this.bvyzndavbvstnrkbgcg()) {
         if (var1 != -1 || this.rows().size() < 10 && brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd).size() < 64) {
            this.bisbmpjbhmqeqmymopg = brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd);
            this.bzhwlpgfvogelbgsxkt = var1;
            this.bknarefskmyahkdytgb = "Press a key. Escape cancels; Delete clears the selected binding.";
         } else {
            this.bknarefskmyahkdytgb = "Binding limit reached. Remove a binding first.";
         }
      }
   }

   @Override
   public boolean bmrnedzqxyqkpollxku() {
      if (this.bzhwlpgfvogelbgsxkt != -2 && !this.bisbmpjbhmqeqmymopg.equals(brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd))) {
         this.bzhwlpgfvogelbgsxkt = -2;
         this.bknarefskmyahkdytgb = "Bindings changed. Select the key again.";
      }

      return this.bzhwlpgfvogelbgsxkt != -2;
   }

   @Override
   public void bsmeqzoihnuefmyjogr(int var1) {
      if (this.bmrnedzqxyqkpollxku()) {
         int var2 = this.bzhwlpgfvogelbgsxkt;
         this.bzhwlpgfvogelbgsxkt = -2;
         if (var1 == 256) {
            this.bknarefskmyahkdytgb = "Binding unchanged.";
         } else if (var1 != 261 && var1 != 259) {
            if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var1)) {
               this.bknarefskmyahkdytgb = "Reserved key. Choose another key.";
            } else {
               ArrayList var3 = new ArrayList(brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd));
               brqxymwzqqbcxguwrbl var4;
               if (var2 >= 0) {
                  brqxymwzqqbcxguwrbl var5 = (brqxymwzqqbcxguwrbl)var3.get(var2);
                  var4 = new brqxymwzqqbcxguwrbl(var5.setting(), var1, var5.action(), var5.value(), var5.amount());
                  var3.set(var2, var4);
               } else {
                  if (!this.bvyzndavbvstnrkbgcg()) {
                     return;
                  }

                  String var7 = this.action() == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT
                     ? ((com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)this.bglzhawotqaofgrkwqz).bvgkcivcsphmfabycgo()[Math.min(
                        this.borgznkespmrufqcuot,
                        ((com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw)this.bglzhawotqaofgrkwqz).bvgkcivcsphmfabycgo().length - 1
                     )]
                     : null;
                  var4 = new brqxymwzqqbcxguwrbl(
                     this.bglzhawotqaofgrkwqz.id(),
                     var1,
                     this.action(),
                     var7,
                     this.action().bommwdpovazjvazlbxa() ? Double.parseDouble(this.baximyspzyldfuwvmab) : 0.0
                  );
                  var3.add(var4);
               }

               try {
                  brnzslnirpznmwvrbev.bvvjsfohvxmiundfxqx(this.bhqcoqmyactdcrzwvnd, var3);
               } catch (IllegalArgumentException var6) {
                  this.bknarefskmyahkdytgb = "This exact action and key are already assigned.";
                  return;
               }

               ConfigManager.save();
               String var8 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkctflqpmnptkckehdv(var1, this.bhqcoqmyactdcrzwvnd, var4);
               this.bknarefskmyahkdytgb = var8.isEmpty() ? "Saved. " + var4.label() + " on " + bdbvqfgrrnlykvtdejv.baoaaiqfpbwpslyxaui(var1) : var8;
            }
         } else {
            if (var2 >= 0) {
               this.buildzptucejjuytrjl(var2);
            } else {
               this.bknarefskmyahkdytgb = "Assignment cancelled.";
            }
         }
      }
   }

   private void buildzptucejjuytrjl(int var1) {
      ArrayList var2 = new ArrayList(brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd));
      if (var1 >= 0 && var1 < var2.size()) {
         var2.remove(var1);
         brnzslnirpznmwvrbev.bvvjsfohvxmiundfxqx(this.bhqcoqmyactdcrzwvnd, var2);
         ConfigManager.save();
         this.bzhwlpgfvogelbgsxkt = -2;
         this.bknarefskmyahkdytgb = "Binding removed. Setting value unchanged.";
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      double var3 = var1.comp_4798();
      double var5 = var1.comp_4799();
      int var7 = var1.method_74245();
      if (this.bmrnedzqxyqkpollxku()) {
         if (!bdbvqfgrrnlykvtdejv.bcbazzibbyehjggodax(var7)) {
            this.bsmeqzoihnuefmyjogr(bdbvqfgrrnlykvtdejv.bnjcsecaoskfwygvasg(var7));
         } else {
            this.bzhwlpgfvogelbgsxkt = -2;
         }

         return true;
      } else if (var7 != 0) {
         return true;
      } else {
         int var8 = this.left();
         int var9 = this.top();
         int var10 = this.bihneqchoevdngvgbqb();
         if (this.buuidxucwqyvgibijjr != 0) {
            List var15 = this.bktzrmjhyxipbkgohbc();
            int var16 = var9 + (this.buuidxucwqyvgibijjr == 1 ? 79 : 109);
            int var17 = (int)((var5 - var16 - 2.0) / 24.0) + this.bjfpudyxvnqhiybrqxr;
            if (this.bkctflqpmnptkckehdv(var3, var5, var8 + 18, var16 + 2, var10 - 36, this.bqrgukopogkdooqzefu() * 24) && var17 < var15.size()) {
               if (this.buuidxucwqyvgibijjr == 1) {
                  this.boljlhjiimdwikvyhvc = var17;
               } else {
                  this.borgznkespmrufqcuot = var17;
               }
            }

            this.buuidxucwqyvgibijjr = 0;
            return true;
         } else {
            this.bvogidfektngvqkfjua = false;
            if (this.bkctflqpmnptkckehdv(var3, var5, var8 + var10 - 40, var9 + 12, 24, 24)) {
               this.method_25419();
               return true;
            } else if (this.bkctflqpmnptkckehdv(var3, var5, var8 + 16, var9 + 53, var10 - 32, 24)) {
               this.buuidxucwqyvgibijjr = 1;
               this.bjfpudyxvnqhiybrqxr = 0;
               return true;
            } else if (this.bkctflqpmnptkckehdv(var3, var5, var8 + 16, var9 + 83, var10 - 32, 24)) {
               if (this.action().bommwdpovazjvazlbxa()) {
                  this.bvogidfektngvqkfjua = true;
                  this.bhlxkbrymfstfwakwgh = true;
               } else if (this.action() == brqxymwzqqbcxguwrbl.bkctflqpmnptkckehdv.SELECT) {
                  this.buuidxucwqyvgibijjr = 2;
                  this.bjfpudyxvnqhiybrqxr = 0;
               }

               return true;
            } else if (this.bkctflqpmnptkckehdv(var3, var5, var8 + 16, var9 + 116, var10 - 32, 24)) {
               this.briqjsvflebwnawlima(-1);
               return true;
            } else {
               List var11 = this.rows();

               for (int var12 = this.bhgvicztkhmnhcjgncv; var12 < Math.min(var11.size(), this.bhgvicztkhmnhcjgncv + this.bussjtllxefmgtrrmin()); var12++) {
                  int var13 = var9 + 150 + (var12 - this.bhgvicztkhmnhcjgncv) * 28;
                  int var14 = brnzslnirpznmwvrbev.bvkwmhzeisgjkjysjrl(this.bhqcoqmyactdcrzwvnd).indexOf(var11.get(var12));
                  if (this.bkctflqpmnptkckehdv(var3, var5, var8 + var10 - 44, var13, 28, 24)) {
                     this.buildzptucejjuytrjl(var14);
                     return true;
                  }

                  if (this.bkctflqpmnptkckehdv(var3, var5, var8 + var10 - 150, var13, 100, 24)) {
                     this.briqjsvflebwnawlima(var14);
                     return true;
                  }
               }

               return true;
            }
         }
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (this.buuidxucwqyvgibijjr != 0) {
         this.bjfpudyxvnqhiybrqxr = Math.max(
            0, Math.min(this.bjfpudyxvnqhiybrqxr - (int)Math.signum(var7), Math.max(0, this.bktzrmjhyxipbkgohbc().size() - this.bqrgukopogkdooqzefu()))
         );
      } else {
         this.bhgvicztkhmnhcjgncv = Math.max(
            0, Math.min(this.bhgvicztkhmnhcjgncv - (int)Math.signum(var7), Math.max(0, this.rows().size() - this.bussjtllxefmgtrrmin()))
         );
      }

      return true;
   }

   public boolean method_25404(class_11908 var1) {
      if (this.bmrnedzqxyqkpollxku()) {
         this.bsmeqzoihnuefmyjogr(var1.comp_4795());
         return true;
      } else if (var1.comp_4795() == 256) {
         if (this.buuidxucwqyvgibijjr != 0) {
            this.buuidxucwqyvgibijjr = 0;
         } else if (this.bvogidfektngvqkfjua) {
            this.bvogidfektngvqkfjua = false;
         } else {
            this.method_25419();
         }

         return true;
      } else {
         if (this.bvogidfektngvqkfjua) {
            if (var1.comp_4795() == 65 && (var1.comp_4797() & 2) != 0) {
               this.bhlxkbrymfstfwakwgh = true;
            }

            if (var1.comp_4795() == 259 || var1.comp_4795() == 261) {
               this.baximyspzyldfuwvmab = !this.bhlxkbrymfstfwakwgh && var1.comp_4795() != 261
                  ? this.baximyspzyldfuwvmab.substring(0, Math.max(0, this.baximyspzyldfuwvmab.length() - 1))
                  : "";
               this.bhlxkbrymfstfwakwgh = false;
            }

            if (var1.comp_4795() == 257 && this.bvyzndavbvstnrkbgcg()) {
               this.bvogidfektngvqkfjua = false;
            }
         }

         return true;
      }
   }

   public boolean method_25400(class_11905 var1) {
      String var2 = var1.method_74226();
      if (this.bvogidfektngvqkfjua && var2.matches("[0-9.eE+\\-]") && (this.bhlxkbrymfstfwakwgh || this.baximyspzyldfuwvmab.length() < 24)) {
         this.baximyspzyldfuwvmab = (this.bhlxkbrymfstfwakwgh ? "" : this.baximyspzyldfuwvmab) + var2;
         this.bhlxkbrymfstfwakwgh = false;
      }

      return true;
   }

   public void method_25419() {
      this.bzhwlpgfvogelbgsxkt = -2;
      class_310.method_1551().method_1507(this.bbvlfaapcjsamsdnmmg);
   }

   public void method_25432() {
      this.bzhwlpgfvogelbgsxkt = -2;
   }

   public boolean method_25421() {
      return false;
   }
}
