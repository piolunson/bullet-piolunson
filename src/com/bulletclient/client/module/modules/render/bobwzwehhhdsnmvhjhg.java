package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bhnyobjszccctklbxfm;
import com.bulletclient.client.util.bkdxymtukwmadcugxhg;
import com.bulletclient.client.util.blmdkfjrigjwuxylszp;
import com.bulletclient.client.util.bpcylktsnloejmpukwm;
import com.bulletclient.client.util.bwsrtfwoupxrakocijp;
import com.bulletclient.client.util.byujcccqxqocacdifvs;
import com.bulletclient.client.util.bzolbsywmzgaajpixvz;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2477;
import net.minecraft.class_332;
import net.minecraft.class_638;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix3x2fStack;

public final class bobwzwehhhdsnmvhjhg extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bobwzwehhhdsnmvhjhg bmyypkvgkhjloooygat;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdxdrplqzvrxmkoalbv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwcjjnajtwhsfeaxqhl = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Filter", "All", "All", "Valuables", "Equipment")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfsiqdknazdemievvvd = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Color Mode", "Rarity", "Rarity", "Theme", "Custom")
   );
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx byimfzurjkrbsvnxeyv = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Tint", 0.46F, 0.79F, 0.95F),
      () -> "Custom".equals(this.bfsiqdknazdemievvvd.bftnhtyrririhlmzfns())
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btrxmfetjeyeyfriwwx = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Name Tags", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bqodakircjoywlgtmbt = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Label Mode", "Icon + Name", "Icon + Name", "Name Only")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blzrianczotcgxycevg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Stack Counts", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkcvufsxsixbzcymzqm = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Distance", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnaxeqghtidnoqqalzf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Merge Nearby Stacks", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bthajigzhgrbliemxrw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Declutter", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsfgvjkzosieqiolbld = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Soft Halo", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnrnqglpuohcgsdqrwq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Corner Markers", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdaacalalaypibaxgkg = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Animations", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdyeovtwhebxuuqkdqp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Details On Aim", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bloqxzuwozlnikfmabx = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Distance", 96.0, 8.0, 256.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdatakrkgxekxwsrtxq = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Merge Radius", 1.75, 0.5, 4.0, false, 0.25)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bycxmgqlvcbcxpnnbcw = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Label Scale", 1.0, 0.65, 1.75, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bokdsdlgclitcgyoxjb = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Items", 256.0, 32.0, 512.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkmlkveidqkgkdrlnox = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Markers", 64.0, 8.0, 128.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bkgvpcaefefxuzpmrai = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Labels", 24.0, 4.0, 48.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxuayjgeihwbmlnrlvd = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Count", 1.0, 1.0, 64.0, true)
   );
   private class_638 bpajcmtmpxydiatutue;
   private Object bssjifcbliuubueddkh;
   private Object brtrqdjaojhkiehriqq;
   private List<bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr> birzjbvgoyqsvexepmm = List.of();
   private Map<Integer, bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr> bezhmcwewvjkwdkoalw = new HashMap();
   private Object bwanqlkddzifhxdwdrk;
   private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bqiufwofldttzpiaunc;
   private final Map<Integer, Float> bswsdbdcbwcppnjssfx = new HashMap();
   private long bgmrdqhzwmqjfafxfdi;
   private static final double[] bztctjxvjetyzvpsopp = new double[25];
   private static final double[] bvgxdipddlcemnnbdrf = new double[25];

   public bobwzwehhhdsnmvhjhg() {
      super(
         "ItemESP",
         "Highlights received ground loot with compact icons, rarity, counts and aim details",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bmyypkvgkhjloooygat = this;
   }

   public static bobwzwehhhdsnmvhjhg bpyikqyccwtxvjswhbn() {
      return bmyypkvgkhjloooygat;
   }

   private boolean bkrzwlomnlttffwvpoh() {
      return "Icon + Name".equals(this.bqodakircjoywlgtmbt.bftnhtyrririhlmzfns());
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bqiufwofldttzpiaunc == null ? "" : this.bqiufwofldttzpiaunc.targets.size() + " piles";
   }

   public void bahraerkqpwqtvjctou() {
      if (!this.blnkycjhotsdbmeggss()
         || this.bxlmatrogqhhngijwkl.field_1687 != this.bpajcmtmpxydiatutue
         || this.bxlmatrogqhhngijwkl.method_1562() != this.bssjifcbliuubueddkh
         || this.bxlmatrogqhhngijwkl.field_1724 != this.brtrqdjaojhkiehriqq) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bpajcmtmpxydiatutue = null;
      this.bssjifcbliuubueddkh = null;
      this.brtrqdjaojhkiehriqq = null;
      this.birzjbvgoyqsvexepmm = List.of();
      this.bqiufwofldttzpiaunc = null;
      this.bezhmcwewvjkwdkoalw.clear();
      this.bwanqlkddzifhxdwdrk = null;
      this.bswsdbdcbwcppnjssfx.clear();
      this.bgmrdqhzwmqjfafxfdi = 0L;
      bkdxymtukwmadcugxhg.bupjcdexpmkvgzzrtxp();
   }

   private boolean bdtsnufgzuzaqvxivlt() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         if (this.bpajcmtmpxydiatutue != this.bxlmatrogqhhngijwkl.field_1687
            || this.bssjifcbliuubueddkh != this.bxlmatrogqhhngijwkl.method_1562()
            || this.brtrqdjaojhkiehriqq != this.bxlmatrogqhhngijwkl.field_1724) {
            this.bobwzwehhhdsnmvhjhg();
            this.bpajcmtmpxydiatutue = this.bxlmatrogqhhngijwkl.field_1687;
            this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
            this.brtrqdjaojhkiehriqq = this.bxlmatrogqhhngijwkl.field_1724;
         }

         return true;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bdtsnufgzuzaqvxivlt()) {
         class_2477 var1 = class_2477.method_10517();
         if (this.bwanqlkddzifhxdwdrk != var1) {
            this.bezhmcwewvjkwdkoalw.clear();
            this.bwanqlkddzifhxdwdrk = var1;
         }

         ArrayList var2 = new ArrayList();
         class_243 var3 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_71156();
         double var4 = this.bloqxzuwozlnikfmabx.bhjfvyxsgudcgswdbor() + 4.0;
         int var6 = 0;

         for (class_1297 var8 : this.bpajcmtmpxydiatutue.method_18112()) {
            if (++var6 > 8192) {
               break;
            }

            if (var8 instanceof class_1542 var9 && !var9.method_31481() && var9.method_5805()) {
               class_1799 var10 = var9.method_6983();
               if (!var10.method_7960() && var10.method_7947() >= this.bxuayjgeihwbmlnrlvd.bgchnprwtirmjdwzuhn() && this.boqdqcsleionnxvtguc(var10)) {
                  double var11 = var3.method_1022(var9.method_73189());
                  if (!(var11 > var4)) {
                     var2.add(new bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(var9, null, var10, bwsrtfwoupxrakocijp.bxanmmhnpahbrczmxmt(var10), var11, "", 0));
                  }
               }
            }
         }

         var2.sort(
            Comparator.comparingInt(bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr::priority)
               .reversed()
               .thenComparingDouble(bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr::distance)
               .thenComparingInt(var0 -> var0.entity.method_5628())
         );
         ArrayList var15 = new ArrayList();
         HashMap var16 = new HashMap();

         for (bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr var18 : var2.subList(0, Math.min(this.bokdsdlgclitcgyoxjb.bgchnprwtirmjdwzuhn(), var2.size()))) {
            bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr var19 = (bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr)this.bezhmcwewvjkwdkoalw.get(var18.entity.method_5628());
            boolean var12 = var19 != null && var19.entity == var18.entity && var19.key.matches(var18.stack);
            class_1799 var13 = var12 && var19.stack.method_7947() == var18.stack.method_7947() ? var19.stack : var18.stack.method_7972();
            bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr var14 = new bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(
               var18.entity,
               var12 ? var19.key : new bwsrtfwoupxrakocijp.bkctflqpmnptkckehdv(var13),
               var13,
               var18.priority,
               var18.distance,
               var12 ? var19.name : var13.method_7964().getString(),
               var12 ? var19.enchantments : bwsrtfwoupxrakocijp.bzasaihdbjxonxhsoky(var13)
            );
            var15.add(var14);
            var16.put(var18.entity.method_5628(), var14);
         }

         this.birzjbvgoyqsvexepmm = List.copyOf(var15);
         this.bezhmcwewvjkwdkoalw = var16;
      }
   }

   private boolean boqdqcsleionnxvtguc(class_1799 var1) {
      String var2 = this.bwcjjnajtwhsfeaxqhl.bftnhtyrririhlmzfns();

      return switch (var2) {
         case "Valuables" -> bwsrtfwoupxrakocijp.bqxsflxqfxassmhtdkz(var1);
         case "Equipment" -> bwsrtfwoupxrakocijp.bxlrbwggitbjmynjyzm(var1);
         default -> true;
      };
   }

   private int bxqaqxbggecehklvviz(class_1799 var1) {
      if ("Theme".equals(this.bfsiqdknazdemievvvd.bftnhtyrririhlmzfns())) {
         return bxlrbwggitbjmynjyzm.accent() | 0xFF000000;
      } else {
         return "Custom".equals(this.bfsiqdknazdemievvvd.bftnhtyrririhlmzfns())
            ? 0xFF000000
               | Math.round(this.byimfzurjkrbsvnxeyv.bpvqghyyqcbnbqxnzhb() * 255.0F) << 16
               | Math.round(this.byimfzurjkrbsvnxeyv.bdbvqfgrrnlykvtdejv() * 255.0F) << 8
               | Math.round(this.byimfzurjkrbsvnxeyv.bceshbgawqaxmizvrdy() * 255.0F)
            : bhnyobjszccctklbxfm.bxmscqsqtifqreiblga(var1.method_7932().ordinal());
      }
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bdtsnufgzuzaqvxivlt()) {
         bpcylktsnloejmpukwm.brtrqdjaojhkiehriqq(var1);
         bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var2 = bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv(var1.worldState().field_63082);
         if (var2 == null) {
            this.bqiufwofldttzpiaunc = null;
         } else {
            this.bqiufwofldttzpiaunc = this.bkctflqpmnptkckehdv(var2);
            bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bdxdrplqzvrxmkoalbv.bmwcsftxhkayxvxszyk());
            bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);

            try {
               int var3 = Math.min(this.bkmlkveidqkgkdrlnox.bgchnprwtirmjdwzuhn(), this.bqiufwofldttzpiaunc.targets.size());
               double var4 = this.bdaacalalaypibaxgkg.bmwcsftxhkayxvxszyk() ? 0.88 + 0.12 * Math.sin(System.nanoTime() / 1.0E9 * 1.8) : 1.0;

               for (int var6 = 0; var6 < var3; var6++) {
                  bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx var7 = (bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx)this.bqiufwofldttzpiaunc.targets.get(var6);
                  class_243 var8 = var7.position;
                  class_238 var9 = var7.item.entity.method_5829().method_997(var8.method_1020(var7.item.entity.method_73189())).method_1014(0.055);
                  if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var9)) {
                     if (this.bnrnqglpuohcgsdqrwq.bmwcsftxhkayxvxszyk()) {
                        bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(
                           var1.matrices(), (class_4598)var1.consumers(), var9, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var7.color, 0.82F), 1.25F, 0.28F
                        );
                     }

                     if (this.bsfgvjkzosieqiolbld.bmwcsftxhkayxvxszyk()) {
                        class_243 var10 = var8.method_1031(0.0, 0.015, 0.0);
                        double var11 = (0.28 + Math.min(0.14, Math.log1p(var7.group.members().size()) * 0.045)) * var4;
                        ArrayList var13 = new ArrayList(25);

                        for (int var14 = 0; var14 <= 24; var14++) {
                           var13.add(var10.method_1031(bztctjxvjetyzvpsopp[var14] * var11, 0.0, bvgxdipddlcemnnbdrf[var14] * var11));
                        }

                        float[] var18 = new float[var13.size()];
                        Arrays.fill(var18, 1.0F);
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                           var1.matrices(), (class_4598)var1.consumers(), var13, var18, 0.06F, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var7.color, 0.24F), true
                        );
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                           var1.matrices(), (class_4598)var1.consumers(), var13, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var7.color, 0.65F), 1.1F
                        );
                     }
                  }
               }
            } finally {
               bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
            }
         }
      }
   }

   private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var1) {
      int var2 = this.bxlmatrogqhhngijwkl.method_22683().method_4489();
      int var3 = this.bxlmatrogqhhngijwkl.method_22683().method_4506();
      float var4 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
      HashMap var5 = new HashMap();
      ArrayList var6 = new ArrayList();
      blmdkfjrigjwuxylszp var7 = this.bdxdrplqzvrxmkoalbv.bmwcsftxhkayxvxszyk()
         ? null
         : blmdkfjrigjwuxylszp.bkctflqpmnptkckehdv(this.bpajcmtmpxydiatutue, 4096);

      for (bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr var9 : this.birzjbvgoyqsvexepmm) {
         if (!var9.entity.method_31481() && var9.entity.method_5805() && var9.entity.method_73183() == this.bpajcmtmpxydiatutue) {
            class_1799 var10 = var9.entity.method_6983();
            if (!var10.method_7960()
               && var10.method_7947() >= this.bxuayjgeihwbmlnrlvd.bgchnprwtirmjdwzuhn()
               && var9.key.matches(var10)
               && this.boqdqcsleionnxvtguc(var10)) {
               class_243 var11 = var9.entity.method_30950(var4);
               double var12 = var1.camera().method_1022(var11);
               if (!(var12 > this.bloqxzuwozlnikfmabx.bhjfvyxsgudcgswdbor()) && !(var12 < 0.25)) {
                  class_243 var14 = var11.method_1031(0.0, 0.35, 0.0);
                  if (var1.project(var14, var2, var3) != null
                     && (
                        var7 == null
                           || var7.bkctflqpmnptkckehdv(
                                    var1.camera(), var11.method_1031(0.0, 0.125, 0.0), class_3960.field_23142, this.bxlmatrogqhhngijwkl.field_1724
                                 )
                                 .status()
                              == blmdkfjrigjwuxylszp.bfxqezogxjgsojjjzvw.CLEAR
                     )) {
                     var5.put(var9.entity.method_5628(), var9);
                     var6.add(
                        new bzolbsywmzgaajpixvz.benumylyzzmtucdkghr(
                           var9.entity.method_5628(), var9.key, var11.field_1352, var11.field_1351, var11.field_1350, var10.method_7947(), var9.priority, var12
                        )
                     );
                  }
               }
            }
         }
      }

      List var40 = bzolbsywmzgaajpixvz.bkctflqpmnptkckehdv(
         var6, this.bnaxeqghtidnoqqalzf.bmwcsftxhkayxvxszyk() ? this.bdatakrkgxekxwsrtxq.bhjfvyxsgudcgswdbor() : 0.0, 512
      );
      ArrayList var41 = new ArrayList();
      bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx var42 = null;
      double var43 = 324.0;

      for (bzolbsywmzgaajpixvz.bfxqezogxjgsojjjzvw var45 : var40) {
         bzolbsywmzgaajpixvz.benumylyzzmtucdkghr var15 = var45.anchor();
         class_243 var16 = new class_243(var15.x(), var15.y(), var15.z());
         byujcccqxqocacdifvs.bkctflqpmnptkckehdv var17 = var1.project(var16.method_1031(0.0, 0.35, 0.0), var2, var3);
         if (var17 != null) {
            bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx var18 = new bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx(
               var45,
               (bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr)var5.get(var15.id()),
               var16,
               var17,
               this.bxqaqxbggecehklvviz(((bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr)var5.get(var15.id())).stack)
            );
            var41.add(var18);
            double var19 = var17.x() - var2 * 0.5;
            double var21 = var17.y() - var3 * 0.5;
            double var23 = var19 * var19 + var21 * var21;
            if (var23 < var43) {
               var42 = var18;
               var43 = var23;
            }
         }
      }

      long var44 = System.nanoTime();
      double var46 = this.bgmrdqhzwmqjfafxfdi == 0L ? 0.016666666666666666 : (var44 - this.bgmrdqhzwmqjfafxfdi) / 1.0E9;
      this.bgmrdqhzwmqjfafxfdi = var44;
      double var47 = byujcccqxqocacdifvs.benumylyzzmtucdkghr(this.bycxmgqlvcbcxpnnbcw.bhjfvyxsgudcgswdbor(), var2, var3);
      ArrayList var48 = new ArrayList();
      ArrayList var20 = new ArrayList();
      var20.addAll(bsxubcxqdnuuobulofm.bscnexyoapxnwhjtcif());
      byujcccqxqocacdifvs.benumylyzzmtucdkghr var49 = bpcylktsnloejmpukwm.rectangle();
      if (var49 != null) {
         var20.add(var49);
      }

      if (this.bdyeovtwhebxuuqkdqp.bmwcsftxhkayxvxszyk() && var42 != null && var49 == null) {
         byujcccqxqocacdifvs.benumylyzzmtucdkghr var22 = bpzotoruksazpirqayu(var2, var3);
         if (var22 != null) {
            var20.add(var22);
         }
      }

      HashSet var50 = new HashSet();
      ArrayList var51 = new ArrayList(var41);
      if (var42 != null) {
         var51.remove(var42);
         var51.addFirst(var42);
      }

      if (this.btrxmfetjeyeyfriwwx.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1772 != null && var2 >= 480 && var3 >= 180) {
         for (bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx var25 : var51) {
            if (var48.size() >= this.bkgvpcaefefxuzpmrai.bgchnprwtirmjdwzuhn()) {
               break;
            }

            String var26 = this.blzrianczotcgxycevg.bmwcsftxhkayxvxszyk() ? "x" + bhnyobjszccctklbxfm.bcyeaqzclempixplgps(var25.group.count()) : "";
            int var27 = this.bkrzwlomnlttffwvpoh() ? 26 : 7;
            int var28 = var26.isEmpty() ? 0 : this.bxlmatrogqhhngijwkl.field_1772.method_1727(var26) + 7;
            int var29 = Math.max(90, Math.min(172, var27 + this.bxlmatrogqhhngijwkl.field_1772.method_1727(var25.item.name) + var28 + 12));
            var29 = Math.min(var29, (int)(Math.min(250.0, var2 * 0.25) / var47));
            int var30 = (int)Math.ceil(var29 * var47);
            int var31 = (int)Math.ceil(31.0 * var47);
            int var32 = (int)Math.ceil(6.0 * var47);
            byujcccqxqocacdifvs.benumylyzzmtucdkghr var33 = byujcccqxqocacdifvs.bkctflqpmnptkckehdv(
               var25.point, var30 + var32 * 2, var31 + var32 * 2, var2, var3, var20, this.bthajigzhgrbliemxrw.bmwcsftxhkayxvxszyk()
            );
            if (var33 != null) {
               byujcccqxqocacdifvs.benumylyzzmtucdkghr var34 = new byujcccqxqocacdifvs.benumylyzzmtucdkghr(var33.x() + var32, var33.y() + var32, var30, var31);
               var20.add(var33);
               int var35 = var25.group.anchor().id();
               var50.add(var35);
               float var36 = byujcccqxqocacdifvs.bkctflqpmnptkckehdv(
                  (Float)this.bswsdbdcbwcppnjssfx.getOrDefault(var35, 0.0F), var46, this.bdaacalalaypibaxgkg.bmwcsftxhkayxvxszyk()
               );
               this.bswsdbdcbwcppnjssfx.put(var35, var36);
               String var37 = bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
                  this.bxlmatrogqhhngijwkl.field_1772, var25.item.name, Math.max(8, var29 - var27 - var28 - 12)
               );
               ArrayList var38 = new ArrayList();
               if (this.bkcvufsxsixbzcymzqm.bmwcsftxhkayxvxszyk()) {
                  var38.add(bhnyobjszccctklbxfm.brtrqdjaojhkiehriqq(var25.group.anchor().distance()));
               }

               if (var25.group.members().size() > 1) {
                  var38.add(var25.group.members().size() + " stacks");
               }

               if (var25.item.enchantments > 0) {
                  var38.add("enchanted");
               }

               if (var38.isEmpty()) {
                  var38.add(var25.item.stack.method_7932().name().toLowerCase(Locale.ROOT));
               }

               String var39 = bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(this.bxlmatrogqhhngijwkl.field_1772, String.join(" / ", var38), var29 - var27 - 7);
               var48.add(new bobwzwehhhdsnmvhjhg.bfxqezogxjgsojjjzvw(var25, var34, var29, var47, var36, var37, var26, var28, var39));
            }
         }
      }

      this.bswsdbdcbwcppnjssfx.keySet().retainAll(var50);
      return new bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv(var44, List.copyOf(var41), List.copyOf(var48), var42);
   }

   public void bfxqezogxjgsojjjzvw(class_332 var1) {
      if (this.bdtsnufgzuzaqvxivlt()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.field_1772 != null
         && this.bqiufwofldttzpiaunc != null) {
         if (System.nanoTime() - this.bqiufwofldttzpiaunc.capturedAt <= 500000000L) {
            Matrix3x2fStack var2 = var1.method_51448();
            var2.pushMatrix();
            var2.scale(1.0F / this.bxlmatrogqhhngijwkl.method_22683().method_4495(), 1.0F / this.bxlmatrogqhhngijwkl.method_22683().method_4495());

            try {
               for (bobwzwehhhdsnmvhjhg.bfxqezogxjgsojjjzvw var4 : this.bqiufwofldttzpiaunc.tags) {
                  if (!var4.target.item.entity.method_31481()) {
                     this.bkctflqpmnptkckehdv(var1, var4);
                  }
               }

               if (this.bdyeovtwhebxuuqkdqp.bmwcsftxhkayxvxszyk()
                  && this.bqiufwofldttzpiaunc.focus != null
                  && !this.bqiufwofldttzpiaunc.focus.item.entity.method_31481()
                  && !bpcylktsnloejmpukwm.bxwbeinnouzmmqpryqu()) {
                  this.bkctflqpmnptkckehdv(var1, this.bqiufwofldttzpiaunc.focus);
               }
            } finally {
               var2.popMatrix();
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bobwzwehhhdsnmvhjhg.bfxqezogxjgsojjjzvw var2) {
      bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx var3 = var2.target;
      int var4 = var3.color;
      int var5 = var2.logicalWidth;
      byujcccqxqocacdifvs.benumylyzzmtucdkghr var6 = var2.rectangle;
      bkctflqpmnptkckehdv(
         var1,
         var3.point.x(),
         var3.point.y(),
         Math.max(var6.x(), Math.min(var6.x() + var6.width(), var3.point.x())),
         Math.max(var6.y(), Math.min(var6.y() + var6.height(), var3.point.y())),
         bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var4, var2.opacity * 0.25F)
      );
      Matrix3x2fStack var7 = var1.method_51448();
      var7.pushMatrix();
      var7.translate(var6.x(), var6.y());
      float var8 = this.bdaacalalaypibaxgkg.bmwcsftxhkayxvxszyk() ? 0.92F + 0.08F * var2.opacity : 1.0F;
      var7.scale((float)var2.scale * var8, (float)var2.scale * var8);

      try {
         if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, 0, 0, var5, 31, 4, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(1174405120, var2.opacity), 5);
         }

         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var1,
            0,
            0,
            var5,
            31,
            5,
            bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(-333437649, var2.opacity),
            bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(-451799779, var2.opacity),
            bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(1884051818, var2.opacity)
         );
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, 0, 5, 2, 21, 1, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var4, var2.opacity));
         int var9 = this.bkrzwlomnlttffwvpoh() ? 26 : 7;
         if (this.bkrzwlomnlttffwvpoh() && var2.opacity > 0.15F) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, 5, 6, 17, 18, 3, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var4, var2.opacity * 0.1F));
            var1.method_51427(var3.item.stack, 6, 7);
         }

         String var10 = var2.badge;
         int var11 = var2.badgeWidth;
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
            var1, this.bxlmatrogqhhngijwkl.field_1772, var2.name, var9, 5, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(-920326, var2.opacity)
         );
         if (!var10.isEmpty()) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(
               var1, var5 - var11 - 4, 3, var11, 12, 3, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var4, var2.opacity * 0.13F)
            );
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
               var1, this.bxlmatrogqhhngijwkl.field_1772, var10, var5 - 7, 5, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(var4, var2.opacity)
            );
         }

         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
            var1, this.bxlmatrogqhhngijwkl.field_1772, var2.subtitle, var9, 17, bhnyobjszccctklbxfm.bsxubcxqdnuuobulofm(-5457719, var2.opacity)
         );
      } finally {
         var7.popMatrix();
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx var2) {
      int var3 = this.bxlmatrogqhhngijwkl.method_22683().method_4489();
      int var4 = this.bxlmatrogqhhngijwkl.method_22683().method_4506();
      if (var3 >= 640 && var4 >= 360) {
         double var5 = Math.min(1.3, Math.min(280.0, var3 * 0.23) / 212.0);
         int var7 = (int)(var3 - 212.0 * var5 - 12.0);
         int var8 = (int)(var4 * 0.19);
         Matrix3x2fStack var9 = var1.method_51448();
         var9.pushMatrix();
         var9.translate(var7, var8);
         var9.scale((float)var5, (float)var5);

         try {
            int var10 = var2.color;
            class_1799 var11 = var2.item.stack;
            if (!com.bulletclient.client.compat.anubis.module.impl.client.bkctflqpmnptkckehdv.buqnhhqfbobpqigaewe()) {
               bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, 0, 0, 212, 76, 6, 1476395008, 6);
            }

            bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, 0, 0, 212, 76, 6, -266460114, -351202019, -2141031028);
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 8, 9, 2, 56, var10);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.bxlmatrogqhhngijwkl.field_1772, var11.method_7932().name() + " LOOT", 17, 7, var10);
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1,
               this.bxlmatrogqhhngijwkl.field_1772,
               bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(this.bxlmatrogqhhngijwkl.field_1772, var2.item.name, 188),
               17,
               20,
               -854533
            );
            if (this.bkrzwlomnlttffwvpoh()) {
               var9.pushMatrix();
               var9.translate(15.0F, 37.0F);
               var9.scale(1.6F, 1.6F);
               var1.method_51427(var11, 0, 0);
               var9.popMatrix();
            }

            int var12 = this.bkrzwlomnlttffwvpoh() ? 47 : 17;
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1, this.bxlmatrogqhhngijwkl.field_1772, "x" + var2.group.count() + " / " + var2.group.members().size() + " stacks", var12, 36, -2497810
            );
            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1,
               this.bxlmatrogqhhngijwkl.field_1772,
               bhnyobjszccctklbxfm.brtrqdjaojhkiehriqq(var2.group.anchor().distance())
                  + " / "
                  + (var2.item.enchantments == 0 ? "no enchantments" : var2.item.enchantments + " enchantments"),
               var12,
               48,
               -5523255
            );
            double var13 = bwsrtfwoupxrakocijp.bppcmjrmxvophcgjrur(var11);
            if (var13 >= 0.0) {
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 47, 63, 150, 2, -13287087);
               bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 47, 63, (int)Math.round(150.0 * var13), 2, var13 < 0.2 ? -1606793 : var10);
            }
         } finally {
            var9.popMatrix();
         }
      }
   }

   private static byujcccqxqocacdifvs.benumylyzzmtucdkghr bpzotoruksazpirqayu(int var0, int var1) {
      if (var0 >= 640 && var1 >= 360) {
         double var2 = Math.min(1.3, Math.min(280.0, var0 * 0.23) / 212.0);
         int var4 = (int)Math.ceil(9.0 * var2);
         return new byujcccqxqocacdifvs.benumylyzzmtucdkghr(
            (int)(var0 - 212.0 * var2 - 12.0) - var4,
            (int)(var1 * 0.19) - var4,
            (int)Math.ceil(212.0 * var2) + var4 * 2,
            (int)Math.ceil(76.0 * var2) + var4 * 2
         );
      } else {
         return null;
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, double var1, double var3, double var5, double var7, int var9) {
      double var10 = Math.hypot(var5 - var1, var7 - var3);
      if (Double.isFinite(var10) && !(var10 < 1.0)) {
         Matrix3x2fStack var12 = var0.method_51448();
         var12.pushMatrix();
         var12.translate((float)var1, (float)var3);
         var12.rotate((float)Math.atan2(var7 - var3, var5 - var1));
         var0.method_25294(0, 0, (int)Math.ceil(var10), 1, var9);
         var12.popMatrix();
      }
   }

   static {
      for (int var0 = 0; var0 < 24; var0++) {
         double var1 = var0 * Math.PI * 2.0 / 24.0;
         bztctjxvjetyzvpsopp[var0] = Math.cos(var1);
         bvgxdipddlcemnnbdrf[var0] = Math.sin(var1);
      }

      bztctjxvjetyzvpsopp[24] = bztctjxvjetyzvpsopp[0];
      bvgxdipddlcemnnbdrf[24] = bvgxdipddlcemnnbdrf[0];
   }

   private record benumylyzzmtucdkghr(
      class_1542 entity, bwsrtfwoupxrakocijp.bkctflqpmnptkckehdv key, class_1799 stack, int priority, double distance, String name, int enchantments
   ) {
   }

   private record bfxqezogxjgsojjjzvw(
      bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx target,
      byujcccqxqocacdifvs.benumylyzzmtucdkghr rectangle,
      int logicalWidth,
      double scale,
      float opacity,
      String name,
      String badge,
      int badgeWidth,
      String subtitle
   ) {
   }

   private record bkctflqpmnptkckehdv(
      long capturedAt,
      List<bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx> targets,
      List<bobwzwehhhdsnmvhjhg.bfxqezogxjgsojjjzvw> tags,
      bobwzwehhhdsnmvhjhg.bvvjsfohvxmiundfxqx focus
   ) {
   }

   private record bvvjsfohvxmiundfxqx(
      bzolbsywmzgaajpixvz.bfxqezogxjgsojjjzvw group,
      bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr item,
      class_243 position,
      byujcccqxqocacdifvs.bkctflqpmnptkckehdv point,
      int color
   ) {
   }
}
