package com.bulletclient.client.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class benumylyzzmtucdkghr extends bssjifcbliuubueddkh {
   private final List<String> bzmpjmenzsrkthvnxcu = new ArrayList();
   private final List<String> bvtvtnmrapwnjdtyfum;
   private String blecdfoeqgwiclgpjef = "";
   private Runnable bwgmlsdiqwqdoqmhmah = () -> {};

   public benumylyzzmtucdkghr(String var1, String... var2) {
      super(var1);
      this.bvtvtnmrapwnjdtyfum = new ArrayList();

      for (String var6 : var2) {
         String var7 = normalize(var6);
         if (!var7.isEmpty() && !this.bvtvtnmrapwnjdtyfum.contains(var7)) {
            this.bvtvtnmrapwnjdtyfum.add(var7);
         }
      }

      this.bzmpjmenzsrkthvnxcu.addAll(this.bvtvtnmrapwnjdtyfum);
   }

   private static String normalize(String var0) {
      if (var0 == null) {
         return "";
      } else {
         String var1 = var0.trim().toLowerCase();
         int var2 = var1.indexOf(58);
         if (var2 >= 0) {
            var1 = var1.substring(var2 + 1);
         }

         return var1.trim();
      }
   }

   public List<String> bfiabldqeypceaupexb() {
      return this.bzmpjmenzsrkthvnxcu;
   }

   public List<benumylyzzmtucdkghr.bkctflqpmnptkckehdv> brxghkzndjjjpgykaws() {
      ArrayList var1 = new ArrayList();
      class_7923.field_41175.forEach(var1x -> {
         class_2960 var2 = class_7923.field_41175.method_10221(var1x);
         if (var2 != null && !var2.method_12832().isEmpty()) {
            var1.add(new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var2.method_12832(), var1x.method_9518().getString(), new class_1799(var1x)));
         }
      });
      var1.sort((var0, var1x) -> String.CASE_INSENSITIVE_ORDER.compare(var0.path(), var1x.path()));
      return var1;
   }

   public List<String> bogstckmapadcvtxgfy() {
      ArrayList var1 = new ArrayList();

      for (benumylyzzmtucdkghr.bkctflqpmnptkckehdv var3 : this.brxghkzndjjjpgykaws()) {
         var1.add(var3.path());
      }

      return var1;
   }

   public String brsscgfakuaavfclqov() {
      return "Select Blocks";
   }

   public boolean bfbtwnsojrgvexfblol() {
      return true;
   }

   public boolean bxchgglfuquhpchhwhf(String var1) {
      return this.bzmpjmenzsrkthvnxcu.contains(normalize(var1));
   }

   public boolean bhtrpfetwbyhcyfogrv(String var1) {
      String var2 = normalize(var1);
      if (!var2.isEmpty() && !this.bzmpjmenzsrkthvnxcu.contains(var2)) {
         this.bzmpjmenzsrkthvnxcu.add(var2);
         this.bwgmlsdiqwqdoqmhmah.run();
         return true;
      } else {
         return false;
      }
   }

   public boolean bowbyjwdlahookjtrcy(String var1) {
      boolean var2 = this.bzmpjmenzsrkthvnxcu.remove(normalize(var1));
      if (var2) {
         this.bwgmlsdiqwqdoqmhmah.run();
      }

      return var2;
   }

   public String benxovnpbqungdcgcek() {
      return this.blecdfoeqgwiclgpjef;
   }

   public void bttxujkepyvlfukbpxd(String var1) {
      this.blecdfoeqgwiclgpjef = var1 == null ? "" : var1;
   }

   public void buwpotudoctfmwsyugj(String var1) {
      if (var1 != null) {
         for (int var2 = 0; var2 < var1.length(); var2++) {
            char var3 = var1.charAt(var2);
            if (var3 >= 'A' && var3 <= 'Z') {
               var3 = Character.toLowerCase(var3);
            }

            boolean var4 = var3 >= 'a' && var3 <= 'z' || var3 >= '0' && var3 <= '9' || var3 == '_' || var3 == '/' || var3 == ':' || var3 == '.' || var3 == '-';
            if (var4) {
               this.blecdfoeqgwiclgpjef = this.blecdfoeqgwiclgpjef + var3;
            }
         }
      }
   }

   public void bldegecbxudljpwtbpk() {
      if (!this.blecdfoeqgwiclgpjef.isEmpty()) {
         this.blecdfoeqgwiclgpjef = this.blecdfoeqgwiclgpjef.substring(0, this.blecdfoeqgwiclgpjef.length() - 1);
      }
   }

   public boolean bjjylyijyqshkklahws() {
      boolean var1 = this.bhtrpfetwbyhcyfogrv(this.blecdfoeqgwiclgpjef);
      this.blecdfoeqgwiclgpjef = "";
      return var1;
   }

   public void bdyoawrbljahdmcyqqi(Runnable var1) {
      this.bwgmlsdiqwqdoqmhmah = var1 == null ? () -> {} : var1;
   }

   public Runnable buufdndaboyulpemplk() {
      return this.bwgmlsdiqwqdoqmhmah;
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bzmpjmenzsrkthvnxcu.clear();
      this.bzmpjmenzsrkthvnxcu.addAll(this.bvtvtnmrapwnjdtyfum);
      this.blecdfoeqgwiclgpjef = "";
      this.bwgmlsdiqwqdoqmhmah.run();
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      JsonArray var1 = new JsonArray();

      for (String var3 : this.bzmpjmenzsrkthvnxcu) {
         var1.add(var3);
      }

      return var1;
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonArray()) {
         this.bzmpjmenzsrkthvnxcu.clear();

         for (JsonElement var3 : var1.getAsJsonArray()) {
            String var4 = normalize(var3.getAsString());
            if (!var4.isEmpty() && !this.bzmpjmenzsrkthvnxcu.contains(var4)) {
               this.bzmpjmenzsrkthvnxcu.add(var4);
            }
         }

         this.bwgmlsdiqwqdoqmhmah.run();
      }
   }

   public record bkctflqpmnptkckehdv(String path, String label, class_1799 icon) {
   }
}
