package com.bulletclient.client.module.modules.donutsmp;

import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;

public final class brtrqdjaojhkiehriqq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brtrqdjaojhkiehriqq bmccnmbwxholcxynued;
   private final com.bulletclient.client.module.setting.benumylyzzmtucdkghr bmcsfrxfeobwxihrnbd = this.add(
      new com.bulletclient.client.module.setting.benumylyzzmtucdkghr(
         "Blocks", "chest", "trapped_chest", "barrel", "shulker_box", "hopper", "dropper", "dispenser", "furnace", "blast_furnace", "smoker", "spawner"
      )
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwlhhbnkdbwqjayqxfv = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 128.0, 16.0, 512.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bujljlxmwnjqsavtzzg = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Cluster Radius", 8.0, 1.0, 24.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmuvabiscvoolwxujmj = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Blocks", 5.0, 2.0, 128.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw baeqexjslruwqzllanf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbovtpfvyflzdxratci = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Full Height", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpxsrcdnlprhalumwye = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Range", 32.0, 8.0, 128.0, true),
      () -> !this.bbovtpfvyflzdxratci.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzpgdglnxhdzzpkeqbg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brluhxcjzuiedhjmhre = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify New Groups", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bckozjbkdjunjoiyndq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Maximum Markers", 128.0, 16.0, 256.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgghmbyuinmwfukgtdu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Width", 1.25, 0.5, 3.0, false, 0.25), () -> true
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bdxveekbchltbuopfmz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Group Color", 0.93F, 0.51F, 0.73F), () -> true
   );

   public brtrqdjaojhkiehriqq() {
      super(
         "ClusterFinder",
         "Highlights received storage groups across full height; map recording is optional",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bmccnmbwxholcxynued = this;
   }

   public static brtrqdjaojhkiehriqq bsetvqrojatgkyhqile() {
      return bmccnmbwxholcxynued;
   }

   public Set<String> bpocgqojherytvwfmxw() {
      return Set.copyOf(this.bmcsfrxfeobwxihrnbd.bfiabldqeypceaupexb());
   }

   public int bcexpwcxdibetzwfusg() {
      return this.bwlhhbnkdbwqjayqxfv.bgchnprwtirmjdwzuhn();
   }

   public int bbeazrmhgnehwajxfea() {
      return this.bujljlxmwnjqsavtzzg.bgchnprwtirmjdwzuhn();
   }

   public int bihhsiwkhnukvxpghgj() {
      return this.bmuvabiscvoolwxujmj.bgchnprwtirmjdwzuhn();
   }

   public int biogetctwkpubeqvxyy() {
      return this.bbovtpfvyflzdxratci.bmwcsftxhkayxvxszyk() ? 4096 : this.bpxsrcdnlprhalumwye.bgchnprwtirmjdwzuhn();
   }

   public boolean throughWalls() {
      return this.bzpgdglnxhdzzpkeqbg.bmwcsftxhkayxvxszyk();
   }

   public boolean bmwxojfbqmqbaqffndq() {
      return this.brluhxcjzuiedhjmhre.bmwcsftxhkayxvxszyk();
   }

   public int bvgcwihlpcyepshfaon() {
      return this.bckozjbkdjunjoiyndq.bgchnprwtirmjdwzuhn();
   }

   public float bmzqrxjvpcuhldmcxir() {
      return (float)this.bgghmbyuinmwfukgtdu.bhjfvyxsgudcgswdbor();
   }

   public int bawvtffadfcpkbrhvbi() {
      return com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bdxveekbchltbuopfmz);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bfnovcydpakgdbvmmtz();
      com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.bmmkgxmjvlxlvmqsszn("ClusterFinder", "Scanning received storage; map recording is optional");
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
         var1.matrices(), var1.consumers(), com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.CLUSTER
      );
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return com.bulletclient.client.util.exploration.benumylyzzmtucdkghr.status();
   }
}
