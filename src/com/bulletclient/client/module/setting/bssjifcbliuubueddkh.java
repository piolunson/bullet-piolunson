package com.bulletclient.client.module.setting;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public abstract class bssjifcbliuubueddkh {
   private final String bxbjkxiymcgwrwdaqqc;
   private final String bignnwyqpeiapnzdack;
   private BooleanSupplier btilersrjhggnquaxhq;
   private boolean bobiqjdjuqycwdptzly;
   private boolean boagkhfpiylddyfzqkm;
   private boolean blvwnbihkekryhylnnj;

   protected bssjifcbliuubueddkh(String var1) {
      this(var1, var1.toLowerCase().replace(' ', '_'));
   }

   protected bssjifcbliuubueddkh(String var1, String var2) {
      this.bxbjkxiymcgwrwdaqqc = var1;
      this.bignnwyqpeiapnzdack = var2;
   }

   public String bbmhjtpwzmcvrguvfwy() {
      return this.bxbjkxiymcgwrwdaqqc;
   }

   public String id() {
      return this.bignnwyqpeiapnzdack;
   }

   public boolean bhnyobjszccctklbxfm() {
      return this.bobiqjdjuqycwdptzly;
   }

   public void bxqaqxbggecehklvviz(boolean var1) {
      this.bobiqjdjuqycwdptzly = var1;
   }

   public boolean balwrixlgbbrjfkglna() {
      return this.boagkhfpiylddyfzqkm;
   }

   public void bzymntlblsnqldtneim(boolean var1) {
      this.boagkhfpiylddyfzqkm = var1;
   }

   public boolean brgjcundbzchlqrmhhd() {
      return this.blvwnbihkekryhylnnj;
   }

   public void bsyfbbcmziiejvzepzp(boolean var1) {
      this.blvwnbihkekryhylnnj = var1;
   }

   public void benumylyzzmtucdkghr(BooleanSupplier var1) {
      this.btilersrjhggnquaxhq = var1;
   }

   public void bfxqezogxjgsojjjzvw(BooleanSupplier var1) {
      BooleanSupplier var2 = this.btilersrjhggnquaxhq;
      this.btilersrjhggnquaxhq = var2 == null ? var1 : () -> var2.getAsBoolean() && var1.getAsBoolean();
   }

   public boolean byujcccqxqocacdifvs() {
      return this.btilersrjhggnquaxhq == null || this.btilersrjhggnquaxhq.getAsBoolean();
   }

   public abstract void bobwzwehhhdsnmvhjhg();

   public abstract JsonElement brlqdiqbzxptcpxnwgb();

   public abstract void benumylyzzmtucdkghr(JsonElement var1);
}
