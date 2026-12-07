package com.bulletclient.client.module;

public final class benumylyzzmtucdkghr {
   private benumylyzzmtucdkghr() {
   }

   public static boolean benumylyzzmtucdkghr(bvvjsfohvxmiundfxqx var0) {
      return var0 != null && var0.btdhuxcmuxpnhrtwtix() == bkctflqpmnptkckehdv.DONUTSMP;
   }

   public static bkctflqpmnptkckehdv bupjcdexpmkvgzzrtxp(String var0, String var1) {
      if ("storage-esp".equals(var0) || "spawner-nametags".equals(var0) || "waypoints".equals(var0)) {
         return bkctflqpmnptkckehdv.ESP;
      } else if ("low-health-warning".equals(var0)) {
         return bkctflqpmnptkckehdv.VISUALS;
      } else if ("performance".equals(var0) || "auto-eat".equals(var0) || "auto-reconnect".equals(var0)) {
         return bkctflqpmnptkckehdv.CLIENT;
      } else if (var1 == null) {
         return bkctflqpmnptkckehdv.DONUTSMP;
      } else {
         return switch (var1) {
            case "BASE_RAID" -> bkctflqpmnptkckehdv.ESP;
            case "RENDER", "VISUALS" -> bkctflqpmnptkckehdv.VISUALS;
            case "CLIENT", "MISC" -> bkctflqpmnptkckehdv.CLIENT;
            case "COMBAT" -> bkctflqpmnptkckehdv.COMBAT;
            case "MOVEMENT" -> bkctflqpmnptkckehdv.MOVEMENT;
            default -> bkctflqpmnptkckehdv.DONUTSMP;
         };
      }
   }
}
