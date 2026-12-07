package com.bulletclient.client.compat.anubis.gui;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class btktsyzjpevueiiqpxe {
   public static final String byulykeufmoxkldhaiw = "soft-beacon-palette";
   public static final String bfdyfdhtikbsjqxdjlj = "marker-colors";
   public static final int bbavkrqgdspgwpuplyz = -15548417;
   public static final int byqzdheuyjzuyzckwpi = -49604;
   private static final int bbcajhubpjjjivgrnqs = -14006;
   private static final int bnsscseeihlhsaogcxy = -47814;

   private btktsyzjpevueiiqpxe() {
   }

   public static JsonObject bkctflqpmnptkckehdv(JsonObject var0) {
      if (var0 != null && (!var0.has("soft-beacon-palette") || !var0.has("marker-colors"))) {
         JsonObject var1 = var0.deepCopy();
         if (!var1.has("soft-beacon-palette")) {
            bkctflqpmnptkckehdv(var1, "color", -14006, -15548417);
            bkctflqpmnptkckehdv(var1, "death-color", -47814, -49604);
            var1.addProperty("soft-beacon-palette", true);
         }

         if (!var1.has("marker-colors")) {
            boolean var2 = bkctflqpmnptkckehdv(var1, "color", -15548417) || bkctflqpmnptkckehdv(var1, "death-color", -49604);
            var1.addProperty("marker-colors", var2 ? "Custom" : "Theme");
         }

         return var1;
      } else {
         return var0;
      }
   }

   private static boolean bkctflqpmnptkckehdv(JsonObject var0, String var1, int var2) {
      JsonElement var3 = var0.get(var1);
      if (var3 != null && !var3.isJsonNull()) {
         com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm var4 = new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm(
            "Waypoint Color", var2
         );
         var4.brtrqdjaojhkiehriqq(var3);
         return var4.bvvnfqgeosrpuksupcb() != var2;
      } else {
         return false;
      }
   }

   private static void bkctflqpmnptkckehdv(JsonObject var0, String var1, int var2, int var3) {
      JsonElement var4 = var0.get(var1);
      if (var4 != null && !var4.isJsonNull()) {
         com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm var5 = new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm(
            "Waypoint Color", var3
         );
         var5.brtrqdjaojhkiehriqq(var4);
         if (var5.bvvnfqgeosrpuksupcb() == var2) {
            var5.bhlnjkjecynkkuuajfo(var3);
            var0.add(var1, var5.bzolbsywmzgaajpixvz());
         }
      }
   }
}
