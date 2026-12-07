package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bdleevxvshvexibubff;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private final bdleevxvshvexibubff bzrujwgkvqnjhbnnozl = new bdleevxvshvexibubff();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhxwgxtdnondbxzuzgr = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range (Chunks)", 8.0, 2.0, 32.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brejwdzfabeeztawtui = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Clusters", 1.0, 1.0, 32.0, true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bzmrmxvveksodovcqjz = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Chunk Color", 0.72F, 0.48F, 1.0F)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbeibybiupvdvdxezoc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpcjykmppdjrjjrosjz = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify New Chunks", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blszenfqipnnezsbwph = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnlteuklpliekjnlchd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Width", 1.25, 0.5, 3.0, false, 0.25), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmozxtwpauufauqnmtk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Maximum Markers", 64.0, 1.0, 256.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvyxczgffeckwiugcjx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Block Reads Per Tick", 4096.0, 256.0, 32768.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blyjyheemmqqrwbaflf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Section Checks Per Tick", 32.0, 1.0, 256.0, true), () -> true
   );

   public bgwhwihbukxgcmfkmlw() {
      super(
         "ChunkFinder",
         "Marks received chunks with mature amethyst clusters",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bzrujwgkvqnjhbnnozl.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bzrujwgkvqnjhbnnozl.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bzrujwgkvqnjhbnnozl
         .bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl,
            this.bhxwgxtdnondbxzuzgr.bgchnprwtirmjdwzuhn(),
            this.brejwdzfabeeztawtui.bgchnprwtirmjdwzuhn(),
            this.bvyxczgffeckwiugcjx.bgchnprwtirmjdwzuhn(),
            this.blyjyheemmqqrwbaflf.bgchnprwtirmjdwzuhn(),
            this.bmozxtwpauufauqnmtk.bgchnprwtirmjdwzuhn(),
            this.bpcjykmppdjrjjrosjz.bmwcsftxhkayxvxszyk()
         );
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      int var2 = Math.round(this.bzmrmxvveksodovcqjz.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
         | Math.round(this.bzmrmxvveksodovcqjz.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
         | Math.round(this.bzmrmxvveksodovcqjz.bceshbgawqaxmizvrdy() * 255.0F);
      this.bzrujwgkvqnjhbnnozl
         .bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl,
            var1.matrices(),
            var1.consumers(),
            this.bhxwgxtdnondbxzuzgr.bgchnprwtirmjdwzuhn(),
            this.brejwdzfabeeztawtui.bgchnprwtirmjdwzuhn(),
            this.bmozxtwpauufauqnmtk.bgchnprwtirmjdwzuhn(),
            -654311424 | var2,
            (float)this.bnlteuklpliekjnlchd.bhjfvyxsgudcgswdbor(),
            this.bbeibybiupvdvdxezoc.bmwcsftxhkayxvxszyk()
         );
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bzrujwgkvqnjhbnnozl.status();
   }
}
