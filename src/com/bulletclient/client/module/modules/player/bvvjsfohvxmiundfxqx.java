package com.bulletclient.client.module.modules.player;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.module.modules.combat.bdmvtagzavpyabgrtov;
import com.bulletclient.client.module.modules.combat.bvdpwmeksstpuskuqac;
import com.bulletclient.client.module.modules.combat.bxdqzobyltkxlokvcvp;
import com.bulletclient.client.util.bcfzomvgwsgotwxspjc;
import com.bulletclient.client.util.bcqpcjqaynpybhuwhwc;
import com.bulletclient.client.util.bcuesxoifukoikdxaqm;
import com.bulletclient.client.util.bejuzdmlwjowysmpdrs;
import com.bulletclient.client.util.bgdpelifmklerlxwklf;
import com.bulletclient.client.util.blnkycjhotsdbmeggss;
import com.bulletclient.client.util.bmzoigbiecumonpxmfm;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bvstnjxpbfdssgkdfnp;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.class_1297;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2846;
import net.minecraft.class_2868;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_2846.class_2847;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public class bvvjsfohvxmiundfxqx extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bvvjsfohvxmiundfxqx bqrnaqtqahtwjpjsfdw;
   private static final Map<class_2535, Integer> bieqdegvlmchutedwsh = Collections.synchronizedMap(new WeakHashMap());
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw boitzxqsoeuofjjlatt = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Hotbar First", "Hotbar", "Inventory", "Hotbar First", "Client")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bumveaqhfhltgqvdblr = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Strategy", "Adaptive", "Classic", "Adaptive", "Responsive")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bstajvczvindshvnsbh = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Offhand Only", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bszdrrolfqmwhhpuzxs = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Reaction", 0.0, 0.0, 10.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnczulshhfpheqkqnyg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Inventory Extra Delay (ms)", 0.0, 0.0, 1000.0, true, 50.0),
      () -> bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv(this.bekpocqwkhajtpegdyw())
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq behbyadomvuhdjgrjcw = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Inventory Click Delay (ms)", 50.0, 50.0, 500.0, true, 25.0),
      () -> bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv(this.bekpocqwkhajtpegdyw())
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzcnvoljxpxtgvgfars = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Response Timeout (ms)", 1000.0, 250.0, 3000.0, true, 50.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bibrvjslecmivkjyakn = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false)
   );
   private final Random bgknsycdgrbbesfjifp = new Random();
   private final blnkycjhotsdbmeggss brlrugolpvuwbgdbcue = new blnkycjhotsdbmeggss();
   private final bshxgnxuijttnwgyqct bzfunvycbaqmiroyxcg = new bshxgnxuijttnwgyqct();
   private Object brrtufkqopvfwrapssa;
   private Object bcsayptmquteobpkgqc;
   private Object bkmqnomumbbrihbdorq;
   private class_437 bmuputtpyvbqfhmeyni;
   private class_490 bonkrecfqzezswazumh;
   private boolean bcqbfnadvrafdsssrqr;
   private boolean bvjcspehvrvgkmjyvjx;
   private long bqemobromqmdsxtgssv = -1L;
   private int bcnvrcngmtgkbwouewg = -1;
   private class_1799 baoowhteskuatyxixkp = class_1799.field_8037;
   private class_1799 bokjnqwypanntnzwitm = class_1799.field_8037;
   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv bsbjsyqpjztcferlyum;
   private long bndvozdrmhvtonjxbkm;
   private long bhgwxohujhrvdtriufy;
   private bcqpcjqaynpybhuwhwc blxmbnmkbsefgdjfouk;
   private long boncbdqtvimuqiyraxx;
   private final bejuzdmlwjowysmpdrs bixbhsecrmyodpzmzov = new bejuzdmlwjowysmpdrs();
   private final bgdpelifmklerlxwklf bdhlefwtukkelbsclbc = new bgdpelifmklerlxwklf();
   private final Set<class_304> bekzdtnnkkwlkejexjz = Collections.newSetFromMap(new IdentityHashMap());
   private boolean behnwquavlrdhuhhfcr;
   private int bpksneisrzxdlttqtwj;
   private boolean bwkhuwqyehufchexzhf;
   private Object bbqswxpldesafimdtsg;
   private class_490 bfolzfzjdjhcpigbkqw;
   private long blfeoiuqcvxamzozqud = Long.MIN_VALUE;
   private long blcugctfrtapcqkigzp = Long.MIN_VALUE;
   private long bochaqvizylpxwaxiob;
   private long brdmjvrszghpfpyvolx;
   private int bclcavponbglpbyrazj = Integer.MIN_VALUE;
   private int bbbdkibxwbekctxedim = Integer.MIN_VALUE;
   private class_2596<?> bhifgasdbntrkbxhxjy;

   public bvvjsfohvxmiundfxqx() {
      super(
         "AutoTotem",
         "Equips a totem from the hotbar, inventory, or hotbar-first fallback",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CRYSTAL,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bqrnaqtqahtwjpjsfdw = this;
      this.bxlrbwggitbjmynjyzm(-1);
   }

   public static bvvjsfohvxmiundfxqx blzmpndmmeqfuweqxec() {
      return bqrnaqtqahtwjpjsfdw;
   }

   public static boolean bfjaiivbrgrehccgryb() {
      return bqrnaqtqahtwjpjsfdw != null && bqrnaqtqahtwjpjsfdw.bnqwpcjlzrnkquitxhb();
   }

   public static boolean bygcbzhhqfasvdhrspw(int var0, int var1) {
      bvvjsfohvxmiundfxqx var2 = bqrnaqtqahtwjpjsfdw;
      if (var2 == null) {
         return false;
      } else {
         boolean var3 = var2.bnqwpcjlzrnkquitxhb();
         return var2.bdhlefwtukkelbsclbc.bkctflqpmnptkckehdv(bgdpelifmklerlxwklf.bckkgzckssokflycpoy(2, var0), var1 == 0, var3);
      }
   }

   public static boolean bzujzkwqutjsgvveokp(int var0, int var1, int var2) {
      bvvjsfohvxmiundfxqx var3 = bqrnaqtqahtwjpjsfdw;
      if (var3 == null) {
         return false;
      } else {
         boolean var4 = var3.bnqwpcjlzrnkquitxhb();
         boolean var5 = var3.bdhlefwtukkelbsclbc.bkctflqpmnptkckehdv(bgdpelifmklerlxwklf.bckkgzckssokflycpoy(0, var0), var2 == 0, var4);
         boolean var6 = var3.bdhlefwtukkelbsclbc.bkctflqpmnptkckehdv(bgdpelifmklerlxwklf.bckkgzckssokflycpoy(1, var1), var2 == 0, var4);
         return var5 || var6;
      }
   }

   public static void bvfsbhtlrevzoewodss() {
      if (bqrnaqtqahtwjpjsfdw != null && bqrnaqtqahtwjpjsfdw.bnqwpcjlzrnkquitxhb()) {
         bqrnaqtqahtwjpjsfdw.buildzptucejjuytrjl(false);
      }
   }

   public static boolean bvvjsfohvxmiundfxqx(class_304 var0) {
      bvvjsfohvxmiundfxqx var1 = bqrnaqtqahtwjpjsfdw;
      if (var1 != null && var1.bxlmatrogqhhngijwkl.field_1690 != null && var0 == var1.bxlmatrogqhhngijwkl.field_1690.field_1904 && !var1.bnqwpcjlzrnkquitxhb()) {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = briqjsvflebwnawlima.owner();
         if (var2 != null && !briqjsvflebwnawlima.bgemblwshnypeptdttb() && !briqjsvflebwnawlima.bfnkwwwhfdcyoszhmlh()) {
            String var3 = byulykeufmoxkldhaiw.owner();
            String var4 = var2.bbmhjtpwzmcvrguvfwy();
            return var3 != null && (var3.equals(var4) || var3.endsWith(" > " + var4));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bsxubcxqdnuuobulofm(class_304 var0) {
      bvvjsfohvxmiundfxqx var1 = bqrnaqtqahtwjpjsfdw;
      if (var1 == null || var1.bxlmatrogqhhngijwkl.field_1690 == null) {
         return false;
      } else if (var0 == var1.bxlmatrogqhhngijwkl.field_1690.field_1831
         && var1.blnkycjhotsdbmeggss()
         && !var1.bcqbfnadvrafdsssrqr
         && var1.bbnegtkugqrflkomaij()
         && var1.brlrugolpvuwbgdbcue.bqpjoingvudfcyuekal()
         && !var1.brlrugolpvuwbgdbcue.bbavkrqgdspgwpuplyz(var1.bxlmatrogqhhngijwkl.field_1724.field_6012)) {
         return true;
      } else {
         boolean var2 = var1.bnqwpcjlzrnkquitxhb();
         class_306 var3 = ((KeyMappingAccessor)var0).getKey();
         int var4 = var3.method_1442() == class_307.field_1672 ? 2 : (var3.method_1442() == class_307.field_1671 ? 1 : 0);
         return var2
            || var1.bdhlefwtukkelbsclbc.bbyqkpbgykuxfyclqxa(bgdpelifmklerlxwklf.bckkgzckssokflycpoy(var4, var3.method_1444()))
               && (!var1.behnwquavlrdhuhhfcr || !var1.bgwhwihbukxgcmfkmlw(var0));
      }
   }

   public static boolean byeyrcdgoiebgsjfhil() {
      bvvjsfohvxmiundfxqx var0 = bqrnaqtqahtwjpjsfdw;
      if (var0 != null
         && var0.blnkycjhotsdbmeggss()
         && !var0.bcqbfnadvrafdsssrqr
         && var0.bbnegtkugqrflkomaij()
         && var0.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED) {
         long var1 = System.nanoTime() / 1000000L;
         if (var0.bxlmatrogqhhngijwkl.method_1569()
            && var0.bxlmatrogqhhngijwkl.field_1724.method_5805()
            && !var0.bxlmatrogqhhngijwkl.field_1724.method_7325()
            && var0.biszmgjbaqifqnvuhpj()) {
            int var5 = var0.bxlmatrogqhhngijwkl.field_1724.field_6012;
            class_2535 var4 = var0.bxlmatrogqhhngijwkl.method_1562().method_48296();
            if (var0.bclcavponbglpbyrazj != var5
               && var0.brlrugolpvuwbgdbcue.bhvdvppnlbjgaonttre(var1, var5)
               && var4.method_10758()
               && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
               && (Integer)bieqdegvlmchutedwsh.getOrDefault(var4, -1) == var0.bcnvrcngmtgkbwouewg) {
               var0.bclcavponbglpbyrazj = var5;
               return true;
            } else {
               return false;
            }
         } else {
            boolean var3 = var0.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() != var0.bcnvrcngmtgkbwouewg;
            var0.bkctflqpmnptkckehdv(var1, "hotbar input changed before the offhand key");
            if (var3) {
               var0.bbbdkibxwbekctxedim = var0.bxlmatrogqhhngijwkl.field_1724.field_6012;
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static void bkctflqpmnptkckehdv(class_634 var0, class_2596<?> var1, Runnable var2) {
      bvvjsfohvxmiundfxqx var3 = bqrnaqtqahtwjpjsfdw;
      if (var3 != null
         && var3.bbnegtkugqrflkomaij()
         && var0 == var3.bbqswxpldesafimdtsg
         && var3.bclcavponbglpbyrazj == var3.bxlmatrogqhhngijwkl.field_1724.field_6012
         && var3.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED) {
         var3.bhifgasdbntrkbxhxjy = var1;
         var3.bqemobromqmdsxtgssv = var3.bvjcspehvrvgkmjyvjx
            ? bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(var3.bxlmatrogqhhngijwkl.field_1724, var3.bxlmatrogqhhngijwkl.field_1687)
            : -1L;

         try (
            com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var4 = com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.boltgrtfmhydqwfvunm();
            byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var5 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoTotem");
         ) {
            if (var4.ready()) {
               var2.run();
            }
         } finally {
            var3.bhifgasdbntrkbxhxjy = null;
            if (var3.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED) {
               var3.bkctflqpmnptkckehdv(System.nanoTime() / 1000000L, "native offhand action did not enter transport");
            }
         }
      } else {
         if (var3 != null
            && var3.bbnegtkugqrflkomaij()
            && var0 == var3.bbqswxpldesafimdtsg
            && var3.bxlmatrogqhhngijwkl.field_1761 != null
            && var3.bbbdkibxwbekctxedim == var3.bxlmatrogqhhngijwkl.field_1724.field_6012) {
            var3.bbbdkibxwbekctxedim = Integer.MIN_VALUE;
            ((MultiPlayerGameModeAccessor)var3.bxlmatrogqhhngijwkl.field_1761).bullet$ensureHasSentCarriedItem();
         }

         var2.run();
      }
   }

   public static void benumylyzzmtucdkghr(class_2535 var0, class_2596<?> var1) {
      if (var1 instanceof class_2868 var2) {
         bieqdegvlmchutedwsh.put(var0, var2.method_12442());
      }

      bvvjsfohvxmiundfxqx var4 = bqrnaqtqahtwjpjsfdw;
      if (var4 != null
         && var4.bxlmatrogqhhngijwkl.method_18854()
         && var4.bxlmatrogqhhngijwkl.method_1562() != null
         && var4.bxlmatrogqhhngijwkl.method_1562().method_48296() == var0
         && var4.bhifgasdbntrkbxhxjy == var1
         && var1 instanceof class_2846 var3
         && var3.method_12363() == class_2847.field_12969
         && var4.bbnegtkugqrflkomaij()
         && var4.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED) {
         var4.brlrugolpvuwbgdbcue
            .bkctflqpmnptkckehdv(System.nanoTime() / 1000000L, var4.bxlmatrogqhhngijwkl.field_1724.field_6012, var4.bwmiiehsidsysdcmdfi(), 0L);
         var4.bmpfzqxlgwzkovccidr("native hotbar swap submitted");
      }
   }

   public static void bkctflqpmnptkckehdv(class_2535 var0, int var1) {
      bieqdegvlmchutedwsh.put(var0, var1);
   }

   public static boolean benumylyzzmtucdkghr(class_2535 var0, int var1) {
      return var0 != null && var1 >= 0 && (Integer)bieqdegvlmchutedwsh.getOrDefault(var0, -1) == var1;
   }

   public static boolean bkctflqpmnptkckehdv(int var0, int var1, int var2, boolean var3, Object var4) {
      bvvjsfohvxmiundfxqx var5 = bqrnaqtqahtwjpjsfdw;
      if (var5 == null) {
         return true;
      } else {
         boolean var6 = var5.bdhlefwtukkelbsclbc.bqgurlqkznjluolajzy();
         if (!var5.bnqwpcjlzrnkquitxhb()) {
            if (var6) {
               var5.bwkhuwqyehufchexzhf = true;
            }

            return !var6;
         } else {
            boolean var7 = var3
               && var2 == 40
               && var4 == var5.bxlmatrogqhhngijwkl.field_1724
               && var5.bkmqnomumbbrihbdorq == var5.bxlmatrogqhhngijwkl.field_1724.field_7498
               && var5.bxlmatrogqhhngijwkl.field_1724.field_7512 == var5.bkmqnomumbbrihbdorq
               && var0 == var5.bxlmatrogqhhngijwkl.field_1724.field_7498.field_7763
               && var1 == blnkycjhotsdbmeggss.bzkstwxwvmfnbzwwxya(var5.bcnvrcngmtgkbwouewg)
               && var5.bxlmatrogqhhngijwkl.field_1724.field_7498.method_37421() == var5.bpksneisrzxdlttqtwj
               && var5.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()
               && var5.baoowhteskuatyxixkp.method_31574(class_1802.field_8288)
               && class_1799.method_7973(var5.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var5.bcnvrcngmtgkbwouewg), var5.baoowhteskuatyxixkp)
               && class_1799.method_7973(var5.bxlmatrogqhhngijwkl.field_1724.method_6079(), var5.bokjnqwypanntnzwitm);
            boolean var8 = var5.bdhlefwtukkelbsclbc.bwtmjyoodldjlwlvais(var7);
            if (!var8 && var6) {
               var5.bwkhuwqyehufchexzhf = true;
            }

            return var8;
         }
      }
   }

   private boolean bnqwpcjlzrnkquitxhb() {
      if (!this.bdhlefwtukkelbsclbc.active()) {
         if (!this.bbnegtkugqrflkomaij() || !this.bxlmatrogqhhngijwkl.method_1569()) {
            this.bdhlefwtukkelbsclbc.bfmtwyfyiykalzmsxfp();
         }

         return false;
      } else if (this.bbnegtkugqrflkomaij()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bdhlefwtukkelbsclbc.bckkgzckssokflycpoy(System.nanoTime() / 1000000L)) {
         boolean var1 = this.bxlmatrogqhhngijwkl.field_1755 == this.bmuputtpyvbqfhmeyni
            || this.bfolzfzjdjhcpigbkqw != null && this.bxlmatrogqhhngijwkl.field_1755 == this.bfolzfzjdjhcpigbkqw
            || this.bxlmatrogqhhngijwkl.field_1755 == null && this.bixbhsecrmyodpzmzov.bboxtdnyzmdsrmaxoxk();
         if (this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp() && var1) {
            return true;
         } else {
            this.bpadcngjyypvdcbmlwp();
            return false;
         }
      } else {
         this.bpadcngjyypvdcbmlwp();
         if (!this.bbnegtkugqrflkomaij() || !this.bxlmatrogqhhngijwkl.method_1569()) {
            this.bdhlefwtukkelbsclbc.bfmtwyfyiykalzmsxfp();
         }

         return false;
      }
   }

   private class_304[] bbshrdumqvgqoaapgtr() {
      return this.bxlmatrogqhhngijwkl.field_1690.field_1839;
   }

   private boolean bkctflqpmnptkckehdv(class_306 var1) {
      for (class_304 var5 : this.bbshrdumqvgqoaapgtr()) {
         if (((KeyMappingAccessor)var5).getKey().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean benumylyzzmtucdkghr(class_306 var1) {
      for (class_304 var5 : this.bmcwtdnlmixwbawhqyq()) {
         if (((KeyMappingAccessor)var5).getKey().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private class_304[] bmcwtdnlmixwbawhqyq() {
      return new class_304[]{
         this.bxlmatrogqhhngijwkl.field_1690.field_1894,
         this.bxlmatrogqhhngijwkl.field_1690.field_1881,
         this.bxlmatrogqhhngijwkl.field_1690.field_1913,
         this.bxlmatrogqhhngijwkl.field_1690.field_1849,
         this.bxlmatrogqhhngijwkl.field_1690.field_1903,
         this.bxlmatrogqhhngijwkl.field_1690.field_1832,
         this.bxlmatrogqhhngijwkl.field_1690.field_1867
      };
   }

   private boolean bgwhwihbukxgcmfkmlw(class_304 var1) {
      for (class_304 var5 : this.bmcwtdnlmixwbawhqyq()) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   private boolean brtrqdjaojhkiehriqq(class_304 var1) {
      return var1 == this.bxlmatrogqhhngijwkl.field_1690.field_1832 && (Boolean)this.bxlmatrogqhhngijwkl.field_1690.method_42449().method_41753()
         || var1 == this.bxlmatrogqhhngijwkl.field_1690.field_1867 && (Boolean)this.bxlmatrogqhhngijwkl.field_1690.method_42450().method_41753();
   }

   private boolean bqvfnbleutdmpguxhqn(class_304 var1) {
      class_306 var2 = ((KeyMappingAccessor)var1).getKey();
      int var3 = var2.method_1444();
      return var2.method_1442() == class_307.field_1672
         ? var3 >= 0 && var3 <= 7 && GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var3) == 1
         : var2.method_1442() == class_307.field_1668 && var3 >= 32 && var3 <= 348 && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var3);
   }

   private void byosxlxtlyeipcghiko() {
      this.behnwquavlrdhuhhfcr = false;

      try {
         if (this.bxlmatrogqhhngijwkl.field_1690 == null
            || this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp()
            || !this.bbnegtkugqrflkomaij()
            || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()
            || this.bxlmatrogqhhngijwkl.field_1724.method_7325()
            || !this.bxlmatrogqhhngijwkl.method_1569()
            || this.bxlmatrogqhhngijwkl.field_1755 != null) {
            return;
         }

         this.behnwquavlrdhuhhfcr = true;

         for (class_304 var4 : this.bmcwtdnlmixwbawhqyq()) {
            boolean var5 = this.brtrqdjaojhkiehriqq(var4) ? this.bekzdtnnkkwlkejexjz.contains(var4) : this.bqvfnbleutdmpguxhqn(var4);
            if (var5 && !var4.method_1434()) {
               var4.method_23481(true);
            }
         }
      } finally {
         this.bekzdtnnkkwlkejexjz.clear();
      }
   }

   private void buildzptucejjuytrjl(boolean var1) {
      if (this.bxlmatrogqhhngijwkl.field_1690 != null) {
         if (var1) {
            this.behnwquavlrdhuhhfcr = false;
            this.bekzdtnnkkwlkejexjz.clear();

            for (class_304 var5 : this.bmcwtdnlmixwbawhqyq()) {
               if (this.brtrqdjaojhkiehriqq(var5) && var5.method_1434()) {
                  this.bekzdtnnkkwlkejexjz.add(var5);
               }
            }
         }

         for (class_304 var11 : this.bbshrdumqvgqoaapgtr()) {
            class_306 var6 = ((KeyMappingAccessor)var11).getKey();
            if (var1 && var11.method_1434()) {
               int var7 = var6.method_1442() == class_307.field_1672 ? 2 : (var6.method_1442() == class_307.field_1671 ? 1 : 0);
               this.bdhlefwtukkelbsclbc.biqpjuekgrglvqebftg(bgdpelifmklerlxwklf.bckkgzckssokflycpoy(var7, var6.method_1444()));
            }

            var11.method_23481(false);

            while (var11.method_1436()) {
            }
         }
      }
   }

   private void bpadcngjyypvdcbmlwp() {
      boolean var1 = this.bdhlefwtukkelbsclbc.active();
      this.bdhlefwtukkelbsclbc.baslxqtbkepyphpwjjd();
      if (var1) {
         this.buildzptucejjuytrjl(false);
         this.byosxlxtlyeipcghiko();
      }
   }

   private void bsldkoarxoylvhlhgnp() {
      this.bpksneisrzxdlttqtwj = this.bxlmatrogqhhngijwkl.field_1724.field_7498.method_37421();
      this.bdhlefwtukkelbsclbc.bmmeebuarsqfdvjgklv();
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bixbhsecrmyodpzmzov.bypeiqhqhovggbnbykx();
   }

   public static void bkqwcwztlxwclxcyymk() {
      bvvjsfohvxmiundfxqx var0 = bqrnaqtqahtwjpjsfdw;
      if (var0 != null) {
         long var1 = System.nanoTime() / 1000000L;
         var0.bssjifcbliuubueddkh(var1, var0.bxlmatrogqhhngijwkl.field_1724 == null ? Long.MIN_VALUE : var0.bxlmatrogqhhngijwkl.field_1724.field_6012);
      }
   }

   public void bqxnpeqcjtzsnnivdcq(class_1297 var1) {
      if (var1 == this.bxlmatrogqhhngijwkl.field_1724
         && this.brrtufkqopvfwrapssa == this.bxlmatrogqhhngijwkl.field_1724
         && this.bcsayptmquteobpkgqc == this.bxlmatrogqhhngijwkl.field_1687) {
         if (this.brlrugolpvuwbgdbcue.bwevlxxgswdsnlkwckg()) {
            this.bopxtiyxonkeogyapfg();
            this.bmpfzqxlgwzkovccidr("totem consumed; starting a fresh reaction");
         }
      }
   }

   public boolean bagwytfhleawkxnkliu() {
      if (this.bbnegtkugqrflkomaij() && this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp()) {
         return true;
      } else {
         return this.blnkycjhotsdbmeggss()
            ? this.bxlmatrogqhhngijwkl.field_1724 != null
               && this.bxlmatrogqhhngijwkl.field_1687 != null
               && (
                  this.brlrugolpvuwbgdbcue.bqpjoingvudfcyuekal()
                     || this.bdetdshbuuspavyrrrf()
                     || this.bonkrecfqzezswazumh != null
                     || this.bqigybncqogitgtjaon()
               )
            : this.bxlmatrogqhhngijwkl.field_1724 != null
               && this.bxlmatrogqhhngijwkl.field_1687 != null
               && this.bxlmatrogqhhngijwkl.field_1724 == this.brrtufkqopvfwrapssa
               && this.bxlmatrogqhhngijwkl.field_1687 == this.bcsayptmquteobpkgqc
               && this.brlrugolpvuwbgdbcue
                  .btewvctgzwuxdhjclwb(
                     System.nanoTime() / 1000000L,
                     com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd() || this.bqigybncqogitgtjaon()
                  );
      }
   }

   public boolean bykvcgbspnnsftomkng() {
      if (this.bbnegtkugqrflkomaij() && this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp()) {
         return true;
      } else {
         return this.blnkycjhotsdbmeggss()
            ? this.bxlmatrogqhhngijwkl.field_1724 != null
               && this.bxlmatrogqhhngijwkl.field_1687 != null
               && (
                  this.brlrugolpvuwbgdbcue.bqpjoingvudfcyuekal()
                     || this.bdetdshbuuspavyrrrf()
                     || this.bonkrecfqzezswazumh != null
                     || this.bixfwsjrscfrhqkqoeq()
               )
            : this.bxlmatrogqhhngijwkl.field_1724 != null
               && this.bxlmatrogqhhngijwkl.field_1687 != null
               && this.bxlmatrogqhhngijwkl.field_1724 == this.brrtufkqopvfwrapssa
               && this.bxlmatrogqhhngijwkl.field_1687 == this.bcsayptmquteobpkgqc
               && this.brlrugolpvuwbgdbcue
                  .bdyoawrbljahdmcyqqi(
                     System.nanoTime() / 1000000L,
                     com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd() || this.bixfwsjrscfrhqkqoeq()
                  );
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      boolean var1 = this.bcqbfnadvrafdsssrqr || this.bonkrecfqzezswazumh != null;
      if (this.blxmbnmkbsefgdjfouk != null && (this.blxmbnmkbsefgdjfouk.bcnsuxxpugkajjdfvrp() || this.blxmbnmkbsefgdjfouk.batqmzqcbmuzfjtbnmu())) {
         this.brlrugolpvuwbgdbcue.bobwzwehhhdsnmvhjhg();
      }

      this.begwtsjhpjfbmsqdinn();
      this.brlrugolpvuwbgdbcue.bkdfmnkzuiqmhvcczww();
      if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
         if (var1) {
            this.benumylyzzmtucdkghr(System.nanoTime() / 1000000L, 0L, "inventory operation disabled");
            this.brlrugolpvuwbgdbcue.bobwzwehhhdsnmvhjhg();
         } else {
            this.binyuimfebbhfqnxxll();
            this.besjpafdfvxolgfgcqt();
         }
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      long var1 = System.nanoTime() / 1000000L;
      long var3 = this.bxlmatrogqhhngijwkl.field_1724 == null ? Long.MIN_VALUE : this.bxlmatrogqhhngijwkl.field_1724.field_6012;
      if (!this.bssjifcbliuubueddkh(var1, var3)) {
         this.brlrugolpvuwbgdbcue.bvhdjmsvuhqqcqkrway(var1);
         int var5 = this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED
            ? this.bcnvrcngmtgkbwouewg
            : this.bharakbazttioqmcbsc();
         bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var6 = this.buqnhhqfbobpqigaewe(var5);
         if ((
               this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION
                  || this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED
            )
            && !var6.equals(this.bsbjsyqpjztcferlyum)) {
            this.bopxtiyxonkeogyapfg();
            if (this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp()) {
               return;
            }

            var5 = this.bharakbazttioqmcbsc();
            var6 = this.buqnhhqfbobpqigaewe(var5);
            this.bmpfzqxlgwzkovccidr("source route or delay settings changed; starting a fresh reaction");
         }

         if (this.bxlmatrogqhhngijwkl.field_1724.method_5805() && !this.bxlmatrogqhhngijwkl.field_1724.method_7325() && this.bxlmatrogqhhngijwkl.method_1569()) {
            if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.PREPARED) {
               if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.COOLDOWN) {
                  boolean var16 = var6.inventory();
                  if (!this.baahzvxzqtkomebjjuv() && var5 >= 0 && this.bpywisneejwqpwojmfi(var16)) {
                     if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.IDLE) {
                        this.bsbjsyqpjztcferlyum = var6;
                        this.bndvozdrmhvtonjxbkm = var1;
                        this.bhgwxohujhrvdtriufy = this.bkctflqpmnptkckehdv(var6);
                        this.brlrugolpvuwbgdbcue.bvdpwmeksstpuskuqac(var1, this.bhgwxohujhrvdtriufy);
                     }

                     if (this.brlrugolpvuwbgdbcue.byulykeufmoxkldhaiw(var1)
                        || this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION
                           && bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv(var6.strategy(), var16)) {
                        this.bkctflqpmnptkckehdv(var5, var16, var3, var6.clickDelayMillis());
                     }
                  } else {
                     this.brlrugolpvuwbgdbcue.bkdfmnkzuiqmhvcczww();
                     this.besjpafdfvxolgfgcqt();
                  }
               }
            } else if (!this.bcqbfnadvrafdsssrqr || !this.bqaaxmiiwrxzzcrliek()) {
               if (!this.biszmgjbaqifqnvuhpj()) {
                  this.bkctflqpmnptkckehdv(var1, "prepared inventory changed");
               } else {
                  long var7 = this.bwmiiehsidsysdcmdfi();
                  if (this.bcqbfnadvrafdsssrqr) {
                     if (!this.brlrugolpvuwbgdbcue.bhvdvppnlbjgaonttre(var1, var3)) {
                        return;
                     }

                     this.bqemobromqmdsxtgssv = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(
                        this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687
                     );
                     this.brlrugolpvuwbgdbcue.bkctflqpmnptkckehdv(var1, var3, var7, Math.max(150L, 2L * this.bwgihyxitvepcmmembh() + 50L));
                     this.bochaqvizylpxwaxiob = var7;
                     this.bixbhsecrmyodpzmzov.bmxhdmsyyewusypwexs(var1, var7);
                     bcqpcjqaynpybhuwhwc var9 = this.bfbjjyvjcslsvoaeclb();
                     this.blxmbnmkbsefgdjfouk = var9;

                     try (bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv var10 = bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv(var9)) {
                        this.bsldkoarxoylvhlhgnp();
                        this.bxlmatrogqhhngijwkl
                           .field_1761
                           .method_2906(
                              this.bxlmatrogqhhngijwkl.field_1724.field_7498.field_7763,
                              blnkycjhotsdbmeggss.bzkstwxwvmfnbzwwxya(this.bcnvrcngmtgkbwouewg),
                              40,
                              class_1713.field_7791,
                              this.bxlmatrogqhhngijwkl.field_1724
                           );
                     } catch (Error | RuntimeException var15) {
                        if (!var9.bcnsuxxpugkajjdfvrp() && !var9.batqmzqcbmuzfjtbnmu()) {
                           this.bixbhsecrmyodpzmzov.bprnrggxkjavxdbroxw(var1, var7);
                        }

                        throw var15;
                     }

                     if (this.bwkhuwqyehufchexzhf || this.blxmbnmkbsefgdjfouk == var9 && var9.batqmzqcbmuzfjtbnmu()) {
                        this.benumylyzzmtucdkghr(var1, 150L, "deferred inventory rejected");
                        return;
                     }

                     if (!var9.bkezlapyhaqdnltroyl()) {
                        this.bixbhsecrmyodpzmzov.bprnrggxkjavxdbroxw(var1, var7);
                     }

                     this.bmpfzqxlgwzkovccidr("inventory swap submitted");
                  } else if (var1 >= this.brdmjvrszghpfpyvolx) {
                     this.bkctflqpmnptkckehdv(var1, "hotbar slot did not reach the native offhand key");
                  }
               }
            }
         } else {
            this.bkctflqpmnptkckehdv(var1, "player unavailable");
         }
      }
   }

   private boolean baahzvxzqtkomebjjuv() {
      return this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8288)
         || !this.bstajvczvindshvnsbh.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_8288);
   }

   private boolean bpywisneejwqpwojmfi(boolean var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bxlmatrogqhhngijwkl.field_1724.field_7498
         || !this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()) {
         return false;
      } else {
         return !var1
            ? this.bxlmatrogqhhngijwkl.field_1755 == null
            : !this.bqaaxmiiwrxzzcrliek()
               && (
                  this.bxlmatrogqhhngijwkl.field_1755 == null && this.bixbhsecrmyodpzmzov.bneexdrctytykkhpnef()
                     || this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490
               );
      }
   }

   private bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv bekpocqwkhajtpegdyw() {
      return bvstnjxpbfdssgkdfnp.blujcramrsfcuobipfa(this.boitzxqsoeuofjjlatt.bftnhtyrririhlmzfns());
   }

   private int bharakbazttioqmcbsc() {
      class_1661 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
      return bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv(
         this.bekpocqwkhajtpegdyw(), var1.method_67532(), var1x -> var1.method_5438(var1x).method_31574(class_1802.field_8288)
      );
   }

   private void bkctflqpmnptkckehdv(int var1, boolean var2, long var3, int var5) {
      if (this.bbnegtkugqrflkomaij()
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.baahzvxzqtkomebjjuv()) {
         if (var2
            || this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1
            || ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$getCarriedIndex() != var1
            || (Integer)bieqdegvlmchutedwsh.getOrDefault(this.bxlmatrogqhhngijwkl.method_1562().method_48296(), -1) == var1) {
            briqjsvflebwnawlima.bfxbelhrweqodgiqxdn();
            bxdqzobyltkxlokvcvp var6 = bxdqzobyltkxlokvcvp.bscferwjwnntxpnxsfr();
            if (var6 == null || var6.binppfnnjhilyirkaqr()) {
               if (com.bulletclient.client.module.modules.combat.bvvjsfohvxmiundfxqx.baovvifypwgsqpmxsqp()) {
                  if (this.bpywisneejwqpwojmfi(var2)
                     && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8288)) {
                     if (var2 && this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
                        try {
                           this.bxlmatrogqhhngijwkl.field_1761.method_2897(this.bxlmatrogqhhngijwkl.field_1724);
                        } catch (RuntimeException var15) {
                           this.brlrugolpvuwbgdbcue.bzmjafghqhyoewxwcdt(System.nanoTime() / 1000000L, 250L);
                           this.bmpfzqxlgwzkovccidr("active item use could not be stopped");
                           return;
                        }

                        if (!this.bbnegtkugqrflkomaij()
                           || this.bxlmatrogqhhngijwkl.field_1761 == null
                           || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()
                           || this.bxlmatrogqhhngijwkl.field_1724.method_7325()
                           || !this.bxlmatrogqhhngijwkl.method_1569()
                           || this.baahzvxzqtkomebjjuv()
                           || this.bxlmatrogqhhngijwkl.field_1724.method_6115()
                           || !this.bpywisneejwqpwojmfi(true)
                           || !this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_8288)) {
                           this.brlrugolpvuwbgdbcue.bzmjafghqhyoewxwcdt(System.nanoTime() / 1000000L, 250L);
                           this.bmpfzqxlgwzkovccidr("inventory changed while stopping item use");
                           return;
                        }
                     }

                     bdmvtagzavpyabgrtov var7 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
                     if (var7 != null) {
                        var7.boqnikmeyawofemsnxu();
                     }

                     bvdpwmeksstpuskuqac var8 = bvdpwmeksstpuskuqac.bkghfjhcdskpypfcsdr();
                     if (var8 != null && var8.bfatqxrsgwaxcpapxre()) {
                        var8.bvgvjwjtkdzfjrbbbsd();
                     }

                     this.bcqbfnadvrafdsssrqr = var2;
                     this.bvjcspehvrvgkmjyvjx = this.bsbjsyqpjztcferlyum != null
                        && this.bsbjsyqpjztcferlyum.strategy() != bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.CLASSIC;
                     this.bcnvrcngmtgkbwouewg = var1;
                     this.baoowhteskuatyxixkp = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_7972();
                     this.bokjnqwypanntnzwitm = this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7972();
                     this.bkmqnomumbbrihbdorq = this.bxlmatrogqhhngijwkl.field_1724.field_7512;
                     if (var2) {
                        long var9 = System.nanoTime() / 1000000L;
                        long var11 = bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv(
                           this.bsbjsyqpjztcferlyum.strategy(),
                           true,
                           this.bsbjsyqpjztcferlyum.extraDelayMillis(),
                           var5,
                           this.bhgwxohujhrvdtriufy,
                           Math.max(0L, var9 - this.bndvozdrmhvtonjxbkm)
                        );
                        long var13 = var11 + Math.max(this.bzcnvoljxpxtgvgfars.bgchnprwtirmjdwzuhn(), 3L * this.bwgihyxitvepcmmembh() + 250L);
                        this.bixbhsecrmyodpzmzov.bqvdvpmbaqjnapcphxm(var9, var13);
                        this.bmuputtpyvbqfhmeyni = this.bxlmatrogqhhngijwkl.field_1755;
                        this.bdhlefwtukkelbsclbc.brdmrfeixepxqautxdi(var9, var13 + 250L);
                        this.buildzptucejjuytrjl(true);
                        if (this.bxlmatrogqhhngijwkl.field_1755 == null) {
                           this.bonkrecfqzezswazumh = new class_490(this.bxlmatrogqhhngijwkl.field_1724);
                           this.bmuputtpyvbqfhmeyni = this.bonkrecfqzezswazumh;
                           this.bxlmatrogqhhngijwkl.method_1507(this.bonkrecfqzezswazumh);
                        } else {
                           this.bixbhsecrmyodpzmzov.bypeiqhqhovggbnbykx();
                        }

                        this.bmuputtpyvbqfhmeyni = this.bxlmatrogqhhngijwkl.field_1755;
                        this.buildzptucejjuytrjl(false);
                     } else {
                        class_1661 var16 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
                        this.bzfunvycbaqmiroyxcg
                           .bfxqezogxjgsojjjzvw(
                              this.bxlmatrogqhhngijwkl.field_1724,
                              this.bxlmatrogqhhngijwkl.field_1687,
                              bcuesxoifukoikdxaqm.bosdmaisuxpyedaqqvy(var16.method_67532()),
                              var1
                           );
                        if (var16.method_67532() != var1) {
                           var16.method_61496(var1);
                        }
                     }

                     long var17 = System.nanoTime() / 1000000L;
                     long var18 = var2
                        ? bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv(
                           this.bsbjsyqpjztcferlyum.strategy(),
                           true,
                           this.bsbjsyqpjztcferlyum.extraDelayMillis(),
                           var5,
                           this.bhgwxohujhrvdtriufy,
                           Math.max(0L, var17 - this.bndvozdrmhvtonjxbkm)
                        )
                        : 0L;
                     this.brlrugolpvuwbgdbcue.brtrqdjaojhkiehriqq(var17, var3, var18);
                     if (!var2) {
                        this.brdmjvrszghpfpyvolx = var17 + this.bwmiiehsidsysdcmdfi();
                     }

                     this.bmpfzqxlgwzkovccidr(var2 ? "inventory prepared" : "hotbar prepared");
                  }
               }
            }
         }
      }
   }

   private boolean biszmgjbaqifqnvuhpj() {
      if (!bvstnjxpbfdssgkdfnp.bkctflqpmnptkckehdv(this.bekpocqwkhajtpegdyw(), this.bcnvrcngmtgkbwouewg)
         || this.bcqbfnadvrafdsssrqr != bvstnjxpbfdssgkdfnp.benumylyzzmtucdkghr(this.bekpocqwkhajtpegdyw(), this.bcnvrcngmtgkbwouewg)
         || this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bkmqnomumbbrihbdorq
         || this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bxlmatrogqhhngijwkl.field_1724.field_7498
         || !this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()
         || !class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bcnvrcngmtgkbwouewg), this.baoowhteskuatyxixkp)
         || !class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6079(), this.bokjnqwypanntnzwitm)
         || this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8288)) {
         return false;
      } else {
         return this.bcqbfnadvrafdsssrqr
            ? this.bmuputtpyvbqfhmeyni instanceof class_490 && this.bxlmatrogqhhngijwkl.field_1755 == this.bmuputtpyvbqfhmeyni
            : this.bxlmatrogqhhngijwkl.field_1755 == null
               && this.bzfunvycbaqmiroyxcg
                  .btktsyzjpevueiiqpxe(
                     this.bxlmatrogqhhngijwkl.field_1724,
                     this.bxlmatrogqhhngijwkl.field_1687,
                     this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
                  );
      }
   }

   private bcqpcjqaynpybhuwhwc bfbjjyvjcslsvoaeclb() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      class_638 var2 = this.bxlmatrogqhhngijwkl.field_1687;
      class_2535 var3 = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      Object var4 = this.bkmqnomumbbrihbdorq;
      class_437 var5 = this.bmuputtpyvbqfhmeyni;
      int var6 = this.bcnvrcngmtgkbwouewg;
      class_1799 var7 = this.baoowhteskuatyxixkp;
      class_1799 var8 = this.bokjnqwypanntnzwitm;
      long var9 = ++this.boncbdqtvimuqiyraxx;
      return new bcqpcjqaynpybhuwhwc(
         () -> {
            class_634 var11 = this.bxlmatrogqhhngijwkl.method_1562();
            boolean var12 = this.blnkycjhotsdbmeggss()
               && this.bdhlefwtukkelbsclbc.active()
               && !this.bdhlefwtukkelbsclbc.bckkgzckssokflycpoy(System.nanoTime() / 1000000L)
               && this.boncbdqtvimuqiyraxx == var9
               && this.bcqbfnadvrafdsssrqr
               && this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING
               && this.bxlmatrogqhhngijwkl.field_1724 == var1
               && this.bxlmatrogqhhngijwkl.field_1687 == var2
               && var11 != null
               && var11.method_48296() == var3
               && this.bxlmatrogqhhngijwkl.field_1755 == var5
               && var1.field_7512 == var4
               && var1.field_7498 == var4
               && var1.method_5805()
               && !var1.method_7325()
               && this.bxlmatrogqhhngijwkl.method_1569()
               && var4 != null
               && var1.field_7512.method_34255().method_7960()
               && var7.method_31574(class_1802.field_8288)
               && class_1799.method_7973(var1.method_31548().method_5438(var6), var7)
               && class_1799.method_7973(var1.method_6079(), var8);
            if (var12) {
               long var13 = System.nanoTime() / 1000000L;
               this.bqemobromqmdsxtgssv = bmzoigbiecumonpxmfm.befdkyxdvwlsgqbwruu(var1, var2);
               this.bixbhsecrmyodpzmzov.bprnrggxkjavxdbroxw(var13, this.bochaqvizylpxwaxiob);
               this.brlrugolpvuwbgdbcue.bylqppvrivjcegolaag(var13, var1.field_6012);
               this.bsldkoarxoylvhlhgnp();
            }

            return var12;
         }
      );
   }

   private void begwtsjhpjfbmsqdinn() {
      int var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
      int var2 = this.bzfunvycbaqmiroyxcg.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
      boolean var3 = this.bxlmatrogqhhngijwkl.field_1755 instanceof class_490
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960();
      if (var2 >= 0
         && var1 != var2
         && (this.bxlmatrogqhhngijwkl.field_1755 == null || this.bxlmatrogqhhngijwkl.field_1755 instanceof class_408 || var3)
         && this.bxlmatrogqhhngijwkl.field_1724 == this.brrtufkqopvfwrapssa
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bcsayptmquteobpkgqc
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bkmqnomumbbrihbdorq
         && this.bxlmatrogqhhngijwkl.field_1724.field_7512 == this.bxlmatrogqhhngijwkl.field_1724.field_7498) {
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var2);
      }
   }

   private boolean bqigybncqogitgtjaon() {
      return this.bcqbfnadvrafdsssrqr && this.bqaaxmiiwrxzzcrliek();
   }

   private boolean bixfwsjrscfrhqkqoeq() {
      com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
      return this.bcqbfnadvrafdsssrqr && var1 != null && var1.busdwrbbhssrwpltfkl();
   }

   private boolean bqaaxmiiwrxzzcrliek() {
      com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
      return var1 != null && var1.bwecgcdpjikfciuveny();
   }

   private void binyuimfebbhfqnxxll() {
      class_490 var1 = this.bonkrecfqzezswazumh;
      this.bonkrecfqzezswazumh = null;
      if (var1 != null && this.bxlmatrogqhhngijwkl.field_1755 == var1 && this.bbnegtkugqrflkomaij()) {
         if (!this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()) {
            this.bixbhsecrmyodpzmzov.bevvfjhkrxdvsmkbtwa();
         } else {
            this.bfolzfzjdjhcpigbkqw = var1;
            this.blfeoiuqcvxamzozqud = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
            this.bixbhsecrmyodpzmzov.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724.field_6012, true);

            try {
               var1.method_25419();
            } catch (Error | RuntimeException var3) {
               this.bfolzfzjdjhcpigbkqw = null;
               this.bixbhsecrmyodpzmzov.bevvfjhkrxdvsmkbtwa();
               throw var3;
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(long var1, String var3) {
      if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.IDLE
         && this.brlrugolpvuwbgdbcue.bphininbczocidvalro() != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.COOLDOWN) {
         if (this.bcqbfnadvrafdsssrqr) {
            this.benumylyzzmtucdkghr(var1, 150L, var3);
         } else {
            this.bkctflqpmnptkckehdv(var1, 150L, var3);
         }
      }
   }

   private void bkctflqpmnptkckehdv(long var1, long var3, String var5) {
      this.begwtsjhpjfbmsqdinn();
      this.binyuimfebbhfqnxxll();
      this.besjpafdfvxolgfgcqt();
      this.brlrugolpvuwbgdbcue.bzmjafghqhyoewxwcdt(var1, var3);
      this.bmpfzqxlgwzkovccidr(var5);
   }

   private void bopxtiyxonkeogyapfg() {
      if (!this.bcqbfnadvrafdsssrqr && this.bonkrecfqzezswazumh == null) {
         this.begwtsjhpjfbmsqdinn();
         this.binyuimfebbhfqnxxll();
         this.brlrugolpvuwbgdbcue.bkdfmnkzuiqmhvcczww();
         this.besjpafdfvxolgfgcqt();
      } else {
         this.benumylyzzmtucdkghr(System.nanoTime() / 1000000L, 0L, "inventory preparation changed");
      }
   }

   private void besjpafdfvxolgfgcqt() {
      if (this.blxmbnmkbsefgdjfouk != null) {
         this.blxmbnmkbsefgdjfouk.bcnsuxxpugkajjdfvrp();
      }

      this.blxmbnmkbsefgdjfouk = null;
      this.boncbdqtvimuqiyraxx++;
      this.bcqbfnadvrafdsssrqr = false;
      this.bcnvrcngmtgkbwouewg = -1;
      this.bvjcspehvrvgkmjyvjx = false;
      this.bqemobromqmdsxtgssv = -1L;
      this.baoowhteskuatyxixkp = this.bokjnqwypanntnzwitm = class_1799.field_8037;
      this.bkmqnomumbbrihbdorq = null;
      this.bmuputtpyvbqfhmeyni = null;
      this.bsbjsyqpjztcferlyum = null;
      this.bndvozdrmhvtonjxbkm = this.bhgwxohujhrvdtriufy = 0L;
      this.brdmjvrszghpfpyvolx = 0L;
      this.bclcavponbglpbyrazj = Integer.MIN_VALUE;
      this.bbbdkibxwbekctxedim = Integer.MIN_VALUE;
      this.bhifgasdbntrkbxhxjy = null;
      this.bwkhuwqyehufchexzhf = false;
   }

   private long bwmiiehsidsysdcmdfi() {
      return Math.max(this.bzcnvoljxpxtgvgfars.bgchnprwtirmjdwzuhn(), 3L * this.bwgihyxitvepcmmembh() + 250L);
   }

   private boolean bbnegtkugqrflkomaij() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.brrtufkqopvfwrapssa
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bcsayptmquteobpkgqc
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1562() == this.bbqswxpldesafimdtsg;
   }

   private boolean bdetdshbuuspavyrrrf() {
      return this.bbnegtkugqrflkomaij()
         && this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION
         && !this.baahzvxzqtkomebjjuv();
   }

   private boolean brnlximpgvubsedispn() {
      com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.movement.bfxqezogxjgsojjjzvw.bygtulsjgbsqftvtjzq();
      return com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd() || var1 != null && var1.busdwrbbhssrwpltfkl();
   }

   private void btqrcmqinkfxbqptkfu(long var1) {
      if (this.bixbhsecrmyodpzmzov.bboxtdnyzmdsrmaxoxk()) {
         boolean var3 = this.brnlximpgvubsedispn();
         if (this.bfolzfzjdjhcpigbkqw != null && this.bxlmatrogqhhngijwkl.field_1755 == this.bfolzfzjdjhcpigbkqw && this.bbnegtkugqrflkomaij()) {
            if (!this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960()) {
               this.bixbhsecrmyodpzmzov.bevvfjhkrxdvsmkbtwa();
               this.bfolzfzjdjhcpigbkqw = null;
            } else if (!var3 && this.blfeoiuqcvxamzozqud != var1) {
               this.blfeoiuqcvxamzozqud = var1;

               try {
                  this.bfolzfzjdjhcpigbkqw.method_25419();
               } catch (Error | RuntimeException var8) {
                  this.bfolzfzjdjhcpigbkqw = null;
                  this.bixbhsecrmyodpzmzov.bevvfjhkrxdvsmkbtwa();
                  throw var8;
               } finally {
                  var3 = this.brnlximpgvubsedispn();
               }
            }
         }

         boolean var4 = this.bfolzfzjdjhcpigbkqw == null || this.bxlmatrogqhhngijwkl.field_1755 != this.bfolzfzjdjhcpigbkqw;
         if (var4 && !var3) {
            this.bfolzfzjdjhcpigbkqw = null;
         }

         if (this.bixbhsecrmyodpzmzov.benumylyzzmtucdkghr(var1, var4, var3)) {
            this.bfolzfzjdjhcpigbkqw = null;
         }

         if (!this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp()) {
            this.bpadcngjyypvdcbmlwp();
         }
      }
   }

   private void benumylyzzmtucdkghr(long var1, long var3, String var5) {
      long var6 = this.bxlmatrogqhhngijwkl.field_1724 == null ? Long.MIN_VALUE : this.bxlmatrogqhhngijwkl.field_1724.field_6012;
      boolean var8 = this.bixbhsecrmyodpzmzov.bruvxhohlszpihxezct();
      this.begwtsjhpjfbmsqdinn();

      try {
         this.binyuimfebbhfqnxxll();
      } finally {
         this.besjpafdfvxolgfgcqt();
         this.brlrugolpvuwbgdbcue.bzmjafghqhyoewxwcdt(var1, var3);
         if (!var8 && this.bfolzfzjdjhcpigbkqw == null) {
            this.bixbhsecrmyodpzmzov.borkkoaljszaheqpzuh();
         } else {
            this.bixbhsecrmyodpzmzov.btktsyzjpevueiiqpxe(var6, this.bfolzfzjdjhcpigbkqw != null);
         }

         if (!this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp()) {
            this.bpadcngjyypvdcbmlwp();
         }

         this.blcugctfrtapcqkigzp = var6;
         this.btqrcmqinkfxbqptkfu(var6);
         this.bmpfzqxlgwzkovccidr(var5);
      }
   }

   private boolean bssjifcbliuubueddkh(long var1, long var3) {
      if (this.brrtufkqopvfwrapssa != this.bxlmatrogqhhngijwkl.field_1724
         || this.bcsayptmquteobpkgqc != this.bxlmatrogqhhngijwkl.field_1687
         || this.bbqswxpldesafimdtsg != this.bxlmatrogqhhngijwkl.method_1562()) {
         this.bpadcngjyypvdcbmlwp();
         this.bdhlefwtukkelbsclbc.bfmtwyfyiykalzmsxfp();
         this.begwtsjhpjfbmsqdinn();
         this.bonkrecfqzezswazumh = this.bfolzfzjdjhcpigbkqw = null;
         this.brlrugolpvuwbgdbcue.bobwzwehhhdsnmvhjhg();
         this.besjpafdfvxolgfgcqt();
         this.bixbhsecrmyodpzmzov.bobwzwehhhdsnmvhjhg();
         this.blcugctfrtapcqkigzp = Long.MIN_VALUE;
         this.brrtufkqopvfwrapssa = this.bxlmatrogqhhngijwkl.field_1724;
         this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
         this.bbqswxpldesafimdtsg = this.bxlmatrogqhhngijwkl.method_1562();
      }

      if (!this.bbnegtkugqrflkomaij() || this.bxlmatrogqhhngijwkl.field_1761 == null) {
         return true;
      } else if (this.bdhlefwtukkelbsclbc.bckkgzckssokflycpoy(var1)) {
         if (this.bcqbfnadvrafdsssrqr) {
            this.benumylyzzmtucdkghr(var1, 250L, "inventory input guard timed out");
         }

         this.bpadcngjyypvdcbmlwp();
         return true;
      } else {
         if (this.bdhlefwtukkelbsclbc.active()) {
            this.buildzptucejjuytrjl(false);
         }

         this.bixbhsecrmyodpzmzov.bmltgtyahuzmwdhcvsh(this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8288));
         if (this.bxlmatrogqhhngijwkl.field_1724.method_5805() && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()) {
            if (this.bixbhsecrmyodpzmzov.bboxtdnyzmdsrmaxoxk()) {
               this.btqrcmqinkfxbqptkfu(var3);
               return this.bixbhsecrmyodpzmzov.bknmomwgunizwksewnp() || this.blcugctfrtapcqkigzp == var3;
            } else if (this.blcugctfrtapcqkigzp == var3) {
               return true;
            } else {
               if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() == blnkycjhotsdbmeggss.benumylyzzmtucdkghr.REACTION
                  && (!this.blnkycjhotsdbmeggss() || this.baahzvxzqtkomebjjuv() || this.bharakbazttioqmcbsc() < 0)) {
                  this.bopxtiyxonkeogyapfg();
               }

               if (this.bcqbfnadvrafdsssrqr && this.bmuputtpyvbqfhmeyni != null) {
                  boolean var5 = this.bxlmatrogqhhngijwkl.field_1755 != this.bmuputtpyvbqfhmeyni
                     || this.bxlmatrogqhhngijwkl.field_1724.field_7512 != this.bkmqnomumbbrihbdorq
                     || !this.bxlmatrogqhhngijwkl.field_1724.field_7512.method_34255().method_7960();
                  if (var5) {
                     this.bixbhsecrmyodpzmzov.bevvfjhkrxdvsmkbtwa();
                     this.bonkrecfqzezswazumh = this.bfolzfzjdjhcpigbkqw = null;
                     this.benumylyzzmtucdkghr(var1, 150L, "inventory handed to user");
                     return true;
                  }

                  if (this.bixbhsecrmyodpzmzov.bckkgzckssokflycpoy(var1)) {
                     this.benumylyzzmtucdkghr(var1, 250L, "inventory operation timed out");
                     return true;
                  }
               }

               if (this.blxmbnmkbsefgdjfouk != null && this.blxmbnmkbsefgdjfouk.batqmzqcbmuzfjtbnmu()) {
                  if (this.bcqbfnadvrafdsssrqr) {
                     this.benumylyzzmtucdkghr(var1, 150L, "deferred inventory changed");
                  } else {
                     this.bkctflqpmnptkckehdv(var1, 150L, "deferred inventory changed");
                  }

                  return true;
               } else if (this.bwkhuwqyehufchexzhf) {
                  this.benumylyzzmtucdkghr(var1, 150L, "native inventory source changed");
                  return true;
               } else if (this.brlrugolpvuwbgdbcue.bphininbczocidvalro() != blnkycjhotsdbmeggss.benumylyzzmtucdkghr.WAITING) {
                  return false;
               } else if (this.bcqbfnadvrafdsssrqr && this.blxmbnmkbsefgdjfouk != null && this.blxmbnmkbsefgdjfouk.bkezlapyhaqdnltroyl()) {
                  return true;
               } else {
                  if (this.brlrugolpvuwbgdbcue.bbavkrqgdspgwpuplyz(var3)) {
                     this.begwtsjhpjfbmsqdinn();
                  }

                  boolean var13 = com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd() || this.bqigybncqogitgtjaon();
                  class_1799 var6 = this.bcnvrcngmtgkbwouewg < 0
                     ? class_1799.field_8037
                     : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bcnvrcngmtgkbwouewg);
                  boolean var7 = this.bcnvrcngmtgkbwouewg >= 0 && class_1799.method_7973(var6, this.bokjnqwypanntnzwitm);
                  boolean var8 = var7
                     && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6079(), this.baoowhteskuatyxixkp)
                     && this.baoowhteskuatyxixkp.method_31574(class_1802.field_8288);
                  boolean var9 = (this.bcqbfnadvrafdsssrqr || this.bvjcspehvrvgkmjyvjx)
                     && var8
                     && this.bqemobromqmdsxtgssv >= 0L
                     && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        this.bqemobromqmdsxtgssv,
                        blnkycjhotsdbmeggss.bzkstwxwvmfnbzwwxya(this.bcnvrcngmtgkbwouewg),
                        this.bokjnqwypanntnzwitm,
                        45,
                        this.baoowhteskuatyxixkp
                     );
                  boolean var10 = this.bcqbfnadvrafdsssrqr
                     && !var8
                     && this.bqemobromqmdsxtgssv >= 0L
                     && bmzoigbiecumonpxmfm.bkctflqpmnptkckehdv(
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        this.bqemobromqmdsxtgssv,
                        blnkycjhotsdbmeggss.bzkstwxwvmfnbzwwxya(this.bcnvrcngmtgkbwouewg),
                        var6,
                        45,
                        this.bxlmatrogqhhngijwkl.field_1724.method_6079()
                     );
                  blnkycjhotsdbmeggss.bkctflqpmnptkckehdv var11 = this.brlrugolpvuwbgdbcue
                     .bkctflqpmnptkckehdv(var1, var13, var8, var7, this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7960(), var9);
                  if (var10 && !var13 && var11 != blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.CONSUMED) {
                     var11 = blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.EXPIRED;
                  }

                  if (var11 != blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.WAIT && this.brlrugolpvuwbgdbcue.bbavkrqgdspgwpuplyz(var3)) {
                     String var12 = var11 == blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.CONSUMED
                        ? "replacement totem already consumed"
                        : (
                           var11 == blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.EXPIRED
                              ? (var10 ? "received inventory correction" : "swap response timed out")
                              : (var9 ? "received swapped stacks" : "native swap prediction stable")
                        );
                     this.blcugctfrtapcqkigzp = var3;
                     if (this.bcqbfnadvrafdsssrqr) {
                        this.benumylyzzmtucdkghr(var1, var11 == blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.EXPIRED ? 250L : 0L, var12);
                     } else {
                        this.bkctflqpmnptkckehdv(var1, var11 == blnkycjhotsdbmeggss.bkctflqpmnptkckehdv.EXPIRED ? 250L : 0L, var12);
                     }
                  }

                  return true;
               }
            }
         } else {
            if (!this.bcqbfnadvrafdsssrqr && this.bonkrecfqzezswazumh == null) {
               this.begwtsjhpjfbmsqdinn();
               this.brlrugolpvuwbgdbcue.bobwzwehhhdsnmvhjhg();
               this.besjpafdfvxolgfgcqt();
            } else {
               this.benumylyzzmtucdkghr(var1, 150L, "player unavailable");
            }

            return true;
         }
      }
   }

   private int bwgihyxitvepcmmembh() {
      class_640 var1 = this.bxlmatrogqhhngijwkl.method_1562().method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
      return var1 == null ? 0 : Math.max(0, var1.method_2959());
   }

   private bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv buqnhhqfbobpqigaewe(int var1) {
      boolean var2 = bvstnjxpbfdssgkdfnp.benumylyzzmtucdkghr(this.bekpocqwkhajtpegdyw(), var1);
      bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv var3 = this.bumveaqhfhltgqvdblr.bzasaihdbjxonxhsoky("Responsive")
         ? bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.RESPONSIVE
         : (
            this.bumveaqhfhltgqvdblr.bzasaihdbjxonxhsoky("Adaptive")
               ? bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.ADAPTIVE
               : bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv.CLASSIC
         );
      return new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
         var3,
         var2,
         this.bszdrrolfqmwhhpuzxs.bgchnprwtirmjdwzuhn(),
         var2 ? this.bnczulshhfpheqkqnyg.bgchnprwtirmjdwzuhn() : 0,
         var2 ? this.behbyadomvuhdjgrjcw.bgchnprwtirmjdwzuhn() : 0
      );
   }

   private long bkctflqpmnptkckehdv(bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var1) {
      return bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv(
         var1.strategy(), var1.inventory(), var1.reaction(), var1.extraDelayMillis(), this.bgknsycdgrbbesfjifp.nextGaussian()
      );
   }

   private void bmpfzqxlgwzkovccidr(String var1) {
      if (this.bibrvjslecmivkjyakn.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("§7[AutoTotem] §f" + var1));
      }
   }

   private record bkctflqpmnptkckehdv(
      bcfzomvgwsgotwxspjc.bkctflqpmnptkckehdv strategy, boolean inventory, int reaction, int extraDelayMillis, int clickDelayMillis
   ) {
   }
}
