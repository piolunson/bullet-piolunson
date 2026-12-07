package com.bulletclient.client.util;

final class bucehmglgsczgfdltwa {
   private long bhchzcpptyvoksmewkr;
   private boolean bueesckadbatsjeyhru = true;
   private boolean ready;

   synchronized long bympmmfejkiupmgcybq() {
      this.bueesckadbatsjeyhru = false;
      this.ready = false;
      return ++this.bhchzcpptyvoksmewkr;
   }

   synchronized boolean bcagoqqwlnidbzurbkg(long var1) {
      return !this.bueesckadbatsjeyhru && this.bhchzcpptyvoksmewkr == var1 && !this.ready;
   }

   synchronized boolean bvghaodnnuvasfdzzux(long var1) {
      if (!this.bcagoqqwlnidbzurbkg(var1)) {
         return false;
      } else {
         this.ready = true;
         return true;
      }
   }

   synchronized boolean ready() {
      return !this.bueesckadbatsjeyhru && this.ready;
   }

   synchronized long bwzecmljqjdfnrcvoqe() {
      return this.ready() ? this.bhchzcpptyvoksmewkr : 0L;
   }

   synchronized boolean bwneuuknicpsalbtyhj(long var1) {
      return var1 != 0L && this.ready() && var1 == this.bhchzcpptyvoksmewkr;
   }

   synchronized boolean bjribsytoelitunvykw(long var1) {
      return this.bueesckadbatsjeyhru && this.bhchzcpptyvoksmewkr == var1;
   }

   synchronized long brekeriokywmzermwhk() {
      this.bueesckadbatsjeyhru = true;
      this.ready = false;
      return ++this.bhchzcpptyvoksmewkr;
   }
}
