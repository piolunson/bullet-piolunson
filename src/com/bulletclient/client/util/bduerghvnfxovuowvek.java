package com.bulletclient.client.util;

import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bduerghvnfxovuowvek {
   private static final double brebnlaywgqgujykvih = 3.0;
   private static final double bnvdxvbxixosgqmldvb = 8.0;
   private static final double bkcebjglzjnvoflfczh = 15.0;
   private static final double bdguhrqgokqfrqnfkmx = 0.25;
   private static final int bmvilecnscewnipoiqu = 100;
   private static final int byazcfduwsbjpzyopav = 40;
   private static final boolean[] bklgtfnshntgybxxrqt = new boolean[100];
   private static final boolean[] bsaupbhmnhgcldlfvbp = new boolean[100];
   private static final boolean[] bwugzihbhmbvqyxfkow = new boolean[100];
   private static final boolean[] balymonaslmdwwocckj = new boolean[100];
   private static final double[] bgxwdduivvaptnmptvx = new double[100];
   private static int bwofivzueqiayqdnxit;
   private static int bopwvzcwtimihherdtb;
   private static final boolean[] bskjpyiohbqqrpzqepi = new boolean[40];
   private static final boolean[] bmstfiuobdqygjltiid = new boolean[40];
   private static final double[] buamrxfdgcxjbpxhfxt = new double[40];
   private static int btrczpzzfqdbpxtuobc;
   private static int btbcikamcwzzycdeelr;
   private static float bfmorpwcjbwseukxhtn = Float.NaN;
   private static float biipmdffkhgpbtbnret = Float.NaN;

   private bduerghvnfxovuowvek() {
   }

   private static boolean active() {
      com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr var0 = com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr.blepuqwyfdsicahylvr();
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.bmlmhdxsnqhlvaycome();
   }

   public static void bkctflqpmnptkckehdv(class_2828 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null) {
         if (var0.method_36172()) {
            bfmorpwcjbwseukxhtn = var0.method_12271(var1.field_1724.method_36454());
            biipmdffkhgpbtbnret = var0.method_12270(var1.field_1724.method_36455());
         }

         if (active() && !Float.isNaN(bfmorpwcjbwseukxhtn)) {
            class_1297 var2 = com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr.blepuqwyfdsicahylvr().bcdiekdqauniittkeyu();
            if (var2 != null) {
               class_243 var3 = var0.method_36171()
                  ? new class_243(var0.method_12269(0.0), var0.method_12268(0.0) + var1.field_1724.method_5751(), var0.method_12274(0.0))
                  : var1.field_1724.method_5836(1.0F);
               class_238 var4 = com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bxqegnymqbwnrqvpjqo(var2);
               class_238 var5 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var2);
               double var6 = benumylyzzmtucdkghr(var5, var3, bfmorpwcjbwseukxhtn, biipmdffkhgpbtbnret);
               int var8 = bwofivzueqiayqdnxit;
               bklgtfnshntgybxxrqt[var8] = benumylyzzmtucdkghr(var4, var3, bfmorpwcjbwseukxhtn, biipmdffkhgpbtbnret) >= 0.0;
               bsaupbhmnhgcldlfvbp[var8] = var6 >= 0.0;
               bwugzihbhmbvqyxfkow[var8] = var6 >= 0.0 && var6 <= 3.0;
               balymonaslmdwwocckj[var8] = var6 >= 0.0 && bkctflqpmnptkckehdv(var3, bfmorpwcjbwseukxhtn, biipmdffkhgpbtbnret, var6);
               bgxwdduivvaptnmptvx[var8] = bvvjsfohvxmiundfxqx(var5, var3, bfmorpwcjbwseukxhtn, biipmdffkhgpbtbnret);
               bwofivzueqiayqdnxit = (bwofivzueqiayqdnxit + 1) % 100;
               if (bopwvzcwtimihherdtb < 100) {
                  bopwvzcwtimihherdtb++;
               }
            }
         }
      }
   }

   public static void bjiyifoxqitfnmmvpoz(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var0 != null && active() && !Float.isNaN(bfmorpwcjbwseukxhtn)) {
         class_243 var2 = var1.field_1724.method_5836(1.0F);
         class_238 var3 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var0);
         double var4 = benumylyzzmtucdkghr(var3, var2, bfmorpwcjbwseukxhtn, biipmdffkhgpbtbnret);
         int var6 = btrczpzzfqdbpxtuobc;
         bskjpyiohbqqrpzqepi[var6] = var4 >= 0.0;
         bmstfiuobdqygjltiid[var6] = var4 >= 0.0 && var4 <= 3.0;
         buamrxfdgcxjbpxhfxt[var6] = bvvjsfohvxmiundfxqx(var3, var2, bfmorpwcjbwseukxhtn, biipmdffkhgpbtbnret);
         btrczpzzfqdbpxtuobc = (btrczpzzfqdbpxtuobc + 1) % 40;
         if (btbcikamcwzzycdeelr < 40) {
            btbcikamcwzzycdeelr++;
         }
      }
   }

   public static void bobwzwehhhdsnmvhjhg() {
      btbcikamcwzzycdeelr = 0;
      btrczpzzfqdbpxtuobc = 0;
      bopwvzcwtimihherdtb = 0;
      bwofivzueqiayqdnxit = 0;
   }

   public static String[] brobsptdkzpbshhcmzu() {
      String var0;
      if (bopwvzcwtimihherdtb == 0) {
         var0 = "Pkts 0";
      } else {
         int var1 = 0;
         int var2 = 0;
         int var3 = 0;
         int var4 = 0;
         double var5 = 0.0;
         double var7 = Double.MAX_VALUE;

         for (int var9 = 0; var9 < bopwvzcwtimihherdtb; var9++) {
            if (bklgtfnshntgybxxrqt[var9]) {
               var1++;
            }

            if (bsaupbhmnhgcldlfvbp[var9]) {
               var2++;
            }

            if (bwugzihbhmbvqyxfkow[var9]) {
               var3++;
            }

            if (balymonaslmdwwocckj[var9]) {
               var4++;
            }

            var5 += bgxwdduivvaptnmptvx[var9];
            var7 = Math.min(var7, bgxwdduivvaptnmptvx[var9]);
         }

         var0 = String.format(
            "Pkts %d  picker %d%%  server %d%%  reach %d%%  clear %d%%  margin avg %.2f min %.2f",
            bopwvzcwtimihherdtb,
            bvkwmhzeisgjkjysjrl(var1, bopwvzcwtimihherdtb),
            bvkwmhzeisgjkjysjrl(var2, bopwvzcwtimihherdtb),
            bvkwmhzeisgjkjysjrl(var3, bopwvzcwtimihherdtb),
            bvkwmhzeisgjkjysjrl(var4, bopwvzcwtimihherdtb),
            var5 / bopwvzcwtimihherdtb,
            var7
         );
      }

      String var10;
      if (btbcikamcwzzycdeelr == 0) {
         var10 = "Attacks 0";
      } else {
         int var11 = 0;
         int var12 = 0;
         double var13 = 0.0;
         double var6 = Double.MAX_VALUE;

         for (int var8 = 0; var8 < btbcikamcwzzycdeelr; var8++) {
            if (bskjpyiohbqqrpzqepi[var8]) {
               var11++;
            }

            if (bmstfiuobdqygjltiid[var8]) {
               var12++;
            }

            var13 += buamrxfdgcxjbpxhfxt[var8];
            var6 = Math.min(var6, buamrxfdgcxjbpxhfxt[var8]);
         }

         var10 = String.format(
            "Attacks %d  server %d%%  reach %d%%  margin avg %.2f min %.2f",
            btbcikamcwzzycdeelr,
            bvkwmhzeisgjkjysjrl(var11, btbcikamcwzzycdeelr),
            bvkwmhzeisgjkjysjrl(var12, btbcikamcwzzycdeelr),
            var13 / btbcikamcwzzycdeelr,
            var6
         );
      }

      return new String[]{var0, var10};
   }

   private static int bvkwmhzeisgjkjysjrl(int var0, int var1) {
      return (int)Math.round(100.0 * var0 / var1);
   }

   public static double benumylyzzmtucdkghr(class_238 var0, class_243 var1, double var2, double var4) {
      if (var0.method_1006(var1)) {
         return 0.0;
      } else {
         class_243 var6 = var1.method_1019(class_243.method_1030((float)var4, (float)var2).method_1021(8.0));
         Optional var7 = var0.method_992(var1, var6);
         return (Double)var7.map(var1::method_1022).orElse(-1.0);
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(class_238 var0, class_243 var1, double var2, double var4) {
      return benumylyzzmtucdkghr(var0, var1, var2, Math.max(-90.0, Math.min(90.0, var4))) >= 0.0;
   }

   private static boolean bkctflqpmnptkckehdv(class_243 var0, double var1, double var3, double var5) {
      class_310 var7 = class_310.method_1551();
      if (var7.field_1687 == null) {
         return true;
      } else {
         class_243 var8 = var0.method_1019(class_243.method_1030((float)var3, (float)var1).method_1021(var5));
         class_3965 var9 = var7.field_1687.method_17742(new class_3959(var0, var8, class_3960.field_17558, class_242.field_1348, var7.field_1724));
         return var9.method_17783() == class_240.field_1333;
      }
   }

   private static double bvvjsfohvxmiundfxqx(class_238 var0, class_243 var1, double var2, double var4) {
      boolean var6 = bfxqezogxjgsojjjzvw(var0, var1, var2, var4);
      double var7 = 15.0;
      double[][] var9 = new double[][]{{1.0, 0.0}, {-1.0, 0.0}, {0.0, 1.0}, {0.0, -1.0}};

      for (double[] var13 : var9) {
         double var14 = 0.0;
         double var16 = -1.0;

         for (double var18 = 0.25; var18 <= 15.0; var18 += 0.25) {
            if (bfxqezogxjgsojjjzvw(var0, var1, var2 + var13[0] * var18, var4 + var13[1] * var18) != var6) {
               var16 = var18;
               break;
            }

            var14 = var18;
         }

         if (!(var16 < 0.0)) {
            double var23 = var16;

            for (int var20 = 0; var20 < 6; var20++) {
               double var21 = (var14 + var23) * 0.5;
               if (bfxqezogxjgsojjjzvw(var0, var1, var2 + var13[0] * var21, var4 + var13[1] * var21) != var6) {
                  var23 = var21;
               } else {
                  var14 = var21;
               }
            }

            var7 = Math.min(var7, var23);
         }
      }

      return var6 ? var7 : -var7;
   }
}
