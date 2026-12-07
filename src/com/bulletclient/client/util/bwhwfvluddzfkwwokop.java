package com.bulletclient.client.util;

public final class bwhwfvluddzfkwwokop implements AutoCloseable {
   private final bhvdvppnlbjgaonttre.benumylyzzmtucdkghr bmbdbyksnfysftpzxuk;
   private boolean bcfrhaceimsewmwuilb;

   public bwhwfvluddzfkwwokop(bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var1, long var2, int var4) {
      if (var1 != null && var1.active()) {
         this.bmbdbyksnfysftpzxuk = new bhvdvppnlbjgaonttre.benumylyzzmtucdkghr(var1, var2, var4);
      } else {
         throw new IllegalArgumentException("Active native use mark required");
      }
   }

   public synchronized void bkctflqpmnptkckehdv(
      Object var1, Object var2, Object var3, long var4, long var6, long var8, long var10, long var12, int var14, int var15
   ) {
      if (!this.bcfrhaceimsewmwuilb && var8 >= 0L && var8 <= 2147483647L && var10 >= 0L && var10 <= 2147483647L) {
         this.bmbdbyksnfysftpzxuk.bkctflqpmnptkckehdv(var1, var2, var3, var4, var6, (int)var8, (int)var10, var12, var14, var15);
      }
   }

   public synchronized boolean bomwdkdmudkwvrzpafy() {
      return !this.bcfrhaceimsewmwuilb && this.bmbdbyksnfysftpzxuk.bqmydyyvhqqepkjvrfx() > 0;
   }

   public synchronized void close() {
      this.bcfrhaceimsewmwuilb = true;
   }
}
