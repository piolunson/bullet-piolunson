package com.bulletclient.client.util;

import com.bulletclient.client.mixin.EntityAccessor;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_156;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2684;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_7422;
import net.minecraft.class_746;

public final class bxgooclidzwohpzvqfu {
   private final com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi bycwakbijrcigawsvdw;
   private final bxwubizsxerxvvgyccx<class_2684> byginldjcpfifqhibly = new bxwubizsxerxvvgyccx<>(128);
   private final class_7422 bwpotqgaocpecrblumf = new class_7422();
   private class_1297 bwtmjyoodldjlwlvais;
   private UUID bfejtfwtmldhhbnbouj;
   private class_638 bsgjhcgcrotdlheiueq;
   private class_634 listener;
   private class_746 bzovqxpfdeampmnceco;
   private class_243 bqpxnzttgyjoauyjamm;
   private long bkzjsvsmqjbqessbidv;
   private long bzgnmldnyqnlezklqwh = -1L;
   private long blggkrlvbxbxgeiwddv;
   private long bjzjnkoahktcyujixyr;
   private long bzlbeojlemyusgqbxti = -1L;
   private double bcroldqxtdkgqrsbnld;
   private double bhumllzxtupyjufkjjt;
   private int bfoxxdoeaszazeeqzws;
   private int byeummbibrgjrfvtvbd;

   public bxgooclidzwohpzvqfu(com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi var1) {
      this.bycwakbijrcigawsvdw = var1;
   }

   private class_310 btwmxxmfxbaengqvthw() {
      return class_310.method_1551();
   }

   private boolean bhzvzgbsiqnobesynvm() {
      class_310 var1 = this.btwmxxmfxbaengqvthw();
      return var1 != null
         && var1.method_18854()
         && this.bwtmjyoodldjlwlvais != null
         && var1.field_1687 == this.bsgjhcgcrotdlheiueq
         && var1.field_1724 == this.bzovqxpfdeampmnceco
         && var1.method_1562() == this.listener
         && this.listener != null
         && this.listener.method_2890() == this.bsgjhcgcrotdlheiueq
         && this.bsgjhcgcrotdlheiueq.method_8469(this.bwtmjyoodldjlwlvais.method_5628()) == this.bwtmjyoodldjlwlvais
         && this.bwtmjyoodldjlwlvais.method_5667().equals(this.bfejtfwtmldhhbnbouj)
         && !this.bwtmjyoodldjlwlvais.method_31481()
         && this.bwtmjyoodldjlwlvais.method_5805();
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv var2) {
      class_310 var3 = this.btwmxxmfxbaengqvthw();
      if (var3 != null
         && var3.field_1687 != null
         && var3.field_1724 != null
         && var3.method_1562() != null
         && var1 != null
         && var1.method_73183() == var3.field_1687
         && !var1.method_66247()
         && var3.field_1687.method_8469(var1.method_5628()) == var1
         && this.bycwakbijrcigawsvdw.buildzptucejjuytrjl(var1)) {
         class_238 var4 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1);
         class_243 var5 = var3.field_1724.method_33571();
         double var6 = Math.max(var4.field_1323 - var5.field_1352, Math.max(0.0, var5.field_1352 - var4.field_1320));
         double var8 = Math.max(var4.field_1322 - var5.field_1351, Math.max(0.0, var5.field_1351 - var4.field_1325));
         double var10 = Math.max(var4.field_1321 - var5.field_1350, Math.max(0.0, var5.field_1350 - var4.field_1324));
         return bhobugchdsaaunxcako.barmyywqevseuzkmjfd(Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10), var2.minRange(), var2.maxRange());
      } else {
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(class_1297 var1, long var2) {
      if (var1 != this.bwtmjyoodldjlwlvais || !this.bhzvzgbsiqnobesynvm()) {
         this.bxlrbwggitbjmynjyzm(true);
         if (var1 != null) {
            class_310 var4 = this.btwmxxmfxbaengqvthw();
            this.bwtmjyoodldjlwlvais = var1;
            this.bfejtfwtmldhhbnbouj = var1.method_5667();
            this.bzovqxpfdeampmnceco = var4.field_1724;
            this.bsgjhcgcrotdlheiueq = var4.field_1687;
            this.listener = var4.method_1562();
            this.bkzjsvsmqjbqessbidv = var2;
            this.blggkrlvbxbxgeiwddv = var2;
         }
      }
   }

   public void bagrdiehfoleyifnkvk(class_1297 var1) {
      class_310 var2 = this.btwmxxmfxbaengqvthw();
      if (var2 != null && var2.method_18854() && this.bycwakbijrcigawsvdw.bvjrgiquxecitvorsbi()) {
         bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv var3 = this.bycwakbijrcigawsvdw.bfbavmqrlueudkakzve();
         if (this.bkctflqpmnptkckehdv(var1, var3)) {
            if ("Hit".equals(var3.targetMode())) {
               this.bkctflqpmnptkckehdv(var1, class_156.method_658());
            }

            if (this.bwtmjyoodldjlwlvais == var1) {
               this.bzgnmldnyqnlezklqwh = class_156.method_658();
            }
         }
      }
   }

   public void bhckqojyhxidraerpml() {
      class_310 var1 = this.btwmxxmfxbaengqvthw();
      if (var1 != null && var1.method_18854() && this.bfoxxdoeaszazeeqzws <= 0 && this.byeummbibrgjrfvtvbd <= 0) {
         if (this.bwtmjyoodldjlwlvais != null && !this.bhzvzgbsiqnobesynvm()) {
            this.bxlrbwggitbjmynjyzm(false);
         }

         if (!this.bycwakbijrcigawsvdw.bvjrgiquxecitvorsbi()) {
            this.bxlrbwggitbjmynjyzm(true);
         } else {
            bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv var2 = this.bycwakbijrcigawsvdw.bfbavmqrlueudkakzve();
            long var3 = class_156.method_658();
            if ("Crosshair".equals(var2.targetMode())) {
               class_1297 var5 = var1.field_1692;
               if (!this.bkctflqpmnptkckehdv(var5, var2)) {
                  var5 = null;
               }

               if (var5 != this.bwtmjyoodldjlwlvais) {
                  this.bkctflqpmnptkckehdv(var5, var3);
               }
            }

            if (this.bwtmjyoodldjlwlvais != null) {
               if (this.bkctflqpmnptkckehdv(this.bwtmjyoodldjlwlvais, var2)
                  && (!"Hit".equals(var2.targetMode()) || bhobugchdsaaunxcako.bfxqezogxjgsojjjzvw(var3, this.bzgnmldnyqnlezklqwh, var2.lastAttackTime()))) {
                  if (bhobugchdsaaunxcako.benumylyzzmtucdkghr(var2.pauseOnHurt(), this.bzovqxpfdeampmnceco.field_6235, var2.hurtTime())) {
                     this.bkctflqpmnptkckehdv(var3, var2);
                  } else if (!this.byginldjcpfifqhibly.active()
                     || Double.compare(this.bcroldqxtdkgqrsbnld, var2.minLatency()) == 0
                        && Double.compare(this.bhumllzxtupyjufkjjt, var2.maxLatency()) == 0
                        && !(var2.chance() <= 0.0)) {
                     if (this.byginldjcpfifqhibly.bbcnwnsagshdshpfueg(var3)) {
                        this.benumylyzzmtucdkghr(var3, var2);
                     }
                  } else {
                     this.bkctflqpmnptkckehdv(var3, var2);
                  }
               } else {
                  this.bxlrbwggitbjmynjyzm(true);
               }
            }
         }
      }
   }

   public boolean benumylyzzmtucdkghr(class_634 var1, class_2684 var2) {
      if (this.bfoxxdoeaszazeeqzws > 0) {
         return false;
      } else {
         class_310 var3 = this.btwmxxmfxbaengqvthw();
         if (var3 != null && var3.method_18854() && var1 == var3.method_1562()) {
            this.bhckqojyhxidraerpml();
            if (this.bycwakbijrcigawsvdw.bvjrgiquxecitvorsbi()
               && this.bhzvzgbsiqnobesynvm()
               && var1 == this.listener
               && var2.method_11645(this.bsgjhcgcrotdlheiueq) == this.bwtmjyoodldjlwlvais) {
               bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv var4 = this.bycwakbijrcigawsvdw.bfbavmqrlueudkakzve();
               long var5 = class_156.method_658();
               if (bhobugchdsaaunxcako.benumylyzzmtucdkghr(var4.pauseOnHurt(), this.bzovqxpfdeampmnceco.field_6235, var4.hurtTime())) {
                  this.bkctflqpmnptkckehdv(var5, var4);
                  return false;
               } else if (this.byginldjcpfifqhibly.active()
                  || bhobugchdsaaunxcako.benumylyzzmtucdkghr(var5, this.bkzjsvsmqjbqessbidv, var4.targetDelay()) && var5 >= this.blggkrlvbxbxgeiwddv) {
                  if (!this.byginldjcpfifqhibly.active()) {
                     if (!var2.method_22826()) {
                        return false;
                     }

                     if (!bhobugchdsaaunxcako.bszckwcugsbsuzhekpq(var4.chance(), ThreadLocalRandom.current().nextDouble(100.0))) {
                        this.blggkrlvbxbxgeiwddv = var5 + Math.max(50L, byjelzpbojcrbjcccwc(var4.minTrackDelay(), var4.maxTrackDelay()));
                        return false;
                     }

                     long var7 = byjelzpbojcrbjcccwc(var4.minLatency(), var4.maxLatency());
                     if (!this.byginldjcpfifqhibly.btewvctgzwuxdhjclwb(var5, var7)) {
                        return false;
                     }

                     this.bjzjnkoahktcyujixyr++;
                     this.bzlbeojlemyusgqbxti = var5;
                     this.bcroldqxtdkgqrsbnld = var4.minLatency();
                     this.bhumllzxtupyjufkjjt = var4.maxLatency();
                     this.bwpotqgaocpecrblumf.method_43494(this.bwtmjyoodldjlwlvais.method_43389().method_60933());
                     this.bqpxnzttgyjoauyjamm = this.bwpotqgaocpecrblumf.method_60933();
                  }

                  if (!this.byginldjcpfifqhibly.benumylyzzmtucdkghr(var2, var5)) {
                     this.bkctflqpmnptkckehdv(var5, var4);
                     return false;
                  } else {
                     if (var2.method_22826()) {
                        this.bqpxnzttgyjoauyjamm = this.bwpotqgaocpecrblumf.method_43489(var2.method_36150(), var2.method_36151(), var2.method_36152());
                        this.bwpotqgaocpecrblumf.method_43494(this.bqpxnzttgyjoauyjamm);
                        com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi.bxxahpbipmllcftmlok(this.bwtmjyoodldjlwlvais);
                        brnavjyuyalholsdzul.bsxubcxqdnuuobulofm(this.bwtmjyoodldjlwlvais, false);
                     }

                     bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
                        this.bwtmjyoodldjlwlvais,
                        var2.method_22826(),
                        var2.method_11652(),
                        var2.method_11649(),
                        var2.method_11650(),
                        var2.method_11653(),
                        false,
                        this.bqpxnzttgyjoauyjamm
                     );
                     if (var2.method_22826() && this.btystfolxyfyyzdrucb()) {
                        this.bkctflqpmnptkckehdv(var5, var4);
                     }

                     return true;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private boolean btystfolxyfyyzdrucb() {
      if (this.bqpxnzttgyjoauyjamm == null) {
         return false;
      } else {
         class_243 var1 = this.bzovqxpfdeampmnceco.method_5836(1.0F);
         class_238 var2 = this.bwtmjyoodldjlwlvais.method_5829();
         class_238 var3 = var2.method_997(this.bqpxnzttgyjoauyjamm.method_1020(this.bwtmjyoodldjlwlvais.method_73189()));
         return var3.method_49271(var1) + 1.0E-8 < var2.method_49271(var1);
      }
   }

   private static long byjelzpbojcrbjcccwc(double var0, double var2) {
      long var4 = Math.max(0L, Math.round(Math.min(var0, var2)));
      long var6 = Math.min(2500L, Math.max(var4, Math.round(Math.max(var0, var2))));
      var4 = Math.min(var4, var6);
      return var4 == var6 ? var4 : ThreadLocalRandom.current().nextLong(var4, var6 + 1L);
   }

   private void bkctflqpmnptkckehdv(long var1, bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv var3) {
      if (this.byginldjcpfifqhibly.active()) {
         try {
            this.bknejqrozkauvshcipp();
         } finally {
            this.bqpxnzttgyjoauyjamm = null;
            this.blggkrlvbxbxgeiwddv = var1 + byjelzpbojcrbjcccwc(var3.minTrackDelay(), var3.maxTrackDelay());
         }
      }
   }

   private void bknejqrozkauvshcipp() {
      if (!this.bhzvzgbsiqnobesynvm()) {
         this.byginldjcpfifqhibly.bupjcdexpmkvgzzrtxp();
      } else {
         class_634 var1 = this.listener;
         this.bfoxxdoeaszazeeqzws++;

         try {
            this.byginldjcpfifqhibly.benumylyzzmtucdkghr(var1x -> var1x.method_11651(var1));
         } finally {
            this.bfoxxdoeaszazeeqzws--;
         }
      }
   }

   private void benumylyzzmtucdkghr(long var1, bxgooclidzwohpzvqfu.bkctflqpmnptkckehdv var3) {
      if (!this.bhzvzgbsiqnobesynvm()) {
         this.bxlrbwggitbjmynjyzm(false);
      } else {
         class_634 var4 = this.listener;
         this.bfoxxdoeaszazeeqzws++;

         try {
            this.byginldjcpfifqhibly.bkctflqpmnptkckehdv(var1, var1x -> var1x.method_11651(var4));
         } finally {
            this.bfoxxdoeaszazeeqzws--;
            if (this.byginldjcpfifqhibly.bwsrjvjsfweibunzlcu()) {
               this.bqpxnzttgyjoauyjamm = null;
               this.blggkrlvbxbxgeiwddv = var1 + byjelzpbojcrbjcccwc(var3.minTrackDelay(), var3.maxTrackDelay());
            }
         }
      }
   }

   public void bwijabzmdztepdtymmn(int var1) {
      if (this.bwtmjyoodldjlwlvais != null && this.bwtmjyoodldjlwlvais.method_5628() == var1 && this.bfoxxdoeaszazeeqzws <= 0) {
         this.bxlrbwggitbjmynjyzm(true);
      }
   }

   public void bgrgdzfqbrrqtknjzgi(int var1) {
      if (this.bwtmjyoodldjlwlvais != null && this.bwtmjyoodldjlwlvais.method_5628() == var1) {
         this.bxlrbwggitbjmynjyzm(false);
      }
   }

   public void bxlrbwggitbjmynjyzm(boolean var1) {
      if (this.bfoxxdoeaszazeeqzws <= 0 && this.byeummbibrgjrfvtvbd <= 0) {
         this.bjzjnkoahktcyujixyr++;
         this.bzlbeojlemyusgqbxti = -1L;

         try {
            if (var1) {
               this.bknejqrozkauvshcipp();
            }
         } finally {
            this.byginldjcpfifqhibly.bupjcdexpmkvgzzrtxp();
            this.bqpxnzttgyjoauyjamm = null;
            this.bwtmjyoodldjlwlvais = null;
            this.bfejtfwtmldhhbnbouj = null;
            this.bzovqxpfdeampmnceco = null;
            this.bsgjhcgcrotdlheiueq = null;
            this.listener = null;
            this.bzgnmldnyqnlezklqwh = -1L;
            this.bkzjsvsmqjbqessbidv = this.blggkrlvbxbxgeiwddv = 0L;
         }
      }
   }

   public boolean bzjupyapamtwdjoxqmt() {
      return this.bfoxxdoeaszazeeqzws > 0;
   }

   public boolean bsuyzaoqwgswiuksfin() {
      return !this.byginldjcpfifqhibly.bwsrjvjsfweibunzlcu() && this.bhzvzgbsiqnobesynvm();
   }

   public long brrfufjxytmazlcnbkf() {
      return this.bjzjnkoahktcyujixyr;
   }

   public long bfmvaiexzsudhmktckr() {
      return this.bzlbeojlemyusgqbxti;
   }

   public void bbizuvaoziosfaebcjt() {
      class_310 var1 = this.btwmxxmfxbaengqvthw();
      if (var1 != null && var1.method_18854() && this.bfoxxdoeaszazeeqzws == 0 && this.byeummbibrgjrfvtvbd == 0) {
         this.bkctflqpmnptkckehdv(class_156.method_658(), this.bycwakbijrcigawsvdw.bfbavmqrlueudkakzve());
      }
   }

   public boolean bjwailypctxfslnlmwe() {
      return this.bhzvzgbsiqnobesynvm()
         && this.bycwakbijrcigawsvdw.bvjrgiquxecitvorsbi()
         && (
            this.byeummbibrgjrfvtvbd > 0
               || this.bsuyzaoqwgswiuksfin()
               || !this.bwtmjyoodldjlwlvais.method_73189().equals(this.bwtmjyoodldjlwlvais.method_43389().method_60933())
         );
   }

   public class_1297 target() {
      return this.bhzvzgbsiqnobesynvm() ? this.bwtmjyoodldjlwlvais : null;
   }

   public int bscjxglzhldnogbwkci() {
      return this.bsuyzaoqwgswiuksfin() ? this.byginldjcpfifqhibly.size() : 0;
   }

   public long bhpqzyswpydtdayuslt() {
      return this.bsuyzaoqwgswiuksfin() ? this.byginldjcpfifqhibly.bjxdqckuiesknxsfats(class_156.method_658()) : 0L;
   }

   public long baytvqdxrtcfgbqamry() {
      return this.bsuyzaoqwgswiuksfin() ? this.byginldjcpfifqhibly.bfqhaqpruozbilxpfho() : 0L;
   }

   public class_243 bpywisneejwqpwojmfi(class_1297 var1) {
      return var1 == this.bwtmjyoodldjlwlvais && this.bsuyzaoqwgswiuksfin() ? this.bqpxnzttgyjoauyjamm : null;
   }

   public boolean bfxqezogxjgsojjjzvw(class_1297 var1, class_243 var2, class_243 var3) {
      return !this.bjwailypctxfslnlmwe()
         || this.bwtmjyoodldjlwlvais == var1
         || !bcychykbhkvhpabaqdh.bfxqezogxjgsojjjzvw(bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(this.bwtmjyoodldjlwlvais), var2, var3);
   }

   public <T> T benumylyzzmtucdkghr(Supplier<T> var1, BiPredicate<T, T> var2) {
      this.bhckqojyhxidraerpml();
      if (!this.bjwailypctxfslnlmwe()) {
         return (T)var1.get();
      } else {
         class_1297 var3 = this.bwtmjyoodldjlwlvais;
         class_746 var4 = this.bzovqxpfdeampmnceco;
         class_638 var5 = this.bsgjhcgcrotdlheiueq;
         class_634 var6 = this.listener;
         UUID var7 = this.bfejtfwtmldhhbnbouj;
         Supplier var8 = () -> {
            bhapaoucoksdlnuxexu.bfmsfqjaabqndfovgzl();
            return var1.get();
         };
         if (!this.bsuyzaoqwgswiuksfin()) {
            return this.bsxubcxqdnuuobulofm(var8);
         } else {
            Object var9 = var8.get();
            Object var10 = this.bsxubcxqdnuuobulofm(var8);
            if (!this.bhzvzgbsiqnobesynvm()
               || this.bwtmjyoodldjlwlvais != var3
               || this.bzovqxpfdeampmnceco != var4
               || this.bsgjhcgcrotdlheiueq != var5
               || this.listener != var6
               || !var7.equals(this.bfejtfwtmldhhbnbouj)
               || !this.bycwakbijrcigawsvdw.bvjrgiquxecitvorsbi()) {
               this.bhckqojyhxidraerpml();
               return (T)var8.get();
            } else if (this.bsuyzaoqwgswiuksfin() && !var2.test(var9, var10)) {
               this.bkctflqpmnptkckehdv(class_156.method_658(), this.bycwakbijrcigawsvdw.bfbavmqrlueudkakzve());
               return this.bsxubcxqdnuuobulofm(var8);
            } else {
               return (T)var10;
            }
         }
      }
   }

   public <T> T bsxubcxqdnuuobulofm(Supplier<T> var1) {
      if (!this.bjwailypctxfslnlmwe()) {
         return (T)var1.get();
      } else {
         class_1297 var2 = this.bwtmjyoodldjlwlvais;
         class_243 var3 = this.bsuyzaoqwgswiuksfin() ? this.bqpxnzttgyjoauyjamm : var2.method_43389().method_60933();
         if (var3 == null) {
            return (T)var1.get();
         } else {
            EntityAccessor var4 = (EntityAccessor)var2;
            class_243 var5 = var4.bullet$getPosition();
            class_238 var6 = var4.bullet$getBoundingBox();
            this.byeummbibrgjrfvtvbd++;

            Object var7;
            try {
               var4.bullet$setPosition(var3);
               var4.bullet$setBoundingBox(var6.method_997(var3.method_1020(var5)));
               var7 = var1.get();
            } finally {
               var4.bullet$setPosition(var5);
               var4.bullet$setBoundingBox(var6);
               this.byeummbibrgjrfvtvbd--;
            }

            return (T)var7;
         }
      }
   }

   public record bkctflqpmnptkckehdv(
      String targetMode,
      double minRange,
      double maxRange,
      double minLatency,
      double maxLatency,
      double minTrackDelay,
      double maxTrackDelay,
      double chance,
      boolean pauseOnHurt,
      int hurtTime,
      long lastAttackTime,
      long targetDelay
   ) {
   }
}
