package com.bulletclient.client.util.cart;

import java.util.Objects;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3965;

public final class bzkstwxwvmfnbzwwxya {
   private final bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw bmhuhpzealpmsmysjuq;
   private bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.IDLE;
   private bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bxhslrtzuwocuzykrrz;
   private bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv borzdftycdiuhnissne = bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv.ALL;
   private int bcxtsjcphzkajdrkpwu;
   private int bqbpafkkylyeddgbijz;
   private int bewubyzxlbpvtnwdwpg;
   private int bjcbquftbvvaqavpwol;
   private boolean bsyjaegvclyrkxlluyh;

   public bzkstwxwvmfnbzwwxya(bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw var1) {
      this.bmhuhpzealpmsmysjuq = (bzkstwxwvmfnbzwwxya.bfxqezogxjgsojjjzvw)Objects.requireNonNull(var1);
   }

   public boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, int var2) {
      return var1 != null
         && var2 > 0
         && (this.bmhuhpzealpmsmysjuq.bdyoawrbljahdmcyqqi(var1) || this.bmhuhpzealpmsmysjuq.busugkvussucgmynkpp())
         && this.bmhuhpzealpmsmysjuq.bgjivjpsnibeikkbyle() >= var2
         && this.bmhuhpzealpmsmysjuq.bkctflqpmnptkckehdv(var1);
   }

   public void benumylyzzmtucdkghr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, int var2, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var3, int var4) {
      this.bxhslrtzuwocuzykrrz = (bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq)Objects.requireNonNull(var1);
      this.borzdftycdiuhnissne = (bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv)Objects.requireNonNull(var3);
      this.bcxtsjcphzkajdrkpwu = var2;
      this.bjcbquftbvvaqavpwol = var4;
      this.bhlonoobimsibpsgebd = this.bmhuhpzealpmsmysjuq.bdyoawrbljahdmcyqqi(this.bxhslrtzuwocuzykrrz)
         ? bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PREPARE_FIRE
         : bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PLACE_RAIL;
      this.bqbpafkkylyeddgbijz = this.bewubyzxlbpvtnwdwpg = 0;
      this.bsyjaegvclyrkxlluyh = false;
   }

   public boolean active() {
      return this.bhlonoobimsibpsgebd != bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.IDLE;
   }

   public bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm bbuzvnqilfckulzoppg() {
      return this.bhlonoobimsibpsgebd;
   }

   public bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq bggscnvkkmkqmvvsljj() {
      return this.bxhslrtzuwocuzykrrz;
   }

   public int bhvvkrdngtxslvqnbvc() {
      return this.bqbpafkkylyeddgbijz;
   }

   public void tick() {
      this.btktsyzjpevueiiqpxe();
      this.bluuiquyrxnbqhimaxv();
   }

   public void btktsyzjpevueiiqpxe() {
      this.bsyjaegvclyrkxlluyh = false;
      if (this.active()) {
         if (++this.bewubyzxlbpvtnwdwpg > this.bjcbquftbvvaqavpwol) {
            this.bobwzwehhhdsnmvhjhg();
         }
      }
   }

   public void bluuiquyrxnbqhimaxv() {
      if (this.active()) {
         if (!this.bmhuhpzealpmsmysjuq.bofrwejyqwmbvjwzmja()) {
            class_243 var1 = this.aim();
            if (var1 == null || this.bmhuhpzealpmsmysjuq.btewvctgzwuxdhjclwb(var1)) {
               switch (this.bhlonoobimsibpsgebd) {
                  case IDLE:
                  default:
                     break;
                  case PLACE_RAIL:
                     this.bhssbjxkqivbmkafcoo();
                     break;
                  case WAIT_RAIL:
                     if (this.bmhuhpzealpmsmysjuq.bdyoawrbljahdmcyqqi(this.bxhslrtzuwocuzykrrz)) {
                        this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PREPARE_FIRE;
                     }
                     break;
                  case PREPARE_FIRE:
                     if (this.bmhuhpzealpmsmysjuq.bxncoqjatpdqxpxgouc(this.bxhslrtzuwocuzykrrz)) {
                        this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PLACE_CARTS;
                     } else if (!this.bmhuhpzealpmsmysjuq.bsxubcxqdnuuobulofm(this.bxhslrtzuwocuzykrrz, this.borzdftycdiuhnissne)) {
                        this.bobwzwehhhdsnmvhjhg();
                     }
                     break;
                  case PLACE_CARTS:
                     this.bnkrqghlqpksymnrgvc();
                     break;
                  case WAIT_CARTS:
                     if (this.bmhuhpzealpmsmysjuq.barmyywqevseuzkmjfd(this.bxhslrtzuwocuzykrrz) >= this.bcxtsjcphzkajdrkpwu) {
                        this.bhlonoobimsibpsgebd = this.borzdftycdiuhnissne.protect()
                           ? bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PROTECT
                           : bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.FINISH;
                     }
                     break;
                  case PROTECT:
                     this.bmvuemlvsgljfdcbvpd();
                     bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx var2 = this.bmhuhpzealpmsmysjuq.bgqurtxjxahwllrsdlj(this.bxhslrtzuwocuzykrrz);
                     if (var2 == bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx.MISSING_ITEM) {
                        this.bobwzwehhhdsnmvhjhg();
                     } else if (var2 == bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx.FINISHED) {
                        this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.FINISH;
                     }
                     break;
                  case FINISH:
                     if (!this.bmhuhpzealpmsmysjuq.bsxubcxqdnuuobulofm(this.bxhslrtzuwocuzykrrz, this.borzdftycdiuhnissne)) {
                        this.bobwzwehhhdsnmvhjhg();
                     }
               }
            }
         }
      }
   }

   public class_243 aim() {
      if (!this.active()) {
         return null;
      } else if (this.bhlonoobimsibpsgebd == bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PLACE_RAIL
         && !this.bmhuhpzealpmsmysjuq.bdyoawrbljahdmcyqqi(this.bxhslrtzuwocuzykrrz)) {
         return this.bmhuhpzealpmsmysjuq.bzkstwxwvmfnbzwwxya(this.bxhslrtzuwocuzykrrz);
      } else if (this.bhlonoobimsibpsgebd == bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PROTECT) {
         this.bmvuemlvsgljfdcbvpd();
         class_243 var1 = this.bmhuhpzealpmsmysjuq.bjbuqboszjjecjhwvtr(this.bxhslrtzuwocuzykrrz);
         return var1 != null ? var1 : this.bxhslrtzuwocuzykrrz.shot();
      } else {
         return this.bhlonoobimsibpsgebd != bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PREPARE_FIRE
               && this.bhlonoobimsibpsgebd != bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.FINISH
            ? this.bxhslrtzuwocuzykrrz.cartHit().method_17784()
            : this.bmhuhpzealpmsmysjuq.bvvjsfohvxmiundfxqx(this.bxhslrtzuwocuzykrrz, this.borzdftycdiuhnissne);
      }
   }

   private void bhssbjxkqivbmkafcoo() {
      if (this.bmhuhpzealpmsmysjuq.bdyoawrbljahdmcyqqi(this.bxhslrtzuwocuzykrrz)) {
         this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.PREPARE_FIRE;
      } else {
         bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var1 = this.bmhuhpzealpmsmysjuq.bupjcdexpmkvgzzrtxp(this.bxhslrtzuwocuzykrrz);
         if (var1 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.MISSING_ITEM) {
            this.bobwzwehhhdsnmvhjhg();
         } else if (var1 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ACCEPTED) {
            this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.WAIT_RAIL;
         }
      }
   }

   private void bnkrqghlqpksymnrgvc() {
      if (!this.bmhuhpzealpmsmysjuq.bxdqzobyltkxlokvcvp(this.bxhslrtzuwocuzykrrz)) {
         this.bobwzwehhhdsnmvhjhg();
      } else {
         bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw var1 = this.bmhuhpzealpmsmysjuq.bduerghvnfxovuowvek(this.bxhslrtzuwocuzykrrz);
         if (var1 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.MISSING_ITEM) {
            this.bobwzwehhhdsnmvhjhg();
         } else {
            if (var1 == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ACCEPTED) {
               this.bqbpafkkylyeddgbijz++;
            }

            if (this.bqbpafkkylyeddgbijz >= this.bcxtsjcphzkajdrkpwu) {
               this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.WAIT_CARTS;
            }
         }
      }
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bxhslrtzuwocuzykrrz = null;
      this.bhlonoobimsibpsgebd = bzkstwxwvmfnbzwwxya.bsxubcxqdnuuobulofm.IDLE;
      this.bewubyzxlbpvtnwdwpg = 0;
      this.bsyjaegvclyrkxlluyh = false;
      this.bmhuhpzealpmsmysjuq.bzntfopokkcwqcswbtz();
   }

   private void bmvuemlvsgljfdcbvpd() {
      if (!this.bsyjaegvclyrkxlluyh) {
         this.bsyjaegvclyrkxlluyh = true;
         this.bmhuhpzealpmsmysjuq.bhxqotgssmnhsolyerz(this.bxhslrtzuwocuzykrrz);
      }
   }

   public static enum benumylyzzmtucdkghr {
      CROSSBOW,
      FLAME_BOW;
   }

   public interface bfxqezogxjgsojjjzvw {
      boolean bdyoawrbljahdmcyqqi(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean busugkvussucgmynkpp();

      int bgjivjpsnibeikkbyle();

      boolean bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean bofrwejyqwmbvjwzmja();

      boolean btewvctgzwuxdhjclwb(class_243 var1);

      class_243 bzkstwxwvmfnbzwwxya(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      class_243 bvvjsfohvxmiundfxqx(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2);

      void bhxqotgssmnhsolyerz(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      class_243 bjbuqboszjjecjhwvtr(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bupjcdexpmkvgzzrtxp(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean bxncoqjatpdqxpxgouc(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      boolean bsxubcxqdnuuobulofm(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1, bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv var2);

      boolean bxdqzobyltkxlokvcvp(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw bduerghvnfxovuowvek(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      int barmyywqevseuzkmjfd(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      bzkstwxwvmfnbzwwxya.bvvjsfohvxmiundfxqx bgqurtxjxahwllrsdlj(bzkstwxwvmfnbzwwxya.brtrqdjaojhkiehriqq var1);

      void bzntfopokkcwqcswbtz();
   }

   public static enum bgwhwihbukxgcmfkmlw {
      ACCEPTED,
      WITHHELD,
      MISSING_ITEM;
   }

   public record bkctflqpmnptkckehdv(boolean rail, boolean fire, boolean protect) {
      public static final bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv ALL = new bzkstwxwvmfnbzwwxya.bkctflqpmnptkckehdv(true, true, true);
   }

   public record brtrqdjaojhkiehriqq(bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr ignition, class_2338 rail, class_2338 fire, class_3965 cartHit, class_243 shot) {
      public brtrqdjaojhkiehriqq(bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr ignition, class_2338 rail, class_2338 fire, class_3965 cartHit, class_243 shot) {
         Objects.requireNonNull(ignition);
         rail = ((class_2338)Objects.requireNonNull(rail)).method_10062();
         if (ignition == bzkstwxwvmfnbzwwxya.benumylyzzmtucdkghr.CROSSBOW) {
            Objects.requireNonNull(fire);
         }

         fire = fire == null ? null : fire.method_10062();
         Objects.requireNonNull(cartHit);
         Objects.requireNonNull(shot);
         this.ignition = ignition;
         this.rail = rail;
         this.fire = fire;
         this.cartHit = cartHit;
         this.shot = shot;
      }
   }

   public static enum bsxubcxqdnuuobulofm {
      IDLE,
      PLACE_RAIL,
      WAIT_RAIL,
      PREPARE_FIRE,
      PLACE_CARTS,
      WAIT_CARTS,
      PROTECT,
      FINISH;
   }

   public static enum bvvjsfohvxmiundfxqx {
      CONTINUE,
      FINISHED,
      MISSING_ITEM;
   }
}
