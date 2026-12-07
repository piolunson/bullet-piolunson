package com.bulletclient.client.util;

public final class bnytkrackcmtpdcpful {
   private bnytkrackcmtpdcpful() {
   }

   public static bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      Object var0,
      int var1,
      bnytkrackcmtpdcpful.benumylyzzmtucdkghr var2,
      bnytkrackcmtpdcpful.benumylyzzmtucdkghr var3,
      bnytkrackcmtpdcpful.bkctflqpmnptkckehdv var4
   ) {
      if (var0 == null || var1 < 0 || var4 == null || bkctflqpmnptkckehdv(var2) || bkctflqpmnptkckehdv(var3)) {
         return bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.INVALID;
      } else if (var4.manualAction) {
         return bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.MANUAL_ACTION;
      } else if (var4.nativeUse) {
         return bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.NATIVE_USE;
      } else if (var4.nativeAttack) {
         return bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.NATIVE_ATTACK;
      } else if (var4.foreignSlotOwned) {
         return bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.SLOT_OWNER;
      } else if (bkctflqpmnptkckehdv(var2, var0, var1)) {
         return bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.FIELD_PRIORITY;
      } else {
         return bkctflqpmnptkckehdv(var3, var0, var1) ? bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.GHOST_PRIORITY : bnytkrackcmtpdcpful.bfxqezogxjgsojjjzvw.ALLOW;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bnytkrackcmtpdcpful.benumylyzzmtucdkghr var0) {
      return var0 != null && (var0.identity == null || var0.priority < 0);
   }

   private static boolean bkctflqpmnptkckehdv(bnytkrackcmtpdcpful.benumylyzzmtucdkghr var0, Object var1, int var2) {
      return var0 != null && var0.identity != var1 && var0.priority >= var2;
   }

   public record benumylyzzmtucdkghr(Object identity, int priority) {
   }

   public static enum bfxqezogxjgsojjjzvw {
      ALLOW,
      INVALID,
      MANUAL_ACTION,
      NATIVE_USE,
      NATIVE_ATTACK,
      SLOT_OWNER,
      FIELD_PRIORITY,
      GHOST_PRIORITY;
   }

   public record bkctflqpmnptkckehdv(boolean manualAction, boolean nativeUse, boolean nativeAttack, boolean foreignSlotOwned) {
   }
}
