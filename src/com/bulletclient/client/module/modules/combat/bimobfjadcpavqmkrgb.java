package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.util.bpvqghyyqcbnbqxnzhb;
import java.util.Locale;
import net.minecraft.class_10185;
import net.minecraft.class_2535;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class bimobfjadcpavqmkrgb extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bimobfjadcpavqmkrgb bdnrnrdwtdkqmlxnxdw;
   private final bpvqghyyqcbnbqxnzhb bzcaeklexoaewckmhhb = new bpvqghyyqcbnbqxnzhb();
   private class_746 bourprkffrprzjomcos;
   private class_638 bzelbzfyyfqpeyocbcu;
   private Object bmvzrzkeketbzabjbig;
   private Object bprszlvecxczsczcycx;
   private Object biloditjmzrqydsiacs;
   private Object bgjuamwxccujcdncwtd;
   private class_746 brmyzufmdtfnlfaoozy;
   private boolean bhsdokirmvgpqmyxncm;
   private boolean bmzpnfornyobtugvtor;
   private boolean bnceaubrnfjksuurnah;
   private boolean bcfiksrtjbjysqzgftq;
   private long bwnbjzbnbnzzzsxcfrj;
   private long bnxqbtunmjgirewueqy;
   private long bfwwjddrbecyqsisqdg;

   public bimobfjadcpavqmkrgb() {
      super(
         "KeepSprint",
         "Resumes native sprint after an attack stop; keeps vanilla slowdown",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.UNAUDITED
      );
      this.bxlrbwggitbjmynjyzm(-1);
      bdnrnrdwtdkqmlxnxdw = this;
   }

   public static bimobfjadcpavqmkrgb blbcgyapiuyhvtglila() {
      return bdnrnrdwtdkqmlxnxdw;
   }

   public void bduerghvnfxovuowvek(Object var1) {
      if (var1 != null && var1 == this.bxlmatrogqhhngijwkl.field_1724) {
         this.bwevzlnikoxgaortros();
         class_746 var2 = this.bzfwwvfetwufcnvuxve();
         this.bzcaeklexoaewckmhhb.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.NATIVE_ATTACK);
         if (var2 != null && this.benumylyzzmtucdkghr(bgqurtxjxahwllrsdlj(var2), bobwzwehhhdsnmvhjhg(var2))) {
            this.bgjuamwxccujcdncwtd = this.biloditjmzrqydsiacs;
            this.brmyzufmdtfnlfaoozy = var2;
            this.bhsdokirmvgpqmyxncm = var2.method_5624();
            this.bmzpnfornyobtugvtor = ((LocalPlayerSentStateAccessor)var2).bullet$getWasSprinting();
            this.bnceaubrnfjksuurnah = bdfpyujcbstexaombjv();
            this.bwnbjzbnbnzzzsxcfrj = var2.field_6012;
            this.bnxqbtunmjgirewueqy = System.nanoTime();
         }
      }
   }

   public void barmyywqevseuzkmjfd(Object var1) {
      if (var1 != null && var1 == this.bxlmatrogqhhngijwkl.field_1724 && var1 == this.brmyzufmdtfnlfaoozy) {
         Object var2 = this.bgjuamwxccujcdncwtd;
         boolean var3 = this.bhsdokirmvgpqmyxncm;
         boolean var4 = this.bmzpnfornyobtugvtor;
         boolean var5 = this.bnceaubrnfjksuurnah;
         long var6 = this.bwnbjzbnbnzzzsxcfrj;
         long var8 = this.bnxqbtunmjgirewueqy;
         this.bwevzlnikoxgaortros();
         class_746 var10 = this.bzfwwvfetwufcnvuxve();
         long var11 = System.nanoTime();
         if (var10 != null
            && var2 == this.biloditjmzrqydsiacs
            && var3
            && !var10.method_5624()
            && var10.field_6012 == var6
            && var11 >= var8
            && var11 - var8 <= 250000000L
            && var5 == bdfpyujcbstexaombjv()
            && this.benumylyzzmtucdkghr(bgqurtxjxahwllrsdlj(var10), bobwzwehhhdsnmvhjhg(var10))) {
            this.bcfiksrtjbjysqzgftq = var5;
            this.bzcaeklexoaewckmhhb.bkctflqpmnptkckehdv(this.biloditjmzrqydsiacs, var10.field_6012, var11, var4);
         }
      }
   }

   public class_10185 bkctflqpmnptkckehdv(class_10185 var1, boolean var2) {
      if (var1 == null) {
         return null;
      } else {
         class_746 var3 = this.bzfwwvfetwufcnvuxve();
         if (var3 == null) {
            return var1;
         } else {
            bpvqghyyqcbnbqxnzhb.benumylyzzmtucdkghr var4 = this.bzcaeklexoaewckmhhb
               .bkctflqpmnptkckehdv(
                  this.biloditjmzrqydsiacs,
                  var3.field_6012,
                  System.nanoTime(),
                  this.benumylyzzmtucdkghr(var1, var2),
                  var3.method_5624(),
                  ((LocalPlayerSentStateAccessor)var3).bullet$getWasSprinting()
               );
            if (var4.action() == bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.NONE) {
               return var1;
            } else {
               boolean var5 = var4.action() == bpvqghyyqcbnbqxnzhb.bkctflqpmnptkckehdv.START;
               if (!var5 && var4.first()) {
                  var3.method_5728(false);
               }

               return var1.comp_3165() == var5
                  ? var1
                  : new class_10185(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162(), var1.comp_3163(), var1.comp_3164(), var5);
            }
         }
      }
   }

   public void benumylyzzmtucdkghr(Object var1, boolean var2) {
      if (var1 != null && var1 == this.bxlmatrogqhhngijwkl.field_1724) {
         class_746 var3 = this.bzfwwvfetwufcnvuxve();
         if (var3 != null) {
            if (this.bzcaeklexoaewckmhhb
               .benumylyzzmtucdkghr(
                  this.biloditjmzrqydsiacs,
                  var3.field_6012,
                  System.nanoTime(),
                  this.benumylyzzmtucdkghr(bgqurtxjxahwllrsdlj(var3), bobwzwehhhdsnmvhjhg(var3)),
                  var3.method_5624(),
                  var2
               )) {
               this.bfwwjddrbecyqsisqdg++;
            }
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      class_746 var1 = this.bzfwwvfetwufcnvuxve();
      if (var1 != null) {
         this.bzcaeklexoaewckmhhb
            .benumylyzzmtucdkghr(
               this.biloditjmzrqydsiacs, var1.field_6012, System.nanoTime(), this.benumylyzzmtucdkghr(bgqurtxjxahwllrsdlj(var1), bobwzwehhhdsnmvhjhg(var1))
            );
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.btewvctgzwuxdhjclwb();
      this.bfwwjddrbecyqsisqdg = 0L;
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.btewvctgzwuxdhjclwb();
   }

   public long bpiphedjpqogcchkhbk() {
      return this.bfwwjddrbecyqsisqdg;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return "Native resumes "
         + this.bfwwjddrbecyqsisqdg
         + " | "
         + this.bzcaeklexoaewckmhhb.btiplpmbfpzkkuvznqs().name().toLowerCase(Locale.ROOT).replace('_', ' ');
   }

   private class_746 bzfwwvfetwufcnvuxve() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      class_2535 var2 = var1 == null ? null : var1.method_48296();
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && var1 != null
         && var2 != null) {
         if (this.bxlmatrogqhhngijwkl.field_1724 != this.bourprkffrprzjomcos
            || this.bxlmatrogqhhngijwkl.field_1687 != this.bzelbzfyyfqpeyocbcu
            || var1 != this.bmvzrzkeketbzabjbig
            || var2 != this.bprszlvecxczsczcycx) {
            this.btewvctgzwuxdhjclwb();
            this.bourprkffrprzjomcos = this.bxlmatrogqhhngijwkl.field_1724;
            this.bzelbzfyyfqpeyocbcu = this.bxlmatrogqhhngijwkl.field_1687;
            this.bmvzrzkeketbzabjbig = var1;
            this.bprszlvecxczsczcycx = var2;
            this.biloditjmzrqydsiacs = new Object();
            this.bcfiksrtjbjysqzgftq = bdfpyujcbstexaombjv();
         }

         boolean var3 = bdfpyujcbstexaombjv();
         if (this.bcfiksrtjbjysqzgftq != var3) {
            this.bzcaeklexoaewckmhhb.bkctflqpmnptkckehdv(bpvqghyyqcbnbqxnzhb.bvvjsfohvxmiundfxqx.AUTO_SPRINT_CHANGED);
            this.bwevzlnikoxgaortros();
            this.bcfiksrtjbjysqzgftq = var3;
         }

         return this.bourprkffrprzjomcos;
      } else {
         this.btewvctgzwuxdhjclwb();
         return null;
      }
   }

   private boolean benumylyzzmtucdkghr(class_10185 var1, boolean var2) {
      class_746 var3 = this.bxlmatrogqhhngijwkl.field_1724;
      if (var3 != null
         && var1 != null
         && var1.comp_3159()
         && var2
         && !var1.comp_3164()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && var3.method_5805()
         && !var3.method_29504()
         && !var3.method_7325()
         && !var3.method_6113()
         && !var3.method_5765()
         && !var3.method_6128()
         && !var3.method_31549().field_7479
         && !var3.method_6115()) {
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var4 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         if (var4 != null && var4.blnkycjhotsdbmeggss()) {
            return false;
         } else {
            bucoluonrhhcgfjnzzy var5 = bucoluonrhhcgfjnzzy.bjsedkchztnigjpcqxa();
            if (var5 != null && var5.blnkycjhotsdbmeggss()) {
               return false;
            } else {
               bfxqezogxjgsojjjzvw var6 = bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
               return var6 == null || !var6.bjriiuymtuhhvicugdj();
            }
         }
      } else {
         return false;
      }
   }

   private static class_10185 bgqurtxjxahwllrsdlj(class_746 var0) {
      return var0.field_3913 == null ? null : var0.field_3913.field_54155;
   }

   private static boolean bobwzwehhhdsnmvhjhg(class_746 var0) {
      return var0.field_3913 != null && var0.field_3913.method_20622();
   }

   private static boolean bdfpyujcbstexaombjv() {
      com.bulletclient.client.module.modules.movement.bsxubcxqdnuuobulofm var0 = com.bulletclient.client.module.modules.movement.bsxubcxqdnuuobulofm.bbvsnipxthrwbaslulr();
      return var0 != null && var0.blnkycjhotsdbmeggss();
   }

   private void bwevzlnikoxgaortros() {
      this.bgjuamwxccujcdncwtd = null;
      this.brmyzufmdtfnlfaoozy = null;
      this.bhsdokirmvgpqmyxncm = false;
      this.bmzpnfornyobtugvtor = false;
   }

   private void btewvctgzwuxdhjclwb() {
      this.bzcaeklexoaewckmhhb.bobwzwehhhdsnmvhjhg();
      this.bwevzlnikoxgaortros();
      this.bourprkffrprzjomcos = null;
      this.bzelbzfyyfqpeyocbcu = null;
      this.bmvzrzkeketbzabjbig = this.bprszlvecxczsczcycx = this.biloditjmzrqydsiacs = null;
   }
}
