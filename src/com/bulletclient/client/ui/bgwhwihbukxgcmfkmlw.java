package com.bulletclient.client.ui;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1041;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.lwjgl.glfw.GLFW;

public class bgwhwihbukxgcmfkmlw extends class_437 {
   private static final int byluvgdscwvligxfixu = 18;
   private static final int bzewzvrxwbhtjamuyyd = 16;
   private static final int bzkngyzujfjlaeswcli = 20;
   private static final int beixtqwbjjxafzqrjca = 16;
   private static final int btnudqckrmwixrgzsob = 50;
   private static final int bviuywwwphvmdcolqbi = 20;
   private final com.bulletclient.client.module.setting.benumylyzzmtucdkghr bnxjofsocjunyjswrln;
   private final List<String> bchuealpquusdesmgfv = new ArrayList();
   private final Set<String> bntdbojzhwxcnmlttoc = new HashSet();
   private final List<com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bmucsmnwaqudxqpsjjr = new ArrayList();
   private final List<com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bpmeapycvbjnqvrlwzc = new ArrayList();
   private final Map<String, com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv> bossnyogizfnkejqavl = new HashMap();
   private String search = "";
   private int bointpcrangkmvszhqu;
   private int bxaffjvhkjcmigidgkc;
   private int bopobecetmsfcohhtsu;
   private int besezyqlkkbpqvtggyg;
   private boolean bbqpoxhsixpnxidavan;
   private boolean bozxnrqpibwikwlgeba;
   private int bzgehzrxlarlzgvbcbq;
   private int bmgxshiyxkzadlpybqd;
   private int bjfhvjneasvgguigtud;
   private int bjnqwaymzxkcegztial;
   private int bmfrcnzmpxbxcozszmu;
   private int bqoqwangzypvtmdvnzs;
   private int bcpfkkzzofpmqqzkwtz;

   public bgwhwihbukxgcmfkmlw(com.bulletclient.client.module.setting.benumylyzzmtucdkghr var1) {
      super(class_2561.method_43470(var1.brsscgfakuaavfclqov()));
      this.bnxjofsocjunyjswrln = var1;
      this.bchuealpquusdesmgfv.addAll(var1.bfiabldqeypceaupexb());
      this.bntdbojzhwxcnmlttoc.addAll(this.bchuealpquusdesmgfv);
      this.bmucsmnwaqudxqpsjjr.addAll(var1.brxghkzndjjjpgykaws());

      for (com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var3 : this.bmucsmnwaqudxqpsjjr) {
         this.bossnyogizfnkejqavl.put(var3.path(), var3);
      }

      if (var1.bfbtwnsojrgvexfblol()) {
         this.bpmeapycvbjnqvrlwzc.addAll(this.bmucsmnwaqudxqpsjjr);
      }
   }

   private void bivsbjhnhfbzqjnnite() {
      class_1041 var1 = class_310.method_1551().method_22683();
      this.bzgehzrxlarlzgvbcbq = var1.method_4486();
      this.bmgxshiyxkzadlpybqd = var1.method_4502();
      this.bjfhvjneasvgguigtud = (this.bzgehzrxlarlzgvbcbq - 24) / 2;
      this.bjnqwaymzxkcegztial = 50;
      this.bmfrcnzmpxbxcozszmu = Math.max(18, this.bmgxshiyxkzadlpybqd - this.bjnqwaymzxkcegztial - 20);
      this.bqoqwangzypvtmdvnzs = 8;
      this.bcpfkkzzofpmqqzkwtz = this.bzgehzrxlarlzgvbcbq - 8 - this.bjfhvjneasvgguigtud;
      this.bopobecetmsfcohhtsu = Math.max(0, this.bpmeapycvbjnqvrlwzc.size() * 18 + 4 - this.bmfrcnzmpxbxcozszmu);
      this.besezyqlkkbpqvtggyg = Math.max(0, this.bchuealpquusdesmgfv.size() * 18 + 4 - this.bmfrcnzmpxbxcozszmu);
      this.bointpcrangkmvszhqu = bprnrggxkjavxdbroxw(this.bointpcrangkmvszhqu, 0, this.bopobecetmsfcohhtsu);
      this.bxaffjvhkjcmigidgkc = bprnrggxkjavxdbroxw(this.bxaffjvhkjcmigidgkc, 0, this.besezyqlkkbpqvtggyg);
   }

   private static int bprnrggxkjavxdbroxw(int var0, int var1, int var2) {
      return var0 < var1 ? var1 : (var0 > var2 ? var2 : var0);
   }

   private void bzgiiawguzivihwfwwd() {
      this.bpmeapycvbjnqvrlwzc.clear();
      this.bointpcrangkmvszhqu = 0;
      String var1 = this.search.trim().toLowerCase(Locale.ROOT).replace(' ', '_');
      if (var1.isEmpty()) {
         if (this.bnxjofsocjunyjswrln.bfbtwnsojrgvexfblol()) {
            this.bpmeapycvbjnqvrlwzc.addAll(this.bmucsmnwaqudxqpsjjr);
         }
      } else {
         String[] var2 = var1.split("_+");
         ArrayList var3 = new ArrayList();

         for (int var4 = 0; var4 < 5; var4++) {
            var3.add(new ArrayList());
         }

         for (com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var5 : this.bmucsmnwaqudxqpsjjr) {
            String var6 = var5.path();
            String var7 = var5.label().toLowerCase(Locale.ROOT).replace(' ', '_');
            if (benumylyzzmtucdkghr(var6, var7, var2)) {
               ((List)var3.get(bkctflqpmnptkckehdv(var6, var7, var1))).add(var5);
            }
         }

         for (List var10 : var3) {
            this.bpmeapycvbjnqvrlwzc.addAll(var10);
         }
      }
   }

   private static boolean benumylyzzmtucdkghr(String var0, String var1, String[] var2) {
      for (String var6 : var2) {
         if (!var6.isEmpty() && !var0.contains(var6) && !var1.contains(var6)) {
            return false;
         }
      }

      return true;
   }

   private static int bkctflqpmnptkckehdv(String var0, String var1, String var2) {
      if (var0.equals(var2)) {
         return 0;
      } else if (var0.startsWith(var2)) {
         return 1;
      } else if (var1.startsWith(var2) || barmyywqevseuzkmjfd(var0, var2)) {
         return 2;
      } else {
         return var0.contains(var2) ? 3 : 4;
      }
   }

   private static boolean barmyywqevseuzkmjfd(String var0, String var1) {
      for (int var2 = var0.indexOf(95); var2 >= 0; var2 = var0.indexOf(95, var2 + 1)) {
         if (var0.startsWith(var1, var2 + 1)) {
            return true;
         }
      }

      return false;
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      this.bivsbjhnhfbzqjnnite();
      class_327 var5 = class_310.method_1551().field_1772;
      var1.method_25294(0, 0, this.bzgehzrxlarlzgvbcbq, this.bmgxshiyxkzadlpybqd, -703590382);
      bkqwgsrictoqtiazwbn.bvgzgwrclrwtmyyzdmz(var1, 3, 3, this.bzgehzrxlarlzgvbcbq - 6, this.bmgxshiyxkzadlpybqd - 6, 12);
      int var6 = this.bzgehzrxlarlzgvbcbq - 16;
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, 8, 20, var6, 16, false, bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var2, var3, 8, 20, var6, 16));
      int var7 = bdluwaykotlusfilabl.benumylyzzmtucdkghr(var5, 20, 16);
      String var8 = this.bpmeapycvbjnqvrlwzc.size() + " / " + this.bmucsmnwaqudxqpsjjr.size();
      int var9 = var5.method_1727(var8);
      if (this.search.isEmpty()) {
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var5, "Type to search...", 12, var7, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      } else {
         String var10 = bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var5, this.search, var6 - var9 - 30);
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, var5, var10, 12, var7, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
         if (bxlrbwggitbjmynjyzm.bhivfippnewpzelkqkh() % 1.0F < 0.5F) {
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 13 + var5.method_1727(var10), 23, 1, 10, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
         }

         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
            var1,
            var5,
            "x",
            this.bzgehzrxlarlzgvbcbq - 15,
            var7,
            bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var2, var3, this.bzgehzrxlarlzgvbcbq - 18, 20, 14, 16)
               ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk()
               : bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
         );
      }

      bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var1, var5, var8, this.bzgehzrxlarlzgvbcbq - 22, var7, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml);
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var1, var5, "Available", this.bqoqwangzypvtmdvnzs + 2, this.bjnqwaymzxkcegztial - 11, bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
         var1,
         var5,
         "Selected (" + this.bchuealpquusdesmgfv.size() + ")",
         this.bcpfkkzzofpmqqzkwtz + 2,
         this.bjnqwaymzxkcegztial - 11,
         bxlrbwggitbjmynjyzm.bcpudaefgtayqfwtxml
      );
      this.bkctflqpmnptkckehdv(var1, var5, var2, var3, this.bqoqwangzypvtmdvnzs, true);
      this.bkctflqpmnptkckehdv(var1, var5, var2, var3, this.bcpfkkzzofpmqqzkwtz, false);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, int var3, int var4, int var5, boolean var6) {
      bkqwgsrictoqtiazwbn.benumylyzzmtucdkghr(var1, var5, this.bjnqwaymzxkcegztial, this.bjfhvjneasvgguigtud, this.bmfrcnzmpxbxcozszmu, false, false);
      int var7 = var6 ? this.bointpcrangkmvszhqu : this.bxaffjvhkjcmigidgkc;
      int var8 = var6 ? this.bopobecetmsfcohhtsu : this.besezyqlkkbpqvtggyg;
      int var9 = var6 ? this.bpmeapycvbjnqvrlwzc.size() : this.bchuealpquusdesmgfv.size();
      boolean var10 = bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, var5, this.bjnqwaymzxkcegztial, this.bjfhvjneasvgguigtud, this.bmfrcnzmpxbxcozszmu);
      int var11 = var5 + 3 + 16 + 4;
      int var12 = this.bjfhvjneasvgguigtud - (var11 - var5) - 8;
      bdluwaykotlusfilabl.bvgzgwrclrwtmyyzdmz(var1, var5 + 1, this.bjnqwaymzxkcegztial + 1, this.bjfhvjneasvgguigtud - 2, this.bmfrcnzmpxbxcozszmu - 2);

      for (int var13 = 0; var13 < var9; var13++) {
         int var14 = this.bjnqwaymzxkcegztial + 2 - var7 + var13 * 18;
         if (var14 + 18 > this.bjnqwaymzxkcegztial && var14 < this.bjnqwaymzxkcegztial + this.bmfrcnzmpxbxcozszmu) {
            String var15 = var6
               ? ((com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv)this.bpmeapycvbjnqvrlwzc.get(var13)).path()
               : (String)this.bchuealpquusdesmgfv.get(var13);
            boolean var16 = this.bntdbojzhwxcnmlttoc.contains(var15);
            if (var16) {
               var1.method_25294(var5 + 1, var14, var5 + this.bjfhvjneasvgguigtud - 1, var14 + 18 - 1, 818520615);
            } else if (var10 && var4 >= var14 && var4 < var14 + 18) {
               var1.method_25294(var5 + 1, var14, var5 + this.bjfhvjneasvgguigtud - 1, var14 + 18 - 1, 419430399);
            }

            class_1799 var17 = this.bqkqvgrdkneczhplnqo(var15);
            if (!var17.method_7960() && var14 >= this.bjnqwaymzxkcegztial && var14 + 18 <= this.bjnqwaymzxkcegztial + this.bmfrcnzmpxbxcozszmu) {
               var1.method_51445(var17, var5 + 3, var14 + 1);
            }

            bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
               var1,
               var2,
               bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var2, var15, var12),
               var11,
               var14 + 5,
               var16 ? -3562969 : bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc
            );
         }
      }

      bdluwaykotlusfilabl.bhchzcpptyvoksmewkr(var1);
      if (var8 > 0) {
         int var18 = var9 * 18 + 4;
         int var20 = Math.max(8, this.bmfrcnzmpxbxcozszmu * this.bmfrcnzmpxbxcozszmu / Math.max(var18, 1));
         int var21 = this.bmfrcnzmpxbxcozszmu - var20;
         int var22 = this.bjnqwaymzxkcegztial + (var21 > 0 ? var7 * var21 / var8 : 0);
         int var23 = var5 + this.bjfhvjneasvgguigtud - 2 - 2;
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var23, this.bjnqwaymzxkcegztial, 2, this.bmfrcnzmpxbxcozszmu, 872415231);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var23, var22, 2, var20, 1, bxlrbwggitbjmynjyzm.accent());
      }

      if (var9 == 0) {
         String var19 = var6
            ? (
               this.search.isEmpty() && !this.bnxjofsocjunyjswrln.bfbtwnsojrgvexfblol()
                  ? "Type to search items"
                  : (this.search.isEmpty() ? "Registry is empty" : "No matches for \"" + this.search + "\"")
            )
            : "Nothing selected";
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(
            var1,
            var2,
            var19,
            var5,
            this.bjfhvjneasvgguigtud,
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var2, this.bjnqwaymzxkcegztial, this.bmfrcnzmpxbxcozszmu),
            bxlrbwggitbjmynjyzm.buoezzkdawkuvqljuoz
         );
      }
   }

   private class_1799 bqkqvgrdkneczhplnqo(String var1) {
      com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var2 = (com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv)this.bossnyogizfnkejqavl
         .get(var1);
      return var2 == null ? class_1799.field_8037 : var2.icon();
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (var1.method_74245() != 0) {
         return super.method_25402(var1, var2);
      } else {
         this.bivsbjhnhfbzqjnnite();
         int var3 = (int)var1.comp_4798();
         int var4 = (int)var1.comp_4799();
         if (!this.search.isEmpty() && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.bzgehzrxlarlzgvbcbq - 18, 20, 14, 16)) {
            this.search = "";
            this.bzgiiawguzivihwfwwd();
            return true;
         } else if (this.bkctflqpmnptkckehdv(var3, var4, this.bqoqwangzypvtmdvnzs, true)
            || this.bkctflqpmnptkckehdv(var3, var4, this.bcpfkkzzofpmqqzkwtz, false)) {
            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var3, var4, this.bqoqwangzypvtmdvnzs, this.bjnqwaymzxkcegztial, this.bjfhvjneasvgguigtud, this.bmfrcnzmpxbxcozszmu
         )) {
            int var7 = this.bpywisneejwqpwojmfi(var4, this.bointpcrangkmvszhqu);
            if (var7 >= 0 && var7 < this.bpmeapycvbjnqvrlwzc.size()) {
               this.bqkvuckocjzmvbdmkxp(
                  ((com.bulletclient.client.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv)this.bpmeapycvbjnqvrlwzc.get(var7)).path()
               );
            }

            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(
            var3, var4, this.bcpfkkzzofpmqqzkwtz, this.bjnqwaymzxkcegztial, this.bjfhvjneasvgguigtud, this.bmfrcnzmpxbxcozszmu
         )) {
            int var5 = this.bpywisneejwqpwojmfi(var4, this.bxaffjvhkjcmigidgkc);
            if (var5 >= 0 && var5 < this.bchuealpquusdesmgfv.size()) {
               String var6 = (String)this.bchuealpquusdesmgfv.remove(var5);
               this.bntdbojzhwxcnmlttoc.remove(var6);
               this.bnxjofsocjunyjswrln.bowbyjwdlahookjtrcy(var6);
               this.bivsbjhnhfbzqjnnite();
            }

            return true;
         } else {
            return super.method_25402(var1, var2);
         }
      }
   }

   private int bpywisneejwqpwojmfi(int var1, int var2) {
      int var3 = var1 - this.bjnqwaymzxkcegztial - 2 + var2;
      return var3 < 0 ? -1 : var3 / 18;
   }

   private void bqkvuckocjzmvbdmkxp(String var1) {
      if (this.bntdbojzhwxcnmlttoc.remove(var1)) {
         this.bchuealpquusdesmgfv.remove(var1);
         this.bnxjofsocjunyjswrln.bowbyjwdlahookjtrcy(var1);
      } else {
         this.bntdbojzhwxcnmlttoc.add(var1);
         this.bchuealpquusdesmgfv.add(var1);
         this.bnxjofsocjunyjswrln.bhtrpfetwbyhcyfogrv(var1);
      }

      this.bivsbjhnhfbzqjnnite();
   }

   private boolean bkctflqpmnptkckehdv(int var1, int var2, int var3, boolean var4) {
      if ((var4 ? this.bopobecetmsfcohhtsu : this.besezyqlkkbpqvtggyg) <= 0) {
         return false;
      } else {
         int var5 = var3 + this.bjfhvjneasvgguigtud - 2 - 2;
         if (!bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, var2, var5 - 2, this.bjnqwaymzxkcegztial, 6, this.bmfrcnzmpxbxcozszmu)) {
            return false;
         } else {
            if (var4) {
               this.bbqpoxhsixpnxidavan = true;
            } else {
               this.bozxnrqpibwikwlgeba = true;
            }

            this.bsxubcxqdnuuobulofm(var2, var4);
            return true;
         }
      }
   }

   private void bsxubcxqdnuuobulofm(int var1, boolean var2) {
      int var3 = var2 ? this.bpmeapycvbjnqvrlwzc.size() : this.bchuealpquusdesmgfv.size();
      int var4 = var2 ? this.bopobecetmsfcohhtsu : this.besezyqlkkbpqvtggyg;
      int var5 = Math.max(8, this.bmfrcnzmpxbxcozszmu * this.bmfrcnzmpxbxcozszmu / Math.max(var3 * 18 + 4, 1));
      int var6 = this.bmfrcnzmpxbxcozszmu - var5;
      int var7 = var6 > 0 ? (var1 - this.bjnqwaymzxkcegztial - var5 / 2) * var4 / var6 : 0;
      if (var2) {
         this.bointpcrangkmvszhqu = bprnrggxkjavxdbroxw(var7, 0, this.bopobecetmsfcohhtsu);
      } else {
         this.bxaffjvhkjcmigidgkc = bprnrggxkjavxdbroxw(var7, 0, this.besezyqlkkbpqvtggyg);
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (!this.bbqpoxhsixpnxidavan && !this.bozxnrqpibwikwlgeba) {
         return super.method_25403(var1, var2, var4);
      } else {
         this.bivsbjhnhfbzqjnnite();
         this.bsxubcxqdnuuobulofm((int)var1.comp_4799(), this.bbqpoxhsixpnxidavan);
         return true;
      }
   }

   public boolean method_25406(class_11909 var1) {
      this.bbqpoxhsixpnxidavan = false;
      this.bozxnrqpibwikwlgeba = false;
      return super.method_25406(var1);
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      this.bivsbjhnhfbzqjnnite();
      int var9 = (int)(var7 * 14.0);
      if (var1 >= this.bcpfkkzzofpmqqzkwtz) {
         this.bxaffjvhkjcmigidgkc = bprnrggxkjavxdbroxw(this.bxaffjvhkjcmigidgkc - var9, 0, this.besezyqlkkbpqvtggyg);
      } else {
         this.bointpcrangkmvszhqu = bprnrggxkjavxdbroxw(this.bointpcrangkmvszhqu - var9, 0, this.bopobecetmsfcohhtsu);
      }

      return true;
   }

   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (var2 == 256) {
         if (!this.search.isEmpty()) {
            this.search = "";
            this.bzgiiawguzivihwfwwd();
         } else {
            this.field_22787.method_1507(null);
         }

         return true;
      } else if (var2 == 259) {
         if (bnobzeuyjpgnwdjhgdg()) {
            this.search = "";
         } else if (!this.search.isEmpty()) {
            this.search = this.search.substring(0, this.search.offsetByCodePoints(this.search.length(), -1));
         }

         this.bzgiiawguzivihwfwwd();
         return true;
      } else if (bnobzeuyjpgnwdjhgdg() && var2 == 65) {
         this.search = "";
         this.bzgiiawguzivihwfwwd();
         return true;
      } else if (bnobzeuyjpgnwdjhgdg() && var2 == 86) {
         this.bhmdkyotdvzqexmpjtb();
         return true;
      } else {
         return super.method_25404(var1);
      }
   }

   public boolean method_25400(class_11905 var1) {
      String var2 = var1.method_74226();
      if (var2.isEmpty()) {
         return false;
      } else {
         int var3 = var2.codePointAt(0);
         if (var3 >= 32 && var3 != 127) {
            this.search = this.search + var2;
            this.bzgiiawguzivihwfwwd();
            return true;
         } else {
            return false;
         }
      }
   }

   private static boolean bnobzeuyjpgnwdjhgdg() {
      try {
         long var0 = class_310.method_1551().method_22683().method_4490();
         return GLFW.glfwGetKey(var0, 341) == 1 || GLFW.glfwGetKey(var0, 345) == 1;
      } catch (Throwable var2) {
         return false;
      }
   }

   private void bhmdkyotdvzqexmpjtb() {
      try {
         if (!(Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor) instanceof String var2 && !var2.isEmpty())) {
            return;
         }

         StringBuilder var3 = new StringBuilder(this.search);

         for (int var4 = 0; var4 < var2.length() && var3.length() < 64; var4++) {
            char var5 = var2.charAt(var4);
            if (var5 >= ' ' && var5 != 127) {
               var3.append(var5);
            }
         }

         this.search = var3.toString();
         this.bzgiiawguzivihwfwwd();
      } catch (Throwable var6) {
      }
   }
}
