package com.bulletclient.client.compat.anubis.webhook;

import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bvvjsfohvxmiundfxqx {
   private final HttpClient bcwboswizxbqciapzrz = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();

   public boolean bkctflqpmnptkckehdv(bkctflqpmnptkckehdv var1, bfxqezogxjgsojjjzvw var2, bmbgtfexqjmlowzobzx.bkctflqpmnptkckehdv var3) {
      JsonObject var4;
      try {
         var4 = var2.bkctflqpmnptkckehdv(var1);
      } catch (RuntimeException var8) {
         com.bulletclient.client.compat.anubis.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm.warn("[Anubis] Failed to build webhook payload", var8);
         return false;
      }

      HttpRequest var5 = HttpRequest.newBuilder(URI.create(var1.url()))
         .timeout(Duration.ofSeconds(10L))
         .header("Content-Type", "application/json")
         .POST(BodyPublishers.ofString(var4.toString()))
         .build();

      try {
         if (!var3.bvsrsbxwseagvdixsoh()) {
            return false;
         }

         HttpResponse var6 = this.bcwboswizxbqciapzrz.send(var5, BodyHandlers.discarding());
         int var7 = var6.statusCode();
         if (var7 >= 200 && var7 < 300) {
            return true;
         }

         com.bulletclient.client.compat.anubis.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm.warn("[Anubis] Webhook request failed with status {}", var7);
      } catch (InterruptedException | IOException var9) {
         if (var9 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
         }

         com.bulletclient.client.compat.anubis.bkctflqpmnptkckehdv.bsxubcxqdnuuobulofm.warn("[Anubis] Webhook request failed", var9);
      }

      return false;
   }
}
