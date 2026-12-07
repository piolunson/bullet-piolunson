package com.bulletclient.client.compat.anubis.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_437;

public final class benumylyzzmtucdkghr extends brtrqdjaojhkiehriqq {
   private final com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh bsmeqzoihnuefmyjogr;
   private String bvndcteukjafoabmecx = "";
   private String budzcmqzxpmvwvnqgqv = "";
   private boolean buugagngkenshvqmngx = true;
   private int bngkmnybykltjerwmep;
   private String bblkobqyldmotsdsxjm;
   private String bidiszzbbfpxgtknvea = "";
   private String bsshknuyotiunbabrqe = "";
   private boolean bidrlttswdcdyftowfe;
   private List<benumylyzzmtucdkghr.bkctflqpmnptkckehdv> boayzxcusktlahhgnck = List.of();

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh var0) {
      class_310 var1 = class_310.method_1551();
      var1.method_1507(new benumylyzzmtucdkghr(var1.field_1755, var0));
   }

   private benumylyzzmtucdkghr(class_437 var1, com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh var2) {
      super(var1, var2.bjzqsejjujtkgvjsxha());
      if (!(var2 instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw)
         && !(var2 instanceof com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw)) {
         throw new IllegalArgumentException("A block or item color list is required");
      } else {
         this.bsmeqzoihnuefmyjogr = var2;
      }
   }

   private List<benumylyzzmtucdkghr.bkctflqpmnptkckehdv> rows() {
      ArrayList var1 = new ArrayList();
      if (this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw var2) {
         for (com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var5 : var2.entries()) {
            var1.add(new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var5.id(), var5.displayName(), var5.category(), var5));
         }
      } else if (this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw var3) {
         for (com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var9 : var3.entries()) {
            var1.add(new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var9.id(), var9.displayName(), "", var9));
         }
      }

      return var1;
   }

   private boolean bkctflqpmnptkckehdv(benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      return var1.source() instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var2
         ? var2.enabled().bmwcsftxhkayxvxszyk()
         : ((com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)var1.source()).enabled().bmwcsftxhkayxvxszyk();
   }

   private float[] bkctflqpmnptkckehdv(benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1, boolean var2) {
      if (var1.source() instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3) {
         return var2 ? var3.tracerColor() : var3.color();
      } else {
         return ((com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)var1.source()).color();
      }
   }

   private static int bkctflqpmnptkckehdv(float[] var0) {
      return com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bsxubcxqdnuuobulofm(var0);
   }

   private static String benumylyzzmtucdkghr(float[] var0) {
      return String.format(Locale.ROOT, "#%08X", bkctflqpmnptkckehdv(var0));
   }

   private int bsnsgoscledcgljnroo() {
      return Math.max(3, (this.borvalxlozrjhuuxjgq() - 140) / 22);
   }

   private benumylyzzmtucdkghr.bkctflqpmnptkckehdv bpzotoruksazpirqayu() {
      return this.bblkobqyldmotsdsxjm == null
         ? null
         : (benumylyzzmtucdkghr.bkctflqpmnptkckehdv)this.rows().stream().filter(var1 -> var1.id().equals(this.bblkobqyldmotsdsxjm)).findFirst().orElse(null);
   }

   protected void method_25426() {
      int var1 = this.left() + 14;
      int var2 = this.top() + 34;
      int var3 = this.bdluwaykotlusfilabl() / 2 - 24;
      int var4 = this.bdluwaykotlusfilabl() / 2 - 24;
      this.bkctflqpmnptkckehdv("Search name or ID", this.bvndcteukjafoabmecx, var1, var2, var3 - 64, 256, var1x -> this.bvndcteukjafoabmecx = var1x);
      this.bkctflqpmnptkckehdv("Search", var1 + var3 - 60, var2, 60, () -> {
         this.budzcmqzxpmvwvnqgqv = this.bvndcteukjafoabmecx;
         this.bngkmnybykltjerwmep = 0;
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv(this.buugagngkenshvqmngx ? "Selected" : "All Types", var1 + var3 + 12, var2, var4, () -> {
         this.buugagngkenshvqmngx = !this.buugagngkenshvqmngx;
         this.bngkmnybykltjerwmep = 0;
         this.bcfpuxispeuznnnukaq();
      });
      String var5 = this.budzcmqzxpmvwvnqgqv.strip().toLowerCase(Locale.ROOT);
      this.boayzxcusktlahhgnck = this.rows()
         .stream()
         .filter(var1x -> !this.buugagngkenshvqmngx || this.bkctflqpmnptkckehdv(var1x))
         .filter(var1x -> var5.isEmpty() || (var1x.label() + " " + var1x.id() + " " + var1x.category()).toLowerCase(Locale.ROOT).contains(var5))
         .toList();
      int var6 = this.bsnsgoscledcgljnroo();
      int var7 = Math.max(1, (this.boayzxcusktlahhgnck.size() + var6 - 1) / var6);
      this.bngkmnybykltjerwmep = Math.max(0, Math.min(this.bngkmnybykltjerwmep, var7 - 1));
      int var8 = this.bngkmnybykltjerwmep * var6;

      for (int var9 = 0; var8 < this.boayzxcusktlahhgnck.size() && var9 < var6; var9++) {
         benumylyzzmtucdkghr.bkctflqpmnptkckehdv var10 = (benumylyzzmtucdkghr.bkctflqpmnptkckehdv)this.boayzxcusktlahhgnck.get(var8);
         String var11 = (this.bkctflqpmnptkckehdv(var10) ? "[x] " : "[ ] ") + var10.label();
         this.bkctflqpmnptkckehdv(
            this.field_22793.method_27523(var11, var3 - 12),
            var1,
            var2 + 30 + var9 * 22,
            var3,
            () -> {
               this.bblkobqyldmotsdsxjm = var10.id();
               this.bidiszzbbfpxgtknvea = benumylyzzmtucdkghr(this.bkctflqpmnptkckehdv(var10, false));
               this.bsshknuyotiunbabrqe = var10.source() instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv
                  ? benumylyzzmtucdkghr(this.bkctflqpmnptkckehdv(var10, true))
                  : "";
               this.bcfpuxispeuznnnukaq();
            }
         );
         var8++;
      }

      var8 = var1 + var3 + 12;
      benumylyzzmtucdkghr.bkctflqpmnptkckehdv var16 = this.bpzotoruksazpirqayu();
      if (var16 != null) {
         int var17 = this.borvalxlozrjhuuxjgq() < 330 ? 84 : 96;
         this.bkctflqpmnptkckehdv(this.bkctflqpmnptkckehdv(var16) ? "Enabled" : "Disabled", var8, this.top() + var17, var4, () -> {
            this.benumylyzzmtucdkghr(var16);
            this.bcfpuxispeuznnnukaq();
         });
         boolean var19 = this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw var12
            && var12.bzwvwvvyszofqthnihh();
         if (!var19) {
            if (this.bidiszzbbfpxgtknvea.isBlank()) {
               this.bidiszzbbfpxgtknvea = benumylyzzmtucdkghr(this.bkctflqpmnptkckehdv(var16, false));
            }

            int var20 = var17 + 42;
            if (var16.source() instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var21) {
               this.bkctflqpmnptkckehdv(this.bidrlttswdcdyftowfe ? "Tracer" : "Box", var8, this.top() + var17 + 24, var4 / 2 - 3, () -> {
                  this.bidrlttswdcdyftowfe = !this.bidrlttswdcdyftowfe;
                  this.bcfpuxispeuznnnukaq();
               });
               this.bkctflqpmnptkckehdv(
                  var21.tracerEnabled().bmwcsftxhkayxvxszyk() ? "Trace On" : "Trace Off", var8 + var4 / 2 + 3, this.top() + var17 + 24, var4 / 2 - 3, () -> {
                     var21.tracerEnabled().bdyoawrbljahdmcyqqi(!var21.tracerEnabled().bmwcsftxhkayxvxszyk());
                     this.bucoluonrhhcgfjnzzy();
                     this.bcfpuxispeuznnnukaq();
                  }
               );
               if (this.bsshknuyotiunbabrqe.isBlank()) {
                  this.bsshknuyotiunbabrqe = benumylyzzmtucdkghr(this.bkctflqpmnptkckehdv(var16, true));
               }

               var20 += 20;
            }

            this.bkctflqpmnptkckehdv(
               "#AARRGGBB", this.bidrlttswdcdyftowfe ? this.bsshknuyotiunbabrqe : this.bidiszzbbfpxgtknvea, var8, this.top() + var20, var4 - 54, 9, var1x -> {
                  if (this.bidrlttswdcdyftowfe) {
                     this.bsshknuyotiunbabrqe = var1x;
                  } else {
                     this.bidiszzbbfpxgtknvea = var1x;
                  }
               }
            );
            this.bkctflqpmnptkckehdv("Apply", var8 + var4 - 50, this.top() + var20, 50, () -> this.bgwhwihbukxgcmfkmlw(this.bidrlttswdcdyftowfe));
         }
      }

      int var18 = this.top() + this.borvalxlozrjhuuxjgq() - 28;
      this.bkctflqpmnptkckehdv("<", var1, var18, 28, () -> {
         this.bngkmnybykltjerwmep--;
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv(">", var1 + 32, var18, 28, () -> {
         this.bngkmnybykltjerwmep++;
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv("Select All", var1, this.top() + this.borvalxlozrjhuuxjgq() - 76, var3 / 2 - 3, () -> {
         this.bsxubcxqdnuuobulofm(true);
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv("Clear", var1 + var3 / 2 + 3, this.top() + this.borvalxlozrjhuuxjgq() - 76, var3 / 2 - 3, () -> {
         this.bsxubcxqdnuuobulofm(false);
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv("Reset", var8, var18, var4 / 2 - 3, () -> {
         this.bsmeqzoihnuefmyjogr.banxurrmxrbopijymph();
         this.bidiszzbbfpxgtknvea = "";
         this.bsshknuyotiunbabrqe = "";
         this.bcfpuxispeuznnnukaq();
      });
      this.bkctflqpmnptkckehdv("Done", var8 + var4 / 2 + 3, var18, var4 / 2 - 3, this::method_25419);
   }

   private void benumylyzzmtucdkghr(benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1) {
      if (!(
         this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw var2
            && var1.source() instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3
      )) {
         com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var6 = (com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)var1.source();
         var6.enabled().bdyoawrbljahdmcyqqi(!var6.enabled().bmwcsftxhkayxvxszyk());
         this.bucoluonrhhcgfjnzzy();
      } else if (var3.enabled().bmwcsftxhkayxvxszyk()) {
         var2.bfxqezogxjgsojjjzvw(var3);
      } else {
         var2.benumylyzzmtucdkghr(var3);
      }
   }

   private void bsxubcxqdnuuobulofm(boolean var1) {
      if (this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw var2) {
         if (var1) {
            var2.bkctflqpmnptkckehdv(var2.entries());
         } else {
            var2.bisctjrvekexcwnromw();
         }
      } else if (this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw var3) {
         for (com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var5 : var3.entries()) {
            var5.enabled().bdyoawrbljahdmcyqqi(var1);
         }

         this.bucoluonrhhcgfjnzzy();
      }
   }

   private void bgwhwihbukxgcmfkmlw(boolean var1) {
      benumylyzzmtucdkghr.bkctflqpmnptkckehdv var2 = this.bpzotoruksazpirqayu();
      if (var2 != null) {
         String var3 = (var1 ? this.bsshknuyotiunbabrqe : this.bidiszzbbfpxgtknvea).strip();
         if (!var3.matches("#[0-9a-fA-F]{8}")) {
            this.bkctflqpmnptkckehdv("Use #AARRGGBB, for example #80FFAA33", true);
         } else {
            int var4 = (int)Long.parseLong(var3.substring(1), 16);
            float[] var5 = this.bkctflqpmnptkckehdv(var2, var1);
            var5[0] = (var4 >>> 16 & 0xFF) / 255.0F;
            var5[1] = (var4 >>> 8 & 0xFF) / 255.0F;
            var5[2] = (var4 & 0xFF) / 255.0F;
            var5[3] = (var4 >>> 24) / 255.0F;
            this.bucoluonrhhcgfjnzzy();
            this.bkctflqpmnptkckehdv("Color updated", false);
         }
      }
   }

   private void bucoluonrhhcgfjnzzy() {
      if (this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw var1) {
         var1.bldjdlxieogqyxwrpra();
      }

      if (this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw var3) {
         var3.bldjdlxieogqyxwrpra();
      }

      this.bsmeqzoihnuefmyjogr.balanpoilkqqzfqcwkg();
   }

   @Override
   protected void bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1) {
      int var2 = this.left() + 14 + this.bdluwaykotlusfilabl() / 2 - 24 + 12;
      int var3 = this.bdluwaykotlusfilabl() / 2 - 24;
      benumylyzzmtucdkghr.bkctflqpmnptkckehdv var4 = this.bpzotoruksazpirqayu();
      if (var4 != null) {
         int var5 = this.borvalxlozrjhuuxjgq() < 330 ? 58 : 66;
         var1.bkctflqpmnptkckehdv(this.field_22793.method_27523(var4.label(), var3), var2, this.top() + var5, -1);
         var1.bkctflqpmnptkckehdv(this.field_22793.method_27523(var4.id(), var3), var2, this.top() + var5 + 12, -5655612);
         boolean var6 = this.bsmeqzoihnuefmyjogr instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw var7
            && var7.bzwvwvvyszofqthnihh();
         if (!var6) {
            int var11 = this.borvalxlozrjhuuxjgq() < 330 ? 84 : 96;
            int var12 = var11
               + 30
               + (var4.source() instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv ? 20 : 0);
            var1.bkctflqpmnptkckehdv(this.bidrlttswdcdyftowfe ? "Tracer #AARRGGBB" : "Color #AARRGGBB", var2, this.top() + var12, -5655612);
         }
      }

      int var9 = this.bsnsgoscledcgljnroo();
      int var10 = Math.max(1, (this.boayzxcusktlahhgnck.size() + var9 - 1) / var9);
      var1.bkctflqpmnptkckehdv(this.bngkmnybykltjerwmep + 1 + " / " + var10, this.left() + 84, this.top() + this.borvalxlozrjhuuxjgq() - 23, -5655612);
   }

   private record bkctflqpmnptkckehdv(String id, String label, String category, Object source) {
   }
}
