package com.bulletclient.client.util.spear;

import com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh;
import com.bulletclient.client.util.bcelrbgusqneyedjyxk;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1893;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public final class bfxqezogxjgsojjjzvw {
   private bfxqezogxjgsojjjzvw() {
   }

   public static bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      bssjifcbliuubueddkh var0, Predicate<class_1297> var1, Predicate<class_1799> var2, boolean var3
   ) {
      class_310 var4 = class_310.method_1551();
      if (var0 != null && var0.blnkycjhotsdbmeggss() && var4.field_1724 != null && var4.field_1687 != null && var1 != null && var2 != null) {
         int var5 = var4.field_1724.method_31548().method_67532();
         return bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var4.field_1724.method_6047(), null);
      } else {
         return null;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bssjifcbliuubueddkh var0, bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var1, Predicate<class_1297> var2) {
      class_310 var3 = class_310.method_1551();
      if (var1 != null
         && var3.field_1724 != null
         && var3.field_1687 != null
         && var3.field_1724.method_31548().method_67532() == var1.candidate().slot()
         && class_1799.method_31577(var1.candidate().stack(), var3.field_1724.method_6047())
         && class_1799.method_31577(var1.originalStack(), var3.field_1724.method_31548().method_5438(var1.originalSlot()))) {
         bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var4 = bkctflqpmnptkckehdv(
            var0, var2, var0x -> true, var1.automatic(), var1.originalSlot(), var1.originalStack(), var1.contact().target()
         );
         return var4 != null
            && var4.candidate().slot() == var1.candidate().slot()
            && var4.contact().target() == var1.contact().target()
            && bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var1.contact(), var4.contact());
      } else {
         return false;
      }
   }

   private static bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      final bssjifcbliuubueddkh var0, Predicate<class_1297> var1, Predicate<class_1799> var2, boolean var3, int var4, final class_1799 var5, class_1309 var6
   ) {
      final class_310 var7 = class_310.method_1551();
      if (var7.field_1724 != null && var7.field_1687 != null && var0.bogltrkimytylbnqqve(var4) && var0.bpzotoruksazpirqayu(var5)) {
         final class bkctflqpmnptkckehdv implements bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx<class_1799, class_1297> {
            class_1799 bkiafcilokuwtaaxhpy = var5;
            class_3966 bwhrpokqsfznptxjcsw;

            public class_1799 boeyxzpnhkmtgpnavxc() {
               return var5;
            }

            public class_1799 bvgkcivcsphmfabycgo(int var1) {
               return var0.bogltrkimytylbnqqve(var1) ? var7.field_1724.method_31548().method_5438(var1) : class_1799.field_8037;
            }

            public boolean balpwbirdtcjsyomfzp(class_1799 var1) {
               return var1.method_31573(class_3489.field_42611);
            }

            public boolean bepdoysokkaokjgcnpg(class_1799 var1) {
               return var1.method_31573(class_3489.field_42612);
            }

            public boolean bcychykbhkvhpabaqdh(class_1799 var1) {
               return var1.method_31573(class_3489.field_63257);
            }

            public boolean bhobugchdsaaunxcako(class_1799 var1) {
               return byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var1, class_1893.field_63420, var7.field_1687) > 0;
            }

            public boolean bxwubizsxerxvvgyccx(class_1799 var1) {
               return var0.bpzotoruksazpirqayu(var1);
            }

            public double bcelhfldkdfsqcoxrsm(class_1799 var1) {
               this.bkiafcilokuwtaaxhpy = var1;
               return bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var7.field_1724, var1).method_76739(var7.field_1724);
            }

            @Override
            public bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw<class_1297> bepdoysokkaokjgcnpg(double var1) {
               if (Double.isFinite(var1) && !(var1 <= 0.0)) {
                  class_239 var3 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var7.field_1724, this.bkiafcilokuwtaaxhpy)
                     .method_76733(var7.field_1724, 0.0F, var1x -> var1x != var7.field_1724 && !var1x.method_7325() && var1x.method_5863());
                  class_3966 var4 = var3 instanceof class_3966 var5x ? var5x : null;
                  if (this.bkiafcilokuwtaaxhpy.method_31573(class_3489.field_63257)) {
                     this.bwhrpokqsfznptxjcsw = var4;
                  }

                  return var3 != null && var3.method_17783() != class_240.field_1333
                     ? new bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw<>(var4 == null ? null : var4.method_17782())
                     : null;
               } else {
                  return null;
               }
            }

            public boolean bgwhwihbukxgcmfkmlw(class_1297 var1, class_1297 var2) {
               return var1 == var2;
            }
         }

         bkctflqpmnptkckehdv var8 = new bkctflqpmnptkckehdv();
         class_1297 var9 = null;
         if (var3) {
            bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var10 = bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var8);
            if (var10 == null) {
               return null;
            }

            bvvjsfohvxmiundfxqx.bgwhwihbukxgcmfkmlw var11 = var8.bepdoysokkaokjgcnpg(var8.bcelhfldkdfsqcoxrsm((class_1799)var10.stack()));
            if (var11 == null) {
               return null;
            }

            var9 = (class_1297)var11.entity();
         }

         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var13 = bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var8, var9);
         if (var13 != null
            && var2.test((class_1799)var13.stack())
            && var8.bwhrpokqsfznptxjcsw != null
            && var8.bwhrpokqsfznptxjcsw.method_17782() instanceof class_1309 var14
            && (var6 == null || var14 == var6)
            && var1.test(var14)) {
            bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var15 = bcelrbgusqneyedjyxk.benumylyzzmtucdkghr(
               var7.field_1724, (class_1799)var13.stack(), var13.slot(), var2x -> var2x == var14 && var1.test(var2x)
            );
            return var15 != null && var15.target() == var14 && !var7.field_1724.method_75202((class_1799)var13.stack(), 0)
               ? new bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var13, var15, var8.bwhrpokqsfznptxjcsw, var4, var5, var3)
               : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public record benumylyzzmtucdkghr(
      bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<class_1799> candidate,
      bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv contact,
      class_3966 hit,
      int originalSlot,
      class_1799 originalStack,
      boolean automatic
   ) {
      public benumylyzzmtucdkghr(
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<class_1799> candidate,
         bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv contact,
         class_3966 hit,
         int originalSlot,
         class_1799 originalStack,
         boolean automatic
      ) {
         candidate = new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv<>(candidate.slot(), ((class_1799)candidate.stack()).method_7972());
         originalStack = originalStack.method_7972();
         this.candidate = candidate;
         this.contact = contact;
         this.hit = hit;
         this.originalSlot = originalSlot;
         this.originalStack = originalStack;
         this.automatic = automatic;
      }
   }
}
