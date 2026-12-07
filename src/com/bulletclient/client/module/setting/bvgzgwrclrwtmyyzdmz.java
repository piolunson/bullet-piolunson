package com.bulletclient.client.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;

public class bvgzgwrclrwtmyyzdmz extends bssjifcbliuubueddkh {
   private final double batffvffxjxqhvdnhwj;
   private final double bksfyohzjpmmdmofuvc;
   private final boolean bqjputpzohrnokemsyu;
   private final double bcdsrmutciqzfexlmhf;
   private double bbvbwynsuftucplcrty;
   private double bihdxblqfusvlnfneev;
   private final double bkgzdxmpomxcirwzxeq;
   private final double bhguqlsubrepertcznf;

   public bvgzgwrclrwtmyyzdmz(String var1, double var2, double var4, double var6, double var8, boolean var10) {
      this(var1, var2, var4, var6, var8, var10, 0.0);
   }

   public bvgzgwrclrwtmyyzdmz(String var1, double var2, double var4, double var6, double var8, boolean var10, double var11) {
      super(var1);
      this.batffvffxjxqhvdnhwj = var6;
      this.bksfyohzjpmmdmofuvc = var8;
      this.bqjputpzohrnokemsyu = var10;
      this.bcdsrmutciqzfexlmhf = var11;
      this.bihdxblqfusvlnfneev = this.bgqurtxjxahwllrsdlj(var4);
      this.bbvbwynsuftucplcrty = this.bgqurtxjxahwllrsdlj(var2);
      if (this.bbvbwynsuftucplcrty > this.bihdxblqfusvlnfneev) {
         this.bbvbwynsuftucplcrty = this.bihdxblqfusvlnfneev;
      }

      this.bkgzdxmpomxcirwzxeq = this.bbvbwynsuftucplcrty;
      this.bhguqlsubrepertcznf = this.bihdxblqfusvlnfneev;
   }

   public bvgzgwrclrwtmyyzdmz(String var1, String var2, double var3, double var5, double var7, double var9, boolean var11, double var12) {
      super(var1, var2);
      this.batffvffxjxqhvdnhwj = var7;
      this.bksfyohzjpmmdmofuvc = var9;
      this.bqjputpzohrnokemsyu = var11;
      this.bcdsrmutciqzfexlmhf = var12;
      this.bihdxblqfusvlnfneev = this.bgqurtxjxahwllrsdlj(var5);
      this.bbvbwynsuftucplcrty = this.bgqurtxjxahwllrsdlj(var3);
      if (this.bbvbwynsuftucplcrty > this.bihdxblqfusvlnfneev) {
         this.bbvbwynsuftucplcrty = this.bihdxblqfusvlnfneev;
      }

      this.bkgzdxmpomxcirwzxeq = this.bbvbwynsuftucplcrty;
      this.bhguqlsubrepertcznf = this.bihdxblqfusvlnfneev;
   }

   private double bgqurtxjxahwllrsdlj(double var1) {
      double var3 = Math.max(this.batffvffxjxqhvdnhwj, Math.min(var1, this.bksfyohzjpmmdmofuvc));
      if (this.bqjputpzohrnokemsyu) {
         return Math.round(var3);
      } else if (this.bcdsrmutciqzfexlmhf > 0.0) {
         double var5 = this.batffvffxjxqhvdnhwj + Math.round((var3 - this.batffvffxjxqhvdnhwj) / this.bcdsrmutciqzfexlmhf) * this.bcdsrmutciqzfexlmhf;
         return Math.round(var5 * 1000000.0) / 1000000.0;
      } else {
         return var3;
      }
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bbvbwynsuftucplcrty = this.bkgzdxmpomxcirwzxeq;
      this.bihdxblqfusvlnfneev = this.bhguqlsubrepertcznf;
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      JsonArray var1 = new JsonArray();
      var1.add(this.bbvbwynsuftucplcrty);
      var1.add(this.bihdxblqfusvlnfneev);
      return var1;
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
         double var4 = var1.getAsDouble();
         this.bhchzcpptyvoksmewkr(var4, var4);
      } else if (var1.isJsonArray()) {
         JsonArray var2 = var1.getAsJsonArray();
         if (var2.size() >= 2) {
            this.bhchzcpptyvoksmewkr(var2.get(0).getAsDouble(), var2.get(1).getAsDouble());
         }
      }
   }

   private void bhchzcpptyvoksmewkr(double var1, double var3) {
      if (Double.isFinite(var1) && Double.isFinite(var3)) {
         double var5 = this.bgqurtxjxahwllrsdlj(var1);
         double var7 = this.bgqurtxjxahwllrsdlj(var3);
         this.bbvbwynsuftucplcrty = Math.min(var5, var7);
         this.bihdxblqfusvlnfneev = Math.max(var5, var7);
      }
   }

   public double bssqwvmfvyzmqkwuelc() {
      return this.bbvbwynsuftucplcrty;
   }

   public double bvxiifkhmtbttqinsio() {
      return this.bihdxblqfusvlnfneev;
   }

   public void bobwzwehhhdsnmvhjhg(double var1) {
      this.bbvbwynsuftucplcrty = Math.min(this.bgqurtxjxahwllrsdlj(var1), this.bihdxblqfusvlnfneev);
   }

   public void btaomodwytqnozbssan(double var1) {
      this.bihdxblqfusvlnfneev = Math.max(this.bgqurtxjxahwllrsdlj(var1), this.bbvbwynsuftucplcrty);
   }

   public double bowcxqfcmiqxuqqpbbc(double var1) {
      return this.bbvbwynsuftucplcrty + (this.bihdxblqfusvlnfneev - this.bbvbwynsuftucplcrty) * Math.max(0.0, Math.min(1.0, var1));
   }

   public double bltbyttwngqgzxowjpf() {
      return this.batffvffxjxqhvdnhwj;
   }

   public double bytteyvhngibwugnnoe() {
      return this.bksfyohzjpmmdmofuvc;
   }

   public boolean bkrdhceilmpkebderhj() {
      return this.bqjputpzohrnokemsyu;
   }

   public double bvfdkggjqddsjbfwtoe() {
      return this.bcdsrmutciqzfexlmhf;
   }
}
