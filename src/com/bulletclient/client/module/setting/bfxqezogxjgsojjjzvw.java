package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class bfxqezogxjgsojjjzvw extends bssjifcbliuubueddkh {
   private boolean bjpuozutkopfbpijabw;
   private final boolean bsvfpyrtnjexcmqbshv;

   public bfxqezogxjgsojjjzvw(String var1, boolean var2) {
      super(var1);
      this.bjpuozutkopfbpijabw = var2;
      this.bsvfpyrtnjexcmqbshv = var2;
   }

   public bfxqezogxjgsojjjzvw(String var1, String var2, boolean var3) {
      super(var1, var2);
      this.bjpuozutkopfbpijabw = var3;
      this.bsvfpyrtnjexcmqbshv = var3;
   }

   public boolean bmwcsftxhkayxvxszyk() {
      return this.bjpuozutkopfbpijabw;
   }

   public void bdyoawrbljahdmcyqqi(boolean var1) {
      this.bjpuozutkopfbpijabw = var1;
   }

   public void bcrjzecsrhrdfmjliwi() {
      this.bjpuozutkopfbpijabw = !this.bjpuozutkopfbpijabw;
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bjpuozutkopfbpijabw = this.bsvfpyrtnjexcmqbshv;
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      return new JsonPrimitive(this.bjpuozutkopfbpijabw);
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.bjpuozutkopfbpijabw = var1.getAsBoolean();
      }
   }
}
