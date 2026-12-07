package com.bulletclient.client.util;

public final class bxmscqsqtifqreiblga {
   public static final int benrdadfdzqcbekkdhp = 1;
   public static final int bigexpinwwhqrhzhwsf = 2;
   public static final int bisacukoihcbqxvbxfj = 4;
   private bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bparzzlzczclacdpias;
   private bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bdbtucfxqhkhndmlbhd;
   private int bmbwwxftairjzoazbps;

   public void bvvjsfohvxmiundfxqx(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var1) {
      this.bparzzlzczclacdpias = var1;
      this.bdbtucfxqhkhndmlbhd = null;
      this.bmbwwxftairjzoazbps = 0;
   }

   public int bxncoqjatpdqxpxgouc(int var1, boolean var2) {
      int var3 = var1 & ~this.bmbwwxftairjzoazbps;
      this.bmbwwxftairjzoazbps = var1;
      return var2 ? var3 : 0;
   }

   public bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bpqjauxnumfjeemlgor() {
      return this.bparzzlzczclacdpias;
   }

   public bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv bqikqhkxfujiytohack() {
      return this.bdbtucfxqhkhndmlbhd;
   }

   public void bsxubcxqdnuuobulofm(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var1) {
      if (bdejksrmwayuyclfdun.bfxqezogxjgsojjjzvw(var1)) {
         this.bdbtucfxqhkhndmlbhd = var1;
      }
   }

   public void bmysfpsiojptucrpjfk() {
      this.bdbtucfxqhkhndmlbhd = null;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bparzzlzczclacdpias = null;
      this.bdbtucfxqhkhndmlbhd = null;
      this.bmbwwxftairjzoazbps = 0;
   }

   public static double bkctflqpmnptkckehdv(bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var0, bjkmskpllaomkbxbxin.bkctflqpmnptkckehdv var1) {
      return Math.hypot(Math.hypot(var1.x() - var0.x(), var1.z() - var0.z()), var1.y() - var0.y());
   }
}
