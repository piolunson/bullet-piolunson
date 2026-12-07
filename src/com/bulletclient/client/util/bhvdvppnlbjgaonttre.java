package com.bulletclient.client.util;

public final class bhvdvppnlbjgaonttre {
   private bhvdvppnlbjgaonttre() {
   }

   public static final class benumylyzzmtucdkghr {
      private final bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv bolrickzihzowcguyby;
      private final long bkxgiupvjzabpflbicu;
      private final int boxykvkultaswxqtlne;
      private int bkpufrpxwwpzccclupv = -1;
      private boolean brqvhvhsioddrmwytic;

      public benumylyzzmtucdkghr(bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var1, long var2, int var4) {
         this.bolrickzihzowcguyby = var1;
         this.bkxgiupvjzabpflbicu = var2;
         this.boxykvkultaswxqtlne = var4;
      }

      public void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, long var4, long var6, int var8, int var9, long var10, int var12, int var13) {
         if (this.bolrickzihzowcguyby != null
            && this.bolrickzihzowcguyby.active()
            && var1 == this.bolrickzihzowcguyby.actor
            && var2 == this.bolrickzihzowcguyby.world
            && var3 == this.bolrickzihzowcguyby.connection
            && var4 == this.bolrickzihzowcguyby.epoch
            && var6 > this.bolrickzihzowcguyby.afterOrigin
            && var8 == this.bolrickzihzowcguyby.tick
            && var9 == this.bolrickzihzowcguyby.tick
            && var10 == this.bkxgiupvjzabpflbicu
            && var12 == this.boxykvkultaswxqtlne
            && var13 > 0) {
            if (this.bkpufrpxwwpzccclupv >= 0) {
               this.brqvhvhsioddrmwytic = true;
            }

            this.bkpufrpxwwpzccclupv = var13;
         }
      }

      public int bqmydyyvhqqepkjvrfx() {
         return this.brqvhvhsioddrmwytic ? -1 : this.bkpufrpxwwpzccclupv;
      }

      public bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv bjowlqkgxhwmrmwkkuv() {
         return this.bolrickzihzowcguyby;
      }
   }

   public record bkctflqpmnptkckehdv(Object actor, Object world, Object connection, long epoch, long afterOrigin, int tick) {
      public boolean active() {
         return this.actor != null && this.world != null && this.connection != null && this.epoch > 0L && this.tick >= 0;
      }
   }
}
