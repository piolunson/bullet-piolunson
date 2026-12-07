package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;

public final class bnrixwrapfitbahpkvn {
   private final Set<Integer> bueniilvyfqgfzjabwy = new HashSet();
   private long bckkgzckssokflycpoy;
   private boolean bfvyndxgnslgeatqoin;
   private long bpwmoivvqzzqqdixpup;

   public void bvvjsfohvxmiundfxqx(long var1, boolean var3) {
      if (this.bckkgzckssokflycpoy != var1 || this.bfvyndxgnslgeatqoin && !var3) {
         this.bpwmoivvqzzqqdixpup++;
      }

      if (this.bckkgzckssokflycpoy != var1 || !var3) {
         this.bueniilvyfqgfzjabwy.clear();
      }

      this.bckkgzckssokflycpoy = var1;
      this.bfvyndxgnslgeatqoin = var3 && var1 != 0L;
   }

   public void bvvjsfohvxmiundfxqx(long var1, int var3, int var4) {
      if (this.bfvyndxgnslgeatqoin && var1 == this.bckkgzckssokflycpoy && var3 >= 0 && var3 <= 65535) {
         if (var4 == 0) {
            this.bueniilvyfqgfzjabwy.remove(var3);
         } else if (var4 == 1 || var4 == 2) {
            this.bueniilvyfqgfzjabwy.add(var3);
         }
      }
   }

   public boolean bsxubcxqdnuuobulofm(long var1, int var3) {
      return this.bfvyndxgnslgeatqoin && this.bckkgzckssokflycpoy == var1 && this.bueniilvyfqgfzjabwy.contains(var3);
   }

   public long baumerloqnyeukzqsva() {
      return this.bpwmoivvqzzqqdixpup;
   }
}
