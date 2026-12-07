package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bftnhtyrririhlmzfns;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgolqzmnimxmyfggbns;
import com.bulletclient.client.util.bvnzeoacxveukyzsydh;
import com.bulletclient.client.util.bydgkcmyyijnvwtrcmc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_742;

public final class batqmzqcbmuzfjtbnmu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static batqmzqcbmuzfjtbnmu bqilwylicwthchgegoy;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bvktctbsiwwsamefjnk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Style", "Drift", bftnhtyrririhlmzfns.bjmgdewlwmelijbjdhk())
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bszpjotdxwjtmmzjlbw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Particle Physics", "Scatter", "Gravity", "Scatter"),
      () -> this.bvktctbsiwwsamefjnk.bzasaihdbjxonxhsoky("Particles")
   );
   private final bftnhtyrririhlmzfns.benumylyzzmtucdkghr bqwzptuykmldnoasske = new bftnhtyrririhlmzfns.benumylyzzmtucdkghr();
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bogldalofrdqmaowqqy = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw blfpkhzqichxicqjppn = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Palette", "Theme", "Theme", "Custom")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btxavaxdpzdhlxiwmlw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Intensity", 0.85, 0.1, 1.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvotmssyxtqhtyszpuj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("My Kills Only", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxalklqeytpchwbamjz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Hit Memory", 5.0, 1.0, 15.0, false, 0.5), this.bvotmssyxtqhtyszpuj::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buvrjxbywvszsjrrfbf = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Duration", 2.5, 0.5, 12.0, false, 0.5)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brmiwcwmaqkfefzqrdy = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Size", 1.0, 0.5, 2.0, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzoqyrumjjqcqvldupg = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Range", 48.0, 8.0, 96.0, true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bnqswhwqeouqrenlbfk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Detail", "High", "Low", "Normal", "High")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bkvvagjwfsexcwkxldu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", "soul_color", 0.76F, 0.26F, 1.0F),
      () -> this.blfpkhzqichxicqjppn.bzasaihdbjxonxhsoky("Custom")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhfyoatjvjhirvwqnxj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", false)
   );
   private final List<batqmzqcbmuzfjtbnmu.bfxqezogxjgsojjjzvw> bzmazyekxpwozullbzz = new ArrayList();
   private final Set<UUID> brjtmawdqonyoisojjx = new HashSet();
   private final Set<UUID> baljjjfrdgtcpwoyavb = new HashSet();
   private final Map<UUID, batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv> bwlbfijwgepbliveowl = new HashMap();
   private final Map<UUID, batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr> bonxuffcfeadzskqdfh = new LinkedHashMap();
   private final Map<UUID, Long> bgguywayogvowxhdlse = new LinkedHashMap();
   private long bzsihsaryiawtnhhtzr;
   private Object bhlirdpwiycwfdxdtar;
   private Object bssjifcbliuubueddkh;

   public batqmzqcbmuzfjtbnmu() {
      super(
         "KillEffects",
         "Lightning columns and luminous particles around defeated players",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.VISUALS,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bqilwylicwthchgegoy = this;
      this.bogldalofrdqmaowqqy.benumylyzzmtucdkghr(() -> false);
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Kill Effect Revision", "kill_effect_revision", 1.0, 0.0, 1.0, true, 1.0), () -> false
      );
   }

   public boolean bdleevxvshvexibubff(String var1) {
      if (!"Showcase".equals(var1) && !"Competitive".equals(var1) && !"Minimal".equals(var1)) {
         return false;
      } else {
         boolean var2 = "Showcase".equals(var1);
         boolean var3 = "Minimal".equals(var1);
         this.blfpkhzqichxicqjppn.bxlrbwggitbjmynjyzm("Theme");
         this.btxavaxdpzdhlxiwmlw.bvgzgwrclrwtmyyzdmz(var3 ? 0.45 : (var2 ? 0.85 : 0.65));
         this.brmiwcwmaqkfefzqrdy.bvgzgwrclrwtmyyzdmz(var2 ? 1.05 : 0.85);
         this.buvrjxbywvszsjrrfbf.bvgzgwrclrwtmyyzdmz(var2 ? 3.0 : 2.5);
         this.bnqswhwqeouqrenlbfk.bxlrbwggitbjmynjyzm(var2 ? "High" : "Normal");
         this.bogldalofrdqmaowqqy.bdyoawrbljahdmcyqqi(false);
         return true;
      }
   }

   public static void babahzfpygqcotfqyis(class_1297 var0) {
      batqmzqcbmuzfjtbnmu var1 = bqilwylicwthchgegoy;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bvdixwcecgjwapagaoh()) {
         var1.buytcixyopekqravhsl();
         if (var0 instanceof class_742 var2 && var1.bxlmatrogqhhngijwkl.field_1724 != null && var2 != var1.bxlmatrogqhhngijwkl.field_1724) {
            var1.brtrqdjaojhkiehriqq(var2);
         }
      }
   }

   public static void bdweqfedteebsuatzjt(int var0, int var1) {
      batqmzqcbmuzfjtbnmu var2 = bqilwylicwthchgegoy;
      if (var2 != null && var2.blnkycjhotsdbmeggss() && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bvdixwcecgjwapagaoh()) {
         var2.buytcixyopekqravhsl();
         if (var2.bxlmatrogqhhngijwkl.field_1724 != null && var2.bxlmatrogqhhngijwkl.field_1687 != null) {
            class_1297 var3 = var2.bxlmatrogqhhngijwkl.field_1687.method_8469(var0);
            UUID var4 = var3 instanceof class_742 ? var3.method_5667() : null;
            if (var4 == null) {
               for (batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr var6 : var2.bonxuffcfeadzskqdfh.values()) {
                  if (var6.entityId == var0) {
                     var4 = var6.uuid;
                     break;
                  }
               }
            }

            if (var4 != null && !var4.equals(var2.bxlmatrogqhhngijwkl.field_1724.method_5667())) {
               class_1297 var7 = var2.bxlmatrogqhhngijwkl.field_1687.method_8469(var1);
               var2.bwlbfijwgepbliveowl
                  .put(
                     var4,
                     new batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv(
                        var7 instanceof class_742, var1 == var2.bxlmatrogqhhngijwkl.field_1724.method_5628(), System.nanoTime()
                     )
                  );
            }
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bupjcdexpmkvgzzrtxp();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bupjcdexpmkvgzzrtxp();
   }

   private void bupjcdexpmkvgzzrtxp() {
      this.bzmazyekxpwozullbzz.clear();
      this.brjtmawdqonyoisojjx.clear();
      this.baljjjfrdgtcpwoyavb.clear();
      this.bwlbfijwgepbliveowl.clear();
      this.bonxuffcfeadzskqdfh.clear();
      this.bgguywayogvowxhdlse.clear();
      this.bzsihsaryiawtnhhtzr = System.currentTimeMillis();
      this.bqwzptuykmldnoasske.bupjcdexpmkvgzzrtxp();
      this.bhlirdpwiycwfdxdtar = null;
      this.bssjifcbliuubueddkh = null;
   }

   private void buytcixyopekqravhsl() {
      if (this.bhlirdpwiycwfdxdtar != this.bxlmatrogqhhngijwkl.field_1687 || this.bssjifcbliuubueddkh != this.bxlmatrogqhhngijwkl.method_1562()) {
         this.bupjcdexpmkvgzzrtxp();
         this.bhlirdpwiycwfdxdtar = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.buytcixyopekqravhsl();
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         HashSet var1 = new HashSet();

         for (class_742 var3 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (var3 != this.bxlmatrogqhhngijwkl.field_1724) {
               UUID var4 = var3.method_5667();
               var1.add(var4);
               if (var3.method_6032() > 0.0F && !var3.method_29504()) {
                  if (!this.bonxuffcfeadzskqdfh.containsKey(var4)) {
                     this.brjtmawdqonyoisojjx.add(var4);
                     this.baljjjfrdgtcpwoyavb.remove(var4);
                  }
               } else if (this.brjtmawdqonyoisojjx.remove(var4)) {
                  this.brtrqdjaojhkiehriqq(var3);
               }
            }
         }

         this.brjtmawdqonyoisojjx.retainAll(var1);
         this.baljjjfrdgtcpwoyavb.retainAll(var1);
         long var12 = System.nanoTime();
         Iterator var13 = this.bonxuffcfeadzskqdfh.entrySet().iterator();

         while (var13.hasNext()) {
            batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr var5 = (batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr)((Entry)var13.next()).getValue();
            if (this.bxlmatrogqhhngijwkl.field_1687.method_75260() >= var5.readyTick) {
               var13.remove();
               batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv var6 = (batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv)this.bwlbfijwgepbliveowl.remove(var5.uuid);
               long var7 = brdmrfeixepxqautxdi.btewvctgzwuxdhjclwb(var5.uuid);
               long var9 = Math.max(this.bzsihsaryiawtnhhtzr, (Long)this.bgguywayogvowxhdlse.getOrDefault(var5.uuid, 0L));
               boolean var11 = bydgkcmyyijnvwtrcmc.bkctflqpmnptkckehdv(
                  var6 != null && var6.playerSource,
                  var6 != null && var6.own,
                  var6 == null ? -1L : (var12 - var6.received) / 1000000L,
                  bydgkcmyyijnvwtrcmc.bgwhwihbukxgcmfkmlw(System.currentTimeMillis(), var7, var9),
                  (long)(this.bxalklqeytpchwbamjz.bhjfvyxsgudcgswdbor() * 1000.0)
               );
               if (this.bgguywayogvowxhdlse.size() >= 256) {
                  this.bgguywayogvowxhdlse.remove(this.bgguywayogvowxhdlse.keySet().iterator().next());
               }

               this.bgguywayogvowxhdlse.put(var5.uuid, var5.observedMillis);
               if (!this.bvotmssyxtqhtyszpuj.bmwcsftxhkayxvxszyk() || var11) {
                  if (this.bzmazyekxpwozullbzz.size() >= 3) {
                     this.bzmazyekxpwozullbzz.removeFirst();
                  }

                  this.bzmazyekxpwozullbzz.add(var5.soul);
               }
            }
         }

         this.bwlbfijwgepbliveowl
            .entrySet()
            .removeIf(
               var4x -> !var1.contains(var4x.getKey()) && !this.bonxuffcfeadzskqdfh.containsKey(var4x.getKey())
                  || var12 - ((batqmzqcbmuzfjtbnmu.bkctflqpmnptkckehdv)var4x.getValue()).received > 15000000000L
            );
         long var14 = System.currentTimeMillis();
         this.bgguywayogvowxhdlse.entrySet().removeIf(var2 -> var14 - (Long)var2.getValue() > 15000L);
         this.bmmkgxmjvlxlvmqsszn(System.nanoTime());
      }
   }

   private void brtrqdjaojhkiehriqq(class_742 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && !this.baljjjfrdgtcpwoyavb.contains(var1.method_5667())) {
         if (!(
            this.bxlmatrogqhhngijwkl.field_1724.method_5858(var1)
               > this.bzoqyrumjjqcqvldupg.bhjfvyxsgudcgswdbor() * this.bzoqyrumjjqcqvldupg.bhjfvyxsgudcgswdbor()
         )) {
            long var2 = System.nanoTime();
            this.bmmkgxmjvlxlvmqsszn(var2);
            this.baljjjfrdgtcpwoyavb.add(var1.method_5667());
            this.brjtmawdqonyoisojjx.remove(var1.method_5667());
            if (this.bonxuffcfeadzskqdfh.size() >= 16) {
               this.bonxuffcfeadzskqdfh.remove(this.bonxuffcfeadzskqdfh.keySet().iterator().next());
            }

            batqmzqcbmuzfjtbnmu.bfxqezogxjgsojjjzvw var4 = new batqmzqcbmuzfjtbnmu.bfxqezogxjgsojjjzvw(
               var1.method_73189(),
               var2,
               var1.method_5667().getLeastSignificantBits(),
               Math.toRadians(-var1.method_36454()),
               (double)var1.method_17682(),
               bftnhtyrririhlmzfns.bqzgxoombcalwexoifg(this.bvktctbsiwwsamefjnk.bftnhtyrririhlmzfns()),
               this.bszpjotdxwjtmmzjlbw.bzasaihdbjxonxhsoky("Gravity")
            );
            this.bonxuffcfeadzskqdfh
               .put(
                  var1.method_5667(),
                  new batqmzqcbmuzfjtbnmu.benumylyzzmtucdkghr(
                     var1.method_5628(), var1.method_5667(), var4, this.bxlmatrogqhhngijwkl.field_1687.method_75260() + 1L, System.currentTimeMillis()
                  )
               );
         }
      }
   }

   private void bmmkgxmjvlxlvmqsszn(long var1) {
      this.bzmazyekxpwozullbzz.removeIf(var3 -> (var1 - var3.start) * 1.0E-9 >= this.buvrjxbywvszsjrrfbf.bhjfvyxsgudcgswdbor());
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      this.buytcixyopekqravhsl();
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var2 = System.nanoTime();
         this.bmmkgxmjvlxlvmqsszn(var2);
         if (!this.bzmazyekxpwozullbzz.isEmpty()) {
            int var4 = this.blfpkhzqichxicqjppn.bzasaihdbjxonxhsoky("Theme")
               ? bxlrbwggitbjmynjyzm.accent()
               : bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.bkvvagjwfsexcwkxldu);
            int var5 = bgolqzmnimxmyfggbns.bgwhwihbukxgcmfkmlw(var4, this.btxavaxdpzdhlxiwmlw.bhjfvyxsgudcgswdbor());
            int var6 = this.bnqswhwqeouqrenlbfk.bzasaihdbjxonxhsoky("High") ? 2 : (this.bnqswhwqeouqrenlbfk.bzasaihdbjxonxhsoky("Normal") ? 1 : 0);
            var6 = this.bzmazyekxpwozullbzz.size() > 1
               ? Math.min(var6, 1)
               : com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.btewvctgzwuxdhjclwb(var6);
            class_243 var7 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg();
            bvnzeoacxveukyzsydh.bhchzcpptyvoksmewkr var8 = bgcwxjkavapwgrndxbe.bluwfuyzwvodhlyqzre();
            double var9 = this.bzoqyrumjjqcqvldupg.bhjfvyxsgudcgswdbor() + 8.0;
            double var11 = this.buvrjxbywvszsjrrfbf.bhjfvyxsgudcgswdbor();
            double var13 = this.brmiwcwmaqkfefzqrdy.bhjfvyxsgudcgswdbor() / 1.88;
            boolean var15 = this.bhfyoatjvjhirvwqnxj.bmwcsftxhkayxvxszyk();
            boolean var16 = false;

            for (batqmzqcbmuzfjtbnmu.bfxqezogxjgsojjjzvw var18 : this.bzmazyekxpwozullbzz) {
               double var19 = var7.method_1025(var18.origin);
               if (!(var19 > var9 * var9)) {
                  int var21 = var19 > 784.0 ? Math.min(var6, 1) : var6;
                  bftnhtyrririhlmzfns.bkctflqpmnptkckehdv(
                     this.bqwzptuykmldnoasske,
                     var18.style,
                     var18.gravity,
                     (var2 - var18.start) * 1.0E-9,
                     var11,
                     var13 * var18.height,
                     var18.yaw,
                     var18.seed,
                     var5,
                     var21
                  );
                  if (this.bqwzptuykmldnoasske.count() != 0) {
                     bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                        var1.matrices(),
                        var1.consumers(),
                        var18.origin,
                        var8,
                        this.bqwzptuykmldnoasske.bpiyjlqzrzyppghhxxb(),
                        this.bqwzptuykmldnoasske.colors(),
                        this.bqwzptuykmldnoasske.count(),
                        var15
                     );
                     var16 = true;
                  }
               }
            }

            if (var16) {
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1.consumers(), var15);
            }
         }
      }
   }

   private record benumylyzzmtucdkghr(int entityId, UUID uuid, batqmzqcbmuzfjtbnmu.bfxqezogxjgsojjjzvw soul, long readyTick, long observedMillis) {
   }

   private record bfxqezogxjgsojjjzvw(
      class_243 origin, long start, long seed, double yaw, double height, bftnhtyrririhlmzfns.bkctflqpmnptkckehdv style, boolean gravity
   ) {
   }

   private record bkctflqpmnptkckehdv(boolean playerSource, boolean own, long received) {
   }
}
