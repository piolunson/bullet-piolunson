package com.bulletclient.client.util;

import net.minecraft.class_310;
import net.minecraft.class_634;

public final class beysvrqjyqeyqylkdbq {
   private static final beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr brxwjcvekkbdvajqymr = new beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr(Float.NaN, Float.NaN);
   private static final ThreadLocal<beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv> buqedvuaguxtgbdwnod = new ThreadLocal();

   private beysvrqjyqeyqylkdbq() {
   }

   public static beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr bmawvqpwdozbvrnreai() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_18854() && var0.field_1724 != null && var0.field_1687 != null) {
         Object var1 = bzymntlblsnqldtneim(var0);

         for (beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv var2 = (beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv)buqedvuaguxtgbdwnod.get();
            var2 != null;
            var2 = var2.bsfoapzdpijkhuuhvig
         ) {
            if (!var2.bcfrhaceimsewmwuilb && var2.blymgpkbbvctxfobtml == var0.field_1724) {
               if (var2.bzzgocsdnnsdoozbqzd == var0.field_1687 && var2.blgajyxlaxvnshrdxae == var1) {
                  return var2.bgydcwpczwmmstzmwzk;
               }

               return brxwjcvekkbdvajqymr;
            }
         }

         if (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy()) {
            return new beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr(bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji(), bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq());
         } else {
            com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo var4 = com.bulletclient.client.module.modules.combat.bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
            float var3 = var4 != null && var4.blnkycjhotsdbmeggss() && var4.bprmzetjgznnaqdnnik() ? var4.bqzaslafasgweaaxirw() : var0.field_1724.method_36455();
            return new beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr(var0.field_1724.method_36454(), var3);
         }
      } else {
         return brxwjcvekkbdvajqymr;
      }
   }

   public static float yaw() {
      return bmawvqpwdozbvrnreai().yaw();
   }

   public static float pitch() {
      return bmawvqpwdozbvrnreai().pitch();
   }

   public static beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var0) {
      class_310 var1 = class_310.method_1551();
      if (!var1.method_18854()) {
         throw new IllegalStateException("Camera loans require the client thread");
      } else {
         beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv var2 = new beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv(var0 == null ? brxwjcvekkbdvajqymr : var0, var1);
         buqedvuaguxtgbdwnod.set(var2);
         return var2;
      }
   }

   private static Object bzymntlblsnqldtneim(class_310 var0) {
      class_634 var1 = var0.method_1562();
      return var1 == null ? null : var1.method_48296();
   }

   public record benumylyzzmtucdkghr(float yaw, float pitch) {
   }

   public static final class bkctflqpmnptkckehdv implements AutoCloseable {
      private final beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr bgydcwpczwmmstzmwzk;
      private final Object blymgpkbbvctxfobtml;
      private final Object bzzgocsdnnsdoozbqzd;
      private final Object blgajyxlaxvnshrdxae;
      private final Thread bjcahbrczvlmsplnmpg = Thread.currentThread();
      private final beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv bsfoapzdpijkhuuhvig;
      private boolean bcfrhaceimsewmwuilb;

      private bkctflqpmnptkckehdv(beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var1, class_310 var2) {
         this.bgydcwpczwmmstzmwzk = var1;
         this.blymgpkbbvctxfobtml = var2.field_1724;
         this.bzzgocsdnnsdoozbqzd = var2.field_1687;
         this.blgajyxlaxvnshrdxae = beysvrqjyqeyqylkdbq.bzymntlblsnqldtneim(var2);
         this.bsfoapzdpijkhuuhvig = (beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv)beysvrqjyqeyqylkdbq.buqedvuaguxtgbdwnod.get();
      }

      public void close() {
         if (Thread.currentThread() != this.bjcahbrczvlmsplnmpg) {
            throw new IllegalStateException("Camera loans close on their owner thread");
         } else if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;
            if (beysvrqjyqeyqylkdbq.buqedvuaguxtgbdwnod.get() == this) {
               beysvrqjyqeyqylkdbq.bkctflqpmnptkckehdv var1 = this.bsfoapzdpijkhuuhvig;

               while (var1 != null && var1.bcfrhaceimsewmwuilb) {
                  var1 = var1.bsfoapzdpijkhuuhvig;
               }

               if (var1 == null) {
                  beysvrqjyqeyqylkdbq.buqedvuaguxtgbdwnod.remove();
               } else {
                  beysvrqjyqeyqylkdbq.buqedvuaguxtgbdwnod.set(var1);
               }
            }
         }
      }
   }
}
