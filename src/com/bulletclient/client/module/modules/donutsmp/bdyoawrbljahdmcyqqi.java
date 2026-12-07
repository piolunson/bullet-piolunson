package com.bulletclient.client.module.modules.donutsmp;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

public final class bdyoawrbljahdmcyqqi extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bdyoawrbljahdmcyqqi bbbdhcylsxxvohritob;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdmggbgpzjjlrzbqvfe = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 32.0, 16.0, 64.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bobqcqdkdavygxvivrw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Block Light", 11.0, 8.0, 15.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqqwurqhgllmfdadsnk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blbfukmlkulnzmszxrb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Range", 24.0, 8.0, 64.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnpbomkfqnuhaplcxke = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpximamrhdcacztgnqp = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify New Groups", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfctvndonsixqebxojc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Maximum Markers", 64.0, 16.0, 128.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsphebhvnivafstlkmu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Width", 1.25, 0.5, 3.0, false, 0.25), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx beedgscmatqzzfzhywy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Heuristic Color", 0.34F, 0.81F, 1.0F), () -> true
   );

   public bdyoawrbljahdmcyqqi() {
      super(
         "LightFinder",
         "Outlines heuristic light anomalies; received lighting may be stale and does not prove a base",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bbbdhcylsxxvohritob = this;
   }

   public static bdyoawrbljahdmcyqqi buayvxdxepvehsnyqpn() {
      return bbbdhcylsxxvohritob;
   }

   public int bcexpwcxdibetzwfusg() {
      return this.bdmggbgpzjjlrzbqvfe.bgchnprwtirmjdwzuhn();
   }

   public int minimumLight() {
      return this.bobqcqdkdavygxvivrw.bgchnprwtirmjdwzuhn();
   }

   public int biogetctwkpubeqvxyy() {
      return this.blbfukmlkulnzmszxrb.bgchnprwtirmjdwzuhn();
   }

   public boolean throughWalls() {
      return this.bnpbomkfqnuhaplcxke.bmwcsftxhkayxvxszyk();
   }

   public boolean bmwxojfbqmqbaqffndq() {
      return this.bpximamrhdcacztgnqp.bmwcsftxhkayxvxszyk();
   }

   public int bvgcwihlpcyepshfaon() {
      return this.bfctvndonsixqebxojc.bgchnprwtirmjdwzuhn();
   }

   public float bmzqrxjvpcuhldmcxir() {
      return (float)this.bsphebhvnivafstlkmu.bhjfvyxsgudcgswdbor();
   }

   public int bawvtffadfcpkbrhvbi() {
      return com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.beedgscmatqzzfzhywy);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bfnovcydpakgdbvmmtz();
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bmmkgxmjvlxlvmqsszn(
         "LightFinder", "Scanning received light hypotheses; map recording is optional"
      );
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bfnovcydpakgdbvmmtz();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.tick();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
         var1.matrices(), var1.consumers(), com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.LIGHT_ANOMALY
      );
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.status();
   }
}
