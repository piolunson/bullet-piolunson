package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.util.bsuarjermwysahufyfd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class bvdpwmeksstpuskuqac extends class_437 {
   private final class_437 bohkxjtozcxjnqhcxvz;
   private List<bqvdvpmbaqjnapcphxm> blfmldyzmplxcyopwrx = List.of();
   private final List<bvdpwmeksstpuskuqac.benumylyzzmtucdkghr> bjeftlswwqkbgylohvu = new ArrayList();
   private final Map<String, Float> bachzltnnytxkequqys = new HashMap();
   private String bvndcteukjafoabmecx = "";
   private String bnfiksxhvqhbkefhdec = "";
   private boolean byjtolwdkobdxtdnlau;
   private float zoom = 1.0F;
   private bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv bjgwerlchdvposgqvby = new bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(0, 0, 0, 0);
   private bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv brgrdpykslvqooeciyh = this.bjgwerlchdvposgqvby;
   private bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv bdwkcgoxbczxdoiavqa = this.bjgwerlchdvposgqvby;
   private int bngkmnybykltjerwmep;

   public bvdpwmeksstpuskuqac(class_437 var1) {
      super(class_2561.method_43470("Bullet HUD"));
      this.bohkxjtozcxjnqhcxvz = var1;
   }

   protected void method_25426() {
      super.method_25426();
      this.blfmldyzmplxcyopwrx = bmxhdmsyyewusypwexs.entries();
      this.bjeftlswwqkbgylohvu.clear();
   }

   public void method_25393() {
      super.method_25393();
      if (!bmxhdmsyyewusypwexs.allowed()) {
         this.field_22787.method_1507(null);
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bciumsovdbasitjkamh();
      this.zoom = bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(this.field_22787, var1.method_51421(), var1.method_51443(), 640, 440);
      int var5 = (int)(var1.method_51421() / this.zoom);
      int var6 = (int)(var1.method_51443() / this.zoom);
      int var7 = (int)(var2 / this.zoom);
      int var8 = (int)(var3 / this.zoom);
      int var9 = Math.min(660, var5 - 24);
      int var10 = Math.min(466, var6 - 24);
      int var11 = (var5 - var9) / 2;
      int var12 = (var6 - var10) / 2;
      class_327 var13 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(12.0F, this.field_22793);
      class_327 var14 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(10.0F, this.field_22793);
      var1.method_51448().pushMatrix();

      try {
         var1.method_51448().scale(this.zoom, this.zoom);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 0, 0, var5, var6, 1694498816);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var11, var12, var9, var10, 12, Integer.MIN_VALUE, 8);
         bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(var1, var11, var12, var9, var10, 24);
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, var11 + 18, var12 + 15, 22, 1.0F);
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var13, "HUD", var11 + 49, var12 + 20, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
         this.bjgwerlchdvposgqvby = new bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var11 + var9 - 45, var12 + 15, 28, 28);
         this.brgrdpykslvqooeciyh = new bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(this.bjgwerlchdvposgqvby.x - 120, var12 + 15, 108, 28);
         this.bkctflqpmnptkckehdv(var1, var13, this.bjgwerlchdvposgqvby, "×", false, var7, var8);
         this.bkctflqpmnptkckehdv(var1, var13, this.brgrdpykslvqooeciyh, "Edit HUD", this.field_22787.field_1724 != null, var7, var8);
         this.bdwkcgoxbczxdoiavqa = new bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var11 + 16, var12 + 57, var9 - 32, 28);
         bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(
            var1,
            this.bdwkcgoxbczxdoiavqa.x,
            this.bdwkcgoxbczxdoiavqa.y,
            this.bdwkcgoxbczxdoiavqa.w,
            this.bdwkcgoxbczxdoiavqa.h,
            this.byjtolwdkobdxtdnlau,
            this.bdwkcgoxbczxdoiavqa.hit(var7, var8)
         );
         bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(
            var1,
            var14,
            var14.method_27523(this.bvndcteukjafoabmecx.isEmpty() ? "Search HUD elements..." : this.bvndcteukjafoabmecx, this.bdwkcgoxbczxdoiavqa.w - 22),
            this.bdwkcgoxbczxdoiavqa.x + 11,
            this.bdwkcgoxbczxdoiavqa.y,
            this.bdwkcgoxbczxdoiavqa.h,
            this.bvndcteukjafoabmecx.isEmpty() ? -5331267 : bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
         );
         List var15 = this.blfmldyzmplxcyopwrx
            .stream()
            .filter(var1x -> (var1x.title() + " " + var1x.detail()).toLowerCase(Locale.ROOT).contains(this.bvndcteukjafoabmecx.toLowerCase(Locale.ROOT)))
            .toList();
         int var16 = var9 >= 580 ? 4 : 3;
         int var17 = Math.max(1, (var10 - 132) / 86);
         int var18 = var16 * var17;
         int var19 = Math.max(1, (var15.size() + var18 - 1) / var18);
         this.bngkmnybykltjerwmep = Math.clamp(this.bngkmnybykltjerwmep, 0, var19 - 1);
         byte var20 = 9;
         int var21 = (var9 - 32 - var20 * (var16 - 1)) / var16;
         int var22 = (var10 - 126 - var20 * (var17 - 1)) / var17;
         this.bjeftlswwqkbgylohvu.clear();

         for (int var23 = this.bngkmnybykltjerwmep * var18; var23 < Math.min(var15.size(), (this.bngkmnybykltjerwmep + 1) * var18); var23++) {
            int var24 = var23 - this.bngkmnybykltjerwmep * var18;
            bqvdvpmbaqjnapcphxm var25 = (bqvdvpmbaqjnapcphxm)var15.get(var23);
            bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv var26 = new bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(
               var11 + 16 + var24 % var16 * (var21 + var20), var12 + 98 + var24 / var16 * (var22 + var20), var21, var22
            );
            this.bjeftlswwqkbgylohvu.add(new bvdpwmeksstpuskuqac.benumylyzzmtucdkghr(var25, var26));
            float var27 = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(
               (Float)this.bachzltnnytxkequqys.getOrDefault(var25.id(), 0.0F), var26.hit(var7, var8) ? 1.0F : 0.0F, 300.0F
            );
            this.bachzltnnytxkequqys.put(var25.id(), var27);
            bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var26.x, var26.y, var26.w, var26.h, var25.enabled(), var27 > 0.3F);
            int var28 = Math.min(21, var26.h - 43);
            if (var28 > 0) {
               int var29 = var26.x + (var26.w - var28) / 2;
               int var30 = var25.enabled()
                  ? bkqwgsrictoqtiazwbn.accent()
                  : bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-13356997, bkqwgsrictoqtiazwbn.accent(), 0.42F);
               bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var29 - 4, var26.y + 6, var28 + 8, 7, var30, var27);
               bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(var1, var25.id(), var29, var26.y + 10, var28, -1797);
            }

            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
               var1, var13, var13.method_27523(var25.title(), var26.w - 34), var26.x + 10, var26.y + var26.h - 24, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
            );
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1,
               var26.x + var26.w - 15,
               var26.y + var26.h - 19,
               5,
               5,
               2,
               var25.enabled() ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
            );
         }

         String var34 = this.bnfiksxhvqhbkefhdec.isEmpty() ? "Click to toggle · Right click for settings" : this.bnfiksxhvqhbkefhdec;
         if (this.bnfiksxhvqhbkefhdec.isEmpty() && var19 > 1) {
            var34 = var34 + " · Scroll · " + (this.bngkmnybykltjerwmep + 1) + "/" + var19;
         }

         bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var1, var14, var14.method_27523(var34, var9 - 40), var11 + 18, var12 + var10 - 27, 20, -5331267);
      } finally {
         var1.method_51448().popMatrix();
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv var3, String var4, boolean var5, int var6, int var7) {
      boolean var8 = var4.equals("Edit HUD");
      boolean var9 = var3.hit(var6, var7);
      boolean var10 = !var8 || this.field_22787.field_1724 != null;
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var3.x, var3.y, var3.w, var3.h, var8 && var10, var10 && var9);
      class_327 var11 = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(var8 ? 11.0F : 12.0F, var2);
      if (var8) {
         int var12 = 20 + var11.method_1727(var4);
         int var13 = var3.x + (var3.w - var12) / 2;
         bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(
            var1, "edit", var13, var3.y + (var3.h - 13) / 2, 13, var10 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
         bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(
            var1, var11, var4, var13 + 20, var3.y, var3.h, var10 ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      } else {
         bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(
            var1, var11, var4, var3.x + (var3.w - var11.method_1727(var4)) / 2, var3.y, var3.h, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
         );
      }
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         return true;
      } else {
         double var3 = var1.comp_4798() / this.zoom;
         double var5 = var1.comp_4799() / this.zoom;
         if (var1.method_74245() == 0 && this.bjgwerlchdvposgqvby.hit(var3, var5)) {
            this.method_25419();
            return true;
         } else if (var1.method_74245() == 0 && this.brgrdpykslvqooeciyh.hit(var3, var5)) {
            if (this.field_22787.field_1724 == null) {
               this.bnfiksxhvqhbkefhdec = "Join a world to move your HUD.";
            } else {
               bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
               this.field_22787.method_1507(new bdmvtagzavpyabgrtov(this));
            }

            return true;
         } else {
            this.byjtolwdkobdxtdnlau = var1.method_74245() == 0 && this.bdwkcgoxbczxdoiavqa.hit(var3, var5);
            if (this.byjtolwdkobdxtdnlau) {
               return true;
            } else {
               for (bvdpwmeksstpuskuqac.benumylyzzmtucdkghr var8 : this.bjeftlswwqkbgylohvu) {
                  if (var8.box.hit(var3, var5)) {
                     if (var1.method_74245() == 0) {
                        boolean var9 = var8.widget.enabled();
                        var8.widget.setEnabled(!var9);
                        ConfigManager.save();
                        if (var8.widget.enabled() != var9) {
                           bmwotcneisoiblmrzis.bpskbznkvmhcbkdfnsl(!var9);
                        }
                     } else if (var1.method_74245() == 1) {
                        if (var8.widget.owner() instanceof com.bulletclient.client.module.modules.render.barmyywqevseuzkmjfd var11) {
                           var11.byqzdheuyjzuyzckwpi(var8.widget.id());
                        }

                        bmwotcneisoiblmrzis.bbjjsjnzyqnsdeiobti();
                        this.field_22787.method_1507(buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(var8.widget.owner(), this));
                     }

                     return true;
                  }
               }

               return super.method_25402(var1, var2);
            }
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         return true;
      } else if (!this.byjtolwdkobdxtdnlau) {
         return super.method_25400(var1);
      } else {
         String var2 = var1.method_74226();
         if (this.bvndcteukjafoabmecx.codePointCount(0, this.bvndcteukjafoabmecx.length()) < 48
            && var2.codePoints().allMatch(var0 -> var0 >= 32 && var0 != 127)) {
            this.bvndcteukjafoabmecx = this.bvndcteukjafoabmecx + var2;
            this.bngkmnybykltjerwmep = 0;
            this.bjeftlswwqkbgylohvu.clear();
         }

         return true;
      }
   }

   public boolean method_25404(class_11908 var1) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         this.field_22787.method_1507(null);
         return true;
      } else if (var1.comp_4795() == 256) {
         this.method_25419();
         return true;
      } else if (this.byjtolwdkobdxtdnlau && var1.comp_4795() == 259) {
         if (!this.bvndcteukjafoabmecx.isEmpty()) {
            this.bvndcteukjafoabmecx = this.bvndcteukjafoabmecx
               .substring(0, this.bvndcteukjafoabmecx.offsetByCodePoints(this.bvndcteukjafoabmecx.length(), -1));
         }

         this.bngkmnybykltjerwmep = 0;
         this.bjeftlswwqkbgylohvu.clear();
         return true;
      } else {
         return super.method_25404(var1);
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         return true;
      } else {
         this.bjeftlswwqkbgylohvu.clear();
         if (bppcmjrmxvophcgjrur.bmmkgxmjvlxlvmqsszn(var7)) {
            this.bjgwerlchdvposgqvby = this.brgrdpykslvqooeciyh = this.bdwkcgoxbczxdoiavqa = new bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(0, 0, 0, 0);
            return true;
         } else {
            if (var7 != 0.0) {
               this.bngkmnybykltjerwmep += var7 < 0.0 ? 1 : -1;
            }

            return true;
         }
      }
   }

   public void method_25432() {
      this.bjeftlswwqkbgylohvu.clear();
      this.bachzltnnytxkequqys.clear();
      super.method_25432();
   }

   public void method_25419() {
      if (!bmxhdmsyyewusypwexs.allowed()) {
         this.field_22787.method_1507(null);
      } else {
         ConfigManager.save();
         bmwotcneisoiblmrzis.bnfsjssiznyobzrreom();
         this.field_22787.method_1507(this.bohkxjtozcxjnqhcxvz);
      }
   }

   public boolean method_25421() {
      return false;
   }

   private record benumylyzzmtucdkghr(bqvdvpmbaqjnapcphxm widget, bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv box) {
   }

   private record bkctflqpmnptkckehdv(int x, int y, int w, int h) {
      boolean hit(double var1, double var3) {
         return this.w > 0 && this.h > 0 && var1 >= this.x && var3 >= this.y && var1 < this.x + this.w && var3 < this.y + this.h;
      }
   }
}
