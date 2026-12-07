package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bhvesgebhwtjecmylww;
import com.bulletclient.client.util.bjabjsvpifxsuivbkzq;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1839;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7833;

public final class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static benumylyzzmtucdkghr bogrmdnlojbsqdsfeos;
   private final bjabjsvpifxsuivbkzq biahlavzouklcxwcetf = new bjabjsvpifxsuivbkzq();
   private int bntpkoxxddkfkykflsx;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxnhflyrbcuxryamtkp = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Preview Action", "Swing", "Swing", "Mine", "Use")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bokbeuzbvumpxaqmhqa = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Animation", "Block Hit", bhvesgebhwtjecmylww.bcrjzecsrhrdfmjliwi(false), "style")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buntrldrmehgvwjswux = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed (%)", "speed", 100.0, 30.0, 600.0, true, 1.0)
   );
   private final benumylyzzmtucdkghr.bkctflqpmnptkckehdv bshffwkrlwbjbgxvwul = new benumylyzzmtucdkghr.bkctflqpmnptkckehdv("Swing", "swing");
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw beichjskpwxeddzygxx = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Animation", "Inherit", bhvesgebhwtjecmylww.bcrjzecsrhrdfmjliwi(true), "mine_style")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bagbqrytmkznmvxzvld = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed (%)", "mine_speed", 100.0, 30.0, 600.0, true, 1.0)
   );
   private final benumylyzzmtucdkghr.bkctflqpmnptkckehdv bcwbxmbrimuaaxfynli = new benumylyzzmtucdkghr.bkctflqpmnptkckehdv("Mine", "mine");
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdjbnstdlcrddgqwqzi = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Animation", "Inherit", bhvesgebhwtjecmylww.bcrjzecsrhrdfmjliwi(true), "use_style")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxvwyfmgxfyvaohrtkw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Speed (%)", "use_speed", 100.0, 30.0, 600.0, true, 1.0)
   );
   private final benumylyzzmtucdkghr.bkctflqpmnptkckehdv bwyayhrelrksiqktvpd = new benumylyzzmtucdkghr.bkctflqpmnptkckehdv("Use", "use");
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bahmeodtcenospdfexi = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animate Off Hand", "off_hand", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bybxguxlqyxdkfozdyz = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Keep Hand Up", "no_equip_dip", false)
   );

   public benumylyzzmtucdkghr() {
      super(
         "Animations",
         "Attack, mining and item-use animations",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bogrmdnlojbsqdsfeos = this;

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 : this.brunfjlqjtmxsooqzzx()) {
         var2.benumylyzzmtucdkghr((BooleanSupplier)(() -> this.brtrqdjaojhkiehriqq(var2) != null));
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.biahlavzouklcxwcetf.bupjcdexpmkvgzzrtxp();
      this.bntpkoxxddkfkykflsx = 0;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.biahlavzouklcxwcetf.bupjcdexpmkvgzzrtxp();
      this.bntpkoxxddkfkykflsx = 0;
   }

   public String bxxkpkayzulcntystie() {
      return this.bxnhflyrbcuxryamtkp.bftnhtyrririhlmzfns();
   }

   public String brtrqdjaojhkiehriqq(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      String var2 = var1.id();

      return switch (var2) {
         case "style", "speed" -> "Attack";
         case "mine_style", "mine_speed" -> "Mine";
         case "use_style", "use_speed" -> "Use";
         default -> null;
      };
   }

   public void bqvfnbleutdmpguxhqn(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      String var2 = this.brtrqdjaojhkiehriqq(var1);
      if (var2 != null) {
         this.bxnhflyrbcuxryamtkp.bxlrbwggitbjmynjyzm(var2.equals("Attack") ? "Swing" : var2);
      }
   }

   public String bkywfhgvjsedtqzyueu() {
      return this.bkctflqpmnptkckehdv(this.beqhxlxacfrsgqvcrdy());
   }

   private bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv beqhxlxacfrsgqvcrdy() {
      String var1 = this.bxnhflyrbcuxryamtkp.bftnhtyrririhlmzfns();

      return switch (var1) {
         case "Mine" -> bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.MINE;
         case "Use" -> bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.USE;
         default -> bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK;
      };
   }

   public double bvhsxdozachtiusgkgd() {
      return this.bfxqezogxjgsojjjzvw(this.beqhxlxacfrsgqvcrdy());
   }

   public long bsuybibosflxwhdluau() {
      long var1 = this.bxxkpkayzulcntystie().hashCode();
      var1 = 31L * var1 + this.bkywfhgvjsedtqzyueu().hashCode();
      var1 = 31L * var1 + Double.hashCode(this.bvhsxdozachtiusgkgd());
      return 31L * var1 + this.benumylyzzmtucdkghr(this.beqhxlxacfrsgqvcrdy()).bdsefxtdpiataujglcm().hashCode();
   }

   public com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bqvfnbleutdmpguxhqn(double var1, double var3) {
      return this.bkctflqpmnptkckehdv(this.beqhxlxacfrsgqvcrdy(), var1, var3);
   }

   public com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var1, double var3, boolean var5, boolean var6, boolean var7
   ) {
      return this.bkctflqpmnptkckehdv(var1, var3, var5, var6, var7, true);
   }

   public boolean bkctflqpmnptkckehdv(class_1799 var1, boolean var2, boolean var3, boolean var4) {
      return var3 && !var2 && !var4 && bsxpjigvdpogcwoeawd(var1) && bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(this.bkywfhgvjsedtqzyueu());
   }

   public com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      double var1, double var3, boolean var5, boolean var6, boolean var7, boolean var8
   ) {
      bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var9 = var6 ? this.beqhxlxacfrsgqvcrdy() : bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK;
      if (var7
         || !var6
         || bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(this.bkctflqpmnptkckehdv(var9)) && !var8
         || var5 && (!this.bahmeodtcenospdfexi.bmwcsftxhkayxvxszyk() || bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(this.bkctflqpmnptkckehdv(var9)))) {
         if (var7) {
            var9 = bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.USE;
         }

         return com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(var3, this.benumylyzzmtucdkghr(var9).bdsefxtdpiataujglcm());
      } else {
         return this.bkctflqpmnptkckehdv(var9, var1, var3);
      }
   }

   public static void bkctflqpmnptkckehdv(class_1268 var0) {
      bkctflqpmnptkckehdv(var0, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK);
   }

   public static void benumylyzzmtucdkghr(class_1268 var0) {
      bkctflqpmnptkckehdv(var0, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK);
   }

   public static void bfxqezogxjgsojjjzvw(class_1268 var0) {
      bkctflqpmnptkckehdv(var0, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.MINE);
   }

   public static void bvvjsfohvxmiundfxqx(class_1268 var0) {
      bkctflqpmnptkckehdv(var0, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.PLACE);
   }

   public static void bsxubcxqdnuuobulofm(class_1268 var0) {
      bkctflqpmnptkckehdv(var0, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.USE);
   }

   private static void bkctflqpmnptkckehdv(class_1268 var0, bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var1) {
      benumylyzzmtucdkghr var2 = bogrmdnlojbsqdsfeos;
      if (var2 != null && var2.blnkycjhotsdbmeggss() && var0 != null && var2.bxlmatrogqhhngijwkl.method_18854()) {
         long var3 = System.nanoTime();
         if (var2.biahlavzouklcxwcetf.bgwhwihbukxgcmfkmlw(var2.bxlmatrogqhhngijwkl.field_1724, var2.bxlmatrogqhhngijwkl.field_1687, var3)) {
            var2.bntpkoxxddkfkykflsx = var0 == class_1268.field_5808 ? 0 : 1;
         }

         var2.biahlavzouklcxwcetf.bkctflqpmnptkckehdv(var2.bntpkoxxddkfkykflsx, var1, var3);
      }
   }

   private String bkctflqpmnptkckehdv(bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var2 = switch (var1 == null ? bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK : var1) {
         case MINE -> this.beichjskpwxeddzygxx;
         case PLACE, USE -> this.bdjbnstdlcrddgqwqzi;
         default -> this.bokbeuzbvumpxaqmhqa;
      };
      return var2.bzasaihdbjxonxhsoky("Inherit") ? this.bokbeuzbvumpxaqmhqa.bftnhtyrririhlmzfns() : var2.bftnhtyrririhlmzfns();
   }

   private benumylyzzmtucdkghr.bkctflqpmnptkckehdv benumylyzzmtucdkghr(bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var1) {
      return switch (var1 == null ? bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK : var1) {
         case MINE -> this.bcwbxmbrimuaaxfynli;
         case PLACE, USE -> this.bwyayhrelrksiqktvpd;
         default -> this.bshffwkrlwbjbgxvwul;
      };
   }

   private int bfxqezogxjgsojjjzvw(bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var2 = switch (var1 == null ? bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK : var1) {
         case MINE -> this.bagbqrytmkznmvxzvld;
         case PLACE, USE -> this.bxvwyfmgxfyvaohrtkw;
         default -> this.buntrldrmehgvwjswux;
      };
      int var3 = com.bulletclient.client.util.bmmkgxmjvlxlvmqsszn.bvophianfmxfommakaa(var2.bhjfvyxsgudcgswdbor());
      return bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(this.bkctflqpmnptkckehdv(var1)) ? var3 * 2 : var3;
   }

   private com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var1, double var2, double var4
   ) {
      return bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(this.bkctflqpmnptkckehdv(var1))
         ? bhvesgebhwtjecmylww.benumylyzzmtucdkghr(this.bkctflqpmnptkckehdv(var1), var2, var4, this.benumylyzzmtucdkghr(var1).bdsefxtdpiataujglcm())
         : com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(
            this.bkctflqpmnptkckehdv(var1), var2, var4, this.benumylyzzmtucdkghr(var1).bdsefxtdpiataujglcm()
         );
   }

   private bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr bkctflqpmnptkckehdv(int var1, double var2, double var4, boolean var6, int var7, long var8) {
      bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var10 = this.biahlavzouklcxwcetf.bqvfnbleutdmpguxhqn(var1, var8);
      bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr var11 = this.biahlavzouklcxwcetf.bkctflqpmnptkckehdv(var1, var8, this.bfxqezogxjgsojjjzvw(var10));
      bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var12 = var6
         ? bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.USE
         : (var11 == null ? bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.ATTACK : var11.action());
      double var13 = this.bfxqezogxjgsojjjzvw(var12);
      double var15 = Double.isFinite(var2) ? Math.clamp(var2, 0.0, 1.0) : 0.0;
      if (var6) {
         double var17 = Double.isFinite(var4) ? Math.clamp(var4, 0.0, 1.0) : 0.0;
         var15 = (Math.max(0, var7) + var17) % var13 / var13;
      } else if (var11 != null && (var12 == bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.USE || var12 == bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv.PLACE)) {
         var15 = var11.phase();
      }

      return new bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr(var12, var15);
   }

   private com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      int var1, double var2, double var4, boolean var6, int var7, long var8, double var10
   ) {
      bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr var12 = this.bkctflqpmnptkckehdv(var1, var2, var4, var6, var7, var8);
      return bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(this.bkctflqpmnptkckehdv(var12.action()))
         ? com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(var10, this.benumylyzzmtucdkghr(var12.action()).bdsefxtdpiataujglcm())
         : this.bkctflqpmnptkckehdv(var12.action(), var12.phase(), var10);
   }

   public static int bsxubcxqdnuuobulofm(class_1309 var0, int var1) {
      benumylyzzmtucdkghr var2 = bogrmdnlojbsqdsfeos;
      if (var2 != null && var2.blnkycjhotsdbmeggss() && var0 != null && var0 == var2.bxlmatrogqhhngijwkl.field_1724) {
         long var3 = System.nanoTime();
         if (!var2.biahlavzouklcxwcetf.bgwhwihbukxgcmfkmlw(var2.bxlmatrogqhhngijwkl.field_1724, var2.bxlmatrogqhhngijwkl.field_1687, var3)) {
            return var1;
         } else {
            bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr var5 = var2.bkctflqpmnptkckehdv(var2.bntpkoxxddkfkykflsx, 0.0, 0.0, false, 0, var3);
            if (!bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(var2.bkctflqpmnptkckehdv(var5.action()))) {
               return var2.bfxqezogxjgsojjjzvw(var5.action());
            } else if (var2.bntpkoxxddkfkykflsx == 0 && bsxpjigvdpogcwoeawd(var2.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
               double var6 = var2.bvvjsfohvxmiundfxqx(var5.action());
               return (int)Math.clamp(var1 * 2.0 * 100.0 / var6, 1.0, 80.0);
            } else {
               return var1;
            }
         }
      } else {
         return var1;
      }
   }

   public static float bimobfjadcpavqmkrgb(float var0) {
      benumylyzzmtucdkghr var1 = bogrmdnlojbsqdsfeos;
      return var1 != null && var1.blnkycjhotsdbmeggss() && var1.bybxguxlqyxdkfozdyz.bmwcsftxhkayxvxszyk() ? 0.0F : var0;
   }

   private double bvvjsfohvxmiundfxqx(bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var2 = switch (var1) {
         case MINE -> this.bagbqrytmkznmvxzvld;
         case PLACE, USE -> this.bxvwyfmgxfyvaohrtkw;
         default -> this.buntrldrmehgvwjswux;
      };
      return bkctflqpmnptkckehdv(var2, 30.0, 600.0, 100.0);
   }

   private static boolean bsxpjigvdpogcwoeawd(class_1799 var0) {
      if (var0 == null || var0.method_7960()) {
         return false;
      } else {
         return !var0.method_31574(class_1802.field_8204)
               && !var0.method_31574(class_1802.field_8399)
               && !var0.method_31574(class_1802.field_8102)
               && !var0.method_31574(class_1802.field_8547)
            ? var0.method_7976() != class_1839.field_8950 && var0.method_7976() != class_1839.field_8946
            : false;
      }
   }

   public static com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_742 var0, class_1268 var1, class_1799 var2, float var3, float var4
   ) {
      benumylyzzmtucdkghr var5 = bogrmdnlojbsqdsfeos;
      if (var5 != null
         && var5.blnkycjhotsdbmeggss()
         && var0 == var5.bxlmatrogqhhngijwkl.field_1724
         && var1 == class_1268.field_5808
         && bsxpjigvdpogcwoeawd(var2)) {
         if (var0.method_6115() && var0.method_6058() == var1 && var2.method_7976() == class_1839.field_8949) {
            return null;
         } else {
            long var6 = System.nanoTime();
            if (!var5.biahlavzouklcxwcetf.bgwhwihbukxgcmfkmlw(var0, var5.bxlmatrogqhhngijwkl.field_1687, var6)) {
               return null;
            } else {
               boolean var8 = var0.method_6115() && var0.method_6058() == var1;
               bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr var9 = var5.bkctflqpmnptkckehdv(0, var3, var4, var8, var8 ? var0.method_6048() : 0, var6);
               if (!bhvesgebhwtjecmylww.bceshbgawqaxmizvrdy(var5.bkctflqpmnptkckehdv(var9.action()))) {
                  return null;
               } else {
                  double var10 = var0.method_6068() == class_1306.field_6183 ? 1.0 : -1.0;
                  return var5.bkctflqpmnptkckehdv(var9.action(), var9.phase(), var10);
               }
            }
         }
      } else {
         return null;
      }
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_742 var1, class_1268 var2, float var3) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, 0.0F, class_1799.field_8037, 0.0F);
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, class_742 var1, class_1268 var2, float var3, float var4, class_1799 var5, float var6) {
      benumylyzzmtucdkghr var7 = bogrmdnlojbsqdsfeos;
      if (var7 != null && var7.blnkycjhotsdbmeggss() && var0 != null && var1 != null && var1 == var7.bxlmatrogqhhngijwkl.field_1724 && var2 != null) {
         boolean var8 = var2 == class_1268.field_5808;
         long var9 = System.nanoTime();
         if (var7.biahlavzouklcxwcetf.bgwhwihbukxgcmfkmlw(var1, var7.bxlmatrogqhhngijwkl.field_1687, var9)) {
            class_1306 var11 = var8 ? var1.method_6068() : var1.method_6068().method_5928();
            float var12 = var11 == class_1306.field_6183 ? 1.0F : -1.0F;
            boolean var13 = var1.method_6115() && var1.method_6058() == var2;
            com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var14;
            if (var13 && var5 != null && var5.method_7976() == class_1839.field_8949) {
               var14 = com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(var12, var7.bwyayhrelrksiqktvpd.bdsefxtdpiataujglcm());
            } else if (!var8 && !var7.bahmeodtcenospdfexi.bmwcsftxhkayxvxszyk()) {
               bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr var15 = var7.bkctflqpmnptkckehdv(1, var3, var4, var13, var13 ? var1.method_6048() : 0, var9);
               var14 = com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(
                  var12, var7.benumylyzzmtucdkghr(var15.action()).bdsefxtdpiataujglcm()
               );
            } else {
               var14 = var7.bkctflqpmnptkckehdv(var8 ? 0 : 1, var3, var4, var13, var13 ? var1.method_6048() : 0, var9, var12);
            }

            bkctflqpmnptkckehdv(var0, var14);
         }
      }
   }

   private static double bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var0, double var1, double var3, double var5) {
      double var7 = var0.bhjfvyxsgudcgswdbor();
      return Double.isFinite(var7) ? Math.clamp(var7, var1, var3) : var5;
   }

   public static void bkctflqpmnptkckehdv(class_4587 var0, com.bulletclient.client.util.byjelzpbojcrbjcccwc.bkctflqpmnptkckehdv var1) {
      var0.method_22904(var1.x(), var1.y(), var1.z());
      if (var1.pitch() != 0.0) {
         var0.method_22907(class_7833.field_40714.rotationDegrees((float)var1.pitch()));
      }

      if (var1.yaw() != 0.0) {
         var0.method_22907(class_7833.field_40716.rotationDegrees((float)var1.yaw()));
      }

      if (var1.roll() != 0.0) {
         var0.method_22907(class_7833.field_40718.rotationDegrees((float)var1.roll()));
      }

      float var2 = (float)var1.scale();
      if (var2 != 1.0F) {
         var0.method_22905(var2, var2, var2);
      }
   }

   private final class bkctflqpmnptkckehdv {
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxlyyfevqzocyoauxvc;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btxkvrxfbmazmozjhyb;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btkneuiasmnhytpcqbd;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bssesqyvhlkemnngqfq;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bftnzfzfsdafmxafcuq;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmdsismjanqvjqnxylc;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brmftdoasugaqclkuby;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpmiolngqemfvjqkuyp;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bagknxiausadippnvvv;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpknkgnrqxrtmgogiia;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blbhpllbijoepgsvqoa;
      private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw batwknphnafjnvnmiys;
      private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bopwgiszaosnnbkbgzj;

      private bkctflqpmnptkckehdv(String var2, String var3) {
         this.bxlyyfevqzocyoauxvc = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Strength (%)", var3 + "_strength", 100.0, 0.0, 250.0, true, 1.0)
         );
         this.btxkvrxfbmazmozjhyb = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Travel (%)", var3 + "_travel", 100.0, 0.0, 250.0, true, 1.0)
         );
         this.btkneuiasmnhytpcqbd = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Rotation (%)", var3 + "_rotation", 100.0, 0.0, 250.0, true, 1.0)
         );
         this.batwknphnafjnvnmiys = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
               var2 + " Easing", "Style Default", com.bulletclient.client.util.bekojfbgwtaepmklxhk.blsyaxhxhjbngxphrcb(), var3 + "_easing"
            )
         );
         this.bopwgiszaosnnbkbgzj = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var2 + " Reverse", var3 + "_reverse", false)
         );
         this.bssesqyvhlkemnngqfq = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Size Pulse (%)", var3 + "_pulse", 0.0, -50.0, 50.0, true, 1.0)
         );
         this.bftnzfzfsdafmxafcuq = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Left / Right", var3 + "_x", 0.0, -1.0, 1.0, false, 0.01)
         );
         this.bmdsismjanqvjqnxylc = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Up / Down", var3 + "_y", 0.0, -1.0, 1.0, false, 0.01)
         );
         this.brmftdoasugaqclkuby = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Near / Far", var3 + "_z", 0.0, -1.0, 1.0, false, 0.01)
         );
         this.bpmiolngqemfvjqkuyp = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Item Size", var3 + "_size", 1.0, 0.5, 2.0, false, 0.05)
         );
         this.bagknxiausadippnvvv = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Pitch", var3 + "_pitch", 0.0, -180.0, 180.0, false, 1.0)
         );
         this.bpknkgnrqxrtmgogiia = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Yaw", var3 + "_yaw", 0.0, -180.0, 180.0, false, 1.0)
         );
         this.blbhpllbijoepgsvqoa = benumylyzzmtucdkghr.this.add(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var2 + " Roll", var3 + "_roll", 0.0, -180.0, 180.0, false, 1.0)
         );
      }

      private com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv bdsefxtdpiataujglcm() {
         return new com.bulletclient.client.util.bekojfbgwtaepmklxhk.bkctflqpmnptkckehdv(
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bxlyyfevqzocyoauxvc, 0.0, 250.0, 100.0) / 100.0,
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.btxkvrxfbmazmozjhyb, 0.0, 250.0, 100.0) / 100.0,
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.btkneuiasmnhytpcqbd, 0.0, 250.0, 100.0) / 100.0,
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bssesqyvhlkemnngqfq, -50.0, 50.0, 0.0) / 100.0,
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bftnzfzfsdafmxafcuq, -1.0, 1.0, 0.0),
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bmdsismjanqvjqnxylc, -1.0, 1.0, 0.0),
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.brmftdoasugaqclkuby, -1.0, 1.0, 0.0),
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bpmiolngqemfvjqkuyp, 0.5, 2.0, 1.0),
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bagknxiausadippnvvv, -180.0, 180.0, 0.0),
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bpknkgnrqxrtmgogiia, -180.0, 180.0, 0.0),
            benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.blbhpllbijoepgsvqoa, -180.0, 180.0, 0.0),
            this.batwknphnafjnvnmiys.bftnhtyrririhlmzfns(),
            this.bopwgiszaosnnbkbgzj.bmwcsftxhkayxvxszyk()
         );
      }
   }
}
