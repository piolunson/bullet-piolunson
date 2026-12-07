package com.bulletclient.client.util;

public final class blcsokaikwksabgyjem {
   private final bitjjyqwkvwrmqanhyo bootwqtorrqgtxfpjfo = new bitjjyqwkvwrmqanhyo();
   private Object bjusblpmrpgggbdmrzy;
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private Object befpsqogbkgdczmwqpf;
   private String btrncohhehycnvtaihe;
   private int bzyagshizlzjlfwqpby = -1;
   private boolean bzyyxkrfgovrcfewzrr;

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4, int var5, long var6, String var8, Object var9, boolean var10) {
      if (!this.active()
         && var1 != null
         && var2 != null
         && var3 != null
         && var9 != null
         && var8 != null
         && var4 != var5
         && var10
         && this.bootwqtorrqgtxfpjfo.bkctflqpmnptkckehdv(var1, var2, var4, var5, var6)) {
         this.bjusblpmrpgggbdmrzy = var1;
         this.bqvfnbleutdmpguxhqn = var2;
         this.bssjifcbliuubueddkh = var3;
         this.befpsqogbkgdczmwqpf = var9;
         this.btrncohhehycnvtaihe = var8;
         this.bzyagshizlzjlfwqpby = var4;
         this.bzyyxkrfgovrcfewzrr = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean active() {
      return this.bjusblpmrpgggbdmrzy != null;
   }

   public int originalSlot() {
      return this.bzyagshizlzjlfwqpby;
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4) {
      return this.active()
         && this.bjusblpmrpgggbdmrzy == var1
         && this.bqvfnbleutdmpguxhqn == var2
         && this.bssjifcbliuubueddkh == var3
         && this.bootwqtorrqgtxfpjfo.btktsyzjpevueiiqpxe(var1, var2, var4);
   }

   public boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4, String var5, Object var6, boolean var7, boolean var8) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4)
         && this.befpsqogbkgdczmwqpf == var6
         && this.btrncohhehycnvtaihe.equals(var5)
         && this.bzyyxkrfgovrcfewzrr
         && var7
         && var8;
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, Object var3, int var4, long var5) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var4) && this.bootwqtorrqgtxfpjfo.bkctflqpmnptkckehdv(var1, var2, var4, var5);
   }

   public int benumylyzzmtucdkghr(Object var1, Object var2, Object var3, int var4) {
      int var5 = this.bkctflqpmnptkckehdv(var1, var2, var3, var4) ? this.bootwqtorrqgtxfpjfo.btewvctgzwuxdhjclwb(var1, var2, var4) : -1;
      this.bupjcdexpmkvgzzrtxp();
      return var5;
   }

   public int bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, int var4, boolean var5, bitjjyqwkvwrmqanhyo var6) {
      if (this.bkctflqpmnptkckehdv(var1, var2, var3, var4) && var5) {
         return this.benumylyzzmtucdkghr(var1, var2, var3, var4);
      } else {
         if (var6 != null) {
            var6.bupjcdexpmkvgzzrtxp();
         }

         this.bupjcdexpmkvgzzrtxp();
         return -1;
      }
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bootwqtorrqgtxfpjfo.bupjcdexpmkvgzzrtxp();
      this.bjusblpmrpgggbdmrzy = this.bqvfnbleutdmpguxhqn = this.bssjifcbliuubueddkh = this.befpsqogbkgdczmwqpf = null;
      this.btrncohhehycnvtaihe = null;
      this.bzyagshizlzjlfwqpby = -1;
      this.bzyyxkrfgovrcfewzrr = false;
   }
}
