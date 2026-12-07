package com.bulletclient.client.util;

public final class bsyfbbcmziiejvzepzp {
   public static final int bwzuotiwidxwmbojbxb = 256;
   public static final int bkegmepwnduzdagglwq = 256;
   public static final int bgvhukyakqdjuywuigi = 1024;
   public static final int bffvgiknrohqvnkizea = 4;
   public static final int bqensxvlprqgefouyvq = 6;
   public static final long barofnecyqcmuolkfgd = 2000000000L;
   public static final long bddxjzeduauzwvhhoro = 8000000000L;

   private bsyfbbcmziiejvzepzp() {
   }

   public static float bkctflqpmnptkckehdv(float var0, float var1, double var2, boolean var4) {
      if (Float.isFinite(var0) && Float.isFinite(var1) && Double.isFinite(var2)) {
         float var5 = var4 ? buyqnnfipfccvsmjvwp(var1 - var0) : var1 - var0;
         float var6 = (float)(1.8 * Math.max(1.0, Math.min(100.0, var2)));
         float var7 = var0 + Math.max(-var6, Math.min(var6, var5));
         return var4 ? var7 : Math.max(-90.0F, Math.min(90.0F, var7));
      } else {
         return var0;
      }
   }

   public static float buyqnnfipfccvsmjvwp(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   public static long bqvfnbleutdmpguxhqn(double var0, double var2, double var4, double var6) {
      if (Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var6)) {
         long var8 = Math.round(Math.max(0.0, Math.min(var4, Math.min(var0, var2))) / 5.0) * 5L;
         long var10 = Math.round(Math.max(0.0, Math.min(var4, Math.max(var0, var2))) / 5.0) * 5L;
         long var12 = (var10 - var8) / 5L + 1L;
         long var14 = Math.min(var12 - 1L, (long)(Math.max(0.0, Math.min(1.0, var6)) * var12));
         return (var8 + var14 * 5L) * 1000000L;
      } else {
         return Long.MAX_VALUE;
      }
   }

   public static boolean benumylyzzmtucdkghr(long var0, long var2, long var4) {
      return var4 >= 0L && var4 != Long.MAX_VALUE && var0 - var2 >= var4;
   }

   public static int boqdqcsleionnxvtguc(double var0) {
      return Double.isFinite(var0) && var0 > 0.0 ? Math.min(6, (int)Math.ceil(var0)) : 0;
   }

   public static final class benumylyzzmtucdkghr {
      private int bydvxlfbxhvzksiqkna;

      public benumylyzzmtucdkghr(int var1) {
         this.bydvxlfbxhvzksiqkna = Math.max(0, var1);
      }

      public boolean bjqebmtiszaxvmkawpg() {
         if (this.bydvxlfbxhvzksiqkna == 0) {
            return false;
         } else {
            this.bydvxlfbxhvzksiqkna--;
            return true;
         }
      }

      public int byviptctimltojxntnq() {
         return this.bydvxlfbxhvzksiqkna;
      }
   }

   public static final class bfxqezogxjgsojjjzvw {
      private boolean bzislwaqxypscecylth;
      private long bvsgcrkzdiuulsikgqe;

      public void bogltrkimytylbnqqve(long var1) {
         this.bzislwaqxypscecylth = true;
         this.bvsgcrkzdiuulsikgqe = var1;
      }

      public boolean bbwfveiccignqpgaccn() {
         return this.bzislwaqxypscecylth;
      }

      public boolean bwtmjyoodldjlwlvais(long var1) {
         return this.bzislwaqxypscecylth && bsyfbbcmziiejvzepzp.benumylyzzmtucdkghr(var1, this.bvsgcrkzdiuulsikgqe, 2000000000L);
      }

      public boolean bziigdqomabhegwdmdh(boolean var1) {
         if (this.bzislwaqxypscecylth && var1) {
            this.bzislwaqxypscecylth = false;
            return true;
         } else {
            return false;
         }
      }

      public void bupjcdexpmkvgzzrtxp() {
         this.bzislwaqxypscecylth = false;
         this.bvsgcrkzdiuulsikgqe = 0L;
      }
   }

   public record bkctflqpmnptkckehdv(
      boolean enabled,
      boolean scene,
      boolean player,
      boolean focused,
      boolean manualIdle,
      boolean owners,
      boolean selection,
      boolean vanillaReady,
      boolean pose,
      boolean hit,
      boolean safeOffhand,
      boolean receiptIdle
   ) {
      public boolean permitsUse() {
         return this.enabled
            && this.scene
            && this.player
            && this.focused
            && this.manualIdle
            && this.owners
            && this.selection
            && this.vanillaReady
            && this.pose
            && this.hit
            && this.safeOffhand
            && this.receiptIdle;
      }
   }
}
