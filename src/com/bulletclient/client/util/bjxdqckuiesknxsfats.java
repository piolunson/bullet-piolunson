package com.bulletclient.client.util;

import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_310;

public final class bjxdqckuiesknxsfats {
   private final Object bxmdxfkrmuskoltqluc;
   private final bjxdqckuiesknxsfats.bkctflqpmnptkckehdv belnbioybjwntdnlkol;
   private final class_2338 bbffupcnzwwjajklmva;
   private final class_1297 bdtobjmhvqyhljgxntr;
   private final bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv brunfrdafyrtoygilqz;
   private bxdxhihvtwqgjhczqsu beuufevgexfuyuaouyr;
   private bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx bnyuyjycyvpzeracocp;
   private long bsmtgtulcwfvyfyzmlv;
   private int bgdyuecieifokdhxtpj;
   private long bgbczxjiqnefdvultiy = -1L;
   private boolean btiqkwgxxofhsylfcqi;

   public bjxdqckuiesknxsfats(
      Object var1, bjxdqckuiesknxsfats.bkctflqpmnptkckehdv var2, class_2338 var3, class_1297 var4, bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv var5
   ) {
      this.bxmdxfkrmuskoltqluc = var1;
      this.belnbioybjwntdnlkol = var2;
      this.bbffupcnzwwjajklmva = var3;
      this.bdtobjmhvqyhljgxntr = var4;
      this.brunfrdafyrtoygilqz = var5;
   }

   public int bfieodanhmxyuwsrexl() {
      return this.bgdyuecieifokdhxtpj;
   }

   public boolean bhwezstzghzqtclxwdc() {
      return this.beuufevgexfuyuaouyr != null && this.beuufevgexfuyuaouyr.bhwezstzghzqtclxwdc();
   }

   public bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bfrijkxejzlqbghxutl() {
      if (this.beuufevgexfuyuaouyr != null && this.beuufevgexfuyuaouyr.bhwezstzghzqtclxwdc() && this.bbffupcnzwwjajklmva != null) {
         this.belnbioybjwntdnlkol
            .bicmvmimifigihhqnyk()
            .bvgzgwrclrwtmyyzdmz(this.belnbioybjwntdnlkol.bicmvmimifigihhqnyk().bvophianfmxfommakaa(this.bbffupcnzwwjajklmva));
      }

      if (this.btiqkwgxxofhsylfcqi) {
         class_310 var1 = class_310.method_1551();
         long var2 = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(var1.field_1724, var1.field_1687);
         if (var2 <= this.bgbczxjiqnefdvultiy) {
            return waitFor("Waiting for received free inventory space; the container goal is retained");
         }

         this.btiqkwgxxofhsylfcqi = false;
      }

      if (this.beuufevgexfuyuaouyr == null) {
         this.beuufevgexfuyuaouyr = new bxdxhihvtwqgjhczqsu(
            this.bxmdxfkrmuskoltqluc, var1x -> bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv(var1x, this.brunfrdafyrtoygilqz)
         );
      }

      String var4 = this.bdtobjmhvqyhljgxntr == null ? "build:" + this.bbffupcnzwwjajklmva.method_10063() : "cart:" + this.bdtobjmhvqyhljgxntr.method_5628();
      if (this.beuufevgexfuyuaouyr.blmxiusrvxqabqbxzwm()) {
         if (this.bnyuyjycyvpzeracocp == null) {
            if (!bzjtgsqmhfsoakmwffy.bvpbavapeyrjuwbhusa()) {
               return waitFor("Waiting for the previous native container response");
            }

            this.bnyuyjycyvpzeracocp = bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this.bxmdxfkrmuskoltqluc, var4);
         }

         bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var7 = this.bdtobjmhvqyhljgxntr == null
            ? this.belnbioybjwntdnlkol.bicmvmimifigihhqnyk().bcudvbdttacvnqiwvuu(this.bbffupcnzwwjajklmva)
            : this.belnbioybjwntdnlkol.bicmvmimifigihhqnyk().bwneuuknicpsalbtyhj(this.bdtobjmhvqyhljgxntr);
         if (bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(this.bxmdxfkrmuskoltqluc, this.bnyuyjycyvpzeracocp)) {
            this.beuufevgexfuyuaouyr.bkctflqpmnptkckehdv(this.bnyuyjycyvpzeracocp);
            this.bnyuyjycyvpzeracocp = null;
            this.bsmtgtulcwfvyfyzmlv = System.nanoTime();
            return waitFor("Waiting for the received container contents");
         } else if (var7.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
            if (!bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(this.bxmdxfkrmuskoltqluc, this.bnyuyjycyvpzeracocp)) {
               return waitFor("Waiting for the unresolved native container interaction");
            } else {
               this.bnyuyjycyvpzeracocp = null;
               bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw var3 = this.bdtobjmhvqyhljgxntr == null
                  ? this.belnbioybjwntdnlkol.bkctflqpmnptkckehdv(var4, this.bbffupcnzwwjajklmva, true)
                  : this.belnbioybjwntdnlkol.benumylyzzmtucdkghr(var4, this.bdtobjmhvqyhljgxntr);
               if (var3.state() == bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED) {
                  return bhwfqjppgafybrdswnz(var3.message());
               } else if (var3.state() == bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED) {
                  return waitFor("Retrying container access: " + var3.message());
               } else {
                  return var3.state() == bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.NEED_ITEM ? bcuesxoifukoikdxaqm(var3.item()) : waitFor(var3.message());
               }
            }
         } else {
            return var7.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE ? waitFor("Waiting for the captured container submission") : var7;
         }
      } else {
         this.beuufevgexfuyuaouyr.bluuiquyrxnbqhimaxv();
         switch (this.beuufevgexfuyuaouyr.bmqlibehzqxezwdxufh()) {
            case COMPLETE:
               if (this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()
                  && class_310.method_1551().field_1724.field_7512 == class_310.method_1551().field_1724.field_7498) {
                  return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(
                     bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE, "Exact contents and container settings verified", ""
                  );
               }

               return waitFor("Closing the verified container");
            case NEED_ITEM:
               String var6 = this.beuufevgexfuyuaouyr.bdcagoekbyiabhuvder();
               this.bgdyuecieifokdhxtpj = this.beuufevgexfuyuaouyr.bfieodanhmxyuwsrexl();
               if (!this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()) {
                  return bhwfqjppgafybrdswnz("Cannot safely close the container for more supplies");
               }

               this.beuufevgexfuyuaouyr = null;
               this.bnyuyjycyvpzeracocp = null;
               return bcuesxoifukoikdxaqm(var6);
            case NEED_SPACE:
               class_310 var5 = class_310.method_1551();
               if (this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw() && var5.field_1724.field_7512 == var5.field_1724.field_7498) {
                  this.bgbczxjiqnefdvultiy = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(var5.field_1724, var5.field_1687);
                  this.btiqkwgxxofhsylfcqi = true;
                  this.beuufevgexfuyuaouyr = null;
                  this.bnyuyjycyvpzeracocp = null;
                  return waitFor("Waiting for received free inventory space; the container goal is retained");
               }

               return waitFor("Finishing the owned menu before waiting for inventory space");
            case FAILED:
               return bhwfqjppgafybrdswnz(this.beuufevgexfuyuaouyr.reason());
            case WAIT_CONTENT:
               if (System.nanoTime() - this.bsmtgtulcwfvyfyzmlv > 10000000000L) {
                  return bhwfqjppgafybrdswnz("No complete fresh container response; the inventory will not be guessed");
               }
               break;
            case NEED_REOPEN:
               this.bnyuyjycyvpzeracocp = null;
         }

         return waitFor(this.beuufevgexfuyuaouyr.reason());
      }
   }

   public boolean bplhdgtyugdracryfgw() {
      return this.beuufevgexfuyuaouyr == null || this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw();
   }

   public void bxxgsmyvidevkkoxpxf() {
      if (this.beuufevgexfuyuaouyr != null && this.beuufevgexfuyuaouyr.bplhdgtyugdracryfgw()) {
         this.beuufevgexfuyuaouyr = null;
         this.bnyuyjycyvpzeracocp = null;
      }
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bhwfqjppgafybrdswnz(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED, var0, "");
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx bcuesxoifukoikdxaqm(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM, "Need more " + var0, var0);
   }

   private static bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx waitFor(String var0) {
      return new bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx(bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.WAITING, var0, "");
   }

   public interface bkctflqpmnptkckehdv {
      bmsiagvvqmtpsklemjm bicmvmimifigihhqnyk();

      bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(String var1, class_2338 var2, boolean var3);

      bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(String var1, class_1297 var2);
   }
}
