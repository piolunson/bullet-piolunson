package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1113;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_4597.class_4598;

public class bhvdvppnlbjgaonttre extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bvxltgkdjhbzajdhhkx = 64;
   private static final double bwzdjpyulutwdzxqdes = 1.0;
   private static final double bejsbifbwobyaxbksrp = 0.35;
   private static bhvdvppnlbjgaonttre bpiqvphorfaagnlniyn;
   private final ArrayDeque<bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv> bjpohjwmzxobjfzecwh = new ArrayDeque();
   private class_638 bvpcfzgxsyqyncnlusp;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bamheospmpnzcipbimh;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bnolegtomnbabhhiyyt;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bycygowtvhvzxvrccks;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bjrheaygmatopbpjwqz;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzniigcydgivazjgtii;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bgbvcnhfhinmksnjoll;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqorinzvevkdeighsxx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blsqpbkeoaojpaiwrku;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx btsqimyjukdrdlzxonr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzceyquuhjdzckpyfnr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfexgngjtiwuwhmyjst;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvckutjomxhrhpobtli;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwdnsjldkatvtsyzglz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byfnqsjhdcmatjjwgfc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhghvleeacjpeeurjpz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjvdchixpgxtrxfybau;

   public bhvdvppnlbjgaonttre() {
      super(
         "SoundESP",
         "Marks where footsteps, eating, totem pops and block breaks were heard",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.bamheospmpnzcipbimh = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Players", true));
      this.bnolegtomnbabhhiyyt = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Players Color", 1.0F, 0.3F, 0.3F), this.bamheospmpnzcipbimh::bmwcsftxhkayxvxszyk
      );
      this.bycygowtvhvzxvrccks = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hostile", false));
      this.bjrheaygmatopbpjwqz = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Hostile Color", 1.0F, 0.6F, 0.0F), this.bycygowtvhvzxvrccks::bmwcsftxhkayxvxszyk
      );
      this.bzniigcydgivazjgtii = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Neutral", false));
      this.bgbvcnhfhinmksnjoll = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Neutral Color", 0.3F, 1.0F, 0.3F), this.bzniigcydgivazjgtii::bmwcsftxhkayxvxszyk
      );
      this.bqorinzvevkdeighsxx = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Blocks", true));
      this.blsqpbkeoaojpaiwrku = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Break/Place Only", true), this.bqorinzvevkdeighsxx::bmwcsftxhkayxvxszyk
      );
      this.btsqimyjukdrdlzxonr = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Blocks Color", 0.3F, 0.7F, 1.0F), this.bqorinzvevkdeighsxx::bmwcsftxhkayxvxszyk
      );
      this.bzceyquuhjdzckpyfnr = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Labels", true));
      this.bfexgngjtiwuwhmyjst = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      this.bvckutjomxhrhpobtli = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Lifetime", 2.0, 0.5, 10.0, false, 0.5));
      this.bwdnsjldkatvtsyzglz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Distance", 0.5, 0.0, 8.0, false, 0.5));
      this.byfnqsjhdcmatjjwgfc = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Distance", 64.0, 8.0, 256.0, true));
      this.bhghvleeacjpeeurjpz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 2.5, 0.5, 5.0, false, 0.1));
      this.bjvdchixpgxtrxfybau = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Alpha", 0.9, 0.1, 1.0, false, 0.05));
      bpiqvphorfaagnlniyn = this;
   }

   public static void bkctflqpmnptkckehdv(class_1113 var0) {
      bhvdvppnlbjgaonttre var1 = bpiqvphorfaagnlniyn;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && var0 != null && !var0.method_4787()) {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1724 != null && var2.field_1687 != null) {
            class_3419 var3 = var0.method_4774();
            String var4 = var0.method_4775().method_12832();
            boolean var5 = var4.startsWith("entity.player.")
               || var3 == class_3419.field_15248 && var4.startsWith("block.") && var4.endsWith(".step")
               || var4.equals("item.totem.use")
               || var4.startsWith("item.armor.");
            if (var5) {
               var3 = class_3419.field_15248;
            }

            if (var1.bkctflqpmnptkckehdv(var3, var4)) {
               class_243 var6 = new class_243(var0.method_4784(), var0.method_4779(), var0.method_4778());
               if (Double.isFinite(var6.field_1352) && Double.isFinite(var6.field_1351) && Double.isFinite(var6.field_1350)) {
                  double var7 = var1.bwdnsjldkatvtsyzglz.bhjfvyxsgudcgswdbor();
                  if (!(var6.method_1025(var2.field_1724.method_73189()) < var7 * var7)) {
                     double var9 = var1.byfnqsjhdcmatjjwgfc.bhjfvyxsgudcgswdbor();
                     if (!(var6.method_1025(var2.field_1724.method_73189()) > var9 * var9)) {
                        long var11 = System.currentTimeMillis();
                        synchronized (var1.bjpohjwmzxobjfzecwh) {
                           if (var1.bvpcfzgxsyqyncnlusp != var2.field_1687) {
                              var1.bjpohjwmzxobjfzecwh.clear();
                              var1.bvpcfzgxsyqyncnlusp = var2.field_1687;
                           }

                           Iterator var14 = var1.bjpohjwmzxobjfzecwh.iterator();

                           while (var14.hasNext()) {
                              bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var15 = (bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv)var14.next();
                              if (var15.id.equals(var4) && var15.pos.method_1025(var6) < 1.0) {
                                 var14.remove();
                                 break;
                              }
                           }

                           var1.bjpohjwmzxobjfzecwh.addLast(new bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv(var6, var4, var3, var11));

                           while (var1.bjpohjwmzxobjfzecwh.size() > 64) {
                              var1.bjpohjwmzxobjfzecwh.removeFirst();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_3419 var1, String var2) {
      return switch (var1) {
         case field_15248 -> this.bamheospmpnzcipbimh.bmwcsftxhkayxvxszyk();
         case field_15251 -> this.bycygowtvhvzxvrccks.bmwcsftxhkayxvxszyk();
         case field_15254 -> this.bzniigcydgivazjgtii.bmwcsftxhkayxvxszyk();
         case field_15245 -> this.bqorinzvevkdeighsxx.bmwcsftxhkayxvxszyk()
            && (!this.blsqpbkeoaojpaiwrku.bmwcsftxhkayxvxszyk() || var2.endsWith(".break") || var2.endsWith(".place"));
         default -> false;
      };
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      synchronized (this.bjpohjwmzxobjfzecwh) {
         this.bjpohjwmzxobjfzecwh.clear();
         this.bvpcfzgxsyqyncnlusp = null;
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      synchronized (this.bjpohjwmzxobjfzecwh) {
         this.bjpohjwmzxobjfzecwh.clear();
         this.bvpcfzgxsyqyncnlusp = null;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      synchronized (this.bjpohjwmzxobjfzecwh) {
         if (this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 != this.bvpcfzgxsyqyncnlusp) {
            this.bjpohjwmzxobjfzecwh.clear();
            this.bvpcfzgxsyqyncnlusp = this.bxlmatrogqhhngijwkl.field_1687;
         }
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         long var2 = System.currentTimeMillis();
         long var4 = (long)(this.bvckutjomxhrhpobtli.bhjfvyxsgudcgswdbor() * 1000.0);
         ArrayList var6 = new ArrayList();
         synchronized (this.bjpohjwmzxobjfzecwh) {
            if (this.bvpcfzgxsyqyncnlusp != this.bxlmatrogqhhngijwkl.field_1687) {
               this.bjpohjwmzxobjfzecwh.clear();
               this.bvpcfzgxsyqyncnlusp = this.bxlmatrogqhhngijwkl.field_1687;
            }

            this.bjpohjwmzxobjfzecwh.removeIf(var4x -> var2 - var4x.time >= var4);
            var6.addAll(this.bjpohjwmzxobjfzecwh);
         }

         if (!var6.isEmpty()) {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bfexgngjtiwuwhmyjst.bmwcsftxhkayxvxszyk());
            class_4587 var23 = var1.matrices();
            class_4598 var8 = (class_4598)var1.consumers();
            class_243 var9 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg();
            double var10 = this.byfnqsjhdcmatjjwgfc.bhjfvyxsgudcgswdbor() * this.byfnqsjhdcmatjjwgfc.bhjfvyxsgudcgswdbor();
            float var12 = (float)this.bhghvleeacjpeeurjpz.bhjfvyxsgudcgswdbor();

            for (bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var14 : var6) {
               if (!(var14.pos.method_1025(var9) > var10)) {
                  class_238 var15 = new class_238(
                     var14.pos.field_1352 - 0.35,
                     var14.pos.field_1351 - 0.35,
                     var14.pos.field_1350 - 0.35,
                     var14.pos.field_1352 + 0.35,
                     var14.pos.field_1351 + 0.35,
                     var14.pos.field_1350 + 0.35
                  );
                  if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var15)) {
                     float var16 = 1.0F - (float)(var2 - var14.time) / (float)var4;
                     float var17 = (float)this.bjvdchixpgxtrxfybau.bhjfvyxsgudcgswdbor() * Math.max(0.0F, var16);
                     com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var18 = this.bkctflqpmnptkckehdv(var14.source);
                     int var19 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                        var18.bpvqghyyqcbnbqxnzhb(), var18.bdbvqfgrrnlykvtdejv(), var18.bceshbgawqaxmizvrdy(), var17
                     );
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var23, var8, var15, var19, var12);
                     double var20 = Math.max(0.0, Math.min(1.0, (double)(var2 - var14.time) / var4));
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var23, var8, var14.pos.method_1031(0.0, 0.04, 0.0), 0.25 + var20 * 0.85, var19, var12, 36);
                     if (this.bzceyquuhjdzckpyfnr.bmwcsftxhkayxvxszyk()) {
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var23, var8, var14.pos.method_1031(0.0, 0.6, 0.0), borvalxlozrjhuuxjgq(var14.id), var19, 1.0F);
                     }
                  }
               }
            }
         }
      }
   }

   private com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(class_3419 var1) {
      return switch (var1) {
         case field_15251 -> this.bjrheaygmatopbpjwqz;
         case field_15254 -> this.bgbvcnhfhinmksnjoll;
         case field_15245 -> this.btsqimyjukdrdlzxonr;
         default -> this.bnolegtomnbabhhiyyt;
      };
   }

   private static String borvalxlozrjhuuxjgq(String var0) {
      int var1 = var0.indexOf(46);
      return var1 > 0 && var1 < var0.length() - 1 ? var0.substring(var1 + 1) : var0;
   }

   private record bkctflqpmnptkckehdv(class_243 pos, String id, class_3419 source, long time) {
   }
}
