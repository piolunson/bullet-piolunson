package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.mixin.MinecraftUseAccessor;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.byfbkffefszbolnfgdo;
import net.minecraft.class_1802;
import net.minecraft.class_3966;
import org.lwjgl.glfw.GLFW;

public final class btewvctgzwuxdhjclwb extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static btewvctgzwuxdhjclwb bxcbsmagnumpjiphydy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcnsuxxpugkajjdfvrp = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Use Delay", 2.0, 1.0, 4.0, true)
   );
   private final byfbkffefszbolnfgdo bkezlapyhaqdnltroyl = new byfbkffefszbolnfgdo();
   private final bwggljqxrjtwdzgzmrt bhrlptbducrfsvjyznm = new bwggljqxrjtwdzgzmrt();

   public btewvctgzwuxdhjclwb() {
      super(
         "AutoXP",
         "Repeats mainhand XP bottles while right mouse is held",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bxcbsmagnumpjiphydy = this;
   }

   public static btewvctgzwuxdhjclwb bydvrqtkgvwybbxzcap() {
      return bxcbsmagnumpjiphydy;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bkezlapyhaqdnltroyl.bobwzwehhhdsnmvhjhg();
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.blnkycjhotsdbmeggss() && this.bbnegtkugqrflkomaij()) {
         this.bkezlapyhaqdnltroyl
            .bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.method_1562());
         int var1 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
         if (bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
            this.bkezlapyhaqdnltroyl.bvxgpcudsjjbvrwneum(var1);
            return false;
         } else if (!this.bhrlptbducrfsvjyznm.btaomodwytqnozbssan(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)
            && !(this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966)
            && GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), 1) == 1
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7960()
            && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8287)
            && !this.bxlmatrogqhhngijwkl.field_1724.method_7357().method_7904(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
            && !this.bxlmatrogqhhngijwkl.field_1761.method_2923()
            && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
            )
            && !this.bykaucgubhrgidjzfan()
            && this.bkezlapyhaqdnltroyl.bdfnjbzvbabjyfsolbg(var1, this.bcnsuxxpugkajjdfvrp.bgchnprwtirmjdwzuhn())) {
            this.bhrlptbducrfsvjyznm.bowcxqfcmiqxuqqpbbc(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
            this.bkezlapyhaqdnltroyl.bvxgpcudsjjbvrwneum(var1);
            MinecraftUseAccessor var2 = (MinecraftUseAccessor)this.bxlmatrogqhhngijwkl;
            if (var2.bullet$getRightClickDelay() > 0) {
               var2.bullet$setRightClickDelay(0);
            }

            ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartUseItem();
            return true;
         } else {
            return false;
         }
      } else {
         this.bkezlapyhaqdnltroyl.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   private boolean bbnegtkugqrflkomaij() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325();
   }

   private boolean bykaucgubhrgidjzfan() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var1 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      bqvfnbleutdmpguxhqn var2 = bqvfnbleutdmpguxhqn.bvtgwzojxqffyjfyqjj();
      bxncoqjatpdqxpxgouc var3 = bxncoqjatpdqxpxgouc.bkrzsxcayzhjejoyebv();
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var4 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bxdxhihvtwqgjhczqsu("Freecam");
      return com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         || var1 != null && var1.bykvcgbspnnsftomkng()
         || bhchzcpptyvoksmewkr.bfjaiivbrgrehccgryb()
         || com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()
         || bvvjsfohvxmiundfxqx.bxihzjwtrruxqqxityh()
         || com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         || var2 != null && var2.bsgjhcgcrotdlheiueq()
         || var3 != null && var3.bpezdujbwnhatchftmy()
         || var4 != null && var4.blnkycjhotsdbmeggss();
   }
}
