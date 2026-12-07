package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.EntityAccessor;
import com.bulletclient.client.util.bowbyjwdlahookjtrcy;
import com.bulletclient.client.util.bpibbbilqwospechzkq;
import com.bulletclient.client.util.bqkqvgrdkneczhplnqo;
import com.bulletclient.client.util.bvyqvzzkmkcvmcmkapj;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_2338;
import net.minecraft.class_5134;
import net.minecraft.class_634;
import net.minecraft.class_640;

public class bduerghvnfxovuowvek extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bduerghvnfxovuowvek buokewurokpjtoncqkw;
   private final bpibbbilqwospechzkq<class_1511> bqgbafsuxplidhsmmmt = new bpibbbilqwospechzkq<>();
   private static final bowbyjwdlahookjtrcy bkwramhfaamvfuowhmz = new bowbyjwdlahookjtrcy();
   private final bpibbbilqwospechzkq.bkctflqpmnptkckehdv<class_1511> bzbzouesqkhrvpxlmpi = new bpibbbilqwospechzkq.bkctflqpmnptkckehdv<class_1511>() {
      public boolean bkctflqpmnptkckehdv(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, class_1511 var3) {
         if (var1.same(bduerghvnfxovuowvek.this.bldlzaphywjcdkfnwdd())
            && var3.method_73183() == bduerghvnfxovuowvek.this.bxlmatrogqhhngijwkl.field_1687
            && var3.method_5628() == var2
            && !var3.method_31481()
            && bduerghvnfxovuowvek.this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2) == var3) {
            var3.method_31472();
            if (var3.method_31481()) {
               bqkqvgrdkneczhplnqo.bgwhwihbukxgcmfkmlw(var3);
            }

            return var3.method_31481();
         } else {
            return false;
         }
      }

      public boolean benumylyzzmtucdkghr(bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1, int var2, class_1511 var3) {
         if (var1.sameWorldAndConnection(bduerghvnfxovuowvek.this.bldlzaphywjcdkfnwdd())
            && var3.method_73183() == bduerghvnfxovuowvek.this.bxlmatrogqhhngijwkl.field_1687
            && var3.method_5628() == var2) {
            class_1297 var4 = bduerghvnfxovuowvek.this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2);
            if (var4 != null) {
               return var4 != var3 || !var3.method_31481();
            } else {
               if (var3.method_31481()) {
                  ((EntityAccessor)var3).bullet$unsetRemoved();
               }

               bduerghvnfxovuowvek.this.bxlmatrogqhhngijwkl.field_1687.method_53875(var3);
               return bduerghvnfxovuowvek.this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2) == var3 && !var3.method_31481();
            }
         } else {
            return false;
         }
      }
   };
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bouycvdjxqpywblzlci;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgdjvlmqcoxnoclrmxc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bysnnkagepfixpyfgfi;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbfmppvievssttpasef;

   public bduerghvnfxovuowvek() {
      super(
         "CrystalOptimizer",
         "Breaks crystals client side",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      buokewurokpjtoncqkw = this;
      this.bxlrbwggitbjmynjyzm(-1);
      this.bouycvdjxqpywblzlci = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Delay", 0.0, 0.0, 5.0, true));
      this.bgdjvlmqcoxnoclrmxc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Own Only", true));
      this.bysnnkagepfixpyfgfi = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Resync", true));
      this.bbfmppvievssttpasef = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Resync Ticks", 20.0, 5.0, 60.0, true), this.bysnnkagepfixpyfgfi::bmwcsftxhkayxvxszyk
      );
   }

   public static bduerghvnfxovuowvek byrbaowwyxgnydrqiqn() {
      return buokewurokpjtoncqkw;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bqgbafsuxplidhsmmmt.benumylyzzmtucdkghr(this.bldlzaphywjcdkfnwdd(), this.bzbzouesqkhrvpxlmpi);
   }

   public void bkctflqpmnptkckehdv(class_1297 var1, boolean var2) {
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl != null && this.bxlmatrogqhhngijwkl.method_18854()) {
         if (var1 instanceof class_1511 var3) {
            if (!this.bgdjvlmqcoxnoclrmxc.bmwcsftxhkayxvxszyk() || var2) {
               bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var4 = this.bldlzaphywjcdkfnwdd();
               this.bqgbafsuxplidhsmmmt.bkctflqpmnptkckehdv(var4, this.bzbzouesqkhrvpxlmpi);
               if (var4 != null && var4.active() && var3.method_73183() == this.bxlmatrogqhhngijwkl.field_1687) {
                  if (bvyqvzzkmkcvmcmkapj.bkqwgsrictoqtiazwbn(this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_23721))) {
                     this.biljdfeirulqaqeznfl();
                     this.bqgbafsuxplidhsmmmt
                        .bkctflqpmnptkckehdv(
                           var4,
                           var3.method_5628(),
                           var3,
                           this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                           System.nanoTime(),
                           (int)this.bouycvdjxqpywblzlci.bhjfvyxsgudcgswdbor(),
                           this.bysnnkagepfixpyfgfi.bmwcsftxhkayxvxszyk(),
                           (int)this.bbfmppvievssttpasef.bhjfvyxsgudcgswdbor(),
                           true,
                           this.bzbzouesqkhrvpxlmpi
                        );
                  }
               }
            }
         }
      }
   }

   public void bcebykedvxwksxbvczp(int var1) {
      bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var2 = this.bldlzaphywjcdkfnwdd();
      if (var2 != null) {
         this.benumylyzzmtucdkghr(var2.world(), var2.connection(), var1);
      }
   }

   public void benumylyzzmtucdkghr(Object var1, Object var2, int var3) {
      bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var4 = this.bldlzaphywjcdkfnwdd();
      if (this.bxlmatrogqhhngijwkl != null && this.bxlmatrogqhhngijwkl.method_18854()) {
         if (var4 != null) {
            bkwramhfaamvfuowhmz.bkctflqpmnptkckehdv(var4.world(), var4.connection(), var1, var2, var3);
         }

         this.bqgbafsuxplidhsmmmt.bkctflqpmnptkckehdv(var4, var1, var2, var3, System.nanoTime(), this.bzbzouesqkhrvpxlmpi);
      }
   }

   public static bowbyjwdlahookjtrcy.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(Object var0, int var1) {
      bduerghvnfxovuowvek var2 = buokewurokpjtoncqkw;
      if (var2 != null && var2.bxlmatrogqhhngijwkl != null && var2.bxlmatrogqhhngijwkl.method_18854()) {
         bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var3 = var2.bldlzaphywjcdkfnwdd();
         return var3 != null && var3.active() && var0 == var3.world() ? bkwramhfaamvfuowhmz.bhchzcpptyvoksmewkr(var3.world(), var3.connection(), var1) : null;
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bowbyjwdlahookjtrcy.bkctflqpmnptkckehdv var0) {
      bduerghvnfxovuowvek var1 = buokewurokpjtoncqkw;
      if (var1 != null && var1.bxlmatrogqhhngijwkl != null && var1.bxlmatrogqhhngijwkl.method_18854()) {
         bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var2 = var1.bldlzaphywjcdkfnwdd();
         return var2 != null && var2.active() && bkwramhfaamvfuowhmz.bkctflqpmnptkckehdv(var0, var2.world(), var2.connection());
      } else {
         return false;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx var1 = this.bldlzaphywjcdkfnwdd();
      this.bqgbafsuxplidhsmmmt.bkctflqpmnptkckehdv(var1, this.bzbzouesqkhrvpxlmpi);
      if (var1 != null && var1.active()) {
         this.biljdfeirulqaqeznfl();
         this.bqgbafsuxplidhsmmmt
            .bkctflqpmnptkckehdv(
               var1,
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               System.nanoTime(),
               this.bysnnkagepfixpyfgfi.bmwcsftxhkayxvxszyk(),
               (int)this.bbfmppvievssttpasef.bhjfvyxsgudcgswdbor(),
               this.bzbzouesqkhrvpxlmpi
            );
      } else {
         bkwramhfaamvfuowhmz.bupjcdexpmkvgzzrtxp();
      }
   }

   private bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx bldlzaphywjcdkfnwdd() {
      if (this.bxlmatrogqhhngijwkl == null) {
         return null;
      } else {
         class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
         return new bpibbbilqwospechzkq.bvvjsfohvxmiundfxqx(
            this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var1 == null ? null : var1.method_48296()
         );
      }
   }

   private void biljdfeirulqaqeznfl() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      if (var1 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_640 var2 = var1.method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
         if (var2 != null) {
            this.bqgbafsuxplidhsmmmt.btcdoltxnrjpmsytoay(var2.method_2959());
         }
      }
   }

   public boolean bvvjsfohvxmiundfxqx(class_1511 var1) {
      return var1 != null && this.bqgbafsuxplidhsmmmt.bkctflqpmnptkckehdv(this.bldlzaphywjcdkfnwdd(), var2 -> var2 == var1 && this.bsxubcxqdnuuobulofm(var2));
   }

   public static boolean bkctflqpmnptkckehdv(Object var0, class_2338 var1) {
      bduerghvnfxovuowvek var2 = buokewurokpjtoncqkw;
      if (var2 != null && var1 != null && var2.bxlmatrogqhhngijwkl != null && var0 == var2.bxlmatrogqhhngijwkl.field_1687) {
         class_2338 var3 = var1.method_10084();
         return var2.bqgbafsuxplidhsmmmt
            .bkctflqpmnptkckehdv(var2.bldlzaphywjcdkfnwdd(), var2x -> var2x.method_24515().equals(var3) && var2.bsxubcxqdnuuobulofm(var2x));
      } else {
         return false;
      }
   }

   private boolean bsxubcxqdnuuobulofm(class_1511 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687) {
         class_1297 var2 = this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628());
         return var2 == null || var2 == var1 && var1.method_31481();
      } else {
         return false;
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      int var1 = this.bqgbafsuxplidhsmmmt.bkaydfuqjlhfkmmnsup();
      int var2 = this.bqgbafsuxplidhsmmmt.beejcpxpmzlotswealt();
      return var1 == 0 && var2 == 0 ? null : "queued " + var1 + " / predicted " + var2;
   }
}
