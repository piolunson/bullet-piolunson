package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.util.bnqzpnptqapaitarjbr;
import com.bulletclient.client.util.btdhkioymrihypufata;
import net.minecraft.class_5498;

public class bdyoawrbljahdmcyqqi extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bdyoawrbljahdmcyqqi brnowwjcfcvqpyhvspf;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw brwfyozrjylcmtknobp = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Hold", "Hold", "Toggle")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfqydrpxzpnodgpvysw = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Perspective", "Rear", "Rear", "Front", "Current")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bogubkiwabxivzufzdu = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Sensitivity", 1.0, 0.25, 2.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beagitgzybkyrphcerw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Camera Distance", 4.0, 1.0, 8.0, false, 0.25)
   );
   private final bnqzpnptqapaitarjbr bvhcmafxmjokbzljtyh = new bnqzpnptqapaitarjbr();
   private final btdhkioymrihypufata bmgvgkrywamjsusjwzc = new btdhkioymrihypufata();

   public bdyoawrbljahdmcyqqi() {
      super(
         "FreeLook",
         "Hold to orbit the camera without turning the body",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      brnowwjcfcvqpyhvspf = this;
   }

   public static bdyoawrbljahdmcyqqi btscrllywmtuiyionwn() {
      return brnowwjcfcvqpyhvspf;
   }

   @Override
   public boolean bskzrjfcvtzugwlbewp() {
      return this.brwfyozrjylcmtknobp.bzasaihdbjxonxhsoky("Hold");
   }

   @Override
   public void bkctflqpmnptkckehdv(boolean var1, boolean var2) {
      this.benumylyzzmtucdkghr(var1, var2, this.bxlmatrogqhhngijwkl.method_1569());
   }

   @Override
   public void benumylyzzmtucdkghr(boolean var1, boolean var2, boolean var3) {
      if (this.bskzrjfcvtzugwlbewp()) {
         if (!var3) {
            if (this.blnkycjhotsdbmeggss() || var2) {
               this.bmgvgkrywamjsusjwzc.bawlwlossxhpwemchrl();
            }

            super.benumylyzzmtucdkghr(false, var2, false);
         } else {
            boolean var4 = this.bmgvgkrywamjsusjwzc
               .bkctflqpmnptkckehdv(var1 && this.bcfrhaceimsewmwuilb(), var2, this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
            super.benumylyzzmtucdkghr(var4, var2, true);
         }
      }
   }

   @Override
   public void bcfzomvgwsgotwxspjc() {
      super.bcfzomvgwsgotwxspjc();
      this.bmgvgkrywamjsusjwzc.bkctflqpmnptkckehdv(false, false, this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687);
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      if (!this.bcfrhaceimsewmwuilb()) {
         if (this.bskzrjfcvtzugwlbewp()) {
            this.bmgvgkrywamjsusjwzc.bawlwlossxhpwemchrl();
         }

         this.setEnabled(false);
      } else {
         class_5498 var1 = this.bxlmatrogqhhngijwkl.field_1690.method_31044();
         class_5498 var2 = this.bfqydrpxzpnodgpvysw.bzasaihdbjxonxhsoky("Rear")
            ? class_5498.field_26665
            : (this.bfqydrpxzpnodgpvysw.bzasaihdbjxonxhsoky("Front") ? class_5498.field_26666 : var1);
         this.bvhcmafxmjokbzljtyh
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724.method_36454(),
               this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
               var1,
               var2
            );
         if (!this.bvhcmafxmjokbzljtyh.bxdqzobyltkxlokvcvp(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
            if (this.bskzrjfcvtzugwlbewp()) {
               this.bmgvgkrywamjsusjwzc.bawlwlossxhpwemchrl();
            }

            this.setEnabled(false);
         } else {
            if (var2 != var1) {
               this.bxlmatrogqhhngijwkl.field_1690.method_31043(var2);
            }
         }
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bueesckadbatsjeyhru();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (!this.bzczwtgioeqvyxrgpkr()) {
         this.setEnabled(false);
      }
   }

   public boolean bzczwtgioeqvyxrgpkr() {
      if (this.blnkycjhotsdbmeggss()
         && this.bcfrhaceimsewmwuilb()
         && this.bvhcmafxmjokbzljtyh.bxdqzobyltkxlokvcvp(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687)) {
         this.bvhcmafxmjokbzljtyh.bpskbznkvmhcbkdfnsl(this.bxlmatrogqhhngijwkl.field_1690.method_31044());
         return true;
      } else {
         if (this.blnkycjhotsdbmeggss() && this.bskzrjfcvtzugwlbewp()) {
            this.bmgvgkrywamjsusjwzc.bawlwlossxhpwemchrl();
         }

         this.bueesckadbatsjeyhru();
         return false;
      }
   }

   private boolean bcfrhaceimsewmwuilb() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1690 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()) {
         bzkstwxwvmfnbzwwxya var1 = bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         return var1 == null || !var1.blnkycjhotsdbmeggss();
      } else {
         return false;
      }
   }

   private void bueesckadbatsjeyhru() {
      if (this.bxlmatrogqhhngijwkl.field_1690 != null && this.bvhcmafxmjokbzljtyh.bgwhohbsujpuiemlvcw(this.bxlmatrogqhhngijwkl.field_1690.method_31044())) {
         this.bxlmatrogqhhngijwkl.field_1690.method_31043((class_5498)this.bvhcmafxmjokbzljtyh.bnkmqjmoegjganrosow());
      }

      this.bvhcmafxmjokbzljtyh.bupjcdexpmkvgzzrtxp();
   }

   public boolean bvgzgwrclrwtmyyzdmz(double var1, double var3) {
      if (!this.bzczwtgioeqvyxrgpkr()) {
         return false;
      } else {
         this.bvhcmafxmjokbzljtyh.batqmzqcbmuzfjtbnmu(var1, var3, this.bogubkiwabxivzufzdu.bhjfvyxsgudcgswdbor());
         return true;
      }
   }

   public float bfvpiiyqivdlacirlnb() {
      return this.bvhcmafxmjokbzljtyh.yaw();
   }

   public float bozgtuqsciwaxlezjmf() {
      return this.bvhcmafxmjokbzljtyh.pitch();
   }

   public double bhubcjtuikebiccmlwi() {
      return this.beagitgzybkyrphcerw.bhjfvyxsgudcgswdbor();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bskzrjfcvtzugwlbewp()
         ? "Hold your bind to look around; release returns to the body view."
         : "Toggle your bind to look around; toggle again to return to the body view.";
   }
}
