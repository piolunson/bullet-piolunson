package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class brtrqdjaojhkiehriqq extends bssjifcbliuubueddkh {
   private int value;

   public brtrqdjaojhkiehriqq(String var1, int var2) {
      super(var1);
      this.value = var2;
   }

   public int value() {
      return this.value;
   }

   public void bucoluonrhhcgfjnzzy(int var1) {
      if (this.value != var1) {
         this.value = var1;
         this.balanpoilkqqzfqcwkg();
      }
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      return new JsonPrimitive(this.value);
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null && var1.isJsonPrimitive()) {
         try {
            int var2 = var1.getAsInt();
            if (var2 == -1 || com.bulletclient.client.compat.anubis.input.bkctflqpmnptkckehdv.bssjifcbliuubueddkh(var2)) {
               this.value = var2;
            }
         } catch (RuntimeException var3) {
         }
      }
   }
}
