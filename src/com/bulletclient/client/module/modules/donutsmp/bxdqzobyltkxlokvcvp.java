package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bltzrybhfvlklhmxcqg;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

public final class bxdqzobyltkxlokvcvp extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bxdqzobyltkxlokvcvp bqdmldgrxtsqudwgora;
   private final bltzrybhfvlklhmxcqg bqlcygfpzmlxtivrsqb = new bltzrybhfvlklhmxcqg();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdoumoftvveemnkjqac = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Containers", 5.0, 2.0, 32.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blfpotowtsnxepmdmxb = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range (Chunks)", 8.0, 2.0, 32.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btzhqkylsflrbbkjadp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grouping Radius", 8.0, 1.0, 32.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw botxyeomcyrigxjeuqk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify New Stashes", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bmrtewctqkyaxiohkcr = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Stash Color", 1.0F, 0.66F, 0.26F)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqlmwvkxcorzhzyorrw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bcihwjddhxsgyrnhqzm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("World Label", "default", 64), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bninotwupfqbpovburd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsiigrsbioraaqwfkaw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Width", 1.25, 0.5, 3.0, false, 0.25), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bextvratlqylygaxxcc = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Maximum Groups", 64.0, 1.0, 128.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdnbwscgabxpxmuqndd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Entities Per Tick", 256.0, 16.0, 4096.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blzwwmsvhylrylysykj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grouping Checks Per Tick", 32768.0, 1024.0, 65536.0, true), () -> true
   );

   public bxdqzobyltkxlokvcvp() {
      super(
         "StashFinder",
         "Finds received storage groups and saves private sightings; set World Label after a server reset",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bqdmldgrxtsqudwgora = this;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bqlcygfpzmlxtivrsqb.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bqlcygfpzmlxtivrsqb.bobwzwehhhdsnmvhjhg();
   }

   public static void btewvctgzwuxdhjclwb() {
      if (bqdmldgrxtsqudwgora != null) {
         bqdmldgrxtsqudwgora.bqlcygfpzmlxtivrsqb.bobwzwehhhdsnmvhjhg();
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bqlcygfpzmlxtivrsqb
         .bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl,
            this.blfpotowtsnxepmdmxb.bgchnprwtirmjdwzuhn(),
            this.btzhqkylsflrbbkjadp.bgchnprwtirmjdwzuhn(),
            this.bdoumoftvveemnkjqac.bgchnprwtirmjdwzuhn(),
            this.bdnbwscgabxpxmuqndd.bgchnprwtirmjdwzuhn(),
            this.blzwwmsvhylrylysykj.bgchnprwtirmjdwzuhn(),
            this.bextvratlqylygaxxcc.bgchnprwtirmjdwzuhn(),
            this.botxyeomcyrigxjeuqk.bmwcsftxhkayxvxszyk(),
            this.bcihwjddhxsgyrnhqzm.bftnhtyrririhlmzfns()
         );
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      int var2 = Math.round(this.bmrtewctqkyaxiohkcr.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
         | Math.round(this.bmrtewctqkyaxiohkcr.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
         | Math.round(this.bmrtewctqkyaxiohkcr.bceshbgawqaxmizvrdy() * 255.0F);
      this.bqlcygfpzmlxtivrsqb
         .bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl,
            var1.matrices(),
            var1.consumers(),
            this.blfpotowtsnxepmdmxb.bgchnprwtirmjdwzuhn(),
            this.btzhqkylsflrbbkjadp.bgchnprwtirmjdwzuhn(),
            this.bdoumoftvveemnkjqac.bgchnprwtirmjdwzuhn(),
            this.bextvratlqylygaxxcc.bgchnprwtirmjdwzuhn(),
            -654311424 | var2,
            (float)this.bsiigrsbioraaqwfkaw.bhjfvyxsgudcgswdbor(),
            this.bninotwupfqbpovburd.bmwcsftxhkayxvxszyk(),
            this.bcihwjddhxsgyrnhqzm.bftnhtyrririhlmzfns()
         );
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bqlcygfpzmlxtivrsqb.status();
   }
}
