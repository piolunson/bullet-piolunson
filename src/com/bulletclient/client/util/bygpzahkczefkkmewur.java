package com.bulletclient.client.util;

public final class bygpzahkczefkkmewur<H, E> {
   private bygpzahkczefkkmewur.benumylyzzmtucdkghr blvtzcqqrnstujqjnnf;
   private H bpkgfrlxkxmqyssgugz;
   private H byftefpqdjlpecvylpo;
   private E bzjszymvpkfcsgsryyx;
   private E bkkbvasoyujozgkabvw;

   public boolean bkctflqpmnptkckehdv(bygpzahkczefkkmewur.benumylyzzmtucdkghr var1, H var2, E var3, H var4, E var5) {
      return var5 != null && this.benumylyzzmtucdkghr(var1, (H)var2, (E)var3, (H)var4, (E)var5);
   }

   public boolean bkctflqpmnptkckehdv(bygpzahkczefkkmewur.benumylyzzmtucdkghr var1, H var2, E var3, H var4) {
      return this.benumylyzzmtucdkghr(var1, (H)var2, (E)var3, (H)var4, null);
   }

   private boolean benumylyzzmtucdkghr(bygpzahkczefkkmewur.benumylyzzmtucdkghr var1, H var2, E var3, H var4, E var5) {
      if (this.blvtzcqqrnstujqjnnf == null && var1 != null && var1.valid() && var4 != null) {
         this.blvtzcqqrnstujqjnnf = var1;
         this.bpkgfrlxkxmqyssgugz = (H)var2;
         this.bzjszymvpkfcsgsryyx = (E)var3;
         this.byftefpqdjlpecvylpo = (H)var4;
         this.bkkbvasoyujozgkabvw = (E)var5;
         return true;
      } else {
         return false;
      }
   }

   public bygpzahkczefkkmewur.bkctflqpmnptkckehdv<H, E> bkctflqpmnptkckehdv(bygpzahkczefkkmewur.benumylyzzmtucdkghr var1, H var2, E var3) {
      if (this.blvtzcqqrnstujqjnnf == null) {
         return new bygpzahkczefkkmewur.bkctflqpmnptkckehdv<>((H)var2, (E)var3);
      } else {
         boolean var4 = this.blvtzcqqrnstujqjnnf.matches(var1);
         Object var5 = var2 == this.byftefpqdjlpecvylpo ? (var4 ? this.bpkgfrlxkxmqyssgugz : null) : var2;
         Object var6 = var3 == this.bkkbvasoyujozgkabvw ? (var4 ? this.bzjszymvpkfcsgsryyx : null) : var3;
         this.blvtzcqqrnstujqjnnf = null;
         this.bpkgfrlxkxmqyssgugz = this.byftefpqdjlpecvylpo = null;
         this.bzjszymvpkfcsgsryyx = this.bkkbvasoyujozgkabvw = null;
         return new bygpzahkczefkkmewur.bkctflqpmnptkckehdv<>((H)var5, (E)var6);
      }
   }

   public boolean bbwfveiccignqpgaccn() {
      return this.blvtzcqqrnstujqjnnf != null;
   }

   public record benumylyzzmtucdkghr(Object actor, Object world, Object connection, long epoch) {
      private boolean valid() {
         return this.actor != null && this.world != null && this.connection != null && this.epoch > 0L;
      }

      private boolean matches(bygpzahkczefkkmewur.benumylyzzmtucdkghr var1) {
         return this.valid()
            && var1 != null
            && var1.valid()
            && this.actor == var1.actor
            && this.world == var1.world
            && this.connection == var1.connection
            && this.epoch == var1.epoch;
      }
   }

   public record bkctflqpmnptkckehdv<H, E>(H hit, E entity) {
   }
}
