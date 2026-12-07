package com.bulletclient.client.util;

public final class btwockaufchpbzjhfrp {
   private com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan bgurmcagwubdehfjspm;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bapubepsfironhiadyc;

   public void benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var1) {
      this.bgurmcagwubdehfjspm = var1;
      this.bbyqkpbgykuxfyclqxa = true;
      this.bapubepsfironhiadyc = false;
   }

   public com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan bkctflqpmnptkckehdv(bwyxqucrouvbvtureoc var1, boolean var2) {
      if (!this.bbyqkpbgykuxfyclqxa || this.bgurmcagwubdehfjspm == null || this.bapubepsfironhiadyc) {
         return null;
      } else if (!var2
         && com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan.bfpnkqqyjwpoobfuafa.contains(this.bgurmcagwubdehfjspm)
         && this.bgurmcagwubdehfjspm.bfnsuzvcsbyccduijpu()
         && (var1 == null || var1.bhzfnyqukgwuzvpwkpy() == this.bgurmcagwubdehfjspm)) {
         return this.bgurmcagwubdehfjspm;
      } else {
         this.bapubepsfironhiadyc = true;
         return null;
      }
   }

   public boolean bqyqldacoyvmkkfrmgu() {
      return this.bbyqkpbgykuxfyclqxa && this.bgurmcagwubdehfjspm != null;
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bgurmcagwubdehfjspm = null;
      this.bbyqkpbgykuxfyclqxa = false;
      this.bapubepsfironhiadyc = false;
   }
}
