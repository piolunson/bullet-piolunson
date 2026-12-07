package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bvvjsfohvxmiundfxqx extends bssjifcbliuubueddkh {
   private final com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv bwjxhtlgaikmdypbegd;

   public bvvjsfohvxmiundfxqx(String var1, boolean var2) {
      super(var1);
      this.bwjxhtlgaikmdypbegd = new com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv(var2);
   }

   public boolean bmwcsftxhkayxvxszyk() {
      return this.bwjxhtlgaikmdypbegd.bmwcsftxhkayxvxszyk();
   }

   public void bdyoawrbljahdmcyqqi(boolean var1) {
      if (this.bwjxhtlgaikmdypbegd.bmwcsftxhkayxvxszyk() != var1) {
         this.bwjxhtlgaikmdypbegd.bdyoawrbljahdmcyqqi(var1);
         this.balanpoilkqqzfqcwkg();
      }
   }

   public com.bulletclient.client.compat.anubis.support.bkctflqpmnptkckehdv beawpqcoiegylnlhouy() {
      return this.bwjxhtlgaikmdypbegd;
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      return new JsonPrimitive(this.bwjxhtlgaikmdypbegd.bmwcsftxhkayxvxszyk());
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            this.bwjxhtlgaikmdypbegd.bdyoawrbljahdmcyqqi(var1.getAsBoolean());
         } catch (RuntimeException var3) {
         }
      }
   }
}
