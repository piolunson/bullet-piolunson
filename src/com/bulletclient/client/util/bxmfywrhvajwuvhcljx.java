package com.bulletclient.client.util;

public final class bxmfywrhvajwuvhcljx {
   private Object bssjifcbliuubueddkh;
   private Object boicnpubgtcjwtmigqw;
   private boolean byyiknxeycspfxudnqm;
   private boolean ready;

   public synchronized boolean bcfpuxispeuznnnukaq(Object var1) {
      if (var1 != null && !this.active()) {
         this.bssjifcbliuubueddkh = var1;
         return true;
      } else {
         return false;
      }
   }

   public synchronized void bzkstwxwvmfnbzwwxya(Object var1, Object var2) {
      if (this.bssjifcbliuubueddkh == var1 && var2 != null && this.boicnpubgtcjwtmigqw == null) {
         this.boicnpubgtcjwtmigqw = var2;
      }
   }

   public synchronized void bhxqotgssmnhsolyerz(Object var1, Object var2) {
      if (this.bssjifcbliuubueddkh == var1 && this.boicnpubgtcjwtmigqw != null && this.boicnpubgtcjwtmigqw == var2) {
         this.byyiknxeycspfxudnqm = true;
      }
   }

   public synchronized void bsxubcxqdnuuobulofm(Object var1, boolean var2) {
      if (this.bssjifcbliuubueddkh == var1 && this.byyiknxeycspfxudnqm && var2) {
         this.ready = true;
      }
   }

   public synchronized void bbkiwnstgiamnoblhbe() {
      if (this.boicnpubgtcjwtmigqw == null) {
         this.bupjcdexpmkvgzzrtxp();
      }
   }

   public synchronized boolean active() {
      return this.bssjifcbliuubueddkh != null;
   }

   public synchronized boolean admitted() {
      return this.byyiknxeycspfxudnqm;
   }

   public synchronized boolean ready() {
      return this.ready;
   }

   public synchronized boolean bhcptxmfkkfatanvrjg(Object var1) {
      return this.bssjifcbliuubueddkh == var1;
   }

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.bssjifcbliuubueddkh = null;
      this.boicnpubgtcjwtmigqw = null;
      this.byyiknxeycspfxudnqm = false;
      this.ready = false;
   }
}
