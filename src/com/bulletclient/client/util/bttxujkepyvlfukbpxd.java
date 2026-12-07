package com.bulletclient.client.util;

public final class bttxujkepyvlfukbpxd {
   private boolean bkeanhasjizlgtbmwng;
   private boolean badcdircyglyzqvufpl;
   private long tick;
   private long bccztuibpjajaflbsok;
   private long bskgvdjodgmmftfdbgt;
   private long bsvvzyjvunongbmpxkj;
   private long bgibpqcgkywrmbwqjyn;
   private long baesjmqqiifrusliyjh;
   private long bpsvmyiixqxwpnlxprm;
   private long buvlthkzbuoeksncekr;
   private long bctrqklouawwiematgs;
   private boolean bwhvdbzofykktfqjlji;
   private boolean bljoqssvkvsjwrwqjvk;

   public void bxhalziuoxdqhqptgba(boolean var1) {
      this.badcdircyglyzqvufpl = var1;
   }

   public void blklinadntqrwjehngz(boolean var1) {
      this.bkeanhasjizlgtbmwng = var1;
   }

   public void bvkwmhzeisgjkjysjrl(boolean var1) {
      this.bljoqssvkvsjwrwqjvk = var1;
   }

   public void bingoawajalzltdsqjq() {
      this.tick++;
      this.bgibpqcgkywrmbwqjyn += 50L;
   }

   public void boayzxcusktlahhgnck(long var1) {
      this.tick++;
      this.bvzncaqippgtpxglfhg(var1);
   }

   public void bvzncaqippgtpxglfhg(long var1) {
      if (!this.bwhvdbzofykktfqjlji) {
         this.bctrqklouawwiematgs = var1;
         this.bwhvdbzofykktfqjlji = true;
      } else if (var1 >= this.bctrqklouawwiematgs) {
         this.bgibpqcgkywrmbwqjyn = this.bgibpqcgkywrmbwqjyn + (var1 - this.bctrqklouawwiematgs);
         this.bctrqklouawwiematgs = var1;
      }
   }

   public boolean bjssccljqtfwbjrlwau() {
      return this.tick >= this.bccztuibpjajaflbsok
         && this.tick >= this.bskgvdjodgmmftfdbgt
         && this.bgibpqcgkywrmbwqjyn >= this.baesjmqqiifrusliyjh
         && this.bgibpqcgkywrmbwqjyn >= this.bpsvmyiixqxwpnlxprm;
   }

   public boolean bhgxdlwsjsohrvygakp() {
      return this.tick >= this.bccztuibpjajaflbsok
         && this.tick >= this.bsvvzyjvunongbmpxkj
         && this.bgibpqcgkywrmbwqjyn >= this.baesjmqqiifrusliyjh
         && this.bgibpqcgkywrmbwqjyn >= this.buvlthkzbuoeksncekr;
   }

   public int bsxubcxqdnuuobulofm(int var1, boolean var2, boolean var3) {
      return !var2 && !var3 && this.bhgxdlwsjsohrvygakp() ? var1 + 1 : var1;
   }

   public void bhobugchdsaaunxcako(int var1, int var2) {
      this.bsyjzzrshnzueruampu(var1);
      int var3 = Math.max(this.bljoqssvkvsjwrwqjvk ? 250 : 0, var2);
      this.bskgvdjodgmmftfdbgt = this.tick + bfbenhihafsiwflicnp(var3);
      this.bpsvmyiixqxwpnlxprm = this.bgibpqcgkywrmbwqjyn + Math.max(0, var3);
   }

   public void boywqhgueiwfaisthrc(int var1, int var2, int var3) {
      this.bhobugchdsaaunxcako(var1, var2);
      int var4 = Math.max(this.bljoqssvkvsjwrwqjvk ? 150 : 0, var3);
      this.bsvvzyjvunongbmpxkj = this.tick + bfbenhihafsiwflicnp(var4);
      this.buvlthkzbuoeksncekr = this.bgibpqcgkywrmbwqjyn + Math.max(0, var4);
   }

   public boolean bkctflqpmnptkckehdv(boolean var1, int var2, int var3, int var4) {
      if (!var1) {
         return false;
      } else {
         this.boywqhgueiwfaisthrc(var2, var3, var4);
         return true;
      }
   }

   public void brhuhhrnfmdkbcfahft(int var1) {
      this.bsyjzzrshnzueruampu(var1);
   }

   public void bvwqtmkmqruaandthwk(int var1) {
      int var2 = Math.max(this.bljoqssvkvsjwrwqjvk ? 150 : 0, var1);
      this.bsvvzyjvunongbmpxkj = Math.max(this.bsvvzyjvunongbmpxkj, this.tick + bfbenhihafsiwflicnp(var2));
      this.buvlthkzbuoeksncekr = Math.max(this.buvlthkzbuoeksncekr, this.bgibpqcgkywrmbwqjyn + Math.max(0, var2));
   }

   private void bsyjzzrshnzueruampu(int var1) {
      if (this.badcdircyglyzqvufpl) {
         this.bccztuibpjajaflbsok = this.tick + 1L;
         this.baesjmqqiifrusliyjh = this.bgibpqcgkywrmbwqjyn + Math.max(0, var1);
      } else if (this.bkeanhasjizlgtbmwng && var1 == 0) {
         this.bccztuibpjajaflbsok = this.tick + 1L;
         this.baesjmqqiifrusliyjh = this.bgibpqcgkywrmbwqjyn;
      } else {
         long var2 = Math.max(this.bljoqssvkvsjwrwqjvk ? 1 : 0, var1) + 1L;
         this.bccztuibpjajaflbsok = this.tick + var2;
         this.baesjmqqiifrusliyjh = this.bgibpqcgkywrmbwqjyn + var2 * 50L;
      }
   }

   private static long bfbenhihafsiwflicnp(int var0) {
      return (Math.max(0L, var0) + 49L) / 50L;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.tick = this.bccztuibpjajaflbsok = this.bskgvdjodgmmftfdbgt = this.bsvvzyjvunongbmpxkj = 0L;
      this.bgibpqcgkywrmbwqjyn = this.baesjmqqiifrusliyjh = this.bpsvmyiixqxwpnlxprm = this.buvlthkzbuoeksncekr = this.bctrqklouawwiematgs = 0L;
      this.bwhvdbzofykktfqjlji = false;
   }
}
