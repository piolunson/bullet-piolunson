package com.bulletclient.client.util;

import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class bqkqvgrdkneczhplnqo {
   private static final bwggljqxrjtwdzgzmrt btwgipvkojlagykpcca = new bwggljqxrjtwdzgzmrt();
   private static final bqkvuckocjzmvbdmkxp bbykvuqbblsblomtbqo = new bqkvuckocjzmvbdmkxp();
   private static bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr bdsjvunxvjntzgmnywp;
   private static final bvyqvzzkmkcvmcmkapj.bkctflqpmnptkckehdv<class_239, class_1297> byfsvykqehzldapdnou = new bvyqvzzkmkcvmcmkapj.bkctflqpmnptkckehdv<class_239, class_1297>() {
      @Override
      public bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr bokjnqwypanntnzwitm() {
         return bqkqvgrdkneczhplnqo.buospjkqkoawhylleax();
      }

      public class_239 hit() {
         return class_310.method_1551().field_1765;
      }

      public class_1297 entity() {
         return class_310.method_1551().field_1692;
      }

      public class_1297 bkctflqpmnptkckehdv(class_239 var1) {
         return var1 instanceof class_3966 var2 ? var2.method_17782() : null;
      }

      public boolean bmcblrgjpntwwfbjydt(class_1297 var1) {
         class_310 var2 = class_310.method_1551();
         return var1 instanceof class_1511 && var1.method_73183() == var2.field_1687 && var1.method_31481();
      }

      public class_239 bqemobromqmdsxtgssv() {
         class_746 var1 = class_310.method_1551().field_1724;
         return var1.method_5745(var1.method_55754(), 1.0F, false);
      }

      public void benumylyzzmtucdkghr(class_239 var1) {
         class_310.method_1551().field_1765 = var1;
      }

      public void bobizisocmaoizclpec(class_1297 var1) {
         class_310.method_1551().field_1692 = var1;
      }
   };

   private static bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr buospjkqkoawhylleax() {
      class_310 var0 = class_310.method_1551();
      class_634 var1 = var0 == null ? null : var0.method_1562();
      return new bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr(
         var0 == null ? null : var0.field_1724,
         var0 == null ? null : var0.field_1687,
         var1 == null ? null : var1.method_48296(),
         bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc()
      );
   }

   public static void bgwhwihbukxgcmfkmlw(class_1511 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1 != null && var1.method_18854()) {
         bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var2 = bdsjvunxvjntzgmnywp;
         if (var2 != null) {
            if (var2.bqhwugngfvocnyglqdq == var0) {
               var2.bnuhvfwwylbeacxtrgm = var0;
            }
         } else {
            bvyqvzzkmkcvmcmkapj.bkctflqpmnptkckehdv(buospjkqkoawhylleax(), var0, true, true, byfsvykqehzldapdnou);
         }
      }
   }

   private bqkqvgrdkneczhplnqo() {
   }

   public static boolean bwcbrvfhmvzyjpyvrqy() {
      class_310 var0 = class_310.method_1551();
      return bdsjvunxvjntzgmnywp == null
         && var0 != null
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1761 != null
         && var0.method_1562() != null
         && var0.method_18854()
         && var0.field_1755 == null
         && var0.method_1569()
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && !btwgipvkojlagykpcca.btaomodwytqnozbssan(var0.field_1724, var0.field_1687)
         && !com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(var0.field_1724, var0.field_1687)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var0.field_1724, var0.field_1687, var0.field_1724.field_6012);
   }

   public static boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var0, class_3966 var1, BooleanSupplier var2) {
      if (var1 != null && var1.method_17782() instanceof class_1511 && bwcbrvfhmvzyjpyvrqy() && var2.getAsBoolean()) {
         bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var3 = new bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr(
            bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.ATTACK, var1, var1.method_17782(), class_1268.field_5808, var2
         );
         bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var4 = var3;

         boolean var15;
         label121: {
            try (
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var5 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoCrystal");
               bkaofnzgxkgroplfqym var6 = var0.bfnsuzvcsbyccduijpu() ? bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(var0, class_1268.field_5808) : null;
            ) {
               if (var6 != null && !var6.ready() || !var3.bsegfohovxqtbjyyvrl()) {
                  var15 = false;
                  break label121;
               }

               ((MinecraftAttackInvoker)var3.bqvtpjmtpcrwvlgnpuw).bullet$invokeStartAttack();
               var15 = var3.bqzspkiumcgvalvbgmn.attempted();
            } catch (Throwable var14) {
               if (var3 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var9) {
                     var14.addSuppressed(var9);
                  }
               }

               throw var14;
            }

            if (var3 != null) {
               var3.close();
            }

            return var15;
         }

         if (var3 != null) {
            var3.close();
         }

         return var15;
      } else {
         return false;
      }
   }

   public static bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan var0, class_3965 var1, class_1268 var2, BooleanSupplier var3
   ) {
      if (var1 != null
         && var2 != null
         && bwcbrvfhmvzyjpyvrqy()
         && class_310.method_1551().field_1724.method_5998(var2).method_31574(class_1802.field_8301)
         && var3.getAsBoolean()) {
         bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var4 = new bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr(
            bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.PLACE, var1, null, var2, var3
         );
         bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var5 = var4;

         bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv var16;
         label123: {
            try (
               byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var6 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AutoCrystal");
               bkaofnzgxkgroplfqym var7 = var0.bfnsuzvcsbyccduijpu() ? bkaofnzgxkgroplfqym.benumylyzzmtucdkghr(var0, var2) : null;
            ) {
               if (var7 != null && !var7.ready() || !var4.bsegfohovxqtbjyyvrl()) {
                  var16 = new bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(false, null);
                  break label123;
               }

               ((MinecraftAttackInvoker)var4.bqvtpjmtpcrwvlgnpuw).bullet$invokeStartUseItem();
               var16 = new bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(var4.bqzspkiumcgvalvbgmn.attempted(), var4.result);
            } catch (Throwable var15) {
               if (var4 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var10) {
                     var15.addSuppressed(var10);
                  }
               }

               throw var15;
            }

            if (var4 != null) {
               var4.close();
            }

            return var16;
         }

         if (var4 != null) {
            var4.close();
         }

         return var16;
      } else {
         return new bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(false, null);
      }
   }

   public static bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(class_3965 var0, BooleanSupplier var1) {
      if (var0 != null && bwcbrvfhmvzyjpyvrqy() && var1.getAsBoolean()) {
         bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv var3;
         try (bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var2 = new bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr(
               bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.PLACE, var0, null, class_1268.field_5808, var1
            )) {
            if (!var2.bsegfohovxqtbjyyvrl()) {
               return new bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(false, null);
            }

            ((MinecraftAttackInvoker)var2.bqvtpjmtpcrwvlgnpuw).bullet$invokeStartUseItem();
            var3 = new bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(var2.bqzspkiumcgvalvbgmn.attempted(), var2.result);
         }

         return var3;
      } else {
         return new bqkqvgrdkneczhplnqo.bkctflqpmnptkckehdv(false, null);
      }
   }

   public static boolean bvvjsfohvxmiundfxqx(class_1657 var0, class_1297 var1) {
      bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var2 = bdsjvunxvjntzgmnywp;
      if (var2 != null) {
         if (var0 == var2.bnkxykbjnlpyekxbbxi
            && var2.bqzspkiumcgvalvbgmn.bkctflqpmnptkckehdv(var2.bkykiksmnrfufkyvpmp(), var1, var2.ready(), var2.bgwteglioizsdekyqxx())) {
            btwgipvkojlagykpcca.bowcxqfcmiqxuqqpbbc(var2.bnkxykbjnlpyekxbbxi, var2.bymuorbogwjrjnevlrw);
            bbykvuqbblsblomtbqo.bkctflqpmnptkckehdv(var2.bnkxykbjnlpyekxbbxi, var2.bymuorbogwjrjnevlrw, var2.bbxncraoscpeddkqfly, var1);
            return true;
         } else {
            return false;
         }
      } else {
         class_310 var3 = class_310.method_1551();
         if (var3 != null && var0 == var3.field_1724) {
            return bbykvuqbblsblomtbqo.benumylyzzmtucdkghr(var0, var3.field_1687, bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc(), var1)
               ? false
               : !(var1 instanceof class_1511)
                  || !var1.method_31481()
                  || !com.bulletclient.client.module.modules.combat.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(var3.field_1687, var1.method_24515().method_10074());
         } else {
            return true;
         }
      }
   }

   public static bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(class_746 var0, class_1268 var1, class_3965 var2) {
      bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var3 = bdsjvunxvjntzgmnywp;
      if (var3 == null) {
         class_310 var7 = class_310.method_1551();
         if (var7 != null && var0 != null && var0 == var7.field_1724 && var2 != null) {
            class_1792 var9 = var0.method_5998(var1).method_7909();
            boolean var10 = var9 == class_1802.field_8301
               && com.bulletclient.client.module.modules.combat.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(var7.field_1687, var2.method_17777());
            return !var10
                  && !bbykvuqbblsblomtbqo.benumylyzzmtucdkghr(
                     var0, var7.field_1687, bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc(), var1, var2.method_17777(), var2.method_17780(), var9
                  )
               ? null
               : bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.DENY;
         } else {
            return null;
         }
      } else {
         boolean var4 = var3.baflajpbtfbzpbulxon instanceof class_3965 var5
            && var2 != null
            && var2.method_17783() == class_240.field_1332
            && var2.method_17777().equals(var5.method_17777())
            && var2.method_17780() == var5.method_17780();
         bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv var8 = var3.bqzspkiumcgvalvbgmn
            .bkctflqpmnptkckehdv(var3.bkykiksmnrfufkyvpmp(), var1, var4, var0 == var3.bnkxykbjnlpyekxbbxi && var3.ready(), var3.bgwteglioizsdekyqxx());
         if (var8 == bwfofvpjxbqqmpugjvy.bkctflqpmnptkckehdv.NATIVE) {
            btwgipvkojlagykpcca.bowcxqfcmiqxuqqpbbc(var3.bnkxykbjnlpyekxbbxi, var3.bymuorbogwjrjnevlrw);
            bbykvuqbblsblomtbqo.bkctflqpmnptkckehdv(
               var3.bnkxykbjnlpyekxbbxi,
               var3.bymuorbogwjrjnevlrw,
               var3.bbxncraoscpeddkqfly,
               var1,
               var2.method_17777(),
               var2.method_17780(),
               var0.method_5998(var1).method_7909()
            );
         }

         return var8;
      }
   }

   public static void benumylyzzmtucdkghr(class_1269 var0) {
      bqkqvgrdkneczhplnqo.benumylyzzmtucdkghr var1 = bdsjvunxvjntzgmnywp;
      if (var1 != null
         && var1.bqzspkiumcgvalvbgmn.bxeaucklijivnkmkqvo() == bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.PLACE
         && var1.bqzspkiumcgvalvbgmn.attempted()) {
         var1.result = var0;
      }
   }

   public static boolean baoowhteskuatyxixkp() {
      return bdsjvunxvjntzgmnywp != null;
   }

   private static final class benumylyzzmtucdkghr implements AutoCloseable {
      private final class_310 bqvtpjmtpcrwvlgnpuw = class_310.method_1551();
      private final class_746 bnkxykbjnlpyekxbbxi = this.bqvtpjmtpcrwvlgnpuw.field_1724;
      private final Object bymuorbogwjrjnevlrw = this.bqvtpjmtpcrwvlgnpuw.field_1687;
      private final Object bmlakxajxuewyotcbqc = this.bqvtpjmtpcrwvlgnpuw.method_1562().method_48296();
      private final long bbxncraoscpeddkqfly = bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc();
      private final class_239 baflajpbtfbzpbulxon;
      private final class_1297 bqhwugngfvocnyglqdq;
      private final class_1268 byzxuiduflxivexhqdn;
      private final int bpcfsxqjnnwtpqmfcdn = this.bnkxykbjnlpyekxbbxi.method_31548().method_67532();
      private final class_1799 bwktxqbayuxvdfrxwob;
      private final bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv beskpusjustlhxyiagr = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      private final BooleanSupplier bnlpplhuozjdypidmnk;
      private final bygpzahkczefkkmewur<class_239, class_1297> bbmnxpgswgafyowredb = new bygpzahkczefkkmewur<>();
      private final bwfofvpjxbqqmpugjvy bqzspkiumcgvalvbgmn;
      private class_1269 result;
      private boolean bsetvqrojatgkyhqile;
      private class_1511 bnuhvfwwylbeacxtrgm;

      benumylyzzmtucdkghr(bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr var1, class_239 var2, class_1297 var3, class_1268 var4, BooleanSupplier var5) {
         this.baflajpbtfbzpbulxon = var2;
         this.bqhwugngfvocnyglqdq = var3;
         this.byzxuiduflxivexhqdn = var4;
         this.bnlpplhuozjdypidmnk = var5;
         this.bwktxqbayuxvdfrxwob = this.bnkxykbjnlpyekxbbxi.method_5998(var4).method_7972();
         this.bqzspkiumcgvalvbgmn = new bwfofvpjxbqqmpugjvy(this.bkykiksmnrfufkyvpmp(), var1, var3, var4);
      }

      private bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw bkykiksmnrfufkyvpmp() {
         class_634 var1 = this.bqvtpjmtpcrwvlgnpuw.method_1562();
         return new bwfofvpjxbqqmpugjvy.bfxqezogxjgsojjjzvw(
            this.bqvtpjmtpcrwvlgnpuw.field_1724,
            this.bqvtpjmtpcrwvlgnpuw.field_1687,
            var1 == null ? null : var1.method_48296(),
            bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc()
         );
      }

      private bygpzahkczefkkmewur.benumylyzzmtucdkghr bjqntthhuvnpimonwso() {
         class_634 var1 = this.bqvtpjmtpcrwvlgnpuw.method_1562();
         return new bygpzahkczefkkmewur.benumylyzzmtucdkghr(
            this.bqvtpjmtpcrwvlgnpuw.field_1724,
            this.bqvtpjmtpcrwvlgnpuw.field_1687,
            var1 == null ? null : var1.method_48296(),
            bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc()
         );
      }

      private boolean ready() {
         if (!bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
            && (
               this.bqzspkiumcgvalvbgmn.bxeaucklijivnkmkqvo() == bwfofvpjxbqqmpugjvy.benumylyzzmtucdkghr.ATTACK
                  ? bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
                  : bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()
            )) {
            class_634 var1 = this.bqvtpjmtpcrwvlgnpuw.method_1562();
            return this.bqvtpjmtpcrwvlgnpuw.field_1724 == this.bnkxykbjnlpyekxbbxi
               && this.bqvtpjmtpcrwvlgnpuw.field_1687 == this.bymuorbogwjrjnevlrw
               && var1 != null
               && var1.method_48296() == this.bmlakxajxuewyotcbqc
               && this.bbxncraoscpeddkqfly > 0L
               && bwggljqxrjtwdzgzmrt.bcwlexkztmromajmlkc() == this.bbxncraoscpeddkqfly
               && this.bqvtpjmtpcrwvlgnpuw.field_1755 == null
               && this.bqvtpjmtpcrwvlgnpuw.method_1569()
               && this.beskpusjustlhxyiagr == bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs()
               && this.bnkxykbjnlpyekxbbxi.method_31548().method_67532() == this.bpcfsxqjnnwtpqmfcdn
               && class_1799.method_7973(this.bwktxqbayuxvdfrxwob, this.bnkxykbjnlpyekxbbxi.method_5998(this.byzxuiduflxivexhqdn))
               && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                  this.beskpusjustlhxyiagr,
                  this.bmlakxajxuewyotcbqc,
                  this.bnkxykbjnlpyekxbbxi,
                  this.bymuorbogwjrjnevlrw,
                  this.bnkxykbjnlpyekxbbxi.method_23317(),
                  this.bnkxykbjnlpyekxbbxi.method_23318(),
                  this.bnkxykbjnlpyekxbbxi.method_23321(),
                  this.bnkxykbjnlpyekxbbxi.method_5751()
               )
               && this.bnlpplhuozjdypidmnk.getAsBoolean();
         } else {
            return false;
         }
      }

      private boolean bgwteglioizsdekyqxx() {
         return !bqkqvgrdkneczhplnqo.btwgipvkojlagykpcca.btaomodwytqnozbssan(this.bnkxykbjnlpyekxbbxi, this.bymuorbogwjrjnevlrw)
            && !com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(this.bnkxykbjnlpyekxbbxi, this.bymuorbogwjrjnevlrw);
      }

      private boolean bsegfohovxqtbjyyvrl() {
         if (bqkqvgrdkneczhplnqo.bdsjvunxvjntzgmnywp == null && this.ready()) {
            boolean var1 = this.bqhwugngfvocnyglqdq == null
               ? this.bbmnxpgswgafyowredb
                  .bkctflqpmnptkckehdv(
                     this.bjqntthhuvnpimonwso(), this.bqvtpjmtpcrwvlgnpuw.field_1765, this.bqvtpjmtpcrwvlgnpuw.field_1692, this.baflajpbtfbzpbulxon
                  )
               : this.bbmnxpgswgafyowredb
                  .bkctflqpmnptkckehdv(
                     this.bjqntthhuvnpimonwso(),
                     this.bqvtpjmtpcrwvlgnpuw.field_1765,
                     this.bqvtpjmtpcrwvlgnpuw.field_1692,
                     this.baflajpbtfbzpbulxon,
                     this.bqhwugngfvocnyglqdq
                  );
            if (!var1) {
               return false;
            } else {
               this.bqvtpjmtpcrwvlgnpuw.field_1765 = this.baflajpbtfbzpbulxon;
               this.bqvtpjmtpcrwvlgnpuw.field_1692 = this.bqhwugngfvocnyglqdq;
               bqkqvgrdkneczhplnqo.bdsjvunxvjntzgmnywp = this;
               this.bsetvqrojatgkyhqile = true;
               return true;
            }
         } else {
            return false;
         }
      }

      public void close() {
         if (this.bsetvqrojatgkyhqile) {
            boolean var1 = this.bqvtpjmtpcrwvlgnpuw.field_1765 == this.baflajpbtfbzpbulxon;
            boolean var2 = this.bqvtpjmtpcrwvlgnpuw.field_1692 == this.bqhwugngfvocnyglqdq;
            bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr var3 = new bvyqvzzkmkcvmcmkapj.benumylyzzmtucdkghr(
               this.bnkxykbjnlpyekxbbxi, this.bymuorbogwjrjnevlrw, this.bmlakxajxuewyotcbqc, this.bbxncraoscpeddkqfly
            );

            try {
               bygpzahkczefkkmewur.bkctflqpmnptkckehdv var4 = this.bbmnxpgswgafyowredb
                  .bkctflqpmnptkckehdv(this.bjqntthhuvnpimonwso(), this.bqvtpjmtpcrwvlgnpuw.field_1765, this.bqvtpjmtpcrwvlgnpuw.field_1692);
               this.bqvtpjmtpcrwvlgnpuw.field_1765 = (class_239)var4.hit();
               this.bqvtpjmtpcrwvlgnpuw.field_1692 = (class_1297)var4.entity();
            } finally {
               if (bqkqvgrdkneczhplnqo.bdsjvunxvjntzgmnywp == this) {
                  bqkqvgrdkneczhplnqo.bdsjvunxvjntzgmnywp = null;
               }

               this.bsetvqrojatgkyhqile = false;
            }

            if (bqkqvgrdkneczhplnqo.bdsjvunxvjntzgmnywp == null) {
               bvyqvzzkmkcvmcmkapj.bkctflqpmnptkckehdv(var3, this.bnuhvfwwylbeacxtrgm, var1, var2, bqkqvgrdkneczhplnqo.byfsvykqehzldapdnou);
            }
         }
      }
   }

   public record bkctflqpmnptkckehdv(boolean attempted, class_1269 result) {
      public boolean acceptedPrediction() {
         return this.attempted && this.result != null && this.result.method_23665();
      }
   }
}
