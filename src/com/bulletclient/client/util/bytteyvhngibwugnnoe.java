package com.bulletclient.client.util;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents.AfterClientWorldChange;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_1268;
import net.minecraft.class_1275;
import net.minecraft.class_1707;
import net.minecraft.class_1733;
import net.minecraft.class_1799;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2595;
import net.minecraft.class_2627;
import net.minecraft.class_2649;
import net.minecraft.class_2653;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3719;
import net.minecraft.class_3917;
import net.minecraft.class_3944;
import net.minecraft.class_3965;
import net.minecraft.class_5250;
import net.minecraft.class_746;
import net.minecraft.class_3959.class_3960;

public final class bytteyvhngibwugnnoe {
   private static final class_310 bufblzhclkpdlnusohi = class_310.method_1551();
   private static final bkrdhceilmpkebderhj<class_1799> bwfhyvgxecjfylraooq = new bkrdhceilmpkebderhj<>();
   private static Object bhlirdpwiycwfdxdtar;
   private static Object bssjifcbliuubueddkh;
   private static Object brtrqdjaojhkiehriqq;
   private static boolean bzkstwxwvmfnbzwwxya;

   private bytteyvhngibwugnnoe() {
   }

   public static void initialize() {
      if (!bzkstwxwvmfnbzwwxya) {
         bzkstwxwvmfnbzwwxya = true;
         ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register((AfterClientWorldChange)(var0, var1) -> bupjcdexpmkvgzzrtxp());
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> bupjcdexpmkvgzzrtxp());
         ClientChunkEvents.CHUNK_UNLOAD
            .register(
               (Unload)(var0, var1) -> {
                  if (var0 == bhlirdpwiycwfdxdtar) {
                     for (bkrdhceilmpkebderhj.benumylyzzmtucdkghr var3 : bwfhyvgxecjfylraooq.bngpubgylysrzmrqmtt()) {
                        if (var3.origin().fingerprint() instanceof bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var4
                           && (var4.chunk == var1 || var4.partnerChunk == var1)) {
                           bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var3.origin().key());
                        }
                     }

                     bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm var6 = bwfhyvgxecjfylraooq.bgqeaujfdtyhgpfyllc();
                     if (var6 != null
                        && var6.fingerprint() instanceof bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var7
                        && (var7.chunk == var1 || var7.partnerChunk == var1)) {
                        bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var6.key());
                     }

                     bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm var8 = bwfhyvgxecjfylraooq.bxlboncnuxkvhabkknq();
                     if (var8 != null
                        && var8.fingerprint() instanceof bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var10
                        && (var10.chunk == var1 || var10.partnerChunk == var1)) {
                        bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var8.key());
                     }
                  }
               }
            );
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> bzkhjchhskszstawgtt());
      }
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bwfhyvgxecjfylraooq.bupjcdexpmkvgzzrtxp();
      bpcylktsnloejmpukwm.bkrwmxkezndscuxkzui();
      bhlirdpwiycwfdxdtar = null;
      bssjifcbliuubueddkh = null;
      brtrqdjaojhkiehriqq = null;
   }

   public static void bvihasdfavzrquznzvy() {
      bwfhyvgxecjfylraooq.bvihasdfavzrquznzvy();
   }

   private static boolean bzkhjchhskszstawgtt() {
      if (bufblzhclkpdlnusohi.field_1687 != null && bufblzhclkpdlnusohi.field_1724 != null && bufblzhclkpdlnusohi.method_1562() != null) {
         if (bhlirdpwiycwfdxdtar != bufblzhclkpdlnusohi.field_1687
            || bssjifcbliuubueddkh != bufblzhclkpdlnusohi.method_1562()
            || brtrqdjaojhkiehriqq != bufblzhclkpdlnusohi.field_1724) {
            bupjcdexpmkvgzzrtxp();
            bhlirdpwiycwfdxdtar = bufblzhclkpdlnusohi.field_1687;
            bssjifcbliuubueddkh = bufblzhclkpdlnusohi.method_1562();
            brtrqdjaojhkiehriqq = bufblzhclkpdlnusohi.field_1724;
         }

         if (bwfhyvgxecjfylraooq.bcemeziuyorqivhyjyj() >= 0
            && bufblzhclkpdlnusohi.field_1724.field_7512.field_7763 != bwfhyvgxecjfylraooq.bcemeziuyorqivhyjyj()) {
            bwfhyvgxecjfylraooq.close();
         }

         bwfhyvgxecjfylraooq.bjfehufeduurmcsjjrz(System.nanoTime());
         return true;
      } else {
         bupjcdexpmkvgzzrtxp();
         return false;
      }
   }

   private static class_2818 bsxpjigvdpogcwoeawd(class_2338 var0) {
      return bufblzhclkpdlnusohi.field_1687 == null
         ? null
         : bufblzhclkpdlnusohi.field_1687.method_2935().method_2857(var0.method_10263() >> 4, var0.method_10260() >> 4, class_2806.field_12803, false);
   }

   public static bytteyvhngibwugnnoe.bkctflqpmnptkckehdv boqdqcsleionnxvtguc(class_2338 var0) {
      if (!bzkhjchhskszstawgtt()) {
         return null;
      } else {
         class_2818 var1 = bsxpjigvdpogcwoeawd(var0);
         if (var1 == null) {
            return null;
         } else {
            class_2680 var2 = var1.method_8320(var0);
            class_2586 var3 = (class_2586)var1.method_12214().get(var0);
            bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx var4;
            if (var3 instanceof class_2595) {
               var4 = bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.CHEST;
            } else if (var3 instanceof class_3719) {
               var4 = bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.BARREL;
            } else {
               if (!(var3 instanceof class_2627)) {
                  return null;
               }

               var4 = bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.SHULKER;
            }

            class_2338 var5 = null;
            class_2818 var6 = null;
            class_2680 var7 = null;
            class_2586 var8 = null;
            byte var9 = 27;
            if (!(var3 instanceof class_1275 var10)) {
               return null;
            } else {
               class_5250 var11 = var10.method_5476().method_27661();
               if (var4 == bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.CHEST
                  && var2.method_28498(class_2281.field_10770)
                  && var2.method_11654(class_2281.field_10770) != class_2745.field_12569) {
                  var5 = var0.method_10093(class_2281.method_9758(var2));
                  var6 = bsxpjigvdpogcwoeawd(var5);
                  if (var6 == null) {
                     return null;
                  }

                  var7 = var6.method_8320(var5);
                  var8 = (class_2586)var6.method_12214().get(var5);
                  if (!(var8 instanceof class_2595)
                     || var7.method_26204() != var2.method_26204()
                     || !var7.method_28498(class_2281.field_10770)
                     || var7.method_11654(class_2281.field_10770) == class_2745.field_12569
                     || !var5.method_10093(class_2281.method_9758(var7)).equals(var0)) {
                     return null;
                  }

                  var9 = 54;
                  if (!(var8 instanceof class_1275 var12)) {
                     return null;
                  }

                  if (var10.method_16914() && var12.method_16914() && !var10.method_5476().equals(var12.method_5476())) {
                     return null;
                  }

                  var11 = var10.method_16914()
                     ? var10.method_5476().method_27661()
                     : (var12.method_16914() ? var12.method_5476().method_27661() : class_2561.method_43471("container.chestDouble"));
               }

               return new bytteyvhngibwugnnoe.bkctflqpmnptkckehdv(var0.method_10062(), var1, var2, var3, var5, var6, var7, var8, var4, var9, var11);
            }
         }
      }
   }

   private static boolean benumylyzzmtucdkghr(bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var0) {
      return var0 != null
            && bsxpjigvdpogcwoeawd(var0.position) == var0.chunk
            && bvfdkggjqddsjbfwtoe.bgwhwihbukxgcmfkmlw(var0.state, var0.chunk.method_8320(var0.position))
            && var0.chunk.method_12214().get(var0.position) == var0.entity
         ? var0.partner == null
            || bsxpjigvdpogcwoeawd(var0.partner) == var0.partnerChunk
               && bvfdkggjqddsjbfwtoe.bgwhwihbukxgcmfkmlw(var0.partnerState, var0.partnerChunk.method_8320(var0.partner))
               && var0.partnerChunk.method_12214().get(var0.partner) == var0.partnerEntity
         : false;
   }

   public static void benumylyzzmtucdkghr(class_746 var0, class_1268 var1, class_3965 var2) {
      initialize();
      bwfhyvgxecjfylraooq.bvihasdfavzrquznzvy();
      if (bzkhjchhskszstawgtt() && var0 == bufblzhclkpdlnusohi.field_1724 && var2 != null && var1 != null && bufblzhclkpdlnusohi.field_1755 == null) {
         com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya var3 = com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt();
         if (var3 == null || !var3.blnkycjhotsdbmeggss()) {
            if (bufblzhclkpdlnusohi.field_1765 instanceof class_3965 var4
               && var4.method_17777().equals(var2.method_17777())
               && var4.method_17780() == var2.method_17780()
               && var0.method_56093(var2.method_17777(), 0.0)) {
               bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var9 = boqdqcsleionnxvtguc(var2.method_17777());
               if (var9 != null) {
                  class_243 var6 = var0.method_5836(1.0F);
                  class_243 var7 = var2.method_17784().method_1020(var6);
                  if (!(var7.method_1027() < 1.0E-8)) {
                     blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv var8 = blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(bufblzhclkpdlnusohi.field_1687, 192)
                        .bkctflqpmnptkckehdv(var6, var2.method_17784().method_1019(var7.method_1029().method_1021(0.05)), class_3960.field_17559, var0);
                     if (var8.status() == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.BLOCKED && var8.hit().method_17777().equals(var2.method_17777())) {
                        bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(
                           new bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm(bxqaqxbggecehklvviz(var9.position), var9.kind, var9.slots, var9), System.nanoTime()
                        );
                     }
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_3944 var0) {
      if (bzkhjchhskszstawgtt()) {
         bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm var1 = bwfhyvgxecjfylraooq.bgqeaujfdtyhgpfyllc();
         if (var1 != null
            && var1.fingerprint() instanceof bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var2
            && benumylyzzmtucdkghr(var2)
            && var2.title.equals(var0.method_17594())
            && bufblzhclkpdlnusohi.field_1724.field_7512.field_7763 == var0.method_17592()) {
            int var6;
            if (var0.method_17593() == class_3917.field_17341 && bufblzhclkpdlnusohi.field_1724.field_7512 instanceof class_1733) {
               var6 = 27;
            } else {
               if (var0.method_17593() != class_3917.field_17326 && var0.method_17593() != class_3917.field_17327
                  || !(bufblzhclkpdlnusohi.field_1724.field_7512 instanceof class_1707 var4)) {
                  bwfhyvgxecjfylraooq.close();
                  return;
               }

               var6 = var4.method_17388() * 9;
            }

            if ((var2.kind != bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.SHULKER || var0.method_17593() == class_3917.field_17341)
               && (var2.kind == bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx.SHULKER || var0.method_17593() != class_3917.field_17341)) {
               bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var0.method_17592(), var2.kind, var6, System.nanoTime());
            } else {
               bwfhyvgxecjfylraooq.close();
            }
         } else {
            bwfhyvgxecjfylraooq.close();
         }
      }
   }

   private static boolean bvqtxjyniwszgmmjxgl(int var0) {
      if (bzkhjchhskszstawgtt() && bwfhyvgxecjfylraooq.bcemeziuyorqivhyjyj() == var0 && bufblzhclkpdlnusohi.field_1724.field_7512.field_7763 == var0) {
         bkrdhceilmpkebderhj.bsxubcxqdnuuobulofm var1 = bwfhyvgxecjfylraooq.bxlboncnuxkvhabkknq();
         if (var1 != null && var1.fingerprint() instanceof bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var2 && benumylyzzmtucdkghr(var2)) {
            return true;
         } else {
            bwfhyvgxecjfylraooq.close();
            return false;
         }
      } else {
         return false;
      }
   }

   public static void bkctflqpmnptkckehdv(class_2649 var0) {
      if (bvqtxjyniwszgmmjxgl(var0.comp_3837())) {
         int var1 = bwfhyvgxecjfylraooq.bxlboncnuxkvhabkknq().slots();
         ArrayList var2 = new ArrayList(var0.comp_3839().size());

         for (int var3 = 0; var3 < var0.comp_3839().size(); var3++) {
            var2.add(var3 < var1 ? ((class_1799)var0.comp_3839().get(var3)).method_7972() : class_1799.field_8037);
         }

         bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var0.comp_3837(), var2, System.nanoTime());
      }
   }

   public static void bkctflqpmnptkckehdv(class_2653 var0) {
      if (bvqtxjyniwszgmmjxgl(var0.method_11452())) {
         bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var0.method_11452(), var0.method_11450(), var0.method_11449().method_7972(), System.nanoTime());
      }
   }

   public static bkrdhceilmpkebderhj.benumylyzzmtucdkghr<class_1799> bkctflqpmnptkckehdv(class_2338 var0, double var1) {
      if (!bzkhjchhskszstawgtt()) {
         return null;
      } else {
         long var3 = System.nanoTime();
         bkrdhceilmpkebderhj.benumylyzzmtucdkghr var5 = null;

         for (bkrdhceilmpkebderhj.benumylyzzmtucdkghr var7 : bwfhyvgxecjfylraooq.bngpubgylysrzmrqmtt()) {
            if (var7.origin().fingerprint() instanceof bytteyvhngibwugnnoe.bkctflqpmnptkckehdv var8 && var8.contains(var0)) {
               if (!benumylyzzmtucdkghr(var8)) {
                  bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(var7.origin().key());
               } else {
                  bkrdhceilmpkebderhj.benumylyzzmtucdkghr var10 = bwfhyvgxecjfylraooq.bkctflqpmnptkckehdv(
                     var7.origin().key(), (long)(Math.max(0.0, var1) * 1.0E9), var3
                  );
                  if (var10 != null && (var5 == null || var10.receivedAt() > var5.receivedAt())) {
                     var5 = var10;
                  }
               }
            }
         }

         return var5;
      }
   }

   private static bkrdhceilmpkebderhj.bfxqezogxjgsojjjzvw bxqaqxbggecehklvviz(class_2338 var0) {
      return new bkrdhceilmpkebderhj.bfxqezogxjgsojjjzvw(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   public record bkctflqpmnptkckehdv(
      class_2338 position,
      class_2818 chunk,
      class_2680 state,
      class_2586 entity,
      class_2338 partner,
      class_2818 partnerChunk,
      class_2680 partnerState,
      class_2586 partnerEntity,
      bkrdhceilmpkebderhj.bvvjsfohvxmiundfxqx kind,
      int slots,
      class_2561 title
   ) {
      boolean contains(class_2338 var1) {
         return this.position.equals(var1) || this.partner != null && this.partner.equals(var1);
      }
   }
}
