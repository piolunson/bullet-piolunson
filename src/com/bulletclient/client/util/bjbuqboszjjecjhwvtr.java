package com.bulletclient.client.util;

import java.util.Comparator;
import java.util.List;

public final class bjbuqboszjjecjhwvtr {
   private bjbuqboszjjecjhwvtr() {
   }

   public static <T> bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<T> bkctflqpmnptkckehdv(
      List<bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<T>> var0, int var1, bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var2, boolean var3
   ) {
      if (var0 != null && var2 != null) {
         Comparator var4 = bkctflqpmnptkckehdv(var2);
         bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var5 = null;
         bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var6 = null;

         for (bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var8 : var0) {
            if (bkctflqpmnptkckehdv(var8)) {
               if (var5 == null || var4.compare(var8, var5) < 0) {
                  var5 = var8;
               }

               if (var8.id == var1) {
                  var6 = var8;
               }
            }
         }

         if (var3 && var6 != null && var5 != null && var5.id != var1) {
            double var13 = bkctflqpmnptkckehdv(var6, var2);
            double var9 = bkctflqpmnptkckehdv(var5, var2);

            double var11 = switch (var2) {
               case CROSSHAIR -> 2.0;
               case NEAREST -> 0.25;
               case HEALTH -> 1.0;
            };
            return var13 - var9 > Math.max(var11, var13 * 0.15) ? var5 : var6;
         } else {
            return var5;
         }
      } else {
         return null;
      }
   }

   public static <T> Comparator<bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<T>> bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var0) {
      return Comparator.comparingDouble(var1 -> bkctflqpmnptkckehdv(var1, var0))
         .thenComparingDouble(var0x -> var0x.aim.angle())
         .thenComparingDouble(var0x -> var0x.aim.distance())
         .thenComparingInt(bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv::id);
   }

   private static double bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<?> var0, bjbuqboszjjecjhwvtr.benumylyzzmtucdkghr var1) {
      return switch (var1) {
         case CROSSHAIR -> var0.aim.angle();
         case NEAREST -> var0.aim.distance();
         case HEALTH -> var0.health;
      };
   }

   private static boolean bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv<?> var0) {
      return var0 != null
         && var0.target != null
         && var0.aim != null
         && Double.isFinite(var0.health)
         && var0.health >= 0.0
         && Double.isFinite(var0.aim.angle())
         && Double.isFinite(var0.aim.distance())
         && var0.aim.angle() >= 0.0
         && var0.aim.distance() >= 0.0;
   }

   public static enum benumylyzzmtucdkghr {
      CROSSHAIR,
      NEAREST,
      HEALTH;
   }

   public record bkctflqpmnptkckehdv<T>(T target, int id, btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv aim, double health) {
   }
}
