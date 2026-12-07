package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.List;

public final class bygchxdgjprclvmnxil {
   private bygchxdgjprclvmnxil() {
   }

   public static bygchxdgjprclvmnxil.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var0,
      btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1,
      int var2,
      int var3,
      bygchxdgjprclvmnxil.benumylyzzmtucdkghr var4
   ) {
      if (var0 != null && var1 != null && var0.finite() && var1.finite() && var4 != null && var2 >= 0 && var3 >= 1 && var3 <= 60) {
         ArrayList var5 = new ArrayList();
         var5.add(var0);

         for (int var6 = 1; var6 <= var3; var6++) {
            var1 = btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(var1, var4.benumylyzzmtucdkghr(var0));
            btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var7 = var0.add(var1);
            double var8 = var4.bkctflqpmnptkckehdv(var0, var7, var6, var2 + var6);
            if (!Double.isFinite(var8) || var8 < -1.0 || var8 > 1.0) {
               return null;
            }

            if (var8 >= 0.0) {
               var5.add(var0.add(var7.subtract(var0).scale(var8)));
               return new bygchxdgjprclvmnxil.bkctflqpmnptkckehdv(var0, var6, var5);
            }

            var5.add(var7);
            var0 = var7;
         }

         return null;
      } else {
         return null;
      }
   }

   public interface benumylyzzmtucdkghr {
      double bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1, btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var2, int var3, int var4);

      boolean benumylyzzmtucdkghr(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz var1);
   }

   public record bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz teleportPosition, int ticks, List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> path) {
      public bkctflqpmnptkckehdv(btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz teleportPosition, int ticks, List<btpkmxecjrciiqegmmu.bvgzgwrclrwtmyyzdmz> path) {
         path = List.copyOf(path);
         this.teleportPosition = teleportPosition;
         this.ticks = ticks;
         this.path = path;
      }
   }
}
