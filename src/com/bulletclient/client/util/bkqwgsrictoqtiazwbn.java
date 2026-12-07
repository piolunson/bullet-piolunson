package com.bulletclient.client.util;

public final class bkqwgsrictoqtiazwbn {
   private static final bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv[] bskjdzftomzpizjmefu = bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv.values();

   private bkqwgsrictoqtiazwbn() {
   }

   public static boolean bkctflqpmnptkckehdv(bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr var0, boolean var1) {
      return bkctflqpmnptkckehdv(var0, var1, false);
   }

   public static boolean bkctflqpmnptkckehdv(bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr var0, boolean var1, boolean var2) {
      if (var0 == null) {
         return false;
      } else {
         for (bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv var6 : bskjdzftomzpizjmefu) {
            if ((!var2 || var6 != bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv.EQUIPMENT) && var0.blocked(var6, var1)) {
               return false;
            }
         }

         return true;
      }
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr {
      boolean blocked(bkqwgsrictoqtiazwbn.bkctflqpmnptkckehdv var1, boolean var2);
   }

   public static enum bkctflqpmnptkckehdv {
      BASIC,
      BUFFERED_PACKETS,
      EQUIPMENT,
      CANCELLED_SELECTION,
      FREECAM,
      PEARL_CATCH,
      PEARL_INTERCEPT,
      MLG,
      THROW_POT,
      TOTEM;
   }
}
