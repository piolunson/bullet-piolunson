package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bsxubcxqdnuuobulofm extends bssjifcbliuubueddkh {
   private final float[] blrbvfjeocpajmgwemo;
   private int bthchkftfhxwsqnvxzs;
   private int bcclkgfgyxynmwjzgvk;
   private int bliwybyhpmmouxogwfy;
   private int brejshsjzbwxgakxwpo;
   private int bbjyjuzkwiszoxiugdk;

   public bsxubcxqdnuuobulofm(String var1, int var2) {
      super(var1);
      this.blrbvfjeocpajmgwemo = new float[]{(var2 >> 16 & 0xFF) / 255.0F, (var2 >> 8 & 0xFF) / 255.0F, (var2 & 0xFF) / 255.0F, (var2 >>> 24 & 0xFF) / 255.0F};
   }

   public float[] bcvjlemkkbiiycfguep() {
      return this.blrbvfjeocpajmgwemo;
   }

   public void bhlnjkjecynkkuuajfo(int var1) {
      if (this.bvvnfqgeosrpuksupcb() != var1) {
         this.bsnsgoscledcgljnroo(var1);
         this.balanpoilkqqzfqcwkg();
      }
   }

   public int bvvnfqgeosrpuksupcb() {
      int var1 = Float.floatToRawIntBits(this.blrbvfjeocpajmgwemo[0]);
      int var2 = Float.floatToRawIntBits(this.blrbvfjeocpajmgwemo[1]);
      int var3 = Float.floatToRawIntBits(this.blrbvfjeocpajmgwemo[2]);
      int var4 = Float.floatToRawIntBits(this.blrbvfjeocpajmgwemo[3]);
      if (var1 != this.bcclkgfgyxynmwjzgvk || var2 != this.bliwybyhpmmouxogwfy || var3 != this.brejshsjzbwxgakxwpo || var4 != this.bbjyjuzkwiszoxiugdk) {
         this.bthchkftfhxwsqnvxzs = this.bbsmojtzibeqfrlrbii();
         this.bcclkgfgyxynmwjzgvk = var1;
         this.bliwybyhpmmouxogwfy = var2;
         this.brejshsjzbwxgakxwpo = var3;
         this.bbjyjuzkwiszoxiugdk = var4;
      }

      return this.bthchkftfhxwsqnvxzs;
   }

   public int rgb() {
      return this.bvvnfqgeosrpuksupcb() & 16777215;
   }

   public int brjmflnnuwtobramjjj(int var1) {
      return bpzotoruksazpirqayu(var1) << 24 | this.bvvnfqgeosrpuksupcb() & 16777215;
   }

   private int bbsmojtzibeqfrlrbii() {
      return bkctflqpmnptkckehdv(this.blrbvfjeocpajmgwemo[0], this.blrbvfjeocpajmgwemo[1], this.blrbvfjeocpajmgwemo[2], this.blrbvfjeocpajmgwemo[3]);
   }

   private static int bkctflqpmnptkckehdv(float var0, float var1, float var2, float var3) {
      int var4 = Math.round(bqvfnbleutdmpguxhqn(var3) * 255.0F);
      int var5 = Math.round(bqvfnbleutdmpguxhqn(var0) * 255.0F);
      int var6 = Math.round(bqvfnbleutdmpguxhqn(var1) * 255.0F);
      int var7 = Math.round(bqvfnbleutdmpguxhqn(var2) * 255.0F);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   @Override
   public JsonElement bfxqezogxjgsojjjzvw(JsonElement var1) {
      try {
         if (var1 != null && var1.isJsonObject()) {
            JsonObject var5 = var1.getAsJsonObject();
            return new JsonPrimitive(
               biwzzcptwarlwsbpttu(
                  bkctflqpmnptkckehdv(
                     bkctflqpmnptkckehdv(var5, "r", 0.0F),
                     bkctflqpmnptkckehdv(var5, "g", 0.0F),
                     bkctflqpmnptkckehdv(var5, "b", 0.0F),
                     bkctflqpmnptkckehdv(var5, "a", 1.0F)
                  )
               )
            );
         }

         if (var1 != null && var1.isJsonArray() && var1.getAsJsonArray().size() >= 3) {
            JsonArray var2 = var1.getAsJsonArray();
            float var3 = var2.size() > 3 ? var2.get(3).getAsFloat() : 1.0F;
            return new JsonPrimitive(
               biwzzcptwarlwsbpttu(bkctflqpmnptkckehdv(var2.get(0).getAsFloat(), var2.get(1).getAsFloat(), var2.get(2).getAsFloat(), var3))
            );
         }
      } catch (RuntimeException var4) {
      }

      return var1;
   }

   public static String biwzzcptwarlwsbpttu(int var0) {
      return String.format("%08X", var0);
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("r", bqvfnbleutdmpguxhqn(this.blrbvfjeocpajmgwemo[0]));
      var1.addProperty("g", bqvfnbleutdmpguxhqn(this.blrbvfjeocpajmgwemo[1]));
      var1.addProperty("b", bqvfnbleutdmpguxhqn(this.blrbvfjeocpajmgwemo[2]));
      var1.addProperty("a", bqvfnbleutdmpguxhqn(this.blrbvfjeocpajmgwemo[3]));
      return var1;
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null) {
         try {
            if (var1.isJsonObject()) {
               JsonObject var6 = var1.getAsJsonObject();
               this.blrbvfjeocpajmgwemo[0] = bkctflqpmnptkckehdv(var6, "r", this.blrbvfjeocpajmgwemo[0]);
               this.blrbvfjeocpajmgwemo[1] = bkctflqpmnptkckehdv(var6, "g", this.blrbvfjeocpajmgwemo[1]);
               this.blrbvfjeocpajmgwemo[2] = bkctflqpmnptkckehdv(var6, "b", this.blrbvfjeocpajmgwemo[2]);
               this.blrbvfjeocpajmgwemo[3] = bkctflqpmnptkckehdv(var6, "a", this.blrbvfjeocpajmgwemo[3]);
               this.bpbataxrwzefbfgjros();
               return;
            }

            if (var1.isJsonArray()) {
               JsonArray var5 = var1.getAsJsonArray();

               for (int var3 = 0; var3 < Math.min(4, var5.size()); var3++) {
                  this.blrbvfjeocpajmgwemo[var3] = bqvfnbleutdmpguxhqn(var5.get(var3).getAsFloat());
               }

               return;
            }

            if (var1.isJsonPrimitive()) {
               JsonPrimitive var2 = var1.getAsJsonPrimitive();
               if (var2.isString()) {
                  this.blklinadntqrwjehngz(var2.getAsString());
               } else if (var2.isNumber()) {
                  this.bsnsgoscledcgljnroo(var2.getAsInt());
               }
            }
         } catch (RuntimeException var4) {
         }
      }
   }

   private void blklinadntqrwjehngz(String var1) {
      String var2 = var1.trim();
      if (var2.startsWith("#")) {
         var2 = var2.substring(1);
      }

      if (var2.length() == 6) {
         var2 = "FF" + var2;
      }

      if (var2.length() == 8) {
         this.bsnsgoscledcgljnroo((int)Long.parseLong(var2, 16));
      }
   }

   private void bsnsgoscledcgljnroo(int var1) {
      this.blrbvfjeocpajmgwemo[0] = (var1 >> 16 & 0xFF) / 255.0F;
      this.blrbvfjeocpajmgwemo[1] = (var1 >> 8 & 0xFF) / 255.0F;
      this.blrbvfjeocpajmgwemo[2] = (var1 & 0xFF) / 255.0F;
      this.blrbvfjeocpajmgwemo[3] = (var1 >>> 24 & 0xFF) / 255.0F;
   }

   private void bpbataxrwzefbfgjros() {
      for (int var1 = 0; var1 < this.blrbvfjeocpajmgwemo.length; var1++) {
         this.blrbvfjeocpajmgwemo[var1] = bqvfnbleutdmpguxhqn(this.blrbvfjeocpajmgwemo[var1]);
      }
   }

   private static float bkctflqpmnptkckehdv(JsonObject var0, String var1, float var2) {
      return !var0.has(var1) ? var2 : bqvfnbleutdmpguxhqn(var0.get(var1).getAsFloat());
   }

   private static float bqvfnbleutdmpguxhqn(float var0) {
      return !Float.isNaN(var0) && !Float.isInfinite(var0) ? Math.max(0.0F, Math.min(1.0F, var0)) : 1.0F;
   }

   private static int bpzotoruksazpirqayu(int var0) {
      return Math.max(0, Math.min(255, var0));
   }
}
