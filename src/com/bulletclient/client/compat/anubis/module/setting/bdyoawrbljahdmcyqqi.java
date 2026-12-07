package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bdyoawrbljahdmcyqqi extends bssjifcbliuubueddkh {
   private final com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm bktwfujppoqgyvfriue;
   private String bjxjvvxrqxexzuzjucd;
   private boolean bamlyporgcrlsldxtee;
   private List<bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv> bubpbptbxpphopdakev = List.of();
   private bdyoawrbljahdmcyqqi bclwdrvtplzlvhqsiyh;
   private bdyoawrbljahdmcyqqi bhcylizljqhyrlgszft;

   public bdyoawrbljahdmcyqqi(String var1, String var2) {
      super(var1);
      this.bktwfujppoqgyvfriue = new com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm(var2, 512);
   }

   public bdyoawrbljahdmcyqqi byfbkffefszbolnfgdo(String var1) {
      this.bjxjvvxrqxexzuzjucd = var1;
      return this;
   }

   public String bytazxxurefodcpzjkt() {
      return this.bjxjvvxrqxexzuzjucd;
   }

   public bdyoawrbljahdmcyqqi buxwgylesshlhtekqng() {
      this.bamlyporgcrlsldxtee = true;
      return this;
   }

   public boolean bicktmiqaqzukdmzrxk() {
      return this.bamlyporgcrlsldxtee;
   }

   public bdyoawrbljahdmcyqqi bjbuqboszjjecjhwvtr(List<bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv> var1) {
      this.bubpbptbxpphopdakev = List.copyOf(var1);
      return this;
   }

   public List<bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv> bvvvguzjwffplwwtmfd() {
      return this.bubpbptbxpphopdakev;
   }

   public bdyoawrbljahdmcyqqi bkctflqpmnptkckehdv(bdyoawrbljahdmcyqqi var1) {
      this.bclwdrvtplzlvhqsiyh = var1;
      var1.bhcylizljqhyrlgszft = this;
      return this;
   }

   public bdyoawrbljahdmcyqqi bbirpmnjcmqtprpnzfd() {
      return this.bclwdrvtplzlvhqsiyh;
   }

   public bdyoawrbljahdmcyqqi bfztmnecqncltoyqths() {
      return this.bhcylizljqhyrlgszft;
   }

   public String bftnhtyrririhlmzfns() {
      return this.bktwfujppoqgyvfriue.bftnhtyrririhlmzfns();
   }

   public void bxlrbwggitbjmynjyzm(String var1) {
      if (!this.bktwfujppoqgyvfriue.bftnhtyrririhlmzfns().equals(var1)) {
         this.bktwfujppoqgyvfriue.bxlrbwggitbjmynjyzm(var1);
         this.balanpoilkqqzfqcwkg();
      }
   }

   public String bhhxczeugahgdlcesjx() {
      return this.bftnhtyrririhlmzfns();
   }

   public com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm bpfwyuydxovvnitmeci() {
      return this.bktwfujppoqgyvfriue;
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      return new JsonPrimitive(this.bktwfujppoqgyvfriue.bftnhtyrririhlmzfns());
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            this.bktwfujppoqgyvfriue.bxlrbwggitbjmynjyzm(var1.getAsString());
         } catch (RuntimeException var3) {
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public record bkctflqpmnptkckehdv(String value, String label, String icon, boolean glint) {
   }
}
