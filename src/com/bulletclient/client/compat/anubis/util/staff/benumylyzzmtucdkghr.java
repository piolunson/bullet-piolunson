package com.bulletclient.client.compat.anubis.util.staff;

import java.util.ArrayDeque;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_1144;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

@Environment(EnvType.CLIENT)
public final class benumylyzzmtucdkghr {
   public static final String bjsnxdlabrixphattzh = "Beep";
   public static final String balwveeeyqsvmgtbgxt = "Bell";
   public static final String bstmnnhrfaiitiynynp = "Guardian";
   public static final String bszzehjfiedlllhhukg = "Off";
   private static final int bqkygwxqiuclgvfqitn = 4;
   private static final float bwyghdwjmnphpzaumyn = 1.5F;
   private static final float bovcjcavrlsemwqiduh = 1.0F;
   private static final int bnokaiwvysibkwumopd = 3;
   private static final float byxfxkjvwearrcbwceh = 1.6F;
   private static final int bptqtnkrsyznyrtdmln = 10;
   private static final int bmxhuyeofdcfdvtlxkq = 60;
   private static final int bwwsmwyovmdofcwoniy = 8;
   private String btrncohhehycnvtaihe = "Off";
   private float bfugmedycevortpxcvp;
   private int bflqochndygnkrpulco;
   private int step;
   private final ArrayDeque<class_1113> bbrabeaymctlghfcuob = new ArrayDeque(8);

   public void bkctflqpmnptkckehdv(String var1, float var2, float var3) {
      if (var1 != null && !"Off".equals(var1) && !(var3 <= 0.0F) && !(var2 <= 0.0F)) {
         int var4 = Math.max(1, Math.round(var2 * 20.0F));
         this.bfugmedycevortpxcvp = Math.min(1.0F, var3);
         if (this.bdrblnozuqiwctakpwm() && var1.equals(this.btrncohhehycnvtaihe)) {
            this.bflqochndygnkrpulco = Math.max(this.bflqochndygnkrpulco, var4);
         } else {
            this.bhuxhnxxrbwerwqeisb();
            this.btrncohhehycnvtaihe = var1;
            this.bflqochndygnkrpulco = var4;
            this.step = 0;
         }
      }
   }

   public void tick() {
      if (this.bflqochndygnkrpulco > 0) {
         int var1 = blyosljivckuietwish(this.btrncohhehycnvtaihe);
         if (this.step % var1 == 0) {
            this.bclvscjiupdqljjgubw(this.step / var1);
         }

         this.step++;
         if (--this.bflqochndygnkrpulco == 0) {
            this.step = 0;
         }
      }
   }

   public void bhuxhnxxrbwerwqeisb() {
      this.bflqochndygnkrpulco = 0;
      this.step = 0;
      if (!this.bbrabeaymctlghfcuob.isEmpty()) {
         class_1144 var1 = class_310.method_1551().method_1483();
         if (var1 != null) {
            this.bbrabeaymctlghfcuob.forEach(var1x -> var1.method_4870(var1x));
         }

         this.bbrabeaymctlghfcuob.clear();
      }
   }

   public boolean bdrblnozuqiwctakpwm() {
      return this.bflqochndygnkrpulco > 0;
   }

   private void bclvscjiupdqljjgubw(int var1) {
      class_1144 var3 = class_310.method_1551().method_1483();
      if (var3 != null) {
         String var5 = this.btrncohhehycnvtaihe;
         class_3414 var2;

         float var4 = switch (var5) {
            case "Beep" -> {
               var2 = (class_3414)class_3417.field_18311.comp_349();
               yield 1.6F;
            }
            case "Bell" -> {
               var2 = class_3417.field_17265;
               yield 1.0F;
            }
            case "Guardian" -> {
               var2 = class_3417.field_15203;
               yield 1.0F;
            }
            default -> {
               var2 = (class_3414)class_3417.field_14622.comp_349();
               yield var1 % 2 == 0 ? 1.5F : 1.0F;
            }
         };
         class_1109 var7 = new class_1109(
            var2.comp_3319(),
            class_3419.field_15250,
            this.bfugmedycevortpxcvp,
            var4,
            class_1113.method_43221(),
            false,
            0,
            class_1114.field_5478,
            0.0,
            0.0,
            0.0,
            true
         );
         if (this.bbrabeaymctlghfcuob.size() >= 8) {
            this.bbrabeaymctlghfcuob.removeFirst();
         }

         this.bbrabeaymctlghfcuob.addLast(var7);
         var3.method_4873(var7);
      }
   }

   private static int blyosljivckuietwish(String var0) {
      return switch (var0) {
         case "Beep" -> 3;
         case "Bell" -> 10;
         case "Guardian" -> 60;
         default -> 4;
      };
   }
}
