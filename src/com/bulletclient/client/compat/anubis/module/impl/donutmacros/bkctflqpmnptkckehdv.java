package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class bkctflqpmnptkckehdv {
   private static final int bryrhwnrjyciyljqfqb = 9;
   private static final long bajokeoqjahhbsxurqe = 3000L;
   private final bvvjsfohvxmiundfxqx bjabjsvpifxsuivbkzq;
   private final btktsyzjpevueiiqpxe bdzzsdelnrxpmwxmmmu;
   private final bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv biqfthtworrceqtofua;
   private final List<bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx> bewdjcrnvacfjnhmgbi;
   private final int[] bdkvztpzvprgqmrojlt = new int[]{0};
   private boolean bspmfqgmspmbgjdultg;
   private boolean blsagclgmzaezhezdfp;

   bkctflqpmnptkckehdv(
      benumylyzzmtucdkghr var1,
      btktsyzjpevueiiqpxe var2,
      List<bxncoqjatpdqxpxgouc> var3,
      boolean var4,
      bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var5,
      String var6
   ) {
      this.bjabjsvpifxsuivbkzq = new bvvjsfohvxmiundfxqx(var1, var2, var5, var6);
      this.bdzzsdelnrxpmwxmmmu = var2;
      this.biqfthtworrceqtofua = var5;
      ArrayList var7 = new ArrayList();

      for (bxncoqjatpdqxpxgouc var9 : var3) {
         var7.add(new bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx(var9, var4));
      }

      this.bewdjcrnvacfjnhmgbi = List.copyOf(var7);
   }

   void run() {
      ArrayList var1 = new ArrayList();

      for (bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var3 : this.bewdjcrnvacfjnhmgbi) {
         var1.add(
            var3.bzwvwvvyszofqthnihh.displayName()
               + (var3.blxcrugrrztbyaqkyqh ? " ($" + bduerghvnfxovuowvek.bvvjsfohvxmiundfxqx(var3.bsbkrnouqymfxuvyujk) + ")" : "")
         );
      }

      this.bjabjsvpifxsuivbkzq
         .benumylyzzmtucdkghr(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Selling ")
               .brtrqdjaojhkiehriqq(String.join(", ", var1))
               .bgwhwihbukxgcmfkmlw(".")
         );

      try {
         this.bjabjsvpifxsuivbkzq.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
         if (this.bjabjsvpifxsuivbkzq.bfxqezogxjgsojjjzvw(this.bewdjcrnvacfjnhmgbi)) {
            this.bdkvztpzvprgqmrojlt[0] = this.total();
         }
      } catch (btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var4) {
         throw var4;
      } catch (RuntimeException var5) {
         this.bjabjsvpifxsuivbkzq.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
      }

      while (true) {
         this.bdzzsdelnrxpmwxmmmu.bxrkehpoffnnhtwvapd();

         try {
            this.bttayomqqdisfawluxa();
         } catch (btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var6) {
            throw var6;
         } catch (RuntimeException var7) {
            String var8 = var7.getMessage() == null ? var7.getClass().getSimpleName() : var7.getMessage();
            this.bjabjsvpifxsuivbkzq
               .benumylyzzmtucdkghr(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bssjifcbliuubueddkh(var8)
                     .bgwhwihbukxgcmfkmlw(", trying again.")
               );
            this.bdzzsdelnrxpmwxmmmu.bxrkehpoffnnhtwvapd();
            this.bjabjsvpifxsuivbkzq.bceshbgawqaxmizvrdy.bjsgadaoxdgypzjgjtj();
            this.bdzzsdelnrxpmwxmmmu.bupjcdexpmkvgzzrtxp(3000L);
         }
      }
   }

   private void bttayomqqdisfawluxa() {
      if (!this.bjabjsvpifxsuivbkzq.bcejmfqorgdenoemocy()) {
         this.bdzzsdelnrxpmwxmmmu.bupjcdexpmkvgzzrtxp(2000L);
      } else {
         this.bjabjsvpifxsuivbkzq.bngkmnybykltjerwmep();
         boolean var1 = false;
         boolean var2 = false;

         for (bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var4 : this.bewdjcrnvacfjnhmgbi) {
            this.bdzzsdelnrxpmwxmmmu.bxrkehpoffnnhtwvapd();
            int var5 = this.bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr(var4.bzwvwvvyszofqthnihh);
            if (var5 >= this.biqfthtworrceqtofua.perListing() || var4.bagcqakzyzyuhkdqlkv != 0) {
               this.bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv(var4);
               if (var4.bsbkrnouqymfxuvyujk > 0L && var5 >= this.biqfthtworrceqtofua.perListing()) {
                  var2 = true;
                  this.bdkvztpzvprgqmrojlt[0] = this.total();
                  int var6 = this.biqfthtworrceqtofua.maxListings() - this.bdkvztpzvprgqmrojlt[0];
                  if (var6 <= 0) {
                     if (!this.bspmfqgmspmbgjdultg) {
                        this.bjabjsvpifxsuivbkzq
                           .benumylyzzmtucdkghr(
                              com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                                 .bgwhwihbukxgcmfkmlw("AH full (")
                                 .bgwhwihbukxgcmfkmlw(this.bdkvztpzvprgqmrojlt[0] + "/" + this.biqfthtworrceqtofua.maxListings())
                                 .bgwhwihbukxgcmfkmlw("), waiting for sales.")
                           );
                     }

                     this.bspmfqgmspmbgjdultg = true;
                     break;
                  }

                  this.bspmfqgmspmbgjdultg = false;
                  int var7 = Math.min(Math.min(var5 / this.biqfthtworrceqtofua.perListing(), var6), 9);
                  if (this.bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv(var4, var7, this.bdkvztpzvprgqmrojlt) > 0) {
                     var1 = true;
                  }
               }
            }
         }

         if (!var2 && this.total() == 0) {
            if (!this.blsagclgmzaezhezdfp) {
               this.bjabjsvpifxsuivbkzq
                  .benumylyzzmtucdkghr(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bgwhwihbukxgcmfkmlw("Nothing to sell right now, waiting for items.")
                  );
            }

            this.blsagclgmzaezhezdfp = true;
         } else {
            this.blsagclgmzaezhezdfp = false;
         }

         if (var1 && this.total() < this.biqfthtworrceqtofua.maxListings() && this.bgzaducvwdwuxiksyav()) {
            this.bdzzsdelnrxpmwxmmmu.bupjcdexpmkvgzzrtxp(500L);
         } else {
            this.bjabjsvpifxsuivbkzq.bblkobqyldmotsdsxjm();
            if (this.bjabjsvpifxsuivbkzq.bfxqezogxjgsojjjzvw(this.bewdjcrnvacfjnhmgbi)) {
               this.bdkvztpzvprgqmrojlt[0] = this.total();
            }
         }
      }
   }

   private boolean bgzaducvwdwuxiksyav() {
      for (bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var2 : this.bewdjcrnvacfjnhmgbi) {
         if (var2.bsbkrnouqymfxuvyujk > 0L && this.bjabjsvpifxsuivbkzq.benumylyzzmtucdkghr(var2.bzwvwvvyszofqthnihh) >= this.biqfthtworrceqtofua.perListing()) {
            return true;
         }
      }

      return false;
   }

   private int total() {
      int var1 = 0;

      for (bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx var3 : this.bewdjcrnvacfjnhmgbi) {
         var1 += var3.bagcqakzyzyuhkdqlkv;
      }

      return var1;
   }

   void batqmzqcbmuzfjtbnmu(String var1) {
      String var2 = bduerghvnfxovuowvek.normalize(var1);
      if (!var2.isEmpty()) {
         this.bjabjsvpifxsuivbkzq.bkctflqpmnptkckehdv(var2, this.bewdjcrnvacfjnhmgbi);
      }
   }

   String bzjtgsqmhfsoakmwffy() {
      return bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx(this.bewdjcrnvacfjnhmgbi);
   }
}
