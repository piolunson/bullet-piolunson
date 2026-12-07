package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bwggljqxrjtwdzgzmrt;
import java.util.LinkedHashMap;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2885;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_640;
import net.minecraft.class_746;

public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bsxubcxqdnuuobulofm bixxkxwnuxprqngbpwr;
   private static final ThreadLocal<bsxubcxqdnuuobulofm.benumylyzzmtucdkghr> bgjnpngkwgalulnjtgr = new ThreadLocal();
   private final com.bulletclient.client.util.bdmvtagzavpyabgrtov<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> bjyudrzxphajxkhkdcb = new com.bulletclient.client.util.bdmvtagzavpyabgrtov<>();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bphpugayllugplxpplz;
   private final com.bulletclient.client.util.bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> bznkdvwcggljyzybjxk = new com.bulletclient.client.util.bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv>(
      
   ) {
      public boolean bkctflqpmnptkckehdv(
         com.bulletclient.client.util.bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2, bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4
      ) {
         class_2338 var5 = class_2338.method_10092(var2);
         if (var1.same(bsxubcxqdnuuobulofm.this.bewgbhukfudkyaeogad())
            && var4.chunk() != null
            && bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_22340(var5)
            && bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8500(var5) == var4.chunk()
            && bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var5) == var4.state()) {
            bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8652(var5, class_2246.field_10124.method_9564(), 18);
            return bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var5).method_26215();
         } else {
            return false;
         }
      }

      public boolean bkctflqpmnptkckehdv(
         com.bulletclient.client.util.bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1,
         long var2,
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4,
         bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var5
      ) {
         if (!var1.sameWorldAndConnection(bsxubcxqdnuuobulofm.this.bewgbhukfudkyaeogad())) {
            return false;
         } else {
            class_2338 var6 = class_2338.method_10092(var2);
            if (!bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_22340(var6)
               || bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8500(var6) != var4.chunk()) {
               return true;
            } else if (!bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var6).method_26215()) {
               return true;
            } else if (var5.state().method_26215()) {
               return true;
            } else {
               bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8652(var6, var5.state(), 18);
               return bsxubcxqdnuuobulofm.this.bxlmatrogqhhngijwkl.field_1687.method_8320(var6) == var5.state();
            }
         }
      }
   };

   public bsxubcxqdnuuobulofm() {
      super(
         "AnchorOptimizer",
         "Predicts accepted anchor removal locally with bounded server-aware recovery",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bixxkxwnuxprqngbpwr = this;
      this.bxlrbwggitbjmynjyzm(-1);
      this.bphpugayllugplxpplz = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Resync Ticks", 20.0, 5.0, 60.0, true));
   }

   private com.bulletclient.client.util.bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx bewgbhukfudkyaeogad() {
      class_634 var1 = this.bxlmatrogqhhngijwkl == null ? null : this.bxlmatrogqhhngijwkl.method_1562();
      return new com.bulletclient.client.util.bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx(
         this.bxlmatrogqhhngijwkl == null ? null : this.bxlmatrogqhhngijwkl.field_1687,
         this.bxlmatrogqhhngijwkl == null ? null : this.bxlmatrogqhhngijwkl.field_1724,
         var1 == null ? null : var1.method_48296()
      );
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bwleqbtbfuixmpsoacx();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (this.bxlmatrogqhhngijwkl != null && this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bjyudrzxphajxkhkdcb.benumylyzzmtucdkghr(this.bewgbhukfudkyaeogad(), this.bznkdvwcggljyzybjxk);
      }
   }

   private void bwleqbtbfuixmpsoacx() {
      if (this.bxlmatrogqhhngijwkl != null && this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bjyudrzxphajxkhkdcb.bkctflqpmnptkckehdv(this.bewgbhukfudkyaeogad(), System.nanoTime(), this.bznkdvwcggljyzybjxk);
         if (!this.blnkycjhotsdbmeggss()) {
            this.bjyudrzxphajxkhkdcb.benumylyzzmtucdkghr(this.bewgbhukfudkyaeogad(), this.bznkdvwcggljyzybjxk);
         }
      }
   }

   public static void bkqwcwztlxwclxcyymk() {
      bsxubcxqdnuuobulofm var0 = bixxkxwnuxprqngbpwr;
      if (var0 != null) {
         var0.bwleqbtbfuixmpsoacx();
      }
   }

   public static boolean bkctflqpmnptkckehdv(Object var0, class_2338 var1) {
      bsxubcxqdnuuobulofm var2 = bixxkxwnuxprqngbpwr;
      return var2 != null
         && var2.bxlmatrogqhhngijwkl != null
         && var2.bxlmatrogqhhngijwkl.method_18854()
         && var1 != null
         && var0 == var2.bxlmatrogqhhngijwkl.field_1687
         && var2.bjyudrzxphajxkhkdcb.bkctflqpmnptkckehdv(var2.bewgbhukfudkyaeogad(), var1.method_10063());
   }

   public static boolean benumylyzzmtucdkghr(Object var0, class_2338 var1) {
      bsxubcxqdnuuobulofm var2 = bixxkxwnuxprqngbpwr;
      return var2 != null
         && var2.bxlmatrogqhhngijwkl != null
         && var2.bxlmatrogqhhngijwkl.method_18854()
         && var0 == var2.bxlmatrogqhhngijwkl.field_1687
         && var2.bjyudrzxphajxkhkdcb.benumylyzzmtucdkghr(var2.bewgbhukfudkyaeogad(), var1.method_10063())
         && var2.bxlmatrogqhhngijwkl.field_1687.method_8320(var1).method_26215();
   }

   public static bsxubcxqdnuuobulofm.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_636 var0, class_746 var1, class_1268 var2, class_3965 var3) {
      bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var4 = (bsxubcxqdnuuobulofm.benumylyzzmtucdkghr)bgjnpngkwgalulnjtgr.get();

      bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var5;
      try {
         var5 = new bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(var4, bixxkxwnuxprqngbpwr, var0, var1, var2, var3);
      } catch (RuntimeException var7) {
         var5 = new bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(var4, null, var0, var1, var2, var3);
      }

      bgjnpngkwgalulnjtgr.set(var5);
      return var5;
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, long var3, long var5, int var7, int var8, class_2885 var9) {
      if (var9 != null) {
         com.bulletclient.client.util.bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(
            var0, var1, var2, var3, var5, var7, var8, var9.method_12543().method_17777().method_10063(), var9.method_12546().ordinal(), var9.method_42080()
         );
         bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var10 = (bsxubcxqdnuuobulofm.benumylyzzmtucdkghr)bgjnpngkwgalulnjtgr.get();
         if (var10 != null && !var10.bcfrhaceimsewmwuilb && var10.bcdtrahseqjepsgonpj != null) {
            var10.bcdtrahseqjepsgonpj
               .bkctflqpmnptkckehdv(
                  var0,
                  var1,
                  var2,
                  var3,
                  var5,
                  var7,
                  var8,
                  var9.method_12543().method_17777().method_10063(),
                  var9.method_12546().ordinal(),
                  var9.method_42080()
               );
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, class_2338 var2, class_2680 var3) {
      if (class_310.method_1551().method_18854() && var2 != null && var3 != null) {
         boolean var4 = var3.method_27852(class_2246.field_23152);
         com.bulletclient.client.util.bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var0, var1, var2.method_10063(), bjbuqboszjjecjhwvtr(var3));
         bsxubcxqdnuuobulofm var5 = bixxkxwnuxprqngbpwr;
         if (var5 != null && var5.bxlmatrogqhhngijwkl != null) {
            var5.bjyudrzxphajxkhkdcb
               .bkctflqpmnptkckehdv(
                  var5.bewgbhukfudkyaeogad(),
                  var0,
                  var1,
                  var2.method_10063(),
                  new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var3, null),
                  !var4,
                  var5.bznkdvwcggljyzybjxk
               );
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, int var2) {
      if (class_310.method_1551().method_18854()) {
         com.bulletclient.client.util.bvdpwmeksstpuskuqac.bvvjsfohvxmiundfxqx(var0, var1, var2);
         bsxubcxqdnuuobulofm var3 = bixxkxwnuxprqngbpwr;
         if (var3 != null && var3.bxlmatrogqhhngijwkl != null) {
            var3.bjyudrzxphajxkhkdcb.bkctflqpmnptkckehdv(var3.bewgbhukfudkyaeogad(), var0, var1, var2, var3.bznkdvwcggljyzybjxk);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, int var2, int var3) {
      class_310 var4 = class_310.method_1551();
      if (var4.method_18854() && var4.field_1687 != null && var4.field_1687 == var0) {
         Long var5 = com.bulletclient.client.util.bvdpwmeksstpuskuqac.bqvfnbleutdmpguxhqn(var0, var1);
         if (var5 != null) {
            class_2338 var6 = class_2338.method_10092(var5);
            if (var6.method_10263() >> 4 == var2 && var6.method_10260() >> 4 == var3 && var4.field_1687.method_22340(var6)) {
               class_2680 var7 = var4.field_1687.method_8500(var6).method_8320(var6);
               com.bulletclient.client.util.bvdpwmeksstpuskuqac.bkctflqpmnptkckehdv(var0, var1, var5, bjbuqboszjjecjhwvtr(var7));
            }
         }

         bsxubcxqdnuuobulofm var14 = bixxkxwnuxprqngbpwr;
         if (var14 != null && var14.bxlmatrogqhhngijwkl != null && var14.bjyudrzxphajxkhkdcb.bscjxglzhldnogbwkci() != 0) {
            com.bulletclient.client.util.bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var15 = var14.bewgbhukfudkyaeogad();
            if (var15.world() == var0 && var15.connection() == var1 && var14.bxlmatrogqhhngijwkl.field_1687 != null) {
               LinkedHashMap var8 = new LinkedHashMap();

               for (long var10 : var14.bjyudrzxphajxkhkdcb.bkctflqpmnptkckehdv(var15)) {
                  class_2338 var12 = class_2338.method_10092(var10);
                  if (var12.method_10263() >> 4 == var2 && var12.method_10260() >> 4 == var3 && var14.bxlmatrogqhhngijwkl.field_1687.method_22340(var12)) {
                     class_2680 var13 = var14.bxlmatrogqhhngijwkl.field_1687.method_8500(var12).method_8320(var12);
                     var8.put(
                        var10,
                        new com.bulletclient.client.util.bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw<>(
                           new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var13, null), !var13.method_27852(class_2246.field_23152)
                        )
                     );
                  }
               }

               var14.bjyudrzxphajxkhkdcb.bkctflqpmnptkckehdv(var15, var0, var1, var8, var14.bznkdvwcggljyzybjxk);
            }
         }
      }
   }

   private static int bjbuqboszjjecjhwvtr(class_2680 var0) {
      if (var0.method_27852(class_2246.field_23152)) {
         return (Integer)var0.method_11654(class_4969.field_23153);
      } else {
         return var0.method_27852(class_2246.field_10171) ? 5 : -1;
      }
   }

   private int beeuhvxazhvaafppfdu() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      class_640 var2 = var1 != null && this.bxlmatrogqhhngijwkl.field_1724 != null ? var1.method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667()) : null;
      return var2 == null ? 0 : Math.max(0, var2.method_2959());
   }

   private boolean bxdqzobyltkxlokvcvp(class_2338 var1) {
      Boolean var2 = (Boolean)this.bxlmatrogqhhngijwkl.field_1687.method_75728().method_75697(class_12206.field_63757, var1);
      return Boolean.FALSE.equals(var2);
   }

   public static final class benumylyzzmtucdkghr implements AutoCloseable {
      private final bsxubcxqdnuuobulofm.benumylyzzmtucdkghr bzaivrjljcprarvjxle;
      private final bsxubcxqdnuuobulofm bzxgxjoeebaqffqwket;
      private final class_746 bzovqxpfdeampmnceco;
      private final class_636 bjqebmtiszaxvmkawpg;
      private final Object byviptctimltojxntnq;
      private final class_1268 bjkmpkumihhcmjvyqmd;
      private final class_2338 bxjuseauacdqkbbldoj;
      private final class_2338 bfnencddzgtjvoegwvv;
      private final com.bulletclient.client.util.bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx bdqbzvrigtcmwcqhaev;
      private final long boebzuddnuyuzphdcpr;
      private final class_1799 bajmssmacdwpltqhnet;
      private final class_1799 bysuskbeojzzzeklvsx;
      private final bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bkphzcbwxftngdoqohn;
      private final com.bulletclient.client.util.bhvdvppnlbjgaonttre.benumylyzzmtucdkghr bcdtrahseqjepsgonpj;
      private final boolean boniglrkobboxdmrwzg;
      private boolean bcfrhaceimsewmwuilb;
      private boolean bejuzdmlwjowysmpdrs;

      private benumylyzzmtucdkghr(
         bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var1, bsxubcxqdnuuobulofm var2, class_636 var3, class_746 var4, class_1268 var5, class_3965 var6
      ) {
         this.bzaivrjljcprarvjxle = var1;
         this.bzxgxjoeebaqffqwket = var2;
         this.bzovqxpfdeampmnceco = var4;
         this.bjkmpkumihhcmjvyqmd = var5;
         this.bjqebmtiszaxvmkawpg = var3;
         class_310 var7 = var2 == null ? null : var2.bxlmatrogqhhngijwkl;
         boolean var8 = var2 != null
            && var2.blnkycjhotsdbmeggss()
            && var7 != null
            && var7.method_18854()
            && var4 != null
            && var7.field_1724 == var4
            && var7.field_1687 != null
            && var7.method_1562() != null
            && var3 != null
            && var7.field_1761 == var3
            && var4.method_5805()
            && !var4.method_7325()
            && var6 != null
            && var5 != null
            && var7.field_1755 == null
            && var7.method_1569();
         this.byviptctimltojxntnq = var8 ? var3.method_2920() : null;
         this.bxjuseauacdqkbbldoj = var6 == null ? null : var6.method_17777().method_10062();
         this.bfnencddzgtjvoegwvv = var6 == null ? null : this.bxjuseauacdqkbbldoj.method_10093(var6.method_17780());
         this.bdqbzvrigtcmwcqhaev = var8 ? var2.bewgbhukfudkyaeogad() : null;
         this.boebzuddnuyuzphdcpr = var8 ? bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc() : -1L;
         this.bajmssmacdwpltqhnet = var8 ? var4.method_6047().method_7972() : class_1799.field_8037;
         this.bysuskbeojzzzeklvsx = var8 ? var4.method_6079().method_7972() : class_1799.field_8037;
         this.bkphzcbwxftngdoqohn = var8
            ? new bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
               var7.field_1687.method_8320(this.bxjuseauacdqkbbldoj),
               var7.field_1687.method_22340(this.bxjuseauacdqkbbldoj) ? var7.field_1687.method_8500(this.bxjuseauacdqkbbldoj) : null
            )
            : null;
         com.bulletclient.client.util.bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var9 = var8 ? bbcajhubpjjjivgrnqs.bizoxthmgsbrftvbqjg() : null;
         boolean var10 = var9 != null
            && var9.actor() == var4
            && var9.world() == this.bdqbzvrigtcmwcqhaev.world()
            && var9.connection() == this.bdqbzvrigtcmwcqhaev.connection();
         this.bcdtrahseqjepsgonpj = !var10
            ? null
            : new com.bulletclient.client.util.bhvdvppnlbjgaonttre.benumylyzzmtucdkghr(var9, this.bxjuseauacdqkbbldoj.method_10063(), var5.ordinal());
         this.boniglrkobboxdmrwzg = var8
            && this.boebzuddnuyuzphdcpr > 0L
            && this.bkphzcbwxftngdoqohn.chunk() != null
            && this.bkphzcbwxftngdoqohn.state().method_27852(class_2246.field_23152)
            && (Integer)this.bkphzcbwxftngdoqohn.state().method_11654(class_4969.field_23153) > 0
            && !var4.method_21823()
            && !this.bajmssmacdwpltqhnet.method_31574(class_1802.field_8801)
            && !this.bysuskbeojzzzeklvsx.method_31574(class_1802.field_8801)
            && var2.bxdqzobyltkxlokvcvp(this.bxjuseauacdqkbbldoj);
      }

      public void bkctflqpmnptkckehdv(class_1269 var1) {
         if (!this.bejuzdmlwjowysmpdrs && !this.bcfrhaceimsewmwuilb) {
            this.bejuzdmlwjowysmpdrs = true;
            if (this.bcdtrahseqjepsgonpj != null
               && this.bzxgxjoeebaqffqwket == bsxubcxqdnuuobulofm.bixxkxwnuxprqngbpwr
               && this.bzxgxjoeebaqffqwket.blnkycjhotsdbmeggss()
               && var1 != null
               && var1.method_23665()) {
               int var2 = this.bcdtrahseqjepsgonpj.bqmydyyvhqqepkjvrfx();
               if (var2 > 0
                  && this.bdqbzvrigtcmwcqhaev.same(this.bzxgxjoeebaqffqwket.bewgbhukfudkyaeogad())
                  && this.boebzuddnuyuzphdcpr == bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc()) {
                  if (this.bzxgxjoeebaqffqwket.bxlmatrogqhhngijwkl.field_1761 == this.bjqebmtiszaxvmkawpg
                     && this.bjqebmtiszaxvmkawpg.method_2920() == this.byviptctimltojxntnq
                     && this.bzovqxpfdeampmnceco.method_5805()
                     && !this.bzovqxpfdeampmnceco.method_7325()) {
                     com.bulletclient.client.util.bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bizoxthmgsbrftvbqjg();
                     if (var3 != null
                        && var3.actor() == this.bzovqxpfdeampmnceco
                        && var3.world() == this.bdqbzvrigtcmwcqhaev.world()
                        && var3.connection() == this.bdqbzvrigtcmwcqhaev.connection()
                        && var3.epoch() == this.bcdtrahseqjepsgonpj.bjowlqkgxhwmrmwkkuv().epoch()
                        && var3.tick() == this.bcdtrahseqjepsgonpj.bjowlqkgxhwmrmwkkuv().tick()) {
                        if (!this.bzxgxjoeebaqffqwket.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bxjuseauacdqkbbldoj).method_26215()) {
                           this.bzxgxjoeebaqffqwket
                              .bjyudrzxphajxkhkdcb
                              .bkctflqpmnptkckehdv(this.bdqbzvrigtcmwcqhaev, this.bxjuseauacdqkbbldoj.method_10063(), var2);
                        }

                        if (!this.bzxgxjoeebaqffqwket.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bfnencddzgtjvoegwvv).method_26215()) {
                           this.bzxgxjoeebaqffqwket
                              .bjyudrzxphajxkhkdcb
                              .bkctflqpmnptkckehdv(this.bdqbzvrigtcmwcqhaev, this.bfnencddzgtjvoegwvv.method_10063(), var2);
                        }

                        if (this.boniglrkobboxdmrwzg
                           && !this.bzovqxpfdeampmnceco.method_21823()
                           && this.bzxgxjoeebaqffqwket.bxlmatrogqhhngijwkl.field_1687.method_22340(this.bxjuseauacdqkbbldoj)
                           && this.bzxgxjoeebaqffqwket.bxlmatrogqhhngijwkl.field_1687.method_8500(this.bxjuseauacdqkbbldoj) == this.bkphzcbwxftngdoqohn.chunk()
                           && this.bzxgxjoeebaqffqwket.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bxjuseauacdqkbbldoj) == this.bkphzcbwxftngdoqohn.state()
                           && class_1799.method_7973(this.bajmssmacdwpltqhnet, this.bzovqxpfdeampmnceco.method_6047())
                           && class_1799.method_7973(this.bysuskbeojzzzeklvsx, this.bzovqxpfdeampmnceco.method_6079())
                           && this.bzxgxjoeebaqffqwket.bxdqzobyltkxlokvcvp(this.bxjuseauacdqkbbldoj)) {
                           this.bzxgxjoeebaqffqwket
                              .bjyudrzxphajxkhkdcb
                              .bkctflqpmnptkckehdv(
                                 this.bdqbzvrigtcmwcqhaev,
                                 this.bxjuseauacdqkbbldoj.method_10063(),
                                 this.bkphzcbwxftngdoqohn,
                                 var2,
                                 System.nanoTime(),
                                 (int)this.bzxgxjoeebaqffqwket.bphpugayllugplxpplz.bhjfvyxsgudcgswdbor(),
                                 this.bzxgxjoeebaqffqwket.beeuhvxazhvaafppfdu(),
                                 this.bzxgxjoeebaqffqwket.bznkdvwcggljyzybjxk
                              );
                        }
                     }
                  }
               }
            }
         }
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bcfrhaceimsewmwuilb = true;
            if (bsxubcxqdnuuobulofm.bgjnpngkwgalulnjtgr.get() == this) {
               if (this.bzaivrjljcprarvjxle == null) {
                  bsxubcxqdnuuobulofm.bgjnpngkwgalulnjtgr.remove();
               } else {
                  bsxubcxqdnuuobulofm.bgjnpngkwgalulnjtgr.set(this.bzaivrjljcprarvjxle);
               }
            }
         }
      }
   }

   private record bkctflqpmnptkckehdv(class_2680 state, Object chunk) {
   }
}
