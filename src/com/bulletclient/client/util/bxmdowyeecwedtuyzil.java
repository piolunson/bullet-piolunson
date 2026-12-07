package com.bulletclient.client.util;

import java.util.EnumMap;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1799;
import net.minecraft.class_2960;

public final class bxmdowyeecwedtuyzil {
   public static final double bjaiinoptcahuhjbamx = 1.494;
   private final bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm bnrhcmijwlsatvxndxh;
   private final bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm bkxspomembzmsehwfcd;

   public bxmdowyeecwedtuyzil(BiConsumer<com.bulletclient.client.module.setting.bssjifcbliuubueddkh, BooleanSupplier> var1) {
      this.bnrhcmijwlsatvxndxh = new bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.ENEMIES, var1);
      this.bkxspomembzmsehwfcd = new bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS, var1);
   }

   public bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm bsxubcxqdnuuobulofm(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var1) {
      return var1 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS ? this.bkxspomembzmsehwfcd : this.bnrhcmijwlsatvxndxh;
   }

   private static <T extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh> T bkctflqpmnptkckehdv(
      T var0, BiConsumer<com.bulletclient.client.module.setting.bssjifcbliuubueddkh, BooleanSupplier> var1
   ) {
      var0.bsyfbbcmziiejvzepzp(true);
      var1.accept(var0, (BooleanSupplier)() -> false);
      return (T)var0;
   }

   public record benumylyzzmtucdkghr(
      String name,
      String mainHand,
      String offhand,
      List<bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv> armor,
      double distance,
      double health,
      double maximum,
      bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw group,
      String ping,
      String posture,
      int pops,
      List<String> cooldowns,
      class_2960 skin,
      class_1799 mainStack,
      class_1799 offStack
   ) {
      public benumylyzzmtucdkghr(
         String var1, String var2, String var3, List<bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv> var4, double var5, double var7, double var9
      ) {
         this(
            var1,
            var2,
            var3,
            var4,
            var5,
            var7,
            var9,
            bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.ENEMIES,
            "",
            "",
            0,
            List.of(),
            null,
            class_1799.field_8037,
            class_1799.field_8037
         );
      }

      public bxmdowyeecwedtuyzil.benumylyzzmtucdkghr faded(double var1) {
         return new bxmdowyeecwedtuyzil.benumylyzzmtucdkghr(
            "",
            "",
            "",
            List.of(),
            var1,
            this.health,
            this.maximum,
            this.group,
            "",
            "",
            this.pops,
            List.of(),
            null,
            class_1799.field_8037,
            class_1799.field_8037
         );
      }
   }

   public static enum bfxqezogxjgsojjjzvw {
      ENEMIES,
      FRIENDS;
   }

   public record bgwhwihbukxgcmfkmlw(
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq x,
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq y,
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq size,
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq opacity,
      com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw palette,
      com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx tint
   ) {
      public bvirssefzjundvfevqr.bkctflqpmnptkckehdv place(bvirssefzjundvfevqr.bkctflqpmnptkckehdv var1) {
         double var2 = var1.centerX() + this.x.bhjfvyxsgudcgswdbor() * 1.494;
         double var4 = var1.centerY() + this.y.bhjfvyxsgudcgswdbor() * 1.494;
         double var6 = var1.width() * this.size.bhjfvyxsgudcgswdbor() / 2.0;
         double var8 = var1.height() * this.size.bhjfvyxsgudcgswdbor() / 2.0;
         return new bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var2 - var6, var4 - var8, var2 + var6, var4 + var8);
      }

      public int color(int var1, float var2) {
         int var3 = this.palette.bzasaihdbjxonxhsoky("Custom")
            ? com.bulletclient.client.ui.bzymntlblsnqldtneim.bgwhwihbukxgcmfkmlw(this.tint)
            : (this.palette.bzasaihdbjxonxhsoky("Theme") ? com.bulletclient.client.ui.bxlrbwggitbjmynjyzm.accent() : var1);
         return com.bulletclient.client.ui.bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var3, var2 * (float)this.opacity.bhjfvyxsgudcgswdbor());
      }
   }

   public record bkctflqpmnptkckehdv(class_1799 stack, String durability) {
   }

   public static final class bsxubcxqdnuuobulofm {
      private final EnumMap<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw> bjmfjbgdorassgsbyum = new EnumMap(
         bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.class
      );
      private final EnumMap<bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx, com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw> bdaxglkswiowlycrsgf = new EnumMap(
         bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.class
      );
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bybnjssxbkbvgmggxqa;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq buudzascutxxjkxxmlk;
      private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bpobsthsmhtgnwifsyd;
      private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bopcyywsqkwinibmaly;
      private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bpuomawosojmufkatcz;
      private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bpnxofetrkfcmgcxyeo;
      private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw beykvbilejiufvzdceq;
      private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcfjlrptbmsmcalsbat;
      private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bymyacwrbhbuyqdoqxg;
      private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bveltzgbpkwicbclspu;
      private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bionuablrrshseashjf;
      private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcosapjsoleaewdjlok;

      private bsxubcxqdnuuobulofm(
         bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var1, BiConsumer<com.bulletclient.client.module.setting.bssjifcbliuubueddkh, BooleanSupplier> var2
      ) {
         String var3 = var1 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS ? "Friend " : "";

         for (bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var7 : bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.values()) {
            String var8 = var3 + var7.settingName;
            com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var9 = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var8 + " X", 0.0, -150.0, 150.0, false, 0.5), var2
            );
            com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var10 = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var8 + " Y", 0.0, -150.0, 150.0, false, 0.5), var2
            );
            com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var11 = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var8 + " Size", 1.0, 0.5, 2.0, false, 0.05), var2
            );
            com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var12 = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var8 + " Opacity", 1.0, 0.0, 1.0, false, 0.01), var2
            );
            com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw var13 = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(var8 + " Palette", "Default", "Default", "Theme", "Custom"), var2
            );
            com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx var14 = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx(var8 + " Color", 1.0F, 1.0F, 1.0F), var2
            );
            this.bjmfjbgdorassgsbyum.put(var7, new bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw(var9, var10, var11, var12, var13, var14));
            if (var1 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS || var7.bneussspyeyfhxzobce()) {
               this.bdaxglkswiowlycrsgf
                  .put(
                     var7,
                     bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
                        new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var8 + " Visible", var7.bcsaarbywvdfhsejsmf()), var2
                     )
                  );
            }
         }

         this.bybnjssxbkbvgmggxqa = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var3 + "Frame Roundness", 3.0, 0.0, 30.0, true), var2
         );
         this.buudzascutxxjkxxmlk = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var3 + "Frame Stroke", 1.0, 1.0, 4.0, true), var2
         );
         this.bpobsthsmhtgnwifsyd = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(var3 + "Frame Rounding Style", "Square", "Square", "Round"), var2
         );
         this.bopcyywsqkwinibmaly = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var3 + "Health Value", true), var2
         );
         this.bpuomawosojmufkatcz = var1 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS
            ? bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
               new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Friend Health Position", "Left", "Left", "Bottom"), var2
            )
            : null;
         this.bpnxofetrkfcmgcxyeo = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(var3 + "Name Font", "Semi Bold", "Semi Bold", "Vanilla"), var2
         );
         this.beykvbilejiufvzdceq = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(var3 + "Name Format", "None", "None", "Bold", "Italic", "Underline"), var2
         );
         this.bcfjlrptbmsmcalsbat = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var3 + "Name Background", false), var2
         );
         this.bymyacwrbhbuyqdoqxg = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx(var3 + "Name Background Color", 0.04F, 0.035F, 0.06F), var2
         );
         this.bveltzgbpkwicbclspu = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq(var3 + "Name Background Opacity", 0.72, 0.0, 1.0, false, 0.01), var2
         );
         this.bionuablrrshseashjf = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var3 + "Name Draw Avatar", false), var2
         );
         this.bcosapjsoleaewdjlok = bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(
            new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var3 + "Name Hide Original", true), var2
         );
      }

      public bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var1) {
         return (bxmdowyeecwedtuyzil.bgwhwihbukxgcmfkmlw)this.bjmfjbgdorassgsbyum.get(var1);
      }

      public boolean bfxqezogxjgsojjjzvw(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var1) {
         com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var2 = (com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)this.bdaxglkswiowlycrsgf
            .get(var1);
         return var2 != null && var2.bmwcsftxhkayxvxszyk();
      }

      public void bvvjsfohvxmiundfxqx(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var1) {
         com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var2 = (com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)this.bdaxglkswiowlycrsgf
            .get(var1);
         if (var2 != null) {
            var2.bcrjzecsrhrdfmjliwi();
         }
      }

      public int radius() {
         return this.bybnjssxbkbvgmggxqa.bgchnprwtirmjdwzuhn();
      }

      public void beoczkrztkeqinsydnn(int var1) {
         this.bybnjssxbkbvgmggxqa.bvgzgwrclrwtmyyzdmz(var1);
      }

      public int bewcandxznpbobtmfqm() {
         return this.buudzascutxxjkxxmlk.bgchnprwtirmjdwzuhn();
      }

      public String bqnbiylrpmvmojpwsff() {
         return this.bpobsthsmhtgnwifsyd.bftnhtyrririhlmzfns();
      }

      public void bnjkymxzsqwvokfwlmj() {
         this.bpobsthsmhtgnwifsyd.bttayomqqdisfawluxa();
      }

      public boolean bfnutuajeiqmrkjlxpo() {
         return this.bopcyywsqkwinibmaly.bmwcsftxhkayxvxszyk();
      }

      public void bujuulysnwpvgiznhxq() {
         this.bopcyywsqkwinibmaly.bcrjzecsrhrdfmjliwi();
      }

      public String bgurehwjjikptklrpwb() {
         return this.bpuomawosojmufkatcz == null ? "Left" : this.bpuomawosojmufkatcz.bftnhtyrririhlmzfns();
      }

      public void bwhlpqkksquimlmqtfy() {
         if (this.bpuomawosojmufkatcz != null) {
            this.bpuomawosojmufkatcz.bxlrbwggitbjmynjyzm(this.bpuomawosojmufkatcz.bzasaihdbjxonxhsoky("Left") ? "Bottom" : "Left");
         }
      }

      public String bfejtfwtmldhhbnbouj() {
         return this.bpnxofetrkfcmgcxyeo.bftnhtyrririhlmzfns();
      }

      public void bposufbwkfhmxnxgkkz() {
         this.bpnxofetrkfcmgcxyeo.bttayomqqdisfawluxa();
      }

      public String bfymdghnhfybkvxctqm() {
         return this.beykvbilejiufvzdceq.bftnhtyrririhlmzfns();
      }

      public void bfqukfhlibgxxyqnnrw() {
         this.beykvbilejiufvzdceq.bttayomqqdisfawluxa();
      }

      public boolean brbxjsycimscrplzccr() {
         return this.bcfjlrptbmsmcalsbat.bmwcsftxhkayxvxszyk();
      }

      public void bgteajzhhvieipdsswi() {
         this.bcfjlrptbmsmcalsbat.bcrjzecsrhrdfmjliwi();
      }

      public com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx boydvgwesphvxfzbnzq() {
         return this.bymyacwrbhbuyqdoqxg;
      }

      public com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgunqpefsatwjsyaxyg() {
         return this.bveltzgbpkwicbclspu;
      }

      public boolean biitcyrefznlujeymqq() {
         return this.bionuablrrshseashjf.bmwcsftxhkayxvxszyk();
      }

      public void bxbtyramwyxmvlmwllh() {
         this.bionuablrrshseashjf.bcrjzecsrhrdfmjliwi();
      }

      public boolean bfxdbajhgtvowinbjtr() {
         return this.bcosapjsoleaewdjlok.bmwcsftxhkayxvxszyk();
      }

      public void bqtoadcmjhdkvznmhzl() {
         this.bcosapjsoleaewdjlok.bcrjzecsrhrdfmjliwi();
      }
   }

   public static enum bvvjsfohvxmiundfxqx {
      FRAME("Frame"),
      NAME("Name Tag", "Name"),
      HEALTH("Health"),
      MAIN_HAND("Mainhand Item", "Main Hand"),
      OFFHAND("Offhand Item", "Offhand"),
      ARMOR("Armor"),
      DISTANCE("Distance"),
      PING("Ping"),
      SHIFTING("Shifting"),
      POP_COUNTER("Pop Counter"),
      COOLDOWNS("Cooldowns");

      private final String label;
      private final String settingName;

      private bvvjsfohvxmiundfxqx(String var3) {
         this(var3, var3);
      }

      private bvvjsfohvxmiundfxqx(String var3, String var4) {
         this.label = var3;
         this.settingName = var4;
      }

      public String label() {
         return this.label;
      }

      boolean bneussspyeyfhxzobce() {
         return this == PING || this == SHIFTING || this == POP_COUNTER || this == COOLDOWNS;
      }

      boolean bcsaarbywvdfhsejsmf() {
         return this == FRAME || this == NAME || this == HEALTH;
      }
   }
}
