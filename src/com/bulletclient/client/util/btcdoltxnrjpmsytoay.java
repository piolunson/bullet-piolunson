package com.bulletclient.client.util;

public final class btcdoltxnrjpmsytoay {
   private static final long bmpczwqsqzlzpkqddtl = 350000000L;
   private boolean bmqfxjyfuezwjlklumi;
   private boolean bzyxxmdhdcaamzvolqn;
   private long bcrzadgouchhqtraaiq;
   private boolean bxcravakrbaxohggcja;
   private boolean bsvyvsndkldnxipismk;

   public void bidiszzbbfpxgtknvea(long var1) {
      if (!this.bmqfxjyfuezwjlklumi) {
         this.bmqfxjyfuezwjlklumi = true;
         if (this.bzyxxmdhdcaamzvolqn && var1 >= this.bcrzadgouchhqtraaiq && var1 - this.bcrzadgouchhqtraaiq <= 350000000L) {
            this.bxcravakrbaxohggcja = true;
            this.bzyxxmdhdcaamzvolqn = false;
         } else {
            this.bcrzadgouchhqtraaiq = var1;
            this.bzyxxmdhdcaamzvolqn = true;
         }
      }
   }

   public void bekojfbgwtaepmklxhk() {
      this.bmqfxjyfuezwjlklumi = false;
   }

   public boolean bsfixfdysipspgxlaye() {
      return this.bxcravakrbaxohggcja;
   }

   public boolean bdlydnnwswcginrljsp(boolean var1) {
      return this.bxcravakrbaxohggcja && !this.bmqfxjyfuezwjlklumi && !var1;
   }

   public String bzjhmpdrombonyfvtob() {
      return this.bxcravakrbaxohggcja ? (this.bmqfxjyfuezwjlklumi ? "waiting_release" : "queued") : (this.bsvyvsndkldnxipismk ? "chosen" : "idle");
   }

   public boolean bsayrydysfjdwsgopvj() {
      boolean var1 = this.bxcravakrbaxohggcja;
      this.bxcravakrbaxohggcja = false;
      return var1;
   }

   public void bbikkbntqomfusybifg() {
      this.bsvyvsndkldnxipismk = true;
   }

   public boolean bpcvvsejkphmhqtohzz() {
      return this.bxcravakrbaxohggcja || this.bsvyvsndkldnxipismk;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bmqfxjyfuezwjlklumi = false;
      this.bzyxxmdhdcaamzvolqn = false;
      this.bcrzadgouchhqtraaiq = 0L;
      this.bxcravakrbaxohggcja = false;
      this.bsvyvsndkldnxipismk = false;
   }
}
