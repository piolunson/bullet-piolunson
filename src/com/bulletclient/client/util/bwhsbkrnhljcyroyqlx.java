package com.bulletclient.client.util;

public final class bwhsbkrnhljcyroyqlx {
   private Object beejkhbnthirspdgxeg;
   private Object bgxpzeowbdjbvlynfln;
   private boolean bzyxxmdhdcaamzvolqn;
   private boolean visible;
   private boolean bejuzdmlwjowysmpdrs;

   public void brtrqdjaojhkiehriqq(Object var1, boolean var2) {
      if (!this.bzyxxmdhdcaamzvolqn && !this.bejuzdmlwjowysmpdrs) {
         if (var1 != null && var2) {
            this.beejkhbnthirspdgxeg = var1;
            this.bgxpzeowbdjbvlynfln = var1;
            this.bzyxxmdhdcaamzvolqn = true;
         } else {
            this.bejuzdmlwjowysmpdrs = true;
         }
      }
   }

   public void bqvfnbleutdmpguxhqn(Object var1, boolean var2) {
      if (this.bzyxxmdhdcaamzvolqn && !this.bejuzdmlwjowysmpdrs) {
         if (this.visible && var1 != this.beejkhbnthirspdgxeg) {
            this.bejuzdmlwjowysmpdrs = true;
         } else if (!this.visible && this.bgxpzeowbdjbvlynfln == this.beejkhbnthirspdgxeg && var2 && var1 != null) {
            this.beejkhbnthirspdgxeg = var1;
         }
      }

      this.bgxpzeowbdjbvlynfln = var1;
   }

   public boolean brxpnmzptdkxjeztnus(Object var1) {
      return this.bzyxxmdhdcaamzvolqn && !this.bejuzdmlwjowysmpdrs && var1 == this.beejkhbnthirspdgxeg;
   }

   public boolean bcegkuhgrmydzajylsm(Object var1) {
      if (!this.brxpnmzptdkxjeztnus(var1)) {
         return false;
      } else {
         this.visible = true;
         return true;
      }
   }

   public void bqkygwxqiuclgvfqitn() {
      this.bejuzdmlwjowysmpdrs = true;
   }

   public boolean armed() {
      return this.bzyxxmdhdcaamzvolqn;
   }

   public boolean bhcptxmfkkfatanvrjg(Object var1) {
      return this.bzyxxmdhdcaamzvolqn && var1 == this.beejkhbnthirspdgxeg;
   }

   public boolean bshxncvklhptpygrtvb() {
      return this.bejuzdmlwjowysmpdrs;
   }

   public String bdlydnnwswcginrljsp(Object var1) {
      return "armed="
         + this.bzyxxmdhdcaamzvolqn
         + " match="
         + this.bhcptxmfkkfatanvrjg(var1)
         + " rendered="
         + this.visible
         + " finished="
         + this.bejuzdmlwjowysmpdrs;
   }
}
