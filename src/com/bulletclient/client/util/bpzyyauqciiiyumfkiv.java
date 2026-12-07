package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;

public final class bpzyyauqciiiyumfkiv {
   public static final int bdjeoiejawypnymmtor = 0;
   public static final int bibyldqolhtprjmahfh = 1;
   public static final int butdxauyyyzavhevrtf = 2;
   private static final ThreadPoolExecutor bsghexrrnqkryussapn = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(1), var0 -> {
      Thread var1 = new Thread(var0, "bullet-trigger-debug");
      var1.setDaemon(true);
      return var1;
   }, new AbortPolicy());
   private final bnsscseeihlhsaogcxy bjvmpotlsnuthtgexct = new bnsscseeihlhsaogcxy(128);
   private final Instant bevpqrglcaclscehlrr = Instant.now();
   private final long[] bdzbvkamcjywccaofnl = new long[3];
   private long byezazcneqnxhovrzux;
   private long bgmswucmokeopsweuge;
   private long bpyhkehtdhlpafrutuz;
   private long bxyuidkxzlflezkhphi;
   private long bnvxptexsymdzoytaan = -1L;
   private long bsgkkdphvdpixvdtzgw;
   private int bsutzrurtcocubptkxt;
   private int borgmddkdfplfxnmbhs = -1;
   private int lastSample = -1;
   private boolean bdxxqdcakofnvtjazkd;
   private boolean brtpebkqzfzzkhjfmyz;
   private boolean bhdgvqetsdzqplrfmnx = true;
   private String bslubnixbqthmmfvuil;
   private volatile String bupregngdphfjbgxmiq = "not saved yet";

   public void bxdqzobyltkxlokvcvp(String var1, int var2) {
      if (!var1.equals(this.bslubnixbqthmmfvuil)) {
         this.bslubnixbqthmmfvuil = var1;
         this.bjvmpotlsnuthtgexct.bqvdvpmbaqjnapcphxm("gate", "tick=" + var2 + " " + var1);
         this.bhdgvqetsdzqplrfmnx = true;
      }
   }

   public void bsxpjigvdpogcwoeawd(int var1, int var2, int var3) {
      this.byezazcneqnxhovrzux++;
      this.bjvmpotlsnuthtgexct.bqvdvpmbaqjnapcphxm("attempt", "tick=" + var2 + " source=" + bzolbsywmzgaajpixvz(var1) + " target=" + var3);
      this.bhdgvqetsdzqplrfmnx = true;
   }

   public void bnajuncdednwkyrwmey(int var1, int var2) {
      this.bgmswucmokeopsweuge++;
      if (var1 > 0) {
         this.bpyhkehtdhlpafrutuz++;
      }

      this.lastSample = var1;
      this.bjvmpotlsnuthtgexct.bqvdvpmbaqjnapcphxm("sample", "tick=" + var2 + " extraTicks=" + var1);
      this.bhdgvqetsdzqplrfmnx = true;
   }

   public void benumylyzzmtucdkghr(int var1, int var2, int var3, long var4) {
      this.bdzbvkamcjywccaofnl[var1]++;
      this.bnvxptexsymdzoytaan = this.bdxxqdcakofnvtjazkd && var2 >= this.bsutzrurtcocubptkxt && var4 >= this.bxyuidkxzlflezkhphi
         ? var4 - this.bxyuidkxzlflezkhphi
         : -1L;
      this.borgmddkdfplfxnmbhs = this.bnvxptexsymdzoytaan >= 0L ? var2 - this.bsutzrurtcocubptkxt : -1;
      this.bxyuidkxzlflezkhphi = var4;
      this.bsutzrurtcocubptkxt = var2;
      this.bdxxqdcakofnvtjazkd = true;
      this.bjvmpotlsnuthtgexct
         .bqvdvpmbaqjnapcphxm(
            "native-submit", "tick=" + var2 + " source=" + bzolbsywmzgaajpixvz(var1) + " target=" + var3 + " gap=" + this.bzgasdutvjbjbglzfiw()
         );
      this.bhdgvqetsdzqplrfmnx = true;
   }

   public long bbreonazfkpwrshgdqo() {
      return this.byezazcneqnxhovrzux;
   }

   public long bkdxymtukwmadcugxhg(int var1) {
      return this.bdzbvkamcjywccaofnl[var1];
   }

   public long bbzitcwvkgmrtbhynjy() {
      return this.bgmswucmokeopsweuge;
   }

   public long btzyxowzpisfbfelrep() {
      return this.bpyhkehtdhlpafrutuz;
   }

   public int lastSample() {
      return this.lastSample;
   }

   public int bsvxzknzgsjnmdivwmc() {
      return this.borgmddkdfplfxnmbhs;
   }

   public long bdrvaryqkxegyefwhqe() {
      return this.bnvxptexsymdzoytaan;
   }

   public String bhpynsgjszgeujyeqkm() {
      return this.bupregngdphfjbgxmiq;
   }

   public int beqzlgyblgzbscafqhg() {
      return this.bjvmpotlsnuthtgexct.bgqtryiycsrotboqiyi().size();
   }

   public String bzgasdutvjbjbglzfiw() {
      return this.bnvxptexsymdzoytaan < 0L
         ? "n/a"
         : String.format(Locale.ROOT, "%.1f ms / %d player ticks", this.bnvxptexsymdzoytaan / 1000000.0, this.borgmddkdfplfxnmbhs);
   }

   public String bduprucwfvpcjeshyfe() {
      return "TriggerBot local debug; Minecraft "
         + buuuwxrkhcvqfgqfdsm.bjihiaqmruypcxsgtcj()
         + "\nSession started: "
         + this.bevpqrglcaclscehlrr
         + "\nServer checks: UNVERIFIED\nNative submit = local send call; FakeLag/transport can delay delivery.\nAttempts: "
         + this.byezazcneqnxhovrzux
         + "\nSubmissions: trigger="
         + this.bdzbvkamcjywccaofnl[1]
         + " crit="
         + this.bdzbvkamcjywccaofnl[2]
         + " other="
         + this.bdzbvkamcjywccaofnl[0]
         + "\nRandom samples: "
         + this.bgmswucmokeopsweuge
         + " delayed="
         + this.bpyhkehtdhlpafrutuz
         + " lastExtraTicks="
         + this.lastSample
         + "\nLast native gap: "
         + this.bzgasdutvjbjbglzfiw()
         + "\nRecent bounded events:\n"
         + String.join("\n", this.bjvmpotlsnuthtgexct.bgqtryiycsrotboqiyi())
         + "\n";
   }

   public void bkctflqpmnptkckehdv(Path var1, long var2, boolean var4) {
      if (this.bhdgvqetsdzqplrfmnx && (var4 || !this.brtpebkqzfzzkhjfmyz || var2 - this.bsgkkdphvdpixvdtzgw >= 2000000000L)) {
         String var5 = this.bduprucwfvpcjeshyfe();

         try {
            bsghexrrnqkryussapn.execute(() -> {
               try {
                  Files.createDirectories(var1.getParent());
                  Files.writeString(var1, var5, StandardCharsets.UTF_8);
                  this.bupregngdphfjbgxmiq = "saved";
               } catch (SecurityException | IOException var4x) {
                  this.bupregngdphfjbgxmiq = "failed: " + var4x.getClass().getSimpleName();
               }
            });
            this.brtpebkqzfzzkhjfmyz = true;
            this.bsgkkdphvdpixvdtzgw = var2;
            this.bhdgvqetsdzqplrfmnx = false;
         } catch (RejectedExecutionException var7) {
            this.bupregngdphfjbgxmiq = "writer busy; retry pending";
         }
      }
   }

   private static String bzolbsywmzgaajpixvz(int var0) {
      return var0 == 1 ? "trigger" : (var0 == 2 ? "crit" : "other");
   }
}
