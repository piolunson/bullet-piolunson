package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.util.bazocfconrpuzngevyy;
import com.bulletclient.client.util.bnajuncdednwkyrwmey;
import java.util.concurrent.ThreadLocalRandom;

public final class benumylyzzmtucdkghr extends bhchzcpptyvoksmewkr {
   private static benumylyzzmtucdkghr bluttdrfpyyaylnxour;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw byqoynpvvpwlydzcmxl = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Attack Timing", "Jump Crit", new String[]{"Normal", "Jump Crit", "Critical Only"}, "attack_timing"
      )
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgiobfbxhwijozeduct = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bploppourgorrgchhde = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Breach Level", 1.0, 1.0, 4.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnoukujrrmxtinmxmar = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Require Full Charge", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxqpqfryyvxocsnzkfg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brwtbmpheoyzesoibjq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Breach Swap Revision", 2.0, 0.0, 2.147483647E9, true), () -> false
   );

   public benumylyzzmtucdkghr() {
      super(
         "Breach Swap",
         "BreachSwap",
         "Swaps a sword to a Breach mace and restores it; Jump Crit waits for a natural airborne critical and keeps normal ground hits",
         false
      );
      bluttdrfpyyaylnxour = this;
   }

   @Override
   protected boolean bzglranoehlkxfhcudg() {
      return true;
   }

   @Override
   protected boolean buppfnhwehxvcvpwlnx() {
      return true;
   }

   public static benumylyzzmtucdkghr bpbnevvdzfiycsxdwmf() {
      return bluttdrfpyyaylnxour;
   }

   public bnajuncdednwkyrwmey.bkctflqpmnptkckehdv bfnrlsvzumdotbqbusq() {
      return bnajuncdednwkyrwmey.bkctflqpmnptkckehdv.bbwrtuxlrckdvsnvxoq(this.byqoynpvvpwlydzcmxl.bftnhtyrririhlmzfns());
   }

   public int bwjbdppjxfqtkveswod() {
      return this.bgiobfbxhwijozeduct.bgchnprwtirmjdwzuhn();
   }

   public boolean buwkfnpolylvnodmqxw() {
      int var1 = this.bwjbdppjxfqtkveswod();
      int var2 = var1 > 0 && var1 < 100 ? ThreadLocalRandom.current().nextInt(100) : 0;
      return bazocfconrpuzngevyy.bztadlqujknlfqntywz(var1, var2);
   }

   public int baxdhoxeeulpdilmjtf() {
      return this.bploppourgorrgchhde.bgchnprwtirmjdwzuhn();
   }

   public boolean bpxpyaaxhsgcpnceswg() {
      return this.bnoukujrrmxtinmxmar.bmwcsftxhkayxvxszyk();
   }

   public boolean bmxytgchcxksfotxlzq() {
      return this.bxqpqfryyvxocsnzkfg.bmwcsftxhkayxvxszyk();
   }
}
