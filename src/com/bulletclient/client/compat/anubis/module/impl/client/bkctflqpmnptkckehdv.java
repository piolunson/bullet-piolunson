package com.bulletclient.client.compat.anubis.module.impl.client;

import com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi;
import com.bulletclient.client.compat.anubis.module.benumylyzzmtucdkghr;
import com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw;
import com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx;
import com.bulletclient.client.compat.anubis.util.bgqurtxjxahwllrsdlj;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv implements benumylyzzmtucdkghr {
   private static final long bkmmzepuxmyrrxkhvvj = 1000000L;
   private static final int bvpngsizhknutdzafhd = 9;
   private static volatile boolean bagcucvjsrtjjyvbiaa;
   private static volatile boolean brfggrxufttcbfhfqev;
   private static volatile boolean bwyxqucrouvbvtureoc;
   private static volatile boolean bvkoqxjmaylrctwytgg;
   private final bvvjsfohvxmiundfxqx bzrspmuxkuhgbdloskz = this.bkctflqpmnptkckehdv("optimize-client", new bvvjsfohvxmiundfxqx("Optimize Client", true));
   private final bqvfnbleutdmpguxhqn bnqzpnptqapaitarjbr = this.bkctflqpmnptkckehdv("profile", new bqvfnbleutdmpguxhqn("Profile", "Quality", "Quality", "FPS"));
   private final bvvjsfohvxmiundfxqx btdhkioymrihypufata = this.bkctflqpmnptkckehdv("preserve-visuals", new bvvjsfohvxmiundfxqx("Keep Visuals", true));
   private final bvvjsfohvxmiundfxqx bdejksrmwayuyclfdun = this.bkctflqpmnptkckehdv("show-stats", new bvvjsfohvxmiundfxqx("Show Stats", false));
   private final bvvjsfohvxmiundfxqx bpcylktsnloejmpukwm = this.bkctflqpmnptkckehdv("frustum-culling", new bvvjsfohvxmiundfxqx("Frustum Culling", true));
   private final bvgzgwrclrwtmyyzdmz bjkmskpllaomkbxbxin = this.bkctflqpmnptkckehdv(
      "scan-budget-ms", new bvgzgwrclrwtmyyzdmz("Scan Budget ms", 2.0F, 0.5F, 8.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private long bxmscqsqtifqreiblga;
   private long bwjlffzemnhnupsisbb;
   private long bxjghkznnnepmfnhrcp;
   private String bnjcsecaoskfwygvasg = "";
   private String bjderaggywsykvvhajg = "";
   private String btwockaufchpbzjhfrp = "";
   private String bcbazzibbyehjggodax = "";

   public bkctflqpmnptkckehdv() {
      super(
         "performance",
         "FPSBooster",
         "FPS limits background scan work. Keep Visuals preserves effects; turn it off to also lower visual detail.",
         bfxqezogxjgsojjjzvw.bbwrtuxlrckdvsnvxoq
      );
      this.bzrspmuxkuhgbdloskz.bqvfnbleutdmpguxhqn(this::becwcijvkntprarvpxs);
      this.bnqzpnptqapaitarjbr.bqvfnbleutdmpguxhqn(this::becwcijvkntprarvpxs);
      this.btdhkioymrihypufata.bqvfnbleutdmpguxhqn(this::becwcijvkntprarvpxs);
      this.bdejksrmwayuyclfdun.bqvfnbleutdmpguxhqn(this::becwcijvkntprarvpxs);
   }

   public static boolean bfohbwvyecykoggyrai() {
      return bagcucvjsrtjjyvbiaa;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.becwcijvkntprarvpxs();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bagcucvjsrtjjyvbiaa = false;
      brfggrxufttcbfhfqev = false;
      bwyxqucrouvbvtureoc = false;
      bvkoqxjmaylrctwytgg = false;
      this.bnrixwrapfitbahpkvn();
   }

   private void becwcijvkntprarvpxs() {
      boolean var1 = this.blnkycjhotsdbmeggss();
      bagcucvjsrtjjyvbiaa = var1 && this.bzrspmuxkuhgbdloskz.bmwcsftxhkayxvxszyk();
      brfggrxufttcbfhfqev = bagcucvjsrtjjyvbiaa && this.bnqzpnptqapaitarjbr.bzasaihdbjxonxhsoky("FPS");
      bwyxqucrouvbvtureoc = brfggrxufttcbfhfqev && !this.btdhkioymrihypufata.bmwcsftxhkayxvxszyk();
      bvkoqxjmaylrctwytgg = var1 && this.bdejksrmwayuyclfdun.bmwcsftxhkayxvxszyk();
      this.bnrixwrapfitbahpkvn();
   }

   private void bnrixwrapfitbahpkvn() {
      this.bwjlffzemnhnupsisbb = this.bxmscqsqtifqreiblga = this.bxjghkznnnepmfnhrcp = 0L;
      this.bnjcsecaoskfwygvasg = this.bjderaggywsykvvhajg = this.btwockaufchpbzjhfrp = this.bcbazzibbyehjggodax = "";

      for (com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var4 : com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.values()) {
         var4.elapsed = 0L;
      }
   }

   public static boolean bgvhmxwsciufdwwectb() {
      com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv var0 = com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(
         com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.class
      );
      return bagcucvjsrtjjyvbiaa && (var0 == null || var0.bpcylktsnloejmpukwm.bmwcsftxhkayxvxszyk());
   }

   public static long bcrzzofeumkoltukdab() {
      com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv var0 = com.bulletclient.client.compat.anubis.module.bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(
         com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.class
      );
      long var1 = var0 == null ? 2000000L : (long)(var0.bjkmskpllaomkbxbxin.bxnuxyapljbjsoudumb() * 1000000.0F);
      return brfggrxufttcbfhfqev ? Math.min(var1, 1000000L) : var1;
   }

   public static int btktsyzjpevueiiqpxe(int var0) {
      return bwyxqucrouvbvtureoc ? Math.min(var0, 9) : var0;
   }

   public static boolean buqnhhqfbobpqigaewe() {
      return bwyxqucrouvbvtureoc;
   }

   public static boolean bixdjmcqmjqfaeqceiz() {
      return bwyxqucrouvbvtureoc;
   }

   public static int btewvctgzwuxdhjclwb(int var0) {
      return bwyxqucrouvbvtureoc ? Math.min(var0, 1) : var0;
   }

   private static long bkctflqpmnptkckehdv(long var0, long var2) {
      return var0 == 0L ? var2 : var0 + (var2 - var0) / 8L;
   }

   @Override
   public boolean bbcnwnsagshdshpfueg() {
      return this.blnkycjhotsdbmeggss() && this.bdejksrmwayuyclfdun.bmwcsftxhkayxvxszyk();
   }

   @Override
   public void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var1, float var2, float var3) {
      class_310 var4 = class_310.method_1551();
      this.bxmscqsqtifqreiblga = bkctflqpmnptkckehdv(this.bxmscqsqtifqreiblga, bdyoawrbljahdmcyqqi.bhlnjkjecynkkuuajfo());
      this.bwjlffzemnhnupsisbb = bkctflqpmnptkckehdv(this.bwjlffzemnhnupsisbb, var4.method_47600());
      long var5 = System.nanoTime();
      if (var5 >= this.bxjghkznnnepmfnhrcp) {
         String var7 = bagcucvjsrtjjyvbiaa ? this.bnqzpnptqapaitarjbr.bftnhtyrririhlmzfns() : "Standard";
         this.bnjcsecaoskfwygvasg = String.format(
            Locale.ROOT, "%s  ·  %d FPS  ·  Frame %.2f ms", var7, var4.method_47599(), this.bwjlffzemnhnupsisbb / 1000000.0
         );
         this.bjderaggywsykvvhajg = String.format(
            Locale.ROOT,
            "HUD CPU %.2f ms  ·  Projected %.2f ms",
            com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.HUD.elapsed / 1000000.0,
            com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.PROJECTED_HUD.elapsed / 1000000.0
         );
         this.btwockaufchpbzjhfrp = String.format(
            Locale.ROOT,
            "3D CPU  ·  Overlay %.2f ms  ·  Bridge %.2f ms",
            (
                  com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.WORLD_FEATURES.elapsed
                     + com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.WORLD_OVERLAYS.elapsed
               )
               / 1000000.0,
            this.bxmscqsqtifqreiblga / 1000000.0
         );
         this.bcbazzibbyehjggodax = bagcucvjsrtjjyvbiaa
            ? String.format(
               Locale.ROOT,
               "Scans %.2f ms  ·  Queue %d",
               bgqurtxjxahwllrsdlj.bmkidlfjcznggslzmyx() / 1000000.0,
               com.bulletclient.client.compat.anubis.esp.benumylyzzmtucdkghr.pending()
            )
            : "";
         this.bxjghkznnnepmfnhrcp = var5 + 250000000L;
      }

      com.bulletclient.client.compat.anubis.support.bfxqezogxjgsojjjzvw var10 = com.bulletclient.client.compat.anubis.support.bvvjsfohvxmiundfxqx.bsamtmpwrguqsegwtkw();
      float var8 = var10.bpcaafykuvdwwxmcvcg();
      float var9 = Math.max(4.0F, var3 - var8 * (this.bcbazzibbyehjggodax.isEmpty() ? 3 : 4) - 6.0F);
      bkctflqpmnptkckehdv(var1, var10, var8, var2, var9, this.bnjcsecaoskfwygvasg);
      bkctflqpmnptkckehdv(var1, var10, var8, var2, var9 + var8, this.bjderaggywsykvvhajg);
      bkctflqpmnptkckehdv(var1, var10, var8, var2, var9 + var8 * 2.0F, this.btwockaufchpbzjhfrp);
      if (!this.bcbazzibbyehjggodax.isEmpty()) {
         bkctflqpmnptkckehdv(var1, var10, var8, var2, var9 + var8 * 3.0F, this.bcbazzibbyehjggodax);
      }
   }

   private static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var0,
      com.bulletclient.client.compat.anubis.support.bfxqezogxjgsojjjzvw var1,
      float var2,
      float var3,
      float var4,
      String var5
   ) {
      float var6 = var1.bkctflqpmnptkckehdv(var2, Float.MAX_VALUE, 0.0F, var5).x;
      float var7 = Math.max(4.0F, var3 - var6 - 8.0F);
      var0.bkctflqpmnptkckehdv(var1, var2, var7 + 1.0F, var4 + 1.0F, -1610612736, var5);
      var0.bkctflqpmnptkckehdv(var1, var2, var7, var4, -3618616, var5);
   }

   public static enum bkctflqpmnptkckehdv {
      HUD,
      PROJECTED_HUD,
      WORLD_FEATURES,
      WORLD_OVERLAYS;

      private long elapsed;

      public long bympmmfejkiupmgcybq() {
         return com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bvkoqxjmaylrctwytgg ? System.nanoTime() : 0L;
      }

      public void bqvfnbleutdmpguxhqn(long var1) {
         if (var1 != 0L && com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bvkoqxjmaylrctwytgg) {
            this.elapsed = com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this.elapsed, System.nanoTime() - var1
            );
         }
      }

      public void bgzuybapmtnvyoriaaq() {
         if (com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.bvkoqxjmaylrctwytgg) {
            this.elapsed = 0L;
         }
      }
   }
}
