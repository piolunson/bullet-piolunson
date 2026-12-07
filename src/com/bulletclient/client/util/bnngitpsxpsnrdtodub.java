package com.bulletclient.client.util;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Predicate;

public final class bnngitpsxpsnrdtodub {
   public static final int btfmikyokabgtbbvuyu = 16;
   public static final int bxjavvsuwdkptqwcflz = 100;
   public static final int blqarbsolvkagwuxihj = 30;
   private final Map<UUID, bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv> bbqntguivowceawkemr = new LinkedHashMap();
   private long bvenaeqfhxhgykdonsx = -1L;

   public bxomnupkwzkrcmkfbih bkctflqpmnptkckehdv(
      UUID var1, Object var2, long var3, double var5, double var7, double var9, double var11, bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr var13, double var14
   ) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var5, var7, var9, var11, var13, var14, true);
   }

   public bxomnupkwzkrcmkfbih bkctflqpmnptkckehdv(
      UUID var1,
      Object var2,
      long var3,
      double var5,
      double var7,
      double var9,
      double var11,
      bxomnupkwzkrcmkfbih.benumylyzzmtucdkghr var13,
      double var14,
      boolean var16
   ) {
      if (this.bllkcguuenhxypmoyyg(var3) && var1 != null && var2 != null && bupjcdexpmkvgzzrtxp(var5, var7, var9, var11)) {
         bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv var17 = (bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv)this.bbqntguivowceawkemr.get(var1);
         if (var17 != null) {
            if (!var17.bvddzgdxdmgtjvhfljo.bkctflqpmnptkckehdv(var13, var14)) {
               return null;
            } else {
               var17.botlmdqknrtbzjjytqu = var2;
               var17.bzdyoizxtiuftvumeds = var3;
               return var17.bvddzgdxdmgtjvhfljo;
            }
         } else if (!var16) {
            return null;
         } else {
            bxomnupkwzkrcmkfbih var18 = new bxomnupkwzkrcmkfbih();
            if (!var18.bkctflqpmnptkckehdv(var5, var7, var9, var11, var13, var14)) {
               return null;
            } else {
               this.bqtymotypmyxfomfuzr();
               this.bbqntguivowceawkemr.put(var1, new bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv(var18, var2, var3));
               return var18;
            }
         }
      } else {
         return null;
      }
   }

   public void bkctflqpmnptkckehdv(UUID var1, Object var2, long var3) {
      if (this.bllkcguuenhxypmoyyg(var3)) {
         bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv var5 = (bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv)this.bbqntguivowceawkemr.get(var1);
         if (var5 != null && var5.botlmdqknrtbzjjytqu == var2) {
            var5.bfricjnelwrktcivcrc = var3;
         }
      }
   }

   public boolean benumylyzzmtucdkghr(UUID var1, Object var2, long var3) {
      if (!this.bllkcguuenhxypmoyyg(var3)) {
         return false;
      } else {
         bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv var5 = (bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv)this.bbqntguivowceawkemr.get(var1);
         return var5 != null && var5.botlmdqknrtbzjjytqu == var2 && var5.bfricjnelwrktcivcrc >= 0L && var3 - var5.bfricjnelwrktcivcrc < 30L;
      }
   }

   public void bjbuqboszjjecjhwvtr(UUID var1) {
      this.bbqntguivowceawkemr.remove(var1);
   }

   public void bvvjsfohvxmiundfxqx(Predicate<Object> var1) {
      Objects.requireNonNull(var1, "destroyed");
      this.bbqntguivowceawkemr.values().removeIf(var1x -> var1.test(var1x.botlmdqknrtbzjjytqu));
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbqntguivowceawkemr.clear();
      this.bvenaeqfhxhgykdonsx = -1L;
   }

   public int size() {
      return this.bbqntguivowceawkemr.size();
   }

   private boolean bllkcguuenhxypmoyyg(long var1) {
      if (var1 < 0L) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else {
         if (this.bvenaeqfhxhgykdonsx >= 0L && var1 < this.bvenaeqfhxhgykdonsx) {
            this.bobwzwehhhdsnmvhjhg();
         }

         this.bvenaeqfhxhgykdonsx = var1;
         this.bbqntguivowceawkemr.values().removeIf(var2 -> var1 - var2.bzdyoizxtiuftvumeds >= 100L);
         return true;
      }
   }

   private void bqtymotypmyxfomfuzr() {
      if (this.bbqntguivowceawkemr.size() >= 16) {
         UUID var1 = null;
         long var2 = Long.MAX_VALUE;

         for (Entry var5 : this.bbqntguivowceawkemr.entrySet()) {
            if (var1 == null || ((bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv)var5.getValue()).bzdyoizxtiuftvumeds < var2) {
               var1 = (UUID)var5.getKey();
               var2 = ((bnngitpsxpsnrdtodub.bkctflqpmnptkckehdv)var5.getValue()).bzdyoizxtiuftvumeds;
            }
         }

         this.bbqntguivowceawkemr.remove(var1);
      }
   }

   private static boolean bupjcdexpmkvgzzrtxp(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && Double.isFinite(var6)) {
         double var8 = Math.hypot(var4 - var0, var6 - var2);
         return Double.isFinite(var8) && var8 >= 0.3;
      } else {
         return false;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      final bxomnupkwzkrcmkfbih bvddzgdxdmgtjvhfljo;
      Object botlmdqknrtbzjjytqu;
      long bzdyoizxtiuftvumeds;
      long bfricjnelwrktcivcrc = -1L;

      bkctflqpmnptkckehdv(bxomnupkwzkrcmkfbih var1, Object var2, long var3) {
         this.bvddzgdxdmgtjvhfljo = var1;
         this.botlmdqknrtbzjjytqu = var2;
         this.bzdyoizxtiuftvumeds = var3;
      }
   }
}
