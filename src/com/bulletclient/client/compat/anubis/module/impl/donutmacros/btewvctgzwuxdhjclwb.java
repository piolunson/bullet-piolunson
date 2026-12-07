package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class btewvctgzwuxdhjclwb {
   private static final int bcfuqhvojngbaaesxre = 9;
   private static final long bwaomrzvmchinwelbft = 3000L;
   final bvvjsfohvxmiundfxqx bwuobihozjoggitclih;
   final btktsyzjpevueiiqpxe bhlbjwbsffigvldrbic;
   final bvgzgwrclrwtmyyzdmz bnmjftcrgjwclpvhfyc;
   final bxncoqjatpdqxpxgouc byudropmznhzihcmxjt;
   final bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bfxgrfjpqthfzwfmwxj;
   private final bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx bzcgqmklwfcuxwwhrfq;
   private final List<bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx> bgolqzmnimxmyfggbns;
   private final bhxqotgssmnhsolyerz bkjwewaphxamcjcnghe;
   private final int[] blyqfgpztbefzixauic = new int[]{0};
   private boolean bspmfqgmspmbgjdultg;
   volatile long bkdporegnfjkznfmbuu;

   btewvctgzwuxdhjclwb(bdyoawrbljahdmcyqqi var1, btktsyzjpevueiiqpxe var2, bxncoqjatpdqxpxgouc var3, bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var4, String var5) {
      this.bwuobihozjoggitclih = new bvvjsfohvxmiundfxqx(var1, var2, var4, var5);
      this.bhlbjwbsffigvldrbic = var2;
      this.bnmjftcrgjwclpvhfyc = this.bwuobihozjoggitclih.bceshbgawqaxmizvrdy;
      this.byudropmznhzihcmxjt = var3;
      this.bfxgrfjpqthfzwfmwxj = var4;
      this.bzcgqmklwfcuxwwhrfq = new bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx(var3, false);
      this.bgolqzmnimxmyfggbns = List.of(this.bzcgqmklwfcuxwwhrfq);
      this.bkjwewaphxamcjcnghe = new bhxqotgssmnhsolyerz(this);
   }

   void benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      this.bwuobihozjoggitclih.benumylyzzmtucdkghr(var1);
   }

   boolean bqwldmlztkweodsmmvg() {
      return this.bwuobihozjoggitclih.bfxqezogxjgsojjjzvw(this.byudropmznhzihcmxjt);
   }

   long bdleevxvshvexibubff() {
      return this.bzcgqmklwfcuxwwhrfq.bsbkrnouqymfxuvyujk;
   }

   void run() {
      this.benumylyzzmtucdkghr(
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
            .bgwhwihbukxgcmfkmlw("Selling ")
            .brtrqdjaojhkiehriqq(this.byudropmznhzihcmxjt.describe())
            .bgwhwihbukxgcmfkmlw(this.byudropmznhzihcmxjt.restock() ? ", restocking with orders." : ".")
      );

      try {
         this.bnmjftcrgjwclpvhfyc.bjsgadaoxdgypzjgjtj();
         if (this.bwuobihozjoggitclih.bfxqezogxjgsojjjzvw(this.bgolqzmnimxmyfggbns)) {
            this.blyqfgpztbefzixauic[0] = this.bzcgqmklwfcuxwwhrfq.bagcqakzyzyuhkdqlkv;
         }
      } catch (btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var3) {
         throw var3;
      } catch (RuntimeException var4) {
         this.bnmjftcrgjwclpvhfyc.bjsgadaoxdgypzjgjtj();
      }

      while (true) {
         this.bhlbjwbsffigvldrbic.bxrkehpoffnnhtwvapd();

         try {
            this.bttayomqqdisfawluxa();
         } catch (btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv var5) {
            throw var5;
         } catch (RuntimeException var6) {
            String var2 = var6.getMessage() == null ? var6.getClass().getSimpleName() : var6.getMessage();
            this.benumylyzzmtucdkghr(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh(var2)
                  .bgwhwihbukxgcmfkmlw(", trying again.")
            );
            this.bhlbjwbsffigvldrbic.bxrkehpoffnnhtwvapd();
            this.bnmjftcrgjwclpvhfyc.bjsgadaoxdgypzjgjtj();
            this.bhlbjwbsffigvldrbic.bupjcdexpmkvgzzrtxp(3000L);
         }
      }
   }

   private void bttayomqqdisfawluxa() {
      if (!this.bwuobihozjoggitclih.bcejmfqorgdenoemocy()) {
         this.bhlbjwbsffigvldrbic.bupjcdexpmkvgzzrtxp(2000L);
      } else {
         this.bwuobihozjoggitclih.bngkmnybykltjerwmep();
         this.bwuobihozjoggitclih.bkctflqpmnptkckehdv(this.bzcgqmklwfcuxwwhrfq);
         this.blyqfgpztbefzixauic[0] = this.bzcgqmklwfcuxwwhrfq.bagcqakzyzyuhkdqlkv;
         if (this.bzcgqmklwfcuxwwhrfq.bsbkrnouqymfxuvyujk <= 0L) {
            this.bhlbjwbsffigvldrbic.bupjcdexpmkvgzzrtxp(Math.min(5000L, this.bfxgrfjpqthfzwfmwxj.priceCheckMs()));
         } else {
            int var2 = this.bwuobihozjoggitclih.benumylyzzmtucdkghr(this.byudropmznhzihcmxjt);
            if (var2 < this.bfxgrfjpqthfzwfmwxj.perListing()
               && this.byudropmznhzihcmxjt.restock()
               && this.blyqfgpztbefzixauic[0] < this.bfxgrfjpqthfzwfmwxj.maxListings()
               && this.bkjwewaphxamcjcnghe.bbcajhubpjjjivgrnqs()) {
               var2 = this.bwuobihozjoggitclih.benumylyzzmtucdkghr(this.byudropmznhzihcmxjt);
            }

            if (var2 >= this.bfxgrfjpqthfzwfmwxj.perListing()) {
               int var3 = this.bfxgrfjpqthfzwfmwxj.maxListings() - this.blyqfgpztbefzixauic[0];
               if (var3 <= 0) {
                  if (!this.bspmfqgmspmbgjdultg) {
                     this.benumylyzzmtucdkghr(
                        com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                           .bgwhwihbukxgcmfkmlw("AH full (")
                           .bgwhwihbukxgcmfkmlw(this.blyqfgpztbefzixauic[0] + "/" + this.bfxgrfjpqthfzwfmwxj.maxListings())
                           .bgwhwihbukxgcmfkmlw("), waiting for sales.")
                     );
                  }

                  this.bspmfqgmspmbgjdultg = true;
               } else {
                  this.bspmfqgmspmbgjdultg = false;
                  int var4 = this.bwuobihozjoggitclih
                     .bkctflqpmnptkckehdv(
                        this.bzcgqmklwfcuxwwhrfq, Math.min(Math.min(var2 / this.bfxgrfjpqthfzwfmwxj.perListing(), var3), 9), this.blyqfgpztbefzixauic
                     );
                  if (var4 > 0
                     && this.bwuobihozjoggitclih.benumylyzzmtucdkghr(this.byudropmznhzihcmxjt) >= this.bfxgrfjpqthfzwfmwxj.perListing()
                     && this.blyqfgpztbefzixauic[0] < this.bfxgrfjpqthfzwfmwxj.maxListings()) {
                     this.bhlbjwbsffigvldrbic.bupjcdexpmkvgzzrtxp(500L);
                     return;
                  }
               }
            }

            this.bwuobihozjoggitclih.bblkobqyldmotsdsxjm();
            if (this.bwuobihozjoggitclih.bfxqezogxjgsojjjzvw(this.bgolqzmnimxmyfggbns)) {
               this.blyqfgpztbefzixauic[0] = this.bzcgqmklwfcuxwwhrfq.bagcqakzyzyuhkdqlkv;
            }

            int var1;
            if ((var1 = this.bwuobihozjoggitclih.benumylyzzmtucdkghr(this.byudropmznhzihcmxjt)) < this.bfxgrfjpqthfzwfmwxj.perListing()
               || this.blyqfgpztbefzixauic[0] >= this.bfxgrfjpqthfzwfmwxj.maxListings()) {
               if (var1 < this.bfxgrfjpqthfzwfmwxj.perListing()
                  && this.byudropmznhzihcmxjt.restock()
                  && this.blyqfgpztbefzixauic[0] < this.bfxgrfjpqthfzwfmwxj.maxListings()) {
                  this.bkjwewaphxamcjcnghe.bbcajhubpjjjivgrnqs();
               }
            }
         }
      }
   }

   void batqmzqcbmuzfjtbnmu(String var1) {
      String var2 = bduerghvnfxovuowvek.normalize(var1);
      if (!var2.isEmpty()) {
         if (var2.startsWith("you ordered")) {
            this.bkdporegnfjkznfmbuu = System.currentTimeMillis();
         }

         this.bwuobihozjoggitclih.bkctflqpmnptkckehdv(var2, this.bgolqzmnimxmyfggbns);
      }
   }

   String bzjtgsqmhfsoakmwffy() {
      return bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx(this.bgolqzmnimxmyfggbns);
   }
}
