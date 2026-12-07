package com.bulletclient.client.util;

public final class bctkatfrdasskhdpzai {
   private Object bssjifcbliuubueddkh;
   private long bplvcsrhljnbrdcrqen = -1L;
   private boolean bdswrhqeryoaxretbyy;

   public synchronized void bfxqezogxjgsojjjzvw(Object var1, long var2) {
      this.bssjifcbliuubueddkh = var1;
      this.bplvcsrhljnbrdcrqen = var2;
      this.bdswrhqeryoaxretbyy = false;
   }

   public synchronized void bkctflqpmnptkckehdv(Object var1, long var2, bctkatfrdasskhdpzai.bkctflqpmnptkckehdv var4) {
      if (var1 != null && var1 == this.bssjifcbliuubueddkh && var2 >= 0L && var2 == this.bplvcsrhljnbrdcrqen && var4 != null) {
         switch (var4) {
            case ATTACK:
            case ENTITY_INTERACTION:
            case PLACE:
               this.bdswrhqeryoaxretbyy = false;
               break;
            case TICK_END:
               this.bdswrhqeryoaxretbyy = true;
         }
      }
   }

   public synchronized boolean bvvjsfohvxmiundfxqx(Object var1, long var2) {
      return var1 != null && var1 == this.bssjifcbliuubueddkh && var2 >= 0L && var2 == this.bplvcsrhljnbrdcrqen && this.bdswrhqeryoaxretbyy;
   }

   public static enum bkctflqpmnptkckehdv {
      ATTACK,
      ENTITY_INTERACTION,
      PLACE,
      TICK_END,
      MOVE,
      USE_ITEM,
      OTHER;
   }
}
