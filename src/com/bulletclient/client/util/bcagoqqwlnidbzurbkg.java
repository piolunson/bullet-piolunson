package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class bcagoqqwlnidbzurbkg {
   private bcagoqqwlnidbzurbkg() {
   }

   public static bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0,
      bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var1,
      List<Integer> var2,
      List<Integer> var3,
      Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> var4,
      int var5
   ) {
      bkctflqpmnptkckehdv(var0, var2, var3, var4);
      if (!var1.empty()) {
         if (!var1.plain()) {
            return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.status(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.FOREIGN_ITEM, var1.item(), var1.count());
         } else {
            for (int var18 : var2) {
               bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx var21 = (bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx)var4.getOrDefault(
                  var18, new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx("", 0)
               );
               bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var23 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var18);
               if (var21.item().equals(var1.item()) && (var23.empty() || var23.same(var1))) {
                  int var25 = var21.count() - var23.count();
                  if (var25 > 0) {
                     int var28 = Math.min(var1.max(), var23.max()) - var23.count();
                     if (var28 > 0) {
                        return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.click(var18, var1.count() > var25 && var28 > var25 ? 1 : 0);
                     }
                  }
               }
            }

            if (var3.contains(var5) && bkctflqpmnptkckehdv((bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var5), var1)) {
               return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.click(var5, 0);
            } else {
               for (int var19 : var3) {
                  if (bkctflqpmnptkckehdv((bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var19), var1)) {
                     return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.click(var19, 0);
                  }
               }

               return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.status(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.NEED_SPACE, var1.item(), var1.count());
            }
         }
      } else {
         for (int var7 : var2) {
            bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var8 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var7);
            bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx var9 = (bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx)var4.getOrDefault(
               var7, new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx("", 0)
            );
            if (!var8.empty()) {
               if (!var8.plain()) {
                  return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.status(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.FOREIGN_ITEM, var8.item(), var8.count());
               }

               if (!var8.item().equals(var9.item()) || var8.count() > var9.count()) {
                  int var10 = 0;

                  for (int var12 : var3) {
                     bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var13 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var12);
                     if (var13.empty()) {
                        var10 += var8.max();
                     } else if (var13.same(var8)) {
                        var10 += var13.max() - var13.count();
                     }
                  }

                  int var26 = var8.item().equals(var9.item()) ? var8.count() - var9.count() : var8.count();
                  return var10 < var26
                     ? bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.status(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.NEED_SPACE, var8.item(), var26)
                     : bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.click(var7, 0);
               }
            }
         }

         for (int var17 : var2) {
            bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var20 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var17);
            bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx var22 = (bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx)var4.getOrDefault(
               var17, new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx("", 0)
            );
            if (var22.count() > var20.count()) {
               for (int var27 : var3) {
                  bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var29 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var27);
                  if (!var29.empty() && var29.plain() && var29.item().equals(var22.item())) {
                     return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.click(var27, 0);
                  }
               }

               return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.status(
                  bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.NEED_ITEM, var22.item(), var22.count() - var20.count()
               );
            }
         }

         return bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv.status(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.DONE_LOCAL, "", 0);
      }
   }

   public static boolean bkctflqpmnptkckehdv(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0, List<Integer> var1, Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> var2
   ) {
      for (int var4 : var1) {
         bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var5 = (bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get(var4);
         bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx var6 = (bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx)var2.getOrDefault(
            var4, new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx("", 0)
         );
         if (var5.count() != var6.count() || var6.count() > 0 && (!var5.plain() || !var5.item().equals(var6.item()))) {
            return false;
         }
      }

      return true;
   }

   private static boolean bkctflqpmnptkckehdv(bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var0, bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var1) {
      return var0.empty() || var0.same(var1) && var0.count() < var0.max();
   }

   private static void bkctflqpmnptkckehdv(
      List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> var0, List<Integer> var1, List<Integer> var2, Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> var3
   ) {
      if (!var0.isEmpty() && var0.size() <= 256 && !var1.isEmpty() && !var2.isEmpty()) {
         HashSet var4 = new HashSet();

         for (int var6 : var1) {
            if (var6 < 0 || var6 >= var0.size() || !var4.add(var6)) {
               throw new IllegalArgumentException("Invalid target slot");
            }
         }

         for (int var9 : var2) {
            if (var9 < 0 || var9 >= var0.size() || !var4.add(var9)) {
               throw new IllegalArgumentException("Invalid source slot");
            }
         }

         for (Entry var10 : var3.entrySet()) {
            if (!var1.contains(var10.getKey())
               || ((bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx)var10.getValue()).count()
                  > ((bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw)var0.get((Integer)var10.getKey())).max()) {
               throw new IllegalArgumentException("Goal does not fit the native slot");
            }
         }
      } else {
         throw new IllegalArgumentException("Invalid menu layout");
      }
   }

   public static enum benumylyzzmtucdkghr {
      CLICK,
      DONE_LOCAL,
      NEED_ITEM,
      NEED_SPACE,
      FOREIGN_ITEM;
   }

   public record bfxqezogxjgsojjjzvw(String item, int count, int max, boolean plain) {
      public static final bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw EMPTY = new bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw("", 0, 64, true);

      public bfxqezogxjgsojjjzvw(String item, int count, int max, boolean plain) {
         if (item != null && count >= 0 && max >= 1 && max <= 99 && count <= max) {
            this.item = item;
            this.count = count;
            this.max = max;
            this.plain = plain;
         } else {
            throw new IllegalArgumentException("Invalid native stack");
         }
      }

      public boolean empty() {
         return this.count == 0;
      }

      boolean same(bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw var1) {
         return !this.empty() && !var1.empty() && this.plain && var1.plain && this.item.equals(var1.item);
      }
   }

   public record bkctflqpmnptkckehdv(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr kind, int slot, int button, String item, int missing) {
      static bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv click(int var0, int var1) {
         return new bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr.CLICK, var0, var1, "", 0);
      }

      static bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv status(bcagoqqwlnidbzurbkg.benumylyzzmtucdkghr var0, String var1, int var2) {
         return new bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv(var0, -1, -1, var1, var2);
      }
   }

   public record bvvjsfohvxmiundfxqx(String item, int count) {
      public bvvjsfohvxmiundfxqx(String item, int count) {
         if (item != null && count >= 0 && count <= 99) {
            this.item = item;
            this.count = count;
         } else {
            throw new IllegalArgumentException("Invalid slot goal");
         }
      }
   }
}
