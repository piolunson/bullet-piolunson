package com.bulletclient.client.ui;

import java.util.Objects;

public final class barmyywqevseuzkmjfd {
   private static final long bwaqdvnmlmgculuolny = 120000000L;
   private static final long bcyiaxhreogondqvdyd = 160000000L;
   private static final long buvgywugajvsvcuqbef = 65000000L;
   private Object bwbnzuoneiialtevgmp;
   private long bomldfiorzkhwwzedyv;
   private long bilkwtmedmanflnbzpo;
   private boolean bzyipgwflcfekkcbqyq;
   private boolean bpijuvjzgdqwhlhycgi;
   private Object bfdpxjqqpaisilpicds;
   private double bkjfzbulvpvtajhckaa;
   private long bkyifysajkntwitpnkg;
   private boolean bmdauueejcfosojthfl;

   public boolean bkctflqpmnptkckehdv(Object var1, long var2, boolean var4) {
      boolean var5 = !Objects.equals(this.bwbnzuoneiialtevgmp, var1);
      this.bwbnzuoneiialtevgmp = var1;
      if (var1 != null && var5 && var4) {
         if (this.bpijuvjzgdqwhlhycgi && var2 - this.bilkwtmedmanflnbzpo < 160000000L) {
            return false;
         } else if (this.bzyipgwflcfekkcbqyq && var2 - this.bomldfiorzkhwwzedyv < 120000000L) {
            return false;
         } else {
            this.bzyipgwflcfekkcbqyq = true;
            this.bomldfiorzkhwwzedyv = var2;
            return true;
         }
      } else {
         return false;
      }
   }

   public void bcychykbhkvhpabaqdh(long var1) {
      this.bpijuvjzgdqwhlhycgi = true;
      this.bilkwtmedmanflnbzpo = var1;
   }

   public void brshsouadhbgdxxhwua() {
      this.bwbnzuoneiialtevgmp = null;
   }

   public boolean bkctflqpmnptkckehdv(Object var1, double var2, long var4) {
      if (var1 != null && Double.isFinite(var2)) {
         boolean var6 = !Objects.equals(this.bfdpxjqqpaisilpicds, var1) || Double.compare(this.bkjfzbulvpvtajhckaa, var2) != 0;
         this.bfdpxjqqpaisilpicds = var1;
         this.bkjfzbulvpvtajhckaa = var2;
         if (var6 && (!this.bmdauueejcfosojthfl || var4 - this.bkyifysajkntwitpnkg >= 65000000L)) {
            this.bmdauueejcfosojthfl = true;
            this.bkyifysajkntwitpnkg = var4;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static float bkctflqpmnptkckehdv(boolean var0, double var1) {
      return var0 && Double.isFinite(var1) ? (float)Math.clamp(var1 / 100.0, 0.0, 1.0) : 0.0F;
   }
}
