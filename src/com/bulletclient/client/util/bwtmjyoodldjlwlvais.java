package com.bulletclient.client.util;

import java.util.ArrayDeque;

public final class bwtmjyoodldjlwlvais {
   private static final long bjqgguocrwgnlwwcpug = 1000000000L;
   private static final long brmtghpldfxsmlarxrf = 60000000000L;
   private final ArrayDeque<bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv> bjnytiuzgdsmpytdxsa = new ArrayDeque();
   private Object bpkyxyxuryvvtzflwhw;
   private long bxyuidkxzlflezkhphi;
   private long bvmwvyiadpplrpethcr;
   private int bdthznlbnalarwshmsb;
   private int blcwdvpxlckicsblkrx;
   private boolean bbyqkpbgykuxfyclqxa;
   private boolean bcifyccxyqvmcodcekh;
   private boolean bfvadzjnnrfxclbjvli;

   public void bkctflqpmnptkckehdv(Object var1, long var2, boolean var4, int var5, int var6, boolean var7) {
      this.bkctflqpmnptkckehdv(var1, var2, var4, var5, var6, var7, var7);
   }

   public void bkctflqpmnptkckehdv(Object var1, long var2, boolean var4, int var5, int var6, boolean var7, boolean var8) {
      if (var1 == null) {
         this.bpkyxyxuryvvtzflwhw = null;
         this.bjnytiuzgdsmpytdxsa.clear();
         this.bvmwvyiadpplrpethcr = 0L;
         this.bbyqkpbgykuxfyclqxa = this.bcifyccxyqvmcodcekh = false;
         this.bdthznlbnalarwshmsb = this.blcwdvpxlckicsblkrx = 0;
      } else {
         int var9 = Math.max(0, var6);
         int var10 = Math.min(var9, Math.max(0, var5));
         if (this.bpkyxyxuryvvtzflwhw == var1 && this.blcwdvpxlckicsblkrx == var9) {
            if (this.bbyqkpbgykuxfyclqxa && var2 >= this.bxyuidkxzlflezkhphi) {
               this.bvmwvyiadpplrpethcr = this.bvmwvyiadpplrpethcr + (var2 - this.bxyuidkxzlflezkhphi);
            }

            this.bxyuidkxzlflezkhphi = var2;
            this.bbyqkpbgykuxfyclqxa = var4;
            this.bcifyccxyqvmcodcekh = var7;
            this.bfvadzjnnrfxclbjvli = var8;
            if (var10 < this.bdthznlbnalarwshmsb) {
               this.bjnytiuzgdsmpytdxsa.clear();
               this.bjnytiuzgdsmpytdxsa.add(new bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv(this.bvmwvyiadpplrpethcr, var10));
            }

            this.bdthznlbnalarwshmsb = var10;
            if (this.bjnytiuzgdsmpytdxsa.isEmpty()
               || this.bvmwvyiadpplrpethcr - ((bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv)this.bjnytiuzgdsmpytdxsa.getLast()).activeNanos() >= 1000000000L) {
               this.bjnytiuzgdsmpytdxsa.add(new bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv(this.bvmwvyiadpplrpethcr, this.bdthznlbnalarwshmsb));
            }

            while (this.bjnytiuzgdsmpytdxsa.size() > 2) {
               bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv var11 = (bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv)this.bjnytiuzgdsmpytdxsa.removeFirst();
               if (((bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv)this.bjnytiuzgdsmpytdxsa.getFirst()).activeNanos() > this.bvmwvyiadpplrpethcr - 60000000000L) {
                  this.bjnytiuzgdsmpytdxsa.addFirst(var11);
                  break;
               }
            }
         } else {
            this.bpkyxyxuryvvtzflwhw = var1;
            this.bjnytiuzgdsmpytdxsa.clear();
            this.bvmwvyiadpplrpethcr = 0L;
            this.bxyuidkxzlflezkhphi = var2;
            this.bdthznlbnalarwshmsb = var10;
            this.blcwdvpxlckicsblkrx = var9;
            this.bbyqkpbgykuxfyclqxa = var4;
            this.bcifyccxyqvmcodcekh = var7;
            this.bfvadzjnnrfxclbjvli = var8;
            this.bjnytiuzgdsmpytdxsa.add(new bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv(0L, this.bdthznlbnalarwshmsb));
         }
      }
   }

   public String label() {
      if (this.bpkyxyxuryvvtzflwhw == null || this.blcwdvpxlckicsblkrx == 0) {
         return "Estimate after start";
      } else if (this.bcifyccxyqvmcodcekh) {
         return this.bfvadzjnnrfxclbjvli ? "Complete" : "Stopped";
      } else if (this.bdthznlbnalarwshmsb >= this.blcwdvpxlckicsblkrx) {
         return "Finishing...";
      } else {
         bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv var1 = (bwtmjyoodldjlwlvais.bkctflqpmnptkckehdv)this.bjnytiuzgdsmpytdxsa.peekFirst();
         long var2 = var1 == null ? 0L : this.bvmwvyiadpplrpethcr - var1.activeNanos();
         int var4 = var1 == null ? 0 : this.bdthznlbnalarwshmsb - var1.completed();
         if (var2 >= 8000000000L && var4 >= 4) {
            double var5 = (this.blcwdvpxlckicsblkrx - this.bdthznlbnalarwshmsb) * (var2 / 1.0E9) / var4;
            if (Double.isFinite(var5) && !(var5 < 0.0)) {
               long var7 = var5 < 60.0 ? 5L : (var5 < 3600.0 ? 30L : 300L);
               long var9 = Math.max(var7, Math.round(var5 / var7) * var7);
               String var11;
               if (var9 >= 3600L) {
                  var11 = var9 / 3600L + "h " + var9 % 3600L / 60L + "m";
               } else if (var9 >= 60L) {
                  var11 = var9 / 60L + "m" + (var9 % 60L == 0L ? "" : " " + var9 % 60L + "s");
               } else {
                  var11 = var9 + "s";
               }

               return "Est. ~" + var11 + (this.bbyqkpbgykuxfyclqxa ? " remaining" : " (paused)");
            } else {
               return "Estimating...";
            }
         } else {
            return this.bbyqkpbgykuxfyclqxa ? "Estimating..." : "Estimate paused";
         }
      }
   }

   private record bkctflqpmnptkckehdv(long activeNanos, int completed) {
   }
}
