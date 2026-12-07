package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import net.minecraft.class_634;
import net.minecraft.class_4597.class_4598;

public class bzujzkwqutjsgvveokp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static final int bbxwneovhcubsrjcpie = 40;
   private final Map<UUID, bzujzkwqutjsgvveokp.benumylyzzmtucdkghr> bjjlhmuvxjilzvywuon = new HashMap();
   private final Map<UUID, bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv> bmnpghlnaeastuihsol = new HashMap();
   private final LinkedHashMap<UUID, bzujzkwqutjsgvveokp.bfxqezogxjgsojjjzvw> bajbdwcakdllzlbrikx = new LinkedHashMap();
   private Object bwogcqoqvsczbzozziq;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btyjyaymhbohnmnioif;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnnfrnupanbpqlqdgmv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bztnzwmqnayroooxnfs;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbfhjwmonbrsitztcuy;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhumrjmonxoucusvzkc;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx boozhxcmmdtuuvppmcd;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhqlvhhcziulmsrdxtr;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwbepnemrbeoywekcjq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdbmgujhpqebwvldrfy;

   public bzujzkwqutjsgvveokp() {
      super(
         "LogoutSpots",
         "Marks where players left the server",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.bxlrbwggitbjmynjyzm(-1);
      this.btyjyaymhbohnmnioif = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      this.bnnfrnupanbpqlqdgmv = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Filled", false));
      this.bztnzwmqnayroooxnfs = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Labels", true));
      this.bbfhjwmonbrsitztcuy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show Health", true), this.bztnzwmqnayroooxnfs::bmwcsftxhkayxvxszyk
      );
      this.bhumrjmonxoucusvzkc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify", true));
      this.boozhxcmmdtuuvppmcd = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.8F, 0.3F, 1.0F));
      this.bhqlvhhcziulmsrdxtr = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Spots", 16.0, 1.0, 64.0, true));
      this.bwbepnemrbeoywekcjq = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.5, 0.5, 5.0, false, 0.1));
      this.bdbmgujhpqebwvldrfy = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Alpha", 0.9, 0.1, 1.0, false, 0.05));
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bjjlhmuvxjilzvywuon.clear();
      this.bmnpghlnaeastuihsol.clear();
      this.bajbdwcakdllzlbrikx.clear();
      this.bwogcqoqvsczbzozziq = null;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && var1 != null) {
         if (this.bxlmatrogqhhngijwkl.field_1687 != this.bwogcqoqvsczbzozziq) {
            this.bjjlhmuvxjilzvywuon.clear();
            this.bmnpghlnaeastuihsol.clear();
            this.bajbdwcakdllzlbrikx.clear();
            this.bwogcqoqvsczbzozziq = this.bxlmatrogqhhngijwkl.field_1687;
         }

         HashSet var2 = new HashSet();

         for (class_1657 var4 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var4 != this.bxlmatrogqhhngijwkl.field_1724) {
               UUID var5 = var4.method_5667();
               var2.add(var5);
               this.bmnpghlnaeastuihsol.remove(var5);
               this.bajbdwcakdllzlbrikx.remove(var5);
               boolean var6 = var1.method_2871(var5) != null;
               this.bjjlhmuvxjilzvywuon
                  .put(
                     var5,
                     new bzujzkwqutjsgvveokp.benumylyzzmtucdkghr(var4.method_7334().name(), var4.method_5829(), var4.method_6032() + var4.method_6067(), var6)
                  );
            }
         }

         Iterator var7 = this.bjjlhmuvxjilzvywuon.entrySet().iterator();

         while (var7.hasNext()) {
            Entry var9 = (Entry)var7.next();
            if (!var2.contains(var9.getKey())) {
               if (((bzujzkwqutjsgvveokp.benumylyzzmtucdkghr)var9.getValue()).hadInfo()) {
                  this.bmnpghlnaeastuihsol
                     .put((UUID)var9.getKey(), new bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv((bzujzkwqutjsgvveokp.benumylyzzmtucdkghr)var9.getValue()));
               }

               var7.remove();
            }
         }

         var7 = this.bmnpghlnaeastuihsol.entrySet().iterator();

         while (var7.hasNext()) {
            Entry var10 = (Entry)var7.next();
            if (var1.method_2871((UUID)var10.getKey()) == null) {
               this.bkctflqpmnptkckehdv((UUID)var10.getKey(), ((bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv)var10.getValue()).btufgpqkhkplfrhtxdt);
               var7.remove();
            } else if (--((bzujzkwqutjsgvveokp.bkctflqpmnptkckehdv)var10.getValue()).bflqochndygnkrpulco <= 0) {
               var7.remove();
            }
         }

         this.bajbdwcakdllzlbrikx.keySet().removeIf(var1x -> var1.method_2871(var1x) != null);
      } else {
         this.bucesqkqtpivjgfahau();
      }
   }

   private void bkctflqpmnptkckehdv(UUID var1, bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var2) {
      this.bajbdwcakdllzlbrikx.remove(var1);
      this.bajbdwcakdllzlbrikx.put(var1, new bzujzkwqutjsgvveokp.bfxqezogxjgsojjjzvw(var2.name(), var2.box(), var2.health(), System.currentTimeMillis()));

      while (this.bajbdwcakdllzlbrikx.size() > this.bhqlvhhcziulmsrdxtr.bhjfvyxsgudcgswdbor()) {
         Iterator var3 = this.bajbdwcakdllzlbrikx.keySet().iterator();
         var3.next();
         var3.remove();
      }

      if (this.bhumrjmonxoucusvzkc.bmwcsftxhkayxvxszyk()) {
         class_243 var4 = var2.box().method_64033();
         this.bxlmatrogqhhngijwkl
            .field_1724
            .method_7353(
               class_2561.method_43470(
                  String.format(
                     "§7[Bullet Client] §d%s §flogged out at §7%d %d %d",
                     var2.name(),
                     (int)Math.floor(var4.field_1352),
                     (int)Math.floor(var4.field_1351),
                     (int)Math.floor(var4.field_1350)
                  )
               ),
               false
            );
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && !this.bajbdwcakdllzlbrikx.isEmpty()) {
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.btyjyaymhbohnmnioif.bmwcsftxhkayxvxszyk());
         class_4587 var2 = var1.matrices();
         class_4598 var3 = (class_4598)var1.consumers();
         float var4 = (float)this.bdbmgujhpqebwvldrfy.bhjfvyxsgudcgswdbor();
         int var5 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
            this.boozhxcmmdtuuvppmcd.bpvqghyyqcbnbqxnzhb(),
            this.boozhxcmmdtuuvppmcd.bdbvqfgrrnlykvtdejv(),
            this.boozhxcmmdtuuvppmcd.bceshbgawqaxmizvrdy(),
            var4
         );
         float var6 = (float)this.bwbepnemrbeoywekcjq.bhjfvyxsgudcgswdbor();
         long var7 = System.currentTimeMillis();

         for (bzujzkwqutjsgvveokp.bfxqezogxjgsojjjzvw var10 : this.bajbdwcakdllzlbrikx.values()) {
            if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var10.box())) {
               if (this.bnnfrnupanbpqlqdgmv.bmwcsftxhkayxvxszyk()) {
                  bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var2, var3, var10.box(), bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var5, var4 * 0.25F));
               }

               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3, var10.box(), var5, var6);
               if (this.bztnzwmqnayroooxnfs.bmwcsftxhkayxvxszyk()) {
                  StringBuilder var11 = new StringBuilder(var10.name());
                  if (this.bbfhjwmonbrsitztcuy.bmwcsftxhkayxvxszyk()) {
                     var11.append(String.format(" %.1f hp", var10.health()));
                  }

                  var11.append(' ').append(bcegkuhgrmydzajylsm(var7 - var10.time()));
                  class_243 var12 = var10.box().method_64033().method_1031(0.0, var10.box().method_17940() + 0.4, 0.0);
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var2, var3, var12, var11.toString(), var5, 1.0F);
               }
            }
         }
      }
   }

   private static String bcegkuhgrmydzajylsm(long var0) {
      long var2 = var0 / 1000L;
      if (var2 < 60L) {
         return var2 + "s";
      } else {
         return var2 < 3600L ? var2 / 60L + "m" : var2 / 3600L + "h";
      }
   }

   private record benumylyzzmtucdkghr(String name, class_238 box, float health, boolean hadInfo) {
   }

   private record bfxqezogxjgsojjjzvw(String name, class_238 box, float health, long time) {
   }

   private static final class bkctflqpmnptkckehdv {
      final bzujzkwqutjsgvveokp.benumylyzzmtucdkghr btufgpqkhkplfrhtxdt;
      int bflqochndygnkrpulco = 40;

      bkctflqpmnptkckehdv(bzujzkwqutjsgvveokp.benumylyzzmtucdkghr var1) {
         this.btufgpqkhkplfrhtxdt = var1;
      }
   }
}
