package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class bvaostvfijgvljikbyh {
   public static final int bvrpjljwuulbertijtc = 3;
   public static final int bqueqynawyfsgnoitpb = 12;
   public static final int bpdnpzymycjkwnngigi = 4;
   public static final int bhqdaruclomsowsxiyn = 256;
   public static final int bxcuqxmctgvlifhjbsr = 128;
   private final Map<bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw, bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx> bbvwjnuzrgxrojjafjb = new LinkedHashMap();
   private Object bqvfnbleutdmpguxhqn;
   private Object bssjifcbliuubueddkh;
   private Object brtrqdjaojhkiehriqq;
   private bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw bcmognlqobazefwcpqk;
   private int bawdzwigozxcqfquvee;
   private int bwxanwvromgrlqmhcuv;
   private int bdkcyvtfndylczspiqg;

   public static bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(
      bvaostvfijgvljikbyh.bsxubcxqdnuuobulofm var0, bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw var1
   ) {
      if (var1.y() > var0.minY() && var1.y() + 1L < var0.bttqquscpdvdungcqpv()) {
         if (!var0.bsnsgoscledcgljnroo(var1.x(), var1.z())
            || !var0.bsnsgoscledcgljnroo(var1.x() - 1, var1.z())
            || !var0.bsnsgoscledcgljnroo(var1.x() + 1, var1.z())
            || !var0.bsnsgoscledcgljnroo(var1.x(), var1.z() - 1)
            || !var0.bsnsgoscledcgljnroo(var1.x(), var1.z() + 1)) {
            return null;
         } else if (var0.bmxhdmsyyewusypwexs(var1.x(), var1.y(), var1.z()) == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.AIR
            && var0.bmxhdmsyyewusypwexs(var1.x(), var1.y() + 1, var1.z()) == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.AIR) {
            bvaostvfijgvljikbyh.bkctflqpmnptkckehdv var2 = var0.bmxhdmsyyewusypwexs(var1.x(), var1.y() - 1, var1.z());
            bvaostvfijgvljikbyh.bkctflqpmnptkckehdv var3 = var0.bmxhdmsyyewusypwexs(var1.x() - 1, var1.y(), var1.z());
            bvaostvfijgvljikbyh.bkctflqpmnptkckehdv var4 = var0.bmxhdmsyyewusypwexs(var1.x() + 1, var1.y(), var1.z());
            bvaostvfijgvljikbyh.bkctflqpmnptkckehdv var5 = var0.bmxhdmsyyewusypwexs(var1.x(), var1.y(), var1.z() - 1);
            bvaostvfijgvljikbyh.bkctflqpmnptkckehdv var6 = var0.bmxhdmsyyewusypwexs(var1.x(), var1.y(), var1.z() + 1);
            if (bkctflqpmnptkckehdv(var2) && bkctflqpmnptkckehdv(var3) && bkctflqpmnptkckehdv(var4) && bkctflqpmnptkckehdv(var5) && bkctflqpmnptkckehdv(var6)) {
               return var2 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK
                     && var3 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK
                     && var4 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK
                     && var5 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK
                     && var6 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK
                  ? bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx.BEDROCK
                  : bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx.OBSIDIAN;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bvaostvfijgvljikbyh.bkctflqpmnptkckehdv var0) {
      return var0 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.BEDROCK || var0 == bvaostvfijgvljikbyh.bkctflqpmnptkckehdv.OBSIDIAN;
   }

   public boolean bvgzgwrclrwtmyyzdmz(Object var1, Object var2, Object var3) {
      return var1 != null
         && var2 != null
         && var3 != null
         && this.bqvfnbleutdmpguxhqn == var1
         && this.bssjifcbliuubueddkh == var2
         && this.brtrqdjaojhkiehriqq == var3;
   }

   public boolean bssjifcbliuubueddkh(Object var1, Object var2, Object var3) {
      if (!this.bvgzgwrclrwtmyyzdmz(var1, var2, var3)) {
         this.bobwzwehhhdsnmvhjhg();
         if (var1 == null || var2 == null || var3 == null) {
            return false;
         }

         this.bqvfnbleutdmpguxhqn = var1;
         this.bssjifcbliuubueddkh = var2;
         this.brtrqdjaojhkiehriqq = var3;
      }

      return true;
   }

   public void bobwzwehhhdsnmvhjhg() {
      this.bbvwjnuzrgxrojjafjb.clear();
      this.bqvfnbleutdmpguxhqn = null;
      this.bssjifcbliuubueddkh = null;
      this.brtrqdjaojhkiehriqq = null;
      this.bcmognlqobazefwcpqk = null;
      this.bawdzwigozxcqfquvee = 0;
      this.bwxanwvromgrlqmhcuv = 0;
      this.bdkcyvtfndylczspiqg = 0;
   }

   public int bkctflqpmnptkckehdv(bvaostvfijgvljikbyh.bsxubcxqdnuuobulofm var1, int var2, int var3, int var4, int var5, int var6) {
      var5 = brfggrxufttcbfhfqev(var5);
      var6 = Math.max(0, Math.min(256, var6));
      if (this.bwxanwvromgrlqmhcuv != var5) {
         this.bbvwjnuzrgxrojjafjb.clear();
         this.bcmognlqobazefwcpqk = null;
         this.bdkcyvtfndylczspiqg = 0;
         this.bwxanwvromgrlqmhcuv = var5;
      }

      this.btktsyzjpevueiiqpxe(var2, var3, var4, var5);
      if (this.bcmognlqobazefwcpqk == null
         || this.bdkcyvtfndylczspiqg >= bwyxqucrouvbvtureoc(this.bawdzwigozxcqfquvee)
         || Math.abs((long)var2 - this.bcmognlqobazefwcpqk.x()) > var5 + this.bawdzwigozxcqfquvee
         || Math.abs((long)var4 - this.bcmognlqobazefwcpqk.z()) > var5 + this.bawdzwigozxcqfquvee
         || Math.abs((long)var3 - this.bcmognlqobazefwcpqk.y()) > 8L) {
         this.bcmognlqobazefwcpqk = new bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw(var2, var3, var4);
         this.bawdzwigozxcqfquvee = var5;
         this.bdkcyvtfndylczspiqg = 0;
      }

      int var7 = 0;
      int var8 = 2 * this.bawdzwigozxcqfquvee + 1;
      int var9 = bwyxqucrouvbvtureoc(this.bawdzwigozxcqfquvee);

      while (var7 < var6 && this.bdkcyvtfndylczspiqg < var9) {
         int var10 = this.bdkcyvtfndylczspiqg++;
         var7++;
         int var11 = this.bcmognlqobazefwcpqk.x() + var10 % var8 - this.bawdzwigozxcqfquvee;
         int var12 = this.bcmognlqobazefwcpqk.z() + var10 / var8 % var8 - this.bawdzwigozxcqfquvee;
         int var13 = this.bcmognlqobazefwcpqk.y() + var10 / (var8 * var8) - 4;
         bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw var14 = new bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw(var11, var13, var12);
         if (bkctflqpmnptkckehdv(var14, var2, var3, var4, var5)) {
            bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx var15 = bkctflqpmnptkckehdv(var1, var14);
            if (var15 == null) {
               this.bbvwjnuzrgxrojjafjb.remove(var14);
            } else {
               this.bbvwjnuzrgxrojjafjb.put(var14, var15);
               if (this.bbvwjnuzrgxrojjafjb.size() > 128) {
                  this.bbvwjnuzrgxrojjafjb.remove(this.bbvwjnuzrgxrojjafjb.keySet().iterator().next());
               }
            }
         }
      }

      return var7;
   }

   public List<bvaostvfijgvljikbyh.benumylyzzmtucdkghr> bkctflqpmnptkckehdv(
      bvaostvfijgvljikbyh.bsxubcxqdnuuobulofm var1, int var2, int var3, int var4, int var5
   ) {
      var5 = brfggrxufttcbfhfqev(var5);
      ArrayList var6 = new ArrayList(this.bbvwjnuzrgxrojjafjb.size());
      Iterator var7 = this.bbvwjnuzrgxrojjafjb.entrySet().iterator();

      while (var7.hasNext()) {
         Entry var8 = (Entry)var7.next();
         bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw var9 = (bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw)var8.getKey();
         bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx var10 = bkctflqpmnptkckehdv(var9, var2, var3, var4, var5) ? bkctflqpmnptkckehdv(var1, var9) : null;
         if (var10 == null) {
            var7.remove();
         } else {
            var8.setValue(var10);
            var6.add(new bvaostvfijgvljikbyh.benumylyzzmtucdkghr(var9, var10));
         }
      }

      return List.copyOf(var6);
   }

   public int bafaubpzhyzjuwaywsp() {
      return this.bbvwjnuzrgxrojjafjb.size();
   }

   public int bspepnotpvvtfiipdow() {
      return this.bdkcyvtfndylczspiqg;
   }

   private void btktsyzjpevueiiqpxe(int var1, int var2, int var3, int var4) {
      this.bbvwjnuzrgxrojjafjb.keySet().removeIf(var4x -> !bkctflqpmnptkckehdv(var4x, var1, var2, var3, var4));
   }

   private static boolean bkctflqpmnptkckehdv(bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw var0, int var1, int var2, int var3, int var4) {
      long var5 = (long)var0.x() - var1;
      long var7 = (long)var0.z() - var3;
      return Math.abs(var5) <= var4 && Math.abs(var7) <= var4 && var5 * var5 + var7 * var7 <= (long)var4 * var4 && Math.abs((long)var0.y() - var2) <= 4L;
   }

   private static int brfggrxufttcbfhfqev(int var0) {
      return Math.max(3, Math.min(12, var0));
   }

   private static int bwyxqucrouvbvtureoc(int var0) {
      return (2 * var0 + 1) * (2 * var0 + 1) * 9;
   }

   public record benumylyzzmtucdkghr(bvaostvfijgvljikbyh.bfxqezogxjgsojjjzvw position, bvaostvfijgvljikbyh.bvvjsfohvxmiundfxqx safety) {
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int z) {
   }

   public static enum bkctflqpmnptkckehdv {
      AIR,
      BEDROCK,
      OBSIDIAN,
      OTHER;
   }

   public interface bsxubcxqdnuuobulofm {
      boolean bsnsgoscledcgljnroo(int var1, int var2);

      bvaostvfijgvljikbyh.bkctflqpmnptkckehdv bmxhdmsyyewusypwexs(int var1, int var2, int var3);

      int minY();

      int bttqquscpdvdungcqpv();
   }

   public static enum bvvjsfohvxmiundfxqx {
      BEDROCK,
      OBSIDIAN;
   }
}
