package com.bulletclient.client.util;

import com.bulletclient.client.mixin.EntityAccessor;
import java.util.UUID;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_156;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class bcelhfldkdfsqcoxrsm {
   private final com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi bfodroicahhwwazuajd;
   private final bxgooclidzwohpzvqfu bkxicbhaqazpykkrmig;
   private final ThreadLocal<bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv> bwkwrffwrvvckwcueig = new ThreadLocal();
   private bcelhfldkdfsqcoxrsm.benumylyzzmtucdkghr bkmozqvosccpvdrzvfh;
   private long boruljksbuxgaugzmoy = Long.MIN_VALUE;

   public bcelhfldkdfsqcoxrsm(com.bulletclient.client.module.modules.combat.bdyoawrbljahdmcyqqi var1, bxgooclidzwohpzvqfu var2) {
      this.bfodroicahhwwazuajd = var1;
      this.bkxicbhaqazpykkrmig = var2;
   }

   private bmvzrzkeketbzabjbig.benumylyzzmtucdkghr brjmflnnuwtobramjjj(class_746 var1) {
      class_310 var2 = class_310.method_1551();
      class_634 var3 = var2.method_1562();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      if (var1 != null && var2.field_1724 == var1 && var2.field_1687 != null && var3 != null && var4 != null && var4.connection() == var3.method_48296()) {
         bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var5 = new bmvzrzkeketbzabjbig.benumylyzzmtucdkghr(
            var1,
            var2.field_1687,
            var4.connection(),
            var4.epoch(),
            var4.generatedSequence(),
            var4.admittedAttackSerial(),
            var1.field_6012,
            var1.method_31548().method_67532(),
            var1.method_6047().method_7909(),
            var1.method_23317(),
            var1.method_23318(),
            var1.method_23321(),
            var1.method_5751(),
            var1.method_36454(),
            var1.method_36455(),
            var1.method_5791()
         );
         return bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv(var5, var5, true) ? var5 : null;
      } else {
         return null;
      }
   }

   private boolean bsxubcxqdnuuobulofm(class_746 var1, class_1297 var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_18854()
         && this.bfodroicahhwwazuajd.bbvkvgojxikfsqxwoww()
         && var1 != null
         && var3.field_1724 == var1
         && var3.field_1687 != null
         && var3.method_1562() != null
         && var3.method_1562().method_48296().method_10758()
         && var2 != null
         && this.bkxicbhaqazpykkrmig.target() == var2
         && this.bkxicbhaqazpykkrmig.bsuyzaoqwgswiuksfin()
         && this.bfodroicahhwwazuajd.buildzptucejjuytrjl(var2)
         && !var2.method_31481()
         && var2.method_73183() == var3.field_1687
         && this.boruljksbuxgaugzmoy != this.bkxicbhaqazpykkrmig.brrfufjxytmazlcnbkf()) {
         long var4 = class_156.method_658();
         long var6 = this.bkxicbhaqazpykkrmig.bfmvaiexzsudhmktckr();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var8 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var8 != null && var8.connection() == var3.method_1562().method_48296()) {
            EntityAccessor var9 = (EntityAccessor)var2;
            class_243 var10 = var9.bullet$getPosition();
            class_238 var11 = var9.bullet$getBoundingBox();
            bcelhfldkdfsqcoxrsm.benumylyzzmtucdkghr var12 = this.bkmozqvosccpvdrzvfh;
            if (var12 != null
               && var12.actor() == var1
               && var12.level() == var3.field_1687
               && var12.listener() == var3.method_1562()
               && var12.connection() == var8.connection()
               && var12.target() == var2
               && var12.uuid().equals(var2.method_5667())) {
               if (var4 < var12.firstSeen() || var8.epoch() != var12.epoch()) {
                  this.boruljksbuxgaugzmoy = this.bkxicbhaqazpykkrmig.brrfufjxytmazlcnbkf();
                  return false;
               }

               if (!var12.position().equals(var10) || !var12.bounds().equals(var11)) {
                  this.bkmozqvosccpvdrzvfh = new bcelhfldkdfsqcoxrsm.benumylyzzmtucdkghr(
                     var1, var3.field_1687, var3.method_1562(), var8.connection(), var2, var2.method_5667(), var10, var11, var4, var8.epoch()
                  );
               }
            } else {
               this.bkmozqvosccpvdrzvfh = new bcelhfldkdfsqcoxrsm.benumylyzzmtucdkghr(
                  var1, var3.field_1687, var3.method_1562(), var8.connection(), var2, var2.method_5667(), var10, var11, var4, var8.epoch()
               );
            }

            long var13 = Math.min(var6, this.bkmozqvosccpvdrzvfh.firstSeen());
            return var4 >= var13 && var4 - var13 <= this.bfodroicahhwwazuajd.bvfvigrumitusftyuuf();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean biwzzcptwarlwsbpttu(class_746 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var1 != null
         && !var1.method_6047().method_31574(class_1802.field_49814)
         && var1.method_6047().method_58694(class_9334.field_63631) == null
         && (var2 == null || !var2.bbctmugrvnvtazigpzn())
         && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bamlyporgcrlsldxtee()
         && !bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq());
   }

   public class_239 bkctflqpmnptkckehdv(Supplier<class_239> var1, BiPredicate<class_239, class_239> var2) {
      this.bkxicbhaqazpykkrmig.bhckqojyhxidraerpml();
      this.bhckqojyhxidraerpml();
      class_746 var3 = class_310.method_1551().field_1724;
      if (this.biwzzcptwarlwsbpttu(var3) && this.bsxubcxqdnuuobulofm(var3, this.bkxicbhaqazpykkrmig.target())) {
         bhapaoucoksdlnuxexu.bfmsfqjaabqndfovgzl();
         return (class_239)var1.get();
      } else {
         return this.bkxicbhaqazpykkrmig.benumylyzzmtucdkghr(var1, var2);
      }
   }

   public bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(class_1657 var1, class_1297 var2) {
      class_310 var3 = class_310.method_1551();
      bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv var4 = (bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv)this.bwkwrffwrvvckwcueig.get();
      class_746 var5 = var3.field_1724;
      boolean var6 = var4 == null && var1 == var5 && this.biwzzcptwarlwsbpttu(var5) && this.bsxubcxqdnuuobulofm(var5, var2);
      com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var7 = var6
         ? com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.boltgrtfmhydqwfvunm()
         : null;
      bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var8 = var6 ? this.brjmflnnuwtobramjjj(var5) : null;
      bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv var9 = new bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv(
         this, var4, var5, var2, var8, var6 ? var5.method_6047().method_7972() : null, this.bkxicbhaqazpykkrmig.brrfufjxytmazlcnbkf(), var7, var6
      );
      this.bwkwrffwrvvckwcueig.set(var9);
      return var9;
   }

   public static bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv brtaentmmgeiouquoqe() {
      return new bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv(null, null, null, null, null, null, 0L, null, false);
   }

   public boolean bkctflqpmnptkckehdv(class_746 var1, class_1297 var2, BiPredicate<class_1799, class_238> var3) {
      bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv var4 = (bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv)this.bwkwrffwrvvckwcueig.get();
      if (var4 != null
         && !var4.bcfrhaceimsewmwuilb
         && !var4.bbglrtlipbekfoorinl
         && var4.bwvjtlbtrjkpqmqyadw
         && var4.bijpkzizrhtcuqskult == var1
         && var4.bugbeejhptqwdbptjts == var2
         && var4.bdmvynuhaslhhnlkbyk != null
         && var4.bdmvynuhaslhhnlkbyk.ready()
         && var4.bgoygyebwzrzlxjcecn == this.bkxicbhaqazpykkrmig.brrfufjxytmazlcnbkf()
         && this.biwzzcptwarlwsbpttu(var1)
         && this.bsxubcxqdnuuobulofm(var1, var2)) {
         bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var5 = this.brjmflnnuwtobramjjj(var1);
         if (var5 != null && var5.equals(var4.bckwwwyawomipsbljuw) && class_1799.method_7973(var4.bocovjrycatevyfvmcd, var1.method_6047())) {
            class_310 var6 = class_310.method_1551();
            EntityAccessor var7 = (EntityAccessor)var2;
            class_243 var8 = var7.bullet$getPosition();
            class_238 var9 = var7.bullet$getBoundingBox();
            class_1799 var10 = var1.method_6047().method_7972();
            long var11 = this.bkxicbhaqazpykkrmig.brrfufjxytmazlcnbkf();

            class_239 var13;
            label103: {
               boolean var16;
               try (bhapaoucoksdlnuxexu var14 = bhapaoucoksdlnuxexu.bqzfakbbmxmobqdhbtk()) {
                  class_238 var15 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var2);
                  if (var3.test(var10, var9) && var3.test(var10, var15) && this.bkctflqpmnptkckehdv(var6, var1, var2, var15)) {
                     var13 = var1.method_76762(1.0F, var1);
                     break label103;
                  }

                  var16 = false;
               }

               return var16;
            }

            if (var13 instanceof class_3966 var19
               && var19.method_17782() == var2
               && this.bsxubcxqdnuuobulofm(var1, var2)
               && var11 == this.bkxicbhaqazpykkrmig.brrfufjxytmazlcnbkf()
               && var8.equals(var7.bullet$getPosition())
               && var9.equals(var7.bullet$getBoundingBox())
               && var5.equals(this.brjmflnnuwtobramjjj(var1))
               && class_1799.method_7973(var10, var1.method_6047())
               && var4.bdmvynuhaslhhnlkbyk.ready()
               && this.bwkwrffwrvvckwcueig.get() == var4
               && !var4.bcfrhaceimsewmwuilb) {
               var4.bbglrtlipbekfoorinl = true;
               return true;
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

   private boolean bkctflqpmnptkckehdv(class_310 var1, class_746 var2, class_1297 var3, class_238 var4) {
      class_243 var5 = var2.method_5836(1.0F);
      class_243 var6 = new class_243(
         Math.max(var4.field_1323, Math.min(var4.field_1320, var5.field_1352)),
         Math.max(var4.field_1322, Math.min(var4.field_1325, var5.field_1351)),
         Math.max(var4.field_1321, Math.min(var4.field_1324, var5.field_1350))
      );
      double var7 = var5.method_1025(var6);
      if (var7 <= 1.0E-12) {
         return true;
      } else if (var1.field_1687.method_17742(new class_3959(var5, var6, class_3960.field_17559, class_242.field_1348, var2)).method_17783()
         != class_240.field_1333) {
         return false;
      } else {
         class_3966 var9 = class_1675.method_18075(
            var2, var5, var6, new class_238(var5, var6).method_1014(1.0), var1x -> var1x != var3 && !var1x.method_7325() && var1x.method_5863(), var7
         );
         return var9 == null;
      }
   }

   public void bhckqojyhxidraerpml() {
      if (this.bfodroicahhwwazuajd.bbvkvgojxikfsqxwoww() && this.bkxicbhaqazpykkrmig.target() != null) {
         if (this.bkxicbhaqazpykkrmig.bsuyzaoqwgswiuksfin()) {
            long var1 = class_156.method_658();
            long var3 = this.bkxicbhaqazpykkrmig.bfmvaiexzsudhmktckr();
            if (this.bkmozqvosccpvdrzvfh != null) {
               var3 = Math.min(var3, this.bkmozqvosccpvdrzvfh.firstSeen());
            }

            if (var1 < var3 || var1 - var3 > this.bfodroicahhwwazuajd.bvfvigrumitusftyuuf()) {
               this.bkxicbhaqazpykkrmig.bbizuvaoziosfaebcjt();
            }
         }
      } else {
         this.bkmozqvosccpvdrzvfh = null;
         this.boruljksbuxgaugzmoy = Long.MIN_VALUE;
      }
   }

   private record benumylyzzmtucdkghr(
      class_746 actor,
      class_638 level,
      class_634 listener,
      Object connection,
      class_1297 target,
      UUID uuid,
      class_243 position,
      class_238 bounds,
      long firstSeen,
      long epoch
   ) {
   }

   public static final class bkctflqpmnptkckehdv implements AutoCloseable {
      private final bcelhfldkdfsqcoxrsm bgzblspepathptrorcw;
      private final bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv bstbeanmwsxvojatpby;
      private final class_746 bijpkzizrhtcuqskult;
      private final class_1297 bugbeejhptqwdbptjts;
      private final bmvzrzkeketbzabjbig.benumylyzzmtucdkghr bckwwwyawomipsbljuw;
      private final class_1799 bocovjrycatevyfvmcd;
      private final long bgoygyebwzrzlxjcecn;
      private final com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw bdmvynuhaslhhnlkbyk;
      private final boolean bwvjtlbtrjkpqmqyadw;
      private boolean bbglrtlipbekfoorinl;
      private boolean bcfrhaceimsewmwuilb;

      private bkctflqpmnptkckehdv(
         bcelhfldkdfsqcoxrsm var1,
         bcelhfldkdfsqcoxrsm.bkctflqpmnptkckehdv var2,
         class_746 var3,
         class_1297 var4,
         bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var5,
         class_1799 var6,
         long var7,
         com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var9,
         boolean var10
      ) {
         this.bgzblspepathptrorcw = var1;
         this.bstbeanmwsxvojatpby = var2;
         this.bijpkzizrhtcuqskult = var3;
         this.bugbeejhptqwdbptjts = var4;
         this.bckwwwyawomipsbljuw = var5;
         this.bocovjrycatevyfvmcd = var6;
         this.bgoygyebwzrzlxjcecn = var7;
         this.bdmvynuhaslhhnlkbyk = var9;
         this.bwvjtlbtrjkpqmqyadw = var10;
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;

            try {
               if (this.bgzblspepathptrorcw != null) {
                  if (this.bgzblspepathptrorcw.bwkwrffwrvvckwcueig.get() == this && this.bstbeanmwsxvojatpby != null) {
                     this.bgzblspepathptrorcw.bwkwrffwrvvckwcueig.set(this.bstbeanmwsxvojatpby);
                  } else {
                     this.bgzblspepathptrorcw.bwkwrffwrvvckwcueig.remove();
                  }
               }
            } finally {
               if (this.bdmvynuhaslhhnlkbyk != null) {
                  this.bdmvynuhaslhhnlkbyk.close();
               }
            }
         }
      }
   }
}
