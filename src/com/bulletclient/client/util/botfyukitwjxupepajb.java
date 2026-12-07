package com.bulletclient.client.util;

public final class botfyukitwjxupepajb {
   private int blillwngkwtiodzjtqq;
   private int bomqoruozqjpunoebrd;
   private int btqlnuhxfiskahuetqk;
   private int bxptzzcglwfvlyhtvjq;
   private int bcsnakymylevmdkldwm;
   private int bcurhueqixtcepmudkq;
   private long bsembgllztasdxqhgji;
   private long bssfhhrgbwmqbcpempr;
   private long bxstzzwehjknksvczjy;

   public void bpoprtrqzpqessmnhjs(int var1, int var2) {
      this.blillwngkwtiodzjtqq = 0;
      this.bomqoruozqjpunoebrd = 0;
      this.btqlnuhxfiskahuetqk = Math.max(1, var1);
      this.bxptzzcglwfvlyhtvjq = Math.max(1, var2);
   }

   public boolean bivazkwfytyexhhjgyc(int var1) {
      return this.blillwngkwtiodzjtqq < this.btqlnuhxfiskahuetqk && var1 >= this.bomqoruozqjpunoebrd;
   }

   public void bvxgpcudsjjbvrwneum(int var1) {
      this.blillwngkwtiodzjtqq++;
      this.bomqoruozqjpunoebrd = var1 + this.bxptzzcglwfvlyhtvjq;
   }

   public boolean exhausted() {
      return this.blillwngkwtiodzjtqq >= this.btqlnuhxfiskahuetqk;
   }

   public void botfyukitwjxupepajb(boolean var1) {
      this.bsembgllztasdxqhgji++;
      this.bcsnakymylevmdkldwm = var1 ? 0 : Math.min(10, this.bcsnakymylevmdkldwm + 1);
      if (this.bcsnakymylevmdkldwm == 10) {
         this.bcurhueqixtcepmudkq = 0;
         this.bssfhhrgbwmqbcpempr = this.bxstzzwehjknksvczjy = 0L;
      } else if (this.bcurhueqixtcepmudkq >= 2 && this.bsembgllztasdxqhgji >= this.bssfhhrgbwmqbcpempr && this.bsembgllztasdxqhgji >= this.bxstzzwehjknksvczjy) {
         this.bcurhueqixtcepmudkq = 0;
      }
   }

   public boolean bxjhsnyjtpyjapqaewa(boolean var1) {
      return var1
         && this.bcurhueqixtcepmudkq < 2
         && this.bsembgllztasdxqhgji >= this.bssfhhrgbwmqbcpempr
         && this.bsembgllztasdxqhgji >= this.bxstzzwehjknksvczjy;
   }

   public void bcdtrahseqjepsgonpj() {
      if (this.bcurhueqixtcepmudkq < 2) {
         this.bssfhhrgbwmqbcpempr = Math.max(this.bssfhhrgbwmqbcpempr, this.bsembgllztasdxqhgji + 10L);
      }
   }

   public boolean boniglrkobboxdmrwzg() {
      return this.bcurhueqixtcepmudkq < 2 && this.bsembgllztasdxqhgji >= this.bxstzzwehjknksvczjy;
   }

   public void bibfeshtcjjwgjmpenn() {
      this.bcurhueqixtcepmudkq = Math.min(2, this.bcurhueqixtcepmudkq + 1);
      this.bxstzzwehjknksvczjy = this.bsembgllztasdxqhgji + 12L;
      if (this.bcurhueqixtcepmudkq >= 2) {
         this.bssfhhrgbwmqbcpempr = Math.max(this.bssfhhrgbwmqbcpempr, this.bsembgllztasdxqhgji + 40L);
      }

      this.bcsnakymylevmdkldwm = 0;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bpoprtrqzpqessmnhjs(1, 1);
      this.bcurhueqixtcepmudkq = 0;
      this.bsembgllztasdxqhgji = this.bssfhhrgbwmqbcpempr = this.bxstzzwehjknksvczjy = 0L;
      this.bcsnakymylevmdkldwm = 0;
   }
}
