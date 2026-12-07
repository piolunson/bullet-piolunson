package com.bulletclient.client.util;

public final class bftvfpnltsoprdkybff {
   public static final double brqcqmltvbgjyfyjufu = 15.0;
   public static final double bmpfubioipdukvaosmn = 2.0;
   public static final int biezeftuuyyobtgryzj = 3;
   private boolean btceawsrgyczrjjxzcc;
   private double bdzsopzfzerxhtziifs;
   private double bfzmqqlmwpxsesxfouk;
   private boolean btuwzeyuzbdfhcnjrtu;
   private int bepfzrujyuztsxvtxzt;
   private boolean bekcbdazyyuzcsoeroh;
   private int bsutzrurtcocubptkxt;
   private boolean bohlklzzykwmyvejypt;
   private double biguxgkqejdeisialch;
   private double bbfbifscnnkitebneen;
   private boolean bicxleqbyycsnalrpde;

   public boolean bpzotoruksazpirqayu(double var1, double var3) {
      if (!bdweqfedteebsuatzjt(var1, var3)) {
         this.btxguyleimvwxaedunv();
         return false;
      } else if (this.btuwzeyuzbdfhcnjrtu) {
         return false;
      } else {
         if (!this.btceawsrgyczrjjxzcc) {
            this.bdzsopzfzerxhtziifs = bxqaqxbggecehklvviz(var1);
            this.bfzmqqlmwpxsesxfouk = var3;
            this.btceawsrgyczrjjxzcc = true;
         }

         return true;
      }
   }

   public void brtrqdjaojhkiehriqq(int var1, double var2, double var4) {
      boolean var6 = this.bekcbdazyyuzcsoeroh && var1 == this.bsutzrurtcocubptkxt;
      boolean var7 = this.bekcbdazyyuzcsoeroh && (long)var1 - this.bsutzrurtcocubptkxt == 1L;
      boolean var8 = this.bekcbdazyyuzcsoeroh && var1 < this.bsutzrurtcocubptkxt;
      if (!var6) {
         this.bicxleqbyycsnalrpde = false;
      }

      this.bekcbdazyyuzcsoeroh = true;
      this.bsutzrurtcocubptkxt = var1;
      boolean var9 = bdweqfedteebsuatzjt(var2, var4);
      if (var9 && !var8) {
         var2 = bxqaqxbggecehklvviz(var2);
         if (this.bicxleqbyycsnalrpde && bduerghvnfxovuowvek(var2, var4, this.biguxgkqejdeisialch, this.bbfbifscnnkitebneen) > 2.0) {
            this.btxguyleimvwxaedunv();
            this.bucoluonrhhcgfjnzzy(var2, var4);
         } else if (this.btceawsrgyczrjjxzcc && bduerghvnfxovuowvek(var2, var4, this.bdzsopzfzerxhtziifs, this.bfzmqqlmwpxsesxfouk) > 15.0) {
            this.btxguyleimvwxaedunv();
            this.bucoluonrhhcgfjnzzy(var2, var4);
         } else {
            if (this.btuwzeyuzbdfhcnjrtu) {
               if (!this.bohlklzzykwmyvejypt || !var6 && !var7 || bduerghvnfxovuowvek(var2, var4, this.biguxgkqejdeisialch, this.bbfbifscnnkitebneen) > 2.0) {
                  this.bucoluonrhhcgfjnzzy(var2, var4);
               } else if (!var6) {
                  this.bepfzrujyuztsxvtxzt++;
               }

               if (this.bepfzrujyuztsxvtxzt >= 3) {
                  this.btuwzeyuzbdfhcnjrtu = false;
                  this.bepfzrujyuztsxvtxzt = 0;
                  this.bicxleqbyycsnalrpde = true;
               }
            }
         }
      } else {
         this.btxguyleimvwxaedunv();
         if (var9) {
            this.bucoluonrhhcgfjnzzy(bxqaqxbggecehklvviz(var2), var4);
         }
      }
   }

   public boolean blocked() {
      return this.btuwzeyuzbdfhcnjrtu;
   }

   public void bekojfbgwtaepmklxhk() {
      this.btceawsrgyczrjjxzcc = false;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.btceawsrgyczrjjxzcc = false;
      this.btuwzeyuzbdfhcnjrtu = false;
      this.bepfzrujyuztsxvtxzt = 0;
      this.bekcbdazyyuzcsoeroh = false;
      this.bohlklzzykwmyvejypt = false;
      this.bicxleqbyycsnalrpde = false;
   }

   private void btxguyleimvwxaedunv() {
      this.btceawsrgyczrjjxzcc = false;
      this.btuwzeyuzbdfhcnjrtu = true;
      this.bepfzrujyuztsxvtxzt = 0;
      this.bohlklzzykwmyvejypt = false;
      this.bicxleqbyycsnalrpde = false;
   }

   private void bucoluonrhhcgfjnzzy(double var1, double var3) {
      this.biguxgkqejdeisialch = var1;
      this.bbfbifscnnkitebneen = var3;
      this.bohlklzzykwmyvejypt = true;
      this.bepfzrujyuztsxvtxzt = 0;
   }

   private static boolean bdweqfedteebsuatzjt(double var0, double var2) {
      return Double.isFinite(var0) && Double.isFinite(var2);
   }

   private static double bduerghvnfxovuowvek(double var0, double var2, double var4, double var6) {
      return Math.hypot(bxqaqxbggecehklvviz(var0 - var4), var2 - var6);
   }

   private static double bxqaqxbggecehklvviz(double var0) {
      var0 %= 360.0;
      if (var0 >= 180.0) {
         var0 -= 360.0;
      }

      if (var0 < -180.0) {
         var0 += 360.0;
      }

      return var0;
   }
}
