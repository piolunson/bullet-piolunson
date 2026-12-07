package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv extends bssjifcbliuubueddkh {
   private final Runnable bjvywiwmcrarxyrddgi;

   public bkctflqpmnptkckehdv(String var1, Runnable var2) {
      super(var1);
      this.bjvywiwmcrarxyrddgi = var2;
   }

   public void run() {
      this.bjvywiwmcrarxyrddgi.run();
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      return JsonNull.INSTANCE;
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
   }
}
