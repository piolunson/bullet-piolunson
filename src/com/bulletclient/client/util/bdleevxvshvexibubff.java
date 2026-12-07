package com.bulletclient.client.util;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_2246;
import net.minecraft.class_238;
import net.minecraft.class_2561;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_638;

public final class bdleevxvshvexibubff {
   private final bqwldmlztkweodsmmvg bpgdgfitvvpulqlprmc = new bqwldmlztkweodsmmvg();
   private final Set<Long> bwpajbiukhxggbijfal = new HashSet();
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private long bbrzieohlnckrlgelku;
   private int visible;
   private bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq bkjzezitshfxtvwakyq = new bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq(0, 0, 0, 0);

   public void bobwzwehhhdsnmvhjhg() {
      this.bpgdgfitvvpulqlprmc.bobwzwehhhdsnmvhjhg();
      this.bwpajbiukhxggbijfal.clear();
      this.bqvfnbleutdmpguxhqn = this.brtrqdjaojhkiehriqq = this.bssjifcbliuubueddkh = null;
      this.bbrzieohlnckrlgelku = 0L;
      this.visible = 0;
      this.bkjzezitshfxtvwakyq = new bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq(0, 0, 0, 0);
   }

   private bdleevxvshvexibubff.benumylyzzmtucdkghr bvophianfmxfommakaa(class_310 var1) {
      if (var1 != null && var1.field_1687 != null && var1.field_1724 != null && var1.method_1562() != null) {
         if (this.bqvfnbleutdmpguxhqn != var1.field_1687 || this.brtrqdjaojhkiehriqq != var1.field_1724 || this.bssjifcbliuubueddkh != var1.method_1562()) {
            this.bobwzwehhhdsnmvhjhg();
            this.bqvfnbleutdmpguxhqn = var1.field_1687;
            this.brtrqdjaojhkiehriqq = var1.field_1724;
            this.bssjifcbliuubueddkh = var1.method_1562();
         }

         return new bdleevxvshvexibubff.benumylyzzmtucdkghr(var1);
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return null;
      }
   }

   public void bkctflqpmnptkckehdv(class_310 var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      bdleevxvshvexibubff.benumylyzzmtucdkghr var8 = this.bvophianfmxfommakaa(var1);
      if (var8 != null) {
         bxwlybysczeylusiyzo.initialize();
         int var9 = var1.field_1724.method_31477() >> 4;
         int var10 = var1.field_1724.method_31479() >> 4;
         this.bkjzezitshfxtvwakyq = this.bpgdgfitvvpulqlprmc.bkctflqpmnptkckehdv(var8, var9, var10, var2, var3, var4, var5);
         List var11 = this.bpgdgfitvvpulqlprmc.bkctflqpmnptkckehdv(var8, var9, var10, var2, var3, var6);
         this.visible = var11.size();
         this.bwpajbiukhxggbijfal.retainAll(this.bpgdgfitvvpulqlprmc.blsrtwvipixayzfsdxk());
         long var12 = var1.field_1687.method_75260();
         if (var12 < this.bbrzieohlnckrlgelku - 100L) {
            this.bbrzieohlnckrlgelku = var12;
         }

         if (var7 && var12 >= this.bbrzieohlnckrlgelku) {
            for (bqwldmlztkweodsmmvg.bvvjsfohvxmiundfxqx var15 : var11) {
               if (this.bwpajbiukhxggbijfal.add(var15.key())) {
                  var1.field_1724
                     .method_7353(
                        class_2561.method_43470(
                           "[ChunkFinder] Received amethyst clusters in chunk "
                              + bqwldmlztkweodsmmvg.buugagngkenshvqmngx(var15.key())
                              + ", "
                              + bqwldmlztkweodsmmvg.bngkmnybykltjerwmep(var15.key())
                        ),
                        false
                     );
                  this.bbrzieohlnckrlgelku = var12 + 100L;
                  break;
               }
            }
         }
      }
   }

   public void bkctflqpmnptkckehdv(class_310 var1, class_4587 var2, class_4597 var3, int var4, int var5, int var6, int var7, float var8, boolean var9) {
      bdleevxvshvexibubff.benumylyzzmtucdkghr var10 = this.bvophianfmxfommakaa(var1);
      if (var10 != null && var2 != null && var3 != null) {
         List var11 = this.bpgdgfitvvpulqlprmc
            .bkctflqpmnptkckehdv(var10, var1.field_1724.method_31477() >> 4, var1.field_1724.method_31479() >> 4, var4, var5, var6);
         this.visible = var11.size();
         boolean var12 = bgcwxjkavapwgrndxbe.bbhfrprvqiqlkbkfkru();
         boolean var13 = bgcwxjkavapwgrndxbe.bmhcdmnyrsojsrtmatw();

         try {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var9);
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);

            for (bqwldmlztkweodsmmvg.bvvjsfohvxmiundfxqx var15 : var11) {
               double var16 = bqwldmlztkweodsmmvg.buugagngkenshvqmngx(var15.key()) * 16L;
               double var18 = bqwldmlztkweodsmmvg.bngkmnybykltjerwmep(var15.key()) * 16L;
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var2, var3, new class_238(var16 + 0.01, var15.minY() - 0.02, var18 + 0.01, var16 + 15.99, var15.maxY() + 0.02, var18 + 15.99), var7, var8
               );
            }
         } finally {
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(var12);
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(var13);
         }
      }
   }

   public String status() {
      return this.visible
         + " qualifying chunks / "
         + this.bpgdgfitvvpulqlprmc.bgbvawwsdhgslakewet()
         + " received in range"
         + (this.bpgdgfitvvpulqlprmc.bxdnvlatwcublwtoxbg() ? "; scanning" : "");
   }

   public bqwldmlztkweodsmmvg.brtrqdjaojhkiehriqq bollnxerptbkendvpqf() {
      return this.bkjzezitshfxtvwakyq;
   }

   private static final class benumylyzzmtucdkghr implements bqwldmlztkweodsmmvg.bsxubcxqdnuuobulofm {
      private final class_638 bvpvvbdbfaaniqhsbdq;
      private final Object bdzwpjitlxthoqykwjh;
      private final Object becrvxlbfrlsqofqswt;
      private final Set<Long> bqwrgzguzfcumtsbijj;

      benumylyzzmtucdkghr(class_310 var1) {
         this.bvpvvbdbfaaniqhsbdq = var1.field_1687;
         this.bdzwpjitlxthoqykwjh = var1.field_1724;
         this.becrvxlbfrlsqofqswt = var1.method_1562();
         this.bqwrgzguzfcumtsbijj = bxwlybysczeylusiyzo.botfyukitwjxupepajb(this.bvpvvbdbfaaniqhsbdq);
      }

      @Override
      public Object world() {
         return this.bvpvvbdbfaaniqhsbdq;
      }

      @Override
      public Object player() {
         return this.bdzwpjitlxthoqykwjh;
      }

      @Override
      public Object connection() {
         return this.becrvxlbfrlsqofqswt;
      }

      @Override
      public Set<Long> bagpzunnytrytsxhbjc() {
         return this.bqwrgzguzfcumtsbijj;
      }

      @Override
      public bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv bblkobqyldmotsdsxjm(long var1) {
         if (!this.bqwrgzguzfcumtsbijj.contains(var1)) {
            return null;
         } else {
            class_2818 var3 = this.bvpvvbdbfaaniqhsbdq
               .method_2935()
               .method_2857(bqwldmlztkweodsmmvg.buugagngkenshvqmngx(var1), bqwldmlztkweodsmmvg.bngkmnybykltjerwmep(var1), class_2806.field_12803, false);
            return var3 == null ? null : new bdleevxvshvexibubff.bkctflqpmnptkckehdv(this.bvpvvbdbfaaniqhsbdq, var3);
         }
      }
   }

   private record bkctflqpmnptkckehdv(class_638 level, class_2818 chunk) implements bqwldmlztkweodsmmvg.bkctflqpmnptkckehdv {
      @Override
      public Object identity() {
         return this.chunk;
      }

      @Override
      public int minY() {
         return this.level.method_31607();
      }

      @Override
      public int maxY() {
         return this.level.method_31600();
      }

      @Override
      public int sections() {
         return this.chunk.method_12006().length;
      }

      @Override
      public boolean mayContainClusters(int var1) {
         class_2826[] var2 = this.chunk.method_12006();
         return var1 >= 0 && var1 < var2.length && var2[var1] != null && var2[var1].method_19523(var0 -> var0.method_27852(class_2246.field_27161));
      }

      @Override
      public boolean cluster(int var1, int var2, int var3, int var4) {
         class_2826[] var5 = this.chunk.method_12006();
         return var1 >= 0 && var1 < var5.length && var5[var1] != null && var5[var1].method_12254(var2, var3, var4).method_27852(class_2246.field_27161);
      }
   }
}
