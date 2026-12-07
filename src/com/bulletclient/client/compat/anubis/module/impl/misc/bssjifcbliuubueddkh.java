package com.bulletclient.client.compat.anubis.module.impl.misc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;

@Environment(EnvType.CLIENT)
public final class bssjifcbliuubueddkh
   extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv
   implements com.bulletclient.client.compat.anubis.module.benumylyzzmtucdkghr {
   private static final int bhfkwyxvlaneicwvarz = 128;
   private static final long bwrflhubujxehvgzcxq = 2000L;
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bxeoqrzhizjkdhdcazt = this.bkctflqpmnptkckehdv(
      "color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Near Color", -34304)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bpojeqoydnkypuvbmdh = this.bkctflqpmnptkckehdv(
      "far-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Far Color", -11688961)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bxshgibgrplowrgioze = this.bkctflqpmnptkckehdv(
      "fade-distance",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Fade Distance", 192.0F, 32.0F, 512.0F).bvgzgwrclrwtmyyzdmz(8.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bqhvkcsqpzqpexkxqgg = this.bkctflqpmnptkckehdv(
      "range", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Range", 512.0F, 64.0F, 1024.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx banfuoaaupyrxjtadpo = this.bkctflqpmnptkckehdv(
      "tracers", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Chunk Tracers", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bjmeuuhjvlerpkmxzzz = this.bkctflqpmnptkckehdv(
      "tracer-count", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Tracer Count", 3.0F, 1.0F, 8.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bixeolodvqgwfcsiywa = this.bkctflqpmnptkckehdv(
      "advanced-finder", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Advanced Finder", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bfjtlhlnwbwiulitsrk = this.bkctflqpmnptkckehdv(
      "show-probes", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Show Probes", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bkegnveisqueexsdszo = this.bkctflqpmnptkckehdv(
      "probe-style", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Probe Style", "Dots", "Dots", "Cubes", "Pulses")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz binplcbrisixjqplwje = this.bkctflqpmnptkckehdv(
      "missing-from",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Mark Missing From %", 60.0F, 30.0F, 100.0F).bvgzgwrclrwtmyyzdmz(5.0F)
   );
   private final bkctflqpmnptkckehdv behbsjsftovhlaetawm = new bkctflqpmnptkckehdv(this);
   private final bhchzcpptyvoksmewkr belhlmizbtjdzqkdiro = new bhchzcpptyvoksmewkr();
   private int bomvfzzhjihhoxdasen;
   private class_2338 bksffydcfsmuoipdkmc;
   private double boujqyzyrbgjbdrjuvi;
   private long bxpsddutmeypakpzbxi;

   public bssjifcbliuubueddkh() {
      super(
         "netherite-finder",
         "Netherite Finder",
         "Boxes Nether chunk sections hiding ancient debris.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bmptaypabtwkqrzonfw
      );
      this.brxpnmzptdkxjeztnus().bdyoawrbljahdmcyqqi(false);
      this.bjmeuuhjvlerpkmxzzz.bkctflqpmnptkckehdv(this.banfuoaaupyrxjtadpo::bmwcsftxhkayxvxszyk);
      this.bfjtlhlnwbwiulitsrk.bkctflqpmnptkckehdv(this.bixeolodvqgwfcsiywa::bmwcsftxhkayxvxszyk);
      this.bkegnveisqueexsdszo.bkctflqpmnptkckehdv(() -> this.bixeolodvqgwfcsiywa.bmwcsftxhkayxvxszyk() && this.bfjtlhlnwbwiulitsrk.bmwcsftxhkayxvxszyk());
      this.binplcbrisixjqplwje.bkctflqpmnptkckehdv(() -> this.bixeolodvqgwfcsiywa.bmwcsftxhkayxvxszyk() && this.bfjtlhlnwbwiulitsrk.bmwcsftxhkayxvxszyk());
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bvpngsizhknutdzafhd();
      this.bxpsddutmeypakpzbxi = 0L;
      com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this::onCandidate);
      com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this::onRevealed);
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bvpngsizhknutdzafhd();
      this.bxpsddutmeypakpzbxi = 0L;
      this.behbsjsftovhlaetawm.bhxqotgssmnhsolyerz(class_310.method_1551());
      this.belhlmizbtjdzqkdiro.bupjcdexpmkvgzzrtxp();
      com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.btewvctgzwuxdhjclwb();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(null);
      com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(null);
      this.behbsjsftovhlaetawm.bhxqotgssmnhsolyerz(class_310.method_1551());
      this.belhlmizbtjdzqkdiro.bupjcdexpmkvgzzrtxp();
   }

   private void onRevealed(class_2338 var1) {
      if (this.behbsjsftovhlaetawm.bkctflqpmnptkckehdv(var1)) {
         this.belhlmizbtjdzqkdiro.bkctflqpmnptkckehdv(var1, this.bxeoqrzhizjkdhdcazt.bvvnfqgeosrpuksupcb());
      }
   }

   private void onCandidate(com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      if (this.bcegkuhgrmydzajylsm()) {
         class_2338 var4 = new class_2338((var1.chunkX() << 4) + 8, (var1.sectionY() << 4) + 8, (var1.chunkZ() << 4) + 8);
         this.bomvfzzhjihhoxdasen++;
         class_310 var5 = class_310.method_1551();
         double var2 = var5.field_1724 != null ? var5.field_1724.method_5649(var4.method_10263(), var4.method_10264(), var4.method_10260()) : 0.0;
         if (this.bksffydcfsmuoipdkmc == null || var2 < this.boujqyzyrbgjbdrjuvi) {
            this.bksffydcfsmuoipdkmc = var4;
            this.boujqyzyrbgjbdrjuvi = var2;
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      this.bkmmzepuxmyrrxkhvvj();
      class_310 var2 = class_310.method_1551();
      this.behbsjsftovhlaetawm.bjbuqboszjjecjhwvtr(var2);
      if (this.bixeolodvqgwfcsiywa.bmwcsftxhkayxvxszyk()) {
         if (!this.behbsjsftovhlaetawm.armed()) {
            this.behbsjsftovhlaetawm.bvwqtmkmqruaandthwk();
         }

         this.behbsjsftovhlaetawm.bgwhwihbukxgcmfkmlw(var2);
      } else if (this.behbsjsftovhlaetawm.armed()) {
         this.behbsjsftovhlaetawm.bzkstwxwvmfnbzwwxya(var2);
      }
   }

   private void bkmmzepuxmyrrxkhvvj() {
      if (this.bomvfzzhjihhoxdasen != 0) {
         if (!this.bcegkuhgrmydzajylsm()) {
            this.bvpngsizhknutdzafhd();
         } else {
            long var1 = System.currentTimeMillis();
            if (var1 - this.bxpsddutmeypakpzbxi >= 2000L) {
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  this,
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bgwhwihbukxgcmfkmlw(this.bomvfzzhjihhoxdasen)
                     .bgwhwihbukxgcmfkmlw(" new hidden-debris chunk" + (this.bomvfzzhjihhoxdasen == 1 ? " " : "s "))
                     .bvgzgwrclrwtmyyzdmz("found")
                     .bgwhwihbukxgcmfkmlw(", nearest at ")
                     .bkctflqpmnptkckehdv(
                        this.bksffydcfsmuoipdkmc.method_10263(), this.bksffydcfsmuoipdkmc.method_10264(), this.bksffydcfsmuoipdkmc.method_10260()
                     )
               );
               this.bvpngsizhknutdzafhd();
               this.bxpsddutmeypakpzbxi = var1;
            }
         }
      }
   }

   private void bvpngsizhknutdzafhd() {
      this.bomvfzzhjihhoxdasen = 0;
      this.bksffydcfsmuoipdkmc = null;
      this.boujqyzyrbgjbdrjuvi = Double.MAX_VALUE;
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender3D(com.bulletclient.client.compat.anubis.event.impl.bdyoawrbljahdmcyqqi var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1687 != null
         && var2.field_1724 != null
         && com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bvgzgwrclrwtmyyzdmz(var2.field_1687)) {
         class_243 var3 = var2.field_1724.method_5836(var1.bnrixwrapfitbahpkvn);
         double var4 = this.bqhvkcsqpzqpexkxqgg.bxnuxyapljbjsoudumb();
         Object var6 = new ArrayList();

         for (com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var8 : com.bulletclient.client.compat.anubis.util.netherite.benumylyzzmtucdkghr.bgqtryiycsrotboqiyi()) {
            double var9;
            double var11;
            double var13;
            class_238 var15;
            double var16;
            if (!this.behbsjsftovhlaetawm.bkctflqpmnptkckehdv(var8)
               && (
                     var16 = Math.sqrt(
                        bkctflqpmnptkckehdv(
                           var15 = new class_238(
                              var13 = var8.chunkX() * 16.0,
                              var11 = var8.sectionY() * 16.0,
                              var9 = var8.chunkZ() * 16.0,
                              var13 + 16.0,
                              var11 + 16.0,
                              var9 + 16.0
                           ),
                           var3
                        )
                     )
                  )
                  <= var4) {
               var6.add(new bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var15, var16, this.behbsjsftovhlaetawm.benumylyzzmtucdkghr(var8)));
            }
         }

         var6.sort(Comparator.comparingDouble(bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw::distance));
         if (var6.size() > 128) {
            var6 = var6.subList(0, 128);
         }

         bhchzcpptyvoksmewkr.benumylyzzmtucdkghr var18 = new bhchzcpptyvoksmewkr.benumylyzzmtucdkghr(
            this.bxeoqrzhizjkdhdcazt.bvvnfqgeosrpuksupcb(),
            this.bpojeqoydnkypuvbmdh.bvvnfqgeosrpuksupcb(),
            this.bxshgibgrplowrgioze.bxnuxyapljbjsoudumb(),
            var4,
            this.bkegnveisqueexsdszo.bftnhtyrririhlmzfns(),
            this.binplcbrisixjqplwje.bxnuxyapljbjsoudumb() / 100.0F,
            this.banfuoaaupyrxjtadpo.bmwcsftxhkayxvxszyk() ? this.bjmeuuhjvlerpkmxzzz.bgchnprwtirmjdwzuhn() : 0,
            this.bfjtlhlnwbwiulitsrk.bmwcsftxhkayxvxszyk()
         );
         this.belhlmizbtjdzqkdiro
            .bkctflqpmnptkckehdv(
               var2,
               var1.bnrixwrapfitbahpkvn,
               var3,
               (List<bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw>)var6,
               List.copyOf(this.behbsjsftovhlaetawm.brhuhhrnfmdkbcfahft()),
               this.behbsjsftovhlaetawm,
               var18
            );
      } else {
         this.belhlmizbtjdzqkdiro.bupjcdexpmkvgzzrtxp();
      }
   }

   @Override
   public boolean bbcnwnsagshdshpfueg() {
      return this.blnkycjhotsdbmeggss() && this.belhlmizbtjdzqkdiro.bagcucvjsrtjjyvbiaa();
   }

   @Override
   public void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var1, float var2, float var3) {
      this.belhlmizbtjdzqkdiro.benumylyzzmtucdkghr(var1, var2, var3);
   }

   private static double bkctflqpmnptkckehdv(class_238 var0, class_243 var1) {
      double var2 = Math.max(0.0, Math.max(var0.field_1323 - var1.field_1352, var1.field_1352 - var0.field_1320));
      double var4 = Math.max(0.0, Math.max(var0.field_1322 - var1.field_1351, var1.field_1351 - var0.field_1325));
      double var6 = Math.max(0.0, Math.max(var0.field_1321 - var1.field_1350, var1.field_1350 - var0.field_1324));
      return var2 * var2 + var4 * var4 + var6 * var6;
   }
}
