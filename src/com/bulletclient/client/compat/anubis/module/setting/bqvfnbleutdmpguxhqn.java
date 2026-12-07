package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bqvfnbleutdmpguxhqn extends bssjifcbliuubueddkh {
   private List<String> bywvjucvltpkdozszhc;
   private int bqpyzkhridrlumeqdca;
   private String bhzdkiqbdfipmovvqhd;

   public bqvfnbleutdmpguxhqn(String var1, String var2, String... var3) {
      super(var1);
      this.bywvjucvltpkdozszhc = List.copyOf(Arrays.asList(var3));
      this.bdweqfedteebsuatzjt(Math.max(0, this.bywvjucvltpkdozszhc.indexOf(var2)));
   }

   public String bftnhtyrririhlmzfns() {
      return this.bhzdkiqbdfipmovvqhd;
   }

   public boolean bzasaihdbjxonxhsoky(String var1) {
      return this.bhzdkiqbdfipmovvqhd == var1 || this.bhzdkiqbdfipmovvqhd.equals(var1);
   }

   public void bxlrbwggitbjmynjyzm(String var1) {
      int var2 = this.bywvjucvltpkdozszhc.indexOf(var1);
      if (var2 >= 0 && var2 != this.bqpyzkhridrlumeqdca) {
         this.bdweqfedteebsuatzjt(var2);
         this.balanpoilkqqzfqcwkg();
      }
   }

   public String value() {
      return this.bftnhtyrririhlmzfns();
   }

   public List<String> bdsikyimwwdrxflwzsl() {
      return this.bywvjucvltpkdozszhc;
   }

   public void bzkstwxwvmfnbzwwxya(List<String> var1) {
      if (!var1.isEmpty() && !var1.equals(this.bywvjucvltpkdozszhc)) {
         this.bywvjucvltpkdozszhc = List.copyOf(var1);
         int var2 = this.bywvjucvltpkdozszhc.indexOf(this.bhzdkiqbdfipmovvqhd);
         if (var2 >= 0) {
            this.bqpyzkhridrlumeqdca = var2;
         } else {
            this.bdweqfedteebsuatzjt(0);
            this.balanpoilkqqzfqcwkg();
         }
      }
   }

   public void bsnowosthidiawgedkk() {
      if (this.bywvjucvltpkdozszhc.size() >= 2) {
         this.bdweqfedteebsuatzjt((this.bqpyzkhridrlumeqdca + 1) % this.bywvjucvltpkdozszhc.size());
         this.balanpoilkqqzfqcwkg();
      }
   }

   private void bdweqfedteebsuatzjt(int var1) {
      this.bqpyzkhridrlumeqdca = var1;
      this.bhzdkiqbdfipmovvqhd = (String)this.bywvjucvltpkdozszhc.get(var1);
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      return new JsonPrimitive(this.bftnhtyrririhlmzfns());
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            int var2 = this.bywvjucvltpkdozszhc.indexOf(var1.getAsString());
            if (var2 >= 0) {
               this.bdweqfedteebsuatzjt(var2);
            }
         } catch (RuntimeException var3) {
         }
      }
   }
}
