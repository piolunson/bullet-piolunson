package com.bulletclient.client.util;

public final class bgjteigzdwujuwlzuto {
   private int bydvxlfbxhvzksiqkna;
   private boolean exhausted;

   public bgjteigzdwujuwlzuto(int var1) {
      if (var1 < 1) {
         throw new IllegalArgumentException("Positive read limit required");
      } else {
         this.bydvxlfbxhvzksiqkna = var1;
      }
   }

   public boolean bjqebmtiszaxvmkawpg() {
      if (this.bydvxlfbxhvzksiqkna == 0) {
         this.exhausted = true;
         return false;
      } else {
         this.bydvxlfbxhvzksiqkna--;
         return true;
      }
   }

   public int byviptctimltojxntnq() {
      return this.bydvxlfbxhvzksiqkna;
   }

   public boolean exhausted() {
      return this.exhausted;
   }
}
