package com.bulletclient.client.util;

import java.util.Objects;
import java.util.function.BooleanSupplier;

public final class bcqpcjqaynpybhuwhwc {
   private static final ThreadLocal<bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv> bkjwoglsdhukucsjvug = new ThreadLocal();
   private BooleanSupplier bnsorxafvxzluipsxhp;
   private bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr boffnhcwvfoalxleqld = bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.READY;
   private boolean bszgmimfshfugxrildm;

   public bcqpcjqaynpybhuwhwc(BooleanSupplier var1) {
      this.bnsorxafvxzluipsxhp = (BooleanSupplier)Objects.requireNonNull(var1);
   }

   public static bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bcqpcjqaynpybhuwhwc var0) {
      ((bcqpcjqaynpybhuwhwc)Objects.requireNonNull(var0)).bpdcuyvbwbwphkwaxdr();
      bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv var1 = new bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv(
         var0, (bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv)bkjwoglsdhukucsjvug.get()
      );
      bkjwoglsdhukucsjvug.set(var1);
      return var1;
   }

   public static bcqpcjqaynpybhuwhwc bkxqplvqmptioktyvol() {
      bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv var0 = (bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv)bkjwoglsdhukucsjvug.get();
      if (var0 == null) {
         return null;
      } else if (var0.bcfrhaceimsewmwuilb) {
         throw new IllegalStateException("Inventory click scope is closed");
      } else {
         var0.bgnuwvuqptwbhyizlzk.bdaiqftawgkksvhgufc();
         return var0.bgnuwvuqptwbhyizlzk;
      }
   }

   private synchronized void bpdcuyvbwbwphkwaxdr() {
      if (this.bszgmimfshfugxrildm) {
         throw new IllegalStateException("Inventory click guard already used");
      } else {
         this.bszgmimfshfugxrildm = true;
      }
   }

   private synchronized void bdaiqftawgkksvhgufc() {
      if (this.boffnhcwvfoalxleqld != bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.READY) {
         throw new IllegalStateException("Inventory click already captured");
      } else {
         this.boffnhcwvfoalxleqld = bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.PENDING;
      }
   }

   public boolean bxcbsmagnumpjiphydy() {
      return this.bgwhwihbukxgcmfkmlw(() -> true);
   }

   public synchronized boolean bgwhwihbukxgcmfkmlw(BooleanSupplier var1) {
      if (this.boffnhcwvfoalxleqld != bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.PENDING) {
         return false;
      } else {
         this.boffnhcwvfoalxleqld = bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CHECKING;
         boolean var2 = false;
         BooleanSupplier var3 = this.bnsorxafvxzluipsxhp;

         label83: {
            boolean var5;
            try {
               var2 = var3 != null && var3.getAsBoolean() && var1.getAsBoolean();
               break label83;
            } catch (RuntimeException var9) {
               var5 = false;
            } finally {
               if (this.boffnhcwvfoalxleqld == bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CHECKING && !var2) {
                  this.boffnhcwvfoalxleqld = bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CANCELLED;
                  this.bnsorxafvxzluipsxhp = null;
               }
            }

            return var5;
         }

         if (this.boffnhcwvfoalxleqld != bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CHECKING) {
            return false;
         } else {
            this.boffnhcwvfoalxleqld = bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CLAIMED;
            this.bnsorxafvxzluipsxhp = null;
            return true;
         }
      }
   }

   public synchronized boolean bcnsuxxpugkajjdfvrp() {
      if (this.boffnhcwvfoalxleqld != bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.PENDING
         && this.boffnhcwvfoalxleqld != bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CHECKING) {
         return false;
      } else {
         this.boffnhcwvfoalxleqld = bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CANCELLED;
         this.bnsorxafvxzluipsxhp = null;
         return true;
      }
   }

   public synchronized boolean batqmzqcbmuzfjtbnmu() {
      return this.boffnhcwvfoalxleqld == bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CANCELLED;
   }

   public synchronized boolean bkezlapyhaqdnltroyl() {
      return this.boffnhcwvfoalxleqld == bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.PENDING
         || this.boffnhcwvfoalxleqld == bcqpcjqaynpybhuwhwc.benumylyzzmtucdkghr.CHECKING;
   }

   private static enum benumylyzzmtucdkghr {
      READY,
      PENDING,
      CHECKING,
      CLAIMED,
      CANCELLED;
   }

   public static final class bkctflqpmnptkckehdv implements AutoCloseable {
      private final bcqpcjqaynpybhuwhwc bgnuwvuqptwbhyizlzk;
      private final bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv bjdloldlrlyugreqchz;
      private boolean bcfrhaceimsewmwuilb;

      private bkctflqpmnptkckehdv(bcqpcjqaynpybhuwhwc var1, bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv var2) {
         this.bgnuwvuqptwbhyizlzk = var1;
         this.bjdloldlrlyugreqchz = var2;
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;
            if (bcqpcjqaynpybhuwhwc.bkjwoglsdhukucsjvug.get() != this) {
               this.bgnuwvuqptwbhyizlzk.bcnsuxxpugkajjdfvrp();
               throw new IllegalStateException("Inventory click scopes closed out of order");
            } else {
               bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv var1 = this.bjdloldlrlyugreqchz;

               while (var1 != null && var1.bcfrhaceimsewmwuilb) {
                  var1 = var1.bjdloldlrlyugreqchz;
               }

               if (var1 == null) {
                  bcqpcjqaynpybhuwhwc.bkjwoglsdhukucsjvug.remove();
               } else {
                  bcqpcjqaynpybhuwhwc.bkjwoglsdhukucsjvug.set(var1);
               }
            }
         }
      }
   }
}
