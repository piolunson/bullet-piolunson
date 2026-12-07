package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;

public final class bemrxpztnfflzmwnnsx {
   public static final long bmtvtghhnugqslnrzjn = 45L;
   private final Set<Integer> bompqflhnnhedyxskbq = new HashSet();
   private int bwifmgrvlwuvclayism;
   private long bjmaqodamjrmewlktqu = -1L;

   public boolean bcowusaehrwlnnsyvyr(int var1, int var2) {
      if (var1 != this.bwifmgrvlwuvclayism) {
         this.bwifmgrvlwuvclayism = var1;
         this.bompqflhnnhedyxskbq.clear();
      }

      return this.bompqflhnnhedyxskbq.add(var2);
   }

   public boolean bkctflqpmnptkckehdv(bemrxpztnfflzmwnnsx.bkctflqpmnptkckehdv var1, long var2, double var4) {
      if (var1 == bemrxpztnfflzmwnnsx.bkctflqpmnptkckehdv.PREVIEW) {
         return true;
      } else {
         double var6 = Math.max(45.0, var4);
         if (this.bjmaqodamjrmewlktqu >= 0L && var2 - this.bjmaqodamjrmewlktqu < var6) {
            return false;
         } else {
            this.bjmaqodamjrmewlktqu = var2;
            return true;
         }
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bompqflhnnhedyxskbq.clear();
      this.bjmaqodamjrmewlktqu = -1L;
   }

   public static enum bkctflqpmnptkckehdv {
      HIT,
      PREVIEW;
   }
}
