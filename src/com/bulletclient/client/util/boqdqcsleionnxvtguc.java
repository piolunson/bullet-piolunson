package com.bulletclient.client.util;

public final class boqdqcsleionnxvtguc {
   private boqdqcsleionnxvtguc() {
   }

   public static boolean bkctflqpmnptkckehdv(int var0, boolean var1, double var2) {
      return var0 > 0 && !var1 && Double.isFinite(var2) && var2 >= 0.0 && var2 <= 100.0;
   }

   public static boolean bxdqzobyltkxlokvcvp(double var0, double var2, double var4) {
      if (!Double.isFinite(var0) || var0 < 0.0) {
         return true;
      } else {
         return var0 <= 0.0 ? false : var0 >= var4 || !Double.isFinite(var2) || var0 + 0.5 >= var2;
      }
   }

   public static boqdqcsleionnxvtguc.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var0, boolean var1, long var2, long var4) {
      if (var0 && var1) {
         return boqdqcsleionnxvtguc.bkctflqpmnptkckehdv.RECEIVED;
      } else {
         return var2 >= var4 ? boqdqcsleionnxvtguc.bkctflqpmnptkckehdv.TIMED_OUT : boqdqcsleionnxvtguc.bkctflqpmnptkckehdv.WAIT;
      }
   }

   public static final class benumylyzzmtucdkghr {
      private boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw bdtnifzustmgkvwpdja;
      private int bgzvrxfezketqqsmfir = -1;
      private int selected = -1;
      private long bmbfweztbaptgvseoda = -1L;
      private boolean bdtbathsksbiftvayre;

      public boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
         boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1, int var2, boolean var3, boolean var4, long var5
      ) {
         if (this.bdtnifzustmgkvwpdja != null && this.bdtnifzustmgkvwpdja.matches(var1)) {
            if (!var4) {
               this.bdtbathsksbiftvayre = false;
            }

            if (this.selected < 0) {
               if (!var4) {
                  this.bgzvrxfezketqqsmfir = -1;
               }

               return boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.NONE;
            } else if (var2 != this.selected) {
               this.bzenjegggrsvkorpunm();
               this.bdtbathsksbiftvayre = var4;
               return boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.MANUAL;
            } else if (!var3) {
               this.selected = -1;
               this.bmbfweztbaptgvseoda = -1L;
               if (!var4) {
                  this.bgzvrxfezketqqsmfir = -1;
               }

               return boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.CONSUMED;
            } else {
               if (var4) {
                  this.bmbfweztbaptgvseoda = -1L;
               } else if (this.bmbfweztbaptgvseoda < 0L) {
                  this.bmbfweztbaptgvseoda = var5;
               }

               return boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.NONE;
            }
         } else {
            this.bobwzwehhhdsnmvhjhg();
            this.bdtnifzustmgkvwpdja = var1 != null && var1.valid() ? var1 : null;
            return boqdqcsleionnxvtguc.benumylyzzmtucdkghr.bkctflqpmnptkckehdv.SESSION;
         }
      }

      public boolean bkctflqpmnptkckehdv(boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1, int var2, int var3) {
         if (this.bdtnifzustmgkvwpdja != null
            && this.bdtnifzustmgkvwpdja.matches(var1)
            && !this.bdtbathsksbiftvayre
            && this.selected < 0
            && var2 >= 0
            && var2 <= 8
            && var3 >= 0
            && var3 <= 8
            && var2 != var3) {
            if (this.bgzvrxfezketqqsmfir < 0) {
               this.bgzvrxfezketqqsmfir = var2;
            }

            this.selected = var3;
            this.bmbfweztbaptgvseoda = -1L;
            return true;
         } else {
            return false;
         }
      }

      public boolean bkctflqpmnptkckehdv(boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1, int var2, boolean var3) {
         return this.bdtnifzustmgkvwpdja != null && this.bdtnifzustmgkvwpdja.matches(var1) && this.selected >= 0 && var2 == this.selected && var3;
      }

      public boolean bkctflqpmnptkckehdv(boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1) {
         return this.bdtnifzustmgkvwpdja != null && this.bdtnifzustmgkvwpdja.matches(var1) && this.bgzvrxfezketqqsmfir >= 0;
      }

      public boolean bzxgxjoeebaqffqwket() {
         return this.bdtbathsksbiftvayre;
      }

      public int bkctflqpmnptkckehdv(
         boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1, int var2, boolean var3, boolean var4, boolean var5, boolean var6, long var7, int var9
      ) {
         return this.bkctflqpmnptkckehdv(var1, var2, var3)
               && !var4
               && var5
               && var6
               && this.bmbfweztbaptgvseoda >= 0L
               && var7 >= this.bmbfweztbaptgvseoda
               && var7 - this.bmbfweztbaptgvseoda >= Math.max(0, var9)
            ? this.bgzvrxfezketqqsmfir
            : -1;
      }

      public void bzenjegggrsvkorpunm() {
         this.bgzvrxfezketqqsmfir = this.selected = -1;
         this.bmbfweztbaptgvseoda = -1L;
      }

      public void bobwzwehhhdsnmvhjhg() {
         this.bzenjegggrsvkorpunm();
         this.bdtnifzustmgkvwpdja = null;
         this.bdtbathsksbiftvayre = false;
      }

      public static enum bkctflqpmnptkckehdv {
         NONE,
         SESSION,
         MANUAL,
         CONSUMED;
      }
   }

   public record bfxqezogxjgsojjjzvw(Object player, Object level, Object listener, Object connection) {
      public boolean valid() {
         return this.player != null && this.level != null && this.listener != null && this.connection != null;
      }

      public boolean matches(boqdqcsleionnxvtguc.bfxqezogxjgsojjjzvw var1) {
         return this.valid()
            && var1 != null
            && var1.valid()
            && this.player == var1.player
            && this.level == var1.level
            && this.listener == var1.listener
            && this.connection == var1.connection;
      }
   }

   public static enum bkctflqpmnptkckehdv {
      WAIT,
      RECEIVED,
      TIMED_OUT;
   }
}
