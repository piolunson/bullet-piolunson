package com.bulletclient.client.compat.anubis.event;

import java.util.Arrays;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bdyoawrbljahdmcyqqi<E extends bfxqezogxjgsojjjzvw> {
   private static final Consumer[] bztadlqujknlfqntywz = new Consumer[0];
   private volatile Consumer<E>[] byfbkffefszbolnfgdo = byjelzpbojcrbjcccwc();
   private volatile Consumer<E>[] bgpglwpfuqryfwhmwcz = byjelzpbojcrbjcccwc();
   private final bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv<E> balpwbirdtcjsyomfzp = new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv<>();
   private final bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv<E> bepdoysokkaokjgcnpg = new bdyoawrbljahdmcyqqi.bkctflqpmnptkckehdv<>();

   public synchronized void benumylyzzmtucdkghr(btewvctgzwuxdhjclwb<E> var1) {
      if (var1.stage() == bjbuqboszjjecjhwvtr.PRE) {
         this.byfbkffefszbolnfgdo = this.balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(this.byfbkffefszbolnfgdo, var1);
      } else {
         this.bgpglwpfuqryfwhmwcz = this.bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv(this.bgpglwpfuqryfwhmwcz, var1);
      }
   }

   public synchronized void bfxqezogxjgsojjjzvw(btewvctgzwuxdhjclwb<E> var1) {
      btktsyzjpevueiiqpxe.bvvjsfohvxmiundfxqx(var1);
      if (var1.stage() == bjbuqboszjjecjhwvtr.PRE) {
         this.byfbkffefszbolnfgdo = this.balpwbirdtcjsyomfzp.benumylyzzmtucdkghr(this.byfbkffefszbolnfgdo, var1);
      } else {
         this.bgpglwpfuqryfwhmwcz = this.bepdoysokkaokjgcnpg.benumylyzzmtucdkghr(this.bgpglwpfuqryfwhmwcz, var1);
      }
   }

   public void benumylyzzmtucdkghr(E var1) {
      Consumer[] var2 = this.byfbkffefszbolnfgdo;

      for (int var3 = 0; var3 < var2.length; var3++) {
         try {
            var2[var3].accept(var1);
         } catch (Exception var5) {
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(this.bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr.PRE, var2[var3]), var1, var5);
         }
      }
   }

   public void bkctflqpmnptkckehdv(E var1) {
      Consumer[] var2 = this.bgpglwpfuqryfwhmwcz;

      for (int var3 = 0; var3 < var2.length; var3++) {
         try {
            var2[var3].accept(var1);
         } catch (Exception var5) {
            btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(this.bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr.POST, var2[var3]), var1, var5);
         }
      }
   }

   Consumer<E>[] bzmjafghqhyoewxwcdt() {
      return this.byfbkffefszbolnfgdo;
   }

   Consumer<E>[] bszckwcugsbsuzhekpq() {
      return this.bgpglwpfuqryfwhmwcz;
   }

   synchronized btewvctgzwuxdhjclwb<E> bkctflqpmnptkckehdv(bjbuqboszjjecjhwvtr var1, Consumer<E> var2) {
      btewvctgzwuxdhjclwb var3 = var1 == bjbuqboszjjecjhwvtr.PRE
         ? this.balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(this.byfbkffefszbolnfgdo, var2)
         : this.bepdoysokkaokjgcnpg.bkctflqpmnptkckehdv(this.bgpglwpfuqryfwhmwcz, var2);
      return var3 != null ? var3 : new btewvctgzwuxdhjclwb<>(null, var1, bqvfnbleutdmpguxhqn.NORMAL, null, var2);
   }

   private static <E extends bfxqezogxjgsojjjzvw> Consumer<E>[] byjelzpbojcrbjcccwc() {
      return bztadlqujknlfqntywz;
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv<E extends bfxqezogxjgsojjjzvw> {
      private btewvctgzwuxdhjclwb<E>[] bcychykbhkvhpabaqdh = new btewvctgzwuxdhjclwb[4];

      Consumer<E>[] bkctflqpmnptkckehdv(Consumer<E>[] var1, btewvctgzwuxdhjclwb<E> var2) {
         int var3 = var1.length;
         int var4 = var2.priority().value;
         int var5 = 0;
         int var6 = var3;

         while (var5 < var6) {
            int var7 = var5 + var6 >>> 1;
            if (this.bcychykbhkvhpabaqdh[var7].priority().value >= var4) {
               var5 = var7 + 1;
            } else {
               var6 = var7;
            }
         }

         if (var3 == this.bcychykbhkvhpabaqdh.length) {
            this.bcychykbhkvhpabaqdh = (btewvctgzwuxdhjclwb<E>[])Arrays.copyOf(this.bcychykbhkvhpabaqdh, var3 * 2);
         }

         System.arraycopy(this.bcychykbhkvhpabaqdh, var5, this.bcychykbhkvhpabaqdh, var5 + 1, var3 - var5);
         this.bcychykbhkvhpabaqdh[var5] = var2;
         Consumer[] var8 = new Consumer[var3 + 1];
         System.arraycopy(var1, 0, var8, 0, var5);
         var8[var5] = var2.callback();
         System.arraycopy(var1, var5, var8, var5 + 1, var3 - var5);
         return var8;
      }

      Consumer<E>[] benumylyzzmtucdkghr(Consumer<E>[] var1, btewvctgzwuxdhjclwb<E> var2) {
         int var3 = var1.length;
         int var4 = this.bfxqezogxjgsojjjzvw(var1, var2);
         if (var4 < 0) {
            return var1;
         } else {
            System.arraycopy(this.bcychykbhkvhpabaqdh, var4 + 1, this.bcychykbhkvhpabaqdh, var4, var3 - var4 - 1);
            this.bcychykbhkvhpabaqdh[var3 - 1] = null;
            if (var3 == 1) {
               return bdyoawrbljahdmcyqqi.byjelzpbojcrbjcccwc();
            } else {
               Consumer[] var5 = new Consumer[var3 - 1];
               System.arraycopy(var1, 0, var5, 0, var4);
               System.arraycopy(var1, var4 + 1, var5, var4, var3 - var4 - 1);
               return var5;
            }
         }
      }

      private int bfxqezogxjgsojjjzvw(Consumer<E>[] var1, btewvctgzwuxdhjclwb<E> var2) {
         Consumer var3 = var2.callback();

         for (int var4 = 0; var4 < var1.length; var4++) {
            if (var1[var4] == var3 && this.bcychykbhkvhpabaqdh[var4] == var2) {
               return var4;
            }
         }

         return -1;
      }

      btewvctgzwuxdhjclwb<E> bkctflqpmnptkckehdv(Consumer<E>[] var1, Consumer<E> var2) {
         for (int var3 = 0; var3 < var1.length; var3++) {
            if (var1[var3] == var2) {
               return this.bcychykbhkvhpabaqdh[var3];
            }
         }

         return null;
      }
   }
}
