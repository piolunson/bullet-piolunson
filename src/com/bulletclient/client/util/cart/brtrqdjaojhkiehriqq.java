package com.bulletclient.client.util.cart;

import java.util.Objects;
import java.util.function.BooleanSupplier;
import net.minecraft.class_243;

public final class brtrqdjaojhkiehriqq {
   private final brtrqdjaojhkiehriqq.benumylyzzmtucdkghr brcglpgeqcngjjrjmbd;
   private final BooleanSupplier bkwwpctizucenyanzpr;
   private brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bdnbbluruvfosridkeg = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.PLACE;
   private boolean bjlrzzspgediaxksics;
   private boolean bcfnssmltivqgpgazps;

   public brtrqdjaojhkiehriqq(brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1, BooleanSupplier var2) {
      this.brcglpgeqcngjjrjmbd = (brtrqdjaojhkiehriqq.benumylyzzmtucdkghr)Objects.requireNonNull(var1);
      this.bkwwpctizucenyanzpr = (BooleanSupplier)Objects.requireNonNull(var2);
   }

   public boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
      return var1.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW
         ? (this.brcglpgeqcngjjrjmbd.bvvjsfohvxmiundfxqx(var1) || this.brcglpgeqcngjjrjmbd.byopkihvgfjhyjhakux())
            && this.brcglpgeqcngjjrjmbd.bpgzmiibcpzsgbglcun()
         : this.brcglpgeqcngjjrjmbd.bdfsrbfvshksoddmncj();
   }

   public boolean benumylyzzmtucdkghr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
      return var1.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW
         || this.bdnbbluruvfosridkeg == brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.READY
         || !this.bkwwpctizucenyanzpr.getAsBoolean();
   }

   public class_243 bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2) {
      if (var1.ignition() != bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.FLAME_BOW) {
         if (this.bdnbbluruvfosridkeg == brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.PLACE && !this.bkwwpctizucenyanzpr.getAsBoolean()) {
            return null;
         } else if (this.bdnbbluruvfosridkeg == brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.PLACE && !this.brcglpgeqcngjjrjmbd.bvvjsfohvxmiundfxqx(var1)) {
            return var2.fire() ? this.brcglpgeqcngjjrjmbd.bsxubcxqdnuuobulofm(var1) : null;
         } else {
            return this.bdnbbluruvfosridkeg == brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.READY
               ? this.brcglpgeqcngjjrjmbd.bgwhwihbukxgcmfkmlw(var1)
               : var1.cartHit().method_17784();
         }
      } else {
         return !this.bcfnssmltivqgpgazps && this.bkwwpctizucenyanzpr.getAsBoolean() ? this.brcglpgeqcngjjrjmbd.brtrqdjaojhkiehriqq(var1) : null;
      }
   }

   public boolean benumylyzzmtucdkghr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2) {
      return var1.ignition() == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW ? this.bfxqezogxjgsojjjzvw(var1, var2) : this.bfxqezogxjgsojjjzvw(var1);
   }

   private boolean bfxqezogxjgsojjjzvw(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2) {
      switch (this.bdnbbluruvfosridkeg) {
         case PLACE:
            if (!this.bkwwpctizucenyanzpr.getAsBoolean()) {
               return true;
            } else if (this.brcglpgeqcngjjrjmbd.bvvjsfohvxmiundfxqx(var1)) {
               this.bdnbbluruvfosridkeg = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.READY;
               return true;
            } else {
               if (var2.fire() && this.brcglpgeqcngjjrjmbd.bsxubcxqdnuuobulofm(var1) != null && this.brcglpgeqcngjjrjmbd.byopkihvgfjhyjhakux()) {
                  bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var3 = this.brcglpgeqcngjjrjmbd.bqvfnbleutdmpguxhqn(var1);
                  if (var3 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.MISSING_ITEM) {
                     return false;
                  }

                  if (var3 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ACCEPTED) {
                     this.bdnbbluruvfosridkeg = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.WAIT;
                  }

                  return true;
               }

               return false;
            }
         case WAIT:
            if (this.brcglpgeqcngjjrjmbd.bvvjsfohvxmiundfxqx(var1)) {
               this.bdnbbluruvfosridkeg = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.READY;
            }

            return true;
         case READY:
            if (this.brcglpgeqcngjjrjmbd.bvgzgwrclrwtmyyzdmz(var1) && this.brcglpgeqcngjjrjmbd.bvvjsfohvxmiundfxqx(var1)) {
               if (!this.brcglpgeqcngjjrjmbd.bssjifcbliuubueddkh(var1)) {
                  return true;
               }

               if (!this.brcglpgeqcngjjrjmbd.bpgzmiibcpzsgbglcun()) {
                  return false;
               }

               return this.brcglpgeqcngjjrjmbd.bhchzcpptyvoksmewkr(var1) == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.WITHHELD;
            }

            return false;
         default:
            throw new IllegalStateException("Unknown fire stage");
      }
   }

   private boolean bfxqezogxjgsojjjzvw(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
      if (this.bcfnssmltivqgpgazps) {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      } else if (!this.brcglpgeqcngjjrjmbd.bnfyzpqfcnwrgisclox()) {
         if (!this.brcglpgeqcngjjrjmbd.bdfsrbfvshksoddmncj()) {
            return false;
         } else {
            bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var2 = this.brcglpgeqcngjjrjmbd.bydaecpdhevjeruicpz();
            if (var2 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.MISSING_ITEM) {
               return false;
            } else {
               if (var2 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ACCEPTED) {
                  this.bjlrzzspgediaxksics = true;
               }

               return true;
            }
         }
      } else if (!this.brcglpgeqcngjjrjmbd.bfylvpoblkiqrvnhiio()) {
         return false;
      } else {
         if (this.bkwwpctizucenyanzpr.getAsBoolean() && this.brcglpgeqcngjjrjmbd.btktsyzjpevueiiqpxe(var1)) {
            this.brcglpgeqcngjjrjmbd.bkfltxsnnyyfltopxdw();
            this.bcfnssmltivqgpgazps = true;
         }

         return true;
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      boolean var1 = this.bjlrzzspgediaxksics && !this.bcfnssmltivqgpgazps;
      this.bdnbbluruvfosridkeg = brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.PLACE;
      this.bjlrzzspgediaxksics = this.bcfnssmltivqgpgazps = false;
      if (var1) {
         this.brcglpgeqcngjjrjmbd.bolksjalsodjuhgiytk();
      }
   }

   public interface benumylyzzmtucdkghr {
      boolean bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean byopkihvgfjhyjhakux();

      boolean bpgzmiibcpzsgbglcun();

      boolean bdfsrbfvshksoddmncj();

      class_243 bsxubcxqdnuuobulofm(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      class_243 bgwhwihbukxgcmfkmlw(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      default class_243 brtrqdjaojhkiehriqq(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1) {
         return var1.shot();
      }

      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bqvfnbleutdmpguxhqn(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean bvgzgwrclrwtmyyzdmz(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean bssjifcbliuubueddkh(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bhchzcpptyvoksmewkr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean bnfyzpqfcnwrgisclox();

      boolean bfylvpoblkiqrvnhiio();

      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bydaecpdhevjeruicpz();

      boolean btktsyzjpevueiiqpxe(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      void bkfltxsnnyyfltopxdw();

      default void bolksjalsodjuhgiytk() {
         this.bkfltxsnnyyfltopxdw();
      }
   }

   public static enum bkctflqpmnptkckehdv {
      PLACE,
      WAIT,
      READY;
   }
}
