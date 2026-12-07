package com.bulletclient.client.util;

public final class bwtxdlnjqpwawhegmmd {
   private bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw session;
   private bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw bgvtztnsclugrjibrlp;
   private Object thread;
   private Object bdsciqtqgzqcygrvnsw;
   private Object packet;
   private Object besmmfaiaskcivocvyh;
   private Object blvwxfmewvhryczjdmv;
   private long activation;
   private long bbhwxqsdrylgwpcvwqw;
   private long bgndkxnclfmhiwlyezl;
   private long origin = -1L;
   private long bmzcultffttgbkrotqt;
   private int byxwbqvrbopjumtbelt;
   private int bhunflwwqbznnadwqav;
   private double btpaoxtlvmampunxhja;
   private double bjvzoozcdjcksrpbmvb;
   private boolean bdswrhqeryoaxretbyy;
   private boolean bqofpuzhdpdntjxjstt;
   private boolean bwnnxuqrajblgcnrbsh;
   private bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv bfecfcofxgwalngoxfk;

   public synchronized boolean bkctflqpmnptkckehdv(
      bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, long var2, Object var4, long var5, long var7, int var9, Object var10
   ) {
      if (!this.busy()
         && var1 != null
         && var1.valid()
         && var2 >= 0L
         && var4 != null
         && var5 >= 0L
         && var7 >= 0L
         && var9 >= 0
         && var10 != null
         && this.benumylyzzmtucdkghr(var1, var9)) {
         this.session = var1;
         this.activation = var2;
         this.bdsciqtqgzqcygrvnsw = var4;
         this.bbhwxqsdrylgwpcvwqw = var5;
         this.bgndkxnclfmhiwlyezl = var7;
         this.byxwbqvrbopjumtbelt = var9;
         this.thread = var10;
         this.origin = -1L;
         this.bdswrhqeryoaxretbyy = true;
         this.bqofpuzhdpdntjxjstt = this.bwnnxuqrajblgcnrbsh = false;
         this.packet = this.besmmfaiaskcivocvyh = this.blvwxfmewvhryczjdmv = null;
         return true;
      } else {
         return false;
      }
   }

   public synchronized boolean bzujzkwqutjsgvveokp(Object var1, Object var2) {
      return this.bdswrhqeryoaxretbyy && this.thread == var1 && this.session.connection == var2 && this.packet == null && this.besmmfaiaskcivocvyh == null;
   }

   public synchronized boolean bkctflqpmnptkckehdv(
      bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, Object var2, Object var3, int var4, boolean var5, boolean var6, double var7, double var9
   ) {
      if (var1 != null
         && this.bzujzkwqutjsgvveokp(var2, var1.connection)
         && this.session.same(var1)
         && var4 == this.byxwbqvrbopjumtbelt
         && var3 != null
         && var5
         && !var6) {
         this.besmmfaiaskcivocvyh = var3;
         this.btpaoxtlvmampunxhja = var7;
         this.bjvzoozcdjcksrpbmvb = var9;
         return true;
      } else {
         return false;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, Object var2, Object var3, long var4, int var6, boolean var7) {
      if (this.bdswrhqeryoaxretbyy
         && this.thread == var2
         && this.session.same(var1)
         && var6 == this.byxwbqvrbopjumtbelt
         && var3 != null
         && var3 == this.besmmfaiaskcivocvyh
         && this.packet == null
         && var7
         && var4 > this.bbhwxqsdrylgwpcvwqw
         && var4 >= 0L) {
         this.packet = var3;
         this.origin = var4;
         this.bwnnxuqrajblgcnrbsh = Double.isFinite(this.btpaoxtlvmampunxhja)
            && this.btpaoxtlvmampunxhja > 0.0
            && Double.isFinite(this.bjvzoozcdjcksrpbmvb)
            && this.bjvzoozcdjcksrpbmvb >= 0.0;
         return this.bwnnxuqrajblgcnrbsh;
      } else {
         return false;
      }
   }

   public synchronized void bimobfjadcpavqmkrgb(Object var1, Object var2) {
      if (this.brdmrfeixepxqautxdi(var1, var2)) {
         this.bqofpuzhdpdntjxjstt = true;
      } else if (this.bfecfcofxgwalngoxfk != null
         && this.bfecfcofxgwalngoxfk.outcome == bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.ADMITTED
         && !this.bfecfcofxgwalngoxfk.captured
         && this.bfecfcofxgwalngoxfk.session.connection == var1
         && var2 != null
         && var2 == this.blvwxfmewvhryczjdmv) {
         this.bfecfcofxgwalngoxfk = new bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv(
            this.bfecfcofxgwalngoxfk.outcome,
            this.bfecfcofxgwalngoxfk.session,
            this.bfecfcofxgwalngoxfk.activation,
            this.bfecfcofxgwalngoxfk.target,
            true,
            this.bfecfcofxgwalngoxfk.tick
         );
         this.bqofpuzhdpdntjxjstt = true;
         this.bgvtztnsclugrjibrlp = this.bfecfcofxgwalngoxfk.session;
         this.bhunflwwqbznnadwqav = this.bfecfcofxgwalngoxfk.tick;
         this.bmzcultffttgbkrotqt = bxxahpbipmllcftmlok(this.btpaoxtlvmampunxhja, this.bjvzoozcdjcksrpbmvb);
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, Object var2, long var3, long var5, int var7) {
      if (this.bwnnxuqrajblgcnrbsh
         && this.session.same(var1)
         && var2 == this.packet
         && var3 == this.origin
         && var5 > this.bgndkxnclfmhiwlyezl
         && var5 >= 0L
         && var7 >= this.byxwbqvrbopjumtbelt) {
         if (this.bqofpuzhdpdntjxjstt) {
            this.bgvtztnsclugrjibrlp = this.session;
            this.bhunflwwqbznnadwqav = var7;
            this.bmzcultffttgbkrotqt = bxxahpbipmllcftmlok(this.btpaoxtlvmampunxhja, this.bjvzoozcdjcksrpbmvb);
         }

         this.bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.ADMITTED, var7);
         return true;
      } else {
         return false;
      }
   }

   public synchronized boolean bjbuqboszjjecjhwvtr(Object var1, Object var2, int var3) {
      if (!this.brdmrfeixepxqautxdi(var1, var2)) {
         return false;
      } else {
         this.bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.DROPPED, var3);
         return true;
      }
   }

   public synchronized void bpoprtrqzpqessmnhjs(Object var1) {
      if (this.bdswrhqeryoaxretbyy && this.thread == var1) {
         this.bdswrhqeryoaxretbyy = false;
         if (this.bfecfcofxgwalngoxfk == null) {
            if (this.packet == null && this.besmmfaiaskcivocvyh != null) {
               this.packet = this.besmmfaiaskcivocvyh;
               this.bwnnxuqrajblgcnrbsh = false;
            }

            if (this.packet == null) {
               this.bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.NO_PACKET, this.byxwbqvrbopjumtbelt);
            }
         }
      }
   }

   private boolean brdmrfeixepxqautxdi(Object var1, Object var2) {
      return this.bfecfcofxgwalngoxfk == null
         && this.session != null
         && this.session.connection == var1
         && var2 != null
         && (var2 == this.packet || var2 == this.besmmfaiaskcivocvyh);
   }

   private void bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr var1, int var2) {
      this.blvwxfmewvhryczjdmv = this.packet != null ? this.packet : this.besmmfaiaskcivocvyh;
      this.bfecfcofxgwalngoxfk = new bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv(
         var1, this.session, this.activation, this.bdsciqtqgzqcygrvnsw, this.bqofpuzhdpdntjxjstt, var2
      );
      this.packet = this.besmmfaiaskcivocvyh = null;
      this.bwnnxuqrajblgcnrbsh = false;
   }

   public synchronized bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv bflbdbqghxvzbqrzxii() {
      if (this.bdswrhqeryoaxretbyy) {
         return null;
      } else {
         bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv var1 = this.bfecfcofxgwalngoxfk;
         this.bfecfcofxgwalngoxfk = null;
         this.blvwxfmewvhryczjdmv = null;
         if (!this.bdswrhqeryoaxretbyy && this.packet == null) {
            this.session = null;
            this.thread = this.bdsciqtqgzqcygrvnsw = null;
         }

         return var1;
      }
   }

   public synchronized bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, int var2) {
      if (this.bdswrhqeryoaxretbyy) {
         return null;
      } else {
         if (this.bfecfcofxgwalngoxfk != null
            && this.bfecfcofxgwalngoxfk.outcome == bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.ADMITTED
            && this.bfecfcofxgwalngoxfk.captured
            && this.bfecfcofxgwalngoxfk.session.same(var1)
            && var2 >= this.bhunflwwqbznnadwqav) {
            this.bhunflwwqbznnadwqav = var2;
         }

         return this.bflbdbqghxvzbqrzxii();
      }
   }

   public synchronized boolean bbwfveiccignqpgaccn() {
      return this.packet != null || this.besmmfaiaskcivocvyh != null;
   }

   public synchronized boolean busy() {
      return this.bdswrhqeryoaxretbyy || this.bbwfveiccignqpgaccn() || this.bfecfcofxgwalngoxfk != null;
   }

   public synchronized boolean bdfnjbzvbabjyfsolbg(Object var1) {
      return var1 != null && (var1 == this.packet || var1 == this.besmmfaiaskcivocvyh || this.bfecfcofxgwalngoxfk != null && var1 == this.blvwxfmewvhryczjdmv);
   }

   public synchronized boolean bwnzotlxpegscacpajl() {
      return this.bbwfveiccignqpgaccn() && this.bwnnxuqrajblgcnrbsh;
   }

   public synchronized boolean brciwjpkokinnvlqgkr() {
      return this.bbwfveiccignqpgaccn()
         || this.bfecfcofxgwalngoxfk != null && this.bfecfcofxgwalngoxfk.outcome != bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.NO_PACKET;
   }

   public synchronized boolean benumylyzzmtucdkghr(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, int var2) {
      if (this.bgvtztnsclugrjibrlp != null && this.bgvtztnsclugrjibrlp.same(var1)) {
         if (var2 >= 0 && (long)var2 - this.bhunflwwqbznnadwqav >= this.bmzcultffttgbkrotqt) {
            this.bgvtztnsclugrjibrlp = null;
            this.bmzcultffttgbkrotqt = 0L;
            return true;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   public static long bxxahpbipmllcftmlok(double var0, double var2) {
      if (Double.isFinite(var0) && !(var0 <= 0.0) && Double.isFinite(var2) && !(var2 < 0.0)) {
         double var4 = Math.ceil(var0 * var2);
         return Double.isFinite(var4) && !(var4 >= 9.223372E18F) ? (long)var4 : Long.MAX_VALUE;
      } else {
         return Long.MAX_VALUE;
      }
   }

   public static boolean bygcbzhhqfasvdhrspw(String var0, String var1) {
      return var0 != null && !var0.isEmpty() && var1 != null && (var1.equals(var0) || var1.equals(var0 + " > AttributeSwap"));
   }

   public static enum benumylyzzmtucdkghr {
      ADMITTED,
      DROPPED,
      NO_PACKET;
   }

   public record bfxqezogxjgsojjjzvw(Object actor, Object world, Object connection, long epoch) {
      public boolean valid() {
         return this.actor != null && this.world != null && this.connection != null && this.epoch >= 0L;
      }

      public boolean same(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1) {
         return var1 != null && this.actor == var1.actor && this.world == var1.world && this.connection == var1.connection && this.epoch == var1.epoch;
      }
   }

   public record bkctflqpmnptkckehdv(
      bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr outcome,
      bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw session,
      long activation,
      Object target,
      boolean captured,
      int tick
   ) {
      public boolean mayCommit(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, long var2) {
         return this.outcome == bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.ADMITTED && this.activation == var2 && this.session.same(var1);
      }
   }
}
