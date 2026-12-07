package com.bulletclient.client.util.spear;

import java.util.Objects;

public final class benumylyzzmtucdkghr<T, S> {
   private final com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm<T, S> bdglnwpqmrkslzntaua;
   private Object bmocddssnvwvwwshylm;
   private T bdsciqtqgzqcygrvnsw;

   public static boolean bvvjsfohvxmiundfxqx(boolean var0, double var1, double var3, double var5, double var7) {
      return var0 && var1 >= var3 && (var5 >= var7 || var1 <= var5);
   }

   public benumylyzzmtucdkghr(com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm<T, S> var1) {
      this.bdglnwpqmrkslzntaua = (com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm<T, S>)Objects.requireNonNull(var1, "port");
   }

   public boolean bkctflqpmnptkckehdv(Object var1, com.bulletclient.client.util.spear.benumylyzzmtucdkghr.benumylyzzmtucdkghr<T> var2) {
      Objects.requireNonNull(var2, "damage");
      if (var1 != null && var2.target() != null && var2.sourceIsLocalPlayer() && var2.sourceActiveItemIsSpear() && var2.eligibleTarget()) {
         if (this.bmocddssnvwvwwshylm != null && this.bmocddssnvwvwwshylm != var1) {
            this.bobwzwehhhdsnmvhjhg();
         }

         this.bmocddssnvwvwwshylm = var1;
         this.bdsciqtqgzqcygrvnsw = (T)var2.target();
         return true;
      } else {
         return false;
      }
   }

   public com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var1
   ) {
      Objects.requireNonNull(var1, "frame");

      try {
         return this.benumylyzzmtucdkghr(var1);
      } catch (Error | RuntimeException var5) {
         try {
            this.bobwzwehhhdsnmvhjhg();
         } catch (Error | RuntimeException var4) {
            if (var4 != var5) {
               var5.addSuppressed(var4);
            }
         }

         throw var5;
      }
   }

   private com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx benumylyzzmtucdkghr(
      com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw var1
   ) {
      if (this.bdsciqtqgzqcygrvnsw == null) {
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.IDLE;
      } else if (var1.panicked() || !var1.worldReady() || var1.session() == null || var1.session() != this.bmocddssnvwvwwshylm) {
         this.bobwzwehhhdsnmvhjhg();
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.RESET;
      } else if (var1.onGround() || !this.bdglnwpqmrkslzntaua.bhtywxfzlydulkjqmlp()) {
         this.bobwzwehhhdsnmvhjhg();
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.RESET;
      } else if (var1.fallFlying() && !var1.changeArmor()) {
         this.bdglnwpqmrkslzntaua.bmetikeakxfjrusykrz();
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.WAITING;
      } else if (!this.bdglnwpqmrkslzntaua.btfgxfkpmamkbrubfkv()) {
         this.bobwzwehhhdsnmvhjhg();
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.RESET;
      } else {
         com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw var2 = this.bdglnwpqmrkslzntaua.bmnqkbojfozpbroukbu();
         if (var1.fallFlying()) {
            if (var2 == null) {
               return var1.timing() == com.bulletclient.client.util.spear.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq.AFTER_SPEAR_HIT
                  ? this.boyvubntmubxyokhkwz()
                  : com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.WAITING;
            } else {
               return !this.bdglnwpqmrkslzntaua.bdmvtagzavpyabgrtov((T)var2.entity(), this.bdsciqtqgzqcygrvnsw)
                  ? com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.WAITING
                  : this.boyvubntmubxyokhkwz();
            }
         } else if (var2 != null && this.bdglnwpqmrkslzntaua.bdmvtagzavpyabgrtov((T)var2.entity(), this.bdsciqtqgzqcygrvnsw)) {
            Object var3 = this.bdglnwpqmrkslzntaua.bqyhgplooxrsbdyogka();
            if (var3 != null && this.bdglnwpqmrkslzntaua.bssjifcbliuubueddkh((S)var3, true)) {
               this.bdglnwpqmrkslzntaua.bvgzgwrclrwtmyyzdmz(this.bdsciqtqgzqcygrvnsw, true);
               if (this.bdglnwpqmrkslzntaua.bxudfgrtjwwcjrxruyq()) {
                  this.bobwzwehhhdsnmvhjhg();
               }

               return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.ATTACK_ATTEMPTED;
            } else {
               return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.WAITING;
            }
         } else {
            return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.WAITING;
         }
      }
   }

   private com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx boyvubntmubxyokhkwz() {
      com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1 = this.bdglnwpqmrkslzntaua.bteppoavkubhuebqgxl();
      if (var1 != com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.CANCELLED
         && var1 != com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.SUCCESS) {
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.ARMOR_REQUESTED;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx.RESET;
      }
   }

   public boolean bxzxrmecelfyyxlrepw() {
      return this.bdsciqtqgzqcygrvnsw != null;
   }

   public T target() {
      return this.bdsciqtqgzqcygrvnsw;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bdsciqtqgzqcygrvnsw = null;
      this.bmocddssnvwvwwshylm = null;
      this.bdglnwpqmrkslzntaua.bdwtlzqmwxjphwegupy();
   }

   public record benumylyzzmtucdkghr<T>(T target, boolean sourceIsLocalPlayer, boolean sourceActiveItemIsSpear, boolean eligibleTarget) {
   }

   public record bfxqezogxjgsojjjzvw(
      Object session,
      boolean worldReady,
      boolean panicked,
      boolean onGround,
      boolean fallFlying,
      boolean changeArmor,
      com.bulletclient.client.util.spear.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq timing
   ) {
      public bfxqezogxjgsojjjzvw(
         Object session,
         boolean worldReady,
         boolean panicked,
         boolean onGround,
         boolean fallFlying,
         boolean changeArmor,
         com.bulletclient.client.util.spear.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq timing
      ) {
         Objects.requireNonNull(timing, "timing");
         this.session = session;
         this.worldReady = worldReady;
         this.panicked = panicked;
         this.onGround = onGround;
         this.fallFlying = fallFlying;
         this.changeArmor = changeArmor;
         this.timing = timing;
      }
   }

   public record bgwhwihbukxgcmfkmlw<T>(T entity) {
   }

   public static enum bkctflqpmnptkckehdv {
      RUNNING,
      FAILED,
      QUEUED,
      CANCELLED,
      SUCCESS;
   }

   public static enum brtrqdjaojhkiehriqq {
      AFTER_SPEAR_HIT,
      BEFORE_MACE_HIT;
   }

   public interface bsxubcxqdnuuobulofm<T, S> {
      boolean bhtywxfzlydulkjqmlp();

      boolean btfgxfkpmamkbrubfkv();

      void bmetikeakxfjrusykrz();

      com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw<T> bmnqkbojfozpbroukbu();

      boolean bdmvtagzavpyabgrtov(T var1, T var2);

      com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bkctflqpmnptkckehdv bteppoavkubhuebqgxl();

      S bqyhgplooxrsbdyogka();

      boolean bssjifcbliuubueddkh(S var1, boolean var2);

      void bvgzgwrclrwtmyyzdmz(T var1, boolean var2);

      boolean bxudfgrtjwwcjrxruyq();

      void bdwtlzqmwxjphwegupy();
   }

   public static enum bvvjsfohvxmiundfxqx {
      IDLE,
      WAITING,
      ARMOR_REQUESTED,
      ATTACK_ATTEMPTED,
      RESET;
   }
}
