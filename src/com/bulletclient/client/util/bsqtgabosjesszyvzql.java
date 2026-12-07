package com.bulletclient.client.util;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class bsqtgabosjesszyvzql {
   public static final int bruaxdgipiquwhnrlyi = 40;
   public static final int bilbfcdftnzmxqhgrge = 128;
   public static final int bbcsscujhxqtitbdiws = 65536;
   public static final long bjrgprhwrsdqeggtwjx = 4000000000L;
   private static final int byzwlyhrfzsbhkytakw = 2048;
   private final int bxjmccpoahmhtfbrhms;
   private final int brxtnizxhdmqngmuxru;
   private final long bgkuxnbhbwzjxlzqvnf;
   private long bxyuidkxzlflezkhphi;
   private final List<String> blatbyxdwcodfczzeju = new ArrayList();
   private bsqtgabosjesszyvzql.bkctflqpmnptkckehdv bvjatsyzplkyxjcqpdu;
   private int bsutzrurtcocubptkxt;
   private int beijrjcndwkglxalfdi;
   private int bonljyadwdpwmxntkgd;
   private String brngivwwabosyqpzvpj;
   private float bxvxuiggajmmdasyzln;
   private float bueewfmkerzbbymsmfr;
   private float blvxdzwchaskbxczcrj;
   private float bjawipjhbbeqqsebwtg;
   private boolean bcfrhaceimsewmwuilb;

   public bsqtgabosjesszyvzql(int var1, int var2, long var3, bsqtgabosjesszyvzql.bkctflqpmnptkckehdv var5, String var6) {
      this.bxjmccpoahmhtfbrhms = var1;
      this.brxtnizxhdmqngmuxru = this.bsutzrurtcocubptkxt = var2;
      this.bgkuxnbhbwzjxlzqvnf = this.bxyuidkxzlflezkhphi = var3;
      this.bvjatsyzplkyxjcqpdu = var5;
      this.bzwvwvvyszofqthnihh(
         this.bkctflqpmnptkckehdv("begin", var2, var5, Integer.MIN_VALUE, false)
            .replace("\"event\":\"begin\"", "\"event\":\"begin\",\"origin\":\"" + bxncoqjatpdqxpxgouc(var6, 48) + "\"")
      );
   }

   public boolean bvgzgwrclrwtmyyzdmz(int var1, long var2) {
      if (this.bcfrhaceimsewmwuilb) {
         return true;
      } else {
         if (var1 >= this.bsutzrurtcocubptkxt && var2 >= this.bxyuidkxzlflezkhphi) {
            if ((long)var1 - this.brxtnizxhdmqngmuxru >= 40L || var2 - this.bgkuxnbhbwzjxlzqvnf >= 4000000000L) {
               this.bupjcdexpmkvgzzrtxp("deadline", var1);
            }
         } else {
            this.bupjcdexpmkvgzzrtxp("clock_reset", this.bsutzrurtcocubptkxt);
         }

         if (!this.bcfrhaceimsewmwuilb) {
            this.bsutzrurtcocubptkxt = var1;
            this.bxyuidkxzlflezkhphi = var2;
         }

         return this.bcfrhaceimsewmwuilb;
      }
   }

   public void bkctflqpmnptkckehdv(int var1, long var2, bsqtgabosjesszyvzql.bkctflqpmnptkckehdv var4) {
      if (!this.bvgzgwrclrwtmyyzdmz(var1, var2)) {
         this.bsutzrurtcocubptkxt = var1;
         if (!var4.equals(this.bvjatsyzplkyxjcqpdu)) {
            this.bkctflqpmnptkckehdv("state", var1, var2, var4, Integer.MIN_VALUE, false);
         }
      }
   }

   public void bkctflqpmnptkckehdv(String var1, int var2, long var3, bsqtgabosjesszyvzql.bkctflqpmnptkckehdv var5, int var6, boolean var7) {
      if (!this.bvgzgwrclrwtmyyzdmz(var2, var3)) {
         this.bsutzrurtcocubptkxt = var2;
         this.bvjatsyzplkyxjcqpdu = var5;
         this.bzwvwvvyszofqthnihh(this.bkctflqpmnptkckehdv(var1, var2, var5, var6, var7));
      }
   }

   public void bkctflqpmnptkckehdv(String var1, int var2, long var3, bsqtgabosjesszyvzql.bkctflqpmnptkckehdv var5) {
      if (!this.bvgzgwrclrwtmyyzdmz(var2, var3)) {
         String var6 = bxncoqjatpdqxpxgouc(var1, 96);
         if (!var6.equals(this.brngivwwabosyqpzvpj)) {
            this.boqvuhazvxdpnncqsdk();
            this.brngivwwabosyqpzvpj = var6;
            this.bsutzrurtcocubptkxt = var2;
            this.bvjatsyzplkyxjcqpdu = var5;
            this.bzwvwvvyszofqthnihh(
               this.bkctflqpmnptkckehdv("render_item", var2, var5, Integer.MIN_VALUE, false)
                  .replace("\"event\":\"render_item\"", "\"event\":\"render_item\",\"rendered\":\"" + var6 + "\"")
            );
         }
      }
   }

   public void byjelzpbojcrbjcccwc(float var1, float var2) {
      if (!this.bcfrhaceimsewmwuilb && Float.isFinite(var1) && Float.isFinite(var2)) {
         var1 = Math.max(-4.0F, Math.min(4.0F, var1));
         var2 = Math.max(-4.0F, Math.min(4.0F, var2));
         if (this.bonljyadwdpwmxntkgd == 0) {
            this.bxvxuiggajmmdasyzln = this.bueewfmkerzbbymsmfr = var1;
            this.blvxdzwchaskbxczcrj = this.bjawipjhbbeqqsebwtg = var2;
         } else {
            this.bxvxuiggajmmdasyzln = Math.min(this.bxvxuiggajmmdasyzln, var1);
            this.bueewfmkerzbbymsmfr = Math.max(this.bueewfmkerzbbymsmfr, var1);
            this.blvxdzwchaskbxczcrj = Math.min(this.blvxdzwchaskbxczcrj, var2);
            this.bjawipjhbbeqqsebwtg = Math.max(this.bjawipjhbbeqqsebwtg, var2);
         }

         this.bonljyadwdpwmxntkgd = Math.min(1000000, this.bonljyadwdpwmxntkgd + 1);
      }
   }

   public void bupjcdexpmkvgzzrtxp(String var1, int var2) {
      if (!this.bcfrhaceimsewmwuilb) {
         this.bcfrhaceimsewmwuilb = true;
         if (this.bonljyadwdpwmxntkgd > 0) {
            this.blxcrugrrztbyaqkyqh(this.bxfqbueejfkyxzdtwah());
         }

         this.bonljyadwdpwmxntkgd = 0;
         this.blxcrugrrztbyaqkyqh(
            "{\"trace\":" + this.bxjmccpoahmhtfbrhms + ",\"event\":\"end\",\"tick\":" + var2 + ",\"reason\":\"" + bxncoqjatpdqxpxgouc(var1, 48) + "\"}"
         );
      }
   }

   public boolean bstwjckmfdbcnraegbs() {
      return this.bcfrhaceimsewmwuilb;
   }

   public int bucvhtfzklkhjcenoby() {
      return this.bsutzrurtcocubptkxt;
   }

   public int beiyjcgmxtijnqqvift() {
      return this.blatbyxdwcodfczzeju.size();
   }

   public int brgpsbijptaqcclodwr() {
      return this.beijrjcndwkglxalfdi;
   }

   public String bldzqamghmfzqkhgiuf() {
      return String.join("\n", this.blatbyxdwcodfczzeju) + "\n";
   }

   private void boqvuhazvxdpnncqsdk() {
      if (this.bonljyadwdpwmxntkgd != 0) {
         String var1 = this.bxfqbueejfkyxzdtwah();
         this.bonljyadwdpwmxntkgd = 0;
         this.bzwvwvvyszofqthnihh(var1);
      }
   }

   private String bxfqbueejfkyxzdtwah() {
      return "{\"trace\":"
         + this.bxjmccpoahmhtfbrhms
         + ",\"event\":\"pose\",\"tick\":"
         + this.bsutzrurtcocubptkxt
         + ",\"item\":\""
         + (this.brngivwwabosyqpzvpj == null ? "unknown" : this.brngivwwabosyqpzvpj)
         + "\",\"frames\":"
         + this.bonljyadwdpwmxntkgd
         + ",\"swingMin\":"
         + this.bxvxuiggajmmdasyzln
         + ",\"swingMax\":"
         + this.bueewfmkerzbbymsmfr
         + ",\"equipMin\":"
         + this.blvxdzwchaskbxczcrj
         + ",\"equipMax\":"
         + this.bjawipjhbbeqqsebwtg
         + "}";
   }

   private void bzwvwvvyszofqthnihh(String var1) {
      if (!this.bcfrhaceimsewmwuilb) {
         int var2 = var1.getBytes(StandardCharsets.UTF_8).length + 1;
         if (this.blatbyxdwcodfczzeju.size() < 126 && this.beijrjcndwkglxalfdi + var2 <= 63488) {
            this.blatbyxdwcodfczzeju.add(var1);
            this.beijrjcndwkglxalfdi += var2;
         } else {
            this.bupjcdexpmkvgzzrtxp("event_limit", this.bsutzrurtcocubptkxt);
         }
      }
   }

   private void blxcrugrrztbyaqkyqh(String var1) {
      int var2 = var1.getBytes(StandardCharsets.UTF_8).length + 1;
      if (this.blatbyxdwcodfczzeju.size() < 128 && this.beijrjcndwkglxalfdi + var2 <= 65536) {
         this.blatbyxdwcodfczzeju.add(var1);
         this.beijrjcndwkglxalfdi += var2;
      }
   }

   private String bkctflqpmnptkckehdv(String var1, int var2, bsqtgabosjesszyvzql.bkctflqpmnptkckehdv var3, int var4, boolean var5) {
      return "{\"trace\":"
         + this.bxjmccpoahmhtfbrhms
         + ",\"event\":\""
         + bxncoqjatpdqxpxgouc(var1, 32)
         + "\",\"tick\":"
         + var2
         + ",\"slot\":"
         + Math.max(-1, Math.min(8, var3.slot))
         + ",\"item\":\""
         + bxncoqjatpdqxpxgouc(var3.item, 96)
         + "\",\"owner\":\""
         + bxncoqjatpdqxpxgouc(var3.owner, 48)
         + "\",\"state\":\""
         + bxncoqjatpdqxpxgouc(var3.state, 48)
         + "\",\"physical\":"
         + var3.physical
         + ",\"physicalKnown\":"
         + var3.physicalKnown
         + ",\"logical\":"
         + var3.logical
         + ",\"use\":"
         + var3.use
         + ",\"grounded\":"
         + var3.grounded
         + ",\"using\":"
         + var3.using
         + ",\"fall\":"
         + batqmzqcbmuzfjtbnmu(var3.fall, 1000000.0)
         + ",\"charge\":"
         + batqmzqcbmuzfjtbnmu(var3.charge, 4.0)
         + (var4 == Integer.MIN_VALUE ? "" : ",\"requested\":" + var4 + ",\"blocked\":" + var5)
         + "}";
   }

   private static double batqmzqcbmuzfjtbnmu(double var0, double var2) {
      return Double.isFinite(var0) ? Math.max(-var2, Math.min(var2, var0)) : 0.0;
   }

   private static String bxncoqjatpdqxpxgouc(String var0, int var1) {
      if (var0 == null) {
         return "unknown";
      } else {
         StringBuilder var2 = new StringBuilder(Math.min(var0.length(), var1));

         for (int var3 = 0; var3 < var0.length() && var2.length() < var1; var3++) {
            char var4 = var0.charAt(var3);
            var2.append(
               (var4 < 'a' || var4 > 'z')
                     && (var4 < 'A' || var4 > 'Z')
                     && (var4 < '0' || var4 > '9')
                     && var4 != '_'
                     && var4 != ':'
                     && var4 != '.'
                     && var4 != '/'
                     && var4 != '-'
                  ? '_'
                  : var4
            );
         }

         return var2.toString();
      }
   }

   public record bkctflqpmnptkckehdv(
      int slot,
      String item,
      String owner,
      String state,
      boolean physical,
      boolean physicalKnown,
      boolean logical,
      boolean use,
      boolean grounded,
      boolean using,
      double fall,
      float charge
   ) {
   }
}
