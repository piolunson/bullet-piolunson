package com.bulletclient.client.ui;

import com.bulletclient.client.util.bwhsbkrnhljcyroyqlx;
import net.minecraft.class_310;
import net.minecraft.class_403;
import net.minecraft.class_410;
import net.minecraft.class_412;
import net.minecraft.class_419;
import net.minecraft.class_421;
import net.minecraft.class_424;
import net.minecraft.class_429;
import net.minecraft.class_433;
import net.minecraft.class_435;
import net.minecraft.class_437;
import net.minecraft.class_4667;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_7534;
import net.minecraft.class_8032;

public final class btqrcmqinkfxbqptkfu {
   private static final bwhsbkrnhljcyroyqlx bdbiylknaqvzjbfusgf = new bwhsbkrnhljcyroyqlx();
   private static final String bqyedixhmzvnddpfqew = btqrcmqinkfxbqptkfu.class.getPackageName() + ".";

   private btqrcmqinkfxbqptkfu() {
   }

   public static void bssjifcbliuubueddkh(class_437 var0) {
      class_310 var1 = class_310.method_1551();
      bdbiylknaqvzjbfusgf.brtrqdjaojhkiehriqq(var0, var1.field_1687 == null && var1.field_1724 == null && bhxqotgssmnhsolyerz(var0));
      bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv("startup-menu-request", var0, bdbiylknaqvzjbfusgf);
   }

   public static void bhchzcpptyvoksmewkr(class_437 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null || var1.field_1724 != null) {
         bdbiylknaqvzjbfusgf.bqkygwxqiuclgvfqitn();
      }

      boolean var2 = bdbiylknaqvzjbfusgf.bhcptxmfkkfatanvrjg(var0);
      bdbiylknaqvzjbfusgf.bqvfnbleutdmpguxhqn(var0, bhxqotgssmnhsolyerz(var0));
      bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv("screen-hook", var0, bdbiylknaqvzjbfusgf);
      if (!var2 && bdbiylknaqvzjbfusgf.bhcptxmfkkfatanvrjg(var0)) {
         bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv("pending-root-replaced", var0, bdbiylknaqvzjbfusgf);
      }

      if (bdbiylknaqvzjbfusgf.bshxncvklhptpygrtvb()) {
         bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv("session-finished", var0, bdbiylknaqvzjbfusgf);
      }
   }

   public static void btktsyzjpevueiiqpxe(class_437 var0) {
      bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv(bdbiylknaqvzjbfusgf.armed() ? "gui-pass-armed" : "gui-pass", var0, bdbiylknaqvzjbfusgf);
   }

   public static boolean btewvctgzwuxdhjclwb(class_437 var0) {
      return bdbiylknaqvzjbfusgf.brxpnmzptdkxjeztnus(var0);
   }

   public static void bdyoawrbljahdmcyqqi(class_437 var0) {
      bdbiylknaqvzjbfusgf.bqkygwxqiuclgvfqitn();
      bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv("animation-finished", var0, bdbiylknaqvzjbfusgf);
   }

   public static boolean bzkstwxwvmfnbzwwxya(class_437 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 == null && var1.field_1724 == null) {
         boolean var2 = var1.field_1755 == var0 && bdbiylknaqvzjbfusgf.bcegkuhgrmydzajylsm(var0);
         if (bdbiylknaqvzjbfusgf.armed() && !bdbiylknaqvzjbfusgf.bshxncvklhptpygrtvb()) {
            bxjhsnyjtpyjapqaewa.bkctflqpmnptkckehdv(var2 ? "rendered" : "identity-mismatch", var0, bdbiylknaqvzjbfusgf);
         }

         return var2;
      } else {
         bdbiylknaqvzjbfusgf.bqkygwxqiuclgvfqitn();
         return false;
      }
   }

   private static boolean bhxqotgssmnhsolyerz(class_437 var0) {
      return var0 != null
         && !var0.getClass().getName().startsWith(bqyedixhmzvnddpfqew)
         && !(var0 instanceof benumylyzzmtucdkghr)
         && !(var0 instanceof class_8032)
         && !(var0 instanceof class_403)
         && !(var0 instanceof class_410)
         && !(var0 instanceof class_412)
         && !(var0 instanceof class_419)
         && !(var0 instanceof class_421)
         && !(var0 instanceof class_424)
         && !(var0 instanceof class_7534)
         && !(var0 instanceof class_433)
         && !(var0 instanceof class_435)
         && !(var0 instanceof class_429)
         && !(var0 instanceof class_4667)
         && !(var0 instanceof class_526)
         && !(var0 instanceof class_500);
   }
}
