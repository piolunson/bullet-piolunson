package com.bulletclient.client.ui.component;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.module.modules.render.bszckwcugsbsuzhekpq;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bqlttxhqjtwnftkyqsx;
import java.util.EnumMap;
import java.util.Map.Entry;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bimobfjadcpavqmkrgb {
   private static final int bojcvmnbtgakvnaahnx = 18;
   private static final int bxcmzzjfjcnoldylmuf = 6;
   private static final int bmuauxszwhgfwcvownf = 3;
   private final bszckwcugsbsuzhekpq bnqqqemsrmwxkxbwrji;
   private final EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv> btccdlfhpgftquprjln = new EnumMap(
      bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.class
   );
   private bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv bevfveqmolcsiihbpur;
   private bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv bksykhqknxjwciicuxd;
   private bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv btwldjmanesmodusvma;
   private bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv beovheoipxrnpisylyn;
   private int bmxvoboecqileeeamli = Integer.MIN_VALUE;
   private int bhwsggtfsxqdpquvvex = Integer.MAX_VALUE;
   private class_327 bovnrpqgejopundphof;
   private bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx bwodzcbmxiveebehkdr;
   private boolean borxnkfzmchorknzldf;
   private boolean bjltlrdixulakidukme;
   private bimobfjadcpavqmkrgb.benumylyzzmtucdkghr biingptrztzpwjkhnex;

   bimobfjadcpavqmkrgb(bszckwcugsbsuzhekpq var1) {
      this.bnqqqemsrmwxkxbwrji = var1;
   }

   void benumylyzzmtucdkghr(class_332 var1, class_327 var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv var9 = new bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var3, var4, var5, var6);
      if (!var9.equals(this.bevfveqmolcsiihbpur)) {
         this.bjdfjoitzqiebvuewol();
      }

      this.bevfveqmolcsiihbpur = var9;
      this.bksykhqknxjwciicuxd = new bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var3 + 10, var4 + 60, Math.max(1, var5 - 20), Math.max(1, var6 - 84));
      this.btwldjmanesmodusvma = new bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var3 + 10, var4 + 33, Math.max(1, Math.min(89, var5 - 20)), 21);
      this.bovnrpqgejopundphof = var2;
      class_327 var10 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(10.5F, var2);
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         this.bksykhqknxjwciicuxd.x,
         this.bksykhqknxjwciicuxd.y,
         this.bksykhqknxjwciicuxd.w,
         this.bksykhqknxjwciicuxd.h,
         7,
         bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo,
         bxlrbwggitbjmynjyzm.bzkjhjyquffghlsqylo,
         bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(
         var1, this.bksykhqknxjwciicuxd.x, this.bksykhqknxjwciicuxd.y, this.bksykhqknxjwciicuxd.w, this.bksykhqknxjwciicuxd.h
      );

      try {
         bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var11;
         if (this.biingptrztzpwjkhnex != null && this.bjltlrdixulakidukme) {
            var11 = this.bnqqqemsrmwxkxbwrji
               .bkctflqpmnptkckehdv(
                  var1,
                  var2,
                  this.bksykhqknxjwciicuxd.x,
                  this.bksykhqknxjwciicuxd.y,
                  this.bksykhqknxjwciicuxd.w,
                  this.bksykhqknxjwciicuxd.h,
                  this.biingptrztzpwjkhnex.part,
                  var7,
                  var8,
                  this.biingptrztzpwjkhnex.fractionX,
                  this.biingptrztzpwjkhnex.fractionY
               );
         } else {
            var11 = this.bnqqqemsrmwxkxbwrji
               .bfxqezogxjgsojjjzvw(var1, var2, this.bksykhqknxjwciicuxd.x, this.bksykhqknxjwciicuxd.y, this.bksykhqknxjwciicuxd.w, this.bksykhqknxjwciicuxd.h);
         }

         if (var11 == null || this.bwodzcbmxiveebehkdr != null && var11.compact() != this.bwodzcbmxiveebehkdr.compact()) {
            this.bjdfjoitzqiebvuewol();
         }

         this.bwodzcbmxiveebehkdr = var11;
         if (this.bwodzcbmxiveebehkdr != null) {
            var1.method_71048();
            this.bdyoawrbljahdmcyqqi(var1, var10, var7, var8);
         }
      } finally {
         bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      }

      var1.method_71048();
      boolean var16 = this.bghnyqmsipbfbcztnyh(var7, var8) && this.btwldjmanesmodusvma.contains(var7, var8);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, this.btwldjmanesmodusvma.x, this.btwldjmanesmodusvma.y, this.btwldjmanesmodusvma.w, this.btwldjmanesmodusvma.h, this.borxnkfzmchorknzldf, var16
      );
      int var12 = !this.borxnkfzmchorknzldf && !var16 ? bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao() : bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk();
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.btwldjmanesmodusvma.x + 8, this.btwldjmanesmodusvma.y + 6, 11, 9, 2, var12);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.btwldjmanesmodusvma.x + 10, this.btwldjmanesmodusvma.y + 9, 7, 1, var12);
      bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, this.btwldjmanesmodusvma.x + 10, this.btwldjmanesmodusvma.y + 11, 7, 1, var12);
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1,
         var10,
         "Elements",
         this.btwldjmanesmodusvma.x + 25,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var10, this.btwldjmanesmodusvma.y, this.btwldjmanesmodusvma.h),
         var12
      );
      if (this.borxnkfzmchorknzldf && !this.bjltlrdixulakidukme && this.bwodzcbmxiveebehkdr != null) {
         this.btewvctgzwuxdhjclwb(var1, var10, var7, var8);
      }

      String var13 = "Scroll to resize HUD · Drag to move · RMB to remove";
      if (this.biingptrztzpwjkhnex != null && this.bjltlrdixulakidukme) {
         if (this.baujssbvnzajnkdgfwt(var7, var8)) {
            var13 = "Release to place " + this.biingptrztzpwjkhnex.part.label();
         } else if (!this.biingptrztzpwjkhnex.fromTray && this.bghnyqmsipbfbcztnyh(var7, var8) && this.bksykhqknxjwciicuxd.contains(var7, var8)) {
            var13 = "Release to remove " + this.biingptrztzpwjkhnex.part.label();
         } else {
            var13 = this.biingptrztzpwjkhnex.fromTray ? "Drop on the card to add" : "Drop on the card to place";
         }
      } else if (this.borxnkfzmchorknzldf) {
         var13 = this.btccdlfhpgftquprjln.isEmpty() ? "Close Elements, then RMB to remove" : "Click to add · Drag onto the card";
      }

      bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
         var1,
         var10,
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var10, var13, Math.max(1, var5 - 20)),
         var3,
         var5,
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var10, var4 + var6 - 23, 20),
         bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
      );
   }

   private void btewvctgzwuxdhjclwb(class_332 var1, class_327 var2, int var3, int var4) {
      this.btccdlfhpgftquprjln.clear();
      int var5 = Math.min(198, this.bksykhqknxjwciicuxd.w);
      int var6 = Math.max(1, (var5 - 22 - 6) / 2);

      for (bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var10 : bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.values()) {
         if (var10.buuuwxrkhcvqfgqfdsm(this.bwodzcbmxiveebehkdr.compact())
            && !this.bnqqqemsrmwxkxbwrji.bkctflqpmnptkckehdv(this.bwodzcbmxiveebehkdr.compact(), var10)) {
            int var11 = this.btccdlfhpgftquprjln.size();
            this.btccdlfhpgftquprjln
               .put(
                  var10,
                  new bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(
                     this.btwldjmanesmodusvma.x + 11 + var11 % 2 * (var6 + 6), this.bksykhqknxjwciicuxd.y + 31 + var11 / 2 * 22, var6, 18
                  )
               );
         }
      }

      int var12 = Math.max(1, (this.btccdlfhpgftquprjln.size() + 1) / 2);
      this.beovheoipxrnpisylyn = new bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(this.btwldjmanesmodusvma.x, this.bksykhqknxjwciicuxd.y, var5, 36 + var12 * 22);
      bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
         var1,
         this.beovheoipxrnpisylyn.x,
         this.beovheoipxrnpisylyn.y,
         this.beovheoipxrnpisylyn.w,
         this.beovheoipxrnpisylyn.h,
         9,
         -98493145,
         -99282152,
         bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc()
      );
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
         var1, var2, "Available Elements", this.beovheoipxrnpisylyn.x + 11, this.beovheoipxrnpisylyn.y + 10, bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
      );
      if (this.btccdlfhpgftquprjln.isEmpty()) {
         bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(
            var1, var2, "All elements are visible", this.beovheoipxrnpisylyn.x + 11, this.beovheoipxrnpisylyn.y + 33, bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo()
         );
      }

      this.btccdlfhpgftquprjln
         .forEach(
            (var5x, var6x) -> {
               boolean var7 = this.bghnyqmsipbfbcztnyh(var3, var4) && var6x.contains(var3, var4);
               bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var6x.x, var6x.y, var6x.w, var6x.h, false, var7);
               bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(
                  var1,
                  var2,
                  bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var2, var5x.label(), var6x.w - 4),
                  var6x.x,
                  var6x.w,
                  bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var6x.y, var6x.h),
                  bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao()
               );
            }
         );
   }

   private void bdyoawrbljahdmcyqqi(class_332 var1, class_327 var2, int var3, int var4) {
      if (!this.borxnkfzmchorknzldf && this.bghnyqmsipbfbcztnyh(var3, var4) && this.bksykhqknxjwciicuxd.contains(var3, var4)) {
         if (this.baujssbvnzajnkdgfwt(var3, var4)) {
            bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var10 = this.biingptrztzpwjkhnex == null
               ? this.bwodzcbmxiveebehkdr.bssjifcbliuubueddkh(var3, var4)
               : this.biingptrztzpwjkhnex.part;
            if (var10 != null) {
               bkctflqpmnptkckehdv(var1, this.bwodzcbmxiveebehkdr, this.bwodzcbmxiveebehkdr.box(var10), bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
            }
         } else if (this.biingptrztzpwjkhnex != null && this.bjltlrdixulakidukme) {
            String var5 = this.biingptrztzpwjkhnex.part.label();
            int var6 = Math.min(this.bksykhqknxjwciicuxd.w, var2.method_1727(var5) + 14);
            int var7 = Math.clamp(var3 + 7, this.bksykhqknxjwciicuxd.x, this.bksykhqknxjwciicuxd.x + this.bksykhqknxjwciicuxd.w - var6);
            int var8 = Math.clamp(var4 + 7, this.bksykhqknxjwciicuxd.y, this.bksykhqknxjwciicuxd.y + this.bksykhqknxjwciicuxd.h - 18);
            int var9 = this.biingptrztzpwjkhnex.fromTray ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : -1603182;
            bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var7, var8, var6, 18, 5, -232842203, -232842203, var9);
            bvkwmhzeisgjkjysjrl.bvvjsfohvxmiundfxqx(var1, var2, var5, var7, var6, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var2, var8, 18), var9);
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var1, bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var2, int var3) {
      int var4 = (int)Math.floor(var1.left() + var2.x() * var1.zoom());
      int var5 = (int)Math.floor(var1.top() + var2.y() * var1.zoom());
      int var6 = (int)Math.ceil(var1.left() + (var2.x() + var2.width()) * var1.zoom());
      int var7 = (int)Math.ceil(var1.top() + (var2.y() + var2.height()) * var1.zoom());
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var0, var4 - 1, var5 - 1, var6 - var4 + 2, var7 - var5 + 2, 2, var3);
   }

   public void bppcmjrmxvophcgjrur(int var1, int var2) {
      if (var1 != this.bmxvoboecqileeeamli || var1 + var2 != this.bhwsggtfsxqdpquvvex) {
         this.bjdfjoitzqiebvuewol();
      }

      this.bmxvoboecqileeeamli = var1;
      this.bhwsggtfsxqdpquvvex = var1 + var2;
   }

   private boolean bghnyqmsipbfbcztnyh(int var1, int var2) {
      return this.bevfveqmolcsiihbpur != null
         && this.bevfveqmolcsiihbpur.contains(var1, var2)
         && var2 >= this.bmxvoboecqileeeamli
         && var2 < this.bhwsggtfsxqdpquvvex;
   }

   private boolean baujssbvnzajnkdgfwt(int var1, int var2) {
      return this.bwodzcbmxiveebehkdr != null
         && this.bghnyqmsipbfbcztnyh(var1, var2)
         && this.bksykhqknxjwciicuxd.contains(var1, var2)
         && bkctflqpmnptkckehdv(this.bwodzcbmxiveebehkdr, var1, var2);
   }

   private static boolean bkctflqpmnptkckehdv(bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var0, int var1, int var2) {
      return var1 >= var0.left() && var1 < var0.left() + var0.width() * var0.zoom() && var2 >= var0.top() && var2 < var0.top() + var0.height() * var0.zoom();
   }

   public boolean bjrnybiyapgcamqtjwh() {
      return this.biingptrztzpwjkhnex != null;
   }

   public boolean bdibcdiylgblhqvgqrd(int var1, int var2) {
      if (this.biingptrztzpwjkhnex != null) {
         return true;
      } else if (this.borxnkfzmchorknzldf && !this.bghnyqmsipbfbcztnyh(var1, var2)) {
         this.bjdfjoitzqiebvuewol();
         return true;
      } else {
         return false;
      }
   }

   boolean bygcbzhhqfasvdhrspw(int var1, int var2, int var3) {
      if (this.biingptrztzpwjkhnex != null) {
         return true;
      } else if (!this.bghnyqmsipbfbcztnyh(var1, var2)) {
         return false;
      } else if (this.bwodzcbmxiveebehkdr == null) {
         return this.borxnkfzmchorknzldf && this.bjdfjoitzqiebvuewol();
      } else if (this.btwldjmanesmodusvma.contains(var1, var2)) {
         if (var3 == 0) {
            if (this.borxnkfzmchorknzldf) {
               this.bjdfjoitzqiebvuewol();
            } else {
               this.borxnkfzmchorknzldf = true;
            }
         }

         return true;
      } else {
         boolean var4 = this.borxnkfzmchorknzldf;
         bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var5 = null;
         if (var4) {
            if (this.beovheoipxrnpisylyn == null || !this.beovheoipxrnpisylyn.contains(var1, var2)) {
               this.bjdfjoitzqiebvuewol();
               return true;
            }

            for (Entry var7 : this.btccdlfhpgftquprjln.entrySet()) {
               if (((bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv)var7.getValue()).contains(var1, var2)) {
                  var5 = (bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr)var7.getKey();
               }
            }
         } else if (this.baujssbvnzajnkdgfwt(var1, var2)) {
            var5 = this.bwodzcbmxiveebehkdr.bssjifcbliuubueddkh(var1, var2);
         }

         if (var5 == null) {
            return var4;
         } else {
            if (!var4 && var3 == 1) {
               this.bnqqqemsrmwxkxbwrji.bkctflqpmnptkckehdv(this.bwodzcbmxiveebehkdr.compact(), var5, false);
               this.bwodzcbmxiveebehkdr = null;
               ConfigManager.save();
            } else if (var3 == 0) {
               bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var11 = this.bwodzcbmxiveebehkdr.box(var5);
               if (var11 == null) {
                  return true;
               }

               double var12 = var4
                  ? 0.5
                  : ((var1 - this.bwodzcbmxiveebehkdr.left()) / this.bwodzcbmxiveebehkdr.zoom() - var11.x()) / Math.max(1, var11.width());
               double var9 = var4 ? 0.5 : ((var2 - this.bwodzcbmxiveebehkdr.top()) / this.bwodzcbmxiveebehkdr.zoom() - var11.y()) / Math.max(1, var11.height());
               this.biingptrztzpwjkhnex = new bimobfjadcpavqmkrgb.benumylyzzmtucdkghr(
                  var5, this.bwodzcbmxiveebehkdr.compact(), var4, var1, var2, Math.clamp(var12, 0.0, 1.0), Math.clamp(var9, 0.0, 1.0)
               );
               this.bjltlrdixulakidukme = false;
            }

            return true;
         }
      }
   }

   public void bibtpzeosqcslbgzcnv(int var1, int var2) {
      if (this.biingptrztzpwjkhnex != null && (Math.abs(var1 - this.biingptrztzpwjkhnex.startX) >= 3 || Math.abs(var2 - this.biingptrztzpwjkhnex.startY) >= 3)) {
         this.bjltlrdixulakidukme = true;
         this.borxnkfzmchorknzldf = false;
      }
   }

   public boolean brjmflnnuwtobramjjj(int var1, int var2, int var3) {
      if (this.biingptrztzpwjkhnex == null) {
         return false;
      } else if (var3 != 0) {
         return true;
      } else {
         this.bibtpzeosqcslbgzcnv(var1, var2);
         bimobfjadcpavqmkrgb.benumylyzzmtucdkghr var4 = this.biingptrztzpwjkhnex;
         this.biingptrztzpwjkhnex = null;
         boolean var5 = this.bjltlrdixulakidukme;
         this.bjltlrdixulakidukme = false;
         boolean var6 = this.bwodzcbmxiveebehkdr != null && this.bwodzcbmxiveebehkdr.compact() == var4.compact && this.bghnyqmsipbfbcztnyh(var1, var2);
         if (var5) {
            this.bwodzcbmxiveebehkdr = null;
         }

         if (!var6) {
            return true;
         } else {
            if (!var5) {
               bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv var7 = (bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv)this.btccdlfhpgftquprjln.get(var4.part);
               if (var4.fromTray && var7 != null && var7.contains(var1, var2)) {
                  this.bnqqqemsrmwxkxbwrji.bkctflqpmnptkckehdv(var4.compact, var4.part, true);
                  this.bwodzcbmxiveebehkdr = null;
                  ConfigManager.save();
               }
            } else if (this.bksykhqknxjwciicuxd.contains(var1, var2)) {
               bszckwcugsbsuzhekpq.bvvjsfohvxmiundfxqx var11 = this.bnqqqemsrmwxkxbwrji
                  .bkctflqpmnptkckehdv(
                     this.bovnrpqgejopundphof,
                     this.bksykhqknxjwciicuxd.x,
                     this.bksykhqknxjwciicuxd.y,
                     this.bksykhqknxjwciicuxd.w,
                     this.bksykhqknxjwciicuxd.h,
                     var4.fromTray ? var4.part : null
                  );
               if (var11 == null || var11.compact() != var4.compact || var11.box(var4.part) == null) {
                  return true;
               }

               if (bkctflqpmnptkckehdv(var11, var1, var2)) {
                  bszckwcugsbsuzhekpq.bfxqezogxjgsojjjzvw var8 = var11.box(var4.part);
                  int var9 = bkctflqpmnptkckehdv(var1, var11.left(), var11.zoom(), var4.fractionX, var8.width(), var11.width());
                  int var10 = bkctflqpmnptkckehdv(var2, var11.top(), var11.zoom(), var4.fractionY, var8.height(), var11.height());
                  if (var4.fromTray) {
                     this.bnqqqemsrmwxkxbwrji.bkctflqpmnptkckehdv(var4.compact, var4.part, true);
                  }

                  this.bnqqqemsrmwxkxbwrji
                     .bcrummrdciejgqtwyzp()
                     .bkctflqpmnptkckehdv(var4.compact, var4.part, var9, var10, var8.width(), var8.height(), var11.width(), var11.height());
                  ConfigManager.save();
               } else if (!var4.fromTray) {
                  this.bnqqqemsrmwxkxbwrji.bkctflqpmnptkckehdv(var4.compact, var4.part, false);
                  ConfigManager.save();
               }
            }

            return true;
         }
      }
   }

   private static int bkctflqpmnptkckehdv(int var0, double var1, double var3, double var5, int var7, int var8) {
      int var9 = (int)Math.round((var0 - var1) / var3 - var5 * var7);
      return Math.max(0, Math.min(Math.max(0, var8 - var7), var9));
   }

   public boolean bxhalziuoxdqhqptgba(int var1, int var2) {
      return this.benumylyzzmtucdkghr(var1, var2, 0.0);
   }

   public boolean benumylyzzmtucdkghr(int var1, int var2, double var3) {
      if (this.biingptrztzpwjkhnex != null) {
         return true;
      } else {
         if (this.borxnkfzmchorknzldf) {
            if (this.bghnyqmsipbfbcztnyh(var1, var2)
               && (this.btwldjmanesmodusvma.contains(var1, var2) || this.beovheoipxrnpisylyn != null && this.beovheoipxrnpisylyn.contains(var1, var2))) {
               return true;
            }

            this.bjdfjoitzqiebvuewol();
         }

         if (this.bksykhqknxjwciicuxd != null
            && this.bghnyqmsipbfbcztnyh(var1, var2)
            && this.bksykhqknxjwciicuxd.contains(var1, var2)
            && Double.isFinite(var3)
            && var3 != 0.0) {
            if (this.bnqqqemsrmwxkxbwrji.barmyywqevseuzkmjfd(var3)) {
               this.bwodzcbmxiveebehkdr = null;
               ConfigManager.save();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public boolean bjdfjoitzqiebvuewol() {
      boolean var1 = this.biingptrztzpwjkhnex != null || this.borxnkfzmchorknzldf;
      if (this.biingptrztzpwjkhnex != null && this.bjltlrdixulakidukme) {
         this.bwodzcbmxiveebehkdr = null;
      }

      this.biingptrztzpwjkhnex = null;
      this.bjltlrdixulakidukme = false;
      this.borxnkfzmchorknzldf = false;
      this.beovheoipxrnpisylyn = null;
      this.btccdlfhpgftquprjln.clear();
      return var1;
   }

   public void bfnovcydpakgdbvmmtz() {
      this.bjdfjoitzqiebvuewol();
      this.bwodzcbmxiveebehkdr = null;
   }

   private record benumylyzzmtucdkghr(
      bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr part, boolean compact, boolean fromTray, int startX, int startY, double fractionX, double fractionY
   ) {
   }

   private record bkctflqpmnptkckehdv(int x, int y, int w, int h) {
      boolean contains(int var1, int var2) {
         return bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, this.x, this.y, this.w, this.h);
      }
   }
}
