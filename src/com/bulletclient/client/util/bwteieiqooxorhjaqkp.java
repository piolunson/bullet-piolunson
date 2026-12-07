package com.bulletclient.client.util;

public final class bwteieiqooxorhjaqkp {
   private bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.IDLE;
   private int brtmmgvwqpojmmjvyka;
   private int bjqhygwdypltzfpgfrd = -1;
   private int bsvcjjsopitwziymlbp = -1;
   private int bbcomssjgeonbokinep = -1;
   private int bvpexygjzhfhjflsjta = -1;

   public bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv bzwkmsbctmswmygrkat() {
      return this.bszcfofpkkccykmeyzf;
   }

   public int bwghwelqtsccihxuthz() {
      return this.bjqhygwdypltzfpgfrd;
   }

   public boolean bbgjebozcuzgkmsecbg() {
      return this.bsvcjjsopitwziymlbp >= 0;
   }

   public boolean bupygvyzoqrnereiahd() {
      return this.bjqhygwdypltzfpgfrd >= 0 || this.bsvcjjsopitwziymlbp >= 0;
   }

   public boolean bwlkxycgpojgweyueds() {
      return this.bbcomssjgeonbokinep >= 0;
   }

   public void bxrckdzvfxmnzjlcypm(int var1) {
      this.bupjcdexpmkvgzzrtxp();
      this.brtmmgvwqpojmmjvyka = var1;
      this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.SELECTED;
   }

   public void bhapaoucoksdlnuxexu(int var1) {
      this.bupjcdexpmkvgzzrtxp();
      this.brtmmgvwqpojmmjvyka = var1;
      this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING;
   }

   public boolean bxhvplmueeyximfgwwl(int var1) {
      return this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.SELECTED && var1 > this.brtmmgvwqpojmmjvyka;
   }

   public void bevvifzksdojbjnjvcy() {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.SELECTED) {
         this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING;
      }
   }

   public void bqzgxoombcalwexoifg(int var1) {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING && this.bjqhygwdypltzfpgfrd < 0 && var1 >= this.brtmmgvwqpojmmjvyka) {
         this.bjqhygwdypltzfpgfrd = var1;
      }
   }

   public void bvaostvfijgvljikbyh(int var1) {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
         && this.bjqhygwdypltzfpgfrd >= 0
         && var1 >= this.bjqhygwdypltzfpgfrd
         && var1 - this.bjqhygwdypltzfpgfrd <= 8) {
         this.bsvcjjsopitwziymlbp = var1;
      }
   }

   public void bshxgnxuijttnwgyqct(int var1) {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING
         && var1 >= this.brtmmgvwqpojmmjvyka
         && !this.bbommqicrrgcgiwqodo(var1)
         && this.bsvcjjsopitwziymlbp < 0) {
         this.bsvcjjsopitwziymlbp = var1;
      }
   }

   public void bficlnrxisjppaayhil(int var1) {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING && this.bjqhygwdypltzfpgfrd >= 0 && var1 >= this.bjqhygwdypltzfpgfrd) {
         this.bbcomssjgeonbokinep = var1;
      }
   }

   public boolean bkctflqpmnptkckehdv(int var1, boolean var2, int var3) {
      if (this.bszcfofpkkccykmeyzf != bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING) {
         return false;
      } else {
         return this.bsvcjjsopitwziymlbp >= 0
            ? var1 >= this.bsvcjjsopitwziymlbp
            : this.bjqhygwdypltzfpgfrd >= 0 && var1 >= this.bjqhygwdypltzfpgfrd && !var2 && var1 - this.bjqhygwdypltzfpgfrd >= Math.max(0, var3);
      }
   }

   public void bhoxsfmfzgalrtsyaxx(int var1) {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CHARGING) {
         this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.RELEASED;
         this.bvpexygjzhfhjflsjta = var1;
      }
   }

   public boolean bkorconfpjkjvhhvzwi(int var1) {
      return this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.RELEASED && var1 >= this.bvpexygjzhfhjflsjta;
   }

   public void bkdugaxewkiogvvvbsz() {
      if (this.bszcfofpkkccykmeyzf == bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.RELEASED) {
         this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.TRANSFERRED;
      }
   }

   public void bqkygwxqiuclgvfqitn() {
      if (this.bszcfofpkkccykmeyzf != bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.IDLE) {
         this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.CANCELLED;
      }
   }

   public boolean bbommqicrrgcgiwqodo(int var1) {
      return this.bszcfofpkkccykmeyzf != bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.IDLE
         && (var1 < this.brtmmgvwqpojmmjvyka || var1 - this.brtmmgvwqpojmmjvyka > 60);
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bszcfofpkkccykmeyzf = bwteieiqooxorhjaqkp.bkctflqpmnptkckehdv.IDLE;
      this.brtmmgvwqpojmmjvyka = 0;
      this.bjqhygwdypltzfpgfrd = this.bsvcjjsopitwziymlbp = this.bbcomssjgeonbokinep = this.bvpexygjzhfhjflsjta = -1;
   }

   public static enum bkctflqpmnptkckehdv {
      IDLE,
      SELECTED,
      CHARGING,
      RELEASED,
      TRANSFERRED,
      CANCELLED;
   }
}
