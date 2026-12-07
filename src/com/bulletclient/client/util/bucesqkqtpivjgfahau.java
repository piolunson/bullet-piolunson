package com.bulletclient.client.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public final class bucesqkqtpivjgfahau<R> {
   private final Predicate<R> bfqccvwwsvcucoksbdw;
   private final Supplier<R> bzummnijxvwddufomol;
   private bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> boocybsjgypjonxntrj;
   private bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> bkoqdfmzqmtmrvjkdds;

   public bucesqkqtpivjgfahau(Predicate<R> var1, Supplier<R> var2) {
      this.bfqccvwwsvcucoksbdw = (Predicate<R>)Objects.requireNonNull(var1);
      this.bzummnijxvwddufomol = (Supplier<R>)Objects.requireNonNull(var2);
   }

   public boolean active() {
      return this.boocybsjgypjonxntrj != null;
   }

   public boolean baypesftwifvnntguqi() {
      return this.bkoqdfmzqmtmrvjkdds != null;
   }

   public String bmrgsgeivkjvbsxydty() {
      return this.boocybsjgypjonxntrj == null ? "" : this.boocybsjgypjonxntrj.bpvjagdpcqwvxtchgdm;
   }

   public String bwcyxsaxujttkmlwzrh() {
      bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var1 = this.bmnkkttjkjpzhtjvsoq();
      return var1 == null ? "" : var1.bpvjagdpcqwvxtchgdm;
   }

   public boolean bxchgglfuquhpchhwhf(String var1) {
      for (bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var2 = this.boocybsjgypjonxntrj; var2 != null; var2 = var2.bzilqjelizgmqzfmuko) {
         if (var2.bpvjagdpcqwvxtchgdm.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public void bkctflqpmnptkckehdv(String var1, Supplier<R> var2, Consumer<R> var3) {
      if (!this.active() && !this.baypesftwifvnntguqi()) {
         this.boocybsjgypjonxntrj = this.bkctflqpmnptkckehdv(var1, null, var2, var3, false);
      } else {
         throw new IllegalStateException("A construction operation already owns execution");
      }
   }

   public R bkctflqpmnptkckehdv(String var1, Supplier<R> var2) {
      bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var3 = this.bkoqdfmzqmtmrvjkdds;
      if (var3 == null) {
         throw new IllegalStateException("A child operation requires its executing parent");
      } else if (var3.bfiyemdvspfnbtwlhab.containsKey(var1)) {
         return (R)var3.bfiyemdvspfnbtwlhab.remove(var1);
      } else {
         if (var3.bzilqjelizgmqzfmuko == null) {
            var3.bzilqjelizgmqzfmuko = this.bkctflqpmnptkckehdv(var1, var3, var2, null, false);
         } else if (!var3.bzilqjelizgmqzfmuko.bpvjagdpcqwvxtchgdm.equals(var1)) {
            throw new IllegalStateException("Another child still owns this continuation");
         }

         return (R)this.bzummnijxvwddufomol.get();
      }
   }

   public void benumylyzzmtucdkghr(String var1, Supplier<R> var2, Consumer<R> var3) {
      if (this.baypesftwifvnntguqi()) {
         throw new IllegalStateException("Dependencies are dispatched between construction ticks");
      } else if (!this.bxchgglfuquhpchhwhf(var1)) {
         bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var4 = this.bmnkkttjkjpzhtjvsoq();
         if (var4 == null) {
            this.bkctflqpmnptkckehdv(var1, var2, var3);
         } else {
            var4.bzilqjelizgmqzfmuko = this.bkctflqpmnptkckehdv(var1, var4, var2, var3, true);
         }
      }
   }

   public R bttayomqqdisfawluxa(long var1) {
      if (this.baypesftwifvnntguqi()) {
         throw new IllegalStateException("Construction execution cannot reenter itself");
      } else {
         bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var3 = this.bmnkkttjkjpzhtjvsoq();
         if (var3 == null) {
            return (R)this.bzummnijxvwddufomol.get();
         } else {
            if (var3.bcspzdcszupeltxovrm < 0L) {
               var3.bcspzdcszupeltxovrm = var1;
            }

            this.bkoqdfmzqmtmrvjkdds = var3;

            Object var4;
            try {
               var4 = Objects.requireNonNull(var3.bonnnnluozpfhafttkd.get());
            } finally {
               this.bkoqdfmzqmtmrvjkdds = null;
            }

            if (var3.bzilqjelizgmqzfmuko == null && this.bfqccvwwsvcucoksbdw.test(var4)) {
               if (var3.byolmbgbcbirrukmlml == null) {
                  this.boocybsjgypjonxntrj = null;
               } else {
                  var3.byolmbgbcbirrukmlml.bzilqjelizgmqzfmuko = null;
                  if (!var3.bdojjycjjvhoqvdzosm) {
                     var3.byolmbgbcbirrukmlml.bfiyemdvspfnbtwlhab.put(var3.bpvjagdpcqwvxtchgdm, var4);
                  }
               }

               if (var3.bjfonfxxtyxyzctcnki != null) {
                  var3.bjfonfxxtyxyzctcnki.accept(var4);
               }

               return (R)var4;
            } else {
               return (R)(var3.bzilqjelizgmqzfmuko == null ? var4 : this.bzummnijxvwddufomol.get());
            }
         }
      }
   }

   public long bgzaducvwdwuxiksyav(long var1) {
      bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var3 = this.bmnkkttjkjpzhtjvsoq();
      return var3 != null && var3.bcspzdcszupeltxovrm >= 0L ? Math.max(0L, var1 - var3.bcspzdcszupeltxovrm) : 0L;
   }

   public void bzjtgsqmhfsoakmwffy(long var1) {
      bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var3 = this.bmnkkttjkjpzhtjvsoq();
      if (var3 != null) {
         var3.bcspzdcszupeltxovrm = var1;
      }
   }

   public void bxdxhihvtwqgjhczqsu(long var1) {
      if (this.baypesftwifvnntguqi()) {
         throw new IllegalStateException("Suspension time is applied between construction ticks");
      } else {
         for (bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var3 = this.boocybsjgypjonxntrj; var3 != null; var3 = var3.bzilqjelizgmqzfmuko) {
            if (var3.bcspzdcszupeltxovrm >= 0L) {
               var3.bcspzdcszupeltxovrm = var3.bcspzdcszupeltxovrm + Math.max(0L, var1);
            }
         }
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      if (this.baypesftwifvnntguqi()) {
         throw new IllegalStateException("An executing continuation cannot be discarded");
      } else {
         this.boocybsjgypjonxntrj = null;
      }
   }

   private bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> bmnkkttjkjpzhtjvsoq() {
      bucesqkqtpivjgfahau.bkctflqpmnptkckehdv var1 = this.boocybsjgypjonxntrj;

      while (var1 != null && var1.bzilqjelizgmqzfmuko != null) {
         var1 = var1.bzilqjelizgmqzfmuko;
      }

      return var1;
   }

   private bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> bkctflqpmnptkckehdv(
      String var1, bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> var2, Supplier<R> var3, Consumer<R> var4, boolean var5
   ) {
      return new bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<>((String)Objects.requireNonNull(var1), var2, (Supplier<R>)Objects.requireNonNull(var3), var4, var5);
   }

   private static final class bkctflqpmnptkckehdv<R> {
      final String bpvjagdpcqwvxtchgdm;
      final bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> byolmbgbcbirrukmlml;
      final Supplier<R> bonnnnluozpfhafttkd;
      final Consumer<R> bjfonfxxtyxyzctcnki;
      final boolean bdojjycjjvhoqvdzosm;
      final Map<String, R> bfiyemdvspfnbtwlhab = new HashMap();
      bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> bzilqjelizgmqzfmuko;
      long bcspzdcszupeltxovrm = -1L;

      bkctflqpmnptkckehdv(String var1, bucesqkqtpivjgfahau.bkctflqpmnptkckehdv<R> var2, Supplier<R> var3, Consumer<R> var4, boolean var5) {
         this.bpvjagdpcqwvxtchgdm = var1;
         this.byolmbgbcbirrukmlml = var2;
         this.bonnnnluozpfhafttkd = var3;
         this.bjfonfxxtyxyzctcnki = var4;
         this.bdojjycjjvhoqvdzosm = var5;
      }
   }
}
