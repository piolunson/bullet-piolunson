package com.bulletclient.client.ui;

import com.bulletclient.client.util.bsuarjermwysahufyfd;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.class_11909;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_410;
import net.minecraft.class_437;

public final class bkctflqpmnptkckehdv extends class_437 {
   private final class_437 bqckkpfvirpytceiatm;
   private final com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx bpdxeodldxttjrnhvid = com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bmohynuqbgulvzoqwdi();
   private class_342 bzsppvatdqhtbfbzmiz;
   private class_327 botpadjcalpmuubskfx;
   private class_327 btggviodhogcnhsdasp;
   private class_327 bcxyfpcvsmqlpxlnqge;
   private float bavulbzacwxhuaqwlmj = 1.0F;
   private int x;
   private int y;
   private int bwubobsbbfussgcskut;
   private int bhfuvhyftwmtzjuykhj;
   private int bpqaivrnsxtoimsunvs;
   private int bqaixseeayzwdkrasfe;
   private int bhgvicztkhmnhcjgncv;
   private boolean bnjxkddlpkksvsbuifk;
   private List<com.bulletclient.client.ui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv> bvoekywfmdhbtmncbfe = List.of();

   public bkctflqpmnptkckehdv(class_437 var1) {
      super(class_2561.method_43470("Bullet Accounts"));
      this.bqckkpfvirpytceiatm = var1;
   }

   protected void method_25426() {
      this.botpadjcalpmuubskfx = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(18.0F, this.field_22793);
      this.btggviodhogcnhsdasp = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(12.0F, this.field_22793);
      this.bcxyfpcvsmqlpxlnqge = bsuarjermwysahufyfd.bfxqezogxjgsojjjzvw(10.0F, this.field_22793);
      this.bzsppvatdqhtbfbzmiz = new bmmkgxmjvlxlvmqsszn(this.btggviodhogcnhsdasp, 0, 0, 172, 20, class_2561.method_43470("Offline name"));
      this.bzsppvatdqhtbfbzmiz.method_1858(false);
      this.bzsppvatdqhtbfbzmiz.method_1880(16);
      this.bzsppvatdqhtbfbzmiz.method_47404(class_2561.method_43470("Offline player name"));
      this.method_37063(this.bzsppvatdqhtbfbzmiz);
      this.bpdxeodldxttjrnhvid.bbjjsjnzyqnsdeiobti();
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      bxlrbwggitbjmynjyzm.bawmntxpdmsogmqpveh();
      this.bavulbzacwxhuaqwlmj = bppcmjrmxvophcgjrur.bkctflqpmnptkckehdv(this.field_22787, var1.method_51421(), var1.method_51443(), 640, 400);
      int var5 = Math.round(var1.method_51421() / this.bavulbzacwxhuaqwlmj);
      int var6 = Math.round(var1.method_51443() / this.bavulbzacwxhuaqwlmj);
      this.bwubobsbbfussgcskut = Math.min(640, var5 - 32);
      this.bhfuvhyftwmtzjuykhj = Math.min(420, var6 - 24);
      this.x = (var5 - this.bwubobsbbfussgcskut) / 2;
      this.y = (var6 - this.bhfuvhyftwmtzjuykhj) / 2;
      int var7 = this.befdkyxdvwlsgqbwruu(var2);
      int var8 = this.befdkyxdvwlsgqbwruu(var3);
      this.bpqaivrnsxtoimsunvs = this.y + 121;
      this.bqaixseeayzwdkrasfe = Math.max(44, this.bhfuvhyftwmtzjuykhj - 218);
      com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var9 = this.bpdxeodldxttjrnhvid.bsbrthwrukrxzgybucy();
      this.bhgvicztkhmnhcjgncv = Math.clamp(this.bhgvicztkhmnhcjgncv, 0, Math.max(0, var9.entries().size() * 52 - this.bqaixseeayzwdkrasfe));
      ArrayList var10 = new ArrayList();
      var1.method_51448().pushMatrix();
      var1.method_51448().scale(this.bavulbzacwxhuaqwlmj, this.bavulbzacwxhuaqwlmj);

      try {
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, 0, 0, var5, var6, -1610086388);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.x - 1, this.y - 1, this.bwubobsbbfussgcskut + 2, this.bhfuvhyftwmtzjuykhj + 2, 22, -13029319);
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, this.x, this.y, this.bwubobsbbfussgcskut, this.bhfuvhyftwmtzjuykhj, 21, -15593194);
         brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(var1, this.x + 18, this.y + 16, 29, 1.0F);
         bkctflqpmnptkckehdv(var1, this.botpadjcalpmuubskfx, "Accounts", this.x + 59, this.y + 15, -527112, 28);
         bkctflqpmnptkckehdv(var1, this.bcxyfpcvsmqlpxlnqge, "Current: " + this.field_22787.method_1548().method_1676(), this.x + 59, this.y + 42, -5989206, 16);
         this.bkctflqpmnptkckehdv(var1, "Back", this.x + this.bwubobsbbfussgcskut - 76, this.y + 18, 58, 27, var7, var8, false);
         this.bkctflqpmnptkckehdv(var1, "+ Microsoft", this.x + 18, this.y + 77, 130, 29, var7, var8, true);
         bkctflqpmnptkckehdv(
            var1,
            this.bcxyfpcvsmqlpxlnqge,
            "Secure sign-in in your browser. Offline profiles work in local/offline worlds.",
            this.x + 160,
            this.y + 80,
            -5594702,
            23
         );
         var1.method_44379(this.x + 16, this.bpqaivrnsxtoimsunvs, this.x + this.bwubobsbbfussgcskut - 16, this.bpqaivrnsxtoimsunvs + this.bqaixseeayzwdkrasfe);

         try {
            int var11 = 0;

            for (com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var13 : var9.entries()) {
               int var14 = this.bpqaivrnsxtoimsunvs + var11++ * 52 - this.bhgvicztkhmnhcjgncv;
               if (var14 + 47 >= this.bpqaivrnsxtoimsunvs && var14 <= this.bpqaivrnsxtoimsunvs + this.bqaixseeayzwdkrasfe) {
                  var10.add(new com.bulletclient.client.ui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var13.id(), var14));
                  boolean var15 = this.field_22787.method_1548().method_44717().equals(var13.id());
                  bdluwaykotlusfilabl.benumylyzzmtucdkghr(
                     var1,
                     this.x + 18,
                     var14,
                     this.bwubobsbbfussgcskut - 36,
                     46,
                     12,
                     var15 ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-14607065, bxlrbwggitbjmynjyzm.accent(), 0.14F) : -14935775
                  );
                  bdluwaykotlusfilabl.benumylyzzmtucdkghr(
                     var1, this.x + 28, var14 + 8, 30, 30, 10, bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-14212563, bxlrbwggitbjmynjyzm.accent(), 0.2F)
                  );
                  bkctflqpmnptkckehdv(
                     var1,
                     this.btggviodhogcnhsdasp,
                     var13.name().substring(0, 1).toUpperCase(Locale.ROOT),
                     this.x + 39,
                     var14 + 10,
                     bxlrbwggitbjmynjyzm.accent(),
                     25
                  );
                  bkctflqpmnptkckehdv(var1, this.btggviodhogcnhsdasp, var13.name(), this.x + 70, var14 + 4, -527368, 22);
                  bkctflqpmnptkckehdv(
                     var1, this.bcxyfpcvsmqlpxlnqge, var13.microsoft() ? "Microsoft account" : "Offline profile", this.x + 70, var14 + 25, -6515804, 15
                  );
                  this.bkctflqpmnptkckehdv(var1, var15 ? "Active" : "Use", this.x + this.bwubobsbbfussgcskut - 146, var14 + 9, 54, 28, var7, var8, var15);
                  this.bkctflqpmnptkckehdv(var1, "Remove", this.x + this.bwubobsbbfussgcskut - 86, var14 + 9, 60, 28, var7, var8, false);
               }
            }

            if (var9.entries().isEmpty()) {
               bkctflqpmnptkckehdv(
                  var1,
                  this.btggviodhogcnhsdasp,
                  var9.busy() ? "Opening accounts…" : "Your accounts will appear here.",
                  this.x + 30,
                  this.bpqaivrnsxtoimsunvs + 12,
                  -5529165,
                  24
               );
            }
         } finally {
            var1.method_44380();
         }

         int var24 = this.y + this.bhfuvhyftwmtzjuykhj - 80;
         bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var1, this.x + 18, var24, 194, 28, 9, -14607065, -15133154, -12963009);
         this.bzsppvatdqhtbfbzmiz.method_46421(this.x + 28);
         this.bzsppvatdqhtbfbzmiz.method_46419(var24 + 5);
         this.bzsppvatdqhtbfbzmiz.method_25358(172);
         this.bzsppvatdqhtbfbzmiz.method_25394(var1, var7, var8, var4);
         this.bkctflqpmnptkckehdv(var1, "Add Offline", this.x + 218, var24, 102, 28, var7, var8, false);
         if (!var9.code().isEmpty()) {
            this.bkctflqpmnptkckehdv(var1, "Copy " + var9.code(), this.x + this.bwubobsbbfussgcskut - 254, var24, 132, 28, var7, var8, false);
            this.bkctflqpmnptkckehdv(var1, "Microsoft ↗", this.x + this.bwubobsbbfussgcskut - 116, var24, 98, 28, var7, var8, true);
         } else if (var9.busy()) {
            this.bkctflqpmnptkckehdv(var1, "Cancel", this.x + this.bwubobsbbfussgcskut - 86, var24, 68, 28, var7, var8, false);
         }

         bkctflqpmnptkckehdv(
            var1,
            this.bcxyfpcvsmqlpxlnqge,
            this.bcxyfpcvsmqlpxlnqge.method_27523(var9.status(), this.bwubobsbbfussgcskut - 42),
            this.x + 21,
            this.y + this.bhfuvhyftwmtzjuykhj - 37,
            -5594446,
            20
         );
      } finally {
         var1.method_51448().popMatrix();
      }

      this.bvoekywfmdhbtmncbfe = List.copyOf(var10);
   }

   private int befdkyxdvwlsgqbwruu(double var1) {
      return (int)Math.floor(var1 / this.bavulbzacwxhuaqwlmj);
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5, int var6) {
      bsuarjermwysahufyfd.bvgzgwrclrwtmyyzdmz(var0, var1, var2, var3, var4, var6, var5);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, String var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      int var10 = var9 ? bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(-13622998, bxlrbwggitbjmynjyzm.accent(), 0.34F) : -14081234;
      if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var7, var8, var3, var4, var5, var6)) {
         var10 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(var10, -1, 0.08F);
      }

      bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var3, var4, var5, var6, 10, var10);
      bkctflqpmnptkckehdv(var1, this.btggviodhogcnhsdasp, var2, var3 + (var5 - this.btggviodhogcnhsdasp.method_1727(var2)) / 2, var4, -791049, var6);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      int var3 = this.befdkyxdvwlsgqbwruu(var1.comp_4798());
      int var4 = this.befdkyxdvwlsgqbwruu(var1.comp_4799());
      if (var1.method_74245() != 0) {
         return false;
      } else if (this.bzsppvatdqhtbfbzmiz.method_25405(var3, var4)) {
         return super.method_25402(new class_11909(var3, var4, var1.comp_4800()), var2);
      } else {
         this.bzsppvatdqhtbfbzmiz.method_25365(false);
         this.method_25395(null);
         com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw var5 = this.bpdxeodldxttjrnhvid.bsbrthwrukrxzgybucy();
         if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 76, this.y + 18, 58, 27)) {
            this.method_25419();
            return true;
         } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + 18, this.y + 77, 130, 29) && !var5.busy()) {
            this.bpdxeodldxttjrnhvid.bgumosfudmkbzachrvx();
            return true;
         } else {
            int var6 = this.y + this.bhfuvhyftwmtzjuykhj - 80;
            if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + 218, var6, 102, 28) && !var5.busy()) {
               this.bpdxeodldxttjrnhvid.bpbataxrwzefbfgjros(this.bzsppvatdqhtbfbzmiz.method_1882());
               return true;
            } else {
               if (!var5.code().isEmpty()) {
                  if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 254, var6, 132, 28)) {
                     this.field_22787.field_1774.method_1455(var5.code());
                     return true;
                  }

                  if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 116, var6, 98, 28)
                     && com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.btxhdppbeafwgddtjvc(var5.verificationUri())) {
                     class_156.method_668().method_670(var5.verificationUri());
                     return true;
                  }
               } else if (var5.busy() && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 86, var6, 68, 28)) {
                  this.bpdxeodldxttjrnhvid.bminlslusnmyfwkgmyk();
                  this.bpdxeodldxttjrnhvid.bbjjsjnzyqnsdeiobti();
                  return true;
               }

               if (!var5.busy() && var4 >= this.bpqaivrnsxtoimsunvs && var4 < this.bpqaivrnsxtoimsunvs + this.bqaixseeayzwdkrasfe) {
                  com.bulletclient.client.ui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var7 = null;

                  for (com.bulletclient.client.ui.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var9 : this.bvoekywfmdhbtmncbfe) {
                     if (var4 >= var9.top() && var4 < var9.top() + 46) {
                        var7 = var9;
                        break;
                     }
                  }

                  if (var7 == null) {
                     return true;
                  } else {
                     UUID var11 = var7.id();
                     com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var12 = (com.bulletclient.client.util.accounts.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv)var5.entries()
                        .stream()
                        .filter(var1x -> var1x.id().equals(var11))
                        .findFirst()
                        .orElse(null);
                     if (var12 == null) {
                        return true;
                     } else {
                        int var10 = var7.top();
                        if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 146, var10 + 9, 54, 28)) {
                           if (this.field_22787.method_1548().method_44717().equals(var11)) {
                              return true;
                           }

                           if (this.field_22787.field_1687 == null && this.field_22787.method_1562() == null) {
                              this.bpdxeodldxttjrnhvid.bkctflqpmnptkckehdv(var12.id(), this);
                           } else {
                              this.bzkstwxwvmfnbzwwxya(
                                 () -> this.field_22787
                                    .method_1507(
                                       new class_410(
                                          var2x -> {
                                             this.field_22787.method_1507(this);
                                             if (var2x) {
                                                this.bpdxeodldxttjrnhvid.bkctflqpmnptkckehdv(var12.id(), this);
                                             }
                                          },
                                          class_2561.method_43470("Switch account?"),
                                          class_2561.method_43470("Your current world or server will close after the next account is ready.")
                                       )
                                    )
                              );
                           }
                        } else if (bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var3, var4, this.x + this.bwubobsbbfussgcskut - 86, var10 + 9, 60, 28)) {
                           this.bpdxeodldxttjrnhvid.bxncoqjatpdqxpxgouc(var12.id());
                        }

                        return true;
                     }
                  }
               } else {
                  return true;
               }
            }
         }
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      return super.method_25403(
         new class_11909(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()), var1.comp_4800()),
         var2 / this.bavulbzacwxhuaqwlmj,
         var4 / this.bavulbzacwxhuaqwlmj
      );
   }

   public boolean method_25406(class_11909 var1) {
      return super.method_25406(new class_11909(this.befdkyxdvwlsgqbwruu(var1.comp_4798()), this.befdkyxdvwlsgqbwruu(var1.comp_4799()), var1.comp_4800()));
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      this.bhgvicztkhmnhcjgncv = Math.max(0, this.bhgvicztkhmnhcjgncv - (int)(var7 * 40.0));
      return true;
   }

   public void bzkstwxwvmfnbzwwxya(Runnable var1) {
      boolean var2 = this.bnjxkddlpkksvsbuifk;
      this.bnjxkddlpkksvsbuifk = true;

      try {
         var1.run();
      } finally {
         this.bnjxkddlpkksvsbuifk = var2;
      }
   }

   public void method_25432() {
      if (!this.bnjxkddlpkksvsbuifk) {
         this.bpdxeodldxttjrnhvid.bminlslusnmyfwkgmyk();
      }
   }

   public void method_25393() {
      if (!this.bpdxeodldxttjrnhvid.bsbrthwrukrxzgybucy().loaded()
         && !this.bpdxeodldxttjrnhvid.bsbrthwrukrxzgybucy().busy()
         && this.bpdxeodldxttjrnhvid.bsbrthwrukrxzgybucy().status().isEmpty()) {
         this.bpdxeodldxttjrnhvid.bbjjsjnzyqnsdeiobti();
      }
   }

   public void method_25419() {
      this.bpdxeodldxttjrnhvid.bminlslusnmyfwkgmyk();
      this.field_22787.method_1507(this.bqckkpfvirpytceiatm);
   }

   public boolean method_25421() {
      return false;
   }

   private record bkctflqpmnptkckehdv(UUID id, int top) {
   }
}
