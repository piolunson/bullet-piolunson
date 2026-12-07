package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class bgwhwihbukxgcmfkmlw extends bssjifcbliuubueddkh {
   private final String[] beczrsifwxijfkbkeyo;
   private final String bpvtisevptowygptjaz;
   private String value;

   public bgwhwihbukxgcmfkmlw(String var1, String var2, String... var3) {
      this(var1, var2, var3, var1.toLowerCase().replace(' ', '_'));
   }

   public bgwhwihbukxgcmfkmlw(String var1, String var2, String[] var3, String var4) {
      super(var1, var4);
      this.beczrsifwxijfkbkeyo = var3;
      this.value = var2;
      this.bpvtisevptowygptjaz = var2;
   }

   public String bftnhtyrririhlmzfns() {
      return this.value;
   }

   public String[] bvgkcivcsphmfabycgo() {
      return this.beczrsifwxijfkbkeyo;
   }

   public boolean bzasaihdbjxonxhsoky(String var1) {
      return this.value.equals(var1);
   }

   public void bxlrbwggitbjmynjyzm(String var1) {
      for (String var5 : this.beczrsifwxijfkbkeyo) {
         if (var5.equals(var1)) {
            this.value = var5;
            return;
         }
      }
   }

   public void bttayomqqdisfawluxa() {
      for (int var1 = 0; var1 < this.beczrsifwxijfkbkeyo.length; var1++) {
         if (this.beczrsifwxijfkbkeyo[var1].equals(this.value)) {
            this.value = this.beczrsifwxijfkbkeyo[(var1 + 1) % this.beczrsifwxijfkbkeyo.length];
            return;
         }
      }
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.value = this.bpvtisevptowygptjaz;
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.bxlrbwggitbjmynjyzm(var1.getAsString());
      }
   }
}
