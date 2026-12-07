package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.class_10185;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class bsmeqzoihnuefmyjogr {
   private final bsmeqzoihnuefmyjogr.benumylyzzmtucdkghr bacukbsnymsilraeofl;
   private final class_746 bjyyxesilhnpgscnoon;
   private final class_638 byyywmoryfuvvbjhkzn;
   private bogltrkimytylbnqqve.bsxubcxqdnuuobulofm bqkpswfoxyhhefkglkc;
   private bsmeqzoihnuefmyjogr.bkctflqpmnptkckehdv blpprzzmbdgllupqrva;
   private String bgfcomuxqgioildesxk = "";
   private String bnltrnmiaiuwhnechzd = "";
   private String bgoeawriwqobmkfliox = "";
   private long bsvammzozaqawjeysrs;
   private long bvsgcrkzdiuulsikgqe;
   private long bntkoweejjdywynnboa;
   private double bvlgmarokchpcofwnpf = Double.MAX_VALUE;
   private boolean baetuhkdmyvepymhzlm;
   private boolean bylzgcurhtkolwlldam;
   private boolean bsytpoqgufdzgwawadm;
   private boolean bvmscbaobsfcvmpvcwm;
   private boolean btgapienmryutqtkozj;
   private boolean right;
   private boolean bhrytnxmpdpomrrrgcy;
   private boolean bbcvyotpzfizofdphdk;
   private class_243 bfrqyvrwknmxnlebkkv;

   public bsmeqzoihnuefmyjogr(bsmeqzoihnuefmyjogr.benumylyzzmtucdkghr var1) {
      this.bacukbsnymsilraeofl = var1;
      this.bjyyxesilhnpgscnoon = class_310.method_1551().field_1724;
      this.byyywmoryfuvvbjhkzn = class_310.method_1551().field_1687;
   }

   public void bcsayptmquteobpkgqc() {
      this.baetuhkdmyvepymhzlm = this.bvmscbaobsfcvmpvcwm = this.btgapienmryutqtkozj = this.right = this.bylzgcurhtkolwlldam = this.bsytpoqgufdzgwawadm = this.bhrytnxmpdpomrrrgcy = this.bbcvyotpzfizofdphdk = false;
      this.bfrqyvrwknmxnlebkkv = null;
   }

   public void bbqswxpldesafimdtsg() {
      this.bcsayptmquteobpkgqc();
      this.bhrytnxmpdpomrrrgcy = true;
   }

   public void bhuxhnxxrbwerwqeisb() {
      this.bqkpswfoxyhhefkglkc = null;
      this.blpprzzmbdgllupqrva = null;
      this.bbqswxpldesafimdtsg();
      this.bgfcomuxqgioildesxk = "";
   }

   public boolean bgwtbmopfafpjwvplus() {
      return this.blpprzzmbdgllupqrva != null;
   }

   public bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bczpvsylohyyzbgkwja() {
      bsmeqzoihnuefmyjogr.bkctflqpmnptkckehdv var1 = this.blpprzzmbdgllupqrva;
      return var1 == null
         ? this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.ARRIVED, "No pending access route")
         : this.bkctflqpmnptkckehdv(var1.key(), var1.goal(), var1.reachable(), var1.supports());
   }

   public boolean bfvanjsvonseusmlhkc() {
      return this.bqkpswfoxyhhefkglkc != null || this.baetuhkdmyvepymhzlm || this.bylzgcurhtkolwlldam;
   }

   public bsmeqzoihnuefmyjogr.bvvjsfohvxmiundfxqx biwzzcptwarlwsbpttu(class_2338 var1) {
      bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw var2 = this.bdgdfcevnutbjmrbxdt();
      if (var2 != null) {
         this.bhuxhnxxrbwerwqeisb();
         return new bsmeqzoihnuefmyjogr.bvvjsfohvxmiundfxqx(false, Set.of(), var2.state(), var2.message());
      } else {
         bogltrkimytylbnqqve.bvvjsfohvxmiundfxqx var3 = bogltrkimytylbnqqve.bkctflqpmnptkckehdv(
            this.bobkvzzyhqobtygjdzm(),
            bpzotoruksazpirqayu(this.bjyyxesilhnpgscnoon.method_24515()),
            bpzotoruksazpirqayu(var1),
            var1x -> var1x.x() == var1.method_10263() && var1x.y() == var1.method_10264() && var1x.z() == var1.method_10260(),
            false,
            4096
         );
         HashSet var4 = new HashSet();
         var4.add(this.bjyyxesilhnpgscnoon.method_24515().method_10074());
         if (var3.found()) {
            for (bogltrkimytylbnqqve.bsxubcxqdnuuobulofm var6 : var3.steps()) {
               var4.add(bsxubcxqdnuuobulofm(var6.from()).method_10074());
               var4.add(bsxubcxqdnuuobulofm(var6.to()).method_10074());
            }
         }

         return new bsmeqzoihnuefmyjogr.bvvjsfohvxmiundfxqx(var3.found(), Set.copyOf(var4), null, "");
      }
   }

   public class_10185 bhsncswcavjqkbcbwxz() {
      if (this.bhrytnxmpdpomrrrgcy && this.bjyyxesilhnpgscnoon != null && this.byyywmoryfuvvbjhkzn != null) {
         float var1 = this.bjyyxesilhnpgscnoon.method_24828()
            ? this.byyywmoryfuvvbjhkzn.method_8320(this.bjyyxesilhnpgscnoon.method_23314()).method_26204().method_9499()
            : 1.0F;
         double var2 = this.bjyyxesilhnpgscnoon.method_24828()
            ? this.bjyyxesilhnpgscnoon.method_6029() * 0.21600002 / (var1 * var1 * var1)
            : (this.bjyyxesilhnpgscnoon.method_5624() ? 0.026 : 0.02);
         double var4 = !this.bsytpoqgufdzgwawadm && !this.bjyyxesilhnpgscnoon.method_5715()
            ? 1.0
            : this.bjyyxesilhnpgscnoon.method_45325(class_5134.field_51584);
         class_243 var6 = this.bjyyxesilhnpgscnoon.method_18798();
         bguzchkgaerlcaaekld.bkctflqpmnptkckehdv var7 = bguzchkgaerlcaaekld.bkctflqpmnptkckehdv(
            this.bfrqyvrwknmxnlebkkv == null ? 0.0 : this.bfrqyvrwknmxnlebkkv.field_1352 - this.bjyyxesilhnpgscnoon.method_23317(),
            this.bfrqyvrwknmxnlebkkv == null ? 0.0 : this.bfrqyvrwknmxnlebkkv.field_1350 - this.bjyyxesilhnpgscnoon.method_23321(),
            var6.field_1352,
            var6.field_1350,
            this.bjyyxesilhnpgscnoon.method_36454(),
            var2,
            var1 * 0.91,
            var4,
            this.bfrqyvrwknmxnlebkkv == null
         );
         this.baetuhkdmyvepymhzlm = var7.forward() > 0;
         this.bvmscbaobsfcvmpvcwm = var7.forward() < 0;
         this.btgapienmryutqtkozj = var7.strafe() > 0;
         this.right = var7.strafe() < 0;
      }

      return new class_10185(
         this.baetuhkdmyvepymhzlm,
         this.bvmscbaobsfcvmpvcwm,
         this.btgapienmryutqtkozj,
         this.right,
         this.bylzgcurhtkolwlldam,
         this.bsytpoqgufdzgwawadm,
         this.bbcvyotpzfizofdphdk
            && this.baetuhkdmyvepymhzlm
            && !this.bvmscbaobsfcvmpvcwm
            && !this.bsytpoqgufdzgwawadm
            && !this.bylzgcurhtkolwlldam
            && this.bjyyxesilhnpgscnoon.method_24828()
            && !this.bjyyxesilhnpgscnoon.method_6115()
            && (this.bjyyxesilhnpgscnoon.method_7344().method_75882() || this.bjyyxesilhnpgscnoon.method_31549().field_7478)
      );
   }

   public bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(String var1, class_2338 var2, Predicate<class_243> var3, boolean var4) {
      bsmeqzoihnuefmyjogr.bkctflqpmnptkckehdv var5 = new bsmeqzoihnuefmyjogr.bkctflqpmnptkckehdv(var1, var2.method_10062(), var3, var4);
      this.blpprzzmbdgllupqrva = var5;
      this.bcsayptmquteobpkgqc();
      if (this.bjyyxesilhnpgscnoon != null && this.byyywmoryfuvvbjhkzn != null && this.bacukbsnymsilraeofl.bicmvmimifigihhqnyk().bnyczljgrgrtfjswnvo()) {
         if (!this.bacukbsnymsilraeofl.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze()) {
            bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var6 = this.bacukbsnymsilraeofl.bicmvmimifigihhqnyk().bdwjxhkfzawxsysdhfa();
            if (var6.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED) {
               return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED, var6.message());
            }

            if (var6.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
               this.bhuxhnxxrbwerwqeisb();
               return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, var6.message());
            }

            if (!this.bacukbsnymsilraeofl.bicmvmimifigihhqnyk().bynbjgzgcihkvggelze() || var6.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
               return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, var6.message());
            }
         }

         bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw var24 = this.bdgdfcevnutbjmrbxdt();
         if (var24 != null) {
            this.bhuxhnxxrbwerwqeisb();
            return var24;
         } else {
            if (!this.bgfcomuxqgioildesxk.equals(var1)) {
               this.bhuxhnxxrbwerwqeisb();
               this.bgfcomuxqgioildesxk = var1;
               this.bvsgcrkzdiuulsikgqe = this.bntkoweejjdywynnboa = System.nanoTime();
               this.bvlgmarokchpcofwnpf = Double.MAX_VALUE;
            }

            this.blpprzzmbdgllupqrva = var5;
            if (var3.test(this.bjyyxesilhnpgscnoon.method_33571()) && this.bjyyxesilhnpgscnoon.method_24828()) {
               this.bhuxhnxxrbwerwqeisb();
               return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.ARRIVED, "In reach");
            } else if (this.bnltrnmiaiuwhnechzd.equals(var1) && System.nanoTime() < this.bsvammzozaqawjeysrs) {
               return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, this.bgoeawriwqobmkfliox);
            } else {
               if (this.bqkpswfoxyhhefkglkc != null && this.bdakcdhjudotxrnrirj()) {
                  this.bqkpswfoxyhhefkglkc = null;
                  this.bbqswxpldesafimdtsg();
               }

               if (this.bqkpswfoxyhhefkglkc == null) {
                  if (!this.bjyyxesilhnpgscnoon.method_24828()) {
                     return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Waiting to land");
                  }

                  bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var7 = bpzotoruksazpirqayu(this.bjyyxesilhnpgscnoon.method_24515());
                  bogltrkimytylbnqqve.bvvjsfohvxmiundfxqx var8 = bogltrkimytylbnqqve.bkctflqpmnptkckehdv(
                     this.bobkvzzyhqobtygjdzm(), var7, bpzotoruksazpirqayu(var2), var2x -> var3.test(this.bgwhwihbukxgcmfkmlw(var2x)), var4, 4096
                  );
                  if (!var8.found()) {
                     this.bnltrnmiaiuwhnechzd = var1;
                     this.bgoeawriwqobmkfliox = "No supported walking route to this action";
                     this.bsvammzozaqawjeysrs = System.nanoTime() + 500000000L;
                     return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, this.bgoeawriwqobmkfliox);
                  }

                  this.bnltrnmiaiuwhnechzd = "";
                  this.bqkpswfoxyhhefkglkc = var8.first() == null
                     ? new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(var7, var7, bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK, null)
                     : var8.first();
                  if (var8.steps().size() > 1
                     && this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK
                     && Math.abs(
                           (this.bjyyxesilhnpgscnoon.method_23317() - this.bqkpswfoxyhhefkglkc.from().x() - 0.5)
                                 * (this.bqkpswfoxyhhefkglkc.to().z() - this.bqkpswfoxyhhefkglkc.from().z())
                              - (this.bjyyxesilhnpgscnoon.method_23321() - this.bqkpswfoxyhhefkglkc.from().z() - 0.5)
                                 * (this.bqkpswfoxyhhefkglkc.to().x() - this.bqkpswfoxyhhefkglkc.from().x())
                        )
                        <= 0.12) {
                     bogltrkimytylbnqqve.bsxubcxqdnuuobulofm var9 = (bogltrkimytylbnqqve.bsxubcxqdnuuobulofm)var8.steps().get(1);
                     if (var9.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK
                        && this.bqkpswfoxyhhefkglkc.to().equals(var9.from())
                        && this.bqkpswfoxyhhefkglkc.to().x() - this.bqkpswfoxyhhefkglkc.from().x() == var9.to().x() - var9.from().x()
                        && this.bqkpswfoxyhhefkglkc.to().z() - this.bqkpswfoxyhhefkglkc.from().z() == var9.to().z() - var9.from().z()) {
                        this.bqkpswfoxyhhefkglkc = new bogltrkimytylbnqqve.bsxubcxqdnuuobulofm(
                           this.bqkpswfoxyhhefkglkc.from(), var9.to(), bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK, null
                        );
                     }
                  }

                  this.bvsgcrkzdiuulsikgqe = this.bntkoweejjdywynnboa = System.nanoTime();
                  this.bvlgmarokchpcofwnpf = Double.MAX_VALUE;
               }

               class_2338 var25 = bsxubcxqdnuuobulofm(this.bqkpswfoxyhhefkglkc.to());
               class_243 var26 = this.bkctflqpmnptkckehdv(var25, var2, var3);
               if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK && !this.bdweqfedteebsuatzjt(var26)) {
                  class_2338 var27 = this.bjyyxesilhnpgscnoon.method_24515();
                  class_243 var10 = new class_243(var27.method_10263() + 0.5, this.bjyyxesilhnpgscnoon.method_23318(), var27.method_10260() + 0.5);
                  if (!this.bdweqfedteebsuatzjt(var10)) {
                     this.bqkpswfoxyhhefkglkc = null;
                     this.bbqswxpldesafimdtsg();
                     return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Replanning around the changed walking corridor");
                  }

                  var26 = var10;
               }

               double var28 = var26.field_1352 - this.bjyyxesilhnpgscnoon.method_23317();
               double var11 = var26.field_1350 - this.bjyyxesilhnpgscnoon.method_23321();
               double var13 = var28 * var28 + var11 * var11 + Math.abs(var25.method_10264() - this.bjyyxesilhnpgscnoon.method_23318());
               if (var13 < this.bvlgmarokchpcofwnpf - 0.015) {
                  this.bvlgmarokchpcofwnpf = var13;
                  this.bntkoweejjdywynnboa = System.nanoTime();
               }

               if (System.nanoTime() - this.bntkoweejjdywynnboa <= 10000000000L && System.nanoTime() - this.bvsgcrkzdiuulsikgqe <= 30000000000L) {
                  boolean var15 = var3.test(this.bgwhwihbukxgcmfkmlw(this.bqkpswfoxyhhefkglkc.to()));
                  if (!var15
                     && var28 * var28 + var11 * var11 < 0.04
                     && Math.abs(this.bjyyxesilhnpgscnoon.method_23318() - var25.method_10264()) < 0.2
                     && this.bjyyxesilhnpgscnoon.method_24828()) {
                     this.bqkpswfoxyhhefkglkc = null;
                     return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Replanning the next walking step");
                  } else {
                     if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.BRIDGE
                        || this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR) {
                        class_2338 var16 = bsxubcxqdnuuobulofm(this.bqkpswfoxyhhefkglkc.support());
                        if (!this.bsnsgoscledcgljnroo(var16)) {
                           if (!this.bacukbsnymsilraeofl.bdweqfedteebsuatzjt(var16)) {
                              this.bhuxhnxxrbwerwqeisb();
                              return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, "The planned support is no longer clear");
                           }

                           if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR) {
                              double var17 = this.bjyyxesilhnpgscnoon.method_23317() - var16.method_10263() - 0.5;
                              double var19 = this.bjyyxesilhnpgscnoon.method_23321() - var16.method_10260() - 0.5;
                              class_243 var21 = this.bjyyxesilhnpgscnoon.method_18798();
                              this.bacukbsnymsilraeofl.bxanmmhnpahbrczmxmt(false);
                              if (this.bjyyxesilhnpgscnoon.method_24828()
                                 && (
                                    var17 * var17 + var19 * var19 > 0.018
                                       || var21.field_1352 * var21.field_1352 + var21.field_1350 * var21.field_1350 >= 9.0E-6
                                 )) {
                                 this.bhrytnxmpdpomrrrgcy = true;
                                 this.bsytpoqgufdzgwawadm = true;
                                 this.bfrqyvrwknmxnlebkkv = new class_243(
                                    var16.method_10263() + 0.5, this.bjyyxesilhnpgscnoon.method_23318(), var16.method_10260() + 0.5
                                 );
                                 return this.bkctflqpmnptkckehdv(
                                    bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Centering and braking before the support jump"
                                 );
                              }

                              this.bbqswxpldesafimdtsg();
                              if (this.bjyyxesilhnpgscnoon.method_24828()) {
                                 bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var31 = this.bacukbsnymsilraeofl
                                    .bicmvmimifigihhqnyk()
                                    .brtrqdjaojhkiehriqq(var16, this.bacukbsnymsilraeofl.bhmnywfvieyhrsboasr());
                                 if (var31.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM) {
                                    return new bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw(
                                       bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.NEED_ITEM, var31.message(), var31.item()
                                    );
                                 }

                                 if (var31.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED) {
                                    this.bhuxhnxxrbwerwqeisb();
                                    return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED, var31.message());
                                 }

                                 if (var31.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
                                    this.bhuxhnxxrbwerwqeisb();
                                    return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, var31.message());
                                 }

                                 if (var31.kind() != bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.DONE) {
                                    return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, var31.message());
                                 }
                              }
                           }

                           if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR
                              && this.bjyyxesilhnpgscnoon.method_23318() < var16.method_10264() + 1.08) {
                              this.bylzgcurhtkolwlldam = true;
                              return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Jumping to place a support underfoot");
                           }

                           bmsiagvvqmtpsklemjm.bvvjsfohvxmiundfxqx var30 = this.bacukbsnymsilraeofl
                              .bicmvmimifigihhqnyk()
                              .benumylyzzmtucdkghr(var16, this.bacukbsnymsilraeofl.bhmnywfvieyhrsboasr(), true);
                           if (var30.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NEED_ITEM) {
                              return new bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw(
                                 bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.NEED_ITEM, var30.message(), var30.item()
                              );
                           }

                           if (var30.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.FAILED) {
                              this.bhuxhnxxrbwerwqeisb();
                              return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED, var30.message());
                           }

                           if (var30.kind() == bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw.NO_CONTACT) {
                              if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR && !this.bjyyxesilhnpgscnoon.method_24828()
                                 )
                               {
                                 this.bbqswxpldesafimdtsg();
                                 return this.bkctflqpmnptkckehdv(
                                    bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Landing before retrying the support placement"
                                 );
                              }

                              this.bhuxhnxxrbwerwqeisb();
                              return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, "Replanning the support placement contact");
                           }

                           return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Waiting for the support block");
                        }

                        if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR
                           && this.bjyyxesilhnpgscnoon.method_23318() < var25.method_10264() - 0.15) {
                           this.bbqswxpldesafimdtsg();
                           return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Landing on the received support");
                        }
                     }

                     this.bacukbsnymsilraeofl.bxanmmhnpahbrczmxmt(false);
                     this.bhrytnxmpdpomrrrgcy = true;
                     this.bfrqyvrwknmxnlebkkv = var26;
                     this.bylzgcurhtkolwlldam = this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.JUMP_UP
                        && (this.bjyyxesilhnpgscnoon.method_24828() || this.bjyyxesilhnpgscnoon.method_23318() < var25.method_10264());
                     this.bsytpoqgufdzgwawadm = var15
                        && this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK
                        && this.bjyyxesilhnpgscnoon.method_24828()
                        && Math.abs(this.bjyyxesilhnpgscnoon.method_23318() - var25.method_10264()) < 0.15
                        && var28 * var28 + var11 * var11 < 0.25
                        && this.bjyyxesilhnpgscnoon.method_18798().field_1352 * this.bjyyxesilhnpgscnoon.method_18798().field_1352
                              + this.bjyyxesilhnpgscnoon.method_18798().field_1350 * this.bjyyxesilhnpgscnoon.method_18798().field_1350
                           < 9.0E-4;
                     double var29 = var2.method_10263() + 0.5 - this.bjyyxesilhnpgscnoon.method_23317();
                     double var18 = var2.method_10260() + 0.5 - this.bjyyxesilhnpgscnoon.method_23321();
                     this.bbcvyotpzfizofdphdk = !var15
                        && this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK
                        && !this.bsytpoqgufdzgwawadm
                        && !this.bylzgcurhtkolwlldam
                        && var29 * var29 + var18 * var18 > 36.0
                        && var28 * var28 + var11 * var11 > 0.64;
                     if (this.bbcvyotpzfizofdphdk) {
                        double var20 = this.bqkpswfoxyhhefkglkc.to().x() - this.bqkpswfoxyhhefkglkc.from().x();
                        double var22 = this.bqkpswfoxyhhefkglkc.to().z() - this.bqkpswfoxyhhefkglkc.from().z();
                        this.bacukbsnymsilraeofl.bowcxqfcmiqxuqqpbbc((float)Math.toDegrees(Math.atan2(-var20, var22)), this.bjyyxesilhnpgscnoon.method_36455());
                     }

                     return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Walking to the next action");
                  }
               } else {
                  this.bhuxhnxxrbwerwqeisb();
                  return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, "Replanning after movement stopped making progress");
               }
            }
         }
      } else {
         return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED, "World changed");
      }
   }

   private boolean bdakcdhjudotxrnrirj() {
      class_2338 var1 = this.bjyyxesilhnpgscnoon.method_24515();
      int var2 = Math.min(this.bqkpswfoxyhhefkglkc.from().y(), this.bqkpswfoxyhhefkglkc.to().y());
      int var3 = Math.max(this.bqkpswfoxyhhefkglkc.from().y(), this.bqkpswfoxyhhefkglkc.to().y());
      if (var1.method_10264() >= var2 - 1 && var1.method_10264() <= var3 + 2) {
         double var4 = this.bjyyxesilhnpgscnoon.method_23317() - this.bqkpswfoxyhhefkglkc.to().x() - 0.5;
         double var6 = this.bjyyxesilhnpgscnoon.method_23321() - this.bqkpswfoxyhhefkglkc.to().z() - 0.5;
         if (var4 * var4 + var6 * var6 > 9.0) {
            return true;
         } else if (this.bqkpswfoxyhhefkglkc.kind() != bogltrkimytylbnqqve.benumylyzzmtucdkghr.BRIDGE
            && this.bqkpswfoxyhhefkglkc.kind() != bogltrkimytylbnqqve.benumylyzzmtucdkghr.PILLAR) {
            if (this.bqkpswfoxyhhefkglkc.kind() == bogltrkimytylbnqqve.benumylyzzmtucdkghr.WALK
               && Math.abs(this.bqkpswfoxyhhefkglkc.to().x() - this.bqkpswfoxyhhefkglkc.from().x())
                     + Math.abs(this.bqkpswfoxyhhefkglkc.to().z() - this.bqkpswfoxyhhefkglkc.from().z())
                  == 2) {
               bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var9 = new bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw(
                  (this.bqkpswfoxyhhefkglkc.from().x() + this.bqkpswfoxyhhefkglkc.to().x()) / 2,
                  this.bqkpswfoxyhhefkglkc.from().y(),
                  (this.bqkpswfoxyhhefkglkc.from().z() + this.bqkpswfoxyhhefkglkc.to().z()) / 2
               );
               if (!this.bobkvzzyhqobtygjdzm().benumylyzzmtucdkghr(var9) || !this.bobkvzzyhqobtygjdzm().bfxqezogxjgsojjjzvw(var9)) {
                  return true;
               }
            }

            return !this.bobkvzzyhqobtygjdzm().benumylyzzmtucdkghr(this.bqkpswfoxyhhefkglkc.to())
               || !this.bobkvzzyhqobtygjdzm().bfxqezogxjgsojjjzvw(this.bqkpswfoxyhhefkglkc.to());
         } else {
            bogltrkimytylbnqqve.bgwhwihbukxgcmfkmlw var8 = this.bobkvzzyhqobtygjdzm();
            if (!var8.bkctflqpmnptkckehdv(this.bqkpswfoxyhhefkglkc.to()) || !var8.benumylyzzmtucdkghr(this.bqkpswfoxyhhefkglkc.to())) {
               return true;
            } else {
               return this.bsnsgoscledcgljnroo(bsxubcxqdnuuobulofm(this.bqkpswfoxyhhefkglkc.support()))
                  ? !var8.bfxqezogxjgsojjjzvw(this.bqkpswfoxyhhefkglkc.to())
                  : !this.bacukbsnymsilraeofl.bdweqfedteebsuatzjt(bsxubcxqdnuuobulofm(this.bqkpswfoxyhhefkglkc.support()))
                     || !var8.bfxqezogxjgsojjjzvw(this.bqkpswfoxyhhefkglkc.from())
                     || !var8.benumylyzzmtucdkghr(this.bqkpswfoxyhhefkglkc.support(), this.bqkpswfoxyhhefkglkc.from().offset(0, -1, 0));
            }
         }
      } else {
         return true;
      }
   }

   private boolean bdweqfedteebsuatzjt(class_243 var1) {
      double var2 = var1.field_1352 - this.bjyyxesilhnpgscnoon.method_23317();
      double var4 = var1.field_1350 - this.bjyyxesilhnpgscnoon.method_23321();
      int var6 = Math.max(1, Math.min(20, (int)Math.ceil(Math.hypot(var2, var4) / 0.15)));

      for (int var7 = 1; var7 <= var6; var7++) {
         double var8 = (double)var7 / var6;
         if (!this.byyywmoryfuvvbjhkzn.method_8587(this.bjyyxesilhnpgscnoon, this.bjyyxesilhnpgscnoon.method_5829().method_989(var2 * var8, 0.0, var4 * var8))) {
            return false;
         }
      }

      return true;
   }

   private class_243 bkctflqpmnptkckehdv(class_2338 var1, class_2338 var2, Predicate<class_243> var3) {
      class_243 var4 = new class_243(var1.method_10263() + 0.5, var1.method_10264(), var1.method_10260() + 0.5);
      if (!var3.test(new class_243(var4.field_1352, var4.field_1351 + this.bjyyxesilhnpgscnoon.method_5751(), var4.field_1350))) {
         return var4;
      } else {
         class_243 var5 = var4;
         double var6 = (var4.field_1352 - var2.method_10263() - 0.5) * (var4.field_1352 - var2.method_10263() - 0.5)
            + (var4.field_1350 - var2.method_10260() - 0.5) * (var4.field_1350 - var2.method_10260() - 0.5);

         for (double var11 : new double[]{-0.16, 0.0, 0.16}) {
            for (double var16 : new double[]{-0.16, 0.0, 0.16}) {
               class_243 var18 = new class_243(var4.field_1352 + var11, var4.field_1351, var4.field_1350 + var16);
               double var19 = (var18.field_1352 - var2.method_10263() - 0.5) * (var18.field_1352 - var2.method_10263() - 0.5)
                  + (var18.field_1350 - var2.method_10260() - 0.5) * (var18.field_1350 - var2.method_10260() - 0.5);
               if (!(var19 >= var6)
                  && this.byyywmoryfuvvbjhkzn
                     .method_8587(
                        this.bjyyxesilhnpgscnoon,
                        this.bjyyxesilhnpgscnoon
                           .method_5829()
                           .method_989(
                              var18.field_1352 - this.bjyyxesilhnpgscnoon.method_23317(),
                              var18.field_1351 - this.bjyyxesilhnpgscnoon.method_23318(),
                              var18.field_1350 - this.bjyyxesilhnpgscnoon.method_23321()
                           )
                     )
                  && var3.test(new class_243(var18.field_1352, var18.field_1351 + this.bjyyxesilhnpgscnoon.method_5751(), var18.field_1350))) {
                  var5 = var18;
                  var6 = var19;
               }
            }
         }

         return var5;
      }
   }

   private bogltrkimytylbnqqve.bgwhwihbukxgcmfkmlw bobkvzzyhqobtygjdzm() {
      return new bogltrkimytylbnqqve.bgwhwihbukxgcmfkmlw() {
         @Override
         public boolean bkctflqpmnptkckehdv(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
            return bsmeqzoihnuefmyjogr.this.bacukbsnymsilraeofl.bucoluonrhhcgfjnzzy(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var1))
               && bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(bsmeqzoihnuefmyjogr.this.byyywmoryfuvvbjhkzn, bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var1));
         }

         @Override
         public boolean benumylyzzmtucdkghr(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
            class_2338 var2 = bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var1);
            return this.bkctflqpmnptkckehdv(var1)
               && bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(bsmeqzoihnuefmyjogr.this.byyywmoryfuvvbjhkzn, var2.method_10084())
               && bsmeqzoihnuefmyjogr.this.byyywmoryfuvvbjhkzn.method_8316(var2).method_15769()
               && bsmeqzoihnuefmyjogr.this.byyywmoryfuvvbjhkzn.method_8316(var2.method_10084()).method_15769()
               && bsmeqzoihnuefmyjogr.this.byyywmoryfuvvbjhkzn
                  .method_8587(bsmeqzoihnuefmyjogr.this.bjyyxesilhnpgscnoon, bmsiagvvqmtpsklemjm.bowcxqfcmiqxuqqpbbc(var1.x() + 0.5, var1.y(), var1.z() + 0.5));
         }

         @Override
         public boolean bfxqezogxjgsojjjzvw(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
            return bsmeqzoihnuefmyjogr.this.bsnsgoscledcgljnroo(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var1).method_10074());
         }

         @Override
         public boolean bvvjsfohvxmiundfxqx(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
            return bsmeqzoihnuefmyjogr.this.bacukbsnymsilraeofl.bdweqfedteebsuatzjt(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var1));
         }

         @Override
         public boolean benumylyzzmtucdkghr(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1, bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var2) {
            class_2338 var3 = bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var1);

            for (class_2350 var7 : class_2350.values()) {
               if (bsmeqzoihnuefmyjogr.this.bsnsgoscledcgljnroo(var3.method_10093(var7))) {
                  return true;
               }
            }

            return var2 != null && var3.method_19455(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm(var2)) == 1;
         }
      };
   }

   private boolean bsnsgoscledcgljnroo(class_2338 var1) {
      if (!bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.byyywmoryfuvvbjhkzn, var1)) {
         return false;
      } else {
         class_2680 var2 = this.byyywmoryfuvvbjhkzn.method_8320(var1);
         String var3 = var2.method_26204().toString();
         return !var3.contains("cactus")
            && !var3.contains("magma")
            && !var3.contains("campfire")
            && var2.method_26206(this.byyywmoryfuvvbjhkzn, var1, class_2350.field_11036)
            && this.byyywmoryfuvvbjhkzn.method_8316(var1.method_10084()).method_15769();
      }
   }

   private bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm var1, String var2) {
      if (var1 != bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING && var1 != bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.NEED_ITEM) {
         this.blpprzzmbdgllupqrva = null;
      }

      return new bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw(var1, var2, "");
   }

   private bsmeqzoihnuefmyjogr.bfxqezogxjgsojjjzvw bdgdfcevnutbjmrbxdt() {
      if (this.bjyyxesilhnpgscnoon != null && this.byyywmoryfuvvbjhkzn != null && this.bacukbsnymsilraeofl.bicmvmimifigihhqnyk().bnyczljgrgrtfjswnvo()) {
         class_2338 var1 = this.bjyyxesilhnpgscnoon.method_24515();
         String var2 = var1.method_10263() + " " + var1.method_10264() + " " + var1.method_10260();
         if (!bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.byyywmoryfuvvbjhkzn, var1)) {
            return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.MOVING, "Waiting for the current chunk at " + var2);
         } else {
            return !this.bacukbsnymsilraeofl.bucoluonrhhcgfjnzzy(var1)
               ? this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.BLOCKED, "Outside the build work area at " + var2 + "; press Start to replan")
               : null;
         }
      } else {
         return this.bkctflqpmnptkckehdv(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm.FAILED, "World changed");
      }
   }

   private static bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw bpzotoruksazpirqayu(class_2338 var0) {
      return new bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   private static class_2338 bsxubcxqdnuuobulofm(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var0) {
      return new class_2338(var0.x(), var0.y(), var0.z());
   }

   private class_243 bgwhwihbukxgcmfkmlw(bogltrkimytylbnqqve.bfxqezogxjgsojjjzvw var1) {
      return new class_243(var1.x() + 0.5, var1.y() + this.bjyyxesilhnpgscnoon.method_5751(), var1.z() + 0.5);
   }

   public interface benumylyzzmtucdkghr {
      bmsiagvvqmtpsklemjm bicmvmimifigihhqnyk();

      void bowcxqfcmiqxuqqpbbc(float var1, float var2);

      void bxanmmhnpahbrczmxmt(boolean var1);

      boolean bucoluonrhhcgfjnzzy(class_2338 var1);

      boolean bdweqfedteebsuatzjt(class_2338 var1);

      class_2680 bhmnywfvieyhrsboasr();
   }

   public record bfxqezogxjgsojjjzvw(bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm state, String message, String item) {
   }

   private record bkctflqpmnptkckehdv(String key, class_2338 goal, Predicate<class_243> reachable, boolean supports) {
   }

   public static enum bsxubcxqdnuuobulofm {
      MOVING,
      ARRIVED,
      NEED_ITEM,
      BLOCKED,
      FAILED;
   }

   public record bvvjsfohvxmiundfxqx(boolean found, Set<class_2338> ground, bsmeqzoihnuefmyjogr.bsxubcxqdnuuobulofm unavailable, String message) {
   }
}
