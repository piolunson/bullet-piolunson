package com.bulletclient.client.util;

import net.minecraft.class_490;

public abstract class bzxzbctpbvwkebephnx extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   protected final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpubhpxnfhtenvtorpk = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(
      "Advanced", false
   );
   protected final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsjxqqqyctfyenwvjon;
   protected final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bktdhfuudigmlimciec;
   protected final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz baykwwqvddqlyuifdcv;
   private Object brunfjlqjtmxsooqzzx;
   private Object bbwluwvbnlkfmhisxfy;
   private Object bmvzrzkeketbzabjbig;
   private boolean bradhfozchhmljjlpqi;
   private long bgcrjmvxslrazohqmjo;

   protected bzxzbctpbvwkebephnx(String var1, String var2, double var3, double var5, boolean var7) {
      this(var1, var2, var3, var5, var7, "Stop");
   }

   protected bzxzbctpbvwkebephnx(String var1, String var2, double var3, double var5, boolean var7, String var8) {
      super(var1, var2, com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP, com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED);
      this.bktdhfuudigmlimciec = new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Slot Mode", var8, "Stop", "No Move", "Blatant");
      this.bsjxqqqyctfyenwvjon = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Inventory Open", var7);
      this.baykwwqvddqlyuifdcv = new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Delay (ms)", var3, var5, 0.0, 1000.0, true, 5.0);
   }

   protected void bvfztgkyxseialpswnr() {
      this.bxwubizsxerxvvgyccx(true);
   }

   protected void bxwubizsxerxvvgyccx(boolean var1) {
      this.add(this.baykwwqvddqlyuifdcv);
      if (var1) {
         this.add(this.bsjxqqqyctfyenwvjon);
      }

      this.add(this.bpubhpxnfhtenvtorpk);
      this.bkctflqpmnptkckehdv(this.bktdhfuudigmlimciec, this.bpubhpxnfhtenvtorpk::bmwcsftxhkayxvxszyk);
   }

   protected long delayMillis() {
      return Math.round((this.baykwwqvddqlyuifdcv.bssqwvmfvyzmqkwuelc() + this.baykwwqvddqlyuifdcv.bvxiifkhmtbttqinsio()) / 2.0);
   }

   protected boolean btzykkftkjmqzckmnsm() {
      brrfswgehnjyvsidgjf.tick();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         if (!this.bradhfozchhmljjlpqi) {
            this.bbwluwvbnlkfmhisxfy = this.bxlmatrogqhhngijwkl.field_1724;
            this.brunfjlqjtmxsooqzzx = this.bxlmatrogqhhngijwkl.field_1687;
            this.bmvzrzkeketbzabjbig = this.bxlmatrogqhhngijwkl.method_1562();
            this.bradhfozchhmljjlpqi = true;
         } else if (this.bbwluwvbnlkfmhisxfy != this.bxlmatrogqhhngijwkl.field_1724
            || this.brunfjlqjtmxsooqzzx != this.bxlmatrogqhhngijwkl.field_1687
            || this.bmvzrzkeketbzabjbig != this.bxlmatrogqhhngijwkl.method_1562()) {
            brrfswgehnjyvsidgjf.bekojfbgwtaepmklxhk(this);
            this.bfimlireiifagsinjtg();
            this.bugxbcuoyyqdwvqspud();
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Session changed; toggle to begin again");
            return false;
         }

         return true;
      } else {
         this.bfimlireiifagsinjtg();
         this.bugxbcuoyyqdwvqspud();
         return false;
      }
   }

   protected boolean bisvetxjbcvzcdywyxd() {
      if (!this.btzykkftkjmqzckmnsm()) {
         return false;
      } else if (!brrfswgehnjyvsidgjf.byjelzpbojcrbjcccwc(this) && !brrfswgehnjyvsidgjf.bygcbzhhqfasvdhrspw(this) && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec()
         )
       {
         if (System.nanoTime() / 1000000L < this.bgcrjmvxslrazohqmjo) {
            return false;
         } else if (this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
            && (this.bxlmatrogqhhngijwkl.field_1755 == null || this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490)) {
            if (this.bsjxqqqyctfyenwvjon.bmwcsftxhkayxvxszyk() && !(this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490)) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Open your inventory");
               return false;
            } else if (!this.bktdhfuudigmlimciec.bzasaihdbjxonxhsoky("Blatant") && !brrfswgehnjyvsidgjf.buzmzbritlakcjijnsv()) {
               brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Release movement and stop to continue");
               return false;
            } else {
               String var1 = brrfswgehnjyvsidgjf.bhvdvppnlbjgaonttre(this);
               if (var1 != null) {
                  brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Waiting: " + var1);
                  return false;
               } else {
                  this.bgcrjmvxslrazohqmjo = System.nanoTime() / 1000000L + Math.max(50L, this.delayMillis());
                  return true;
               }
            }
         } else {
            brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, "Use your player inventory");
            return false;
         }
      } else {
         return false;
      }
   }

   protected boolean bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var1) {
      return var1 != null && brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(this, var1, this.delayMillis(), !this.bktdhfuudigmlimciec.bzasaihdbjxonxhsoky("Blatant"));
   }

   protected void bfimlireiifagsinjtg() {
   }

   private void bugxbcuoyyqdwvqspud() {
      this.brunfjlqjtmxsooqzzx = this.bbwluwvbnlkfmhisxfy = this.bmvzrzkeketbzabjbig = null;
      this.bradhfozchhmljjlpqi = false;
      this.bgcrjmvxslrazohqmjo = 0L;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      brrfswgehnjyvsidgjf.bekojfbgwtaepmklxhk(this);
      this.bfimlireiifagsinjtg();
      this.bugxbcuoyyqdwvqspud();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      brrfswgehnjyvsidgjf.bekojfbgwtaepmklxhk(this);
      this.bfimlireiifagsinjtg();
      this.bugxbcuoyyqdwvqspud();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return brrfswgehnjyvsidgjf.bmmkgxmjvlxlvmqsszn(this);
   }
}
