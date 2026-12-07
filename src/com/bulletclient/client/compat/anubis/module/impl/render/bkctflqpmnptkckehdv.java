package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9848;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv
   extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv
   implements com.bulletclient.client.compat.anubis.module.benumylyzzmtucdkghr {
   private static final String blabnxjforiljoteofi = "Heartbeat";
   private static final String bgfqmtxiaubztzmriek = "Breath";
   private static final String bouwatznuumxijlihbu = "Steady";
   private static final String bgsmzwijcvevbsosoiu = "Theme";
   private static final String bewmfkodkdacimwbcwl = "Manual";
   private static final int byapfhwiarpvkghietl = -16777216;
   private static final int boyqsccijamlqoolnmx = -1;
   private static final float bbichfgnxicfpvdtduu = 0.5F;
   private static final float bwtdjrzcbwzxlhnzeze = 5.0F;
   private static final float buugcbsiqaozrzfviwm = 2.6F;
   private static final float bfnhdqfxtnbwlvjlhyz = 12.0F;
   private static final float bprmzetjgznnaqdnnik = 64.0F;
   private static final float buwzispvqkjblldhina = 150.0F;
   private static final float bozgtuqsciwaxlezjmf = 0.2F;
   private static final float bqzaslafasgweaaxirw = 0.065F;
   private static final long bbwrchyhnfrvbwkdvzx = 250000000L;
   private static final float btufivqtlhtwbrhpgbd = (float) (Math.PI * 2);
   private static final float[] bbhutpkelnjucqdbbzo = new float[]{1.0F, 0.55F, 0.22F};
   private static final float[] bcizflildpkirjxawjk = new float[]{0.5F, 0.34F, 0.3F};
   private final bvgzgwrclrwtmyyzdmz bnfarecwiotrempgzao = this.bkctflqpmnptkckehdv(
      "warn-below", new bvgzgwrclrwtmyyzdmz("Warn Below", 7.0F, 2.0F, 20.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bogrevlxvbinstacecs = this.bkctflqpmnptkckehdv(
      "count-absorption", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Count Absorption", true)
   );
   private final bqvfnbleutdmpguxhqn bjxfhelsyaxakkmrjry = this.bkctflqpmnptkckehdv(
      "pulse", new bqvfnbleutdmpguxhqn("Pulse", "Heartbeat", "Heartbeat", "Breath", "Steady")
   );
   private final bvgzgwrclrwtmyyzdmz bcamkpdgclkhrwpsfpw = this.bkctflqpmnptkckehdv(
      "intensity", new bvgzgwrclrwtmyyzdmz("Intensity", 0.7F, 0.2F, 1.0F).bvgzgwrclrwtmyyzdmz(0.05F)
   );
   private final bvgzgwrclrwtmyyzdmz bztzypyeknzvnaeiwdh = this.bkctflqpmnptkckehdv(
      "reach", new bvgzgwrclrwtmyyzdmz("Reach", 0.16F, 0.06F, 0.35F).bvgzgwrclrwtmyyzdmz(0.01F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bdxiameahhmdfnwysdg = this.bkctflqpmnptkckehdv(
      "edge-line", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Edge Line", true)
   );
   private final bqvfnbleutdmpguxhqn bsvshanteqbawjupvui = this.bkctflqpmnptkckehdv("color", new bqvfnbleutdmpguxhqn("Color", "Theme", "Theme", "Manual"));
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm btawwswdgjsojdymeft = this.bkctflqpmnptkckehdv(
      "glow-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Glow Color", -13338378)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm brirlwtwqwsbmrafpja = this.bkctflqpmnptkckehdv(
      "edge-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Edge Color", -5650177)
   );
   private float butbsuhgabbqxzekhii;
   private float bgthxlxnmxqotvbqhul;
   private float brudulaqgmqbneocawe;
   private long bpwzdcruzbvwmflizif;

   public bkctflqpmnptkckehdv() {
      super(
         "low-health-warning",
         "Low Health Warning",
         "Flashes the screen edges when your health is low.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bbztbqkxiecxvuoigeg
      );
      this.btawwswdgjsojdymeft.bkctflqpmnptkckehdv(this::bwhwfvluddzfkwwokop);
      this.brirlwtwqwsbmrafpja.bkctflqpmnptkckehdv(() -> this.bdxiameahhmdfnwysdg.bmwcsftxhkayxvxszyk() && this.bwhwfvluddzfkwwokop());
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.butbsuhgabbqxzekhii = 0.0F;
      this.bgthxlxnmxqotvbqhul = 0.0F;
      this.brudulaqgmqbneocawe = 0.0F;
      this.bpwzdcruzbvwmflizif = 0L;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.butbsuhgabbqxzekhii = 0.0F;
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bjxdqckuiesknxsfats();
   }

   @Override
   public boolean bbcnwnsagshdshpfueg() {
      return this.blnkycjhotsdbmeggss();
   }

   @Override
   public void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var1, float var2, float var3) {
      class_310 var7 = class_310.method_1551();
      float var8 = Math.min(Math.max(com.bulletclient.client.compat.anubis.support.bvvjsfohvxmiundfxqx.bnodjjmkijhlnichxfc().bcjvirxqexlbxrxpcub(), 0.0F), 0.1F);
      long var9 = System.nanoTime();
      if (var9 - this.bpwzdcruzbvwmflizif > 250000000L) {
         this.butbsuhgabbqxzekhii = 0.0F;
         this.brudulaqgmqbneocawe = 0.0F;
      }

      this.bpwzdcruzbvwmflizif = var9;
      class_746 var11 = var7.field_1724;
      boolean var12 = var11 == null || var11.method_29504();
      float var13 = 0.0F;
      float var5;
      float var6;
      if (!var12
         && !var7.field_1690.field_1842
         && !var11.method_7325()
         && !var11.method_31549().field_7480
         && (var6 = var11.method_6032() + (this.bogrevlxvbinstacecs.bmwcsftxhkayxvxszyk() ? var11.method_6067() : 0.0F))
            < (var5 = this.bnfarecwiotrempgzao.bxnuxyapljbjsoudumb())) {
         var13 = 1.0F;
         this.bgthxlxnmxqotvbqhul = Math.max(0.0F, Math.min(1.0F, (var5 - var6) / var5));
      }

      float var14 = var12 ? 12.0F : (var13 > this.butbsuhgabbqxzekhii ? 5.0F : 2.6F);
      this.butbsuhgabbqxzekhii = this.butbsuhgabbqxzekhii + (var13 - this.butbsuhgabbqxzekhii) * (1.0F - (float)Math.exp(-var14 * var8));
      if (this.butbsuhgabbqxzekhii < 0.003F && var13 == 0.0F) {
         this.butbsuhgabbqxzekhii = 0.0F;
         this.brudulaqgmqbneocawe = 0.0F;
      } else {
         float var15 = 64.0F + 86.0F * this.bgthxlxnmxqotvbqhul;
         if (this.bjxfhelsyaxakkmrjry.bzasaihdbjxonxhsoky("Breath")) {
            var15 *= 0.5F;
         }

         this.brudulaqgmqbneocawe = (this.brudulaqgmqbneocawe + var8 * var15 / 60.0F) % 1.0F;
         float var16 = this.beoczkrztkeqinsydnn();
         float var17 = this.butbsuhgabbqxzekhii * this.butbsuhgabbqxzekhii * (3.0F - 2.0F * this.butbsuhgabbqxzekhii);
         float var18 = this.bcamkpdgclkhrwpsfpw.bxnuxyapljbjsoudumb() * var17 * (0.45F + 0.55F * this.bgthxlxnmxqotvbqhul);
         float var19 = this.bztzypyeknzvnaeiwdh.bxnuxyapljbjsoudumb() * Math.min(var2, var3) * (1.0F + 0.12F * var16);
         boolean var20 = this.bwhwfvluddzfkwwokop();
         int var21 = var20 ? 0 : bxlrbwggitbjmynjyzm.accent();
         int var22 = com.bulletclient.client.compat.anubis.gui.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(
            var20 ? this.btawwswdgjsojdymeft.bvvnfqgeosrpuksupcb() | 0xFF000000 : var21
         );

         for (int var23 = 0; var23 < bbhutpkelnjucqdbbzo.length; var23++) {
            float var4 = var18 * bcizflildpkirjxawjk[var23] * (0.6F + 0.4F * var16);
            bkctflqpmnptkckehdv(var1, var2, var3, var19 * bbhutpkelnjucqdbbzo[var23], bkctflqpmnptkckehdv(var22, var4));
         }

         if (this.bdxiameahhmdfnwysdg.bmwcsftxhkayxvxszyk()) {
            float var26 = Math.max(2.0F, var19 * 0.07F);
            float var25 = this.bcamkpdgclkhrwpsfpw.bxnuxyapljbjsoudumb() * var17 * (0.2F + 0.55F * var16);
            int var24 = var20 ? this.brirlwtwqwsbmrafpja.bvvnfqgeosrpuksupcb() | 0xFF000000 : class_9848.method_61319(0.5F, var21, -1);
            bkctflqpmnptkckehdv(
               var1, var2, var3, var26, bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.gui.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(var24), var25)
            );
         }
      }
   }

   private float beoczkrztkeqinsydnn() {
      if (this.bjxfhelsyaxakkmrjry.bzasaihdbjxonxhsoky("Steady")) {
         return 0.35F;
      } else {
         return this.bjxfhelsyaxakkmrjry.bzasaihdbjxonxhsoky("Breath")
            ? 0.5F - 0.5F * (float)Math.cos((float) (Math.PI * 2) * this.brudulaqgmqbneocawe)
            : Math.min(1.0F, bkctflqpmnptkckehdv(this.brudulaqgmqbneocawe, 0.0F) + 0.62F * bkctflqpmnptkckehdv(this.brudulaqgmqbneocawe, 0.2F));
      }
   }

   private static float bkctflqpmnptkckehdv(float var0, float var1) {
      float var2 = Math.abs(var0 - var1);
      var2 = Math.min(var2, 1.0F - var2) / 0.065F;
      return (float)Math.exp(-var2 * var2);
   }

   private boolean bwhwfvluddzfkwwokop() {
      return this.bsvshanteqbawjupvui.bzasaihdbjxonxhsoky("Manual");
   }

   private static int bkctflqpmnptkckehdv(int var0, float var1) {
      int var2 = Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, var1)));
      return var0 & 16777215 | var2 << 24;
   }

   private static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.support.benumylyzzmtucdkghr var0, float var1, float var2, float var3, int var4) {
      if (!(var3 < 1.0F) && var4 >>> 24 != 0) {
         int var5 = var4 & 16777215;
         var0.bkctflqpmnptkckehdv(0.0F, 0.0F, var1, var3, var4, var4, var5, var5);
         var0.bkctflqpmnptkckehdv(0.0F, var2 - var3, var1, var2, var5, var5, var4, var4);
         var0.bkctflqpmnptkckehdv(0.0F, 0.0F, var3, var2, var4, var5, var5, var4);
         var0.bkctflqpmnptkckehdv(var1 - var3, 0.0F, var1, var2, var5, var4, var4, var5);
      }
   }
}
