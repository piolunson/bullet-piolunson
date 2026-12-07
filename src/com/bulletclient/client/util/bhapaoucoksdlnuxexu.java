package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public final class bhapaoucoksdlnuxexu implements AutoCloseable {
   private static final ThreadLocal<bhapaoucoksdlnuxexu> basznkbdavxyevhuziy = new ThreadLocal();
   private static final ThreadLocal<WeakReference<Object>> bcndldbylxwqhbteztg = new ThreadLocal();
   private final bhapaoucoksdlnuxexu bvvmlykwlduoocgwzhz;
   private final Thread bropkhattmrarhjnzqb = Thread.currentThread();
   private final Set<Object> bknsyfkcvlxwnwhcjlx = Collections.newSetFromMap(new IdentityHashMap());
   private final boolean bblxtcutcqcgkbzyrhz;
   private boolean bcfrhaceimsewmwuilb;

   private bhapaoucoksdlnuxexu(boolean var1) {
      this.bvvmlykwlduoocgwzhz = (bhapaoucoksdlnuxexu)basznkbdavxyevhuziy.get();
      this.bblxtcutcqcgkbzyrhz = !var1 && (this.bvvmlykwlduoocgwzhz == null || this.bvvmlykwlduoocgwzhz.bblxtcutcqcgkbzyrhz);
      basznkbdavxyevhuziy.set(this);
   }

   public static bhapaoucoksdlnuxexu bgrqgbkhmrpwblhebmo() {
      return new bhapaoucoksdlnuxexu(false);
   }

   public static bhapaoucoksdlnuxexu bqzfakbbmxmobqdhbtk() {
      return new bhapaoucoksdlnuxexu(true);
   }

   public static boolean bzczwtgioeqvyxrgpkr() {
      bhapaoucoksdlnuxexu var0 = (bhapaoucoksdlnuxexu)basznkbdavxyevhuziy.get();
      return var0 != null && var0.bblxtcutcqcgkbzyrhz;
   }

   public static void bcbqlqxprgilaoyqcgq(Object var0) {
      if (var0 != null && bzczwtgioeqvyxrgpkr()) {
         for (bhapaoucoksdlnuxexu var1 = (bhapaoucoksdlnuxexu)basznkbdavxyevhuziy.get();
            var1 != null && var1.bblxtcutcqcgkbzyrhz;
            var1 = var1.bvvmlykwlduoocgwzhz
         ) {
            var1.bknsyfkcvlxwnwhcjlx.add(var0);
         }
      }
   }

   public boolean bwhkeubfxxvlrrnioru(Object var1) {
      return this.bknsyfkcvlxwnwhcjlx.contains(var1);
   }

   public static void bfmsfqjaabqndfovgzl() {
      for (bhapaoucoksdlnuxexu var0 = (bhapaoucoksdlnuxexu)basznkbdavxyevhuziy.get(); var0 != null && var0.bblxtcutcqcgkbzyrhz; var0 = var0.bvvmlykwlduoocgwzhz) {
         var0.bknsyfkcvlxwnwhcjlx.clear();
      }
   }

   public static void bmbuiwatpyugcusuodv() {
      bcndldbylxwqhbteztg.remove();
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, Object var3, boolean var4) {
      if (var4 && var0 != null && var1 != null && var2 != null && var3 != null) {
         bcndldbylxwqhbteztg.set(new WeakReference(var3));
      } else {
         bmbuiwatpyugcusuodv();
      }
   }

   public static boolean benumylyzzmtucdkghr(Object var0, Object var1, Object var2, Object var3) {
      WeakReference var4 = (WeakReference)bcndldbylxwqhbteztg.get();
      Object var5 = var4 == null ? null : var4.get();
      if (var5 == null) {
         bmbuiwatpyugcusuodv();
         return false;
      } else {
         return var5 == var3;
      }
   }

   public void close() {
      if (!this.bcfrhaceimsewmwuilb) {
         if (this.bropkhattmrarhjnzqb == Thread.currentThread() && basznkbdavxyevhuziy.get() == this) {
            this.bcfrhaceimsewmwuilb = true;
            if (this.bvvmlykwlduoocgwzhz == null) {
               basznkbdavxyevhuziy.remove();
            } else {
               basznkbdavxyevhuziy.set(this.bvvmlykwlduoocgwzhz);
            }
         } else {
            throw new IllegalStateException("Selection scopes must close on their owner thread in reverse order");
         }
      }
   }
}
