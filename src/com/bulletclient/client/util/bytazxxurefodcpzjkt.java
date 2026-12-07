package com.bulletclient.client.util;

public final class bytazxxurefodcpzjkt {
   private Object bssjifcbliuubueddkh;
   private Object brtrqdjaojhkiehriqq;
   private Object bhlirdpwiycwfdxdtar;
   private bytazxxurefodcpzjkt.bkctflqpmnptkckehdv buxjdtjevjangtvhoqq;
   private long bvkgqalclguplkugctw;
   private long bpqmhxhlowqvkuqunlh;
   private boolean bflvtmfchwuhayrorjy;
   private boolean bsbwoamdujpbtjzofma;
   private Object bjohklgweroogfsrdiu;
   private Object bnwyjaqehneuybzngoi;
   private Object bnhlmqeexcgwespyrie;
   private bytazxxurefodcpzjkt.bkctflqpmnptkckehdv bjyxldxvzmokkpfltnd;

   public static boolean bgqurtxjxahwllrsdlj(boolean var0, boolean var1) {
      return var0 && var1;
   }

   private boolean matches(Object var1, Object var2, Object var3) {
      return var1 != null
         && var2 != null
         && var3 != null
         && this.bssjifcbliuubueddkh == var1
         && this.brtrqdjaojhkiehriqq == var2
         && this.bhlirdpwiycwfdxdtar == var3;
   }

   private boolean btewvctgzwuxdhjclwb(Object var1, Object var2, Object var3) {
      return var1 != null
         && var2 != null
         && var3 != null
         && this.bjohklgweroogfsrdiu == var1
         && this.bnwyjaqehneuybzngoi == var2
         && this.bnhlmqeexcgwespyrie == var3;
   }

   private void bdyoawrbljahdmcyqqi(Object var1, Object var2, Object var3) {
      if (!this.btewvctgzwuxdhjclwb(var1, var2, var3)) {
         this.bjohklgweroogfsrdiu = var1;
         this.bnwyjaqehneuybzngoi = var2;
         this.bnhlmqeexcgwespyrie = var3;
         this.bjyxldxvzmokkpfltnd = null;
      }
   }

   public synchronized buxwgylesshlhtekqng.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, float var4) {
      return this.btewvctgzwuxdhjclwb(var1, var2, var3) && this.bjyxldxvzmokkpfltnd != null
         ? buxwgylesshlhtekqng.bprnrggxkjavxdbroxw(var4, this.bjyxldxvzmokkpfltnd.yaw())
         : buxwgylesshlhtekqng.bdluwaykotlusfilabl(var4);
   }

   public synchronized void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, boolean var4, float var5, float var6) {
      if (var1 != null && var2 != null && var3 != null) {
         this.bdyoawrbljahdmcyqqi(var1, var2, var3);
         if (var4) {
            this.bjyxldxvzmokkpfltnd = Float.isFinite(var5) && Float.isFinite(var6) ? new bytazxxurefodcpzjkt.bkctflqpmnptkckehdv(var5, var6) : null;
         }
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, boolean var4) {
      bytazxxurefodcpzjkt.bkctflqpmnptkckehdv var5 = this.bhxqotgssmnhsolyerz(var1, var2, var3);
      return !var4
         && var5 != null
         && this.btewvctgzwuxdhjclwb(var1, var2, var3)
         && this.bjyxldxvzmokkpfltnd != null
         && (this.bjyxldxvzmokkpfltnd.yaw() != var5.yaw() || this.bjyxldxvzmokkpfltnd.pitch() != var5.pitch());
   }

   public synchronized void benumylyzzmtucdkghr(Object var1, Object var2, Object var3, boolean var4) {
      if (var1 != null && var2 != null && var3 != null) {
         this.bvkgqalclguplkugctw++;
         if (!this.matches(var1, var2, var3)) {
            this.bsuiwnkgxotvrqaliue();
         }

         this.bdyoawrbljahdmcyqqi(var1, var2, var3);
         this.bssjifcbliuubueddkh = var1;
         this.brtrqdjaojhkiehriqq = var2;
         this.bhlirdpwiycwfdxdtar = var3;
         this.bsbwoamdujpbtjzofma = var4;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, boolean var4, boolean var5) {
      return bgqurtxjxahwllrsdlj(var4, var5) || this.matches(var1, var2, var3) && (this.buxjdtjevjangtvhoqq != null || this.bsbwoamdujpbtjzofma);
   }

   public synchronized void bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, float var4, float var5, boolean var6) {
      if (var1 != null && var2 != null && var3 != null) {
         boolean var7 = this.matches(var1, var2, var3) && this.bflvtmfchwuhayrorjy;
         if (!this.matches(var1, var2, var3)) {
            this.bsuiwnkgxotvrqaliue();
         }

         this.bdyoawrbljahdmcyqqi(var1, var2, var3);
         this.bssjifcbliuubueddkh = var1;
         this.brtrqdjaojhkiehriqq = var2;
         this.bhlirdpwiycwfdxdtar = var3;
         this.buxjdtjevjangtvhoqq = new bytazxxurefodcpzjkt.bkctflqpmnptkckehdv(var4, var5);
         this.bpqmhxhlowqvkuqunlh = this.bvkgqalclguplkugctw;
         this.bflvtmfchwuhayrorjy = var7 || var6;
      }
   }

   public synchronized bytazxxurefodcpzjkt.bkctflqpmnptkckehdv benumylyzzmtucdkghr(Object var1, Object var2, Object var3, float var4, float var5, boolean var6) {
      if (var1 != null && var2 != null && var3 != null) {
         this.bkctflqpmnptkckehdv(var1, var2, var3, var4, var5, var6);
         return this.buxjdtjevjangtvhoqq;
      } else {
         return null;
      }
   }

   public synchronized boolean bzkstwxwvmfnbzwwxya(Object var1, Object var2, Object var3) {
      return this.matches(var1, var2, var3) && this.buxjdtjevjangtvhoqq != null;
   }

   public synchronized bytazxxurefodcpzjkt.bkctflqpmnptkckehdv bhxqotgssmnhsolyerz(Object var1, Object var2, Object var3) {
      return this.matches(var1, var2, var3)
            && this.buxjdtjevjangtvhoqq != null
            && Float.isFinite(this.buxjdtjevjangtvhoqq.yaw())
            && Float.isFinite(this.buxjdtjevjangtvhoqq.pitch())
         ? this.buxjdtjevjangtvhoqq
         : null;
   }

   public synchronized boolean bjbuqboszjjecjhwvtr(Object var1, Object var2, Object var3) {
      return this.matches(var1, var2, var3) && this.bflvtmfchwuhayrorjy;
   }

   public synchronized boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, float var4, float var5) {
      bytazxxurefodcpzjkt.bkctflqpmnptkckehdv var6 = this.bhxqotgssmnhsolyerz(var1, var2, var3);
      return var6 != null && var6.yaw() == var4 && var6.pitch() == var5;
   }

   public synchronized void bupjcdexpmkvgzzrtxp(Object var1, Object var2, Object var3) {
      if (this.matches(var1, var2, var3)) {
         this.bsuiwnkgxotvrqaliue();
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(Object var1, Object var2, Object var3, bytazxxurefodcpzjkt.bkctflqpmnptkckehdv var4) {
      if (var4 != null && this.matches(var1, var2, var3) && this.buxjdtjevjangtvhoqq == var4 && this.bpqmhxhlowqvkuqunlh == this.bvkgqalclguplkugctw) {
         this.bsuiwnkgxotvrqaliue();
         return true;
      } else {
         return false;
      }
   }

   public synchronized void bupjcdexpmkvgzzrtxp() {
      this.bsuiwnkgxotvrqaliue();
      this.bjohklgweroogfsrdiu = null;
      this.bnwyjaqehneuybzngoi = null;
      this.bnhlmqeexcgwespyrie = null;
      this.bjyxldxvzmokkpfltnd = null;
   }

   private void bsuiwnkgxotvrqaliue() {
      this.bssjifcbliuubueddkh = null;
      this.brtrqdjaojhkiehriqq = null;
      this.bhlirdpwiycwfdxdtar = null;
      this.buxjdtjevjangtvhoqq = null;
      this.bflvtmfchwuhayrorjy = false;
      this.bsbwoamdujpbtjzofma = false;
   }

   public record bkctflqpmnptkckehdv(float yaw, float pitch) {
   }
}
