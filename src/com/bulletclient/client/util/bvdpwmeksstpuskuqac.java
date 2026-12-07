package com.bulletclient.client.util;

public final class bvdpwmeksstpuskuqac implements AutoCloseable {
   public static final int bqfbanywxqlmchuarun = 5;
   private static final ThreadLocal<bvdpwmeksstpuskuqac> bvxwtqghdetuugekoyc = new ThreadLocal();
   private final bhvdvppnlbjgaonttre.benumylyzzmtucdkghr bcqulrmgjamwfxfmnaw;
   private final long bfsfhlsqvwsswzmzpjm;
   private final int bntwlxkkzsppnwidjyz;
   private boolean btcdgtgsyokpmwfdgaf = true;
   private boolean bvoogkmteikyckboxwm;
   private int bplekydojudbuzbchtd = -1;

   private bvdpwmeksstpuskuqac(bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var1, long var2, int var4, long var5, int var7) {
      this.bcqulrmgjamwfxfmnaw = new bhvdvppnlbjgaonttre.benumylyzzmtucdkghr(var1, var2, var4);
      this.bfsfhlsqvwsswzmzpjm = var5;
      this.bntwlxkkzsppnwidjyz = var7;
   }

   public static bvdpwmeksstpuskuqac bkctflqpmnptkckehdv(bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var0, long var1, int var3, long var4, int var6) {
      bvdpwmeksstpuskuqac var7 = new bvdpwmeksstpuskuqac(var0, var1, var3, var4, var6);
      bvxwtqghdetuugekoyc.set(var7);
      return var7;
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, long var3, long var5, int var7, int var8, long var9, int var11, int var12) {
      bvdpwmeksstpuskuqac var13 = (bvdpwmeksstpuskuqac)bvxwtqghdetuugekoyc.get();
      if (var13 != null && var13.btcdgtgsyokpmwfdgaf) {
         var13.bcqulrmgjamwfxfmnaw.bkctflqpmnptkckehdv(var0, var1, var2, var3, var5, var7, var8, var9, var11, var12);
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, long var2, int var4) {
      bvdpwmeksstpuskuqac var5 = (bvdpwmeksstpuskuqac)bvxwtqghdetuugekoyc.get();
      if (var5 != null && var5.bvgzgwrclrwtmyyzdmz(var0, var1) && var5.bfsfhlsqvwsswzmzpjm == var2) {
         var5.bvoogkmteikyckboxwm = var4 == var5.bntwlxkkzsppnwidjyz;
      }
   }

   public static void bvvjsfohvxmiundfxqx(Object var0, Object var1, int var2) {
      bvdpwmeksstpuskuqac var3 = (bvdpwmeksstpuskuqac)bvxwtqghdetuugekoyc.get();
      if (var3 != null && var3.bvgzgwrclrwtmyyzdmz(var0, var1)) {
         var3.bplekydojudbuzbchtd = Math.max(var3.bplekydojudbuzbchtd, var2);
      }
   }

   public static Long bqvfnbleutdmpguxhqn(Object var0, Object var1) {
      bvdpwmeksstpuskuqac var2 = (bvdpwmeksstpuskuqac)bvxwtqghdetuugekoyc.get();
      return var2 != null && var2.bvgzgwrclrwtmyyzdmz(var0, var1) ? var2.bfsfhlsqvwsswzmzpjm : null;
   }

   private boolean bvgzgwrclrwtmyyzdmz(Object var1, Object var2) {
      bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv var3 = this.bcqulrmgjamwfxfmnaw.bjowlqkgxhwmrmwkkuv();
      return this.bcqulrmgjamwfxfmnaw.bqmydyyvhqqepkjvrfx() > 0 && var3.world() == var1 && var3.connection() == var2;
   }

   public void bpbckjnjkmjpfubpxwx() {
      this.btcdgtgsyokpmwfdgaf = false;
   }

   public boolean confirmed() {
      int var1 = this.bcqulrmgjamwfxfmnaw.bqmydyyvhqqepkjvrfx();
      return bvxwtqghdetuugekoyc.get() == this && var1 > 0 && this.bplekydojudbuzbchtd >= var1 && this.bvoogkmteikyckboxwm;
   }

   public void close() {
      if (bvxwtqghdetuugekoyc.get() == this) {
         bvxwtqghdetuugekoyc.remove();
      }
   }
}
