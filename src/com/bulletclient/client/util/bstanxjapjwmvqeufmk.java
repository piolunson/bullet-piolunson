package com.bulletclient.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class bstanxjapjwmvqeufmk extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh {
   private JsonElement bahnpklazqwbaispxku = new JsonPrimitive(1);

   public bstanxjapjwmvqeufmk() {
      super("Fast Response Revision", "fast_response_revision");
      this.benumylyzzmtucdkghr(() -> false);
   }

   @Override
   public void bobwzwehhhdsnmvhjhg() {
      this.bahnpklazqwbaispxku = new JsonPrimitive(1);
   }

   @Override
   public JsonElement brlqdiqbzxptcpxnwgb() {
      return this.bahnpklazqwbaispxku.deepCopy();
   }

   @Override
   public void benumylyzzmtucdkghr(JsonElement var1) {
      if (var1 != null) {
         this.bahnpklazqwbaispxku = var1.deepCopy();
      }
   }
}
