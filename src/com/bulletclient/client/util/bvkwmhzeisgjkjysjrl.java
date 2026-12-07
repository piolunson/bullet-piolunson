package com.bulletclient.client.util;

public final class bvkwmhzeisgjkjysjrl {
   private boolean bbcnwnsagshdshpfueg;
   private boolean bbywpfldzkyzscvijrh;
   private boolean bjcuwmpvoflkfimclkn;
   private Object bssjifcbliuubueddkh;
   private Object bqnyqkqmbslwntwzdjv;
   private Object bdufqhzjbgjxpbgukyb;
   private String budmtgrqewoayljygas;
   private long bcvdslflsfqyylviuib;
   private long bmsjnzttjmddntzjwlt;

   public void bucnaoslyiesmnlfxwy() {
      this.bbcnwnsagshdshpfueg = true;
      this.bbywpfldzkyzscvijrh = false;
      this.bupjcdexpmkvgzzrtxp();
   }

   public void boeuauohhjeacolfyus() {
      this.bbcnwnsagshdshpfueg = false;
      this.bbywpfldzkyzscvijrh = false;
      this.bupjcdexpmkvgzzrtxp();
   }

   public void beodmluzlfnorjwliso() {
      this.bbywpfldzkyzscvijrh = false;
      this.bupjcdexpmkvgzzrtxp();
   }

   public void bqkygwxqiuclgvfqitn() {
      this.bupjcdexpmkvgzzrtxp();
   }

   private void bupjcdexpmkvgzzrtxp() {
      this.bjcuwmpvoflkfimclkn = false;
      this.bssjifcbliuubueddkh = this.bqnyqkqmbslwntwzdjv = this.bdufqhzjbgjxpbgukyb = null;
      this.budmtgrqewoayljygas = null;
      this.bcvdslflsfqyylviuib = this.bmsjnzttjmddntzjwlt = 0L;
   }

   public boolean enabled() {
      return this.bbcnwnsagshdshpfueg;
   }

   public boolean bpblymqmeyxppliwbpb() {
      return this.bjcuwmpvoflkfimclkn;
   }

   public boolean bvsvwjffytlsvrsbrew() {
      return this.bbywpfldzkyzscvijrh;
   }

   public Object server() {
      return this.bqnyqkqmbslwntwzdjv;
   }

   public String address() {
      return this.budmtgrqewoayljygas;
   }

   public boolean btaykxshdwqketntxcm(Object var1) {
      return var1 != null && this.bssjifcbliuubueddkh == var1;
   }

   public void benumylyzzmtucdkghr(Object var1, Object var2, String var3) {
      this.bupjcdexpmkvgzzrtxp();
      if (this.bbcnwnsagshdshpfueg && var1 != null && var2 != null && var3 != null && !var3.isBlank() && var3.length() <= 512) {
         this.bssjifcbliuubueddkh = var1;
         this.bqnyqkqmbslwntwzdjv = var2;
         this.budmtgrqewoayljygas = var3;
      }
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, boolean var3, double var4, long var6) {
      if (this.bbcnwnsagshdshpfueg && !this.bbywpfldzkyzscvijrh && this.btaykxshdwqketntxcm(var1) && var2 != null && var3) {
         this.bdufqhzjbgjxpbgukyb = var2;
         double var8 = Double.isFinite(var4) ? Math.max(0.5, Math.min(30.0, var4)) : 3.0;
         this.bmsjnzttjmddntzjwlt = Math.round(var8 * 1.0E9);
         this.bcvdslflsfqyylviuib = var6;
         this.bjcuwmpvoflkfimclkn = true;
         return true;
      } else {
         this.bupjcdexpmkvgzzrtxp();
         return false;
      }
   }

   public void boywqhgueiwfaisthrc(Object var1) {
      if (this.bjcuwmpvoflkfimclkn && var1 != this.bdufqhzjbgjxpbgukyb) {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   public bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Object var1, Object var2, boolean var3, boolean var4, long var5) {
      if (!this.bbcnwnsagshdshpfueg || !var3) {
         this.bupjcdexpmkvgzzrtxp();
         return null;
      } else if (!this.bjcuwmpvoflkfimclkn) {
         return null;
      } else if (var1 != this.bdufqhzjbgjxpbgukyb || var2 != null || !var4 || var5 - this.bcvdslflsfqyylviuib < 0L) {
         this.bupjcdexpmkvgzzrtxp();
         return null;
      } else if (var5 - this.bcvdslflsfqyylviuib < this.bmsjnzttjmddntzjwlt) {
         return null;
      } else {
         bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv var7 = new bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(this.bqnyqkqmbslwntwzdjv, this.budmtgrqewoayljygas);
         this.bbywpfldzkyzscvijrh = true;
         this.bupjcdexpmkvgzzrtxp();
         return var7;
      }
   }

   public double bucesqkqtpivjgfahau(long var1) {
      return this.bjcuwmpvoflkfimclkn ? Math.max(0L, this.bmsjnzttjmddntzjwlt - (var1 - this.bcvdslflsfqyylviuib)) / 1.0E9 : 0.0;
   }

   public record bkctflqpmnptkckehdv(Object server, String address) {
   }
}
