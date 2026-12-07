package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class bvvjsfohvxmiundfxqx extends bssjifcbliuubueddkh {
   private float bctlsoqijybzanyojmk;
   private float bugilmvwjfxcpxsjtor;
   private float blngfulfttdfslzgunr;
   private final float bbkuygppgojjjuzjpsm;
   private final float bggixdavifyzdivqipm;
   private final float bmenbnwhmfymthrmryx;

   public bvvjsfohvxmiundfxqx(String var1, float var2, float var3, float var4) {
      super(var1);
      this.bctlsoqijybzanyojmk = btktsyzjpevueiiqpxe(var2);
      this.bugilmvwjfxcpxsjtor = btktsyzjpevueiiqpxe(var3);
      this.blngfulfttdfslzgunr = btktsyzjpevueiiqpxe(var4);
      this.bbkuygppgojjjuzjpsm = this.bctlsoqijybzanyojmk;
      this.bggixdavifyzdivqipm = this.bugilmvwjfxcpxsjtor;
      this.bmenbnwhmfymthrmryx = this.blngfulfttdfslzgunr;
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bctlsoqijybzanyojmk = this.bbkuygppgojjjuzjpsm;
      this.bugilmvwjfxcpxsjtor = this.bggixdavifyzdivqipm;
      this.blngfulfttdfslzgunr = this.bmenbnwhmfymthrmryx;
   }

   public bvvjsfohvxmiundfxqx(String var1, String var2, float var3, float var4, float var5) {
      super(var1, var2);
      this.bctlsoqijybzanyojmk = this.bbkuygppgojjjuzjpsm = btktsyzjpevueiiqpxe(var3);
      this.bugilmvwjfxcpxsjtor = this.bggixdavifyzdivqipm = btktsyzjpevueiiqpxe(var4);
      this.blngfulfttdfslzgunr = this.bmenbnwhmfymthrmryx = btktsyzjpevueiiqpxe(var5);
   }

   public float bpvqghyyqcbnbqxnzhb() {
      return this.bctlsoqijybzanyojmk;
   }

   public float bdbvqfgrrnlykvtdejv() {
      return this.bugilmvwjfxcpxsjtor;
   }

   public float bceshbgawqaxmizvrdy() {
      return this.blngfulfttdfslzgunr;
   }

   public void bsxubcxqdnuuobulofm(float var1) {
      this.bctlsoqijybzanyojmk = btktsyzjpevueiiqpxe(var1);
   }

   public void bgwhwihbukxgcmfkmlw(float var1) {
      this.bugilmvwjfxcpxsjtor = btktsyzjpevueiiqpxe(var1);
   }

   public void brtrqdjaojhkiehriqq(float var1) {
      this.blngfulfttdfslzgunr = btktsyzjpevueiiqpxe(var1);
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("r", this.bctlsoqijybzanyojmk);
      var1.addProperty("g", this.bugilmvwjfxcpxsjtor);
      var1.addProperty("b", this.blngfulfttdfslzgunr);
      return var1;
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         if (var2.has("r")) {
            this.bsxubcxqdnuuobulofm(var2.get("r").getAsFloat());
         }

         if (var2.has("g")) {
            this.bgwhwihbukxgcmfkmlw(var2.get("g").getAsFloat());
         }

         if (var2.has("b")) {
            this.brtrqdjaojhkiehriqq(var2.get("b").getAsFloat());
         }
      }
   }

   private static float btktsyzjpevueiiqpxe(float var0) {
      return Math.max(0.0F, Math.min(var0, 1.0F));
   }
}
