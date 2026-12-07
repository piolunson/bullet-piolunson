package com.bulletclient.client.util;

public final class byqbuwazhmkfvahakzg {
   private byqbuwazhmkfvahakzg() {
   }

   public static boolean bkctflqpmnptkckehdv(byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var0, Object var1, long var2, long var4, long var6) {
      return var0 != null
         && var0.connection() != null
         && var1 == var0.connection()
         && var0.epoch() >= 0L
         && var2 == var0.epoch()
         && var0.generatedSequence() >= 0L
         && var0.admittedAttackSerial() >= 0L
         && var4 > var0.generatedSequence()
         && var6 > var0.admittedAttackSerial();
   }

   public record bkctflqpmnptkckehdv(Object connection, long epoch, long generatedSequence, long admittedAttackSerial) {
   }
}
