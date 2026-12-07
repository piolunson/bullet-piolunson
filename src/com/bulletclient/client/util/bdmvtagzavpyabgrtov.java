package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class bdmvtagzavpyabgrtov<S> {
   public static final int bonnkvhaygzzyvxdddd = 128;
   public static final long bnwizlqvqhgwodxhojs = 50000000L;
   private final Map<Long, bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<S>> bosmctovdshaentesdz = new LinkedHashMap();
   private final ArrayList<bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<S>> bxqsqznkppfimsazjlz = new ArrayList();
   private final Map<Long, bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<S>> bppvvrmwjenznhegtch = new LinkedHashMap();
   private bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx bdqbzvrigtcmwcqhaev;
   private int bplekydojudbuzbchtd = -1;
   private boolean bubgqnnqeytuyiwjtob;

   public void bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var2) {
      if (this.bdqbzvrigtcmwcqhaev == null || !this.bdqbzvrigtcmwcqhaev.same(var1)) {
         boolean var3 = this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.sameWorldAndConnection(var1);
         ArrayList var4 = new ArrayList(this.bosmctovdshaentesdz.values());
         this.bosmctovdshaentesdz.clear();
         this.bppvvrmwjenznhegtch.clear();
         this.bplekydojudbuzbchtd = -1;
         this.bdqbzvrigtcmwcqhaev = var1;
         if (var3) {
            for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var6 : var4) {
               if (!this.bxqsqznkppfimsazjlz.contains(var6)) {
                  this.bxqsqznkppfimsazjlz.add(var6);
               }
            }
         }
      }

      for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var8 : new ArrayList(this.bxqsqznkppfimsazjlz)) {
         if (this.bxqsqznkppfimsazjlz.contains(var8) && (!var8.baphemsavquqrcgyzmg.sameWorldAndConnection(var1) || this.bkctflqpmnptkckehdv(var8, var2))) {
            this.bxqsqznkppfimsazjlz.remove(var8);
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(
      bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1,
      long var2,
      S var4,
      int var5,
      long var6,
      int var8,
      int var9,
      bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var10
   ) {
      if (this.bubgqnnqeytuyiwjtob) {
         return false;
      } else {
         this.bkctflqpmnptkckehdv(var1, var10);
         if (!this.bubgqnnqeytuyiwjtob
            && var1 != null
            && var1.active()
            && this.bdqbzvrigtcmwcqhaev != null
            && this.bdqbzvrigtcmwcqhaev.same(var1)
            && var4 != null
            && var5 > 0
            && var5 > this.bplekydojudbuzbchtd
            && !this.bosmctovdshaentesdz.containsKey(var2)
            && this.bosmctovdshaentesdz.size() + this.bxqsqznkppfimsazjlz.size() + this.bppvvrmwjenznhegtch.size() < 128) {
            long var11 = Math.max(5, Math.min(60, var8)) * 50000000L;
            long var13 = Math.max(0L, Math.min(10000L, var9)) * 3000000L + 100000000L;
            long var15 = Math.min(3000000000L, Math.max(var11, var13));
            bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var17 = new bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<>(var1, var2, var4, var5, var6 + var15);
            this.bppvvrmwjenznhegtch.remove(var2);
            this.bosmctovdshaentesdz.put(var2, var17);
            boolean var18 = false;
            var17.binxdmpcwksklhanliq = true;

            try {
               var18 = var10.bkctflqpmnptkckehdv(var1, var2, var4);
            } catch (RuntimeException var23) {
            } finally {
               var17.binxdmpcwksklhanliq = false;
            }

            boolean var19 = this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.same(var1) && this.bosmctovdshaentesdz.get(var2) == var17;
            if (!var18 || !var19 || var17.bwezqofijwgyywqcdxu || var17.bjxcukhcolkfzhtocce && this.bplekydojudbuzbchtd >= var17.brfjfbekioqsktmynuw) {
               if (this.bkctflqpmnptkckehdv(var17, var10)) {
                  this.bosmctovdshaentesdz.remove(var2, var17);
                  this.bxqsqznkppfimsazjlz.remove(var17);
                  if (var18) {
                     this.bkctflqpmnptkckehdv(var17);
                  }
               } else if (var17.baphemsavquqrcgyzmg.sameWorldAndConnection(this.bdqbzvrigtcmwcqhaev)
                  && this.bosmctovdshaentesdz.get(var2) != var17
                  && !this.bxqsqznkppfimsazjlz.contains(var17)) {
                  this.bxqsqznkppfimsazjlz.add(var17);
               }

               return false;
            } else {
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public void bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2, int var4) {
      if (this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.same(var1)) {
         bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var5 = (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)this.bosmctovdshaentesdz.get(var2);
         if (var5 == null) {
            var5 = (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)this.bppvvrmwjenznhegtch.get(var2);
         }

         if (var5 != null && var4 > var5.brfjfbekioqsktmynuw) {
            var5.baorjytbfqkopbygdoa = true;
         }
      }
   }

   public void bkctflqpmnptkckehdv(
      bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, Object var2, Object var3, long var4, S var6, boolean var7, bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var8
   ) {
      if (bkctflqpmnptkckehdv(var1, var2, var3) && var6 != null) {
         this.bkctflqpmnptkckehdv(var1, var2, var3, Map.of(var4, new bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw<>(var6, var7)), var8);
      }
   }

   public void bkctflqpmnptkckehdv(
      bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1,
      Object var2,
      Object var3,
      Map<Long, bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw<S>> var4,
      bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var5
   ) {
      if (bkctflqpmnptkckehdv(var1, var2, var3) && var4 != null) {
         LinkedHashMap var6 = new LinkedHashMap();

         for (Entry var8 : var4.entrySet()) {
            long var9 = (Long)var8.getKey();
            bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw var11 = (bdmvtagzavpyabgrtov.bfxqezogxjgsojjjzvw)var8.getValue();
            if (var11 != null && var11.state != null) {
               bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var12 = (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)this.bosmctovdshaentesdz.get(var9);
               if (var12 != null && var12.baphemsavquqrcgyzmg.sameWorldAndConnection(var1)) {
                  bkctflqpmnptkckehdv(var12, var11.state, var11.anchorAbsent);
                  var6.put(var9, var12);
               }

               for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var14 : new ArrayList(this.bxqsqznkppfimsazjlz)) {
                  if (var14.bsdhxsocsagfkmbjclq == var9 && var14.baphemsavquqrcgyzmg.sameWorldAndConnection(var1)) {
                     bkctflqpmnptkckehdv(var14, var11.state, var11.anchorAbsent);
                  }
               }

               bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var17 = (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)this.bppvvrmwjenznhegtch.get(var9);
               if (var17 != null && var17.baphemsavquqrcgyzmg.sameWorldAndConnection(var1)) {
                  bkctflqpmnptkckehdv(var17, var11.state, var11.anchorAbsent);
               }
            }
         }

         this.bkctflqpmnptkckehdv(var1, var5);

         for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var16 : var6.values()) {
            if (this.bosmctovdshaentesdz.get(var16.bsdhxsocsagfkmbjclq) == var16
               && this.bplekydojudbuzbchtd >= var16.brfjfbekioqsktmynuw
               && this.bkctflqpmnptkckehdv(var16, var5)) {
               this.bkctflqpmnptkckehdv(var16);
               this.bosmctovdshaentesdz.remove(var16.bsdhxsocsagfkmbjclq, var16);
            }
         }

         this.bshfdddpqccwaompqdp();
      }
   }

   public void bkctflqpmnptkckehdv(
      bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, Object var2, Object var3, int var4, bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var5
   ) {
      if (bkctflqpmnptkckehdv(var1, var2, var3) && var4 >= 0) {
         this.bkctflqpmnptkckehdv(var1, var5);
         if (bkctflqpmnptkckehdv(this.bdqbzvrigtcmwcqhaev, var2, var3)) {
            this.bplekydojudbuzbchtd = Math.max(this.bplekydojudbuzbchtd, var4);

            for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var7 : new ArrayList(this.bosmctovdshaentesdz.values())) {
               if (this.bosmctovdshaentesdz.get(var7.bsdhxsocsagfkmbjclq) == var7
                  && var7.bjxcukhcolkfzhtocce
                  && this.bplekydojudbuzbchtd >= var7.brfjfbekioqsktmynuw
                  && this.bkctflqpmnptkckehdv(var7, var5)) {
                  this.bkctflqpmnptkckehdv(var7);
                  this.bosmctovdshaentesdz.remove(var7.bsdhxsocsagfkmbjclq, var7);
               }
            }

            this.bshfdddpqccwaompqdp();
         }
      }
   }

   public void bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2, bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var4) {
      this.bkctflqpmnptkckehdv(var1, var4);

      for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var6 : new ArrayList(this.bosmctovdshaentesdz.values())) {
         if (this.bosmctovdshaentesdz.get(var6.bsdhxsocsagfkmbjclq) == var6
            && (
               var2 - var6.bypvsrdmehfsztjewzt >= 0L
                  || var6.bwezqofijwgyywqcdxu
                  || var6.bjxcukhcolkfzhtocce && this.bplekydojudbuzbchtd >= var6.brfjfbekioqsktmynuw
            )
            && this.bkctflqpmnptkckehdv(var6, var4)) {
            this.bkctflqpmnptkckehdv(var6);
            this.bosmctovdshaentesdz.remove(var6.bsdhxsocsagfkmbjclq, var6);
         }
      }
   }

   public void benumylyzzmtucdkghr(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var2) {
      if (!this.bubgqnnqeytuyiwjtob) {
         this.bubgqnnqeytuyiwjtob = true;

         try {
            this.bkctflqpmnptkckehdv(var1, var2);

            for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var4 : new ArrayList(this.bosmctovdshaentesdz.values())) {
               if (this.bosmctovdshaentesdz.get(var4.bsdhxsocsagfkmbjclq) == var4) {
                  var4.bwezqofijwgyywqcdxu = true;
                  if (this.bkctflqpmnptkckehdv(var4, var2)) {
                     this.bkctflqpmnptkckehdv(var4);
                     this.bosmctovdshaentesdz.remove(var4.bsdhxsocsagfkmbjclq, var4);
                  }
               }
            }
         } finally {
            this.bubgqnnqeytuyiwjtob = false;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<S> var1, bdmvtagzavpyabgrtov.bkctflqpmnptkckehdv<S> var2) {
      if (var1.binxdmpcwksklhanliq || var1.brafxlexzyqzebevkey) {
         return false;
      } else if (var1.baorjytbfqkopbygdoa) {
         return true;
      } else {
         var1.brafxlexzyqzebevkey = true;

         boolean var4;
         try {
            return var2.bkctflqpmnptkckehdv(var1.baphemsavquqrcgyzmg, var1.bsdhxsocsagfkmbjclq, var1.buzsfvpimeywqjarmiw, var1.bfucvxewfojmzqhfybj());
         } catch (RuntimeException var8) {
            var4 = false;
         } finally {
            var1.brafxlexzyqzebevkey = false;
         }

         return var4;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var0, Object var1, Object var2) {
      return var0 != null && var0.world != null && var0.connection != null && var0.world == var1 && var0.connection == var2;
   }

   private static <S> void bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<S> var0, S var1, boolean var2) {
      var0.bjxcukhcolkfzhtocce = true;
      var0.bblkaykuzmwsbotdmog = (S)var1;
      var0.btsoxbabmwsqinvzzdu = var2;
   }

   private void bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.benumylyzzmtucdkghr<S> var1) {
      if (this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.same(var1.baphemsavquqrcgyzmg)) {
         bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var2 = (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)this.bosmctovdshaentesdz.get(var1.bsdhxsocsagfkmbjclq);
         if (var2 == null || var2 == var1) {
            bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var3 = (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr)this.bppvvrmwjenznhegtch.get(var1.bsdhxsocsagfkmbjclq);
            if (var3 == null || var3.brfjfbekioqsktmynuw <= var1.brfjfbekioqsktmynuw) {
               if (!var1.bjxcukhcolkfzhtocce || var1.baorjytbfqkopbygdoa && !var1.btsoxbabmwsqinvzzdu) {
                  this.bppvvrmwjenznhegtch.put(var1.bsdhxsocsagfkmbjclq, var1);
               }
            }
         }
      }
   }

   private void bshfdddpqccwaompqdp() {
      this.bppvvrmwjenznhegtch
         .values()
         .removeIf(var1 -> var1.bjxcukhcolkfzhtocce && var1.btsoxbabmwsqinvzzdu && this.bplekydojudbuzbchtd >= var1.brfjfbekioqsktmynuw);
   }

   public boolean bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2) {
      if (this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.same(var1)) {
         if (this.bosmctovdshaentesdz.containsKey(var2)) {
            return true;
         } else if (this.bppvvrmwjenznhegtch.containsKey(var2)) {
            return true;
         } else {
            for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var5 : this.bxqsqznkppfimsazjlz) {
               if (var5.bsdhxsocsagfkmbjclq == var2 && var5.baphemsavquqrcgyzmg.sameWorldAndConnection(var1)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public boolean benumylyzzmtucdkghr(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2) {
      return this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.same(var1) && this.bosmctovdshaentesdz.containsKey(var2);
   }

   public int bscjxglzhldnogbwkci() {
      return this.bosmctovdshaentesdz.size() + this.bxqsqznkppfimsazjlz.size() + this.bppvvrmwjenznhegtch.size();
   }

   public Set<Long> bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      if (this.bdqbzvrigtcmwcqhaev != null && this.bdqbzvrigtcmwcqhaev.sameWorldAndConnection(var1)) {
         var2.addAll(this.bosmctovdshaentesdz.keySet());
         var2.addAll(this.bppvvrmwjenznhegtch.keySet());
      }

      for (bdmvtagzavpyabgrtov.benumylyzzmtucdkghr var4 : this.bxqsqznkppfimsazjlz) {
         if (var4.baphemsavquqrcgyzmg.sameWorldAndConnection(var1)) {
            var2.add(var4.bsdhxsocsagfkmbjclq);
         }
      }

      return var2;
   }

   private static final class benumylyzzmtucdkghr<S> {
      final bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx baphemsavquqrcgyzmg;
      final long bsdhxsocsagfkmbjclq;
      final S buzsfvpimeywqjarmiw;
      final int brfjfbekioqsktmynuw;
      final long bypvsrdmehfsztjewzt;
      boolean baorjytbfqkopbygdoa;
      boolean bjxcukhcolkfzhtocce;
      boolean btsoxbabmwsqinvzzdu;
      boolean binxdmpcwksklhanliq;
      boolean brafxlexzyqzebevkey;
      boolean bwezqofijwgyywqcdxu;
      S bblkaykuzmwsbotdmog;

      benumylyzzmtucdkghr(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2, S var4, int var5, long var6) {
         this.baphemsavquqrcgyzmg = var1;
         this.bsdhxsocsagfkmbjclq = var2;
         this.buzsfvpimeywqjarmiw = (S)var4;
         this.brfjfbekioqsktmynuw = var5;
         this.bypvsrdmehfsztjewzt = var6;
      }

      S bfucvxewfojmzqhfybj() {
         return this.bjxcukhcolkfzhtocce ? this.bblkaykuzmwsbotdmog : this.buzsfvpimeywqjarmiw;
      }
   }

   public record bfxqezogxjgsojjjzvw<S>(S state, boolean anchorAbsent) {
   }

   public interface bkctflqpmnptkckehdv<S> {
      boolean bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2, S var4);

      boolean bkctflqpmnptkckehdv(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1, long var2, S var4, S var5);
   }

   public record bvvjsfohvxmiundfxqx(Object world, Object actor, Object connection) {
      public boolean active() {
         return this.world != null && this.actor != null && this.connection != null;
      }

      public boolean same(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1) {
         return this.active() && var1 != null && var1.active() && this.world == var1.world && this.actor == var1.actor && this.connection == var1.connection;
      }

      public boolean sameWorldAndConnection(bdmvtagzavpyabgrtov.bvvjsfohvxmiundfxqx var1) {
         return var1 != null && this.world != null && this.connection != null && this.world == var1.world && this.connection == var1.connection;
      }
   }
}
