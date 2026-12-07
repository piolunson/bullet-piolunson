package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bmvcicxvrzrtqyzcpvy;
import java.util.List;
import net.minecraft.class_2561;

public abstract class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private String bpxwjngpcajdkxpqbvj;
   private long bagcagdbsahtqoxqskb;

   protected benumylyzzmtucdkghr(String var1, String var2) {
      super(var1, var2, com.bulletclient.client.module.bkctflqpmnptkckehdv.CART, com.bulletclient.client.module.brtrqdjaojhkiehriqq.T1_INPUT);
   }

   @Override
   public final void bgqurtxjxahwllrsdlj(List<bmvcicxvrzrtqyzcpvy> var1) {
      super.bgqurtxjxahwllrsdlj(
         bmvcicxvrzrtqyzcpvy.normalize(var1).stream().map(var0 -> new bmvcicxvrzrtqyzcpvy(var0.key(), bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY)).toList()
      );
   }

   public final void bviurfmbtqwmmbqixyp() {
      if (this.blinkfsiqasmzxsynbj()) {
         this.bwozmanekcobhsxrjcd();
      }
   }

   protected final boolean blinkfsiqasmzxsynbj() {
      if (this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         if (!this.bxinoqzkznlxrsfwpll()) {
            this.setEnabled(true);
            if (this.blnkycjhotsdbmeggss()) {
               this.brqbikeliilxwbssqfw();
            }
         }

         return this.blnkycjhotsdbmeggss();
      } else {
         return false;
      }
   }

   protected void brqbikeliilxwbssqfw() {
   }

   protected abstract void bwozmanekcobhsxrjcd();

   protected final void bdbogxrrtsmjzecmpcg(String var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var2 = System.nanoTime();
         if (!var1.equals(this.bpxwjngpcajdkxpqbvj) || var2 - this.bagcagdbsahtqoxqskb >= 2000000000L) {
            this.bpxwjngpcajdkxpqbvj = var1;
            this.bagcagdbsahtqoxqskb = var2;
            this.bxlmatrogqhhngijwkl
               .field_1724
               .method_7353(
                  class_2561.method_43470(
                     "[" + com.bulletclient.client.module.bgwhwihbukxgcmfkmlw.bjjgvjuycdfylyejgkz(this.bbmhjtpwzmcvrguvfwy()) + "] " + var1
                  ),
                  false
               );
         }
      }
   }
}
