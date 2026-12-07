package com.bulletclient.client.util.cart;

import java.util.List;
import java.util.Objects;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3965;

public final class bgwhwihbukxgcmfkmlw {
   private final com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bfgnfozysarauanhbpb;
   private com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx bsengmrcotmvmzwfecv = com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.IDLE;
   private com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw bmffiyetmyebexklsyo;
   private int bewubyzxlbpvtnwdwpg;
   private int bjwdylxeaiwxawnpsat = -1;
   private int bzhyodnrbeoowyaadcd = -1;
   private boolean bsyjaegvclyrkxlluyh;
   private boolean bujiobvznqnqmlhdgkl;

   public bgwhwihbukxgcmfkmlw(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var1) {
      this.bfgnfozysarauanhbpb = (com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr)Objects.requireNonNull(var1);
   }

   public boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1,
      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var2
   ) {
      if (var1 == null) {
         return false;
      } else {
         Objects.requireNonNull(var2);
         if (this.bfgnfozysarauanhbpb.bkctflqpmnptkckehdv(var1)) {
            return var2.cart() && this.bfgnfozysarauanhbpb.bqghrenjwlsjecvluoa();
         } else if (var2.cart() && !var2.rail()) {
            return false;
         } else {
            return var2.rail() && !this.bfgnfozysarauanhbpb.busugkvussucgmynkpp() ? false : !var2.cart() || this.bfgnfozysarauanhbpb.bqghrenjwlsjecvluoa();
         }
      }
   }

   public boolean bhchzcpptyvoksmewkr(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1) {
      return this.bkctflqpmnptkckehdv(var1, this.bkvseunbazagkyitxet());
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1, int var2) {
      if (!this.active() && this.bhchzcpptyvoksmewkr(var1)) {
         this.bmffiyetmyebexklsyo = var1;
         this.bjwdylxeaiwxawnpsat = var2;
         this.bewubyzxlbpvtnwdwpg = 0;
         this.bzhyodnrbeoowyaadcd = -1;
         this.bsyjaegvclyrkxlluyh = false;
         this.bujiobvznqnqmlhdgkl = false;
         this.bsengmrcotmvmzwfecv = bkctflqpmnptkckehdv(this.bkvseunbazagkyitxet(), this.bfgnfozysarauanhbpb.bkctflqpmnptkckehdv(var1));
         return true;
      } else {
         return false;
      }
   }

   public static com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var0, boolean var1
   ) {
      Objects.requireNonNull(var0);
      if (var0.rail() && !var1) {
         return com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PLACE_RAIL;
      } else if (!var0.cart()) {
         return com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.IDLE;
      } else {
         return var0.protectionEnabled()
            ? com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PROTECT
            : com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PLACE_CART;
      }
   }

   public boolean active() {
      return this.bsengmrcotmvmzwfecv != com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.IDLE;
   }

   public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx bhvdmfnoujbsnergooc() {
      return this.bsengmrcotmvmzwfecv;
   }

   public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw bovbiwbdauijfsydcst() {
      return this.bmffiyetmyebexklsyo;
   }

   public com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv bkvseunbazagkyitxet() {
      return (com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)Objects.requireNonNull(this.bfgnfozysarauanhbpb.bkvseunbazagkyitxet());
   }

   public int bcqdwxwhprteplwbuoo() {
      return this.bewubyzxlbpvtnwdwpg;
   }

   public int btttpkbdnryhprgnjan() {
      return this.bzhyodnrbeoowyaadcd;
   }

   public int bjhgsuaedmiqbmbapee() {
      return bkctflqpmnptkckehdv(
         (com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw)Objects.requireNonNull(this.bfgnfozysarauanhbpb.bdtifylaajxtdxasmjx()),
         this.bjwdylxeaiwxawnpsat,
         this.bfgnfozysarauanhbpb.selectedSlot()
      );
   }

   public void tick() {
      this.btktsyzjpevueiiqpxe();
      this.bluuiquyrxnbqhimaxv();
   }

   public void btktsyzjpevueiiqpxe() {
      this.bsyjaegvclyrkxlluyh = false;
      this.bujiobvznqnqmlhdgkl = false;
      if (!this.bnpeyosajmbavxgvrlw() && this.active()) {
         if (++this.bewubyzxlbpvtnwdwpg > this.bfgnfozysarauanhbpb.bainwxwcedlnuphqfxy()) {
            this.bhnbaosukqadfsjtfeg();
         } else {
            this.bujiobvznqnqmlhdgkl = true;
         }
      }
   }

   public void bluuiquyrxnbqhimaxv() {
      if (this.bujiobvznqnqmlhdgkl) {
         this.bujiobvznqnqmlhdgkl = false;
         if (this.active() && !this.bfgnfozysarauanhbpb.bofrwejyqwmbvjwzmja()) {
            class_243 var1 = this.aim();
            if (var1 != null && this.bfgnfozysarauanhbpb.btewvctgzwuxdhjclwb(var1)) {
               switch (this.bsengmrcotmvmzwfecv) {
                  case IDLE:
                  default:
                     break;
                  case PLACE_RAIL:
                     this.bhssbjxkqivbmkafcoo();
                     break;
                  case WAIT_RAIL:
                     if (this.bfgnfozysarauanhbpb.bkctflqpmnptkckehdv(this.bmffiyetmyebexklsyo)) {
                        this.bxsfcdkysarnhkncijh();
                     }
                     break;
                  case PROTECT:
                     this.bsuhowgxgjhofvhjeyu();
                     break;
                  case PLACE_CART:
                     this.bnkrqghlqpksymnrgvc();
               }
            }
         }
      }
   }

   public class_243 aim() {
      if (!this.active()) {
         return null;
      } else if (this.bsengmrcotmvmzwfecv == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PLACE_RAIL) {
         return this.bfgnfozysarauanhbpb.benumylyzzmtucdkghr(this.bmffiyetmyebexklsyo);
      } else {
         if (this.bsengmrcotmvmzwfecv == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PROTECT) {
            this.bmvuemlvsgljfdcbvpd();
            class_243 var1 = this.bfgnfozysarauanhbpb.bsxubcxqdnuuobulofm(this.bmffiyetmyebexklsyo);
            if (var1 != null) {
               return var1;
            }
         }

         return this.bmffiyetmyebexklsyo.cartHit().method_17784();
      }
   }

   private void bhssbjxkqivbmkafcoo() {
      if (!this.bkvseunbazagkyitxet().rail()) {
         this.bhnbaosukqadfsjtfeg();
      } else if (this.bfgnfozysarauanhbpb.bkctflqpmnptkckehdv(this.bmffiyetmyebexklsyo)) {
         this.bxsfcdkysarnhkncijh();
      } else {
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm var1 = (com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm)Objects.requireNonNull(
            this.bfgnfozysarauanhbpb.bgwhwihbukxgcmfkmlw(this.bmffiyetmyebexklsyo)
         );
         if (var1 == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.UNAVAILABLE) {
            this.bhnbaosukqadfsjtfeg();
         } else if (var1 == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.ACCEPTED) {
            this.beuvmklqyigbvnjqfzh();
            if (this.bkvseunbazagkyitxet().cart()) {
               this.bsengmrcotmvmzwfecv = com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.WAIT_RAIL;
            } else {
               this.bhnbaosukqadfsjtfeg();
            }
         }
      }
   }

   private void bxsfcdkysarnhkncijh() {
      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var1 = this.bkvseunbazagkyitxet();
      if (!this.bkvseunbazagkyitxet().cart()) {
         this.bhnbaosukqadfsjtfeg();
      } else {
         this.bsengmrcotmvmzwfecv = var1.protectionEnabled()
            ? com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PROTECT
            : com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PLACE_CART;
      }
   }

   private void bsuhowgxgjhofvhjeyu() {
      this.bmvuemlvsgljfdcbvpd();
      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm var1 = (com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm)Objects.requireNonNull(
         this.bfgnfozysarauanhbpb.brtrqdjaojhkiehriqq(this.bmffiyetmyebexklsyo)
      );
      if (var1 != com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.WITHHELD) {
         if (var1 == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.ACCEPTED) {
            this.beuvmklqyigbvnjqfzh();
         }

         this.bsengmrcotmvmzwfecv = com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PLACE_CART;
      }
   }

   private void bnkrqghlqpksymnrgvc() {
      if (!this.bkvseunbazagkyitxet().cart()) {
         this.bhnbaosukqadfsjtfeg();
      } else if (this.bfgnfozysarauanhbpb.bkctflqpmnptkckehdv(this.bmffiyetmyebexklsyo)) {
         if (!this.bfgnfozysarauanhbpb.bvgzgwrclrwtmyyzdmz(this.bmffiyetmyebexklsyo)) {
            this.bhnbaosukqadfsjtfeg();
         } else {
            com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm var1 = (com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm)Objects.requireNonNull(
               this.bfgnfozysarauanhbpb.bssjifcbliuubueddkh(this.bmffiyetmyebexklsyo)
            );
            if (var1 == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.UNAVAILABLE) {
               this.bhnbaosukqadfsjtfeg();
            } else if (var1 == com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm.ACCEPTED) {
               this.beuvmklqyigbvnjqfzh();
               this.bhnbaosukqadfsjtfeg();
            }
         }
      } else {
         if (this.bkvseunbazagkyitxet().rail() && this.bfgnfozysarauanhbpb.bqvfnbleutdmpguxhqn(this.bmffiyetmyebexklsyo)) {
            this.bsengmrcotmvmzwfecv = com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.PLACE_RAIL;
         } else {
            this.bhnbaosukqadfsjtfeg();
         }
      }
   }

   private void bmvuemlvsgljfdcbvpd() {
      if (!this.bsyjaegvclyrkxlluyh) {
         this.bsyjaegvclyrkxlluyh = true;
         this.bfgnfozysarauanhbpb.bfxqezogxjgsojjjzvw(this.bmffiyetmyebexklsyo);
      }
   }

   private void beuvmklqyigbvnjqfzh() {
      this.bzhyodnrbeoowyaadcd = this.bjhgsuaedmiqbmbapee();
   }

   public static int bkctflqpmnptkckehdv(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw var0, int var1, int var2) {
      Objects.requireNonNull(var0);
      if (var0.customSlot()) {
         return var0.slot() - 1;
      } else {
         return var1 >= 0 && var1 <= 8 ? var1 : var2;
      }
   }

   private boolean bnpeyosajmbavxgvrlw() {
      if (this.bzhyodnrbeoowyaadcd < 0 || this.bzhyodnrbeoowyaadcd > 8) {
         return false;
      } else if (!this.bfgnfozysarauanhbpb.btzuxfyrwyxpksgampv()) {
         return true;
      } else {
         int var1 = this.bzhyodnrbeoowyaadcd;
         this.bzhyodnrbeoowyaadcd = -1;
         if (this.bfgnfozysarauanhbpb.selectedSlot() == var1) {
            return false;
         } else {
            this.bfgnfozysarauanhbpb.beheuaxlkpyhciqcmqx(var1);
            return true;
         }
      }
   }

   private void bhnbaosukqadfsjtfeg() {
      this.bmffiyetmyebexklsyo = null;
      this.bsengmrcotmvmzwfecv = com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx.IDLE;
      this.bewubyzxlbpvtnwdwpg = 0;
      this.bjwdylxeaiwxawnpsat = -1;
      this.bsyjaegvclyrkxlluyh = false;
      this.bujiobvznqnqmlhdgkl = false;
      this.bfgnfozysarauanhbpb.bmeeinhdenlmfdppqus();
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bzhyodnrbeoowyaadcd = -1;

      try {
         this.bhnbaosukqadfsjtfeg();
      } finally {
         this.bfgnfozysarauanhbpb.bzntfopokkcwqcswbtz();
      }
   }

   public interface benumylyzzmtucdkghr {
      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv bkvseunbazagkyitxet();

      boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1);

      boolean busugkvussucgmynkpp();

      boolean bqghrenjwlsjecvluoa();

      float bainwxwcedlnuphqfxy();

      boolean bofrwejyqwmbvjwzmja();

      boolean btewvctgzwuxdhjclwb(class_243 var1);

      class_243 benumylyzzmtucdkghr(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1);

      void bfxqezogxjgsojjjzvw(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1);

      class_243 bsxubcxqdnuuobulofm(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1);

      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm bgwhwihbukxgcmfkmlw(
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1
      );

      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm brtrqdjaojhkiehriqq(
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1
      );

      boolean bqvfnbleutdmpguxhqn(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1);

      boolean bvgzgwrclrwtmyyzdmz(com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1);

      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm bssjifcbliuubueddkh(
         com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw var1
      );

      int selectedSlot();

      com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw bdtifylaajxtdxasmjx();

      boolean btzuxfyrwyxpksgampv();

      void beheuaxlkpyhciqcmqx(int var1);

      void bmeeinhdenlmfdppqus();

      void bzntfopokkcwqcswbtz();
   }

   public record bfxqezogxjgsojjjzvw(boolean customSlot, int slot) {
      public static final com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw BOW = new com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(
         false, 1
      );
   }

   public record bgwhwihbukxgcmfkmlw(class_2338 rail, class_3965 cartHit, List<class_243> path) {
      public bgwhwihbukxgcmfkmlw(class_2338 rail, class_3965 cartHit, List<class_243> path) {
         rail = ((class_2338)Objects.requireNonNull(rail)).method_10062();
         Objects.requireNonNull(cartHit);
         path = List.copyOf(path);
         this.rail = rail;
         this.cartHit = cartHit;
         this.path = path;
      }
   }

   public record bkctflqpmnptkckehdv(boolean rail, boolean cart, boolean protect) {
      public static final com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv DEFAULT = new com.bulletclient.client.util.cart.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv(
         true, true, false
      );

      public boolean protectionEnabled() {
         return this.protect && this.cart;
      }
   }

   public static enum bsxubcxqdnuuobulofm {
      ACCEPTED,
      WITHHELD,
      UNAVAILABLE;
   }

   public static enum bvvjsfohvxmiundfxqx {
      IDLE,
      PLACE_RAIL,
      WAIT_RAIL,
      PROTECT,
      PLACE_CART;
   }
}
