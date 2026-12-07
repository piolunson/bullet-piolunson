package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.brrfswgehnjyvsidgjf;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import java.util.Objects;
import java.util.function.BiPredicate;
import net.minecraft.class_310;

public final class bssjifcbliuubueddkh {
   private static final ThreadLocal<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv> bevykvzvdwacgnyioih = new ThreadLocal();
   private static volatile BiPredicate<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, bssjifcbliuubueddkh.bkctflqpmnptkckehdv> bjtgxqqwupvvrhtjwci = (var0, var1) -> true;
   private static volatile BiPredicate<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, bssjifcbliuubueddkh.bkctflqpmnptkckehdv> bozwsxjsnkzjfjjqxeo = (var0, var1) -> false;
   private static Object brtrqdjaojhkiehriqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bvgzgwrclrwtmyyzdmz;
   private static int bzjuateqznocofsxwpv = Integer.MIN_VALUE;
   private static String bhoqwapqimbfmsydqhi = "Ready";

   private bssjifcbliuubueddkh() {
   }

   public static void bkctflqpmnptkckehdv(
      BiPredicate<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, bssjifcbliuubueddkh.bkctflqpmnptkckehdv> var0
   ) {
      bjtgxqqwupvvrhtjwci = (BiPredicate<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, bssjifcbliuubueddkh.bkctflqpmnptkckehdv>)Objects.requireNonNull(
         var0
      );
   }

   public static void benumylyzzmtucdkghr(
      BiPredicate<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, bssjifcbliuubueddkh.bkctflqpmnptkckehdv> var0
   ) {
      bozwsxjsnkzjfjjqxeo = (BiPredicate<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, bssjifcbliuubueddkh.bkctflqpmnptkckehdv>)Objects.requireNonNull(
         var0
      );
   }

   public static void bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1, Runnable var2
   ) {
      if (!benumylyzzmtucdkghr(var0, var1, var2)) {
         throw new bssjifcbliuubueddkh.benumylyzzmtucdkghr();
      }
   }

   public static com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv bjvqnojiszkxaonlyjy() {
      return (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv)bevykvzvdwacgnyioih.get();
   }

   public static String reason() {
      return bhoqwapqimbfmsydqhi;
   }

   public static boolean bizabzxhlulkifglzyv() {
      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var0 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      return var0 != null && var0.blnkycjhotsdbmeggss() && var0.bfnsuzvcsbyccduijpu();
   }

   public static boolean bvvjsfohvxmiundfxqx(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      return !bjtgxqqwupvvrhtjwci.test(var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.MOVEMENT);
   }

   public static boolean bfxqezogxjgsojjjzvw(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1
   ) {
      class_310 var2 = class_310.method_1551();
      return var2.method_18854()
         && var0 != null
         && var0.blnkycjhotsdbmeggss()
         && var2.field_1724 != null
         && var2.field_1687 != null
         && var2.method_1562() != null
         && !bizabzxhlulkifglzyv()
         && bjtgxqqwupvvrhtjwci.test(var0, var1)
         && brrfswgehnjyvsidgjf.bylqppvrivjcegolaag(var0) == null
         && !bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq(var0);
   }

   public static boolean benumylyzzmtucdkghr(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1, Runnable var2
   ) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      class_310 var3 = class_310.method_1551();
      if (!var3.method_18854()) {
         return bpzotoruksazpirqayu("Waiting for client thread");
      } else if (var0 == null
         || !var0.blnkycjhotsdbmeggss()
         || var3.field_1724 == null
         || var3.field_1687 == null
         || var3.method_1562() == null
         || var3.field_1761 == null) {
         return bpzotoruksazpirqayu("Session unavailable");
      } else if (bevykvzvdwacgnyioih.get() != null) {
         return bpzotoruksazpirqayu("Another native action is dispatching");
      } else {
         if (brtrqdjaojhkiehriqq != var3.field_1724 || bqvfnbleutdmpguxhqn != var3.field_1687 || bvgzgwrclrwtmyyzdmz != var3.method_1562()) {
            brtrqdjaojhkiehriqq = var3.field_1724;
            bqvfnbleutdmpguxhqn = var3.field_1687;
            bvgzgwrclrwtmyyzdmz = var3.method_1562();
            bzjuateqznocofsxwpv = Integer.MIN_VALUE;
         }

         if (bizabzxhlulkifglzyv() || !bjtgxqqwupvvrhtjwci.test(var0, var1)) {
            return bpzotoruksazpirqayu("Waiting for emergency/native action priority");
         } else if (brrfswgehnjyvsidgjf.bobizisocmaoizclpec() || bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq(var0)) {
            return bpzotoruksazpirqayu("Waiting for an inventory receipt");
         } else if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var3.field_1724, var3.field_1687, var3.field_1724.field_6012)) {
            return bpzotoruksazpirqayu("Waiting for attack priority");
         } else {
            if (var1 != bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE && var1 != bssjifcbliuubueddkh.bkctflqpmnptkckehdv.DISCONNECT) {
               String var4 = brrfswgehnjyvsidgjf.bylqppvrivjcegolaag(var0);
               if (var4 != null) {
                  return bpzotoruksazpirqayu("Waiting: " + var4);
               }
            }

            int var10 = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
            if (bzjuateqznocofsxwpv == var10) {
               return bpzotoruksazpirqayu("Waiting for the next native input frame");
            } else if (!bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(var0)) {
               return bpzotoruksazpirqayu("Another DonutSMP action owns input");
            } else {
               int var5 = var3.field_1724.field_7512.field_7763;

               boolean var6;
               try {
                  if (!var0.blnkycjhotsdbmeggss()
                     || brtrqdjaojhkiehriqq != var3.field_1724
                     || bqvfnbleutdmpguxhqn != var3.field_1687
                     || bvgzgwrclrwtmyyzdmz != var3.method_1562()) {
                     return bpzotoruksazpirqayu("Session changed");
                  }

                  bevykvzvdwacgnyioih.set(var0);
                  bzjuateqznocofsxwpv = var10;
                  var2.run();
                  if (var1 == bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE) {
                     bhchzcpptyvoksmewkr.benumylyzzmtucdkghr(var0, var5);
                  } else if (var1 == bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CONTAINER || var1 == bssjifcbliuubueddkh.bkctflqpmnptkckehdv.SLOT) {
                     bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(var0, var5);
                  }

                  bhoqwapqimbfmsydqhi = "Ready";
                  var6 = true;
               } finally {
                  bevykvzvdwacgnyioih.remove();
                  bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(var0);
               }

               return var6;
            }
         }
      }
   }

   private static boolean bpzotoruksazpirqayu(String var0) {
      bhoqwapqimbfmsydqhi = var0;
      return false;
   }

   public static boolean bsxubcxqdnuuobulofm(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.method_18854()
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.method_1562() != null
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && !bizabzxhlulkifglzyv()
         && bozwsxjsnkzjfjjqxeo.test(var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE)
         && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec()
         && bhchzcpptyvoksmewkr.bssjifcbliuubueddkh(var0)
         && bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(var0)) {
         boolean var2;
         try {
            if (bhchzcpptyvoksmewkr.bssjifcbliuubueddkh(var0)) {
               brtrqdjaojhkiehriqq = var1.field_1724;
               bqvfnbleutdmpguxhqn = var1.field_1687;
               bvgzgwrclrwtmyyzdmz = var1.method_1562();
               bzjuateqznocofsxwpv = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
               var1.field_1724.method_7346();
               return true;
            }

            var2 = false;
         } finally {
            bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(var0);
            bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(var0);
         }

         return var2;
      } else {
         return false;
      }
   }

   public static boolean bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, Runnable var1) {
      return bfxqezogxjgsojjjzvw(var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.SLOT, var1);
   }

   public static boolean benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, Runnable var1) {
      return bfxqezogxjgsojjjzvw(var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.CLOSE, var1);
   }

   private static boolean bfxqezogxjgsojjjzvw(
      com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var0, bssjifcbliuubueddkh.bkctflqpmnptkckehdv var1, Runnable var2
   ) {
      class_310 var3 = class_310.method_1551();
      if (var0 != null
         && var2 != null
         && var3.method_18854()
         && var3.field_1724 != null
         && var3.field_1687 != null
         && var3.method_1562() != null
         && var3.field_1761 != null
         && bevykvzvdwacgnyioih.get() == null
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && !bizabzxhlulkifglzyv()
         && bozwsxjsnkzjfjjqxeo.test(var0, var1)
         && !brrfswgehnjyvsidgjf.bobizisocmaoizclpec()
         && !bhchzcpptyvoksmewkr.brtrqdjaojhkiehriqq(var0)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var3.field_1724, var3.field_1687, var3.field_1724.field_6012)
         && bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(var0)) {
         boolean var4;
         try {
            bevykvzvdwacgnyioih.set(var0);
            brtrqdjaojhkiehriqq = var3.field_1724;
            bqvfnbleutdmpguxhqn = var3.field_1687;
            bvgzgwrclrwtmyyzdmz = var3.method_1562();
            bzjuateqznocofsxwpv = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
            var2.run();
            var4 = true;
         } finally {
            bevykvzvdwacgnyioih.remove();
            bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(var0);
         }

         return var4;
      } else {
         return false;
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      bvgzgwrclrwtmyyzdmz = null;
      bqvfnbleutdmpguxhqn = null;
      brtrqdjaojhkiehriqq = null;
      bzjuateqznocofsxwpv = Integer.MIN_VALUE;
      bhoqwapqimbfmsydqhi = "Session reset";
      bevykvzvdwacgnyioih.remove();
   }

   public static final class benumylyzzmtucdkghr extends RuntimeException {
      public benumylyzzmtucdkghr() {
         this(bssjifcbliuubueddkh.reason());
      }

      public benumylyzzmtucdkghr(String var1) {
         super(var1, null, false, false);
      }
   }

   public static enum bkctflqpmnptkckehdv {
      COMMAND,
      CONTAINER,
      CLOSE,
      USE,
      ATTACK,
      SLOT,
      DISCONNECT,
      MOVEMENT;
   }
}
