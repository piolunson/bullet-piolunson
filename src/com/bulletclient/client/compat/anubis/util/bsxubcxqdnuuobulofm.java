package com.bulletclient.client.compat.anubis.util;

import com.bulletclient.client.mixin.AnubisFoodKeyMappingAccessor;
import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import net.minecraft.class_10185;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class bsxubcxqdnuuobulofm {
   private bsxubcxqdnuuobulofm() {
   }

   public static boolean bofhgapduicxdmdbfro() {
      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var0 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      return var0 != null && var0.bxvrbfbzqidksgmjvzy();
   }

   public static boolean brswtwdswihnxfbljbn() {
      com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var0 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
      return com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         || var0 != null && var0.blnkycjhotsdbmeggss() && var0.bykvcgbspnnsftomkng();
   }

   public static boolean bygchxdgjprclvmnxil() {
      class_746 var0 = class_310.method_1551().field_1724;
      return var0 != null && var0.method_6115() && !var0.method_6030().method_7960() && var0.method_6030().method_57826(class_9334.field_50075);
   }

   public static boolean bsxubcxqdnuuobulofm(class_1657 var0) {
      class_310 var1 = class_310.method_1551();
      return bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var0, var1.field_1687, var0.field_6012);
   }

   public static boolean bsxubcxqdnuuobulofm(class_310 var0, class_746 var1) {
      return !var1.method_6115()
         && !var1.method_3144()
         && !var0.field_1761.method_2923()
         && !brtrqdjaojhkiehriqq(var1)
         && !bkctflqpmnptkckehdv(var0.field_1690.field_1831)
         && !bkctflqpmnptkckehdv(var0.field_1690.field_1869);
   }

   private static boolean brtrqdjaojhkiehriqq(class_746 var0) {
      class_10185 var1 = ((LocalPlayerSentStateAccessor)var0).bullet$getLastSentInput();
      return bvvjsfohvxmiundfxqx.bsxubcxqdnuuobulofm(var0.method_5854()) && (var1.comp_3159() != var1.comp_3160() || var1.comp_3161() != var1.comp_3162());
   }

   private static boolean bkctflqpmnptkckehdv(class_304 var0) {
      return ((AnubisFoodKeyMappingAccessor)var0).anubis$foodClickCount() > 0;
   }

   public static boolean btktsyzjpevueiiqpxe(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      return !bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(var0);
   }

   public static void bzujzkwqutjsgvveokp(class_310 var0) {
      while (var0.field_1690.field_1886.method_1436()) {
      }
   }

   public static final class benumylyzzmtucdkghr {
      private final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bxpehjloldaahicoipb;

      public benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1) {
         this.bxpehjloldaahicoipb = var1;
      }

      public boolean brdmrfeixepxqautxdi(class_310 var1) {
         try {
            bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
               this.bxpehjloldaahicoipb,
               var1.field_1690.field_1904,
               true,
               com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.USE
            );
            return true;
         } catch (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr var3) {
            return false;
         }
      }

      public void bqvdvpmbaqjnapcphxm(class_310 var1) {
         bduerghvnfxovuowvek.bdyoawrbljahdmcyqqi(this.bxpehjloldaahicoipb);
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private final com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bbyuxtrxsfyvpegpdtn;
      private class_746 bqiqwgcwfiqfcqiznbm;
      private Object bqvfnbleutdmpguxhqn;
      private Object bvgzgwrclrwtmyyzdmz;
      private int bgzvrxfezketqqsmfir = -1;
      private int bbetrdckynclfdnnmzd = -1;

      public bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var1) {
         this.bbyuxtrxsfyvpegpdtn = var1;
      }

      public boolean benumylyzzmtucdkghr(class_746 var1, int var2) {
         class_310 var3 = class_310.method_1551();
         if (class_1661.method_7380(var2)
            && var1 == var3.field_1724
            && !bsxubcxqdnuuobulofm.bofhgapduicxdmdbfro()
            && !bsxubcxqdnuuobulofm.brswtwdswihnxfbljbn()) {
            class_1661 var4 = var1.method_31548();
            if (this.bsuyzaoqwgswiuksfin() && (!this.bimobfjadcpavqmkrgb(var3) || var4.method_67532() != this.bbetrdckynclfdnnmzd)) {
               this.brdgezmvynkdlztcttg();
            }

            if (var4.method_67532() == var2 && !this.bsuyzaoqwgswiuksfin()) {
               return true;
            } else {
               if (!this.bsuyzaoqwgswiuksfin()) {
                  this.bgzvrxfezketqqsmfir = var4.method_67532();
                  this.bqiqwgcwfiqfcqiznbm = var1;
                  this.bqvfnbleutdmpguxhqn = var3.field_1687;
                  this.bvgzgwrclrwtmyyzdmz = var3.method_1562();
               }

               this.bbetrdckynclfdnnmzd = var2;
               var4.method_61496(var2);
               return true;
            }
         } else {
            return false;
         }
      }

      private boolean bsuyzaoqwgswiuksfin() {
         return this.bbetrdckynclfdnnmzd != -1;
      }

      private boolean bimobfjadcpavqmkrgb(class_310 var1) {
         return this.bqiqwgcwfiqfcqiznbm != null
            && var1.field_1724 == this.bqiqwgcwfiqfcqiznbm
            && var1.field_1687 == this.bqvfnbleutdmpguxhqn
            && var1.method_1562() == this.bvgzgwrclrwtmyyzdmz;
      }

      public void bkctflqpmnptkckehdv(class_310 var1, boolean var2) {
         if (this.bsuyzaoqwgswiuksfin()) {
            if (this.bimobfjadcpavqmkrgb(var1) && !bsxubcxqdnuuobulofm.bofhgapduicxdmdbfro()) {
               if (!var2
                  || this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() != this.bbetrdckynclfdnnmzd
                  || this.bgzvrxfezketqqsmfir == this.bbetrdckynclfdnnmzd) {
                  this.brdgezmvynkdlztcttg();
               } else if (!bsxubcxqdnuuobulofm.brswtwdswihnxfbljbn()
                  && var1.field_1755 == null
                  && !bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(this.bqiqwgcwfiqfcqiznbm)) {
                  com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.benumylyzzmtucdkghr(
                     this.bbyuxtrxsfyvpegpdtn,
                     com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv.SLOT,
                     () -> this.bfxqezogxjgsojjjzvw(var1, var2)
                  );
               }
            } else {
               this.brdgezmvynkdlztcttg();
            }
         }
      }

      public void benumylyzzmtucdkghr(class_310 var1, boolean var2) {
         if (this.bsuyzaoqwgswiuksfin()) {
            if (var2
               && this.bimobfjadcpavqmkrgb(var1)
               && this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() == this.bbetrdckynclfdnnmzd
               && this.bgzvrxfezketqqsmfir != this.bbetrdckynclfdnnmzd
               && !bsxubcxqdnuuobulofm.bofhgapduicxdmdbfro()) {
               com.bulletclient.client.compat.anubis.module.impl.donutmacros.bssjifcbliuubueddkh.bkctflqpmnptkckehdv(
                  this.bbyuxtrxsfyvpegpdtn, () -> this.bfxqezogxjgsojjjzvw(var1, var2)
               );
            }

            this.brdgezmvynkdlztcttg();
         }
      }

      private void bfxqezogxjgsojjjzvw(class_310 var1, boolean var2) {
         if (var2
            && this.bimobfjadcpavqmkrgb(var1)
            && !bsxubcxqdnuuobulofm.bofhgapduicxdmdbfro()
            && this.bqiqwgcwfiqfcqiznbm.method_31548().method_67532() == this.bbetrdckynclfdnnmzd
            && this.bgzvrxfezketqqsmfir != this.bbetrdckynclfdnnmzd) {
            this.bqiqwgcwfiqfcqiznbm.method_31548().method_61496(this.bgzvrxfezketqqsmfir);
         }

         this.brdgezmvynkdlztcttg();
      }

      public void brdgezmvynkdlztcttg() {
         this.bqiqwgcwfiqfcqiznbm = null;
         this.bqvfnbleutdmpguxhqn = this.bvgzgwrclrwtmyyzdmz = null;
         this.bgzvrxfezketqqsmfir = this.bbetrdckynclfdnnmzd = -1;
      }
   }
}
