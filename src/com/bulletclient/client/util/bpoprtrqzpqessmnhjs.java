package com.bulletclient.client.util;

public enum bpoprtrqzpqessmnhjs {
   READY(false, ""),
   WAITING_SLOT(false, "Waiting for native AutoTool carried-slot readiness"),
   BUSY(false, "AutoTool is busy or target data is not ready"),
   MISSING_HARVEST_TOOL(true, "No hotbar tool matches AutoTool harvest requirements"),
   DURABILITY_RESERVE(true, "AutoTool hotbar tools reached the durability reserve");

   private final boolean permanent;
   private final String reason;

   private bpoprtrqzpqessmnhjs(boolean var3, String var4) {
      this.permanent = var3;
      this.reason = var4;
   }

   public boolean ready() {
      return this == READY;
   }

   public boolean bnasjhgbjcbpsuflnrj() {
      return this.permanent;
   }

   public String reason() {
      return this.reason;
   }

   public static bpoprtrqzpqessmnhjs bkctflqpmnptkckehdv(bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv[] var0, boolean[] var1, boolean var2) {
      if (var0 != null && var1 != null && var0.length == var1.length) {
         boolean var3 = false;
         boolean var4 = false;

         for (int var5 = 0; var5 < Math.min(9, var0.length); var5++) {
            bdfnjbzvbabjyfsolbg.bkctflqpmnptkckehdv var6 = var0[var5];
            if (var1[var5] && var6 != null && (!var2 || var6.correctForDrops())) {
               if (Double.isFinite(var6.speed()) && !(var6.speed() <= 0.0)) {
                  if (var6.selectable()) {
                     return BUSY;
                  }

                  var3 = true;
               } else {
                  var4 = true;
               }
            }
         }

         return var4 ? BUSY : (var3 ? DURABILITY_RESERVE : MISSING_HARVEST_TOOL);
      } else {
         return BUSY;
      }
   }
}
