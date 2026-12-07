package com.bulletclient.client.util.presence;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class bfxqezogxjgsojjjzvw {
   private final String bzintsuggwoiuotdhap;
   private bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bfrdyblhygygvzculnn = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_READY;
   private long bzdootienzanymryyoj;

   public bfxqezogxjgsojjjzvw(String var1, long var2) {
      this.bzintsuggwoiuotdhap = var1;
      this.bzdootienzanymryyoj = var2 + 5000000000L;
   }

   public bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bwltvzlcbkywglzfrne() {
      return this.bfrdyblhygygvzculnn;
   }

   public void bivazkwfytyexhhjgyc(long var1) {
      if (this.bfrdyblhygygvzculnn != bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.READY) {
         throw new IllegalStateException("RPC is not ready.");
      } else {
         this.bfrdyblhygygvzculnn = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_ACK;
         this.bzdootienzanymryyoj = var1 + 8000000000L;
      }
   }

   public void bhxqotgssmnhsolyerz(byte[] var1) throws IOException {
      JsonObject var2;
      try {
         var2 = JsonParser.parseString(new String(var1, StandardCharsets.UTF_8)).getAsJsonObject();
      } catch (RuntimeException var7) {
         throw new IOException("Invalid Discord response.");
      }

      String var3 = string(var2, "evt");
      String var4 = string(var2, "nonce");
      if (!"ERROR".equals(var3) || !var4.isEmpty() && !this.bzintsuggwoiuotdhap.equals(var4)) {
         if (this.bfrdyblhygygvzculnn == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_READY && "READY".equals(var3)) {
            this.bfrdyblhygygvzculnn = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.READY;
         } else if (this.bfrdyblhygygvzculnn == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_ACK
            && this.bzintsuggwoiuotdhap.equals(var4)
            && "SET_ACTIVITY".equals(string(var2, "cmd"))) {
            this.bfrdyblhygygvzculnn = bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.ACTIVE;
         }
      } else {
         String var5 = "unknown";
         if (var2.has("data") && var2.get("data").isJsonObject()) {
            String var6 = string(var2.getAsJsonObject("data"), "code");
            if (var6.matches("[0-9]{1,8}")) {
               var5 = var6;
            }
         }

         throw new IOException("Discord rejected activity (" + var5 + ").");
      }
   }

   public void bympmmfejkiupmgcybq(long var1) throws IOException {
      if ((
            this.bfrdyblhygygvzculnn == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_READY
               || this.bfrdyblhygygvzculnn == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_ACK
         )
         && var1 - this.bzdootienzanymryyoj >= 0L) {
         throw new IOException(
            this.bfrdyblhygygvzculnn == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.WAITING_READY
               ? "Discord handshake timed out."
               : "Discord activity was not acknowledged."
         );
      }
   }

   private static String string(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : "";
      } catch (RuntimeException var3) {
         return "";
      }
   }

   public static enum bkctflqpmnptkckehdv {
      WAITING_READY,
      READY,
      WAITING_ACK,
      ACTIVE;
   }
}
