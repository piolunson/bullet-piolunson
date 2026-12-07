package com.bulletclient.client.util;

public final class bcudvbdttacvnqiwvuu {
   private bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw bctcqlyedhibzqlggqr = bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.IDLE;
   private bvophianfmxfommakaa.bfxqezogxjgsojjjzvw bofkyhhesealcltajkn;
   private bvophianfmxfommakaa.benumylyzzmtucdkghr bldwcudarsjdricntpk;
   private long bezclqsdnwmsziuesyr = -1L;
   private long bjfpwuxzqvxovrvogsm;
   private long bulsejbxhpuseobdxnm = -1L;
   private int bsutzrurtcocubptkxt = Integer.MIN_VALUE;
   private int bdwufdavfotlssnnkty;
   private int bjcbquftbvvaqavpwol = 200;
   private int bxiephmylkttasrqzxe = 40;
   private boolean bwvacozfrwchouqtmog;
   private String bnfiksxhvqhbkefhdec = "Ready";

   public bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw bpjqkacucsxruntovfh() {
      return this.bctcqlyedhibzqlggqr;
   }

   public boolean active() {
      return this.bctcqlyedhibzqlggqr != bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.IDLE;
   }

   public String status() {
      return this.bnfiksxhvqhbkefhdec;
   }

   public bvophianfmxfommakaa.benumylyzzmtucdkghr bixxkxwnuxprqngbpwr() {
      return this.bldwcudarsjdricntpk;
   }

   public bvophianfmxfommakaa.bfxqezogxjgsojjjzvw bgjnpngkwgalulnjtgr() {
      return this.bofkyhhesealcltajkn;
   }

   public void bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1, int var2, int var3) {
      if (this.active()) {
         this.bkctflqpmnptkckehdv(var1, "Restarted", false);
      }

      this.bjcbquftbvvaqavpwol = Math.max(1, var2);
      this.bxiephmylkttasrqzxe = Math.max(1, var3);
      this.bofkyhhesealcltajkn = var1.scene();
      this.bdwufdavfotlssnnkty = var1.tick();
      this.bsutzrurtcocubptkxt = Integer.MIN_VALUE;
      this.bctcqlyedhibzqlggqr = bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.PLANNING;
      this.bnfiksxhvqhbkefhdec = "Selecting an enemy surround";
      if (this.bofkyhhesealcltajkn == null || !this.bofkyhhesealcltajkn.valid() || !var1.bvrcznpiujwslxwchru()) {
         this.bkctflqpmnptkckehdv(var1, "Another job owns the controls or no world is available", false, false);
      }
   }

   public void bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1) {
      if (this.active() && var1.tick() != this.bsutzrurtcocubptkxt) {
         int var2 = var1.tick();
         if (this.bsutzrurtcocubptkxt != Integer.MIN_VALUE && var2 < this.bsutzrurtcocubptkxt) {
            this.bkctflqpmnptkckehdv(var1, "Client tick moved backwards", false, true);
         } else {
            this.bsutzrurtcocubptkxt = var2;
            if (!this.bofkyhhesealcltajkn.same(var1.scene())) {
               this.bkctflqpmnptkckehdv(var1, "Session or dimension changed", false, false);
            } else {
               String var3 = var1.bqyiorbjvhwpgkckwia();
               if (var3 != null) {
                  this.bkctflqpmnptkckehdv(var1, var3, false, true);
               } else {
                  if (this.bctcqlyedhibzqlggqr == bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.PLANNING) {
                     if ((long)var2 - this.bdwufdavfotlssnnkty > this.bjcbquftbvvaqavpwol) {
                        this.bkctflqpmnptkckehdv(var1, "Target selection took too long", false, true);
                        return;
                     }

                     bcudvbdttacvnqiwvuu.bfxqezogxjgsojjjzvw var4 = var1.bdqehyteanpcfyankqz();
                     if (!var4.done) {
                        this.bnfiksxhvqhbkefhdec = var4.reason;
                        return;
                     }

                     if (var4.plan == null || !var4.plan.valid()) {
                        this.bkctflqpmnptkckehdv(var1, var4.reason, false, true);
                        return;
                     }

                     this.bldwcudarsjdricntpk = var4.plan;
                     this.bezclqsdnwmsziuesyr = var1.bfxqezogxjgsojjjzvw(this.bldwcudarsjdricntpk);
                     this.bjfpwuxzqvxovrvogsm = var2;
                     this.bwvacozfrwchouqtmog = false;
                     this.bulsejbxhpuseobdxnm = -1L;
                     if (this.bezclqsdnwmsziuesyr < 0L) {
                        this.bkctflqpmnptkckehdv(var1, "Block confirmation watcher is unavailable", false, true);
                        return;
                     }

                     this.bctcqlyedhibzqlggqr = bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.PREPARING;
                  }

                  bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var7 = var1.bkctflqpmnptkckehdv(this.bldwcudarsjdricntpk, this.bezclqsdnwmsziuesyr);
                  if (this.bkctflqpmnptkckehdv(var1, var7, var2)) {
                     bcudvbdttacvnqiwvuu.bvvjsfohvxmiundfxqx var5 = var1.bvvjsfohvxmiundfxqx(this.bldwcudarsjdricntpk);
                     if (var5.readiness == bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.INVALID) {
                        this.bkctflqpmnptkckehdv(var1, var5.reason, false, true);
                     } else if (var5.readiness != bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm.READY) {
                        this.bnfiksxhvqhbkefhdec = var5.reason;
                     } else if (!this.bofkyhhesealcltajkn.same(var1.scene())) {
                        this.bkctflqpmnptkckehdv(var1, "Session changed during preparation", false, false);
                     } else {
                        var3 = var1.bqyiorbjvhwpgkckwia();
                        if (var3 != null) {
                           this.bkctflqpmnptkckehdv(var1, var3, false, true);
                        } else if (this.bkctflqpmnptkckehdv(var1, var1.bkctflqpmnptkckehdv(this.bldwcudarsjdricntpk, this.bezclqsdnwmsziuesyr), var2)) {
                           if (!var1.bkctflqpmnptkckehdv(this.bldwcudarsjdricntpk, !this.bwvacozfrwchouqtmog)) {
                              this.bkctflqpmnptkckehdv(var1, "Native mining was refused", false, true);
                           } else {
                              this.bwvacozfrwchouqtmog = true;
                              this.bctcqlyedhibzqlggqr = bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.MINING;
                              this.bnfiksxhvqhbkefhdec = "Mining the selected block";
                              this.bkctflqpmnptkckehdv(var1, var1.bkctflqpmnptkckehdv(this.bldwcudarsjdricntpk, this.bezclqsdnwmsziuesyr), var2);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1, bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr var2, int var3) {
      if (!var2.targetValid) {
         this.bkctflqpmnptkckehdv(var1, "Target left the hole or changed identity", false, true);
         return false;
      } else if (!var2.loaded) {
         this.bkctflqpmnptkckehdv(var1, "Target chunk is unavailable", false, true);
         return false;
      } else if (var3 - this.bjfpwuxzqvxovrvogsm > this.bjcbquftbvvaqavpwol) {
         this.bkctflqpmnptkckehdv(var1, "Gave up; native mining took too long", false, true);
         return false;
      } else if (var2.localOpen) {
         if (!this.bwvacozfrwchouqtmog) {
            this.bkctflqpmnptkckehdv(var1, "Target block was already open; no mining needed", false, true);
            return false;
         } else if (var2.receivedOpen) {
            this.bkctflqpmnptkckehdv(var1, "Surround opening confirmed", true, true);
            return false;
         } else {
            if (this.bulsejbxhpuseobdxnm < 0L) {
               this.bulsejbxhpuseobdxnm = var3;
            }

            this.bctcqlyedhibzqlggqr = bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.CONFIRMING;
            this.bnfiksxhvqhbkefhdec = "Waiting for received block confirmation";
            if (var3 - this.bulsejbxhpuseobdxnm > this.bxiephmylkttasrqzxe) {
               this.bkctflqpmnptkckehdv(var1, "No received opening confirmation; toggle to retry", false, true);
            }

            return false;
         }
      } else if (this.bulsejbxhpuseobdxnm >= 0L) {
         this.bkctflqpmnptkckehdv(var1, "Predicted opening was corrected; toggle to retry", false, true);
         return false;
      } else if (var2.receivedOpen) {
         this.bkctflqpmnptkckehdv(var1, "Block changed after a received opening", false, true);
         return false;
      } else if (!var2.sameBlock) {
         this.bkctflqpmnptkckehdv(var1, "Target block changed while mining", false, true);
         return false;
      } else {
         return true;
      }
   }

   public void bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1, String var2, boolean var3) {
      if (this.active()) {
         this.bkctflqpmnptkckehdv(var1, var2, false, var3);
      }
   }

   private void bkctflqpmnptkckehdv(bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv var1, String var2, boolean var3, boolean var4) {
      bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var5 = this.bofkyhhesealcltajkn;
      bvophianfmxfommakaa.benumylyzzmtucdkghr var6 = this.bldwcudarsjdricntpk;
      long var7 = this.bezclqsdnwmsziuesyr;
      this.bctcqlyedhibzqlggqr = bcudvbdttacvnqiwvuu.bgwhwihbukxgcmfkmlw.IDLE;
      this.bofkyhhesealcltajkn = null;
      this.bldwcudarsjdricntpk = null;
      this.bezclqsdnwmsziuesyr = -1L;
      this.bulsejbxhpuseobdxnm = -1L;
      this.bwvacozfrwchouqtmog = false;
      this.bnfiksxhvqhbkefhdec = var2 != null && !var2.isBlank() ? var2 : "Stopped";

      try {
         var1.bkctflqpmnptkckehdv(var5, var6, var7, var4);
      } finally {
         var1.benumylyzzmtucdkghr(this.bnfiksxhvqhbkefhdec, var3);
      }
   }

   public record benumylyzzmtucdkghr(boolean targetValid, boolean loaded, boolean localOpen, boolean receivedOpen, boolean receivedAny, boolean sameBlock) {
   }

   public record bfxqezogxjgsojjjzvw(boolean done, bvophianfmxfommakaa.benumylyzzmtucdkghr plan, String reason) {
   }

   public static enum bgwhwihbukxgcmfkmlw {
      IDLE,
      PLANNING,
      PREPARING,
      MINING,
      CONFIRMING;
   }

   public interface bkctflqpmnptkckehdv {
      bvophianfmxfommakaa.bfxqezogxjgsojjjzvw scene();

      int tick();

      boolean bvrcznpiujwslxwchru();

      String bqyiorbjvhwpgkckwia();

      bcudvbdttacvnqiwvuu.bfxqezogxjgsojjjzvw bdqehyteanpcfyankqz();

      long bfxqezogxjgsojjjzvw(bvophianfmxfommakaa.benumylyzzmtucdkghr var1);

      bcudvbdttacvnqiwvuu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bvophianfmxfommakaa.benumylyzzmtucdkghr var1, long var2);

      bcudvbdttacvnqiwvuu.bvvjsfohvxmiundfxqx bvvjsfohvxmiundfxqx(bvophianfmxfommakaa.benumylyzzmtucdkghr var1);

      boolean bkctflqpmnptkckehdv(bvophianfmxfommakaa.benumylyzzmtucdkghr var1, boolean var2);

      void bkctflqpmnptkckehdv(bvophianfmxfommakaa.bfxqezogxjgsojjjzvw var1, bvophianfmxfommakaa.benumylyzzmtucdkghr var2, long var3, boolean var5);

      void benumylyzzmtucdkghr(String var1, boolean var2);
   }

   public static enum bsxubcxqdnuuobulofm {
      WAITING,
      READY,
      INVALID;
   }

   public record bvvjsfohvxmiundfxqx(bcudvbdttacvnqiwvuu.bsxubcxqdnuuobulofm readiness, String reason) {
   }
}
