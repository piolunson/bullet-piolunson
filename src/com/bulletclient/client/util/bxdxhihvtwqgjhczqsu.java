package com.bulletclient.client.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_7923;
import net.minecraft.class_8881;

public final class bxdxhihvtwqgjhczqsu {
   private static bxdxhihvtwqgjhczqsu bwztigsuiglqymjdxcy;
   private static final long bjhmicxdnnumovdywuw = 5000000000L;
   private static final long bjsyszlrezelgzyyjdl = 200000000L;
   private final class_310 bvvsbzhysapavhacvzw = class_310.method_1551();
   private final Object bxfevwhvamnxfxpaqnb;
   private final Object bahcxspnmfrtgtkaibx;
   private final Object bayvgmcgnrtghjupkoh;
   private final Object bexputvnaepanwcvixl;
   private final bxdxhihvtwqgjhczqsu.benumylyzzmtucdkghr blyhllxnrvqmcqhnjvd;
   private bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_OPEN;
   private bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx bnyuyjycyvpzeracocp;
   private bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv bxudvrptmvzyjxbpvua;
   private String bhoqwapqimbfmsydqhi = "Opening container";
   private String bwfwmjucxvlqvrjzbnz = "";
   private String brfilabnxdukzafqhdi;
   private int bncgnuaxbnazyyfttez;
   private int bbmqwbkoedpzihvdurs = -1;
   private int bwxdgygnjicqewxzjjt;
   private int buzlfummrnpbnkmbnel;
   private int bsqddizlrynksjwjxpl;
   private int bwlxcrkjmstmgzktamx;
   private long bmalgipczwqqhurferh;
   private long bwhrixvcomdzbwdsjcn;
   private long bpvtlkppbkzmruieqea;
   private List<class_1799> bjdzdqfkywshrekulgc;
   private class_1799 bdufuonwgraxfsrpkdx;

   public bxdxhihvtwqgjhczqsu(Object var1, bxdxhihvtwqgjhczqsu.benumylyzzmtucdkghr var2) {
      if (this.bvvsbzhysapavhacvzw != null
         && this.bvvsbzhysapavhacvzw.field_1724 != null
         && this.bvvsbzhysapavhacvzw.field_1687 != null
         && this.bvvsbzhysapavhacvzw.method_1562() != null) {
         this.bxfevwhvamnxfxpaqnb = var1;
         this.blyhllxnrvqmcqhnjvd = var2;
         this.bahcxspnmfrtgtkaibx = this.bvvsbzhysapavhacvzw.field_1724;
         this.bayvgmcgnrtghjupkoh = this.bvvsbzhysapavhacvzw.field_1687;
         this.bexputvnaepanwcvixl = this.bvvsbzhysapavhacvzw.method_1562().method_48296();
         bwztigsuiglqymjdxcy = this;
      } else {
         throw new IllegalStateException("No live build context");
      }
   }

   public bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw bmqlibehzqxezwdxufh() {
      return this.bmqqmeskisyaoymykwu;
   }

   public boolean bhwezstzghzqtclxwdc() {
      return this.bnyczljgrgrtfjswnvo()
         && this.bvvsbzhysapavhacvzw.field_1724.field_7512 != this.bvvsbzhysapavhacvzw.field_1724.field_7498
         && bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx(this.bxfevwhvamnxfxpaqnb, this.bnyuyjycyvpzeracocp);
   }

   public String reason() {
      return this.bhoqwapqimbfmsydqhi;
   }

   public String bdcagoekbyiabhuvder() {
      return this.bwfwmjucxvlqvrjzbnz;
   }

   public int bfieodanhmxyuwsrexl() {
      return this.bncgnuaxbnazyyfttez;
   }

   public boolean blmxiusrvxqabqbxzwm() {
      return this.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_OPEN
         || this.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_REOPEN;
   }

   public static void bvvnvkpzbxfjzdzomix() {
      bxdxhihvtwqgjhczqsu var0 = bwztigsuiglqymjdxcy;
      if (var0 != null
         && (
            var0.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.TRANSFER
               || var0.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.WAIT_CONTENT
               || var0.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.VERIFY
         )) {
         var0.bxmfywrhvajwuvhcljx("Paused after manual or conflicting inventory activity");
      }
   }

   public static void bzhdekovhqvcoaonnqb() {
      bxdxhihvtwqgjhczqsu var0 = bwztigsuiglqymjdxcy;
      if (var0 != null
         && var0.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.COMPLETE
         && var0.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED) {
         bynteyvwwqyblwoeokh();
         var0.bxmfywrhvajwuvhcljx("Paused after another world interaction");
         bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(var0.bxfevwhvamnxfxpaqnb);
      }
   }

   public static void bynteyvwwqyblwoeokh() {
      bxdxhihvtwqgjhczqsu var0 = bwztigsuiglqymjdxcy;
      if (var0 != null && var0.bnyczljgrgrtfjswnvo() && var0.bnyuyjycyvpzeracocp != null) {
         class_1703 var1 = var0.bvvsbzhysapavhacvzw.field_1724.field_7512;
         if (bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(var0.bxfevwhvamnxfxpaqnb, var0.bnyuyjycyvpzeracocp) != null) {
            if (!var1.method_34255().method_7960()
               && var0.bvgzgwrclrwtmyyzdmz(var1)
               && var0.bbmqwbkoedpzihvdurs >= 0
               && var0.bbmqwbkoedpzihvdurs < var1.field_7761.size()) {
               class_1735 var2 = var1.method_7611(var0.bbmqwbkoedpzihvdurs);
               class_1799 var3 = var1.method_34255();
               class_1799 var4 = var2.method_7677();
               if (var2.method_7680(var3)
                  && (var4.method_7960() || class_1799.method_31577(var4, var3))
                  && var4.method_7947() + var3.method_7947() <= var2.method_7676(var3)) {
                  bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv(var1.field_7763, var0.bbmqwbkoedpzihvdurs, 0, bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv.PICKUP);
               }
            }

            var0.bxmfywrhvajwuvhcljx("Paused after closing the container");
            bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(var0.bxfevwhvamnxfxpaqnb);
         }
      }
   }

   public void bkctflqpmnptkckehdv(bzjtgsqmhfsoakmwffy.bvvjsfohvxmiundfxqx var1) {
      if (this.blmxiusrvxqabqbxzwm() && var1 != null) {
         if ((this.brfilabnxdukzafqhdi == null || this.brfilabnxdukzafqhdi.equals(var1.source()))
            && (this.bnyuyjycyvpzeracocp == null || var1.request() > this.bnyuyjycyvpzeracocp.request())) {
            if (this.brfilabnxdukzafqhdi == null) {
               this.brfilabnxdukzafqhdi = var1.source();
            }

            boolean var2 = this.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_REOPEN;
            this.bnyuyjycyvpzeracocp = var1;
            this.bmalgipczwqqhurferh = System.nanoTime();
            this.bmqqmeskisyaoymykwu = var2 ? bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.VERIFY : bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.WAIT_CONTENT;
            this.bjdzdqfkywshrekulgc = null;
            this.bdufuonwgraxfsrpkdx = null;
            this.bxudvrptmvzyjxbpvua = null;
            this.bbmqwbkoedpzihvdurs = -1;
         } else {
            this.bxmfywrhvajwuvhcljx("Container verification must reopen the same physical source with a new ticket");
         }
      } else {
         throw new IllegalStateException("Unexpected container opening");
      }
   }

   public void bluuiquyrxnbqhimaxv() {
      if (!this.bnyczljgrgrtfjswnvo() || !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this.bxfevwhvamnxfxpaqnb)) {
         this.bxmfywrhvajwuvhcljx("Player, world, connection or build ownership changed");
      } else if (this.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_OPEN
         && this.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_REOPEN
         && this.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.COMPLETE
         && this.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED
         && this.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_ITEM
         && this.bmqqmeskisyaoymykwu != bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_SPACE) {
         bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw var1 = bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(this.bxfevwhvamnxfxpaqnb, this.bnyuyjycyvpzeracocp);
         if (var1 != null && (this.bxudvrptmvzyjxbpvua == null || !this.bxudvrptmvzyjxbpvua.crafter() || var1.crafterDataComplete())) {
            class_1703 var2 = this.bvvsbzhysapavhacvzw.field_1724.field_7512;
            if (this.bxudvrptmvzyjxbpvua == null) {
               try {
                  this.bxudvrptmvzyjxbpvua = this.blyhllxnrvqmcqhnjvd.describe(var2);
               } catch (IllegalArgumentException var7) {
                  this.bxmfywrhvajwuvhcljx(var7.getMessage());
                  return;
               }

               if (this.bxudvrptmvzyjxbpvua.crafter() && (!(var2 instanceof class_8881) || !var1.crafterDataComplete())) {
                  return;
               }

               if (!var1.carried().method_7960()) {
                  this.bxmfywrhvajwuvhcljx("Container opened with an occupied cursor");
                  return;
               }

               if (var1.slots().size() != var2.field_7761.size()) {
                  this.bxmfywrhvajwuvhcljx("Unexpected server menu layout");
                  return;
               }

               this.bkctflqpmnptkckehdv(var2, var1.revision());
            }

            if (this.bjdzdqfkywshrekulgc == null) {
               if (!var1.carried().method_7960()) {
                  this.bxmfywrhvajwuvhcljx("Container opened with an occupied cursor");
                  return;
               }

               if (var1.slots().size() != var2.field_7761.size()) {
                  this.bxmfywrhvajwuvhcljx("Unexpected server menu layout");
                  return;
               }

               this.bkctflqpmnptkckehdv(var2, var1.revision());
            }

            if (this.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.VERIFY) {
               boolean var3 = bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv(
                  bzmjafghqhyoewxwcdt(var1.slots()), this.bxudvrptmvzyjxbpvua.targets(), this.bxudvrptmvzyjxbpvua.wanted()
               );
               boolean var4 = !this.bxudvrptmvzyjxbpvua.crafter() || this.bkctflqpmnptkckehdv(var1);
               if (var1.carried().method_7960() && var3 && var4) {
                  this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.COMPLETE;
                  this.bhoqwapqimbfmsydqhi = "Received exact container contents and settings";
                  return;
               }

               if (++this.bwxdgygnjicqewxzjjt > 3) {
                  this.bxmfywrhvajwuvhcljx("Container does not retain its requested contents or crafter settings");
                  return;
               }

               this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.TRANSFER;
               this.bhoqwapqimbfmsydqhi = "Reconciling the newly received container state";
               this.bkctflqpmnptkckehdv(var2, var1.revision());
            }

            if (this.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.WAIT_CONTENT) {
               this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.TRANSFER;
            }

            if (!this.bvgzgwrclrwtmyyzdmz(var2)) {
               if (var1.revision() == this.bpvtlkppbkzmruieqea) {
                  this.bxmfywrhvajwuvhcljx("Paused after manual inventory activity");
                  return;
               }

               this.bkctflqpmnptkckehdv(var2, var1.revision());
            } else {
               this.bpvtlkppbkzmruieqea = var1.revision();
            }

            if (System.nanoTime() - this.bwhrixvcomdzbwdsjcn >= 200000000L) {
               if (this.bxudvrptmvzyjxbpvua.crafter()) {
                  class_8881 var8 = (class_8881)var2;
                  if (var8.method_54462()) {
                     this.bxmfywrhvajwuvhcljx("Crafter is powered during configuration; finish the inactive assembly first");
                     return;
                  }

                  for (int var10 = 0; var10 < 9 && var2.method_34255().method_7960(); var10++) {
                     boolean var5 = this.bxudvrptmvzyjxbpvua.disabled().contains(var10);
                     if (var8.method_54461(var10) != var5 && var2.method_7611(var10).method_7677().method_7960()) {
                        if (++this.buzlfummrnpbnkmbnel <= 2048 && ++this.bsqddizlrynksjwjxpl <= 27) {
                           bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv(var8, var10, !var5);
                           this.bwhrixvcomdzbwdsjcn = System.nanoTime();
                           this.bkctflqpmnptkckehdv(var2, var1.revision());
                           return;
                        }

                        this.bxmfywrhvajwuvhcljx("Crafter settings were repeatedly rejected or changed");
                        return;
                     }
                  }
               }

               bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv var9;
               try {
                  var9 = bcagoqqwlnidbzurbkg.bkctflqpmnptkckehdv(
                     bzmjafghqhyoewxwcdt(var2.field_7761.stream().map(var0 -> var0.method_7677()).toList()),
                     bcifyccxyqvmcodcekh(var2.method_34255()),
                     this.bxudvrptmvzyjxbpvua.targets(),
                     this.bxudvrptmvzyjxbpvua.sources(),
                     this.bxudvrptmvzyjxbpvua.wanted(),
                     this.bbmqwbkoedpzihvdurs
                  );
               } catch (IllegalArgumentException var6) {
                  this.bxmfywrhvajwuvhcljx(var6.getMessage());
                  return;
               }

               switch (var9.kind()) {
                  case CLICK:
                     if (++this.buzlfummrnpbnkmbnel > 2048) {
                        this.bxmfywrhvajwuvhcljx("Container transaction exceeded its bounded action budget");
                        return;
                     }

                     boolean var11 = var2.method_34255().method_7960();
                     if (var11) {
                        this.bbmqwbkoedpzihvdurs = var9.slot();
                     }

                     bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv(var2.field_7763, var9.slot(), var9.button(), bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv.PICKUP);
                     if (this.bvgzgwrclrwtmyyzdmz(var2)) {
                        if (++this.bwlxcrkjmstmgzktamx >= 3) {
                           this.bxmfywrhvajwuvhcljx("Native container input made no progress");
                           return;
                        }
                     } else {
                        this.bwlxcrkjmstmgzktamx = 0;
                     }

                     this.bwhrixvcomdzbwdsjcn = System.nanoTime();
                     if (var2.method_34255().method_7960()) {
                        this.bbmqwbkoedpzihvdurs = -1;
                     }

                     this.bkctflqpmnptkckehdv(var2, var1.revision());
                     this.bhoqwapqimbfmsydqhi = "Transferring exact stack quantities";
                     break;
                  case DONE_LOCAL:
                     if (!var2.method_34255().method_7960()) {
                        this.bxmfywrhvajwuvhcljx("Cursor was not cleared before verification");
                        return;
                     }

                     bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
                     bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this.bxfevwhvamnxfxpaqnb);
                     this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_REOPEN;
                     this.bhoqwapqimbfmsydqhi = "Reopening the same container for server verification";
                     break;
                  case NEED_ITEM:
                     this.bwfwmjucxvlqvrjzbnz = var9.item();
                     this.bncgnuaxbnazyyfttez = var9.missing();
                     this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_ITEM;
                     this.bhoqwapqimbfmsydqhi = "Need " + this.bncgnuaxbnazyyfttez + " x " + this.bwfwmjucxvlqvrjzbnz;
                     break;
                  case NEED_SPACE:
                     this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.NEED_SPACE;
                     this.bhoqwapqimbfmsydqhi = "Keep free inventory space for exact container transfers";
                     break;
                  case FOREIGN_ITEM:
                     this.bxmfywrhvajwuvhcljx("Unexpected item components; original items were not replaced or renamed");
               }
            }
         } else {
            if (System.nanoTime() - this.bmalgipczwqqhurferh > 5000000000L) {
               this.bxmfywrhvajwuvhcljx("No fresh server container snapshot was received");
            }
         }
      }
   }

   public boolean bplhdgtyugdracryfgw() {
      if (this.bnyczljgrgrtfjswnvo() && this.bvvsbzhysapavhacvzw.field_1724.field_7512 != this.bvvsbzhysapavhacvzw.field_1724.field_7498) {
         if (this.bvvsbzhysapavhacvzw.field_1755 != null
            && (!(this.bvvsbzhysapavhacvzw.field_1755 instanceof class_465 var1) || var1.method_17577() != this.bvvsbzhysapavhacvzw.field_1724.field_7512)) {
            return false;
         }

         if (this.bmqqmeskisyaoymykwu == bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED
            || this.bnyuyjycyvpzeracocp == null
            || bzjtgsqmhfsoakmwffy.bsxubcxqdnuuobulofm(this.bxfevwhvamnxfxpaqnb, this.bnyuyjycyvpzeracocp) == null) {
            return false;
         }

         class_1703 var5 = this.bvvsbzhysapavhacvzw.field_1724.field_7512;
         if (!var5.method_34255().method_7960()
            && this.bvgzgwrclrwtmyyzdmz(var5)
            && this.bbmqwbkoedpzihvdurs >= 0
            && this.bbmqwbkoedpzihvdurs < var5.field_7761.size()) {
            class_1735 var6 = var5.method_7611(this.bbmqwbkoedpzihvdurs);
            class_1799 var3 = var5.method_34255();
            class_1799 var4 = var6.method_7677();
            if (var6.method_7680(var3)
               && (var4.method_7960() || class_1799.method_31577(var4, var3))
               && var4.method_7947() + var3.method_7947() <= var6.method_7676(var3)) {
               bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv(var5.field_7763, this.bbmqwbkoedpzihvdurs, 0, bjjgvjuycdfylyejgkz.bkctflqpmnptkckehdv.PICKUP);
            }
         }

         if (!var5.method_34255().method_7960()) {
            return false;
         }

         bjjgvjuycdfylyejgkz.boinvkweauyqhdjqlpb();
         if (this.bvvsbzhysapavhacvzw.field_1724.field_7512 != this.bvvsbzhysapavhacvzw.field_1724.field_7498) {
            return false;
         }
      }

      bzjtgsqmhfsoakmwffy.bxqegnymqbwnrqvpjqo(this.bxfevwhvamnxfxpaqnb);
      if (bwztigsuiglqymjdxcy == this) {
         bwztigsuiglqymjdxcy = null;
      }

      return true;
   }

   private boolean bnyczljgrgrtfjswnvo() {
      return this.bvvsbzhysapavhacvzw != null
         && this.bvvsbzhysapavhacvzw.field_1724 == this.bahcxspnmfrtgtkaibx
         && this.bvvsbzhysapavhacvzw.field_1687 == this.bayvgmcgnrtghjupkoh
         && this.bvvsbzhysapavhacvzw.method_1562() != null
         && this.bvvsbzhysapavhacvzw.method_1562().method_48296() == this.bexputvnaepanwcvixl
         && this.bvvsbzhysapavhacvzw.field_1761 != null;
   }

   private void bxmfywrhvajwuvhcljx(String var1) {
      this.bmqqmeskisyaoymykwu = bxdxhihvtwqgjhczqsu.bfxqezogxjgsojjjzvw.FAILED;
      this.bhoqwapqimbfmsydqhi = var1 == null ? "Container transaction stopped" : var1;
      if (bwztigsuiglqymjdxcy == this) {
         bwztigsuiglqymjdxcy = null;
      }
   }

   private boolean bkctflqpmnptkckehdv(bzjtgsqmhfsoakmwffy.bfxqezogxjgsojjjzvw var1) {
      if (var1.crafterDataComplete() && (Integer)var1.data().get(9) == 0) {
         for (int var2 = 0; var2 < 9; var2++) {
            if ((Integer)var1.data().get(var2) != (this.bxudvrptmvzyjxbpvua.disabled().contains(var2) ? 1 : 0)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(class_1703 var1, long var2) {
      this.bjdzdqfkywshrekulgc = var1.field_7761.stream().map(var0 -> var0.method_7677().method_7972()).toList();
      this.bdufuonwgraxfsrpkdx = var1.method_34255().method_7972();
      this.bpvtlkppbkzmruieqea = var2;
   }

   private boolean bvgzgwrclrwtmyyzdmz(class_1703 var1) {
      if (this.bjdzdqfkywshrekulgc != null
         && this.bjdzdqfkywshrekulgc.size() == var1.field_7761.size()
         && class_1799.method_7973(this.bdufuonwgraxfsrpkdx, var1.method_34255())) {
         for (int var2 = 0; var2 < this.bjdzdqfkywshrekulgc.size(); var2++) {
            if (!class_1799.method_7973((class_1799)this.bjdzdqfkywshrekulgc.get(var2), var1.method_7611(var2).method_7677())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static List<Integer> bssjifcbliuubueddkh(class_1703 var0) {
      class_310 var1 = class_310.method_1551();
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var0.field_7761.size(); var3++) {
         if (var0.method_7611(var3).field_7871 == var1.field_1724.method_31548()) {
            var2.add(var3);
         }
      }

      return List.copyOf(var2);
   }

   public static bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_1703 var0, bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv var1) {
      int var2 = var1.inputSlots();
      if (var1.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CRAFTER && !(var0 instanceof class_8881)) {
         throw new IllegalArgumentException("Expected a crafter menu");
      } else {
         List var3 = bssjifcbliuubueddkh(var0);
         ArrayList var4 = new ArrayList();
         if (var3.size() == 36
            && var2 >= 1
            && var2 <= 54
            && var0.field_7761.size() == var2 + 36 + (var1.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CRAFTER ? 1 : 0)) {
            for (int var5 = 0; var5 < var2; var5++) {
               if (var3.contains(var5)) {
                  throw new IllegalArgumentException("Unexpected container slot order");
               }

               var4.add(var5);
            }

            HashMap var8 = new HashMap();

            for (Entry var7 : var1.contents().entrySet()) {
               var8.put(
                  (Integer)var7.getKey(),
                  new bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx(
                     ((bekhfizzszzowbgsven.bsxubcxqdnuuobulofm)var7.getValue()).item(), ((bekhfizzszzowbgsven.bsxubcxqdnuuobulofm)var7.getValue()).count()
                  )
               );
            }

            return new bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv(
               var4,
               var3,
               var8,
               var1.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CRAFTER,
               ((bekhfizzszzowbgsven.benumylyzzmtucdkghr)var1.members().getFirst()).disabled()
            );
         } else {
            throw new IllegalArgumentException("Opened menu does not match the schematic container");
         }
      }
   }

   private static List<bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw> bzmjafghqhyoewxwcdt(List<class_1799> var0) {
      return var0.stream().map(bxdxhihvtwqgjhczqsu::bcifyccxyqvmcodcekh).toList();
   }

   private static bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw bcifyccxyqvmcodcekh(class_1799 var0) {
      if (var0.method_7960()) {
         return bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw.EMPTY;
      } else {
         class_1792 var1 = var0.method_7909();
         String var2 = class_7923.field_41178.method_10221(var1).toString();
         boolean var3 = class_1799.method_31577(var0, new class_1799(var1));
         return new bcagoqqwlnidbzurbkg.bfxqezogxjgsojjjzvw(var2, var0.method_7947(), var0.method_7914(), var3);
      }
   }

   @FunctionalInterface
   public interface benumylyzzmtucdkghr {
      bxdxhihvtwqgjhczqsu.bkctflqpmnptkckehdv describe(class_1703 var1) throws IllegalArgumentException;
   }

   public static enum bfxqezogxjgsojjjzvw {
      NEED_OPEN,
      WAIT_CONTENT,
      TRANSFER,
      NEED_REOPEN,
      VERIFY,
      NEED_ITEM,
      NEED_SPACE,
      COMPLETE,
      FAILED;
   }

   public record bkctflqpmnptkckehdv(
      List<Integer> targets, List<Integer> sources, Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> wanted, boolean crafter, Set<Integer> disabled
   ) {
      public bkctflqpmnptkckehdv(
         List<Integer> targets, List<Integer> sources, Map<Integer, bcagoqqwlnidbzurbkg.bvvjsfohvxmiundfxqx> wanted, boolean crafter, Set<Integer> disabled
      ) {
         targets = List.copyOf(targets);
         sources = List.copyOf(sources);
         wanted = Map.copyOf(wanted);
         disabled = Set.copyOf(disabled);
         this.targets = targets;
         this.sources = sources;
         this.wanted = wanted;
         this.crafter = crafter;
         this.disabled = disabled;
      }
   }
}
