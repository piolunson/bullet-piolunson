package com.bulletclient.client.module.modules.render;

public final class bfxqezogxjgsojjjzvw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bfxqezogxjgsojjjzvw brxhvilxzzmnisxvntw;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvnmqigqnoswwtnkuzz = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Reveal Opacity", 50.0, 0.0, 100.0, true)
   );

   public bfxqezogxjgsojjjzvw() {
      super(
         "Anti Invisible",
         "Shows invisible entities with adjustable opacity",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      brxhvilxzzmnisxvntw = this;
   }

   public static int bfpuhhiitgqiidvfpgt() {
      bfxqezogxjgsojjjzvw var0 = brxhvilxzzmnisxvntw;
      return var0 != null && var0.blnkycjhotsdbmeggss() ? Math.round(var0.bvnmqigqnoswwtnkuzz.bgchnprwtirmjdwzuhn() * 2.55F) : 0;
   }
}
