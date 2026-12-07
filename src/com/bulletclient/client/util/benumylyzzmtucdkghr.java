package com.bulletclient.client.util;

import java.util.random.RandomGenerator;

public final class benumylyzzmtucdkghr {
   private static final long basepqrcndnwszzalss = 100000L;
   private Object bdsciqtqgzqcygrvnsw;
   private Object bfvtgfvcbrakdbjblwp;
   private int bxjhfgfrqcitzdhyfxg;
   private int bjivpyuqjsprhkkipge;
   private long bifaetlriikvxyryxka;
   private boolean bzyxxmdhdcaamzvolqn;

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, boolean var3, double var4, double var6, long var8, RandomGenerator var10) {
      if (!var3) {
         this.bobwzwehhhdsnmvhjhg();
         return true;
      } else if (var1 == null) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else {
         int var11 = bsnsgoscledcgljnroo(Math.min(var4, var6));
         int var12 = bsnsgoscledcgljnroo(Math.max(var4, var6));
         if (!this.benumylyzzmtucdkghr(var1, var2, var11, var12)) {
            this.bdsciqtqgzqcygrvnsw = var1;
            this.bfvtgfvcbrakdbjblwp = var2;
            this.bxjhfgfrqcitzdhyfxg = var11;
            this.bjivpyuqjsprhkkipge = var12;
            int var13 = var11 + (var12 > var11 ? var10.nextInt(var12 - var11 + 1) : 0);
            this.bifaetlriikvxyryxka = var8 + var13 * 100000L;
            this.bzyxxmdhdcaamzvolqn = true;
         }

         return var8 - this.bifaetlriikvxyryxka >= 0L;
      }
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, boolean var3, double var4, double var6, long var8) {
      if (!var3) {
         return var1 != null;
      } else {
         int var10 = bsnsgoscledcgljnroo(Math.min(var4, var6));
         int var11 = bsnsgoscledcgljnroo(Math.max(var4, var6));
         return this.benumylyzzmtucdkghr(var1, var2, var10, var11) && var8 - this.bifaetlriikvxyryxka >= 0L;
      }
   }

   public int bkctflqpmnptkckehdv(Object var1, Object var2, boolean var3, double var4, double var6, long var8, double var10) {
      if (!var3) {
         return 0;
      } else {
         int var12 = bsnsgoscledcgljnroo(Math.min(var4, var6));
         int var13 = bsnsgoscledcgljnroo(Math.max(var4, var6));
         long var14 = this.benumylyzzmtucdkghr(var1, var2, var12, var13) ? Math.max(0L, this.bifaetlriikvxyryxka - var8) : var13 * 100000L;
         double var16 = Double.isFinite(var10) && var10 > 0.0 ? var10 : 20.0;
         return (int)Math.ceil(var14 * var16 / 1.0E9);
      }
   }

   private boolean benumylyzzmtucdkghr(Object var1, Object var2, int var3, int var4) {
      return this.bzyxxmdhdcaamzvolqn
         && this.bdsciqtqgzqcygrvnsw == var1
         && this.bfvtgfvcbrakdbjblwp == var2
         && this.bxjhfgfrqcitzdhyfxg == var3
         && this.bjivpyuqjsprhkkipge == var4;
   }

   private static int bsnsgoscledcgljnroo(double var0) {
      return (int)Math.round(Math.max(0.0, var0) * 10.0);
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bdsciqtqgzqcygrvnsw = null;
      this.bfvtgfvcbrakdbjblwp = null;
      this.bzyxxmdhdcaamzvolqn = false;
      this.bifaetlriikvxyryxka = 0L;
   }
}
