package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class bhchzcpptyvoksmewkr extends bssjifcbliuubueddkh {
   private static final int birwcpcelpyezfqkkzd = 64;
   private String value;
   private final String blbciqevjqqkjdduslj;
   private final int btubaurrvryqozwtznm;

   public bhchzcpptyvoksmewkr(String var1, String var2) {
      this(var1, var2, 64);
   }

   public bhchzcpptyvoksmewkr(String var1, String var2, int var3) {
      super(var1);
      this.value = var2;
      this.blbciqevjqqkjdduslj = var2;
      this.btubaurrvryqozwtznm = var3;
   }

   public String bftnhtyrririhlmzfns() {
      return this.value;
   }

   public void bxlrbwggitbjmynjyzm(String var1) {
      this.value = var1;
   }

   public int bfhbngzmpyblyxhetmu() {
      return this.btubaurrvryqozwtznm;
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.value = this.blbciqevjqqkjdduslj;
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.value = var1.getAsString();
      }
   }
}
