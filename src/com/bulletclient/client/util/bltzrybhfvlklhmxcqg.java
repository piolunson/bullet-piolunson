package com.bulletclient.client.util;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2627;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3708;
import net.minecraft.class_3719;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_638;

public final class bltzrybhfvlklhmxcqg {
   private final bplvcsrhljnbrdcrqen bqvdkrclnfrlamkvtcq = new bplvcsrhljnbrdcrqen();
   private final bjwwbevxigxfpogrjnv bnjvopogabkedjbldex = new bjwwbevxigxfpogrjnv();
   private final Path bgxnhdljpqatwnfhhyo = FabricLoader.getInstance().getConfigDir().resolve("bclient").resolve("stash-finder").resolve("sightings.tsv");
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private String label;
   private bjwwbevxigxfpogrjnv.bkctflqpmnptkckehdv bfkvjnddtcplgrsnedp;
   private long bjczuuharkjhqbqtbov;
   private long bglyhwvrivbbxhhtodd;
   private boolean btvrwoatcobuqfvjbvg;
   private boolean bhdgvqetsdzqplrfmnx;
   private boolean byeukgstjarhbhuphqn;
   private int visible;

   public void bobwzwehhhdsnmvhjhg() {
      this.bnugayxdmraxexqdpoh();
      this.bqvdkrclnfrlamkvtcq.bobwzwehhhdsnmvhjhg();
      this.bqvfnbleutdmpguxhqn = this.brtrqdjaojhkiehriqq = this.bssjifcbliuubueddkh = null;
      this.label = null;
      this.bfkvjnddtcplgrsnedp = null;
      this.bjczuuharkjhqbqtbov = this.bglyhwvrivbbxhhtodd = 0L;
      this.visible = 0;
   }

   private bltzrybhfvlklhmxcqg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_310 var1, int var2, String var3) {
      if (var1 != null && var1.field_1687 != null && var1.field_1724 != null && var1.method_1562() != null) {
         if (this.bqvfnbleutdmpguxhqn != var1.field_1687
            || this.brtrqdjaojhkiehriqq != var1.field_1724
            || this.bssjifcbliuubueddkh != var1.method_1562()
            || !var3.equals(this.label)) {
            this.bobwzwehhhdsnmvhjhg();
            this.bqvfnbleutdmpguxhqn = var1.field_1687;
            this.brtrqdjaojhkiehriqq = var1.field_1724;
            this.bssjifcbliuubueddkh = var1.method_1562();
            this.label = var3;
            String var4 = var1.method_1558() != null
               ? var1.method_1558().field_3761
               : "singleplayer:" + (var1.method_1576() == null ? "unknown" : var1.method_1576().method_27728().method_150());
            this.bfkvjnddtcplgrsnedp = new bjwwbevxigxfpogrjnv.bkctflqpmnptkckehdv(
               bjwwbevxigxfpogrjnv.bjabjsvpifxsuivbkzq(var4.trim().toLowerCase(Locale.ROOT)),
               bjwwbevxigxfpogrjnv.bjabjsvpifxsuivbkzq(var3),
               var1.field_1687.method_27983().method_29177().toString()
            );
         }

         if (!this.btvrwoatcobuqfvjbvg) {
            this.btvrwoatcobuqfvjbvg = true;

            try {
               this.bnjvopogabkedjbldex.bzujzkwqutjsgvveokp(this.bgxnhdljpqatwnfhhyo);
            } catch (IOException var5) {
               this.byeukgstjarhbhuphqn = true;
               bfxqezogxjgsojjjzvw(var1, "Could not load local stash history");
            }
         }

         return new bltzrybhfvlklhmxcqg.bkctflqpmnptkckehdv(var1, var2);
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return null;
      }
   }

   public void bkctflqpmnptkckehdv(class_310 var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, String var9) {
      bltzrybhfvlklhmxcqg.bkctflqpmnptkckehdv var10 = this.bkctflqpmnptkckehdv(var1, var2, var9);
      if (var10 != null) {
         bxwlybysczeylusiyzo.initialize();
         this.bqvdkrclnfrlamkvtcq
            .bkctflqpmnptkckehdv(var10, var1.field_1724.method_31477() >> 4, var1.field_1724.method_31479() >> 4, var2, var3, var4, var5, var6);
         List var11 = this.bqvdkrclnfrlamkvtcq.bkctflqpmnptkckehdv(var10, var3, var4, var7);
         this.visible = var11.size();
         long var12 = var1.field_1687.method_75260();

         for (bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw var15 : var11) {
            long var16 = this.bnjvopogabkedjbldex.bkdofoiebojynzflwtr();
            if (this.bnjvopogabkedjbldex.bkctflqpmnptkckehdv(this.bfkvjnddtcplgrsnedp, var15, var3, System.currentTimeMillis())) {
               this.bhdgvqetsdzqplrfmnx = true;
               if (var8 && var12 >= this.bjczuuharkjhqbqtbov) {
                  bfxqezogxjgsojjjzvw(
                     var1, "Received storage group: " + var15.members().size() + " containers at " + var15.minX() + ", " + var15.minY() + ", " + var15.minZ()
                  );
                  this.bjczuuharkjhqbqtbov = var12 + 100L;
               }
            }

            if (this.bnjvopogabkedjbldex.bkdofoiebojynzflwtr() != var16) {
               this.bhdgvqetsdzqplrfmnx = true;
            }
         }

         if (this.bhdgvqetsdzqplrfmnx && var12 >= this.bglyhwvrivbbxhhtodd) {
            this.bnugayxdmraxexqdpoh();
            this.bglyhwvrivbbxhhtodd = var12 + 200L;
         }
      }
   }

   public void bkctflqpmnptkckehdv(
      class_310 var1, class_4587 var2, class_4597 var3, int var4, int var5, int var6, int var7, int var8, float var9, boolean var10, String var11
   ) {
      bltzrybhfvlklhmxcqg.bkctflqpmnptkckehdv var12 = this.bkctflqpmnptkckehdv(var1, var4, var11);
      if (var12 != null && var2 != null && var3 != null) {
         List var13 = this.bqvdkrclnfrlamkvtcq.bkctflqpmnptkckehdv(var12, var5, var6, var7);
         this.visible = var13.size();
         boolean var14 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
         boolean var15 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();

         try {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var10);
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);

            for (bplvcsrhljnbrdcrqen.bfxqezogxjgsojjjzvw var17 : var13) {
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var2,
                  var3,
                  new class_238(var17.minX() - 0.02, var17.minY() - 0.02, var17.minZ() - 0.02, var17.maxX() + 0.02, var17.maxY() + 0.02, var17.maxZ() + 0.02),
                  var8,
                  var9
               );
            }
         } finally {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var14);
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var15);
         }
      }
   }

   private void bnugayxdmraxexqdpoh() {
      if (this.bhdgvqetsdzqplrfmnx && !this.byeukgstjarhbhuphqn) {
         try {
            this.bnjvopogabkedjbldex.bimobfjadcpavqmkrgb(this.bgxnhdljpqatwnfhhyo);
            this.bhdgvqetsdzqplrfmnx = false;
         } catch (IOException var2) {
            this.byeukgstjarhbhuphqn = true;
            bfxqezogxjgsojjjzvw(class_310.method_1551(), "Could not save local stash history");
         }
      }
   }

   private static void bfxqezogxjgsojjjzvw(class_310 var0, String var1) {
      if (var0 != null && var0.field_1724 != null) {
         var0.field_1724.method_7353(class_2561.method_43470("[StashFinder] " + var1), false);
      }
   }

   public String status() {
      return this.visible
         + " live groups; "
         + this.bnjvopogabkedjbldex.bgqtryiycsrotboqiyi().size()
         + " saved sightings"
         + (this.bqvdkrclnfrlamkvtcq.limited() ? "; scan limit reached" : "")
         + (this.byeukgstjarhbhuphqn ? "; history unavailable" : "");
   }

   private static boolean bfxqezogxjgsojjjzvw(class_2586 var0) {
      return var0 instanceof class_2595 || var0 instanceof class_3719 || var0 instanceof class_2627;
   }

   private static final class bkctflqpmnptkckehdv implements bplvcsrhljnbrdcrqen.bvvjsfohvxmiundfxqx {
      final class_638 bfrbbuiqhoyvqkmunfw;
      final Object btscvrzhihwtmuissmx;
      final Object bkjsjlzfeylgbzbcxwx;
      final Set<Long> baifytnwzxdicegjgcq;
      final Map<Long, class_2818> bygwusvdfyfrbmejsdr = new HashMap();

      bkctflqpmnptkckehdv(class_310 var1, int var2) {
         this.bfrbbuiqhoyvqkmunfw = var1.field_1687;
         this.btscvrzhihwtmuissmx = var1.field_1724;
         this.bkjsjlzfeylgbzbcxwx = var1.method_1562();
         this.baifytnwzxdicegjgcq = new HashSet(
            bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv(
               bxwlybysczeylusiyzo.botfyukitwjxupepajb(this.bfrbbuiqhoyvqkmunfw),
               var1.field_1724.method_31477() >> 4,
               var1.field_1724.method_31479() >> 4,
               var2
            )
         );
      }

      @Override
      public Object world() {
         return this.bfrbbuiqhoyvqkmunfw;
      }

      @Override
      public Object player() {
         return this.btscvrzhihwtmuissmx;
      }

      @Override
      public Object connection() {
         return this.bkjsjlzfeylgbzbcxwx;
      }

      @Override
      public Set<Long> bagpzunnytrytsxhbjc() {
         return this.baifytnwzxdicegjgcq;
      }

      private class_2818 bdleevxvshvexibubff(long var1) {
         if (!this.baifytnwzxdicegjgcq.contains(var1)) {
            return null;
         } else {
            if (!this.bygwusvdfyfrbmejsdr.containsKey(var1)) {
               this.bygwusvdfyfrbmejsdr
                  .put(
                     var1,
                     this.bfrbbuiqhoyvqkmunfw
                        .method_2935()
                        .method_2857(
                           bqwldmlztkweodsmmvg.buugagngkenshvqmngx(var1), bqwldmlztkweodsmmvg.bngkmnybykltjerwmep(var1), class_2806.field_12803, false
                        )
                  );
            }

            return (class_2818)this.bygwusvdfyfrbmejsdr.get(var1);
         }
      }

      @Override
      public bplvcsrhljnbrdcrqen.benumylyzzmtucdkghr bqwldmlztkweodsmmvg(long var1) {
         final class_2818 var3 = this.bdleevxvshvexibubff(var1);
         return var3 == null ? null : new bplvcsrhljnbrdcrqen.benumylyzzmtucdkghr() {
            @Override
            public Object identity() {
               return var3;
            }

            @Override
            public Iterator<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm> bjgpiuyxzfxfoicnnsy() {
               final Iterator var1x = var3.method_12214().values().iterator();
               return new Iterator<bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm>() {
                  public boolean hasNext() {
                     return var1.hasNext();
                  }

                  public bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm bsurgomfizoeapuuanf() {
                     class_2586 var1xx = (class_2586)var1.next();
                     if (!bltzrybhfvlklhmxcqg.bfxqezogxjgsojjjzvw(var1xx)) {
                        return null;
                     } else {
                        class_2338 var2 = var1xx.method_11016();
                        return new bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm(var2.method_10263(), var2.method_10264(), var2.method_10260(), var3);
                     }
                  }
               };
            }
         };
      }

      @Override
      public boolean bkctflqpmnptkckehdv(bplvcsrhljnbrdcrqen.bsxubcxqdnuuobulofm var1) {
         class_2818 var2 = this.bdleevxvshvexibubff(bqwldmlztkweodsmmvg.bhchzcpptyvoksmewkr(var1.x() >> 4, var1.z() >> 4));
         if (var2 != null && var2 == var1.chunkIdentity()) {
            class_2338 var3 = new class_2338(var1.x(), var1.y(), var1.z());
            class_2586 var4 = (class_2586)var2.method_12214().get(var3);
            class_2248 var5 = var2.method_8320(var3).method_26204();
            return bltzrybhfvlklhmxcqg.bfxqezogxjgsojjjzvw(var4)
               && (var5 instanceof class_2281 || var5 instanceof class_3708 || var5 instanceof class_2480)
               && var4.method_11010().method_26204() == var5;
         } else {
            return false;
         }
      }
   }
}
