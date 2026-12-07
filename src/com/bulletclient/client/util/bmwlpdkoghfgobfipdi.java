package com.bulletclient.client.util;

public final class bmwlpdkoghfgobfipdi {
   private bmwlpdkoghfgobfipdi() {
   }

   public static boolean bkctflqpmnptkckehdv(bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr var0, boolean var1, bmwlpdkoghfgobfipdi.bkctflqpmnptkckehdv var2) {
      if (var2 != null && var2.living() && var2.sameWorld() && var2.alive() && !var2.removed() && !var2.spectator() && !var2.invisible()) {
         bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr var3 = var0 == null ? bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr.ANY : var0;
         return var2.self()
            ? var1 && !var2.firstPerson() && bkctflqpmnptkckehdv(var3, var2)
            : !var2.cameraEntity() && !var2.excluded() && bkctflqpmnptkckehdv(var3, var2);
      } else {
         return false;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bmwlpdkoghfgobfipdi.benumylyzzmtucdkghr var0, bmwlpdkoghfgobfipdi.bkctflqpmnptkckehdv var1) {
      return switch (var0) {
         case ANY -> true;
         case PLAYERS -> var1.player();
         case HOSTILE -> var1.hostile();
         case PASSIVE -> !var1.player() && !var1.hostile();
      };
   }

   public static enum benumylyzzmtucdkghr {
      ANY,
      PLAYERS,
      HOSTILE,
      PASSIVE;
   }

   public record bkctflqpmnptkckehdv(
      boolean living,
      boolean player,
      boolean hostile,
      boolean self,
      boolean cameraEntity,
      boolean firstPerson,
      boolean sameWorld,
      boolean alive,
      boolean removed,
      boolean spectator,
      boolean invisible,
      boolean excluded
   ) {
   }
}
