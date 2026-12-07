package com.bulletclient.client.util;

import java.util.LinkedHashMap;

public final class bbztbqkxiecxvuoigeg<K, V> {
   private final int bgbwnqyxbfpktxgevav;
   private final LinkedHashMap<K, bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv<V>> bgxngpzlfsjugzocjsq = new LinkedHashMap();
   private Object booqgceubyqzpxoebnt;
   private long besudeemaatrifilgof;

   public bbztbqkxiecxvuoigeg(int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("Positive receipt capacity required");
      } else {
         this.bgbwnqyxbfpktxgevav = var1;
      }
   }

   public long bdyoawrbljahdmcyqqi(Object var1, K var2) {
      if (var1 != null && var2 != null) {
         if (this.booqgceubyqzpxoebnt != var1) {
            this.bgxngpzlfsjugzocjsq.clear();
            this.booqgceubyqzpxoebnt = var1;
         }

         if (this.bgxngpzlfsjugzocjsq.containsKey(var2)) {
            return -1L;
         } else if (this.besudeemaatrifilgof == Long.MAX_VALUE) {
            this.bupjcdexpmkvgzzrtxp();
            return -1L;
         } else {
            if (!this.bgxngpzlfsjugzocjsq.containsKey(var2) && this.bgxngpzlfsjugzocjsq.size() >= this.bgbwnqyxbfpktxgevav) {
               this.bgxngpzlfsjugzocjsq.remove(this.bgxngpzlfsjugzocjsq.keySet().iterator().next());
            }

            this.bgxngpzlfsjugzocjsq.put(var2, new bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv(++this.besudeemaatrifilgof, this.besudeemaatrifilgof, null));
            return this.besudeemaatrifilgof;
         }
      } else {
         return -1L;
      }
   }

   public void brtrqdjaojhkiehriqq(Object var1, K var2, V var3) {
      if (var1 == this.booqgceubyqzpxoebnt && var2 != null && var3 != null && this.bgxngpzlfsjugzocjsq.containsKey(var2)) {
         if (this.besudeemaatrifilgof == Long.MAX_VALUE) {
            this.bupjcdexpmkvgzzrtxp();
         } else {
            this.bgxngpzlfsjugzocjsq
               .put(
                  var2,
                  new bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv<>(
                     ((bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv)this.bgxngpzlfsjugzocjsq.get(var2)).generation, ++this.besudeemaatrifilgof, var3
                  )
               );
         }
      }
   }

   public V bvvjsfohvxmiundfxqx(Object var1, K var2, long var3) {
      if (var1 != null && var1 == this.booqgceubyqzpxoebnt && var3 >= 0L) {
         bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv var5 = (bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv)this.bgxngpzlfsjugzocjsq.get(var2);
         return var5 != null && var5.generation == var3 && var5.sequence > var3 ? var5.state : null;
      } else {
         return null;
      }
   }

   public void bsxubcxqdnuuobulofm(Object var1, K var2, long var3) {
      if (var1 != null && var1 == this.booqgceubyqzpxoebnt) {
         bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv var5 = (bbztbqkxiecxvuoigeg.bkctflqpmnptkckehdv)this.bgxngpzlfsjugzocjsq.get(var2);
         if (var5 != null && var5.generation == var3) {
            this.bgxngpzlfsjugzocjsq.remove(var2);
         }
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bgxngpzlfsjugzocjsq.clear();
      this.booqgceubyqzpxoebnt = null;
   }

   public int size() {
      return this.bgxngpzlfsjugzocjsq.size();
   }

   private record bkctflqpmnptkckehdv<V>(long generation, long sequence, V state) {
   }
}
