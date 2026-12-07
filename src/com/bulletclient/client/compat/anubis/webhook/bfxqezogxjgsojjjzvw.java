package com.bulletclient.client.compat.anubis.webhook;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   private final List<benumylyzzmtucdkghr> bgdlflmtythvwfcvofs = new ArrayList();
   private String bfrxmrfcpkfmktnbcer;

   public bfxqezogxjgsojjjzvw bwtmjyoodldjlwlvais(String var1) {
      this.bfrxmrfcpkfmktnbcer = var1;
      return this;
   }

   public bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(benumylyzzmtucdkghr var1) {
      if (var1 != null) {
         this.bgdlflmtythvwfcvofs.add(var1);
      }

      return this;
   }

   public JsonObject bkctflqpmnptkckehdv(bkctflqpmnptkckehdv var1) {
      if ((this.bfrxmrfcpkfmktnbcer == null || this.bfrxmrfcpkfmktnbcer.isBlank()) && this.bgdlflmtythvwfcvofs.isEmpty()) {
         throw new IllegalStateException("Webhook payload must include content or at least one embed");
      } else {
         JsonObject var2 = new JsonObject();
         var2.addProperty("username", var1.username());
         var2.addProperty("avatar_url", var1.avatarUrl());
         if (this.bfrxmrfcpkfmktnbcer != null && !this.bfrxmrfcpkfmktnbcer.isBlank()) {
            var2.addProperty("content", this.bfrxmrfcpkfmktnbcer);
         }

         if (!this.bgdlflmtythvwfcvofs.isEmpty()) {
            JsonArray var3 = new JsonArray();

            for (benumylyzzmtucdkghr var5 : this.bgdlflmtythvwfcvofs) {
               var3.add(var5.toJson());
            }

            var2.add("embeds", var3);
         }

         return var2;
      }
   }
}
