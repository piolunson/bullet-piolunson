package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bxhalziuoxdqhqptgba;

public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bsxubcxqdnuuobulofm buyceuvydvyxpjmpziu;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bncxjzwdugeiuuzwmjq = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 3.0, 0.5, 30.0, false, 0.5)
   );

   public bsxubcxqdnuuobulofm() {
      super(
         "AutoReconnect",
         "Reconnects once after recognized connection loss; Delay is in seconds",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT
      );
      buyceuvydvyxpjmpziu = this;
   }

   public static bsxubcxqdnuuobulofm bavktyrzigztxcfblwj() {
      return buyceuvydvyxpjmpziu;
   }

   public double bmuaoffiowxmhcglmup() {
      return this.bncxjzwdugeiuuzwmjq.bhjfvyxsgudcgswdbor();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      bxhalziuoxdqhqptgba.bucnaoslyiesmnlfxwy();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bxhalziuoxdqhqptgba.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return bxhalziuoxdqhqptgba.status();
   }
}
