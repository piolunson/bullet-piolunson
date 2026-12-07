package com.bulletclient.client.util;

public final class btaomodwytqnozbssan {
   private static final long bafjbchlmxjoijfuacl = 10000000L;
   private double bszkahihejoyntxgksm;
   private double bkemgztbbhrkmrysstf;
   private double bsbogssfuisvuzfczln;
   private double brhamocjgseaogaobmu;
   private long bawtnljqpeurjfjftge;
   private long bvfshxmcjnqbbezzwar;
   private long btpnpjivxalmphrzsvl;
   private long beroluheunbdxwipokh;

   public void bobwzwehhhdsnmvhjhg() {
      this.bszkahihejoyntxgksm = this.bkemgztbbhrkmrysstf = this.bsbogssfuisvuzfczln = this.brhamocjgseaogaobmu = 0.0;
      this.bawtnljqpeurjfjftge = this.bvfshxmcjnqbbezzwar = this.btpnpjivxalmphrzsvl = this.beroluheunbdxwipokh = 0L;
   }

   public boolean bjbuqboszjjecjhwvtr(double var1, double var3, double var5) {
      this.bobwzwehhhdsnmvhjhg();
      if (Double.isFinite(var5) && !(var5 <= 0.0)) {
         long var7 = befdkyxdvwlsgqbwruu(var1, var5);
         long var9 = befdkyxdvwlsgqbwruu(var3, var5);
         if (var7 != Long.MIN_VALUE && var9 != Long.MIN_VALUE) {
            this.bszkahihejoyntxgksm = var5;
            this.bawtnljqpeurjfjftge = var7;
            this.bvfshxmcjnqbbezzwar = var9;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean bdrhgcnqhabkaxhaczf() {
      return this.btpnpjivxalmphrzsvl != this.bawtnljqpeurjfjftge || this.beroluheunbdxwipokh != this.bvfshxmcjnqbbezzwar;
   }

   public double baduajfdrsvzooabwbm() {
      return this.bsbogssfuisvuzfczln;
   }

   public double bwuudpiqjvylltcherl() {
      return this.brhamocjgseaogaobmu;
   }

   public boolean bpywisneejwqpwojmfi(double var1) {
      return this.bszkahihejoyntxgksm > 0.0 && Double.isFinite(var1) && Double.doubleToLongBits(var1) == Double.doubleToLongBits(this.bszkahihejoyntxgksm);
   }

   public boolean bowcxqfcmiqxuqqpbbc(double var1, double var3) {
      this.bsbogssfuisvuzfczln = this.brhamocjgseaogaobmu = 0.0;
      if (!this.bpywisneejwqpwojmfi(var3)) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else if (!Double.isFinite(var1)) {
         return false;
      } else {
         this.bkemgztbbhrkmrysstf = Math.max(this.bkemgztbbhrkmrysstf, Math.max(0.0, Math.min(1.0, var1)));
         long var5 = bkctflqpmnptkckehdv(this.bawtnljqpeurjfjftge, this.bkemgztbbhrkmrysstf);
         long var7 = bkctflqpmnptkckehdv(this.bvfshxmcjnqbbezzwar, this.bkemgztbbhrkmrysstf);
         this.bsbogssfuisvuzfczln = (var5 - this.btpnpjivxalmphrzsvl) * this.bszkahihejoyntxgksm;
         this.brhamocjgseaogaobmu = (var7 - this.beroluheunbdxwipokh) * this.bszkahihejoyntxgksm;
         this.btpnpjivxalmphrzsvl = var5;
         this.beroluheunbdxwipokh = var7;
         return this.bsbogssfuisvuzfczln != 0.0 || this.brhamocjgseaogaobmu != 0.0;
      }
   }

   public boolean bxxahpbipmllcftmlok(double var1) {
      return this.bowcxqfcmiqxuqqpbbc(1.0, var1);
   }

   private static long bkctflqpmnptkckehdv(long var0, double var2) {
      if (var2 >= 1.0) {
         return var0;
      } else {
         long var4 = (long)Math.floor(Math.abs(var0) * var2);
         return var0 < 0L ? -var4 : var4;
      }
   }

   private static long befdkyxdvwlsgqbwruu(double var0, double var2) {
      if (Double.isFinite(var0) && !(Math.abs(var0) > 180.0)) {
         double var4 = var0 / var2;
         if (Double.isFinite(var4) && !(Math.abs(var4) > 1.0E7)) {
            long var6 = Math.round(var4);
            double var8 = var6 * var2;
            double var10 = Math.max(Math.ulp(var0), Math.ulp(var8)) * 4.0;
            return Math.abs(var8 - var0) <= var10 ? var6 : Long.MIN_VALUE;
         } else {
            return Long.MIN_VALUE;
         }
      } else {
         return Long.MIN_VALUE;
      }
   }
}
