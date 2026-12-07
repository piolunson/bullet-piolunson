package com.bulletclient.client.util;

import com.bulletclient.client.mixin.ServerboundInteractPacketAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2824;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_310;

public final class bzjtgsqmhfsoakmwffy {
   private static long bpltihnoubvstsqgdfj;
   private static long bxxoodsemrpsenhdmdl;
   private static long bkwsisuwsmawwexdlog;
   private static bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr bhastscptsaluaybrps;
   private static bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv bkamasxpdhovkztfqmu;
   private static final bvndcteukjafoabmecx bzriwhrnrvhvystlayu = new bvndcteukjafoabmecx();
   private static bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr bhvralsdxonwknfvdgt;
   private static long bwxlfqhuyddgfgatanv;

   private bzjtgsqmhfsoakmwffy() {
   }

   public static synchronized boolean bvpbavapeyrjuwbhusa() {
      class_310 var0 = class_310.method_1551();
      if (bhastscptsaluaybrps != null && !bkctflqpmnptkckehdv(bhastscptsaluaybrps)) {
         bhastscptsaluaybrps = null;
      }

      return var0 != null
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.method_1562() != null
         && bhastscptsaluaybrps == null
         && var0.field_1724.field_7512 == var0.field_1724.field_7498
         && bzriwhrnrvhvystlayu.bhchzcpptyvoksmewkr(var0.field_1687, var0.method_1562().method_48296());
   }

   public static synchronized boolean bkctflqpmnptkckehdv(Object var0, bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var1) {
      return var1 != null
         && bhvralsdxonwknfvdgt != null
         && bhvralsdxonwknfvdgt.owner() == var0
         && bhvralsdxonwknfvdgt.ticket().equals(var1)
         && bkctflqpmnptkckehdv(bhvralsdxonwknfvdgt);
   }

   public static synchronized boolean bkctflqpmnptkckehdv(Object var0, String var1) {
      return bhastscptsaluaybrps != null
         && bhvralsdxonwknfvdgt == bhastscptsaluaybrps
         && bhastscptsaluaybrps.ticket().source().equals(var1)
         && bkctflqpmnptkckehdv(var0, bhastscptsaluaybrps.ticket());
   }

   public static synchronized boolean benumylyzzmtucdkghr(Object var0, bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var1) {
      if (bhastscptsaluaybrps != null
         && bhastscptsaluaybrps.owner() == var0
         && bhastscptsaluaybrps.ticket().equals(var1)
         && bkctflqpmnptkckehdv(bhastscptsaluaybrps)
         && !bhastscptsaluaybrps.emitted()
         && bhvralsdxonwknfvdgt != bhastscptsaluaybrps) {
         bhastscptsaluaybrps = null;
         return true;
      } else {
         return false;
      }
   }

   public static synchronized boolean bfxqezogxjgsojjjzvw(Object var0, bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var1) {
      return bkctflqpmnptkckehdv(var0, var1) && bwxlfqhuyddgfgatanv == var1.request();
   }

   public static synchronized void bssjifcbliuubueddkh(Object var0, Object var1) {
      if (bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg() && var1 instanceof class_2886 var2) {
         bfagnvyzusedcvvwpho.bvvjsfohvxmiundfxqx(var0, var2.method_12551().ordinal(), var2.method_42081());
      }

      if (bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg() && var1 instanceof class_2885 var4) {
         bfagnvyzusedcvvwpho.bkctflqpmnptkckehdv(
            var0, var4.method_12543().method_17777().method_10063(), var4.method_12543().method_17780().ordinal(), var4.method_42080()
         );
      }

      if (bjjgvjuycdfylyejgkz.bmavouzbqhuahgghffg()
         && bhastscptsaluaybrps != null
         && bkctflqpmnptkckehdv(bhastscptsaluaybrps)
         && !bhastscptsaluaybrps.emitted()
         && bhastscptsaluaybrps.connection() == var0
         && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(bhastscptsaluaybrps.owner())
         && bkctflqpmnptkckehdv(bhastscptsaluaybrps, var1)) {
         bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr var5 = new bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(
            bhastscptsaluaybrps.owner(),
            bhastscptsaluaybrps.player(),
            bhastscptsaluaybrps.world(),
            bhastscptsaluaybrps.connection(),
            bhastscptsaluaybrps.ticket(),
            bhastscptsaluaybrps.armedAt(),
            System.nanoTime(),
            true
         );
         if (var1 instanceof class_2885 var3) {
            bzriwhrnrvhvystlayu.benumylyzzmtucdkghr(var5.world(), var0, var5.ticket().request(), var3.method_42080());
         }

         bhvralsdxonwknfvdgt = var5;
         bhastscptsaluaybrps = var5;
      }
   }

   private static boolean bkctflqpmnptkckehdv(bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr var0, Object var1) {
      String var2 = var0.ticket().source();
      if (var1 instanceof class_2885 var5) {
         String var4 = Long.toString(var5.method_12543().method_17777().method_10063());
         return var2.equals("supply:" + var4) || var2.equals("build:" + var4);
      } else {
         return var1 instanceof class_2824 var3 && var2.equals("cart:" + ((ServerboundInteractPacketAccessor)var3).bullet$getEntityId());
      }
   }

   public static synchronized void bkctflqpmnptkckehdv(Object var0, Object var1, int var2) {
      bfagnvyzusedcvvwpho.brtrqdjaojhkiehriqq(var0, var1, var2);
      long var3 = bzriwhrnrvhvystlayu.bgwhwihbukxgcmfkmlw(var0, var1, var2);
      if (var3 != 0L) {
         bwxlfqhuyddgfgatanv = var3;
      }
   }

   public static synchronized bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx benumylyzzmtucdkghr(Object var0, String var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 == null
         || !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(var0)
         || var1 == null
         || var1.isBlank()
         || var2 == null
         || var2.field_1724 == null
         || var2.field_1687 == null
         || var2.method_1562() == null) {
         throw new IllegalStateException("A live build context is required before opening supplies");
      } else if (!bvpbavapeyrjuwbhusa()) {
         throw new IllegalStateException("Waiting for the previous native container response");
      } else {
         bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var3 = new bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(++bpltihnoubvstsqgdfj, var1, bxxoodsemrpsenhdmdl);
         bhastscptsaluaybrps = new bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr(
            var0, var2.field_1724, var2.field_1687, var2.method_1562().method_48296(), var3, System.nanoTime(), 0L, false
         );
         bkamasxpdhovkztfqmu = null;
         return var3;
      }
   }

   public static synchronized void bvgzgwrclrwtmyyzdmz(Object var0, int var1) {
      if (bsxpjigvdpogcwoeawd(var0)) {
         long var2 = ++bxxoodsemrpsenhdmdl;
         if (var1 > 0
            && bhastscptsaluaybrps != null
            && bkctflqpmnptkckehdv(bhastscptsaluaybrps)
            && bhastscptsaluaybrps.emitted()
            && bhvralsdxonwknfvdgt == bhastscptsaluaybrps
            && class_310.method_1551().field_1724.field_7512.field_7763 == var1
            && System.nanoTime() - bhastscptsaluaybrps.submittedAt() <= 5000000000L) {
            bkamasxpdhovkztfqmu = new bzjtgsqmhfsoakmwffy.bkctflqpmnptkckehdv(bhastscptsaluaybrps, var2, var1);
            bhastscptsaluaybrps = null;
         } else {
            bkamasxpdhovkztfqmu = null;
            if (bhastscptsaluaybrps != null && !bkctflqpmnptkckehdv(bhastscptsaluaybrps)) {
               bhastscptsaluaybrps = null;
            }
         }
      }
   }

   public static synchronized void benumylyzzmtucdkghr(Object var0, int var1, int var2, List<class_1799> var3, class_1799 var4) {
      if (bsxpjigvdpogcwoeawd(var0) && bvyqvzzkmkcvmcmkapj(var1) && var3 != null && !var3.isEmpty() && var3.size() <= 256 && var4 != null) {
         bkamasxpdhovkztfqmu.bbqqvgololijzdgxfle = bylqppvrivjcegolaag(var3);
         bkamasxpdhovkztfqmu.bgkmypabijylhaydbkk = var4.method_7972();
         bkamasxpdhovkztfqmu.bfahmblwrwcucspxcfp = var2;
         bkamasxpdhovkztfqmu.bkpmqvqobpxxwrfdxes = bkamasxpdhovkztfqmu.revision = ++bkwsisuwsmawwexdlog;
      }
   }

   public static synchronized void bkctflqpmnptkckehdv(Object var0, int var1, int var2, int var3) {
      if (bsxpjigvdpogcwoeawd(var0) && bvyqvzzkmkcvmcmkapj(var1) && var2 >= 0 && var2 < 64) {
         bkamasxpdhovkztfqmu.bwzmecxyfmxcjicvpjw.put(var2, var3);
         bkamasxpdhovkztfqmu.revision = ++bkwsisuwsmawwexdlog;
      }
   }

   public static synchronized void benumylyzzmtucdkghr(Object var0, int var1, int var2, int var3, class_1799 var4) {
      if (bsxpjigvdpogcwoeawd(var0) && bvyqvzzkmkcvmcmkapj(var1) && var3 >= 0 && var3 < bkamasxpdhovkztfqmu.bbqqvgololijzdgxfle.size() && var4 != null) {
         ArrayList var5 = new ArrayList(bkamasxpdhovkztfqmu.bbqqvgololijzdgxfle);
         var5.set(var3, var4.method_7972());
         bkamasxpdhovkztfqmu.bbqqvgololijzdgxfle = List.copyOf(var5);
         bkamasxpdhovkztfqmu.bfahmblwrwcucspxcfp = var2;
         bkamasxpdhovkztfqmu.revision = ++bkwsisuwsmawwexdlog;
      }
   }

   public static synchronized void benumylyzzmtucdkghr(Object var0, class_1799 var1) {
      if (bsxpjigvdpogcwoeawd(var0) && bkamasxpdhovkztfqmu != null && bvyqvzzkmkcvmcmkapj(bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil) && var1 != null) {
         bkamasxpdhovkztfqmu.bgkmypabijylhaydbkk = var1.method_7972();
         bkamasxpdhovkztfqmu.revision = ++bkwsisuwsmawwexdlog;
      }
   }

   public static synchronized void bfxqezogxjgsojjjzvw(Object var0, int var1, class_1799 var2) {
      if (bsxpjigvdpogcwoeawd(var0)
         && bkamasxpdhovkztfqmu != null
         && bvyqvzzkmkcvmcmkapj(bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil)
         && var2 != null
         && bkamasxpdhovkztfqmu.bkpmqvqobpxxwrfdxes != 0L) {
         class_310 var3 = class_310.method_1551();
         class_1703 var4 = var3.field_1724.field_7512;

         for (int var5 = 0; var5 < var4.field_7761.size(); var5++) {
            class_1735 var6 = (class_1735)var4.field_7761.get(var5);
            if (var6.field_7871 == var3.field_1724.method_31548() && var6.method_34266() == var1) {
               benumylyzzmtucdkghr(var0, bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil, bkamasxpdhovkztfqmu.bfahmblwrwcucspxcfp, var5, var2);
            }
         }
      }
   }

   public static synchronized boolean bvvjsfohvxmiundfxqx(Object var0, bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var1) {
      return var1 != null
         && bkamasxpdhovkztfqmu != null
         && bkamasxpdhovkztfqmu.brocppilydscomotgaz.owner() == var0
         && bkamasxpdhovkztfqmu.brocppilydscomotgaz.ticket().equals(var1)
         && bkctflqpmnptkckehdv(bkamasxpdhovkztfqmu.brocppilydscomotgaz)
         && bkamasxpdhovkztfqmu.bkkeryahbwillpnsbbc > var1.afterEpoch()
         && class_310.method_1551().field_1724.field_7512.field_7763 == bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil;
   }

   public static synchronized bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw bsxubcxqdnuuobulofm(Object var0, bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var1) {
      if (var1 != null
         && bkamasxpdhovkztfqmu != null
         && bkamasxpdhovkztfqmu.brocppilydscomotgaz.owner() == var0
         && bkamasxpdhovkztfqmu.brocppilydscomotgaz.ticket().equals(var1)
         && bkctflqpmnptkckehdv(bkamasxpdhovkztfqmu.brocppilydscomotgaz)
         && bkamasxpdhovkztfqmu.bkkeryahbwillpnsbbc > var1.afterEpoch()
         && bkamasxpdhovkztfqmu.bkpmqvqobpxxwrfdxes != 0L) {
         class_310 var2 = class_310.method_1551();
         return var2.field_1724.field_7512.field_7763 != bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil
            ? null
            : new bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw(
               var1,
               bkamasxpdhovkztfqmu.bkkeryahbwillpnsbbc,
               bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil,
               bkamasxpdhovkztfqmu.bkpmqvqobpxxwrfdxes,
               bkamasxpdhovkztfqmu.revision,
               bkamasxpdhovkztfqmu.bfahmblwrwcucspxcfp,
               bkamasxpdhovkztfqmu.bbqqvgololijzdgxfle,
               bkamasxpdhovkztfqmu.bgkmypabijylhaydbkk,
               bkamasxpdhovkztfqmu.bwzmecxyfmxcjicvpjw
            );
      } else {
         return null;
      }
   }

   public static synchronized void bxqegnymqbwnrqvpjqo(Object var0) {
      if (bhastscptsaluaybrps != null && bhastscptsaluaybrps.owner() == var0) {
         bhastscptsaluaybrps = null;
      }

      if (bkamasxpdhovkztfqmu != null && bkamasxpdhovkztfqmu.brocppilydscomotgaz.owner() == var0) {
         bkamasxpdhovkztfqmu = null;
      }
   }

   private static boolean bvyqvzzkmkcvmcmkapj(int var0) {
      return bkamasxpdhovkztfqmu != null
         && var0 == bkamasxpdhovkztfqmu.bevkgbjluzzzveebpil
         && bkctflqpmnptkckehdv(bkamasxpdhovkztfqmu.brocppilydscomotgaz)
         && class_310.method_1551().field_1724.field_7512.field_7763 == var0;
   }

   private static boolean bsxpjigvdpogcwoeawd(Object var0) {
      class_310 var1 = class_310.method_1551();
      return var1 != null && var1.method_1562() != null && var1.method_1562() == var0;
   }

   private static boolean bkctflqpmnptkckehdv(bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr var0) {
      class_310 var1 = class_310.method_1551();
      return var1 != null
         && var1.field_1724 == var0.player()
         && var1.field_1687 == var0.world()
         && var1.method_1562() != null
         && var1.method_1562().method_48296() == var0.connection();
   }

   private static List<class_1799> bylqppvrivjcegolaag(List<class_1799> var0) {
      ArrayList var1 = new ArrayList(var0.size());

      for (class_1799 var3 : var0) {
         var1.add(var3.method_7972());
      }

      return List.copyOf(var1);
   }

   private record benumylyzzmtucdkghr(
      Object owner,
      Object player,
      Object world,
      Object connection,
      bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx ticket,
      long armedAt,
      long submittedAt,
      boolean emitted
   ) {
   }

   public record bfxqezogxjgsojjjzvw(
      bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx ticket,
      long epoch,
      int containerId,
      long contentRevision,
      long revision,
      int stateId,
      List<class_1799> slots,
      class_1799 carried,
      Map<Integer, Integer> data
   ) {
      public bfxqezogxjgsojjjzvw(
         bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx ticket,
         long epoch,
         int containerId,
         long contentRevision,
         long revision,
         int stateId,
         List<class_1799> slots,
         class_1799 carried,
         Map<Integer, Integer> data
      ) {
         slots = bzjtgsqmhfsoakmwffy.bylqppvrivjcegolaag(slots);
         carried = carried.method_7972();
         data = Map.copyOf(data);
         this.ticket = ticket;
         this.epoch = epoch;
         this.containerId = containerId;
         this.contentRevision = contentRevision;
         this.revision = revision;
         this.stateId = stateId;
         this.slots = slots;
         this.carried = carried;
         this.data = data;
      }

      public boolean crafterDataComplete() {
         for (int var1 = 0; var1 < 10; var1++) {
            if (!this.data.containsKey(var1)) {
               return false;
            }
         }

         return true;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      final bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr brocppilydscomotgaz;
      final long bkkeryahbwillpnsbbc;
      final int bevkgbjluzzzveebpil;
      final Map<Integer, Integer> bwzmecxyfmxcjicvpjw = new HashMap();
      List<class_1799> bbqqvgololijzdgxfle = List.of();
      class_1799 bgkmypabijylhaydbkk = class_1799.field_8037;
      long bkpmqvqobpxxwrfdxes;
      long revision;
      int bfahmblwrwcucspxcfp;

      bkctflqpmnptkckehdv(bzjtgsqmhfsoakmwffy.benumylyzzmtucdkghr var1, long var2, int var4) {
         this.brocppilydscomotgaz = var1;
         this.bkkeryahbwillpnsbbc = var2;
         this.bevkgbjluzzzveebpil = var4;
      }
   }

   public record bvvjsfohvxmiundfxqx(long request, String source, long afterEpoch) {
   }
}
