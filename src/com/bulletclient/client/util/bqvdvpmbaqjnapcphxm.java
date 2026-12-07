package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Set;

public final class bqvdvpmbaqjnapcphxm {
   private static final brdmrfeixepxqautxdi.benumylyzzmtucdkghr bxpypiyilmbfcfcisge = new brdmrfeixepxqautxdi().byxblxuzurqlocfijtg();
   private final LinkedHashMap<Long, brdmrfeixepxqautxdi.benumylyzzmtucdkghr> bfggzuwngqnviijxrcx = new LinkedHashMap(16, 0.75F, true);
   private final Set<Long> bhjypyuiokmccvbtbtt = new HashSet();
   private final int bjhfthrjobggnqzfvov;
   private final int bfdrunarsnahumyvqry;

   public bqvdvpmbaqjnapcphxm() {
      this(1024, 32768);
   }

   public bqvdvpmbaqjnapcphxm(int var1, int var2) {
      if (var1 >= 1 && var2 >= 1) {
         this.bjhfthrjobggnqzfvov = var1;
         this.bfdrunarsnahumyvqry = var2;
      } else {
         throw new IllegalArgumentException("Positive history limits are required");
      }
   }

   public brdmrfeixepxqautxdi.benumylyzzmtucdkghr bkctflqpmnptkckehdv(long var1, brdmrfeixepxqautxdi.benumylyzzmtucdkghr var3, boolean var4) {
      return var4 ? this.bkctflqpmnptkckehdv(var1, var3) : bxpypiyilmbfcfcisge;
   }

   public brdmrfeixepxqautxdi.benumylyzzmtucdkghr bkctflqpmnptkckehdv(long var1, brdmrfeixepxqautxdi.benumylyzzmtucdkghr var3) {
      Objects.requireNonNull(var3, "current");
      brdmrfeixepxqautxdi.benumylyzzmtucdkghr var4 = (brdmrfeixepxqautxdi.benumylyzzmtucdkghr)this.bfggzuwngqnviijxrcx.get(var1);
      if (var4 != null) {
         return var4;
      } else if (!this.bhjypyuiokmccvbtbtt.contains(var1) && this.bhjypyuiokmccvbtbtt.size() < this.bfdrunarsnahumyvqry) {
         this.bhjypyuiokmccvbtbtt.add(var1);
         if (var3.grownSources() == 0) {
            return var3;
         } else {
            if (this.bfggzuwngqnviijxrcx.size() >= this.bjhfthrjobggnqzfvov) {
               this.bfggzuwngqnviijxrcx.remove(this.bfggzuwngqnviijxrcx.keySet().iterator().next());
            }

            this.bfggzuwngqnviijxrcx.put(var1, var3);
            return var3;
         }
      } else {
         return bxpypiyilmbfcfcisge;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bfggzuwngqnviijxrcx.clear();
      this.bhjypyuiokmccvbtbtt.clear();
   }
}
