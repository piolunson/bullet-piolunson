package com.bulletclient.client.module.modules.donutsmp;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

public final class btewvctgzwuxdhjclwb extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static btewvctgzwuxdhjclwb bhopzxnqyyizoolqzin;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgnwegcnoqjpaoqxygg = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 64.0, 16.0, 128.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxmxpwwtmnmeonvidii = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Emission", 8.0, 1.0, 15.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brwooriyrdufwatzmmi = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skip Ambient Clutter", "Skip Natural Sources", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgioekpgzlcwapebmvo = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buajoejgdpvaoneocih = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Range", 32.0, 8.0, 128.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmgiijrytejriywmdws = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwoalfmtalfgwlvggnw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify New Groups", false), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxhslwzvmmrbadsexwy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Maximum Markers", 256.0, 16.0, 512.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxdvwtbkozhkyvdfsbe = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Width", 1.25, 0.5, 3.0, false, 0.25), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bfpbcfwfwvzzgbqqbmd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Source Color", 1.0F, 0.84F, 0.42F), () -> true
   );

   public btewvctgzwuxdhjclwb() {
      super(
         "LightESP",
         "Outlines received light sources in the world; block type does not prove who placed it",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bhopzxnqyyizoolqzin = this;
   }

   public static btewvctgzwuxdhjclwb bsoajvkcytybrbbatie() {
      return bhopzxnqyyizoolqzin;
   }

   public int bcexpwcxdibetzwfusg() {
      return this.bgnwegcnoqjpaoqxygg.bgchnprwtirmjdwzuhn();
   }

   public int blffljwnfrkkqnrqqes() {
      return this.bxmxpwwtmnmeonvidii.bgchnprwtirmjdwzuhn();
   }

   public boolean bjlllnvpzqtepemojas() {
      return this.brwooriyrdufwatzmmi.bmwcsftxhkayxvxszyk();
   }

   public int biogetctwkpubeqvxyy() {
      return this.buajoejgdpvaoneocih.bgchnprwtirmjdwzuhn();
   }

   public boolean throughWalls() {
      return this.bmgiijrytejriywmdws.bmwcsftxhkayxvxszyk();
   }

   public boolean bmwxojfbqmqbaqffndq() {
      return this.bwoalfmtalfgwlvggnw.bmwcsftxhkayxvxszyk();
   }

   public int bvgcwihlpcyepshfaon() {
      return this.bxhslwzvmmrbadsexwy.bgchnprwtirmjdwzuhn();
   }

   public float bmzqrxjvpcuhldmcxir() {
      return (float)this.bxdvwtbkozhkyvdfsbe.bhjfvyxsgudcgswdbor();
   }

   public int bawvtffadfcpkbrhvbi() {
      return com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bfpbcfwfwvzzgbqqbmd);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bfnovcydpakgdbvmmtz();
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bmmkgxmjvlxlvmqsszn(
         "LightESP", "Outlining received light sources; map recording is optional"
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
         var1.matrices(), var1.consumers(), com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.LIGHT
      );
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.status();
   }
}
