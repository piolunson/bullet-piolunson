package com.bulletclient.client.compat.anubis.module;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class bvvjsfohvxmiundfxqx {
   private static final CopyOnWriteArrayList<bkctflqpmnptkckehdv> baoaaiqfpbwpslyxaui = new CopyOnWriteArrayList();

   private bvvjsfohvxmiundfxqx() {
   }

   public static List<bkctflqpmnptkckehdv> bvnzeoacxveukyzsydh() {
      return List.copyOf(baoaaiqfpbwpslyxaui);
   }

   public static List<bkctflqpmnptkckehdv> buuuwxrkhcvqfgqfdsm() {
      return baoaaiqfpbwpslyxaui.stream().filter(com.bulletclient.client.module.bvvjsfohvxmiundfxqx::blnkycjhotsdbmeggss).toList();
   }

   public static List<bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(bfxqezogxjgsojjjzvw var0) {
      return baoaaiqfpbwpslyxaui.stream().filter(var1 -> var1.bztadlqujknlfqntywz() == var0).toList();
   }

   public static bkctflqpmnptkckehdv bgqurtxjxahwllrsdlj(String var0) {
      return bobwzwehhhdsnmvhjhg(var0);
   }

   public static bkctflqpmnptkckehdv bobwzwehhhdsnmvhjhg(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for (bkctflqpmnptkckehdv var2 : baoaaiqfpbwpslyxaui) {
            if (var2.bpoprtrqzpqessmnhjs().equalsIgnoreCase(var0) || var2.beheuaxlkpyhciqcmqx().equalsIgnoreCase(var0)) {
               return var2;
            }
         }

         return null;
      }
   }

   public static <T extends bkctflqpmnptkckehdv> T bsxubcxqdnuuobulofm(Class<T> var0) {
      for (bkctflqpmnptkckehdv var2 : baoaaiqfpbwpslyxaui) {
         if (var0.isInstance(var2)) {
            return (T)var0.cast(var2);
         }
      }

      return null;
   }

   public static <T> List<T> bgwhwihbukxgcmfkmlw(Class<T> var0) {
      ArrayList var1 = new ArrayList();

      for (bkctflqpmnptkckehdv var3 : baoaaiqfpbwpslyxaui) {
         if (var0.isInstance(var3)) {
            var1.add(var0.cast(var3));
         }
      }

      return List.copyOf(var1);
   }

   public static int bogltrkimytylbnqqve() {
      return (int)bsxubcxqdnuuobulofm.bmltgtyahuzmwdhcvsh();
   }

   public static synchronized boolean benumylyzzmtucdkghr(bkctflqpmnptkckehdv var0) {
      if (baoaaiqfpbwpslyxaui.contains(var0)) {
         return false;
      } else if (bobwzwehhhdsnmvhjhg(var0.bpoprtrqzpqessmnhjs()) != null) {
         throw new IllegalArgumentException("Duplicate Donut module: " + var0.bpoprtrqzpqessmnhjs());
      } else {
         var0.balpwbirdtcjsyomfzp();
         var0.bwhuwxwhsasuqeukpdj = true;
         baoaaiqfpbwpslyxaui.add(var0);
         com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkctflqpmnptkckehdv(var0);
         bsxubcxqdnuuobulofm.bucoluonrhhcgfjnzzy();
         return true;
      }
   }

   public static synchronized void bfxqezogxjgsojjjzvw(bkctflqpmnptkckehdv var0) {
      if (baoaaiqfpbwpslyxaui.remove(var0)) {
         var0.setEnabled(false);
         var0.bgfnbmapexybopiwsny();
         var0.bwhuwxwhsasuqeukpdj = false;
         bsxubcxqdnuuobulofm.bucoluonrhhcgfjnzzy();
      }
   }

   public static synchronized void bwtmjyoodldjlwlvais() {
      com.bulletclient.client.compat.anubis.bridge.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(false);

      for (bkctflqpmnptkckehdv var1 : baoaaiqfpbwpslyxaui) {
         var1.bgfnbmapexybopiwsny();
         var1.bwhuwxwhsasuqeukpdj = false;
      }

      baoaaiqfpbwpslyxaui.clear();
      bsxubcxqdnuuobulofm.bucoluonrhhcgfjnzzy();
   }
}
