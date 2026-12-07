package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bsuarjermwysahufyfd;
import java.util.Locale;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;

public final class bqxsflxqfxassmhtdkz extends class_437 {
   private static final int bdndbfgpiiosbeezwqx = 12;
   private static final int biqupeoziumvwnqhmbp = 136;
   private final class_437 bfmxyzqfzzcztmatdvx;
   private final com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx betvpschgzlzuabsrpn;
   private final String[] bzoiykebjgliniuibel = bxlrbwggitbjmynjyzm.blvnjahbflodsezhllz();
   private final float[] bbbvmjqrwnbrbdrbjdr = new float[this.bzoiykebjgliniuibel.length];
   private class_342 bsckebjxckblmhnlbgp;
   private class_327 bgpktypdtefhswqrgqu;
   private class_327 bjizomcamnpjkzdgjyq;
   private class_327 bevhfnpnlkcketqkzlt;
   private float bavulbzacwxhuaqwlmj = 1.0F;
   private float bfkhttnovphxykbrcfw;
   private float beftyfjonhcpayxfddd;
   private long bpwzdcruzbvwmflizif;
   private int x;
   private int y;
   private int bwubobsbbfussgcskut;
   private int bhfuvhyftwmtzjuykhj;
   private int bpqaivrnsxtoimsunvs;
   private int bqaixseeayzwdkrasfe;
   private int bjqdhfjkxmbkuksnksj;
   private int bjxktacqxrzyjjeyrsg;
   private int bioxehongicylvzittl;
   private int columns;
   private int bjwbyosecbegbrogvdb;
   private int brpiqdhmzmdwdxaucnr;
   private int bfknfympmolggchhbuf = -1;
   private boolean bhsmzoesqtpceyiliah;
   private boolean bhdgvqetsdzqplrfmnx;
   private boolean bewlzqzwkaeglsbmfsx;
   private Runnable btbkajlonthyaccywjz;

   public bqxsflxqfxassmhtdkz(class_437 var1) {
      super(class_2561.method_43470("Themes"));
      this.bfmxyzqfzzcztmatdvx = var1;
      this.betvpschgzlzuabsrpn = (com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx)com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu("ClickGUI");
   }

   protected void method_25426() {
      this.bjizomcamnpjkzdgjyq = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(13.0F, this.field_22793);
      this.bgpktypdtefhswqrgqu = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(18.0F, this.field_22793);
      this.bevhfnpnlkcketqkzlt = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(10.5F, this.field_22793);
      this.bsckebjxckblmhnlbgp = new bmmkgxmjvlxlvmqsszn(this.bjizomcamnpjkzdgjyq, 0, 0, 108, 24, class_2561.method_43470("Custom accent"));
      this.bsckebjxckblmhnlbgp.method_1880(7);
      this.bsckebjxckblmhnlbgp.method_1858(false);
      this.bsckebjxckblmhnlbgp.method_1890(var0 -> var0.matches("#?[0-9a-fA-F]{0,6}"));
      this.bjgagcbpqpwkczvfqel();
      this.bsckebjxckblmhnlbgp.method_1863(var1 -> {
         String var2 = var1.startsWith("#") ? var1.substring(1) : var1;
         if (!this.bhsmzoesqtpceyiliah && this.betvpschgzlzuabsrpn != null && var2.length() == 6) {
            int var3 = Integer.parseInt(var2, 16);
            this.bjribsytoelitunvykw(var3);
         }
      });
      this.method_37063(this.bsckebjxckblmhnlbgp);
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bawmntxpdmsogmqpveh();
      this.bavulbzacwxhuaqwlmj = bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(this.field_22787, var1.method_51421(), var1.method_51443(), 640, 400);
      int var5 = (int)(var1.method_51421() / this.bavulbzacwxhuaqwlmj);
      int var6 = (int)(var1.method_51443() / this.bavulbzacwxhuaqwlmj);
      this.bwubobsbbfussgcskut = Math.max(300, Math.min(740, var5 - 32));
      this.bhfuvhyftwmtzjuykhj = Math.max(200, Math.min(476, var6 - 32));
      this.x = (var5 - this.bwubobsbbfussgcskut) / 2;
      this.y = (var6 - this.bhfuvhyftwmtzjuykhj) / 2;
      this.bpqaivrnsxtoimsunvs = this.y + 82;
      this.bqaixseeayzwdkrasfe = this.bhfuvhyftwmtzjuykhj - 102;
      this.bjqdhfjkxmbkuksnksj = this.x + 20;
      this.bjxktacqxrzyjjeyrsg = this.bwubobsbbfussgcskut - 40;
      this.columns = Math.max(3, Math.min(6, (this.bjxktacqxrzyjjeyrsg + 12) / 86));
      this.bioxehongicylvzittl = (this.bjxktacqxrzyjjeyrsg - (this.columns - 1) * 12) / this.columns;
      int var7 = (this.bzoiykebjgliniuibel.length + this.columns - 1) / this.columns;
      int var8 = var7 * 148 - 12 + (this.bxktqdskpgecpzhroju() ? 154 : 12);
      this.brpiqdhmzmdwdxaucnr = Math.max(0, var8 - this.bqaixseeayzwdkrasfe);
      this.beftyfjonhcpayxfddd = Math.clamp(this.beftyfjonhcpayxfddd, 0.0F, this.brpiqdhmzmdwdxaucnr);
      long var9 = System.nanoTime();
      double var11 = this.bpwzdcruzbvwmflizif == 0L ? 0.016666666666666666 : Math.clamp((var9 - this.bpwzdcruzbvwmflizif) / 1.0E9, 0.0, 0.1);
      this.bpwzdcruzbvwmflizif = var9;
      this.bfkhttnovphxykbrcfw = this.bfkhttnovphxykbrcfw + (this.beftyfjonhcpayxfddd - this.bfkhttnovphxykbrcfw) * (float)(1.0 - Math.exp(-var11 * 18.0));
      int var13 = this.befdkyxdvwlsgqbwruu(var2);
      int var14 = this.befdkyxdvwlsgqbwruu(var3);
      var1.method_25294(0, 0, var1.method_51421(), var1.method_51443(), 889192448);
      Matrix3x2fStack var15 = var1.method_51448();
      var15.pushMatrix();

      try {
         var15.scale(this.bavulbzacwxhuaqwlmj, this.bavulbzacwxhuaqwlmj);
         bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 22, 1879048192);
         bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 24);
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, this.x + 18, this.y + 15, 29, 1.0F);
         bkctflqpmnptkckehdv(var1, this.bgpktypdtefhswqrgqu, "Themes", this.x + 59, this.y + 13, -658697, 28);
         bkctflqpmnptkckehdv(var1, this.bevhfnpnlkcketqkzlt, "One color. Your Bullet.", this.x + 59, this.y + 40, -5792339, 16);
         this.bkctflqpmnptkckehdv(var1, "Back", this.x + this.bwubobsbbfussgcskut - 76, this.y + 18, 56, 27, var13, var14);
         this.bkctflqpmnptkckehdv(var1, var13, var14, var11, var7);
      } finally {
         var15.popMatrix();
      }

      if (this.bsckebjxckblmhnlbgp != null && !this.bxktqdskpgecpzhroju()) {
         this.bsckebjxckblmhnlbgp.field_22764 = false;
         this.bsckebjxckblmhnlbgp.method_25365(false);
      }
   }

   public void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, float var4, int var5, int var6, int var7, int var8, Runnable var9) {
      this.bewlzqzwkaeglsbmfsx = true;
      this.btbkajlonthyaccywjz = var9;
      if (this.bsckebjxckblmhnlbgp == null) {
         this.method_25426();
      }

      this.bavulbzacwxhuaqwlmj = 1.0F;
      this.x = var5;
      this.y = var6;
      this.bwubobsbbfussgcskut = var7;
      this.bhfuvhyftwmtzjuykhj = var8;
      this.bpqaivrnsxtoimsunvs = this.y + 34;
      this.bqaixseeayzwdkrasfe = Math.max(1, this.bhfuvhyftwmtzjuykhj - 34);
      this.bjqdhfjkxmbkuksnksj = this.x;
      this.bjxktacqxrzyjjeyrsg = Math.max(1, this.bwubobsbbfussgcskut - 8);
      this.columns = Math.max(2, Math.min(6, (this.bjxktacqxrzyjjeyrsg + 12) / 86));
      this.bioxehongicylvzittl = Math.max(1, (this.bjxktacqxrzyjjeyrsg - (this.columns - 1) * 12) / this.columns);
      int var10 = (this.bzoiykebjgliniuibel.length + this.columns - 1) / this.columns;
      int var11 = var10 * 148 - 12 + (this.bxktqdskpgecpzhroju() ? 154 : 12);
      this.brpiqdhmzmdwdxaucnr = Math.max(0, var11 - this.bqaixseeayzwdkrasfe);
      this.beftyfjonhcpayxfddd = Math.clamp(this.beftyfjonhcpayxfddd, 0.0F, this.brpiqdhmzmdwdxaucnr);
      long var12 = System.nanoTime();
      double var14 = this.bpwzdcruzbvwmflizif == 0L ? 0.016666666666666666 : Math.clamp((var12 - this.bpwzdcruzbvwmflizif) / 1.0E9, 0.0, 0.1);
      this.bpwzdcruzbvwmflizif = var12;
      this.bfkhttnovphxykbrcfw = this.bfkhttnovphxykbrcfw + (this.beftyfjonhcpayxfddd - this.bfkhttnovphxykbrcfw) * (float)(1.0 - Math.exp(-var14 * 18.0));
      bkctflqpmnptkckehdv(var1, this.bgpktypdtefhswqrgqu, "Themes", this.x, this.y, -658697, 26);
      this.bkctflqpmnptkckehdv(var1, var2, var3, var14, var10);
      if (this.bsckebjxckblmhnlbgp != null && !this.bxktqdskpgecpzhroju()) {
         this.bsckebjxckblmhnlbgp.field_22764 = false;
         this.bsckebjxckblmhnlbgp.method_25365(false);
      }
   }

   public void boycjgxlnfzamdvxzrj() {
      this.bfknfympmolggchhbuf = -1;
      this.bpwzdcruzbvwmflizif = 0L;
      this.save();
      if (this.bsckebjxckblmhnlbgp != null) {
         this.bsckebjxckblmhnlbgp.method_25365(false);
      }

      this.method_25395(null);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, double var4, int var6) {
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(
         var1, this.bjqdhfjkxmbkuksnksj - 2, this.bpqaivrnsxtoimsunvs, this.bjxktacqxrzyjjeyrsg + 4, this.bqaixseeayzwdkrasfe
      );

      try {
         for (int var7 = 0; var7 < this.bzoiykebjgliniuibel.length; var7++) {
            int var8 = this.cellX(var7);
            int var9 = this.bpqaivrnsxtoimsunvs + var7 / this.columns * 148 - Math.round(this.bfkhttnovphxykbrcfw);
            boolean var10 = this.bpskbznkvmhcbkdfnsl(var2, var3)
               && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var2, var3, var8, var9, this.bioxehongicylvzittl, 136);
            this.bbbvmjqrwnbrbdrbjdr[var7] = this.bbbvmjqrwnbrbdrbjdr[var7]
               + ((var10 ? 1 : 0) - this.bbbvmjqrwnbrbdrbjdr[var7]) * (float)(1.0 - Math.exp(-var4 * 16.0));
            if (var9 + 136 >= this.bpqaivrnsxtoimsunvs && var9 < this.bpqaivrnsxtoimsunvs + this.bqaixseeayzwdkrasfe) {
               this.bkctflqpmnptkckehdv(var1, this.bzoiykebjgliniuibel[var7], var8, var9, this.bioxehongicylvzittl, this.bbbvmjqrwnbrbdrbjdr[var7]);
            }
         }

         this.bjwbyosecbegbrogvdb = this.bpqaivrnsxtoimsunvs + var6 * 148 - Math.round(this.bfkhttnovphxykbrcfw);
         if (this.bxktqdskpgecpzhroju()) {
            this.bhxqotgssmnhsolyerz(var1, var2, var3);
         }
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      if (this.brpiqdhmzmdwdxaucnr > 0) {
         int var14 = this.bqaixseeayzwdkrasfe;
         int var15 = Math.max(22, Math.round(var14 * ((float)this.bqaixseeayzwdkrasfe / (this.bqaixseeayzwdkrasfe + this.brpiqdhmzmdwdxaucnr))));
         int var16 = this.bpqaivrnsxtoimsunvs + Math.round((var14 - var15) * (this.bfkhttnovphxykbrcfw / Math.max(1, this.brpiqdhmzmdwdxaucnr)));
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.x + this.bwubobsbbfussgcskut - 8, var16, 2, var15, 1, -10661019);
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, String var2, int var3, int var4, int var5, float var6) {
      int var7 = this.rgb();
      int var8 = bxlrbwggitbjmynjyzm.bqvfnbleutdmpguxhqn(var2, var7);
      boolean var9 = bxlrbwggitbjmynjyzm.bssjifcbliuubueddkh(var2, var7);
      boolean var10 = this.betvpschgzlzuabsrpn != null && this.betvpschgzlzuabsrpn.biarcnhhhsigwlbtaol.bzasaihdbjxonxhsoky(var2);
      int var11 = Math.min(72, var5 - 16);
      int var12 = var3 + (var5 - var11) / 2;
      int var13 = var4 + 12 - Math.round(var6 * 2.0F);
      bdluwaykotlusfilabl.brtrqdjaojhkiehriqq(var1, var12, var13 + 3, var11, var11, 9, 939524096);
      if (var10) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var12 - 5, var13 - 5, var11 + 10, var11 + 10, 21, -419432449);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var12 - 3, var13 - 3, var11 + 6, var11 + 6, 19, -216393953);
      }

      int var14 = var9 ? bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(var2, var7) : var8;
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var12, var13, var11, 17, var14, var6);
      if (var9) {
         int var15 = Math.max(6, var11 / 3);
         int var16 = Math.max(3, var11 / 8);
         int var17 = var12 + (var11 - var15) / 2;
         int var18 = var13 + (var11 - var16 - 4) / 2;
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var17, var18, var15, var16 + 4, (var16 + 4) / 2, var8);
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var17 + var15 - var16 - 2, var18 + 2, var16, var16, var16 / 2, -395530);
      } else {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var12 + 13, var13 + 3, Math.max(1, var11 - 26), 1, 822083583);
      }

      String var19 = this.bjizomcamnpjkzdgjyq.method_27523(bxrckdzvfxmnzjlcypm(var2), var5 - 4);
      bkctflqpmnptkckehdv(
         var1, this.bjizomcamnpjkzdgjyq, var19, var3 + (var5 - this.bjizomcamnpjkzdgjyq.method_1727(var19)) / 2, var4 + 96, var10 ? -396036 : -4279352, 20
      );
      if (var10) {
         bkctflqpmnptkckehdv(
            var1, this.bevhfnpnlkcketqkzlt, "Selected", var3 + (var5 - this.bevhfnpnlkcketqkzlt.method_1727("Selected")) / 2, var4 + 117, -1658948, 16
         );
      }
   }

   private int cellX(int var1) {
      int var2 = Math.min(this.columns, this.bzoiykebjgliniuibel.length - var1 / this.columns * this.columns);
      int var3 = var2 * this.bioxehongicylvzittl + (var2 - 1) * 12;
      return this.bjqdhfjkxmbkuksnksj + (this.bjxktacqxrzyjjeyrsg - var3) / 2 + var1 % this.columns * (this.bioxehongicylvzittl + 12);
   }

   private void bhxqotgssmnhsolyerz(class_332 var1, int var2, int var3) {
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.bjqdhfjkxmbkuksnksj, this.bjwbyosecbegbrogvdb, this.bjxktacqxrzyjjeyrsg, 142, 14, -15001569);
      bkctflqpmnptkckehdv(var1, this.bjizomcamnpjkzdgjyq, "Your accent", this.bjqdhfjkxmbkuksnksj + 14, this.bjwbyosecbegbrogvdb + 10, -658697, 22);
      int var4 = this.bjqdhfjkxmbkuksnksj + this.bjxktacqxrzyjjeyrsg - 128;
      int var5 = this.bjwbyosecbegbrogvdb + 13;
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var4 - 7, var5 - 3, 118, 27, 8, -15725036);
      this.bsckebjxckblmhnlbgp.method_46421(var4);
      this.bsckebjxckblmhnlbgp.method_46419(var5);
      this.bsckebjxckblmhnlbgp.method_25358(104);
      this.bsckebjxckblmhnlbgp.field_22764 = var5 + 24 >= this.bpqaivrnsxtoimsunvs && var5 < this.bpqaivrnsxtoimsunvs + this.bqaixseeayzwdkrasfe;
      this.bsckebjxckblmhnlbgp.field_22763 = true;
      if (this.bsckebjxckblmhnlbgp.field_22764) {
         this.bsckebjxckblmhnlbgp.method_25394(var1, var2, var3, 0.0F);
      }

      int var6 = this.rgb();

      for (int var7 = 0; var7 < 3; var7++) {
         int var8 = this.bjwbyosecbegbrogvdb + 48 + var7 * 28;
         int var9 = this.bjqdhfjkxmbkuksnksj + 42;
         int var10 = this.bjxktacqxrzyjjeyrsg - 96;
         bkctflqpmnptkckehdv(var1, this.bevhfnpnlkcketqkzlt, new String[]{"R", "G", "B"}[var7], this.bjqdhfjkxmbkuksnksj + 16, var8 - 4, -5529165, 18);

         for (int var11 = 0; var11 < 32; var11++) {
            int var12 = (2 - var7) * 8;
            int var13 = var6 & ~(255 << var12) | Math.round(var11 * 255 / 31.0F) << var12;
            int var14 = var9 + var11 * var10 / 32;
            int var15 = var9 + (var11 + 1) * var10 / 32;
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var14, var8, var15 - var14, 5, 0xFF000000 | var13);
         }

         int var16 = var6 >>> (2 - var7) * 8 & 0xFF;
         int var17 = var9 + Math.round(var10 * var16 / 255.0F);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var17 - 4, var8 - 2, 8, 9, 4, -725256);
         bkctflqpmnptkckehdv(
            var1, this.bevhfnpnlkcketqkzlt, Integer.toString(var16), this.bjqdhfjkxmbkuksnksj + this.bjxktacqxrzyjjeyrsg - 43, var8 - 5, -3752498, 18
         );
      }
   }

   private static String bxrckdzvfxmnzjlcypm(String var0) {
      return var0.equals("Blood") ? "Crimson" : var0;
   }

   private static String bvqtxjyniwszgmmjxgl(String var0) {
      return switch (var0) {
         case "Blood" -> "Bullet's signature red";
         case "Gold" -> "Warm metallic light";
         case "Ice" -> "Cool blue glass";
         case "Mono" -> "Quiet, neutral contrast";
         case "Amethyst" -> "Soft violet light";
         case "Emerald" -> "A clean green accent";
         case "Rose" -> "Bright rose glass";
         case "Ember" -> "A warm orange glow";
         case "Void" -> "Deep electric blue";
         case "Sakura" -> "A softer pink tint";
         default -> "Create your own palette";
      };
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var0, var1, var2, var3, var4, var6, var5);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, String var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(
         var1, var3, var4, var5, var6, 10, bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var7, var8, var3, var4, var5, var6) ? -13291460 : -14409430
      );
      bkctflqpmnptkckehdv(var1, this.bjizomcamnpjkzdgjyq, var2, var3 + (var5 - this.bjizomcamnpjkzdgjyq.method_1727(var2)) / 2, var4, -725257, var6);
   }

   private boolean bxktqdskpgecpzhroju() {
      return this.betvpschgzlzuabsrpn != null && this.betvpschgzlzuabsrpn.biarcnhhhsigwlbtaol.bzasaihdbjxonxhsoky("Custom");
   }

   private boolean bpskbznkvmhcbkdfnsl(int var1, int var2) {
      return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1, var2, this.bjqdhfjkxmbkuksnksj, this.bpqaivrnsxtoimsunvs, this.bjxktacqxrzyjjeyrsg, this.bqaixseeayzwdkrasfe
      );
   }

   private int befdkyxdvwlsgqbwruu(double var1) {
      return (int)Math.floor(var1 / this.bavulbzacwxhuaqwlmj);
   }

   private int rgb() {
      return this.betvpschgzlzuabsrpn == null
         ? 13773626
         : Math.round(this.betvpschgzlzuabsrpn.bdrsagmgydqmjideuvr.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
            | Math.round(this.betvpschgzlzuabsrpn.bdrsagmgydqmjideuvr.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
            | Math.round(this.betvpschgzlzuabsrpn.bdrsagmgydqmjideuvr.bceshbgawqaxmizvrdy() * 255.0F);
   }

   private void bjribsytoelitunvykw(int var1) {
      if (this.betvpschgzlzuabsrpn != null) {
         this.betvpschgzlzuabsrpn.bdrsagmgydqmjideuvr.bsxubcxqdnuuobulofm((var1 >>> 16 & 0xFF) / 255.0F);
         this.betvpschgzlzuabsrpn.bdrsagmgydqmjideuvr.bgwhwihbukxgcmfkmlw((var1 >>> 8 & 0xFF) / 255.0F);
         this.betvpschgzlzuabsrpn.bdrsagmgydqmjideuvr.brtrqdjaojhkiehriqq((var1 & 0xFF) / 255.0F);
         this.bhdgvqetsdzqplrfmnx = true;
         bxlrbwggitbjmynjyzm.bawmntxpdmsogmqpveh();
      }
   }

   private void bjgagcbpqpwkczvfqel() {
      if (this.bsckebjxckblmhnlbgp != null) {
         this.bhsmzoesqtpceyiliah = true;

         try {
            this.bsckebjxckblmhnlbgp.method_1852(String.format(Locale.ROOT, "#%06X", this.rgb()));
         } finally {
            this.bhsmzoesqtpceyiliah = false;
         }
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      int var3 = this.befdkyxdvwlsgqbwruu(var1.comp_4798());
      int var4 = this.befdkyxdvwlsgqbwruu(var1.comp_4799());
      if (var1.method_74245() != 0) {
         return true;
      } else if (!this.bewlzqzwkaeglsbmfsx && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 76, this.y + 18, 56, 27)) {
         this.method_25419();
         return true;
      } else if (this.bpskbznkvmhcbkdfnsl(var3, var4) && this.betvpschgzlzuabsrpn != null) {
         if (this.bxktqdskpgecpzhroju()
            && this.bsckebjxckblmhnlbgp.field_22764
            && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
               var3, var4, this.bsckebjxckblmhnlbgp.method_46426() - 7, this.bsckebjxckblmhnlbgp.method_46427() - 3, 118, 27
            )) {
            return super.method_25402(new class_11909(var3, var4, var1.comp_4800()), var2);
         } else {
            this.bsckebjxckblmhnlbgp.method_25365(false);
            this.method_25395(null);

            for (int var5 = 0; var5 < this.bzoiykebjgliniuibel.length; var5++) {
               int var6 = this.cellX(var5);
               int var7 = this.bpqaivrnsxtoimsunvs + var5 / this.columns * 148 - Math.round(this.bfkhttnovphxykbrcfw);
               if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var6, var7, this.bioxehongicylvzittl, 136)) {
                  this.betvpschgzlzuabsrpn.biarcnhhhsigwlbtaol.bxlrbwggitbjmynjyzm(this.bzoiykebjgliniuibel[var5]);
                  this.bhdgvqetsdzqplrfmnx = true;
                  bxlrbwggitbjmynjyzm.bawmntxpdmsogmqpveh();
                  this.bjgagcbpqpwkczvfqel();
                  if (this.bxktqdskpgecpzhroju()) {
                     this.beftyfjonhcpayxfddd = Float.MAX_VALUE;
                  }

                  this.save();
                  return true;
               }
            }

            if (this.bxktqdskpgecpzhroju()) {
               for (int var8 = 0; var8 < 3; var8++) {
                  if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
                     var3, var4, this.bjqdhfjkxmbkuksnksj + 36, this.bjwbyosecbegbrogvdb + 41 + var8 * 28, this.bjxktacqxrzyjjeyrsg - 78, 19
                  )) {
                     this.bfknfympmolggchhbuf = var8;
                     this.bjvqnojiszkxaonlyjy(var3);
                     return true;
                  }
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private void bjvqnojiszkxaonlyjy(int var1) {
      int var2 = Math.round((float)Math.clamp((double)(var1 - this.bjqdhfjkxmbkuksnksj - 42) / Math.max(1, this.bjxktacqxrzyjjeyrsg - 96), 0.0, 1.0) * 255.0F);
      int var3 = (2 - this.bfknfympmolggchhbuf) * 8;
      this.bjribsytoelitunvykw(this.rgb() & ~(255 << var3) | var2 << var3);
      this.bjgagcbpqpwkczvfqel();
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.bfknfympmolggchhbuf >= 0) {
         this.bjvqnojiszkxaonlyjy(this.befdkyxdvwlsgqbwruu(var1.comp_4798()));
         return true;
      } else {
         return super.method_25403(
            new class_11909(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()), var1.comp_4800()),
            var2 / this.bavulbzacwxhuaqwlmj,
            var4 / this.bavulbzacwxhuaqwlmj
         );
      }
   }

   public boolean method_25406(class_11909 var1) {
      boolean var2 = this.bfknfympmolggchhbuf >= 0;
      this.bfknfympmolggchhbuf = -1;
      this.save();
      return var2
         || super.method_25406(new class_11909(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()), var1.comp_4800()));
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      this.beftyfjonhcpayxfddd = Math.clamp(this.beftyfjonhcpayxfddd - (float)var7 * 38.0F, 0.0F, this.brpiqdhmzmdwdxaucnr);
      this.bsckebjxckblmhnlbgp.method_25365(false);
      this.method_25395(null);
      return true;
   }

   public boolean method_25404(class_11908 var1) {
      if (var1.comp_4795() == 256) {
         this.method_25419();
         return true;
      } else {
         return super.method_25404(var1);
      }
   }

   private void save() {
      if (this.bhdgvqetsdzqplrfmnx) {
         ConfigManager.save();
         this.bhdgvqetsdzqplrfmnx = false;
      }
   }

   public void method_25432() {
      this.save();
   }

   public void method_25419() {
      this.save();
      if (this.bewlzqzwkaeglsbmfsx && this.btbkajlonthyaccywjz != null) {
         this.btbkajlonthyaccywjz.run();
      } else {
         this.field_22787.method_1507(this.bfmxyzqfzzcztmatdvx);
      }
   }

   public boolean method_25421() {
      return false;
   }
}
