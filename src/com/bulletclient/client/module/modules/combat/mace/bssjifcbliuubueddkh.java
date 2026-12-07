package com.bulletclient.client.module.modules.combat.mace;

import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3489;
import net.minecraft.class_3966;
import net.minecraft.class_7923;

public final class bssjifcbliuubueddkh extends bhchzcpptyvoksmewkr {
   private static final Set<String> bqtpzirbnyjpnnfmqqk = Set.of(
      "wooden_sword",
      "stone_sword",
      "copper_sword",
      "iron_sword",
      "golden_sword",
      "diamond_sword",
      "netherite_sword",
      "wooden_axe",
      "stone_axe",
      "copper_axe",
      "iron_axe",
      "golden_axe",
      "diamond_axe",
      "netherite_axe"
   );
   private static bssjifcbliuubueddkh bfprmvpgyckdvahmylb;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bakxsgxweiknyxrgnjx = this.add(
      new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Allowed Items", (String[])bqtpzirbnyjpnnfmqqk.toArray(String[]::new))
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqmwoisfmtdafbvyxps = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpqmzszqmlaxkdgcvxu = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Diagnostics", false)
   );
   private boolean bkohphwllzmiorpqfrd;
   private boolean brvfggiawakmdmzmsvv;

   public bssjifcbliuubueddkh() {
      super("Spear Reach", "SpearReach", "Select a hotbar spear when its native ray reaches the target and your held weapon does not");

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 : this.brunfjlqjtmxsooqzzx()) {
         if (var2 != this.bpqmzszqmlaxkdgcvxu
            && !var2.bbmhjtpwzmcvrguvfwy().equals("Allowed Items")
            && !var2.bbmhjtpwzmcvrguvfwy().equals("Only Players")
            && !var2.bbmhjtpwzmcvrguvfwy().equals("Visible")) {
            var2.benumylyzzmtucdkghr((BooleanSupplier)(() -> false));
         }
      }

      bfprmvpgyckdvahmylb = this;
   }

   public static bssjifcbliuubueddkh bjxjvvxrqxexzuzjucd() {
      return bfprmvpgyckdvahmylb;
   }

   public boolean bubpbptbxpphopdakev() {
      return true;
   }

   public boolean bmxytgchcxksfotxlzq() {
      return this.bqmwoisfmtdafbvyxps.bmwcsftxhkayxvxszyk();
   }

   public boolean bpxpyaaxhsgcpnceswg() {
      return false;
   }

   public String bclwdrvtplzlvhqsiyh() {
      return "Spear";
   }

   public double bpeyalvsrmqboupfsby() {
      return 4.5;
   }

   public boolean bpzotoruksazpirqayu(class_1799 var1) {
      if (var1 != null && !var1.method_7960() && this.bdweqfedteebsuatzjt(var1)) {
         if (this.bakxsgxweiknyxrgnjx.bfiabldqeypceaupexb().size() == bqtpzirbnyjpnnfmqqk.size()
            && this.bakxsgxweiknyxrgnjx.bfiabldqeypceaupexb().containsAll(bqtpzirbnyjpnnfmqqk)) {
            return var1.method_31573(class_3489.field_42611) || var1.method_31573(class_3489.field_42612);
         } else {
            class_2960 var2 = class_7923.field_41178.method_10221(var1.method_7909());
            return var2 != null
               && (this.bakxsgxweiknyxrgnjx.bxchgglfuquhpchhwhf(var2.method_12832()) || this.bakxsgxweiknyxrgnjx.bxchgglfuquhpchhwhf(var2.toString()));
         }
      } else {
         return false;
      }
   }

   public boolean bucoluonrhhcgfjnzzy(class_1799 var1) {
      return var1 != null && !var1.method_7960() && var1.method_31573(class_3489.field_63257);
   }

   @Override
   protected boolean bfxqezogxjgsojjjzvw(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var1) {
      return var1 != this.bpqmzszqmlaxkdgcvxu;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bmxhdmsyyewusypwexs();
      super.bjxdqckuiesknxsfats();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bmxhdmsyyewusypwexs();
      super.bucesqkqtpivjgfahau();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      boolean var1 = this.bpqmzszqmlaxkdgcvxu.bmwcsftxhkayxvxszyk()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434();
      boolean var2 = var1 && !this.bkohphwllzmiorpqfrd;
      this.bkohphwllzmiorpqfrd = var1;
      if (var2) {
         this.brvfggiawakmdmzmsvv = false;
         class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         if (!var3.method_7960() && this.bdweqfedteebsuatzjt(var3)) {
            if (!this.bpzotoruksazpirqayu(var3)) {
               class_2960 var7 = class_7923.field_41178.method_10221(var3.method_7909());
               this.byrvqokxuminwmkfmqs("Allowed Items excludes " + (var7 == null ? "the held item" : var7.method_12832()) + ".");
            } else if (this.bmxytgchcxksfotxlzq()
               && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var4
               && !(var4.method_17782() instanceof class_1657)) {
               this.byrvqokxuminwmkfmqs("Crosshair target is filtered by Only Players.");
            } else {
               for (int var6 = 0; var6 < 9; var6++) {
                  if (this.bucoluonrhhcgfjnzzy(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var6))) {
                     this.byrvqokxuminwmkfmqs("Held item allowed and spear found in hotbar.");
                     return;
                  }
               }

               this.byrvqokxuminwmkfmqs("No spear in hotbar.");
            }
         } else {
            this.byrvqokxuminwmkfmqs("Held item is ineligible.");
         }
      }
   }

   public void bfxqezogxjgsojjjzvw(String var1, boolean var2) {
      if (this.blnkycjhotsdbmeggss()
         && this.bpqmzszqmlaxkdgcvxu.bmwcsftxhkayxvxszyk()
         && !this.brvfggiawakmdmzmsvv
         && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.brvfggiawakmdmzmsvv = true;
         String var3 = var2 ? "Cancelled swap returned to the previous slot." : "Selected slot changed. Pending return cleared.";
         this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[" + var1 + "] " + var3), false);
      }
   }

   private void bmxhdmsyyewusypwexs() {
      this.bkohphwllzmiorpqfrd = false;
      this.brvfggiawakmdmzmsvv = false;
   }

   private void byrvqokxuminwmkfmqs(String var1) {
      this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[Spear Reach] " + var1), false);
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return "Sword or axe to spear; native range and action admission apply";
   }
}
