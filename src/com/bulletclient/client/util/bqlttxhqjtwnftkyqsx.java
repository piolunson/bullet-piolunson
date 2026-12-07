package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.EnumMap;
import java.util.Locale;
import java.util.function.BooleanSupplier;

public final class bqlttxhqjtwnftkyqsx extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh {
   private final EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw> bdufkgeexnfmqpszcaq = new EnumMap(
      bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.class
   );
   private final EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw> bwzgvcnawkqfknkvgof = new EnumMap(
      bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.class
   );
   private final EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bqlttxhqjtwnftkyqsx.bkctflqpmnptkckehdv> bgzqlpacltjpbbdglrg = new EnumMap(
      bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.class
   );

   public bqlttxhqjtwnftkyqsx() {
      super("Element Layout", "element_layout");
      this.bsyfbbcmziiejvzepzp(true);
   }

   public com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      String var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, BooleanSupplier var3
   ) {
      bqlttxhqjtwnftkyqsx.bkctflqpmnptkckehdv var4 = new bqlttxhqjtwnftkyqsx.bkctflqpmnptkckehdv(var1, var2, var3);
      this.bgzqlpacltjpbbdglrg.put(var2, var4);
      return var4;
   }

   private EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw> bvnzeoacxveukyzsydh(boolean var1) {
      return var1 ? this.bdufkgeexnfmqpszcaq : this.bwzgvcnawkqfknkvgof;
   }

   private bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2) {
      return (bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw)this.bvnzeoacxveukyzsydh(var1)
         .computeIfAbsent(var2, var0 -> new bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw());
   }

   public boolean bfxqezogxjgsojjjzvw(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2) {
      bqlttxhqjtwnftkyqsx.bkctflqpmnptkckehdv var3 = (bqlttxhqjtwnftkyqsx.bkctflqpmnptkckehdv)this.bgzqlpacltjpbbdglrg.get(var2);
      return this.benumylyzzmtucdkghr(var1, var2, var3 == null || var3.bzvssbwjahiclsrzxal());
   }

   public boolean benumylyzzmtucdkghr(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, boolean var3) {
      bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var4 = (bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw)this.bvnzeoacxveukyzsydh(var1).get(var2);
      return var4 != null && var4.bxkezivsysowohoggpo != null ? var4.bxkezivsysowohoggpo : var2.bogltrkimytylbnqqve(var1) && var3;
   }

   public void bfxqezogxjgsojjjzvw(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, boolean var3) {
      this.benumylyzzmtucdkghr(var1, var2).bxkezivsysowohoggpo = var3;
   }

   public int bkctflqpmnptkckehdv(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, int var3, int var4, int var5) {
      bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var6 = (bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw)this.bvnzeoacxveukyzsydh(var1).get(var2);
      return bkctflqpmnptkckehdv(var6 == null ? Double.NaN : var6.bfohbwvyecykoggyrai, var3, var4, var5);
   }

   public int benumylyzzmtucdkghr(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, int var3, int var4, int var5) {
      bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var6 = (bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw)this.bvnzeoacxveukyzsydh(var1).get(var2);
      return bkctflqpmnptkckehdv(var6 == null ? Double.NaN : var6.bjxdqckuiesknxsfats, var3, var4, var5);
   }

   private static int bkctflqpmnptkckehdv(double var0, int var2, int var3, int var4) {
      int var5 = Math.max(0, var4 - Math.max(0, var3));
      return Double.isFinite(var0) ? (int)Math.round(var0 * var5) : Math.clamp(var2, 0, var5);
   }

   public void bkctflqpmnptkckehdv(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var9 = this.benumylyzzmtucdkghr(var1, var2);
      int var10 = var7 - Math.max(0, var5);
      int var11 = var8 - Math.max(0, var6);
      if (var10 > 0) {
         var9.bfohbwvyecykoggyrai = Math.clamp((double)var3 / var10, 0.0, 1.0);
      }

      if (var11 > 0) {
         var9.bjxdqckuiesknxsfats = Math.clamp((double)var4 / var11, 0.0, 1.0);
      }
   }

   public void bvvjsfohvxmiundfxqx(boolean var1, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var2) {
      bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var3 = (bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw)this.bvnzeoacxveukyzsydh(var1).get(var2);
      if (var3 != null) {
         var3.bfohbwvyecykoggyrai = Double.NaN;
         var3.bjxdqckuiesknxsfats = Double.NaN;
      }
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bdufkgeexnfmqpszcaq.clear();
      this.bwzgvcnawkqfknkvgof.clear();
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      var1.add("compact", bkctflqpmnptkckehdv(this.bdufkgeexnfmqpszcaq));
      var1.add("detailed", bkctflqpmnptkckehdv(this.bwzgvcnawkqfknkvgof));
      return var1;
   }

   private static JsonObject bkctflqpmnptkckehdv(EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw> var0) {
      JsonObject var1 = new JsonObject();
      var0.forEach((var1x, var2) -> {
         JsonObject var3 = new JsonObject();
         if (var2.bxkezivsysowohoggpo != null) {
            var3.addProperty("visible", var2.bxkezivsysowohoggpo);
         }

         if (Double.isFinite(var2.bfohbwvyecykoggyrai)) {
            var3.addProperty("x", var2.bfohbwvyecykoggyrai);
         }

         if (Double.isFinite(var2.bjxdqckuiesknxsfats)) {
            var3.addProperty("y", var2.bjxdqckuiesknxsfats);
         }

         if (var3.size() != 0) {
            var1.add(var1x.key, var3);
         }
      });
      return var1;
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      this.bobwzwehhhdsnmvhjhg();
      if (var1 != null && var1.isJsonObject()) {
         bkctflqpmnptkckehdv(var1.getAsJsonObject().get("compact"), this.bdufkgeexnfmqpszcaq);
         bkctflqpmnptkckehdv(var1.getAsJsonObject().get("detailed"), this.bwzgvcnawkqfknkvgof);
      }
   }

   private static void bkctflqpmnptkckehdv(JsonElement var0, EnumMap<bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr, bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw> var1) {
      if (var0 != null && var0.isJsonObject()) {
         for (bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var5 : bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr.values()) {
            JsonElement var6 = var0.getAsJsonObject().get(var5.key);
            if (var6 != null && var6.isJsonObject()) {
               JsonObject var7 = var6.getAsJsonObject();
               bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var8 = new bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw();
               JsonElement var9 = var7.get("visible");
               if (var9 != null && var9.isJsonPrimitive() && var9.getAsJsonPrimitive().isBoolean()) {
                  var8.bxkezivsysowohoggpo = var9.getAsBoolean();
               }

               var8.bfohbwvyecykoggyrai = btaomodwytqnozbssan(var7.get("x"));
               var8.bjxdqckuiesknxsfats = btaomodwytqnozbssan(var7.get("y"));
               var1.put(var5, var8);
            }
         }
      }
   }

   private static double btaomodwytqnozbssan(JsonElement var0) {
      if (var0 != null && var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         double var1 = var0.getAsDouble();
         return Double.isFinite(var1) ? Math.clamp(var1, 0.0, 1.0) : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   public static enum benumylyzzmtucdkghr {
      HEAD("Player Head"),
      NAME("Name"),
      HEALTH_TEXT("Health Text"),
      HEALTH_BAR("Health Bar"),
      STANDING("Winning / Losing"),
      DISTANCE("Distance"),
      ARMOR("Equipment"),
      POPS("Totem Pops");

      private final String label;
      private final String key;

      private benumylyzzmtucdkghr(String var3) {
         this.label = var3;
         this.key = this.name().toLowerCase(Locale.ROOT);
      }

      public String label() {
         return this.label;
      }

      public boolean buuuwxrkhcvqfgqfdsm(boolean var1) {
         return true;
      }

      private boolean bogltrkimytylbnqqve(boolean var1) {
         return !var1 || this != DISTANCE && this != ARMOR;
      }
   }

   private static final class bfxqezogxjgsojjjzvw {
      Boolean bxkezivsysowohoggpo;
      double bfohbwvyecykoggyrai = Double.NaN;
      double bjxdqckuiesknxsfats = Double.NaN;
   }

   private final class bkctflqpmnptkckehdv extends com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw {
      private final bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr bscjigillidddnlmzkv;
      private final BooleanSupplier bawwsjugndhaxeelufj;

      bkctflqpmnptkckehdv(String var2, bqlttxhqjtwnftkyqsx.benumylyzzmtucdkghr var3, BooleanSupplier var4) {
         super(var2, true);
         this.bscjigillidddnlmzkv = var3;
         this.bawwsjugndhaxeelufj = var4;
         this.bsyfbbcmziiejvzepzp(true);
      }

      boolean bzvssbwjahiclsrzxal() {
         return super.bmwcsftxhkayxvxszyk();
      }

      @Override
      public boolean bmwcsftxhkayxvxszyk() {
         return bqlttxhqjtwnftkyqsx.this.bfxqezogxjgsojjjzvw(this.bawwsjugndhaxeelufj.getAsBoolean(), this.bscjigillidddnlmzkv);
      }

      @Override
      public void bdyoawrbljahdmcyqqi(boolean var1) {
         bqlttxhqjtwnftkyqsx.this.bfxqezogxjgsojjjzvw(this.bawwsjugndhaxeelufj.getAsBoolean(), this.bscjigillidddnlmzkv, var1);
      }

      @Override
      public void bcrjzecsrhrdfmjliwi() {
         this.bdyoawrbljahdmcyqqi(!this.bmwcsftxhkayxvxszyk());
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         boolean var1 = this.bawwsjugndhaxeelufj.getAsBoolean();
         boolean var2 = bqlttxhqjtwnftkyqsx.this.bfxqezogxjgsojjjzvw(!var1, this.bscjigillidddnlmzkv);
         super.bobwzwehhhdsnmvhjhg();
         bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw var3 = (bqlttxhqjtwnftkyqsx.bfxqezogxjgsojjjzvw)bqlttxhqjtwnftkyqsx.this.bvnzeoacxveukyzsydh(var1)
            .get(this.bscjigillidddnlmzkv);
         if (var3 != null) {
            var3.bxkezivsysowohoggpo = null;
         }

         if (bqlttxhqjtwnftkyqsx.this.bfxqezogxjgsojjjzvw(!var1, this.bscjigillidddnlmzkv) != var2) {
            bqlttxhqjtwnftkyqsx.this.bfxqezogxjgsojjjzvw(!var1, this.bscjigillidddnlmzkv, var2);
         }
      }
   }
}
