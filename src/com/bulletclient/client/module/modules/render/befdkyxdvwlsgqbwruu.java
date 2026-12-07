package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.biqpjuekgrglvqebftg;
import java.util.Arrays;
import net.minecraft.class_304;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_9779;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class befdkyxdvwlsgqbwruu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static befdkyxdvwlsgqbwruu bqjmrfaieaayqkcdarl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgawfclpoobvujcikym = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Mouse Buttons", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxjgqptzuqrzdvnacob = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Space Bar", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgcrjuyzopvdoyevjbu = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Bound Key Labels", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbtupeirrwjrlpdumdn = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animations", true)
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bkgaukvkwotjvdxasmu = this.add(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Pressed Color", 0.65F, 0.22F, 0.96F)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvbtbylokirjkfzuluv = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scale", 1.0, 0.5, 3.0, false, 0.01)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcspwmknyulkirqhikv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset X", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxsaofmmgftjrbxpptm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Offset Y", 0.0, -3000.0, 3000.0, false), () -> false
   );
   private final com.bulletclient.client.ui.bzujzkwqutjsgvveokp bjwvkqqpllaloispgvp = new com.bulletclient.client.ui.bzujzkwqutjsgvveokp(
         this.bcspwmknyulkirqhikv, this.bxsaofmmgftjrbxpptm, this.bvbtbylokirjkfzuluv
      )
      .bduerghvnfxovuowvek(0.0F, 0.0F);
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfiihpjjpzxwrcbflmq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Position Version", 0.0, 0.0, 1.0, true), () -> false
   );
   private final biqpjuekgrglvqebftg bwwiwpftsqholzmpnds = new biqpjuekgrglvqebftg();
   private final biqpjuekgrglvqebftg bhdpnrtbylblhvtyuxz = new biqpjuekgrglvqebftg();
   private final float[] bnxikfkoxyknhuduyne = new float[7];
   private Object bqvfnbleutdmpguxhqn;
   private long bpwzdcruzbvwmflizif;

   public befdkyxdvwlsgqbwruu() {
      super(
         "Keystrokes",
         "Rounded WASD, mouse CPS and space bar with physical input feedback",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bqjmrfaieaayqkcdarl = this;
   }

   public static void bucoluonrhhcgfjnzzy(int var0, int var1) {
      befdkyxdvwlsgqbwruu var2 = bqjmrfaieaayqkcdarl;
      if (var2 != null
         && var2.blnkycjhotsdbmeggss()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bvdixwcecgjwapagaoh()
         && var1 == 1
         && (var0 == 0 || var0 == 1)) {
         if (var2.bxlmatrogqhhngijwkl.field_1687 != null
            && var2.bxlmatrogqhhngijwkl.field_1724 != null
            && var2.bxlmatrogqhhngijwkl.field_1755 == null
            && var2.bxlmatrogqhhngijwkl.method_1569()) {
            var2.bqgciqulrwftegoijjj();
            (var0 == 0 ? var2.bwwiwpftsqholzmpnds : var2.bhdpnrtbylblhvtyuxz).bidiszzbbfpxgtknvea(System.nanoTime() / 1000000L);
         }
      }
   }

   @Override
   public com.bulletclient.client.ui.bzujzkwqutjsgvveokp bhlbjwbsffigvldrbic() {
      return this.bjwvkqqpllaloispgvp;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bqgciqulrwftegoijjj();
      if (!this.bxlmatrogqhhngijwkl.method_1569() || this.bxlmatrogqhhngijwkl.field_1755 != null) {
         this.bwwiwpftsqholzmpnds.bupjcdexpmkvgzzrtxp();
         this.bhdpnrtbylblhvtyuxz.bupjcdexpmkvgzzrtxp();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bwwiwpftsqholzmpnds.bupjcdexpmkvgzzrtxp();
      this.bhdpnrtbylblhvtyuxz.bupjcdexpmkvgzzrtxp();
      Arrays.fill(this.bnxikfkoxyknhuduyne, 0.0F);
      this.bqvfnbleutdmpguxhqn = null;
      this.bpwzdcruzbvwmflizif = 0L;
   }

   private void bqgciqulrwftegoijjj() {
      if (this.bqvfnbleutdmpguxhqn != this.bxlmatrogqhhngijwkl.field_1687) {
         this.bobwzwehhhdsnmvhjhg();
         this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      this.bqgciqulrwftegoijjj();
      if ((
            this.bjwvkqqpllaloispgvp.bemlzyvwkqlkwzispbo
               || this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         )
         && this.bxlmatrogqhhngijwkl.field_1772 != null) {
         int var3 = 40 + (this.bgawfclpoobvujcikym.bmwcsftxhkayxvxszyk() ? 21 : 0) + (this.bxjgqptzuqrzdvnacob.bmwcsftxhkayxvxszyk() ? 12 : 0);
         float var4 = bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bjwvkqqpllaloispgvp, this.bfiihpjjpzxwrcbflmq);
         float var5 = bzymntlblsnqldtneim.benumylyzzmtucdkghr(
            bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(this.bvbtbylokirjkfzuluv.bhjfvyxsgudcgswdbor()),
            61,
            var3,
            this.bxlmatrogqhhngijwkl.method_22683().method_4486(),
            this.bxlmatrogqhhngijwkl.method_22683().method_4502()
         );
         float var6 = this.bxlmatrogqhhngijwkl.method_22683().method_4486() * 0.28F + (float)this.bcspwmknyulkirqhikv.bhjfvyxsgudcgswdbor() * var4;
         float var7 = this.bxlmatrogqhhngijwkl.method_22683().method_4502() * 0.27F + (float)this.bxsaofmmgftjrbxpptm.bhjfvyxsgudcgswdbor() * var4;
         float var27 = Math.max(0.0F, Math.min(var6, this.bxlmatrogqhhngijwkl.method_22683().method_4486() - 61.0F * var5));
         float var28 = Math.max(0.0F, Math.min(var7, this.bxlmatrogqhhngijwkl.method_22683().method_4502() - var3 * var5));
         this.bjwvkqqpllaloispgvp.bhxqotgssmnhsolyerz(var27 - var6, var28 - var7);
         this.bjwvkqqpllaloispgvp.bfxqezogxjgsojjjzvw(var27, var28, 61.0F * var5, var3 * var5);
         bzymntlblsnqldtneim.bkctflqpmnptkckehdv(this.bjwvkqqpllaloispgvp, var5, 61, var3);
         long var10 = System.nanoTime();
         float var12 = this.bpwzdcruzbvwmflizif == 0L ? 0.016F : Math.min(0.1F, Math.max(0.0F, (float)(var10 - this.bpwzdcruzbvwmflizif) * 1.0E-9F));
         this.bpwzdcruzbvwmflizif = var10;
         boolean var13 = this.bxlmatrogqhhngijwkl.field_1755 == null && this.bxlmatrogqhhngijwkl.method_1569();
         class_304[] var14 = new class_304[]{
            this.bxlmatrogqhhngijwkl.field_1690.field_1894,
            this.bxlmatrogqhhngijwkl.field_1690.field_1913,
            this.bxlmatrogqhhngijwkl.field_1690.field_1881,
            this.bxlmatrogqhhngijwkl.field_1690.field_1849
         };
         String[] var15 = new String[]{"W", "A", "S", "D"};
         class_327 var16 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(8.0F, var5);
         class_327 var17 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(4.5F, var5);
         class_327 var18 = bzymntlblsnqldtneim.bgqurtxjxahwllrsdlj(6.0F, var5);
         var1.method_51448().pushMatrix();

         try {
            var1.method_51448().translate(var27, var28);
            var1.method_51448().scale(var5, var5);

            for (int var19 = 0; var19 < 4; var19++) {
               int var20 = var19 == 0 ? 21 : (var19 - 1) * 21;
               int var21 = var19 == 0 ? 0 : 21;
               String var22 = this.bgcrjuyzopvdoyevjbu.bmwcsftxhkayxvxszyk() ? var14[var19].method_16007().getString() : var15[var19];
               var22 = var16.method_27523(var22, 16);
               this.bkctflqpmnptkckehdv(var1, var19, var20, var21, 19, 19, var13 && this.bfxqezogxjgsojjjzvw(var14[var19]), var12);
               bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var16, var22, 8.0F, var20, 19, var21 + 5, -658948);
            }

            byte var29 = 42;
            if (this.bgawfclpoobvujcikym.bmwcsftxhkayxvxszyk()) {
               for (int var30 = 0; var30 < 2; var30++) {
                  int var31 = var30 * 32;
                  boolean var33 = var13 && GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var30) == 1;
                  this.bkctflqpmnptkckehdv(var1, var30 + 4, var31, var29, 29, 18, var33, var12);
                  bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var17, var30 == 0 ? "LMB" : "RMB", 4.5F, var31, 29, var29 + 2, -4740688);
                  int var23 = var13 ? (var30 == 0 ? this.bwwiwpftsqholzmpnds : this.bhdpnrtbylblhvtyuxz).bsshknuyotiunbabrqe(var10 / 1000000L) : 0;
                  bzymntlblsnqldtneim.bkctflqpmnptkckehdv(var1, var18, var23 + " CPS", 6.0F, var31, 29, var29 + 8, -658948);
               }

               var29 += 21;
            }

            if (this.bxjgqptzuqrzdvnacob.bmwcsftxhkayxvxszyk()) {
               this.bkctflqpmnptkckehdv(var1, 6, 0, var29, 61, 10, var13 && this.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1690.field_1903), var12);
               bzymntlblsnqldtneim.benumylyzzmtucdkghr(var1, 23, var29 + 5, 15, 1, 0, -4608818);
            }
         } finally {
            var1.method_51448().popMatrix();
         }
      } else {
         this.bjwvkqqpllaloispgvp.brtrqdjaojhkiehriqq(0, 0, 0, 0);
      }
   }

   private boolean bfxqezogxjgsojjjzvw(class_304 var1) {
      class_306 var2 = ((KeyMappingAccessor)var1).getKey();
      return var2.method_1442() == class_307.field_1672
         ? GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var2.method_1444()) == 1
         : var2.method_1442() == class_307.field_1668
            && var2.method_1444() >= 0
            && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2.method_1444());
   }

   private void bkctflqpmnptkckehdv(class_332 var1, int var2, int var3, int var4, int var5, int var6, boolean var7, float var8) {
      float var9 = var7 ? 1.0F : 0.0F;
      this.bnxikfkoxyknhuduyne[var2] = this.bbtupeirrwjrlpdumdn.bmwcsftxhkayxvxszyk()
         ? this.bnxikfkoxyknhuduyne[var2] + (var9 - this.bnxikfkoxyknhuduyne[var2]) * (1.0F - (float)Math.exp(-var8 * (var7 ? 32 : 18)))
         : var9;
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(
         var1,
         var3,
         var4,
         var5,
         var6,
         Math.min(6, var6 / 2),
         bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-434433514, bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bkgaukvkwotjvdxasmu), this.bnxikfkoxyknhuduyne[var2])
      );
   }
}
