package com.bulletclient.client.util.presence;

import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public final class bkctflqpmnptkckehdv {
   public static final String beznazmdwhpezwfbtsh = "1527110436846178374";
   public static final int beazieupffirxrkllbd = 65536;

   public static byte[] bkctflqpmnptkckehdv(int var0, byte[] var1) {
      if (var0 >= 0 && var0 <= 4 && var1.length <= 65536) {
         return ByteBuffer.allocate(var1.length + 8).order(ByteOrder.LITTLE_ENDIAN).putInt(var0).putInt(var1.length).put(var1).array();
      } else {
         throw new IllegalArgumentException("Invalid local RPC frame.");
      }
   }

   public static byte[] bwccyheiyvscbilsqcr() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("v", 1);
      var0.addProperty("client_id", "1527110436846178374");
      return bkctflqpmnptkckehdv(0, bsnsgoscledcgljnroo(var0));
   }

   public static byte[] benumylyzzmtucdkghr(long var0, long var2, boolean var4) {
      return bkctflqpmnptkckehdv(var0, var2, var4, UUID.randomUUID().toString());
   }

   public static byte[] bkctflqpmnptkckehdv(long var0, long var2, boolean var4, String var5) {
      JsonObject var6 = new JsonObject();
      JsonObject var7 = new JsonObject();
      var6.addProperty("cmd", "SET_ACTIVITY");
      var6.addProperty("nonce", var5);
      var7.addProperty("pid", var0);
      if (var4) {
         var7.add("activity", JsonNull.INSTANCE);
      } else {
         JsonObject var8 = new JsonObject();
         JsonObject var9 = new JsonObject();
         JsonObject var10 = new JsonObject();
         var8.addProperty("name", "Bullet Client");
         var8.addProperty("type", 0);
         var8.addProperty("details", "Build: 1.21.11");
         var8.addProperty("state", "Playing Minecraft");
         var9.addProperty("start", var2);
         var8.add("timestamps", var9);
         var10.addProperty("large_image", "https://bullet-presence-assets.aroxst.workers.dev/bullet-shine-tgreal-v5.webp");
         var10.addProperty("large_text", "Bullet Client · Minecraft 1.21.11");
         var8.add("assets", var10);
         JsonArray var11 = new JsonArray();
         JsonObject var12 = new JsonObject();
         var12.addProperty("label", "Website");
         var12.addProperty("url", "https://bulletclient.fun");
         var11.add(var12);
         JsonObject var13 = new JsonObject();
         var13.addProperty("label", "Discord");
         var13.addProperty("url", "https://discord.gg/bulletclient");
         var11.add(var13);
         var8.add("buttons", var11);
         var7.add("activity", var8);
      }

      var6.add("args", var7);
      return bkctflqpmnptkckehdv(1, bsnsgoscledcgljnroo(var6));
   }

   public static byte[] bsnsgoscledcgljnroo(JsonObject var0) {
      return var0.toString().getBytes(StandardCharsets.UTF_8);
   }

   private bkctflqpmnptkckehdv() {
   }

   public record bkctflqpmnptkckehdv(int opcode, byte[] payload) {
   }
}
