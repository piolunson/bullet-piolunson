package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Consumer;
import java.util.function.Predicate;

public final class bqvfnbleutdmpguxhqn extends bgwhwihbukxgcmfkmlw {
   private final Consumer<String> bhxzdfyyexvvtzciids;
   private final Predicate<String> bwyezztwodkeopaekhg;

   public bqvfnbleutdmpguxhqn(String var1, Consumer<String> var2, Predicate<String> var3, String... var4) {
      super(var1, "Custom", bkctflqpmnptkckehdv(var4));
      this.bhxzdfyyexvvtzciids = var2;
      this.bwyezztwodkeopaekhg = var3;
   }

   private static String[] bkctflqpmnptkckehdv(String[] var0) {
      String[] var1 = new String[var0.length + 1];
      var1[0] = "Custom";
      System.arraycopy(var0, 0, var1, 1, var0.length);
      return var1;
   }

   @Override
   public String bftnhtyrririhlmzfns() {
      String var1 = super.bftnhtyrririhlmzfns();
      if (!var1.equals("Custom") && !this.bwyezztwodkeopaekhg.test(var1)) {
         super.bxlrbwggitbjmynjyzm("Custom");
      }

      return super.bftnhtyrririhlmzfns();
   }

   @Override
   public boolean bzasaihdbjxonxhsoky(String var1) {
      return this.bftnhtyrririhlmzfns().equals(var1);
   }

   @Override
   public void bxlrbwggitbjmynjyzm(String var1) {
      boolean var2 = false;

      for (String var6 : this.bvgkcivcsphmfabycgo()) {
         if (var6.equals(var1)) {
            var2 = true;
         }
      }

      if (var2) {
         super.bxlrbwggitbjmynjyzm(var1);
         if (!var1.equals("Custom")) {
            this.bhxzdfyyexvvtzciids.accept(var1);
         }
      }
   }

   @Override
   public void bttayomqqdisfawluxa() {
      this.bftnhtyrririhlmzfns();
      super.bttayomqqdisfawluxa();
      String var1 = super.bftnhtyrririhlmzfns();
      if (!var1.equals("Custom")) {
         this.bhxzdfyyexvvtzciids.accept(var1);
      }
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      return new JsonPrimitive(this.bftnhtyrririhlmzfns());
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         super.bxlrbwggitbjmynjyzm(var1.getAsString());
      }
   }
}
