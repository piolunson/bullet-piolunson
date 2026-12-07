package com.bulletclient.client.module.modules.combat.mace;

import com.bulletclient.client.util.bhwsyceedqtibhozykq;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;

public final class bqvfnbleutdmpguxhqn extends bsxubcxqdnuuobulofm {
   private static final String[] bwmsopmyuqvuozsqhsb = new String[]{"Wind Burst", "Breach", "Density", "Fallback"};
   private static bqvfnbleutdmpguxhqn bdnssnlnybhnssjhjli;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btkhzpyxlwhbpoyxbzt = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Change Armor", "reference_change_armor", false)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw byyvbloqmfhurwpqmbo = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
         "Armor Change Timing", "After Spear Hit", new String[]{"After Spear Hit", "Before Mace Hit"}, "reference_armor_timing"
      ),
      this.btkhzpyxlwhbpoyxbzt::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw[] busmtufriwtjunmkfyz = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw[4];
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw[] bpqhlqektvcdorslqxc = new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw[4];
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz[] bzvwhcrlzgyfcilbrnz = new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz[4];

   public bqvfnbleutdmpguxhqn() {
      super(
         "Spear D-tap",
         "SpearDTap",
         "After received own spear damage, change chest equipment when selected and follow with a native mace hit on the same target",
         true
      );

      for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var2 : this.brunfjlqjtmxsooqzzx()) {
         if (var2 != this.btkhzpyxlwhbpoyxbzt
            && var2 != this.byyvbloqmfhurwpqmbo
            && !var2.bbmhjtpwzmcvrguvfwy().equals("Only Players")
            && !var2.bbmhjtpwzmcvrguvfwy().equals("Visible")) {
            var2.benumylyzzmtucdkghr((BooleanSupplier)(() -> false));
         }
      }

      double[] var4 = new double[]{3.0, 0.0, 1.5, 0.0};

      for (int var5 = 0; var5 < bwmsopmyuqvuozsqhsb.length; var5++) {
         String var3 = bwmsopmyuqvuozsqhsb[var5].toLowerCase(Locale.ROOT).replace(' ', '_');
         this.busmtufriwtjunmkfyz[var5] = this.add(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(bwmsopmyuqvuozsqhsb[var5], "reference_" + var3, var5 != 2)
         );
         this.bpqhlqektvcdorslqxc[var5] = this.add(
            new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
               "Priority " + (var5 + 1), bwmsopmyuqvuozsqhsb[var5], bwmsopmyuqvuozsqhsb, "reference_priority_" + var5
            )
         );
         this.bzvwhcrlzgyfcilbrnz[var5] = this.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz(
               bwmsopmyuqvuozsqhsb[var5] + " Fall", "reference_" + var3 + "_fall", var4[var5], 10.0, 0.0, 10.0, false, 0.1
            ),
            this.busmtufriwtjunmkfyz[var5]::bmwcsftxhkayxvxszyk
         );
      }

      bdnssnlnybhnssjhjli = this;
   }

   public static bqvfnbleutdmpguxhqn bhywlswxhlajfsdmnut() {
      return bdnssnlnybhnssjhjli;
   }

   public static boolean btsykialzlhnjgbcjmc() {
      return true;
   }

   public boolean bhqwpopdzaynuxqynzm() {
      return true;
   }

   public boolean bklvjtsvlvrenspwidv() {
      return false;
   }

   public int bampzytkdsuyeavbdpd() {
      return 0;
   }

   @Override
   public boolean bxkezxdhmutukskxzjk() {
      return true;
   }

   @Override
   public boolean bttkfmbprmehercogbq() {
      return false;
   }

   public boolean changeArmor() {
      return this.btkhzpyxlwhbpoyxbzt.bmwcsftxhkayxvxszyk();
   }

   public com.bulletclient.client.util.spear.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq blpgwtptanadzybxtla() {
      return this.byyvbloqmfhurwpqmbo.bzasaihdbjxonxhsoky("Before Mace Hit")
         ? com.bulletclient.client.util.spear.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq.BEFORE_MACE_HIT
         : com.bulletclient.client.util.spear.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq.AFTER_SPEAR_HIT;
   }

   public boolean bxdpcuxbtipsfkbycjr() {
      return this.bmmkgxmjvlxlvmqsszn(false) >= 0;
   }

   public int bagtqlwbingacigojai() {
      return this.bmmkgxmjvlxlvmqsszn(true);
   }

   private int bmmkgxmjvlxlvmqsszn(boolean var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         HashSet var2 = new HashSet();

         for (com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var6 : this.bpqhlqektvcdorslqxc) {
            String var7 = var6.bftnhtyrririhlmzfns();
            if (var2.add(var7)) {
               int var8 = Arrays.asList(bwmsopmyuqvuozsqhsb).indexOf(var7);
               if (var8 >= 0
                  && this.busmtufriwtjunmkfyz[var8].bmwcsftxhkayxvxszyk()
                  && (
                     !var1
                        || com.bulletclient.client.util.spear.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx(
                           true,
                           this.bxlmatrogqhhngijwkl.field_1724.field_6017,
                           this.bzvwhcrlzgyfcilbrnz[var8].bssqwvmfvyzmqkwuelc(),
                           this.bzvwhcrlzgyfcilbrnz[var8].bvxiifkhmtbttqinsio(),
                           10.0
                        )
                  )) {
                  for (int var9 = 0; var9 < 9; var9++) {
                     class_1799 var10 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var9);
                     if (this.bogltrkimytylbnqqve(var9) && var10.method_31574(class_1802.field_49814)) {
                        boolean var11 = switch (var8) {
                           case 0 -> byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var10, class_1893.field_50159, this.bxlmatrogqhhngijwkl.field_1687) > 0;
                           case 1 -> byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var10, class_1893.field_50158, this.bxlmatrogqhhngijwkl.field_1687) > 0;
                           case 2 -> byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var10, class_1893.field_50157, this.bxlmatrogqhhngijwkl.field_1687) > 0;
                           default -> true;
                        };
                        if (var11) {
                           return var9;
                        }
                     }
                  }
               }
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      String[] var1 = bhwsyceedqtibhozykq.bfxqezogxjgsojjjzvw(
         this.bpqhlqektvcdorslqxc[0].bftnhtyrririhlmzfns(),
         this.bpqhlqektvcdorslqxc[1].bftnhtyrririhlmzfns(),
         this.bpqhlqektvcdorslqxc[2].bftnhtyrririhlmzfns(),
         this.bpqhlqektvcdorslqxc[3].bftnhtyrririhlmzfns()
      );

      for (int var2 = 0; var2 < this.bpqhlqektvcdorslqxc.length; var2++) {
         this.bpqhlqektvcdorslqxc[var2].bxlrbwggitbjmynjyzm(var1[var2]);
      }

      bvgzgwrclrwtmyyzdmz.bhckqojyhxidraerpml();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bvgzgwrclrwtmyyzdmz.bhlnjkjecynkkuuajfo(false);
      super.bucesqkqtpivjgfahau();
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return bvgzgwrclrwtmyyzdmz.bvgzgwrclrwtmyyzdmz(this);
   }
}
