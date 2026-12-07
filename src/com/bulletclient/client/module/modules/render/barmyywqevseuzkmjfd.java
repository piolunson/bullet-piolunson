package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.borvalxlozrjhuuxjgq;
import com.bulletclient.client.ui.bsyfbbcmziiejvzepzp;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bcpyxyuobgyvcxqhceh;
import com.bulletclient.client.util.bsuarjermwysahufyfd;
import java.lang.ref.WeakReference;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1304;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_9779;
import org.joml.Matrix3x2fStack;

public final class barmyywqevseuzkmjfd extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmxtqxgfnectczleoiz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Workspace Revision", "hud_workspace_revision", 1.0, 0.0, 1.0, true, 1.0), () -> false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw betpinbnptdsvjyxeme = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("World Info", "world_info", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcgxvcrifqjqsvxrakr = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Player Info", "player_info", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bscvtrqwzgkgwlmtold = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Coordinates", "coordinates", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnvwqzjsyopwoufmerl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Server Address", "server", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfgigiiiayhqacigdta = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("TPS", "tps", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwzvuvsjgnklmpjjrli = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Server Widget", "server_visible", true), () -> false
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brykiscczkikhetpeld = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Vertical Speed", "vertical_speed", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blcwqeadepseckqxsyr = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Clock & Island", "island", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvonoeximosrbbqumcx = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", "scale", 1.0, 0.5, 2.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfvrwosnmfdhgkblucj = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Left", "x", 2.5, 0.0, 4096.0, false, 0.5)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bqoczgopjivmqrqrsdu = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Top", "y", 4.175, 0.0, 2160.0, false, 0.25)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmokkrgibisvsipotln = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Island Top", "island_y", 5.0, 0.0, 2160.0, false, 0.5)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvctixrjlaqloqwlbum = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Island Offset", "island_x", 0.0, -4096.0, 4096.0, false, 0.5)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bapmoiomauinfirnwtw = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Edit Element", "Info", "Info", "Island", "Coordinates", "Server", "Ping", "Armor")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq boudmdzzegzdkwgubne = this.bkctflqpmnptkckehdv("brand_scale", 1.0, 0.5, 2.0);
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bcpdywlfulfpctaugke = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bfvrwosnmfdhgkblucj, this.bqoczgopjivmqrqrsdu, this.bvonoeximosrbbqumcx
      )
      .bduerghvnfxovuowvek(0.0F, 0.0F);
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bauuarcchizkualhzmf = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bvctixrjlaqloqwlbum, this.bmokkrgibisvsipotln, this.boudmdzzegzdkwgubne
      )
      .bduerghvnfxovuowvek(0.5F, 0.0F);
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhpjbopafosjcenxzax = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ping", "ping", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcdkzvnijbgrgxjfnqu = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Armor", "armor", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bytqwwarnihemqtxffe = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Speed next to FPS", "speed", false)
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bvkaqvyysvwwqwaedqh = this.bkctflqpmnptkckehdv("coords", 2.5, 31.0);
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bagocwsdjzkkmgppqrr = this.bkctflqpmnptkckehdv("server", 2.5, 57.0);
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bxjrrolorryjbmrloem = this.bkctflqpmnptkckehdv("ping", 2.5, 83.0);
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp byctcynkbxrvukcwlfl = this.bkctflqpmnptkckehdv("armor", 2.5, 109.0);
   private static final DateTimeFormatter bosthdeupuogerzlqmm = DateTimeFormatter.ofPattern("HH:mm");
   private static final double[] bneiwzqewcfmyowsgyx = new double[20];
   private static WeakReference<Object> bmxwbnytlzycfwsvdas = new WeakReference(null);
   private static long bwrltzlpqxpygukstep;
   private static long bxkxowsuodiikhrzlek;
   private static int bjzwzlfbocbytrkqzmz;
   private static int bzuhphrnhllxiqbxwmn;
   private static String bzbzryrgxshjikudlxx;
   private double bagbjtqlzryodjeoyzv;
   private double bbnvqcrhlfbpuuerwjj;
   private double brcygzulbfvfgkepdrs = -1.0;
   private long blyqbpqmtnpzdelinnv = Long.MIN_VALUE;
   private String bbtuwpyxyvriuksjrkv = "";
   private class_327 bycpekkbexjgwwarimg;
   private int bhiyauokggajkwucjqf;
   private long bmfvnjxxtmvvhsuelhp;
   private static final class_1304[] bqgyzmhitonyrnfqdgc = new class_1304[]{
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166
   };
   private static final class_1792[] ballwbekexsbqmpthky = new class_1792[]{
      class_1802.field_22027, class_1802.field_22028, class_1802.field_22029, class_1802.field_22030
   };

   private com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkctflqpmnptkckehdv(String var1, double var2, double var4, double var6) {
      return this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(
            var1.endsWith("_scale") ? "Scale" : var1, var1, var2, var4, var6, false, var1.endsWith("_scale") ? 0.05 : 0.25
         ),
         () -> false
      );
   }

   private com.bulletclient.client.ui.bzujzkwqutjsgvveokp bkctflqpmnptkckehdv(String var1, double var2, double var4) {
      return new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bkctflqpmnptkckehdv(var1 + "_x", var2, -4096.0, 4096.0),
         this.bkctflqpmnptkckehdv(var1 + "_y", var4, -2160.0, 2160.0),
         this.bkctflqpmnptkckehdv(var1 + "_scale", 1.0, 0.5, 2.0)
      );
   }

   public List<com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm> bixqkekkgaznsufkfkp() {
      return List.of(
         new com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm(
            "watermark", "Watermark", "Bullet logo and local time", this, this.blcwqeadepseckqxsyr, this.bauuarcchizkualhzmf
         ),
         new com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm(
            "fps", "FPS", "Frame rate and optional speed", this, this.bcgxvcrifqjqsvxrakr, this.bcpdywlfulfpctaugke
         ),
         new com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm(
            "coords", "Coordinates", "Your position in the world", this, this.bscvtrqwzgkgwlmtold, this.bvkaqvyysvwwqwaedqh
         ),
         new com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm(
            "server", "Server", "Server address and optional TPS", this, this.bwzvuvsjgnklmpjjrli, this.bagocwsdjzkkmgppqrr
         ),
         new com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm("ping", "Ping", "Connection latency", this, this.bhpjbopafosjcenxzax, this.bxjrrolorryjbmrloem),
         new com.bulletclient.client.ui.bqvdvpmbaqjnapcphxm(
            "armor", "Armor", "Equipped armor and durability", this, this.bcdkzvnijbgrgxjfnqu, this.byctcynkbxrvukcwlfl
         )
      );
   }

   private com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfdyfdhtikbsjqxdjlj(String var1) {
      return switch (var1) {
         case "watermark" -> this.blcwqeadepseckqxsyr;
         case "fps" -> this.bcgxvcrifqjqsvxrakr;
         case "coords" -> this.bscvtrqwzgkgwlmtold;
         case "server" -> this.bwzvuvsjgnklmpjjrli;
         case "ping" -> this.bhpjbopafosjcenxzax;
         case "armor" -> this.bcdkzvnijbgrgxjfnqu;
         default -> throw new IllegalArgumentException(var1);
      };
   }

   public boolean bbavkrqgdspgwpuplyz(String var1) {
      return var1.equals("server")
         ? this.bwzvuvsjgnklmpjjrli.bmwcsftxhkayxvxszyk()
            && this.betpinbnptdsvjyxeme.bmwcsftxhkayxvxszyk()
            && (this.bnvwqzjsyopwoufmerl.bmwcsftxhkayxvxszyk() || this.bfgigiiiayhqacigdta.bmwcsftxhkayxvxszyk())
         : this.bfdyfdhtikbsjqxdjlj(var1).bmwcsftxhkayxvxszyk()
            && (!var1.equals("coords") && !var1.equals("server") || this.betpinbnptdsvjyxeme.bmwcsftxhkayxvxszyk());
   }

   public void byqzdheuyjzuyzckwpi(String var1) {
      com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var10000 = this.bapmoiomauinfirnwtw;

      var10000.bxlrbwggitbjmynjyzm(switch (var1) {
         case "watermark" -> "Island";
         case "coords" -> "Coordinates";
         case "server" -> "Server";
         case "ping" -> "Ping";
         case "armor" -> "Armor";
         default -> "Info";
      });
   }

   public void bvvjsfohvxmiundfxqx(String var1, boolean var2) {
      if (var2 && !this.bxinoqzkznlxrsfwpll()) {
         for (String var6 : new String[]{"watermark", "fps", "coords", "server", "ping", "armor"}) {
            this.bfdyfdhtikbsjqxdjlj(var6).bdyoawrbljahdmcyqqi(false);
         }

         this.setEnabled(true);
      }

      if (var2 && (var1.equals("coords") || var1.equals("server")) && !this.betpinbnptdsvjyxeme.bmwcsftxhkayxvxszyk()) {
         this.bscvtrqwzgkgwlmtold.bdyoawrbljahdmcyqqi(false);
         this.bwzvuvsjgnklmpjjrli.bdyoawrbljahdmcyqqi(false);
         this.betpinbnptdsvjyxeme.bdyoawrbljahdmcyqqi(true);
      }

      if (var2 && var1.equals("server") && !this.bnvwqzjsyopwoufmerl.bmwcsftxhkayxvxszyk() && !this.bfgigiiiayhqacigdta.bmwcsftxhkayxvxszyk()) {
         this.bnvwqzjsyopwoufmerl.bdyoawrbljahdmcyqqi(true);
      }

      this.bfdyfdhtikbsjqxdjlj(var1).bdyoawrbljahdmcyqqi(var2);
      if (!var2
         && !this.blcwqeadepseckqxsyr.bmwcsftxhkayxvxszyk()
         && !this.bcgxvcrifqjqsvxrakr.bmwcsftxhkayxvxszyk()
         && !this.bbavkrqgdspgwpuplyz("coords")
         && !this.bbavkrqgdspgwpuplyz("server")
         && !this.bhpjbopafosjcenxzax.bmwcsftxhkayxvxszyk()
         && !this.bcdkzvnijbgrgxjfnqu.bmwcsftxhkayxvxszyk()) {
         this.setEnabled(false);
      }
   }

   public barmyywqevseuzkmjfd() {
      super(
         "Info HUD",
         "Coordinates, FPS, speed, passive TPS and a central clock",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bwzvuvsjgnklmpjjrli.bsyfbbcmziiejvzepzp(true);
      this.betpinbnptdsvjyxeme.benumylyzzmtucdkghr(() -> false);
      this.bfvrwosnmfdhgkblucj.benumylyzzmtucdkghr(() -> false);
      this.bqoczgopjivmqrqrsdu.benumylyzzmtucdkghr(() -> false);
      this.bvctixrjlaqloqwlbum.benumylyzzmtucdkghr(() -> false);
      this.bmokkrgibisvsipotln.benumylyzzmtucdkghr(() -> false);
      this.bvonoeximosrbbqumcx.benumylyzzmtucdkghr(() -> this.bapmoiomauinfirnwtw.bzasaihdbjxonxhsoky("Info"));
      this.boudmdzzegzdkwgubne.benumylyzzmtucdkghr(() -> this.bapmoiomauinfirnwtw.bzasaihdbjxonxhsoky("Island"));
      this.bvkaqvyysvwwqwaedqh.bmdswfdromwxdmjjigo().benumylyzzmtucdkghr(() -> this.bapmoiomauinfirnwtw.bzasaihdbjxonxhsoky("Coordinates"));
      this.bagocwsdjzkkmgppqrr.bmdswfdromwxdmjjigo().benumylyzzmtucdkghr(() -> this.bapmoiomauinfirnwtw.bzasaihdbjxonxhsoky("Server"));
      this.bxjrrolorryjbmrloem.bmdswfdromwxdmjjigo().benumylyzzmtucdkghr(() -> this.bapmoiomauinfirnwtw.bzasaihdbjxonxhsoky("Ping"));
      this.byctcynkbxrvukcwlfl.bmdswfdromwxdmjjigo().benumylyzzmtucdkghr(() -> this.bapmoiomauinfirnwtw.bzasaihdbjxonxhsoky("Armor"));
      this.setEnabled(true);
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      String var1 = this.bapmoiomauinfirnwtw.bftnhtyrririhlmzfns();

      return switch (var1) {
         case "Island" -> this.bauuarcchizkualhzmf;
         case "Coordinates" -> this.bvkaqvyysvwwqwaedqh;
         case "Server" -> this.bagocwsdjzkkmgppqrr;
         case "Ping" -> this.bxjrrolorryjbmrloem;
         case "Armor" -> this.byctcynkbxrvukcwlfl;
         default -> this.bcpdywlfulfpctaugke;
      };
   }

   public static void brxpnmzptdkxjeztnus(long var0) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1687 != null && var2.method_18854()) {
         long var3 = System.nanoTime();
         if (bmxwbnytlzycfwsvdas.get() == var2.field_1687 && var0 >= bwrltzlpqxpygukstep && var3 - bxkxowsuodiikhrzlek <= 10000000000L) {
            long var5 = var0 - bwrltzlpqxpygukstep;
            long var7 = var3 - bxkxowsuodiikhrzlek;
            if (var5 != 0L) {
               if (var5 > 0L && var7 > 0L) {
                  bneiwzqewcfmyowsgyx[bjzwzlfbocbytrkqzmz++ % bneiwzqewcfmyowsgyx.length] = Math.clamp(var5 * 1.0E9 / var7, 0.0, 20.0);
                  bzuhphrnhllxiqbxwmn = Math.min(bneiwzqewcfmyowsgyx.length, bzuhphrnhllxiqbxwmn + 1);
                  bzbzryrgxshjikudlxx = null;
               }

               bxkxowsuodiikhrzlek = var3;
               bwrltzlpqxpygukstep = var0;
            }
         } else {
            bmxwbnytlzycfwsvdas = new WeakReference(var2.field_1687);
            bjzwzlfbocbytrkqzmz = 0;
            bzuhphrnhllxiqbxwmn = 0;
            bzbzryrgxshjikudlxx = null;
            bxkxowsuodiikhrzlek = var3;
            bwrltzlpqxpygukstep = var0;
         }
      }
   }

   private String bckbetqutqhjxdhppty() {
      if (this.bxlmatrogqhhngijwkl.method_1542()) {
         return "20 TPS";
      } else if (bmxwbnytlzycfwsvdas.get() == this.bxlmatrogqhhngijwkl.field_1687
         && bzuhphrnhllxiqbxwmn != 0
         && System.nanoTime() - bxkxowsuodiikhrzlek <= 10000000000L) {
         if (bzbzryrgxshjikudlxx == null) {
            double var1 = 0.0;

            for (int var3 = 0; var3 < bzuhphrnhllxiqbxwmn; var3++) {
               var1 += bneiwzqewcfmyowsgyx[var3];
            }

            bzbzryrgxshjikudlxx = String.format(Locale.ROOT, "%.0f TPS", var1 / bzuhphrnhllxiqbxwmn);
         }

         return bzbzryrgxshjikudlxx;
      } else {
         return "-- TPS";
      }
   }

   private int boyhumaqcjyxgrrifqi() {
      long var1 = System.nanoTime();
      double var3 = this.bmfvnjxxtmvvhsuelhp == 0L ? 1.0 : Math.clamp((var1 - this.bmfvnjxxtmvvhsuelhp) / 3.0E8, 0.0, 1.0);
      this.bbnvqcrhlfbpuuerwjj = this.bagbjtqlzryodjeoyzv + (this.brcygzulbfvfgkepdrs - this.bagbjtqlzryodjeoyzv) * var3 * var3 * (3.0 - 2.0 * var3);
      int var5 = Math.max(0, this.bxlmatrogqhhngijwkl.method_47599());
      if (this.brcygzulbfvfgkepdrs < 0.0) {
         this.bbnvqcrhlfbpuuerwjj = this.bagbjtqlzryodjeoyzv = this.brcygzulbfvfgkepdrs = var5;
      } else if (var5 != this.brcygzulbfvfgkepdrs) {
         this.bagbjtqlzryodjeoyzv = this.bbnvqcrhlfbpuuerwjj;
         this.brcygzulbfvfgkepdrs = var5;
         this.bmfvnjxxtmvvhsuelhp = var1;
      }

      return (int)Math.round(this.bbnvqcrhlfbpuuerwjj);
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      if (!this.blcwqeadepseckqxsyr.bmwcsftxhkayxvxszyk() && !this.bauuarcchizkualhzmf.bemlzyvwkqlkwzispbo) {
         this.bauuarcchizkualhzmf.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      } else {
         class_327 var3 = bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(8.0F, this.bxlmatrogqhhngijwkl.field_1772);
         int var4 = this.bvvjsfohvxmiundfxqx(var3) + 37;
         float var5 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
            bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.boudmdzzegzdkwgubne.bhjfvyxsgudcgswdbor()), var4, 20, var1.method_51421(), var1.method_51443()
         );
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bauuarcchizkualhzmf, var5, var4, 20);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().scale(var5, var5);
            this.bkctflqpmnptkckehdv(var1, var3, this.blmmehtxzjmtszoravf(), var3, var1.method_51421() / var5, var1.method_51443() / var5, var5);
         } finally {
            var1.method_51448().popMatrix();
         }
      }

      if (this.bkctflqpmnptkckehdv(this.bcpdywlfulfpctaugke, this.bcgxvcrifqjqsvxrakr.bmwcsftxhkayxvxszyk())) {
         this.bkctflqpmnptkckehdv(
            var1,
            this.bcpdywlfulfpctaugke,
            "fps",
            String.valueOf(this.boyhumaqcjyxgrrifqi()),
            this.bytqwwarnihemqtxffe.bmwcsftxhkayxvxszyk() ? this.bglxoulzjaojpypyppb() : "FPS"
         );
      }

      if (this.bkctflqpmnptkckehdv(this.bvkaqvyysvwwqwaedqh, this.bscvtrqwzgkgwlmtold.bmwcsftxhkayxvxszyk() && this.betpinbnptdsvjyxeme.bmwcsftxhkayxvxszyk())) {
         String var9 = this.bxlmatrogqhhngijwkl.field_1724 == null
            ? "X: 29  Y: 65  Z: 0"
            : "X: "
               + (long)Math.floor(this.bxlmatrogqhhngijwkl.field_1724.method_23317())
               + "  Y: "
               + (long)Math.floor(this.bxlmatrogqhhngijwkl.field_1724.method_23318())
               + "  Z: "
               + (long)Math.floor(this.bxlmatrogqhhngijwkl.field_1724.method_23321());
         this.bkctflqpmnptkckehdv(var1, this.bvkaqvyysvwwqwaedqh, "coords", var9, "");
      }

      if (this.bkctflqpmnptkckehdv(this.bagocwsdjzkkmgppqrr, this.bbavkrqgdspgwpuplyz("server"))) {
         class_642 var10 = this.bxlmatrogqhhngijwkl.method_1558();
         String var12 = var10 == null ? "Singleplayer" : var10.field_3761;
         if (var12.length() > 28) {
            var12 = var12.substring(0, 25) + "...";
         }

         String var14 = this.bnvwqzjsyopwoufmerl.bmwcsftxhkayxvxszyk() ? var12 : this.bckbetqutqhjxdhppty();
         this.bkctflqpmnptkckehdv(
            var1,
            this.bagocwsdjzkkmgppqrr,
            "server",
            var14,
            this.bnvwqzjsyopwoufmerl.bmwcsftxhkayxvxszyk() && this.bfgigiiiayhqacigdta.bmwcsftxhkayxvxszyk() ? this.bckbetqutqhjxdhppty() : ""
         );
      }

      if (this.bkctflqpmnptkckehdv(this.bxjrrolorryjbmrloem, this.bhpjbopafosjcenxzax.bmwcsftxhkayxvxszyk())) {
         int var11 = -1;
         if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
            class_640 var13 = this.bxlmatrogqhhngijwkl.method_1562().method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
            if (var13 != null) {
               var11 = var13.method_2959();
            }
         }

         this.bkctflqpmnptkckehdv(var1, this.bxjrrolorryjbmrloem, "ping", var11 < 0 ? "--" : String.valueOf(var11), "ms");
      }

      this.bvvjsfohvxmiundfxqx(var1);
   }

   private String bglxoulzjaojpypyppb() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return "0.00 BPS";
      } else {
         class_243 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_18798();
         double var2 = this.brykiscczkikhetpeld.bmwcsftxhkayxvxszyk()
            ? var1.method_1033()
            : Math.sqrt(var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350);
         return String.format(Locale.ROOT, "%.2f BPS", var2 * 20.0);
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.ui.bzujzkwqutjsgvveokp var1, boolean var2) {
      if (!var1.bemlzyvwkqlkwzispbo && (!var2 || this.bxlmatrogqhhngijwkl.field_1724 == null)) {
         var1.brtrqdjaojhkiehriqq(0, 0, 0, 0);
         return false;
      } else {
         return true;
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, com.bulletclient.client.ui.bzujzkwqutjsgvveokp var2, String var3, String var4, String var5) {
      class_327 var6 = bcpyxyuobgyvcxqhceh.bfxqezogxjgsojjjzvw(8.0F, this.bxlmatrogqhhngijwkl.field_1772);
      int var7 = var3.equals("fps") ? this.bfxqezogxjgsojjjzvw(var6) * 5 : var6.method_1727(var4);
      int var8 = 30 + var7 + (var5.isEmpty() ? 0 : var6.method_1727(var5) + 7) + 8;
      var8 = Math.max(52, var8);
      float var9 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
         bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(var2.bmdswfdromwxdmjjigo().bhjfvyxsgudcgswdbor()), var8, 20, var1.method_51421(), var1.method_51443()
      );
      float var10 = (float)var2.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor();
      float var11 = (float)var2.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor();
      float var12 = Math.clamp(var10, 0.0F, Math.max(0.0F, var1.method_51421() / var9 - var8));
      float var13 = Math.clamp(var11, 0.0F, Math.max(0.0F, var1.method_51443() / var9 - 20.0F));
      var2.bvdpwmeksstpuskuqac(var9);
      bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var2, var9, var8, 20);
      var2.bhxqotgssmnhsolyerz((var12 - var10) * var9, (var13 - var11) * var9);
      var2.bfxqezogxjgsojjjzvw(var12 * var9, var13 * var9, var8 * var9, 20.0F * var9);
      var1.method_51448().pushMatrix();

      try {
         var1.method_51448().scale(var9, var9);
         var1.method_51448().translate(var12, var13);
         bkctflqpmnptkckehdv(var1, var8, 20);
         com.bulletclient.client.ui.bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(var1, var3, 7, 5, 10, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 23, 6, 1, 8, 654311423);
         int var14 = 30;
         if (var3.equals("fps")) {
            var14 += var7 - var6.method_1727(var4);
         }

         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var6, var4, 8.0F, var14, 6, -657926);
         if (!var5.isEmpty()) {
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var6, var5, 8.0F, 30 + var7 + 7, 6, -5659211);
         }
      } finally {
         var1.method_51448().popMatrix();
      }
   }

   private void bvvjsfohvxmiundfxqx(class_332 var1) {
      if ((this.bcdkzvnijbgrgxjfnqu.bmwcsftxhkayxvxszyk() || this.byctcynkbxrvukcwlfl.bemlzyvwkqlkwzispbo)
         && (this.bxlmatrogqhhngijwkl.field_1724 != null || this.byctcynkbxrvukcwlfl.bemlzyvwkqlkwzispbo)) {
         if (!this.byctcynkbxrvukcwlfl.bemlzyvwkqlkwzispbo) {
            boolean var2 = false;

            for (class_1304 var6 : bqgyzmhitonyrnfqdgc) {
               if (!this.bxlmatrogqhhngijwkl.field_1724.method_6118(var6).method_7960()) {
                  var2 = true;
               }
            }

            if (!var2) {
               this.byctcynkbxrvukcwlfl.brtrqdjaojhkiehriqq(0, 0, 0, 0);
               return;
            }
         }

         class_327 var23 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(7.0F, this.bxlmatrogqhhngijwkl.field_1772);
         byte var24 = 100;
         byte var25 = 38;
         byte var26 = 23;
         float var27 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
            bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.byctcynkbxrvukcwlfl.bmdswfdromwxdmjjigo().bhjfvyxsgudcgswdbor()),
            var24,
            var25,
            var1.method_51421(),
            var1.method_51443()
         );
         float var7 = (float)this.byctcynkbxrvukcwlfl.bsqbgeizkuvoqfzjyux().bhjfvyxsgudcgswdbor();
         float var8 = (float)this.byctcynkbxrvukcwlfl.bmmtzkufvdnzvngjkau().bhjfvyxsgudcgswdbor();
         float var9 = Math.clamp(var7, 0.0F, Math.max(0.0F, var1.method_51421() / var27 - var24));
         float var10 = Math.clamp(var8, 0.0F, Math.max(0.0F, var1.method_51443() / var27 - var25));
         this.byctcynkbxrvukcwlfl.bvdpwmeksstpuskuqac(var27);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.byctcynkbxrvukcwlfl, var27, var24, var25);
         this.byctcynkbxrvukcwlfl.bhxqotgssmnhsolyerz((var9 - var7) * var27, (var10 - var8) * var27);
         this.byctcynkbxrvukcwlfl.bfxqezogxjgsojjjzvw(var9 * var27, var10 * var27, var24 * var27, var25 * var27);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().scale(var27, var27);
            var1.method_51448().translate(var9, var10);
            if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()) {
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, 0, 0, var24, var25, 10, 637534208, 3);
            }

            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, 0, 0, var24, var25, 10, -586412782);
            bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var1, 0, 0, var24, var25, 10, 486539263);

            for (int var11 = 0; var11 < bqgyzmhitonyrnfqdgc.length; var11++) {
               class_1799 var12 = this.bxlmatrogqhhngijwkl.field_1724 == null
                  ? class_1799.field_8037
                  : this.bxlmatrogqhhngijwkl.field_1724.method_6118(bqgyzmhitonyrnfqdgc[var11]);
               if (var12.method_7960() && this.byctcynkbxrvukcwlfl.bemlzyvwkqlkwzispbo) {
                  var12 = new class_1799(ballwbekexsbqmpthky[var11]);
               }

               if (!var12.method_7960()) {
                  int var13 = 4 + var11 * var26;
                  var1.method_51427(var12, var13 + (var26 - 16) / 2, 4);
                  int var14 = var12.method_7963() ? Math.clamp(var12.method_7936() - var12.method_7919(), 0, var12.method_7936()) : 0;
                  String var15 = var12.method_7963() ? String.valueOf(var14) : "--";
                  float var16 = var12.method_7963() && var12.method_7936() > 0 ? (float)var14 / var12.method_7936() : 1.0F;
                  int var17 = var16 <= 0.15F ? -38532 : (var16 <= 0.35F ? -602248 : -724486);
                  var15 = bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var23, var15, var26 - 3);
                  bsuarjermwysahufyfd.bqvfnbleutdmpguxhqn(var1, var23, var15, var13 + (var26 - var23.method_1727(var15)) / 2, 23, 11, var17);
                  int var18 = var26 - 6;
                  int var19 = Math.round(var18 * var16);
                  bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, var13 + 3, 21, var18, 1, 1, 1144664395);
                  if (var19 > 0) {
                     bzymntlblsnqldtneim.benumylyzzmtucdkghr(
                        var1, var13 + 3, 21, var19, 1, 1, var16 <= 0.35F ? var17 : bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
                     );
                  }
               }
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      } else {
         this.byctcynkbxrvukcwlfl.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2) {
      if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, 0, 0, var1, var2, var2 / 2, 1006632960, 3);
      }

      if (!borvalxlozrjhuuxjgq.bqvfnbleutdmpguxhqn(var0, 0, 0, var1, var2, -368308974, 620756991)) {
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var0, 0, 0, var1, var2, var2 / 2, -368308974);
         bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(var0, 0, 0, var1, var2, var2 / 2, 620756991);
      }
   }

   private int bkctflqpmnptkckehdv(class_327 var1, List<String> var2) {
      return var2.isEmpty() ? 0 : 19 + var2.stream().mapToInt(var1::method_1727).sum() + (var2.size() - 1) * 9;
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, List<String> var3, int var4, int var5, boolean var6) {
      int var7 = this.bkctflqpmnptkckehdv(var2, var3);
      int var8 = bxlrbwggitbjmynjyzm.accent();
      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var4, var5, var7, 15, 5, -737012707);
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var4 + 2, var5 + 1, Math.min(23, var7 - 4), 13);

      try {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var4 + 2, var5 + 1, 23, 13, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var8, 0.17F), 1184797);
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      bsyfbbcmziiejvzepzp.bkctflqpmnptkckehdv(var1, var6 ? "hud_player" : "hud_world", var4 + 5, var5 + 4, 7.0F, var8);
      int var9 = var4 + 15;

      for (int var10 = 0; var10 < var3.size(); var10++) {
         if (var10 > 0) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var9 + 3, var5 + 7, 2, 2, 1, -6578258);
            var9 += 9;
         }

         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var2, (String)var3.get(var10), 7.0F, var9, var5 + 4, -1250315);
         var9 += var2.method_1727((String)var3.get(var10));
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, String var3, class_327 var4, float var5, float var6, float var7) {
      int var8 = this.bvvjsfohvxmiundfxqx(var4) + 37;
      float var9 = (var5 - var8) * 0.5F + (float)this.bvctixrjlaqloqwlbum.bhjfvyxsgudcgswdbor();
      float var10 = Math.clamp(var9, 0.0F, Math.max(0.0F, var5 - var8));
      float var11 = Math.clamp((float)this.bmokkrgibisvsipotln.bhjfvyxsgudcgswdbor(), 0.0F, Math.max(0.0F, var6 - 20.0F));
      this.bauuarcchizkualhzmf.bvdpwmeksstpuskuqac(var7);
      this.bauuarcchizkualhzmf.bhxqotgssmnhsolyerz((var10 - var9) * var7, (var11 - this.bmokkrgibisvsipotln.bhjfvyxsgudcgswdbor()) * var7);
      this.bauuarcchizkualhzmf.bfxqezogxjgsojjjzvw(var10 * var7, var11 * var7, var8 * var7, 20.0F * var7);
      Matrix3x2fStack var12 = var1.method_51448();
      var12.pushMatrix();
      var12.translate(var10, var11);

      try {
         bkctflqpmnptkckehdv(var1, var8, 20);
         com.bulletclient.client.ui.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, 6, 4, 12, 1.0F);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 24, 6, 1, 8, 654311423);
         int var13 = 30;
         int var14 = this.bfxqezogxjgsojjjzvw(var4);

         for (int var15 = 0; var15 < var3.length(); var15++) {
            String var16 = var3.substring(var15, var15 + 1);
            int var17 = var3.charAt(var15) == ':' ? var4.method_1727(var16) : var14;
            bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var4, var16, 8.0F, var13 + (var17 - var4.method_1727(var16)) / 2, 6, -657926);
            var13 += var17;
         }
      } finally {
         var12.popMatrix();
      }
   }

   private String blmmehtxzjmtszoravf() {
      long var1 = System.currentTimeMillis() / 1000L;
      if (var1 != this.blyqbpqmtnpzdelinnv) {
         this.blyqbpqmtnpzdelinnv = var1;
         this.bbtuwpyxyvriuksjrkv = LocalTime.now().format(bosthdeupuogerzlqmm);
      }

      return this.bbtuwpyxyvriuksjrkv;
   }

   private int bfxqezogxjgsojjjzvw(class_327 var1) {
      if (var1 != this.bycpekkbexjgwwarimg || var1 == this.bxlmatrogqhhngijwkl.field_1772) {
         this.bycpekkbexjgwwarimg = var1;
         this.bhiyauokggajkwucjqf = 0;

         for (char var2 = '0'; var2 <= '9'; var2++) {
            this.bhiyauokggajkwucjqf = Math.max(this.bhiyauokggajkwucjqf, var1.method_1727(String.valueOf(var2)));
         }
      }

      return this.bhiyauokggajkwucjqf;
   }

   private int bvvjsfohvxmiundfxqx(class_327 var1) {
      return this.bfxqezogxjgsojjjzvw(var1) * 4 + var1.method_1727(":");
   }
}
