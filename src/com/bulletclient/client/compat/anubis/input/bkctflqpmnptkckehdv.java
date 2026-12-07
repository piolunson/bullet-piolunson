package com.bulletclient.client.compat.anubis.input;

import com.bulletclient.client.compat.anubis.module.bsxubcxqdnuuobulofm;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.IntPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bkctflqpmnptkckehdv {
   public static final int bemadpbezbjpanvlflj = 1000;
   private static final int bjofgnzdvnlhkoztyzp = 1008;
   private final boolean[] bckipyeezrozxhdqzvm = new boolean[1008];
   private final boolean[] bxomnupkwzkrcmkfbih = new boolean[1008];
   private final boolean[] bnngitpsxpsnrdtodub = new boolean[1008];
   private int[] bnlmrbddosacjjzttoh = new int[1008];
   private int[] brldcjxawxwtrmxcasb = new int[1008];
   private int bhlykzwhukwxffliqda;
   private int bftfkmpvfddwgqekpzz;
   private final Map<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv, Integer> brhuhhrnfmdkbcfahft = new IdentityHashMap();
   private boolean bvwqtmkmqruaandthwk = true;
   private final List<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv> bsyjzzrshnzueruampu = new ArrayList();
   private List<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv> bfbenhihafsiwflicnp;
   private long bdaqgxhimwticjgcrii;

   public void bkctflqpmnptkckehdv(List<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv> var1, IntPredicate var2, boolean var3) {
      List var5 = this.bkctflqpmnptkckehdv(var1);

      for (int var6 = 0; var6 < this.bftfkmpvfddwgqekpzz; var6++) {
         int var7 = this.brldcjxawxwtrmxcasb[var6];
         this.bxomnupkwzkrcmkfbih[var7] = false;
         this.bnngitpsxpsnrdtodub[var7] = false;
      }

      this.bhlykzwhukwxffliqda = 0;

      for (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var15 : var5) {
         int var8 = var15.bzabxccfmtvhlygaguo();
         if (!this.bnngitpsxpsnrdtodub[var8]) {
            this.bxomnupkwzkrcmkfbih[var8] = var2.test(var8);
            this.bnngitpsxpsnrdtodub[var8] = true;
            this.bnlmrbddosacjjzttoh[this.bhlykzwhukwxffliqda++] = var8;
         }
      }

      if (!this.brhuhhrnfmdkbcfahft.isEmpty()) {
         Iterator var12 = this.brhuhhrnfmdkbcfahft.entrySet().iterator();

         while (var12.hasNext()) {
            Entry var16 = (Entry)var12.next();
            com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var18 = (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv)var16.getKey();
            int var9 = (Integer)var16.getValue();
            if (!var3 || !var18.bunsbqrjerpffpbsjyq() || var18.bzabxccfmtvhlygaguo() != var9 || !this.bxomnupkwzkrcmkfbih[var9]) {
               var12.remove();
               var18.setEnabled(false);
            }
         }
      }

      if (var3 && this.bvwqtmkmqruaandthwk) {
         for (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var17 : var5) {
            int var19 = var17.bzabxccfmtvhlygaguo();
            if (bssjifcbliuubueddkh(var19) && this.bxomnupkwzkrcmkfbih[var19] && !this.bckipyeezrozxhdqzvm[var19]) {
               if (var17.bqfdzjdbqrgtldncdbv()) {
                  var17.bcowusaehrwlnnsyvyr();
               } else if (var17.bunsbqrjerpffpbsjyq()) {
                  var17.setEnabled(true);
                  if (var17.blnkycjhotsdbmeggss()) {
                     this.brhuhhrnfmdkbcfahft.put(var17, var19);
                  }
               } else {
                  var17.bcrjzecsrhrdfmjliwi();
               }
            }
         }
      }

      for (int var4 = 0; var4 < this.bftfkmpvfddwgqekpzz; var4++) {
         this.bckipyeezrozxhdqzvm[this.brldcjxawxwtrmxcasb[var4]] = false;
      }

      for (int var10 = 0; var10 < this.bhlykzwhukwxffliqda; var10++) {
         this.bckipyeezrozxhdqzvm[this.bnlmrbddosacjjzttoh[var10]] = this.bxomnupkwzkrcmkfbih[this.bnlmrbddosacjjzttoh[var10]];
      }

      int[] var14 = this.brldcjxawxwtrmxcasb;
      this.brldcjxawxwtrmxcasb = this.bnlmrbddosacjjzttoh;
      this.bnlmrbddosacjjzttoh = var14;
      this.bftfkmpvfddwgqekpzz = this.bhlykzwhukwxffliqda;
      this.bvwqtmkmqruaandthwk = var3;
   }

   private List<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(
      List<com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv> var1
   ) {
      long var2 = bsxubcxqdnuuobulofm.bmltgtyahuzmwdhcvsh();
      if (var1 != this.bfbenhihafsiwflicnp || var2 != this.bdaqgxhimwticjgcrii) {
         this.bsyjzzrshnzueruampu.clear();

         for (com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv var5 : var1) {
            if (bssjifcbliuubueddkh(var5.bzabxccfmtvhlygaguo())) {
               this.bsyjzzrshnzueruampu.add(var5);
            }
         }

         this.bfbenhihafsiwflicnp = var1;
         this.bdaqgxhimwticjgcrii = var2;
      }

      return this.bsyjzzrshnzueruampu;
   }

   public static boolean bssjifcbliuubueddkh(int var0) {
      return var0 >= 32 && var0 <= 348 || var0 >= 1000 && var0 < 1008;
   }
}
