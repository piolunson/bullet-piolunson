package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;

public final class bbjgobfpasslrdnzxnz {
   private final Set<Integer> bgyoonrabymstkhmhqk = new HashSet();
   private Object owner;
   private boolean bdxptyngrsftkceimxe;

   public void bqvfnbleutdmpguxhqn(Object var1, int var2) {
      this.bvophianfmxfommakaa(var1);
      this.owner = var1;
      this.bgyoonrabymstkhmhqk.add(var2);
      this.bdxptyngrsftkceimxe = true;
   }

   public boolean bfxqezogxjgsojjjzvw(Object var1, int var2, int var3) {
      this.bvophianfmxfommakaa(var1);
      if (this.owner == null) {
         return false;
      } else if (this.bgyoonrabymstkhmhqk.contains(var2)) {
         if (var3 == 0) {
            this.bgyoonrabymstkhmhqk.remove(var2);
            if (this.bgyoonrabymstkhmhqk.isEmpty()) {
               this.bobwzwehhhdsnmvhjhg();
            }
         } else if (var3 == 1 || var3 == 2) {
            this.bdxptyngrsftkceimxe = true;
         }

         return true;
      } else {
         if (var3 == 1 || var3 == 2) {
            this.bdxptyngrsftkceimxe = false;
         }

         return false;
      }
   }

   public boolean bcudvbdttacvnqiwvuu(Object var1) {
      this.bvophianfmxfommakaa(var1);
      return this.bdxptyngrsftkceimxe;
   }

   private void bvophianfmxfommakaa(Object var1) {
      if (this.owner != var1) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.owner = null;
      this.bgyoonrabymstkhmhqk.clear();
      this.bdxptyngrsftkceimxe = false;
   }
}
