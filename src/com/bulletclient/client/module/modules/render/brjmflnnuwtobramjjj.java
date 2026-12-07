package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bmwotcneisoiblmrzis;
import com.bulletclient.client.ui.buildzptucejjuytrjl;
import com.bulletclient.client.util.bbjytrorpnyzhkjrrpx;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bzbmsbaqeuepsmaowih;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10889;
import net.minecraft.class_1799;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_777;
import net.minecraft.class_7923;
import net.minecraft.class_4597.class_4598;

public class brjmflnnuwtobramjjj extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static brjmflnnuwtobramjjj bktditgpjongyrbknkd;
   private final com.bulletclient.client.module.setting.benumylyzzmtucdkghr bujnyvlwkxbegmopodv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bopjhfdqmvgddbqfdey;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btmtblbhutozhzrarro;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byetkcnxfhokakiwwdo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdtukeyxjeqytszoqvo;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgqudxvwsmmijjznkjy;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjqjonatoheonzlhgjb;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bwyfunssdamuwavdgsk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bitlsvgnsaayphjtene;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brayaomwlohawmxqzxb;
   private final bzbmsbaqeuepsmaowih bptsutyxsouapotamtg = new bzbmsbaqeuepsmaowih();
   private final Set<class_2248> bcyczfacocqojrftacw = Collections.newSetFromMap(new IdentityHashMap());
   private static final int begaptkcfvflgekvmjt = 1024;
   private static final int blzswrbihkwhjmwhqhi = 24;
   private static final int blobcyoffbquydebewa = 32;
   private final List<brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw> bnihnoslmjsqnlaaarx = new ArrayList();
   private final Long2ObjectOpenHashMap<class_2818> bveowaabxcemkxcfnih = new Long2ObjectOpenHashMap();
   private final Set<class_2338> bdrkueuomwlobcjgvzg = new HashSet();
   private final List<brjmflnnuwtobramjjj.bsxubcxqdnuuobulofm> bbbpdexvqnwmihrfyld = new ArrayList();
   private long bludzokvuppnrfqgmfu;
   private static final long bxfldsgtrvaufpisxud = 500L;
   private static final long boxabqdlfmlwcwimgdr = 2000L;
   private static final int bcjmxdkhiyxfeqreyif = 32;
   private static final Map<String, int[]> beqtfvbzdupvyehommy = new HashMap();
   private static final Map<String, String> bdwojummcniuzgpyfuy = new HashMap();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq biyyoprgtynlprqatol;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bibvvzavzovbxtoucbe;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjkipqxhnhgrieinemy;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brvjmdnlkyiyeqmchgc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bukgvmvfopjdnmclhdc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsfvfxsvgototryzbuo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvrihegjtsyvhghvjvp;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnkhwyulosxexhxzdrg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcpibdcxzmeuanpqnfl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgozrwuuncgaplytzip;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bafqazhnszqzqtznmin;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bskpndkgawdvqkdhget;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq brdkibkvygwcgvnuffu;
   private final com.bulletclient.client.module.setting.benumylyzzmtucdkghr bklueqhjgowhfbmrtzu;
   private final LinkedHashMap<class_2338, Boolean> brwjnuilwckqkxpcqze = new LinkedHashMap<class_2338, Boolean>(2000, 0.75F, true) {
      protected boolean removeEldestEntry(Entry<class_2338, Boolean> var1) {
         return this.size() > 2000;
      }
   };
   private final LinkedHashMap<class_2338, brjmflnnuwtobramjjj.benumylyzzmtucdkghr> bgrztgloouueocxlutk = new LinkedHashMap<class_2338, brjmflnnuwtobramjjj.benumylyzzmtucdkghr>(
      512, 0.75F, false
   ) {
      protected boolean removeEldestEntry(Entry<class_2338, brjmflnnuwtobramjjj.benumylyzzmtucdkghr> var1) {
         return this.size() > 512;
      }
   };
   private final LinkedHashMap<class_2338, brjmflnnuwtobramjjj.bvvjsfohvxmiundfxqx> bbnpbkdxckqytmnmzdf = new LinkedHashMap<class_2338, brjmflnnuwtobramjjj.bvvjsfohvxmiundfxqx>(
      512, 0.75F, false
   ) {
      protected boolean removeEldestEntry(Entry<class_2338, brjmflnnuwtobramjjj.bvvjsfohvxmiundfxqx> var1) {
         return this.size() > 512;
      }
   };
   private volatile Set<class_2248> barlwpmjeoniyxxpzds = Collections.emptySet();
   private volatile Set<class_2248> bjcfdzovjfdhxqwpwme = Collections.emptySet();
   private volatile Map<class_2248, Integer> byuczjcygwneczcdbqa = Collections.emptyMap();
   private volatile Map<class_2248, String> bpclsofecflgopylsan = Collections.emptyMap();
   private volatile Predicate<class_2680> bvgixvwrrlochqxvhua = var0 -> false;
   private int bwtmkhqpxjznqghxfsz = Integer.MIN_VALUE;
   private class_1937 bbkiwnstgiamnoblhbe;
   private boolean bvysypvocvoiqwvxwgt = true;
   private class_243 bplhitvzheyzsqorhxo = class_243.field_1353;

   public brjmflnnuwtobramjjj() {
      super(
         "Xray",
         "See through terrain to a whitelist of blocks",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bktditgpjongyrbknkd = this;
      this.bujnyvlwkxbegmopodv = this.add(
         new com.bulletclient.client.module.setting.benumylyzzmtucdkghr(
            "Blocks",
            "diamond_ore",
            "deepslate_diamond_ore",
            "ancient_debris",
            "spawner",
            "gold_ore",
            "deepslate_gold_ore",
            "iron_ore",
            "deepslate_iron_ore",
            "emerald_ore",
            "deepslate_emerald_ore",
            "redstone_ore",
            "deepslate_redstone_ore",
            "lapis_ore",
            "deepslate_lapis_ore",
            "copper_ore",
            "deepslate_copper_ore",
            "coal_ore",
            "deepslate_coal_ore",
            "nether_gold_ore",
            "nether_quartz_ore",
            "chest",
            "trapped_chest",
            "ender_chest",
            "obsidian",
            "crying_obsidian",
            "bedrock",
            "netherite_block"
         )
      );
      this.bopjhfdqmvgddbqfdey = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Outline", true));
      this.btmtblbhutozhzrarro = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Outline Range", 32.0, 4.0, 64.0, true));
      this.byetkcnxfhokakiwwdo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.5, 0.5, 5.0, false, 0.1));
      this.bdtukeyxjeqytszoqvo = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Alpha", 0.9, 0.0, 1.0, false, 0.05));
      this.bgqudxvwsmmijjznkjy = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rainbow", false));
      this.bjqjonatoheonzlhgjb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rainbow Speed", 1.0, 0.1, 10.0, false, 0.1));
      this.bwyfunssdamuwavdgsk = this.add(new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Color", 0.0F, 1.0F, 1.0F));
      this.bitlsvgnsaayphjtene = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Textured Blocks", true));
      this.brayaomwlohawmxqzxb = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Type Labels", true));
      this.biyyoprgtynlprqatol = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Opacity", 0.0, 0.0, 255.0, true));
      this.bibvvzavzovbxtoucbe = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fill", false));
      this.bjkipqxhnhgrieinemy = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Alpha", 0.3, 0.0, 1.0, false, 0.05));
      this.brvjmdnlkyiyeqmchgc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      this.bukgvmvfopjdnmclhdc = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Distance Fade", false));
      this.bsfvfxsvgototryzbuo = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Vein Tracker", false));
      this.bvrihegjtsyvhghvjvp = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vein Alpha", 0.25, 0.0, 1.0, false, 0.05));
      this.bnkhwyulosxexhxzdrg = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chat Notify", false));
      this.bklueqhjgowhfbmrtzu = this.add(
         new com.bulletclient.client.module.setting.benumylyzzmtucdkghr(
            "Notify Blocks",
            "diamond_ore",
            "deepslate_diamond_ore",
            "gold_ore",
            "deepslate_gold_ore",
            "nether_gold_ore",
            "emerald_ore",
            "deepslate_emerald_ore",
            "ancient_debris",
            "spawner"
         ) {
            @Override
            public String brsscgfakuaavfclqov() {
               return "Select Notify";
            }
         }
      );
      this.bcpibdcxzmeuanpqnfl = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify Toast", true));
      this.bgozrwuuncgaplytzip = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify Sound", true));
      this.bafqazhnszqzqtznmin = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify ESP", false));
      this.bskpndkgawdvqkdhget = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify Tracer", true));
      this.brdkibkvygwcgvnuffu = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Notify ESP Time", 15.0, 1.0, 120.0, true));
      this.bklueqhjgowhfbmrtzu.bdyoawrbljahdmcyqqi(() -> {
         this.bvysypvocvoiqwvxwgt = true;
         this.brwjnuilwckqkxpcqze.clear();
         this.bgrztgloouueocxlutk.clear();
      });
      this.bujnyvlwkxbegmopodv.bdyoawrbljahdmcyqqi(() -> {
         this.bnihnoslmjsqnlaaarx.clear();
         this.bdrkueuomwlobcjgvzg.clear();
         this.bbbpdexvqnwmihrfyld.clear();
         this.bludzokvuppnrfqgmfu = 0L;
         this.bvysypvocvoiqwvxwgt = true;
         this.brwjnuilwckqkxpcqze.clear();
         this.bgrztgloouueocxlutk.clear();
         this.bdcslyecsecfoqvxjmr();
      });
   }

   public static brjmflnnuwtobramjjj bveqewouumgwhktgftm() {
      return bktditgpjongyrbknkd;
   }

   public com.bulletclient.client.module.setting.benumylyzzmtucdkghr bpynqxlvyvsuylgrqtg() {
      return this.bujnyvlwkxbegmopodv;
   }

   public int bajhojjupvjvtwzyjgk() {
      return this.biyyoprgtynlprqatol.bgchnprwtirmjdwzuhn();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != this.bbkiwnstgiamnoblhbe) {
         this.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687);
      }

      if (this.bxlmatrogqhhngijwkl.field_1687 != null) {
         if (this.bptsutyxsouapotamtg.bssjifcbliuubueddkh(this.bajhojjupvjvtwzyjgk(), System.nanoTime() / 1000000L)) {
            this.bdcslyecsecfoqvxjmr();
         }
      }
   }

   public boolean bvgzgwrclrwtmyyzdmz(class_2248 var1) {
      return var1 != null && this.barlwpmjeoniyxxpzds.contains(var1);
   }

   private void bnmugwrmwwmtfezmlwr() {
      Set var1 = Collections.newSetFromMap(new IdentityHashMap());
      Set var2 = Collections.newSetFromMap(new IdentityHashMap());
      IdentityHashMap var3 = new IdentityHashMap();
      IdentityHashMap var4 = new IdentityHashMap();

      for (class_2248 var6 : class_7923.field_41175) {
         class_2960 var7 = class_7923.field_41175.method_10221(var6);
         if (var7 != null) {
            String var8 = var7.method_12832();
            String var9 = var7.toString();
            boolean var10 = this.bujnyvlwkxbegmopodv.bxchgglfuquhpchhwhf(var8) || this.bujnyvlwkxbegmopodv.bxchgglfuquhpchhwhf(var9);
            boolean var11 = this.bklueqhjgowhfbmrtzu.bxchgglfuquhpchhwhf(var8) || this.bklueqhjgowhfbmrtzu.bxchgglfuquhpchhwhf(var9);
            if (var10 || var11) {
               if (var10) {
                  var1.add(var6);
               }

               if (var11) {
                  var2.add(var6);
               }

               int[] var12 = (int[])beqtfvbzdupvyehommy.get(var8);
               var3.put(var6, var12 != null ? var12[0] << 16 | var12[1] << 8 | var12[2] : -1);
               var4.put(var6, (String)bdwojummcniuzgpyfuy.getOrDefault(var8, var8));
            }
         }
      }

      this.barlwpmjeoniyxxpzds = var1;
      this.bjcfdzovjfdhxqwpwme = var2;
      this.byuczjcygwneczcdbqa = var3;
      this.bpclsofecflgopylsan = var4;
      this.bvgixvwrrlochqxvhua = var1x -> var1.contains(var1x.method_26204());
      this.bwtmkhqpxjznqghxfsz = this.bsuvhcuvmvtpecccews();
   }

   private int bsuvhcuvmvtpecccews() {
      return this.bujnyvlwkxbegmopodv.bfiabldqeypceaupexb().hashCode() * 31 + this.bklueqhjgowhfbmrtzu.bfiabldqeypceaupexb().hashCode();
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bxlmatrogqhhngijwkl.field_1687 != this.bbkiwnstgiamnoblhbe) {
         this.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687);
      }

      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var2 = System.currentTimeMillis();
         class_243 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_73189();
         long var5 = var4.method_1025(this.bplhitvzheyzsqorhxo) > 1.0 ? 500L : 2000L;
         if (var2 - this.bludzokvuppnrfqgmfu > var5) {
            this.bludzokvuppnrfqgmfu = var2;
            this.bplhitvzheyzsqorhxo = var4;
            this.bduerghvnfxovuowvek();
         }

         this.bveowaabxcemkxcfnih.clear();
         int var7 = bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv(this.bnihnoslmjsqnlaaarx, this::bkctflqpmnptkckehdv, this::bkctflqpmnptkckehdv);
         if (var7 != 0) {
            this.bbbpdexvqnwmihrfyld.clear();
            if (this.bsfvfxsvgototryzbuo.bmwcsftxhkayxvxszyk()) {
               this.beraontcezowsqduihb();
            }
         }

         this.byzttzryaixpynfvoaw();
         this.brcmfrimauqlgbnixiq();
         boolean var8 = this.bafqazhnszqzqtznmin.bmwcsftxhkayxvxszyk() && !this.bgrztgloouueocxlutk.isEmpty();
         boolean var9 = this.bafqazhnszqzqtznmin.bmwcsftxhkayxvxszyk() && !this.bbnpbkdxckqytmnmzdf.isEmpty();
         if (this.bopjhfdqmvgddbqfdey.bmwcsftxhkayxvxszyk()
            || this.bibvvzavzovbxtoucbe.bmwcsftxhkayxvxszyk()
            || this.bitlsvgnsaayphjtene.bmwcsftxhkayxvxszyk()
            || this.brayaomwlohawmxqzxb.bmwcsftxhkayxvxszyk()
            || this.bsfvfxsvgototryzbuo.bmwcsftxhkayxvxszyk()
            || var8
            || var9) {
            if (!this.bnihnoslmjsqnlaaarx.isEmpty() || var8 || var9) {
               bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.brvjmdnlkyiyeqmchgc.bmwcsftxhkayxvxszyk());
               class_4587 var10 = var1.matrices();
               class_4598 var11 = (class_4598)var1.consumers();
               float var12 = (float)this.bdtukeyxjeqytszoqvo.bhjfvyxsgudcgswdbor();
               float var13 = (float)this.bjkipqxhnhgrieinemy.bhjfvyxsgudcgswdbor();
               boolean var14 = this.bukgvmvfopjdnmclhdc.bmwcsftxhkayxvxszyk();
               boolean var15 = this.bgqudxvwsmmijjznkjy.bmwcsftxhkayxvxszyk();
               double var16 = this.btmtblbhutozhzrarro.bhjfvyxsgudcgswdbor();
               float var18 = (float)this.byetkcnxfhokakiwwdo.bhjfvyxsgudcgswdbor();
               boolean var19 = this.bibvvzavzovbxtoucbe.bmwcsftxhkayxvxszyk();
               boolean var20 = this.bopjhfdqmvgddbqfdey.bmwcsftxhkayxvxszyk();
               class_243 var21 = this.bxlmatrogqhhngijwkl.field_1724.method_73189();
               this.bcyczfacocqojrftacw.clear();
               if (this.bitlsvgnsaayphjtene.bmwcsftxhkayxvxszyk()) {
                  for (int var22 = Math.min(1024, this.bnihnoslmjsqnlaaarx.size()) - 1; var22 >= 0; var22--) {
                     brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var23 = (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)this.bnihnoslmjsqnlaaarx.get(var22);
                     if (!var23.modelQuads().isEmpty() && bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var23.box())) {
                        float var24 = 1.0F;
                        if (var14) {
                           var24 = (float)Math.max(0.0, 1.0 - var21.method_1022(class_243.method_24953(var23.pos())) / var16);
                        }

                        if (var24 > 0.0F) {
                           bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var10, var11, var23.pos(), var23.state(), var23.modelQuads(), var24);
                        }
                     }
                  }

                  bgcwxjkavapwgrndxbe.bfxqezogxjgsojjjzvw(var11);
               }

               if (this.bsfvfxsvgototryzbuo.bmwcsftxhkayxvxszyk()) {
                  float var31 = (float)this.bvrihegjtsyvhghvjvp.bhjfvyxsgudcgswdbor();

                  for (brjmflnnuwtobramjjj.bsxubcxqdnuuobulofm var35 : this.bbbpdexvqnwmihrfyld) {
                     if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var35.box())) {
                        int var25 = var15
                           ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(this.bjqjonatoheonzlhgjb.bhjfvyxsgudcgswdbor(), var35.box().field_1323 * 0.01, var31)
                           : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
                              this.bxdxhihvtwqgjhczqsu(var35.rgb()), this.bjjgvjuycdfylyejgkz(var35.rgb()), this.bcejmfqorgdenoemocy(var35.rgb()), var31
                           );
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var10, var11, var35.box(), var25, var18);
                     }
                  }
               }

               for (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var34 : this.bnihnoslmjsqnlaaarx) {
                  class_2338 var36 = var34.pos();
                  float var37 = this.bxdxhihvtwqgjhczqsu(var34.rgb());
                  float var26 = this.bjjgvjuycdfylyejgkz(var34.rgb());
                  float var27 = this.bcejmfqorgdenoemocy(var34.rgb());
                  float var28 = 1.0F;
                  if (var14) {
                     double var29 = var21.method_1022(class_243.method_24953(var36));
                     var28 = (float)Math.max(0.0, 1.0 - var29 / var16);
                     if (var28 <= 0.0F) {
                        continue;
                     }
                  }

                  class_238 var38 = var34.box();
                  if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var38)) {
                     if (var19) {
                        int var30 = var15
                           ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(this.bjqjonatoheonzlhgjb.bhjfvyxsgudcgswdbor(), var36.hashCode() * 3.0E-4, var13 * var28)
                           : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var37, var26, var27, var13 * var28);
                        bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var10, var11, var38, var30);
                     }

                     if (var20) {
                        int var39 = var15
                           ? bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(this.bjqjonatoheonzlhgjb.bhjfvyxsgudcgswdbor(), var36.hashCode() * 3.0E-4, var12 * var28)
                           : bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var37, var26, var27, var12 * var28);
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var10, var11, var38, var39, var18);
                     }

                     if (this.brayaomwlohawmxqzxb.bmwcsftxhkayxvxszyk() && this.bcyczfacocqojrftacw.size() < 32 && this.bcyczfacocqojrftacw.add(var34.block())) {
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                           var10,
                           var11,
                           class_243.method_24953(var36).method_1031(0.0, 0.65, 0.0),
                           var34.label(),
                           bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var37, var26, var27, var12 * var28)
                        );
                     }
                  }
               }

               if (var8 || var9) {
                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(true);
                  if (var9) {
                     this.bkctflqpmnptkckehdv(var10, var11);
                  }

                  if (var8) {
                     this.bkctflqpmnptkckehdv(var10, var11, var2);
                  }

                  bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.brvjmdnlkyiyeqmchgc.bmwcsftxhkayxvxszyk());
               }
            }
         }
      }
   }

   private float bxdxhihvtwqgjhczqsu(int var1) {
      return var1 < 0 ? this.bwyfunssdamuwavdgsk.bpvqghyyqcbnbqxnzhb() : (var1 >> 16 & 0xFF) / 255.0F;
   }

   private float bjjgvjuycdfylyejgkz(int var1) {
      return var1 < 0 ? this.bwyfunssdamuwavdgsk.bdbvqfgrrnlykvtdejv() : (var1 >> 8 & 0xFF) / 255.0F;
   }

   private float bcejmfqorgdenoemocy(int var1) {
      return var1 < 0 ? this.bwyfunssdamuwavdgsk.bceshbgawqaxmizvrdy() : (var1 & 0xFF) / 255.0F;
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4598 var2, long var3) {
      long var5 = this.brdkibkvygwcgvnuffu.bgchnprwtirmjdwzuhn() * 1000L;
      boolean var7 = this.bskpndkgawdvqkdhget.bmwcsftxhkayxvxszyk();
      Iterator var8 = this.bgrztgloouueocxlutk.entrySet().iterator();

      while (var8.hasNext()) {
         Entry var9 = (Entry)var8.next();
         long var10 = var3 - ((brjmflnnuwtobramjjj.benumylyzzmtucdkghr)var9.getValue()).time();
         if (var10 >= var5) {
            var8.remove();
         } else {
            class_2338 var12 = (class_2338)var9.getKey();
            float var13 = 1.0F - (float)var10 / (float)var5;
            float var14 = 0.55F + 0.45F * (float)Math.sin(var3 / 90.0);
            float var15 = 0.35F + 0.65F * var13;
            int var16 = ((brjmflnnuwtobramjjj.benumylyzzmtucdkghr)var9.getValue()).rgb();
            float var17 = this.bxdxhihvtwqgjhczqsu(var16);
            float var18 = this.bjjgvjuycdfylyejgkz(var16);
            float var19 = this.bcejmfqorgdenoemocy(var16);
            class_238 var20 = new class_238(var12);
            bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, var20, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var17, var18, var19, 0.45F * var14 * var15));
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var20, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var17, var18, var19, var15), 4.0F);
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
               var1, var2, var20.method_1014(0.12 + 0.08 * var14), bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(2.0, 0.0, 0.9F * var15), 2.5F
            );
            if (var7) {
               bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(
                  var1, var2, class_243.method_24953(var12), bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(2.0, 0.0, 0.85F * var15)
               );
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4598 var2) {
      boolean var3 = this.bskpndkgawdvqkdhget.bmwcsftxhkayxvxszyk();
      class_243 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_73189();
      double var5 = 16384.0;

      for (Entry var8 : this.bbnpbkdxckqytmnmzdf.entrySet()) {
         class_2338 var9 = (class_2338)var8.getKey();
         if (this.bmmkgxmjvlxlvmqsszn(var9) != null) {
            class_243 var10 = class_243.method_24953(var9);
            if (!(var4.method_1025(var10) > var5)) {
               int var11 = ((brjmflnnuwtobramjjj.bvvjsfohvxmiundfxqx)var8.getValue()).rgb();
               float var12 = this.bxdxhihvtwqgjhczqsu(var11);
               float var13 = this.bjjgvjuycdfylyejgkz(var11);
               float var14 = this.bcejmfqorgdenoemocy(var11);
               class_238 var15 = new class_238(var9);
               bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, var15, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var12, var13, var14, 0.16F));
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var15, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var12, var13, var14, 0.85F), 3.0F);
               if (var3) {
                  bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1, var2, var10, bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var12, var13, var14, 0.7F));
               }
            }
         }
      }
   }

   private void byzttzryaixpynfvoaw() {
      if (!this.bbnpbkdxckqytmnmzdf.isEmpty() && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         Iterator var1 = this.bbnpbkdxckqytmnmzdf.entrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            class_2338 var3 = (class_2338)var2.getKey();
            class_2680 var4 = this.bmmkgxmjvlxlvmqsszn(var3);
            if (var4 != null && var4.method_26204() != ((brjmflnnuwtobramjjj.bvvjsfohvxmiundfxqx)var2.getValue()).block()) {
               var1.remove();
               this.bgrztgloouueocxlutk.remove(var3);
               this.brwjnuilwckqkxpcqze.remove(var3);
            }
         }
      }
   }

   private void brcmfrimauqlgbnixiq() {
      Iterator var1 = this.bgrztgloouueocxlutk.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         class_2680 var3 = this.bmmkgxmjvlxlvmqsszn((class_2338)var2.getKey());
         if (var3 == null || var3.method_26204() != ((brjmflnnuwtobramjjj.benumylyzzmtucdkghr)var2.getValue()).block()) {
            var1.remove();
         }
      }
   }

   private class_2680 bmmkgxmjvlxlvmqsszn(class_2338 var1) {
      int var2 = var1.method_10263() >> 4;
      int var3 = var1.method_10260() >> 4;
      long var4 = class_1923.method_8331(var2, var3);
      class_2818 var6;
      if (this.bveowaabxcemkxcfnih.containsKey(var4)) {
         var6 = (class_2818)this.bveowaabxcemkxcfnih.get(var4);
      } else {
         var6 = this.bxlmatrogqhhngijwkl.field_1687.method_2935().method_2857(var2, var3, class_2806.field_12803, false);
         this.bveowaabxcemkxcfnih.put(var4, var6);
      }

      if (var6 == null) {
         return null;
      } else {
         class_2826[] var7 = var6.method_12006();
         int var8 = this.bxlmatrogqhhngijwkl.field_1687.method_31602(var1.method_10264());
         return var8 >= 0 && var8 < var7.length && var7[var8] != null
            ? var7[var8].method_12254(var1.method_10263() & 15, var1.method_10264() & 15, var1.method_10260() & 15)
            : null;
      }
   }

   private bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var1) {
      return bbjytrorpnyzhkjrrpx.bqvdvpmbaqjnapcphxm(var1.state(), this.bmmkgxmjvlxlvmqsszn(var1.pos()));
   }

   private void bkctflqpmnptkckehdv(brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var1, bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv var2) {
      this.bdrkueuomwlobcjgvzg.remove(var1.pos());
      this.bgrztgloouueocxlutk.remove(var1.pos());
      if (var2 == bbjytrorpnyzhkjrrpx.bkctflqpmnptkckehdv.CHANGED) {
         this.bbnpbkdxckqytmnmzdf.remove(var1.pos());
         this.brwjnuilwckqkxpcqze.remove(var1.pos());
      }
   }

   private void bkctflqpmnptkckehdv(class_1937 var1) {
      this.bnihnoslmjsqnlaaarx.clear();
      this.bdrkueuomwlobcjgvzg.clear();
      this.bbbpdexvqnwmihrfyld.clear();
      this.bveowaabxcemkxcfnih.clear();
      this.brwjnuilwckqkxpcqze.clear();
      this.bgrztgloouueocxlutk.clear();
      this.bbnpbkdxckqytmnmzdf.clear();
      this.bcyczfacocqojrftacw.clear();
      this.bbkiwnstgiamnoblhbe = var1;
      this.bludzokvuppnrfqgmfu = 0L;
      this.bplhitvzheyzsqorhxo = class_243.field_1353;
      this.bvysypvocvoiqwvxwgt = true;
   }

   private void bduerghvnfxovuowvek() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != this.bbkiwnstgiamnoblhbe) {
         this.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687);
      }

      if (this.bwtmkhqpxjznqghxfsz != this.bsuvhcuvmvtpecccews()) {
         this.bnmugwrmwwmtfezmlwr();
      }

      this.bnihnoslmjsqnlaaarx.clear();
      this.bdrkueuomwlobcjgvzg.clear();
      this.bbbpdexvqnwmihrfyld.clear();
      int var1 = this.btmtblbhutozhzrarro.bgchnprwtirmjdwzuhn();
      class_2338 var2 = class_2338.method_49638(this.bxlmatrogqhhngijwkl.field_1724.method_73189());
      int var3 = var2.method_10263() - var1;
      int var4 = var2.method_10263() + var1;
      int var5 = var2.method_10260() - var1;
      int var6 = var2.method_10260() + var1;
      int var7 = Math.max(this.bxlmatrogqhhngijwkl.field_1687.method_31607(), var2.method_10264() - var1);
      int var8 = Math.min(this.bxlmatrogqhhngijwkl.field_1687.method_31600(), var2.method_10264() + var1);
      Set var9 = this.barlwpmjeoniyxxpzds;
      Map var10 = this.byuczjcygwneczcdbqa;
      Predicate var11 = this.bvgixvwrrlochqxvhua;
      ArrayList var12 = !this.bnkhwyulosxexhxzdrg.bmwcsftxhkayxvxszyk()
            && !this.bafqazhnszqzqtznmin.bmwcsftxhkayxvxszyk()
            && !this.bcpibdcxzmeuanpqnfl.bmwcsftxhkayxvxszyk()
            && !this.bgozrwuuncgaplytzip.bmwcsftxhkayxvxszyk()
         ? null
         : new ArrayList();

      for (int var13 = var3 >> 4; var13 <= var4 >> 4; var13++) {
         for (int var14 = var5 >> 4; var14 <= var6 >> 4; var14++) {
            class_2818 var15 = this.bxlmatrogqhhngijwkl.field_1687.method_2935().method_2857(var13, var14, class_2806.field_12803, false);
            if (var15 != null) {
               int var16 = Math.max(var3, var13 << 4);
               int var17 = Math.min(var4, (var13 << 4) + 15);
               int var18 = Math.max(var5, var14 << 4);
               int var19 = Math.min(var6, (var14 << 4) + 15);
               int var20 = this.bxlmatrogqhhngijwkl.field_1687.method_31602(var7);
               int var21 = this.bxlmatrogqhhngijwkl.field_1687.method_31602(var8);
               class_2826[] var22 = var15.method_12006();

               for (int var23 = var20; var23 <= var21; var23++) {
                  if (var23 >= 0 && var23 < var22.length) {
                     class_2826 var24 = var22[var23];
                     if (var24 != null && !var24.method_38292() && var24.method_19523(var11)) {
                        int var25 = this.bxlmatrogqhhngijwkl.field_1687.method_31604(var23) << 4;
                        int var26 = Math.max(var7, var25);
                        int var27 = Math.min(var8, var25 + 15);

                        for (int var28 = var16; var28 <= var17; var28++) {
                           for (int var29 = var18; var29 <= var19; var29++) {
                              for (int var30 = var26; var30 <= var27; var30++) {
                                 class_2680 var31 = var24.method_12254(var28 & 15, var30 & 15, var29 & 15);
                                 class_2248 var32 = var31.method_26204();
                                 if (var9.contains(var32)) {
                                    class_2338 var33 = new class_2338(var28, var30, var29);
                                    Integer var34 = (Integer)var10.get(var32);
                                    String var35 = class_7923.field_41175.method_10221(var32).method_12832();
                                    String var36 = (String)this.bpclsofecflgopylsan.getOrDefault(var32, var35.replace('_', ' '));
                                    brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var37 = new brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw(
                                       var33, var34 == null ? -1 : var34, new class_238(var33), var32, var31, var36, List.of()
                                    );
                                    this.bnihnoslmjsqnlaaarx.add(var37);
                                    this.bdrkueuomwlobcjgvzg.add(var33);
                                    if (var12 != null && !this.brwjnuilwckqkxpcqze.containsKey(var33)) {
                                       var12.add(var37);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      this.bnihnoslmjsqnlaaarx
         .sort(Comparator.comparingDouble(var1x -> this.bxlmatrogqhhngijwkl.field_1724.method_73189().method_1025(class_243.method_24953(var1x.pos()))));
      this.buhoaxcefdjfjlgsgbl();
      if (this.bsfvfxsvgototryzbuo.bmwcsftxhkayxvxszyk()) {
         this.beraontcezowsqduihb();
      }

      if (var12 != null) {
         this.befdkyxdvwlsgqbwruu(var12);
      }
   }

   private void buhoaxcefdjfjlgsgbl() {
      if (this.bitlsvgnsaayphjtene.bmwcsftxhkayxvxszyk()) {
         int var1 = Math.min(1024, this.bnihnoslmjsqnlaaarx.size());
         ArrayList var2 = new ArrayList();
         class_5819 var3 = class_5819.method_43047();

         for (int var4 = 0; var4 < var1; var4++) {
            brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var5 = (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)this.bnihnoslmjsqnlaaarx.get(var4);
            var2.clear();
            var3.method_43052(var5.state().method_26190(var5.pos()));
            this.bxlmatrogqhhngijwkl.method_1541().method_3349(var5.state()).method_68513(var3, var2);
            ArrayList var6 = new ArrayList(6);

            for (class_10889 var8 : var2) {
               bkctflqpmnptkckehdv(var6, var8.method_68509(null));

               for (class_2350 var12 : class_2350.values()) {
                  bkctflqpmnptkckehdv(var6, var8.method_68509(var12));
               }

               if (var6.size() >= 24) {
                  break;
               }
            }

            this.bnihnoslmjsqnlaaarx
               .set(
                  var4,
                  new brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw(var5.pos(), var5.rgb(), var5.box(), var5.block(), var5.state(), var5.label(), List.copyOf(var6))
               );
         }
      }
   }

   private static void bkctflqpmnptkckehdv(List<class_777> var0, List<class_777> var1) {
      for (class_777 var3 : var1) {
         if (var0.size() >= 24) {
            return;
         }

         var0.add(var3);
      }
   }

   private void beraontcezowsqduihb() {
      HashSet var1 = new HashSet();
      ArrayDeque var2 = new ArrayDeque();

      for (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var4 : this.bnihnoslmjsqnlaaarx) {
         class_2338 var5 = var4.pos();
         if (var1.add(var5)) {
            int var6 = var5.method_10263();
            int var7 = var5.method_10264();
            int var8 = var5.method_10260();
            int var9 = var6;
            int var10 = var7;
            int var11 = var8;
            int var12 = 1;
            var2.clear();
            var2.add(var5);

            while (!var2.isEmpty() && var12 < 32) {
               class_2338 var13 = (class_2338)var2.poll();

               for (int var14 = -1; var14 <= 1 && var12 < 32; var14++) {
                  for (int var15 = -1; var15 <= 1 && var12 < 32; var15++) {
                     for (int var16 = -1; var16 <= 1 && var12 < 32; var16++) {
                        if (var14 != 0 || var15 != 0 || var16 != 0) {
                           class_2338 var17 = var13.method_10069(var14, var15, var16);
                           if (this.bdrkueuomwlobcjgvzg.contains(var17) && var1.add(var17)) {
                              var2.add(var17);
                              var12++;
                              if (var17.method_10263() < var6) {
                                 var6 = var17.method_10263();
                              } else if (var17.method_10263() > var9) {
                                 var9 = var17.method_10263();
                              }

                              if (var17.method_10264() < var7) {
                                 var7 = var17.method_10264();
                              } else if (var17.method_10264() > var10) {
                                 var10 = var17.method_10264();
                              }

                              if (var17.method_10260() < var8) {
                                 var8 = var17.method_10260();
                              } else if (var17.method_10260() > var11) {
                                 var11 = var17.method_10260();
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (var12 >= 2) {
               int var18 = var9 - var6 + 1;
               int var19 = var10 - var7 + 1;
               int var20 = var11 - var8 + 1;
               if (var18 * var19 * var20 <= var12 * 6) {
                  class_238 var21 = new class_238(var6, var7, var8, var9 + 1, var10 + 1, var11 + 1).method_1014(0.03);
                  this.bbbpdexvqnwmihrfyld.add(new brjmflnnuwtobramjjj.bsxubcxqdnuuobulofm(var21, var4.rgb()));
               }
            }
         }
      }
   }

   private void befdkyxdvwlsgqbwruu(List<brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw> var1) {
      if (!var1.isEmpty()) {
         if (this.bvysypvocvoiqwvxwgt) {
            for (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var30 : var1) {
               this.brwjnuilwckqkxpcqze.put(var30.pos(), Boolean.TRUE);
            }

            this.bvysypvocvoiqwvxwgt = false;
         } else {
            Set var2 = this.bjcfdzovjfdhxqwpwme;
            Map var3 = this.bpclsofecflgopylsan;
            HashMap var4 = new HashMap();

            for (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var6 : var1) {
               this.brwjnuilwckqkxpcqze.put(var6.pos(), Boolean.TRUE);
               if (var2.contains(var6.block())) {
                  var4.put(var6.pos(), var6);
               }
            }

            if (!var4.isEmpty()) {
               class_243 var31 = this.bxlmatrogqhhngijwkl.field_1724 != null ? this.bxlmatrogqhhngijwkl.field_1724.method_73189() : class_243.field_1353;
               long var32 = System.currentTimeMillis();
               boolean var8 = this.bafqazhnszqzqtznmin.bmwcsftxhkayxvxszyk();
               ArrayList var9 = new ArrayList();
               HashSet var10 = new HashSet();
               ArrayDeque var11 = new ArrayDeque();

               for (Entry var13 : var4.entrySet()) {
                  if (var10.add((class_2338)var13.getKey())) {
                     class_2248 var14 = ((brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)var13.getValue()).block();
                     int var15 = ((brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)var13.getValue()).rgb() < 0
                        ? 16777215
                        : ((brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)var13.getValue()).rgb();
                     int var16 = 0;
                     class_2338 var17 = (class_2338)var13.getKey();
                     double var18 = Double.MAX_VALUE;
                     var11.clear();
                     var11.add((class_2338)var13.getKey());

                     while (!var11.isEmpty()) {
                        class_2338 var20 = (class_2338)var11.poll();
                        brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var21 = (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)var4.get(var20);
                        var16++;
                        double var22 = var31.method_1022(class_243.method_24953(var20));
                        if (var22 < var18) {
                           var18 = var22;
                           var17 = var20;
                        }

                        if (var8) {
                           this.bgrztgloouueocxlutk.put(var20, new brjmflnnuwtobramjjj.benumylyzzmtucdkghr(var32, var21.rgb(), var21.block()));
                           this.bbnpbkdxckqytmnmzdf.put(var20, new brjmflnnuwtobramjjj.bvvjsfohvxmiundfxqx(var14, var15));
                        }

                        for (int var24 = -1; var24 <= 1; var24++) {
                           for (int var25 = -1; var25 <= 1; var25++) {
                              for (int var26 = -1; var26 <= 1; var26++) {
                                 if (var24 != 0 || var25 != 0 || var26 != 0) {
                                    class_2338 var27 = var20.method_10069(var24, var25, var26);
                                    brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw var28 = (brjmflnnuwtobramjjj.bfxqezogxjgsojjjzvw)var4.get(var27);
                                    if (var28 != null && var28.block() == var14 && var10.add(var27)) {
                                       var11.add(var27);
                                    }
                                 }
                              }
                           }
                        }
                     }

                     var9.add(
                        new brjmflnnuwtobramjjj.bkctflqpmnptkckehdv((String)var3.getOrDefault(var14, "?"), var16, var15, var17, (int)Math.round(var18), var14)
                     );
                  }
               }

               boolean var33 = this.bnkhwyulosxexhxzdrg.bmwcsftxhkayxvxszyk();
               boolean var34 = this.bcpibdcxzmeuanpqnfl.bmwcsftxhkayxvxszyk();
               boolean var35 = this.bgozrwuuncgaplytzip.bmwcsftxhkayxvxszyk();
               if (!var9.isEmpty() && (var33 || var34 || var35)) {
                  this.bxlmatrogqhhngijwkl
                     .execute(
                        () -> {
                           if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
                              for (brjmflnnuwtobramjjj.bkctflqpmnptkckehdv var6x : var9) {
                                 if (var33) {
                                    String var7 = "[Xray] "
                                       + var6x.name()
                                       + " x"
                                       + var6x.count()
                                       + " @ "
                                       + var6x.pos().method_10263()
                                       + ", "
                                       + var6x.pos().method_10264()
                                       + ", "
                                       + var6x.pos().method_10260()
                                       + " ("
                                       + var6x.dist()
                                       + "m)";
                                    this.bxlmatrogqhhngijwkl
                                       .field_1724
                                       .method_7353(class_2561.method_43470(var7).method_27694(var1xx -> var1xx.method_36139(var6x.rgb())), false);
                                 }

                                 if (var34) {
                                    buildzptucejjuytrjl.benumylyzzmtucdkghr(
                                       null,
                                       var6x.name() + " x" + var6x.count(),
                                       var6x.dist() + "m  " + var6x.pos().method_10263() + " " + var6x.pos().method_10264() + " " + var6x.pos().method_10260(),
                                       var6x.rgb(),
                                       new class_1799(var6x.block())
                                    );
                                 }
                              }

                              if (var35) {
                                 bmwotcneisoiblmrzis.bgysbmszahkplurhfpl();
                              }
                           }
                        }
                     );
               }
            }
         }
      }
   }

   private void bdcslyecsecfoqvxjmr() {
      if (this.bxlmatrogqhhngijwkl.field_1769 != null) {
         this.bxlmatrogqhhngijwkl.execute(() -> {
            if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1769 != null) {
               this.bxlmatrogqhhngijwkl.field_1769.method_3279();
            }
         });
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bptsutyxsouapotamtg.bxchgglfuquhpchhwhf(this.bajhojjupvjvtwzyjgk());
      this.bludzokvuppnrfqgmfu = 0L;
      this.bvysypvocvoiqwvxwgt = true;
      this.brwjnuilwckqkxpcqze.clear();
      this.bgrztgloouueocxlutk.clear();
      this.bbnpbkdxckqytmnmzdf.clear();
      this.bnmugwrmwwmtfezmlwr();
      this.bdcslyecsecfoqvxjmr();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bptsutyxsouapotamtg.bxchgglfuquhpchhwhf(this.bajhojjupvjvtwzyjgk());
      this.bveowaabxcemkxcfnih.clear();
      this.bnihnoslmjsqnlaaarx.clear();
      this.bdrkueuomwlobcjgvzg.clear();
      this.bbbpdexvqnwmihrfyld.clear();
      this.brwjnuilwckqkxpcqze.clear();
      this.bgrztgloouueocxlutk.clear();
      this.bbnpbkdxckqytmnmzdf.clear();
      this.bvysypvocvoiqwvxwgt = true;
      this.bdcslyecsecfoqvxjmr();
   }

   static {
      beqtfvbzdupvyehommy.put("diamond_ore", new int[]{0, 255, 255});
      beqtfvbzdupvyehommy.put("deepslate_diamond_ore", new int[]{0, 200, 210});
      beqtfvbzdupvyehommy.put("gold_ore", new int[]{255, 215, 0});
      beqtfvbzdupvyehommy.put("deepslate_gold_ore", new int[]{200, 170, 0});
      beqtfvbzdupvyehommy.put("ancient_debris", new int[]{200, 50, 50});
      beqtfvbzdupvyehommy.put("spawner", new int[]{255, 70, 70});
      beqtfvbzdupvyehommy.put("emerald_ore", new int[]{0, 255, 100});
      beqtfvbzdupvyehommy.put("deepslate_emerald_ore", new int[]{0, 200, 80});
      beqtfvbzdupvyehommy.put("iron_ore", new int[]{220, 180, 140});
      beqtfvbzdupvyehommy.put("deepslate_iron_ore", new int[]{180, 140, 100});
      beqtfvbzdupvyehommy.put("redstone_ore", new int[]{255, 30, 30});
      beqtfvbzdupvyehommy.put("deepslate_redstone_ore", new int[]{200, 20, 20});
      beqtfvbzdupvyehommy.put("lapis_ore", new int[]{30, 30, 255});
      beqtfvbzdupvyehommy.put("deepslate_lapis_ore", new int[]{20, 20, 200});
      beqtfvbzdupvyehommy.put("copper_ore", new int[]{220, 130, 50});
      beqtfvbzdupvyehommy.put("deepslate_copper_ore", new int[]{180, 100, 30});
      beqtfvbzdupvyehommy.put("coal_ore", new int[]{60, 60, 60});
      beqtfvbzdupvyehommy.put("deepslate_coal_ore", new int[]{40, 40, 40});
      beqtfvbzdupvyehommy.put("nether_gold_ore", new int[]{255, 200, 0});
      beqtfvbzdupvyehommy.put("nether_quartz_ore", new int[]{240, 240, 240});
      beqtfvbzdupvyehommy.put("chest", new int[]{200, 150, 50});
      beqtfvbzdupvyehommy.put("trapped_chest", new int[]{200, 100, 50});
      beqtfvbzdupvyehommy.put("ender_chest", new int[]{120, 0, 200});
      beqtfvbzdupvyehommy.put("obsidian", new int[]{40, 0, 80});
      beqtfvbzdupvyehommy.put("crying_obsidian", new int[]{80, 0, 140});
      beqtfvbzdupvyehommy.put("bedrock", new int[]{100, 100, 100});
      beqtfvbzdupvyehommy.put("netherite_block", new int[]{80, 40, 40});
      bdwojummcniuzgpyfuy.put("diamond_ore", "Diamonds");
      bdwojummcniuzgpyfuy.put("deepslate_diamond_ore", "Diamonds (deepslate)");
      bdwojummcniuzgpyfuy.put("gold_ore", "Gold");
      bdwojummcniuzgpyfuy.put("deepslate_gold_ore", "Gold (deepslate)");
      bdwojummcniuzgpyfuy.put("nether_gold_ore", "Gold (nether)");
      bdwojummcniuzgpyfuy.put("emerald_ore", "Emeralds");
      bdwojummcniuzgpyfuy.put("deepslate_emerald_ore", "Emeralds (deepslate)");
      bdwojummcniuzgpyfuy.put("ancient_debris", "Ancient Debris");
      bdwojummcniuzgpyfuy.put("spawner", "Spawner");
   }

   private record benumylyzzmtucdkghr(long time, int rgb, class_2248 block) {
   }

   private record bfxqezogxjgsojjjzvw(class_2338 pos, int rgb, class_238 box, class_2248 block, class_2680 state, String label, List<class_777> modelQuads) {
   }

   private record bkctflqpmnptkckehdv(String name, int count, int rgb, class_2338 pos, int dist, class_2248 block) {
   }

   private record bsxubcxqdnuuobulofm(class_238 box, int rgb) {
   }

   private record bvvjsfohvxmiundfxqx(class_2248 block, int rgb) {
   }
}
