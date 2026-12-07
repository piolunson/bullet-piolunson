package com.bulletclient.client.ui.component;

public final class benumylyzzmtucdkghr {
   private long bfowkegktdtmndddctc;
   private long bpwzdcruzbvwmflizif;
   private boolean bzkstwxwvmfnbzwwxya;
   private boolean bbqlidjfinmgdhtzjbm;
   private boolean bmofuwzphicnncpuhfy;
   private double bpugbfdbyrbhzohpmnh;

   public double bkctflqpmnptkckehdv(long var1, long var3, double var5) {
      if (this.bzkstwxwvmfnbzwwxya && this.bfowkegktdtmndddctc == var3) {
         long var7 = var1 - this.bpwzdcruzbvwmflizif;
         this.bpwzdcruzbvwmflizif = var1;
         if (!this.bbqlidjfinmgdhtzjbm && !this.bmofuwzphicnncpuhfy && var7 > 0L) {
            double var9 = Math.min(0.1, var7 / 1.0E9);
            double var11 = Double.isFinite(var5) ? Math.clamp(var5, 1.0, 20.0) : 6.0;
            this.bpugbfdbyrbhzohpmnh = (this.bpugbfdbyrbhzohpmnh + var9 / (var11 * 0.05)) % 1.0;
         }

         return this.bpugbfdbyrbhzohpmnh;
      } else {
         if (!this.bzkstwxwvmfnbzwwxya || !this.bbqlidjfinmgdhtzjbm) {
            this.bpugbfdbyrbhzohpmnh = 0.0;
         }

         this.bzkstwxwvmfnbzwwxya = true;
         this.bfowkegktdtmndddctc = var3;
         this.bpwzdcruzbvwmflizif = var1;
         this.bmofuwzphicnncpuhfy = false;
         return this.bpugbfdbyrbhzohpmnh;
      }
   }

   public void bskzrjfcvtzugwlbewp(long var1) {
      this.bbqlidjfinmgdhtzjbm = !this.bbqlidjfinmgdhtzjbm;
      this.bmofuwzphicnncpuhfy = false;
      this.bpwzdcruzbvwmflizif = var1;
   }

   public void bpsbszsfilaibrjmqxe(long var1) {
      this.bpugbfdbyrbhzohpmnh = 0.0;
      this.bpwzdcruzbvwmflizif = var1;
      this.bmofuwzphicnncpuhfy = false;
   }

   public void bkctflqpmnptkckehdv(double var1, long var3) {
      this.bpugbfdbyrbhzohpmnh = Double.isFinite(var1) ? Math.clamp(var1, 0.0, 1.0) : 0.0;
      this.bbqlidjfinmgdhtzjbm = true;
      this.bmofuwzphicnncpuhfy = true;
      this.bpwzdcruzbvwmflizif = var3;
   }

   public void bekojfbgwtaepmklxhk() {
      this.bmofuwzphicnncpuhfy = false;
   }

   public boolean brdqdypabyyvhnnchsf() {
      return this.bbqlidjfinmgdhtzjbm;
   }

   public boolean bpkhrvsgfxtouajpguu() {
      return this.bmofuwzphicnncpuhfy;
   }

   public double phase() {
      return this.bpugbfdbyrbhzohpmnh;
   }
}
