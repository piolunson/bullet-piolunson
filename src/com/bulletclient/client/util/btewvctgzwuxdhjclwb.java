package com.bulletclient.client.util;

public final class btewvctgzwuxdhjclwb {
   private static final double bqrevlgqyhkbxtxxywk = 0.016666666666666666;
   private long bxkxowsuodiikhrzlek;
   private boolean bmxsbipwebfsvhfodbj;

   public double bcelhfldkdfsqcoxrsm(long var1) {
      long var3 = this.bxkxowsuodiikhrzlek;
      this.bxkxowsuodiikhrzlek = var1;
      this.bmxsbipwebfsvhfodbj = var3 == 0L || var1 - var3 > 100000000L;
      if (var1 > 0L && (var3 == 0L || var1 > var3)) {
         return this.bmxsbipwebfsvhfodbj ? 0.016666666666666666 : Math.min((var1 - var3) / 1.0E9, 0.05);
      } else {
         return 0.0;
      }
   }

   public boolean bcfjxjgvkoirbyrijdd() {
      return this.bmxsbipwebfsvhfodbj;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bxkxowsuodiikhrzlek = 0L;
      this.bmxsbipwebfsvhfodbj = false;
   }
}
