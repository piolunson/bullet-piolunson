package com.bulletclient.client.module.modules.combat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_640;

public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bgwhwihbukxgcmfkmlw bibfeshtcjjwgjmpenn;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bvihasdfavzrquznzvy = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mode", "Balanced", "Strict", "Aggressive", "Balanced", "Conservative")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwjwkoffcxofktdzgqf = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Grace Period", 40.0, 0.0, 200.0, true, 10.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmgbfqezujyzcrhylwe = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsxdqsmvmvjnsafnbtz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Roster Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmoiuymagbjfrlxckzg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ping Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btbbyadxaxbvsqzgdxn = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Identity Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bucnaoslyiesmnlfxwy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Invisibility Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzgufiybidzwfpeknbq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Position Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsxroeysevekjqispwy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Air Movement Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw beodmluzlfnorjwliso = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Duplicate Identity Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvsvwjffytlsvrsbrew = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Entity ID Check", true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blxfediyrulyuxrbown = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Sample Interval", 2.0, 1.0, 10.0, true), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnasjhgbjcbpsuflnrj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Tracked Players", 512.0, 64.0, 2048.0, true, 64.0), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjfnwzzoxuahtquymve = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("History Lifetime", 100.0, 20.0, 400.0, true, 20.0), () -> true
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvmwphbvcceimsitqjh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Custom Thresholds", false), () -> true
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcbrbzkzsjndmdchxxy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Identity Threshold", 8.0, 1.0, 32.0, true),
      () -> this.bvmwphbvcceimsitqjh.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzniogkkeawcegawkhj = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Behavior Threshold", 8.0, 1.0, 32.0, true),
      () -> this.bvmwphbvcceimsitqjh.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfqhaqpruozbilxpfho = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Notify Rejections", false), () -> true
   );
   private final com.bulletclient.client.util.bhlnjkjecynkkuuajfo brtaentmmgeiouquoqe = new com.bulletclient.client.util.bhlnjkjecynkkuuajfo();
   private volatile Set<com.bulletclient.client.util.bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr> btwmxxmfxbaengqvthw = Set.of();
   private Object bqvfnbleutdmpguxhqn;
   private Object brtrqdjaojhkiehriqq;
   private Object bssjifcbliuubueddkh;
   private long bvenaeqfhxhgykdonsx = Long.MIN_VALUE;
   private long bhzvzgbsiqnobesynvm = Long.MIN_VALUE;
   private int bftfkmpvfddwgqekpzz;

   private bgwhwihbukxgcmfkmlw() {
      super(
         "AntiBot",
         "Filters received player targets only when independent identity and behavior evidence agree",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      throw new UnsupportedOperationException("AntiBot was removed");
   }

   public static boolean bgqurtxjxahwllrsdlj(class_1297 var0) {
      bgwhwihbukxgcmfkmlw var1 = bibfeshtcjjwgjmpenn;
      return var0 instanceof class_1657
         && var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var0 != var1.bxlmatrogqhhngijwkl.field_1724
         && var1.brtrqdjaojhkiehriqq == var1.bxlmatrogqhhngijwkl.field_1724
         && var1.bqvfnbleutdmpguxhqn == var1.bxlmatrogqhhngijwkl.field_1687
         && var1.bssjifcbliuubueddkh == var1.bxlmatrogqhhngijwkl.method_1562()
         && var1.btwmxxmfxbaengqvthw.contains(new com.bulletclient.client.util.bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr(var0.method_5667(), var0.method_5628()));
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
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         if (this.bqvfnbleutdmpguxhqn != this.bxlmatrogqhhngijwkl.field_1687
            || this.brtrqdjaojhkiehriqq != this.bxlmatrogqhhngijwkl.field_1724
            || this.bssjifcbliuubueddkh != this.bxlmatrogqhhngijwkl.method_1562()) {
            this.bobwzwehhhdsnmvhjhg();
            this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
            this.brtrqdjaojhkiehriqq = this.bxlmatrogqhhngijwkl.field_1724;
            this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
         }

         long var1 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         if (var1 < this.bvenaeqfhxhgykdonsx) {
            this.bobwzwehhhdsnmvhjhg();
            this.bqvfnbleutdmpguxhqn = this.bxlmatrogqhhngijwkl.field_1687;
            this.brtrqdjaojhkiehriqq = this.bxlmatrogqhhngijwkl.field_1724;
            this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562();
         }

         if (var1 != this.bvenaeqfhxhgykdonsx && var1 % Math.max(1, this.blxfediyrulyuxrbown.bgchnprwtirmjdwzuhn()) == 0L) {
            this.bvenaeqfhxhgykdonsx = var1;
            int var3 = Math.max(64, Math.min(2048, this.bnasjhgbjcbpsuflnrj.bgchnprwtirmjdwzuhn()));
            ArrayList var4 = new ArrayList();
            HashMap var5 = new HashMap();
            HashMap var6 = new HashMap();

            for (class_1657 var8 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
               if (var8 != this.bxlmatrogqhhngijwkl.field_1724 && !var8.method_31481() && var8.method_5805()) {
                  if (var4.size() >= var3) {
                     break;
                  }

                  var4.add(var8);
                  var5.merge(var8.method_5667(), 1, Integer::sum);
                  var6.merge(brtrqdjaojhkiehriqq(var8).toLowerCase(Locale.ROOT), 1, Integer::sum);
               }
            }

            ArrayList var13 = new ArrayList(var4.size());

            for (class_1657 var9 : var4) {
               class_640 var10 = this.bxlmatrogqhhngijwkl.method_1562().method_2871(var9.method_5667());
               boolean var11 = var9.method_6128()
                  || var9.method_5765()
                  || var9.method_7325()
                  || var9.method_31549().field_7479
                  || var9.method_5799()
                  || var9.method_5869()
                  || var9.method_5771()
                  || var9.method_6101()
                  || var9.method_6123()
                  || var9.method_6059(class_1294.field_5902)
                  || var9.method_6059(class_1294.field_5906);
               boolean var12 = brtrqdjaojhkiehriqq(var9).isBlank() || !var9.method_5667().equals(var9.method_7334().id());
               var13.add(
                  new com.bulletclient.client.util.bhlnjkjecynkkuuajfo.bfxqezogxjgsojjjzvw(
                     new com.bulletclient.client.util.bhlnjkjecynkkuuajfo.benumylyzzmtucdkghr(var9.method_5667(), var9.method_5628()),
                     var10 != null,
                     var10 == null ? -1 : var10.method_2959(),
                     var12,
                     var9.method_5767() && !var9.method_6059(class_1294.field_5905),
                     var9.method_23317(),
                     var9.method_23318(),
                     var9.method_23321(),
                     var9.method_24828(),
                     var9.field_6017,
                     var11,
                     (Integer)var5.getOrDefault(var9.method_5667(), 0) > 1
                        || (Integer)var6.getOrDefault(brtrqdjaojhkiehriqq(var9).toLowerCase(Locale.ROOT), 0) > 1,
                     var9.method_5628() <= 0 || this.bxlmatrogqhhngijwkl.field_1687.method_8469(var9.method_5628()) != var9
                  )
               );
            }

            String var16 = this.bvihasdfavzrquznzvy.bftnhtyrririhlmzfns();

            byte var15 = switch (var16) {
               case "Strict" -> 1;
               case "Aggressive" -> 2;
               case "Conservative" -> 12;
               default -> 8;
            };
            int var17 = (this.bsxdqsmvmvjnsafnbtz.bmwcsftxhkayxvxszyk() ? 1 : 0)
               | (this.bmoiuymagbjfrlxckzg.bmwcsftxhkayxvxszyk() ? 2 : 0)
               | (this.btbbyadxaxbvsqzgdxn.bmwcsftxhkayxvxszyk() ? 4 : 0)
               | (this.bucnaoslyiesmnlfxwy.bmwcsftxhkayxvxszyk() ? 8 : 0)
               | (this.bzgufiybidzwfpeknbq.bmwcsftxhkayxvxszyk() ? 16 : 0)
               | (this.bsxroeysevekjqispwy.bmwcsftxhkayxvxszyk() ? 32 : 0)
               | (this.beodmluzlfnorjwliso.bmwcsftxhkayxvxszyk() ? 64 : 0)
               | (this.bvsvwjffytlsvrsbrew.bmwcsftxhkayxvxszyk() ? 128 : 0);
            this.btwmxxmfxbaengqvthw = this.brtaentmmgeiouquoqe
               .bkctflqpmnptkckehdv(
                  var1,
                  new com.bulletclient.client.util.bhlnjkjecynkkuuajfo.bvvjsfohvxmiundfxqx(
                     var17,
                     this.bwjwkoffcxofktdzgqf.bgchnprwtirmjdwzuhn(),
                     this.bvmwphbvcceimsitqjh.bmwcsftxhkayxvxszyk() ? this.bcbrbzkzsjndmdchxxy.bgchnprwtirmjdwzuhn() : var15,
                     this.bvmwphbvcceimsitqjh.bmwcsftxhkayxvxszyk() ? this.bzniogkkeawcegawkhj.bgchnprwtirmjdwzuhn() : var15,
                     var3,
                     this.bjfnwzzoxuahtquymve.bgchnprwtirmjdwzuhn()
                  ),
                  var13
               );
            if (this.bfqhaqpruozbilxpfho.bmwcsftxhkayxvxszyk()
               && this.btwmxxmfxbaengqvthw.size() > this.bftfkmpvfddwgqekpzz
               && (this.bhzvzgbsiqnobesynvm == Long.MIN_VALUE || var1 - this.bhzvzgbsiqnobesynvm >= 100L)) {
               this.bxlmatrogqhhngijwkl
                  .field_1724
                  .method_7353(class_2561.method_43470("AntiBot: excluding " + this.btwmxxmfxbaengqvthw.size() + " corroborated target(s)"), false);
               this.bhzvzgbsiqnobesynvm = var1;
            }

            this.bftfkmpvfddwgqekpzz = this.btwmxxmfxbaengqvthw.size();
         }
      } else {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private static String brtrqdjaojhkiehriqq(class_1657 var0) {
      String var1 = var0.method_7334().name();
      return var1 == null ? "" : var1;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bvihasdfavzrquznzvy.bftnhtyrririhlmzfns() + " | " + this.btwmxxmfxbaengqvthw.size() + " filtered";
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.brtaentmmgeiouquoqe.bupjcdexpmkvgzzrtxp();
      this.btwmxxmfxbaengqvthw = Set.of();
      this.bqvfnbleutdmpguxhqn = this.brtrqdjaojhkiehriqq = this.bssjifcbliuubueddkh = null;
      this.bvenaeqfhxhgykdonsx = this.bhzvzgbsiqnobesynvm = Long.MIN_VALUE;
      this.bftfkmpvfddwgqekpzz = 0;
   }
}
