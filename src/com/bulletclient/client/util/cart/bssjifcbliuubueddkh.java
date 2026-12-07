package com.bulletclient.client.util.cart;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.function.BooleanSupplier;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class bssjifcbliuubueddkh {
   private static bwggljqxrjtwdzgzmrt bmkynvmyukrrhprbbah = new bwggljqxrjtwdzgzmrt();
   private final class_310 bgymsuvqydkmqnwrzhu = class_310.method_1551();
   private final String bjuwopacjmqoflendvf;
   private final BooleanSupplier bcbtmpmgvvslmiaovsj;
   private final IntPredicate bhsxmdecdhyuhrzopqu;
   private final Predicate<class_243> bdktgzawxhowcxsuyob;

   public bssjifcbliuubueddkh(String var1, BooleanSupplier var2, IntPredicate var3) {
      this(var1, var2, var3, var0 -> true);
   }

   public bssjifcbliuubueddkh(String var1, BooleanSupplier var2, IntPredicate var3, Predicate<class_243> var4) {
      this.bjuwopacjmqoflendvf = var1;
      this.bcbtmpmgvvslmiaovsj = var2;
      this.bhsxmdecdhyuhrzopqu = var3;
      this.bdktgzawxhowcxsuyob = var4;
   }

   public bssjifcbliuubueddkh.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Predicate<class_1799> var1, class_3965 var2) {
      if (var2 == null) {
         return bhjltjjkzziwozzegkr();
      } else {
         return !this.bdktgzawxhowcxsuyob.test(var2.method_17784()) ? bbfydiwpzpiuwbkmbam() : this.benumylyzzmtucdkghr(var1, var2);
      }
   }

   public bssjifcbliuubueddkh.bkctflqpmnptkckehdv bvgzgwrclrwtmyyzdmz(Predicate<class_1799> var1) {
      return this.benumylyzzmtucdkghr(var1, null);
   }

   public bssjifcbliuubueddkh.bkctflqpmnptkckehdv bssjifcbliuubueddkh(Predicate<class_1799> var1) {
      return this.benumylyzzmtucdkghr(var1, null);
   }

   private bssjifcbliuubueddkh.bkctflqpmnptkckehdv benumylyzzmtucdkghr(Predicate<class_1799> var1, class_3965 var2) {
      if (this.ready() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null) {
         bssjifcbliuubueddkh.bkctflqpmnptkckehdv var5;
         try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var3 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(this.bjuwopacjmqoflendvf)) {
            if (!bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(this.bgymsuvqydkmqnwrzhu.field_1724, var1)) {
               return bhjltjjkzziwozzegkr();
            }

            bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var4 = bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
               this.bgymsuvqydkmqnwrzhu.field_1724, var1, this.bhsxmdecdhyuhrzopqu
            );
            if (var4 == null) {
               return bbfydiwpzpiuwbkmbam();
            }

            if (var4.stillHeld(this.bgymsuvqydkmqnwrzhu.field_1724)
               && this.ready()
               && !this.bgymsuvqydkmqnwrzhu.field_1724.method_7357().method_7904(this.bgymsuvqydkmqnwrzhu.field_1724.method_5998(var4.hand()))) {
               class_3965 var10 = var2 == null ? null : this.bkctflqpmnptkckehdv(var2, this.bgymsuvqydkmqnwrzhu.field_1724.method_5998(var4.hand()));
               if (var2 != null && var10 == null) {
                  return bbfydiwpzpiuwbkmbam();
               }

               return this.bkctflqpmnptkckehdv(var4, var10);
            }

            var5 = bbfydiwpzpiuwbkmbam();
         }

         return var5;
      } else {
         return bbfydiwpzpiuwbkmbam();
      }
   }

   private class_3965 bkctflqpmnptkckehdv(class_3965 var1, class_1799 var2) {
      if (this.bgymsuvqydkmqnwrzhu.field_1724.method_5745(this.bgymsuvqydkmqnwrzhu.field_1724.method_55754(), 1.0F, false) instanceof class_3965 var4
         && var4.method_17783() == class_240.field_1332
         && var4.method_17777().equals(var1.method_17777())
         && this.bdktgzawxhowcxsuyob.test(var4.method_17784())) {
         return !var2.method_31574(class_1802.field_8069) && var4.method_17780() != var1.method_17780() ? null : var4;
      } else {
         return null;
      }
   }

   private bssjifcbliuubueddkh.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var1, class_3965 var2) {
      bmkynvmyukrrhprbbah.bowcxqfcmiqxuqqpbbc(this.bgymsuvqydkmqnwrzhu.field_1724, this.bgymsuvqydkmqnwrzhu.field_1687);
      class_1269 var3 = var2 == null
         ? this.bgymsuvqydkmqnwrzhu.field_1761.method_2919(this.bgymsuvqydkmqnwrzhu.field_1724, var1.hand())
         : this.bgymsuvqydkmqnwrzhu.field_1761.method_2896(this.bgymsuvqydkmqnwrzhu.field_1724, var1.hand(), var2);
      if (!var3.method_23665()) {
         return new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.WITHHELD, var1.hand(), class_1799.field_8037);
      } else {
         if (var2 != null) {
            this.bgymsuvqydkmqnwrzhu.field_1724.method_6104(var1.hand());
         }

         class_1799 var4 = this.bgymsuvqydkmqnwrzhu.field_1724.method_6115() && this.bgymsuvqydkmqnwrzhu.field_1724.method_6058() == var1.hand()
            ? this.bgymsuvqydkmqnwrzhu.field_1724.method_6030()
            : class_1799.field_8037;
         return new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ACCEPTED, var1.hand(), var4);
      }
   }

   private boolean ready() {
      return this.bgymsuvqydkmqnwrzhu.method_18854()
         && this.bgymsuvqydkmqnwrzhu.field_1724 != null
         && this.bgymsuvqydkmqnwrzhu.field_1687 != null
         && this.bgymsuvqydkmqnwrzhu.field_1761 != null
         && this.bgymsuvqydkmqnwrzhu.field_1724.method_5805()
         && !this.bgymsuvqydkmqnwrzhu.field_1724.method_7325()
         && this.bcbtmpmgvvslmiaovsj.getAsBoolean()
         && !bmkynvmyukrrhprbbah.btaomodwytqnozbssan(this.bgymsuvqydkmqnwrzhu.field_1724, this.bgymsuvqydkmqnwrzhu.field_1687)
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext();
   }

   public boolean bkctflqpmnptkckehdv(class_746 var1, class_1268 var2, class_1799 var3) {
      if (this.bgymsuvqydkmqnwrzhu.method_18854()
         && var1 != null
         && var1 == this.bgymsuvqydkmqnwrzhu.field_1724
         && this.bgymsuvqydkmqnwrzhu.field_1761 != null
         && this.bgymsuvqydkmqnwrzhu.field_1687 != null) {
         if (var1.method_6115() && var1.method_6058() == var2 && var1.method_6030() == var3) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var4 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(this.bjuwopacjmqoflendvf)) {
               this.bgymsuvqydkmqnwrzhu.field_1761.method_2897(var1);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void btewvctgzwuxdhjclwb() {
      bmkynvmyukrrhprbbah = new bwggljqxrjtwdzgzmrt();
   }

   private static bssjifcbliuubueddkh.bkctflqpmnptkckehdv bbfydiwpzpiuwbkmbam() {
      return new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.WITHHELD, null, class_1799.field_8037);
   }

   private static bssjifcbliuubueddkh.bkctflqpmnptkckehdv bhjltjjkzziwozzegkr() {
      return new bssjifcbliuubueddkh.bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.MISSING_ITEM, null, class_1799.field_8037);
   }

   public record bkctflqpmnptkckehdv(bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw submission, class_1268 hand, class_1799 activeUse) {
      public boolean accepted() {
         return this.submission == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.ACCEPTED;
      }

      public boolean withheldBeforeUse() {
         return this.submission == bzkstwxwvmfnbzwwxya.bgwhwihbukxgcmfkmlw.WITHHELD && this.hand == null;
      }
   }
}
