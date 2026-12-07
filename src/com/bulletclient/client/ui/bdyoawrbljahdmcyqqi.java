package com.bulletclient.client.ui;

import com.bulletclient.client.util.bwssdshpmgxymetfwqn;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bdyoawrbljahdmcyqqi {
   private static final int bfpinudifibnoljbjpn = 13;
   private static final int blwxspmmojeuuyjohgl = 4;
   private static final int bwyyvzgieexedsrclae = 6;
   private final List<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> bzfiircdyvcnjpjmcdv = new ArrayList();
   private final List<int[]> bcjnpmwzvxwalhlugpk = new ArrayList();
   private int height;

   public int bkctflqpmnptkckehdv(class_327 var1, int var2, int var3) {
      this.bzfiircdyvcnjpjmcdv.clear();
      this.bcjnpmwzvxwalhlugpk.clear();
      this.height = 0;

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var5 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         if (var5.bpzyyauqciiiyumfkiv()
            && com.bulletclient.client.module.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var5, var5.btdhuxcmuxpnhrtwtix())
            && (
               bssjifcbliuubueddkh.bvyqvzzkmkcvmcmkapj(var5.bbmhjtpwzmcvrguvfwy())
                  || bssjifcbliuubueddkh.bvyqvzzkmkcvmcmkapj(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var5.bbmhjtpwzmcvrguvfwy()))
            )) {
            this.bzfiircdyvcnjpjmcdv.add(var5);
         }
      }

      if (this.bzfiircdyvcnjpjmcdv.isEmpty()) {
         return 0;
      } else {
         int var10 = 8;
         int var11 = var3;
         int var6 = var2 - 8;

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var8 : this.bzfiircdyvcnjpjmcdv) {
            int var9 = var1.method_1727(com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var8.bbmhjtpwzmcvrguvfwy())) + 12;
            if (var10 > 8 && var10 + var9 > var6) {
               var10 = 8;
               var11 += 17;
            }

            this.bcjnpmwzvxwalhlugpk.add(new int[]{var10, var11, var9});
            var10 += var9 + 4;
         }

         this.height = var11 + 13 - var3;
         return this.height;
      }
   }

   public void bfxqezogxjgsojjjzvw(class_332 var1, class_327 var2, int var3, int var4) {
      int var5 = bxlrbwggitbjmynjyzm.accent();

      for (int var6 = 0; var6 < this.bzfiircdyvcnjpjmcdv.size(); var6++) {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var7 = (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)this.bzfiircdyvcnjpjmcdv.get(var6);
         int[] var8 = (int[])this.bcjnpmwzvxwalhlugpk.get(var6);
         boolean var9 = var7.bevhdrdxcaanqqemhim();
         boolean var10 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var8[0], var8[1], var8[2], 13);
         int var11 = var9 ? var5 & 16777215 | (var10 ? 170 : 119) << 24 : (var10 ? bxlrbwggitbjmynjyzm.baudwcsmrlbdwdxzaec : 452984831);
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var8[0], var8[1], var8[2], 13, 3, var11);
         if (var9) {
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var8[0], var8[1], var8[2], 13, 3, var5 & 16777215 | 1426063360);
         }

         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var2,
            com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(var7.bbmhjtpwzmcvrguvfwy()),
            var8[0],
            var8[2],
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, var8[1], 13),
            var9 ? bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc : bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
         );
      }
   }

   public com.bulletclient.client.module.bvvjsfohvxmiundfxqx bvophianfmxfommakaa(int var1, int var2) {
      for (int var3 = 0; var3 < this.bzfiircdyvcnjpjmcdv.size() && var3 < this.bcjnpmwzvxwalhlugpk.size(); var3++) {
         int[] var4 = (int[])this.bcjnpmwzvxwalhlugpk.get(var3);
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, var4[0], var4[1], var4[2], 13)) {
            return (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)this.bzfiircdyvcnjpjmcdv.get(var3);
         }
      }

      return null;
   }

   public boolean bdmvtagzavpyabgrtov(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < this.bzfiircdyvcnjpjmcdv.size(); var4++) {
         int[] var5 = (int[])this.bcjnpmwzvxwalhlugpk.get(var4);
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, var5[0], var5[1], var5[2], 13)) {
            if (var3 == 0) {
               ((com.bulletclient.client.module.bvvjsfohvxmiundfxqx)this.bzfiircdyvcnjpjmcdv.get(var4)).bcrjzecsrhrdfmjliwi();
            } else if (var3 == 1) {
               ((com.bulletclient.client.module.bvvjsfohvxmiundfxqx)this.bzfiircdyvcnjpjmcdv.get(var4)).bxncoqjatpdqxpxgouc(false);
            }

            return true;
         }
      }

      return false;
   }

   public bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv bfugmedycevortpxcvp() {
      if (this.height > 0 && !this.bcjnpmwzvxwalhlugpk.isEmpty()) {
         int var1 = Integer.MAX_VALUE;
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MIN_VALUE;
         int var4 = Integer.MIN_VALUE;

         for (int[] var6 : this.bcjnpmwzvxwalhlugpk) {
            if (var6[2] > 0) {
               var1 = Math.min(var1, var6[0]);
               var2 = Math.min(var2, var6[1]);
               var3 = Math.max(var3, var6[0] + var6[2]);
               var4 = Math.max(var4, var6[1] + 13);
            }
         }

         return var3 > var1 && var4 > var2 ? new bwssdshpmgxymetfwqn.bkctflqpmnptkckehdv(var1, var2, var3 - var1, var4 - var2) : null;
      } else {
         return null;
      }
   }

   public int getHeight() {
      return this.height;
   }
}
