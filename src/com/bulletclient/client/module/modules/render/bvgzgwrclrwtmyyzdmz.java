package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bxrkehpoffnnhtwvapd;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;

public final class bvgzgwrclrwtmyyzdmz extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bzwimpqhkiquklkzymt;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx brovvvxfahnbgwsgtyx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwfkzffhlfkvkcbrkmb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bibdbejmntyhbkurkke;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bobzbxmysqduedpkjoz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgzojvyvzbjhrtskqil;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bghbskidnolfsbdjacg;
   private bxrkehpoffnnhtwvapd.bkctflqpmnptkckehdv bwbapenqpbyxmwdadol;
   private int[] colors = new int[0];
   private double bibrnkhzoplinbyvpva = Double.NaN;
   private double bzisfnpwcmwvjpocmua = Double.NaN;

   public bvgzgwrclrwtmyyzdmz() {
      super(
         "ChinaHat",
         "A soft glowing cone hat with theme-linked colors",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bwfkzffhlfkvkcbrkmb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Self", true));
      this.bibdbejmntyhbkurkke = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Other Players", false));
      this.bzwimpqhkiquklkzymt = this.add(new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Palette", "Theme", "Theme", "Rainbow", "Custom"));
      this.brovvvxfahnbgwsgtyx = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.85F, 0.2F, 0.3F));
      this.brovvvxfahnbgwsgtyx.benumylyzzmtucdkghr(() -> this.bzwimpqhkiquklkzymt.bzasaihdbjxonxhsoky("Custom"));
      this.bobzbxmysqduedpkjoz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Radius", 0.55, 0.25, 1.2, false, 0.05));
      this.bgzojvyvzbjhrtskqil = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Height", 0.22, 0.08, 0.6, false, 0.02));
      this.bghbskidnolfsbdjacg = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Opacity", 0.5, 0.15, 0.85, false, 0.05));
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null
         && var2.field_1687 != null
         && (this.bwfkzffhlfkvkcbrkmb.bmwcsftxhkayxvxszyk() || this.bibdbejmntyhbkurkke.bmwcsftxhkayxvxszyk())) {
         if (this.bwbapenqpbyxmwdadol == null
            || this.bibrnkhzoplinbyvpva != this.bobzbxmysqduedpkjoz.bhjfvyxsgudcgswdbor()
            || this.bzisfnpwcmwvjpocmua != this.bgzojvyvzbjhrtskqil.bhjfvyxsgudcgswdbor()) {
            this.bibrnkhzoplinbyvpva = this.bobzbxmysqduedpkjoz.bhjfvyxsgudcgswdbor();
            this.bzisfnpwcmwvjpocmua = this.bgzojvyvzbjhrtskqil.bhjfvyxsgudcgswdbor();
            this.bwbapenqpbyxmwdadol = bxrkehpoffnnhtwvapd.bvvjsfohvxmiundfxqx(this.bibrnkhzoplinbyvpva, this.bzisfnpwcmwvjpocmua, 64);
            this.colors = new int[this.bwbapenqpbyxmwdadol.triangles() * 3];
         }

         if (this.bwbapenqpbyxmwdadol.triangles() != 0) {
            float var3 = var2.method_61966().method_60637(false);
            if (!Float.isFinite(var3)) {
               var3 = 0.0F;
            }

            int var4 = this.bzwimpqhkiquklkzymt.bzasaihdbjxonxhsoky("Theme")
               ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
               : (
                  this.bzwimpqhkiquklkzymt.bzasaihdbjxonxhsoky("Rainbow")
                     ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(0.12, 0.0, 1.0F)
                     : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                        this.brovvvxfahnbgwsgtyx.bpvqghyyqcbnbqxnzhb(),
                        this.brovvvxfahnbgwsgtyx.bdbvqfgrrnlykvtdejv(),
                        this.brovvvxfahnbgwsgtyx.bceshbgawqaxmizvrdy(),
                        1.0F
                     )
               );
            int var5 = this.bzwimpqhkiquklkzymt.bzasaihdbjxonxhsoky("Theme") ? bxlrbwggitbjmynjyzm.bujwouqxkzuxfblltkd() : brtrqdjaojhkiehriqq(var4, 0.62F);
            boolean var6 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
            boolean var7 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();
            boolean var8 = bgcwxjkavapwgrndxbe.bfvocbusdehjxkgkbwj();

            try {
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(false);
               bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(true);
               boolean var9 = var2.method_1560() == var2.field_1724 && var2.field_1690.method_31044().method_31034();
               if (this.bwfkzffhlfkvkcbrkmb.bmwcsftxhkayxvxszyk() && !var9) {
                  this.bkctflqpmnptkckehdv(var1, var2.field_1724, var3, var4, var5);
               }

               if (this.bibdbejmntyhbkurkke.bmwcsftxhkayxvxszyk()) {
                  int var10 = 0;

                  for (class_1657 var12 : var2.field_1687.method_18456()) {
                     if (var12 != var2.field_1724
                        && !var12.method_7325()
                        && var12.method_5805()
                        && !var12.method_31481()
                        && !(var12.method_5858(var2.field_1724) > 4096.0)
                        && this.bkctflqpmnptkckehdv(var1, var12, var3, var4, var5)) {
                        if (++var10 >= 24) {
                           break;
                        }
                     }
                  }
               }
            } finally {
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var6);
               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var7);
               bgcwxjkavapwgrndxbe.byfbkffefszbolnfgdo(var8);
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(WorldRenderContext var1, class_1657 var2, float var3, int var4, int var5) {
      if (var2.method_5805() && !var2.method_31481() && !var2.method_7325()) {
         class_243 var6 = var2.method_30950(var3).method_1031(0.0, var2.method_17682() + 0.025, 0.0);
         if (Double.isFinite(var6.field_1352) && Double.isFinite(var6.field_1351) && Double.isFinite(var6.field_1350)) {
            if (!bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(
               new class_238(
                  var6.field_1352 - this.bibrnkhzoplinbyvpva - 0.08,
                  var6.field_1351 - 0.02,
                  var6.field_1350 - this.bibrnkhzoplinbyvpva - 0.08,
                  var6.field_1352 + this.bibrnkhzoplinbyvpva + 0.08,
                  var6.field_1351 + this.bzisfnpwcmwvjpocmua + 0.03,
                  var6.field_1350 + this.bibrnkhzoplinbyvpva + 0.08
               )
            )) {
               return false;
            } else {
               float var7 = (float)this.bghbskidnolfsbdjacg.bhjfvyxsgudcgswdbor();
               double var8 = (var2.field_6012 + var3) * 0.018;

               for (int var10 = 0; var10 < this.bwbapenqpbyxmwdadol.triangles(); var10++) {
                  double var11 = (Math.PI * 2) * var10 / this.bwbapenqpbyxmwdadol.triangles();
                  int var13 = bkctflqpmnptkckehdv(var4, var5, (float)(0.5 + Math.sin(var11 + var8) * 0.28));
                  int var14 = bkctflqpmnptkckehdv(var4, var5, (float)(0.5 + Math.sin(var11 + var8 + 0.1) * 0.28));
                  this.colors[var10 * 3] = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var4, var7);
                  this.colors[var10 * 3 + 1] = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var14, var7 * 0.42F);
                  this.colors[var10 * 3 + 2] = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var13, var7 * 0.42F);
               }

               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var1.matrices(), var1.consumers(), var6, this.bwbapenqpbyxmwdadol.xyz(), this.colors, this.bwbapenqpbyxmwdadol.triangles()
               );
               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(true);
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var1.matrices(),
                  var1.consumers(),
                  var6.method_1031(0.0, 0.001, 0.0),
                  this.bibrnkhzoplinbyvpva,
                  0.014F,
                  0.045F,
                  0.42F,
                  bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var4, var7 * 0.9F),
                  64
               );
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static int brtrqdjaojhkiehriqq(int var0, float var1) {
      return 0xFF000000 | Math.round((var0 >>> 16 & 0xFF) * var1) << 16 | Math.round((var0 >>> 8 & 0xFF) * var1) << 8 | Math.round((var0 & 0xFF) * var1);
   }

   private static int bkctflqpmnptkckehdv(int var0, int var1, float var2) {
      int var3 = Math.round((var0 >>> 16 & 0xFF) * (1.0F - var2) + (var1 >>> 16 & 0xFF) * var2);
      int var4 = Math.round((var0 >>> 8 & 0xFF) * (1.0F - var2) + (var1 >>> 8 & 0xFF) * var2);
      int var5 = Math.round((var0 & 0xFF) * (1.0F - var2) + (var1 & 0xFF) * var2);
      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }
}
