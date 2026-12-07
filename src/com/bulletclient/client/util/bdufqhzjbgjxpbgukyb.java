package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public record bdufqhzjbgjxpbgukyb(float total, float maximum, float absorption) {
   public static float syncedTotal(float var0, float var1) {
      if (Float.isFinite(var0) && !(var0 < 0.0F) && Float.isFinite(var1) && !(var1 < 0.0F)) {
         float var2 = var0 + var1;
         return Float.isFinite(var2) ? var2 : -1.0F;
      } else {
         return -1.0F;
      }
   }

   public static bdufqhzjbgjxpbgukyb of(float var0, float var1, float var2) {
      float var3 = Float.isFinite(var1) && var1 > 0.0F ? var1 : 20.0F;
      if (Float.isFinite(var0) && !(var0 < 0.0F)) {
         float var4 = Float.isFinite(var2) ? Math.clamp(var2, 0.0F, var0) : 0.0F;
         return new bdufqhzjbgjxpbgukyb(var0, var3, var4);
      } else {
         return new bdufqhzjbgjxpbgukyb(-1.0F, var3, 0.0F);
      }
   }

   public float health() {
      return this.total < 0.0F ? -1.0F : Math.max(0.0F, this.total - this.absorption);
   }

   public float fraction() {
      return this.total < 0.0F ? 0.0F : Math.clamp(this.total / this.maximum, 0.0F, 1.0F);
   }

   public float absorptionShare() {
      return this.total > 0.0F ? Math.clamp(this.absorption / this.total, 0.0F, 1.0F) : 0.0F;
   }

   public bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv compareLocal(float var1) {
      if (!Float.isFinite(this.total) || this.total < 0.0F || !Float.isFinite(var1) || var1 < 0.0F) {
         return bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv.UNKNOWN;
      } else if (var1 > this.total) {
         return bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv.WINNING;
      } else {
         return var1 < this.total ? bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv.LOSING : bdufqhzjbgjxpbgukyb.bkctflqpmnptkckehdv.EVEN;
      }
   }

   public static float cardCenter(float var0, float var1, float var2) {
      if (!Float.isFinite(var0)) {
         return var2 * 0.5F;
      } else {
         float var3 = Math.max(0.0F, var1) + 2.0F;
         float var4 = var2 - var3;
         return var3 > var4 ? var2 * 0.5F : Math.clamp(var0, var3, var4);
      }
   }

   public static final class benumylyzzmtucdkghr {
      private static final int bzgublonnkvceqczoae = 20;
      private final Set<UUID> bbxbuaadrrffporfesj = new HashSet();

      public float bkctflqpmnptkckehdv(UUID var1, boolean var2, int var3, float var4, float var5) {
         float var6 = bdufqhzjbgjxpbgukyb.syncedTotal(var4, var5);
         if (var6 < 0.0F || var2) {
            return var6;
         } else if (var4 > 1.0F) {
            this.bbxbuaadrrffporfesj.add(var1);
            return var6;
         } else {
            boolean var7 = this.bbxbuaadrrffporfesj.contains(var1) || !this.bbxbuaadrrffporfesj.isEmpty() && var3 > 20;
            return var7 ? var6 : -1.0F;
         }
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bbxbuaadrrffporfesj.clear();
      }
   }

   public static enum bkctflqpmnptkckehdv {
      WINNING("Winning", -6954564),
      LOSING("Losing", -25941),
      EVEN("Even", -1974808),
      UNKNOWN("", -1974808);

      public final String label;
      public final int color;

      private bkctflqpmnptkckehdv(String var3, int var4) {
         this.label = var3;
         this.color = var4;
      }
   }
}
