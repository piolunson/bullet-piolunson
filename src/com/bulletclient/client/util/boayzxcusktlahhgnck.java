package com.bulletclient.client.util;

import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public final class boayzxcusktlahhgnck {
   private final List<boayzxcusktlahhgnck.bkctflqpmnptkckehdv> bkhmwwaczopdsulsoaf = new ArrayList();

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, BooleanSupplier var5, Consumer<Boolean> var6) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         for (boayzxcusktlahhgnck.bkctflqpmnptkckehdv var8 : this.bkhmwwaczopdsulsoaf) {
            if (var8.buslixanjpxvqspgdiu == var4) {
               return var8.bvwntwlphwulucwdoha == var1 && var8.bhploebprrrdvtgdhfi == var2 && var8.bvkfgcruxurkjaittdo == var3;
            }
         }

         this.bkhmwwaczopdsulsoaf
            .add(
               new boayzxcusktlahhgnck.bkctflqpmnptkckehdv(
                  var1, var2, var3, var4, (BooleanSupplier)Objects.requireNonNull(var5), (Consumer<Boolean>)Objects.requireNonNull(var6)
               )
            );
         return true;
      } else {
         return false;
      }
   }

   public void bvvjsfohvxmiundfxqx(Object var1, Object var2, Object var3) {
      Iterator var4 = this.bkhmwwaczopdsulsoaf.iterator();

      while (var4.hasNext()) {
         boayzxcusktlahhgnck.bkctflqpmnptkckehdv var5 = (boayzxcusktlahhgnck.bkctflqpmnptkckehdv)var4.next();
         if (var5.bvwntwlphwulucwdoha != var1 || var5.bvkfgcruxurkjaittdo != var3) {
            var4.remove();
         } else if (!var5.bjazigfnzznkhkuqpgd()) {
            var4.remove();
         } else {
            try {
               var5.bysdftloewmpgpnrckw.accept(var5.bhploebprrrdvtgdhfi == var2);
            } catch (RuntimeException var7) {
               var5.bfxqezogxjgsojjjzvw(var7);
            }

            if (!var5.bjazigfnzznkhkuqpgd()) {
               var4.remove();
            }
         }
      }
   }

   public boolean btktsyzjpevueiiqpxe(Object var1, Object var2) {
      for (boayzxcusktlahhgnck.bkctflqpmnptkckehdv var4 : this.bkhmwwaczopdsulsoaf) {
         if (var4.bvwntwlphwulucwdoha == var1 && var4.bvkfgcruxurkjaittdo == var2 && var4.bjazigfnzznkhkuqpgd()) {
            return true;
         }
      }

      return false;
   }

   public int bbjbyhekikdpcefxmtw() {
      return this.bkhmwwaczopdsulsoaf.size();
   }

   private static final class bkctflqpmnptkckehdv {
      final Object bvwntwlphwulucwdoha;
      final Object bhploebprrrdvtgdhfi;
      final Object bvkfgcruxurkjaittdo;
      final Object buslixanjpxvqspgdiu;
      final BooleanSupplier bfxfnlxxoepyhpoypoz;
      final Consumer<Boolean> bysdftloewmpgpnrckw;
      boolean bntkdeawdkrlhtdhlqg;

      bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, Object var4, BooleanSupplier var5, Consumer<Boolean> var6) {
         this.bvwntwlphwulucwdoha = var1;
         this.bhploebprrrdvtgdhfi = var2;
         this.bvkfgcruxurkjaittdo = var3;
         this.buslixanjpxvqspgdiu = var4;
         this.bfxfnlxxoepyhpoypoz = var5;
         this.bysdftloewmpgpnrckw = var6;
      }

      void bfxqezogxjgsojjjzvw(RuntimeException var1) {
         if (!this.bntkdeawdkrlhtdhlqg) {
            this.bntkdeawdkrlhtdhlqg = true;
            System.getLogger("BulletClient.AutoBuilder")
               .log(Level.WARNING, "A retired native use remains unresolved; new construction in its context is blocked", var1);
         }
      }

      boolean bjazigfnzznkhkuqpgd() {
         try {
            return this.bfxfnlxxoepyhpoypoz.getAsBoolean();
         } catch (RuntimeException var2) {
            this.bfxqezogxjgsojjjzvw(var2);
            return true;
         }
      }
   }
}
