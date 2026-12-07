package com.bulletclient.client.util;

public final class bncdxfglsjbmefsblxu {
   public static final int bojiuxawuayoxhlzoca = 5;
   public static final int bjdkwbokeopjdgdzzva = 5;
   public static final int bgmqobycqqtzyepckkv = 20;
   private int bjhtcohcjizyevulrxm;
   private int byfwgttxlxvkckbwjhq;
   private int btggmxktyfvtdntetiz;
   private int bxzvqbxluqjvaztywkd;
   private long bjjqqzevhzeicbxhzhu;
   private boolean bzislwaqxypscecylth;
   private boolean bfvadzjnnrfxclbjvli;
   private boolean bmwfowksbrqbumbalti;
   private boolean bajqmvalvafrxnzixpk;
   private boolean bdswrhqeryoaxretbyy;

   public void btktsyzjpevueiiqpxe(int var1, boolean var2) {
      this.bupjcdexpmkvgzzrtxp();
      this.bjjqqzevhzeicbxhzhu++;
      this.bjhtcohcjizyevulrxm = var1;
      this.bzislwaqxypscecylth = var2;
   }

   public void bpoprtrqzpqessmnhjs(boolean var1) {
      if (this.bzislwaqxypscecylth) {
         if (!var1) {
            this.bupjcdexpmkvgzzrtxp();
         } else {
            this.bfvadzjnnrfxclbjvli = true;
            if (this.bmwfowksbrqbumbalti) {
               this.bajqmvalvafrxnzixpk = true;
            }
         }
      }
   }

   public void btewvctgzwuxdhjclwb(int var1, boolean var2) {
      this.bcxjadupbkajitijkqc(var1);
      this.bpoprtrqzpqessmnhjs(var2);
   }

   public void bdfnjbzvbabjyfsolbg(boolean var1) {
      if (this.bzislwaqxypscecylth && this.bfvadzjnnrfxclbjvli && var1 && !this.bajqmvalvafrxnzixpk) {
         this.bajqmvalvafrxnzixpk = true;
         this.byfwgttxlxvkckbwjhq = this.bjhtcohcjizyevulrxm;
      }
   }

   public void bdyoawrbljahdmcyqqi(int var1, boolean var2) {
      this.bcxjadupbkajitijkqc(var1);
      if (this.bzislwaqxypscecylth && var2 && !this.bmwfowksbrqbumbalti && !this.bajqmvalvafrxnzixpk) {
         this.bmwfowksbrqbumbalti = true;
         this.byfwgttxlxvkckbwjhq = var1;
         this.bajqmvalvafrxnzixpk = this.bfvadzjnnrfxclbjvli;
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, boolean var2, boolean var3, boolean var4, int var5) {
      this.bdyoawrbljahdmcyqqi(var1, var2);
      return this.bkctflqpmnptkckehdv(var1, var3, var4, var5);
   }

   public boolean bkctflqpmnptkckehdv(int var1, boolean var2, boolean var3, int var4) {
      this.bcxjadupbkajitijkqc(var1);
      if (!this.bzislwaqxypscecylth) {
         return false;
      } else if (this.bfvadzjnnrfxclbjvli && this.bajqmvalvafrxnzixpk && var2 && !var3) {
         this.btggmxktyfvtdntetiz = var1;
         this.bxzvqbxluqjvaztywkd = Math.max(2, Math.min(20, var4));
         this.bdswrhqeryoaxretbyy = true;
         this.bzislwaqxypscecylth = false;
         return true;
      } else {
         return false;
      }
   }

   public boolean bvqtxjyniwszgmmjxgl(int var1) {
      long var2 = (long)var1 - this.btggmxktyfvtdntetiz;
      return this.bdswrhqeryoaxretbyy && var2 >= 0L && var2 < this.bxzvqbxluqjvaztywkd;
   }

   public boolean bzkstwxwvmfnbzwwxya(int var1, boolean var2) {
      bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv var3 = this.bncdxfglsjbmefsblxu(var1);
      return var3 == bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.ACTIVE
         || var2 && (var3 == bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.COMMITTED || var3 == bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.ADMITTED);
   }

   public bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv bncdxfglsjbmefsblxu(int var1) {
      this.bcxjadupbkajitijkqc(var1);
      if (this.bvqtxjyniwszgmmjxgl(var1)) {
         return bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.ACTIVE;
      } else if (!this.bzislwaqxypscecylth) {
         return bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.IDLE;
      } else if (this.bajqmvalvafrxnzixpk) {
         return bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.ADMITTED;
      } else {
         return this.bfvadzjnnrfxclbjvli ? bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.COMMITTED : bncdxfglsjbmefsblxu.bkctflqpmnptkckehdv.REQUESTED;
      }
   }

   public long bfavccthrmufurgxrfk() {
      return this.bjjqqzevhzeicbxhzhu;
   }

   private void bcxjadupbkajitijkqc(int var1) {
      if (this.bzislwaqxypscecylth) {
         long var2 = (long)var1 - this.bjhtcohcjizyevulrxm;
         long var4 = (long)var1 - (this.bajqmvalvafrxnzixpk ? this.byfwgttxlxvkckbwjhq : this.bjhtcohcjizyevulrxm);
         int var6 = this.bajqmvalvafrxnzixpk ? 5 : 5;
         if (var2 < 0L || var4 < 0L || var4 > var6) {
            this.bupjcdexpmkvgzzrtxp();
         }
      } else if (this.bdswrhqeryoaxretbyy) {
         long var7 = (long)var1 - this.btggmxktyfvtdntetiz;
         if (var7 < 0L || var7 >= this.bxzvqbxluqjvaztywkd) {
            this.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   public boolean bbwfveiccignqpgaccn() {
      return this.bzislwaqxypscecylth;
   }

   public boolean bunktqpiyotxtwkcrbj() {
      return this.bajqmvalvafrxnzixpk;
   }

   public static bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv var0, double var1) {
      if (var0 != null
         && Double.isFinite(var1)
         && Double.isFinite(var0.acquireSpeed())
         && !(var0.acquireSpeed() <= 0.0)
         && Double.isFinite(var0.trackSpeed())
         && !(var0.trackSpeed() <= 0.0)
         && Double.isFinite(var0.responseMs())
         && !(var0.responseMs() < 0.0)
         && Double.isFinite(var0.acceleration())
         && !(var0.acceleration() < 0.0)) {
         double var3 = Math.max(1.0, Math.min(3.0, var1));
         return new bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv(
            Math.min(1800.0, var0.acquireSpeed() * var3),
            Math.min(1800.0, var0.trackSpeed() * var3),
            var0.linear(),
            Math.min(500.0, var0.responseMs()) / var3,
            Math.min(36000.0, var0.acceleration() * var3)
         );
      } else {
         return null;
      }
   }

   public static boolean brjmflnnuwtobramjjj(double var0, double var2) {
      if (Double.isFinite(var0) && !(var0 < 0.0) && Double.isFinite(var2)) {
         double var4 = Math.max(3.0, Math.min(12.0, var2));
         return var0 < var4 * var4;
      } else {
         return false;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bzislwaqxypscecylth = this.bfvadzjnnrfxclbjvli = this.bmwfowksbrqbumbalti = this.bajqmvalvafrxnzixpk = this.bdswrhqeryoaxretbyy = false;
      this.bjhtcohcjizyevulrxm = this.byfwgttxlxvkckbwjhq = this.btggmxktyfvtdntetiz = 0;
      this.bxzvqbxluqjvaztywkd = 0;
   }

   public static enum bkctflqpmnptkckehdv {
      IDLE,
      REQUESTED,
      COMMITTED,
      ADMITTED,
      ACTIVE;
   }
}
