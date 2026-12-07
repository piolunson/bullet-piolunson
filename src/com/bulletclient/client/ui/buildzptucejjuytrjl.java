package com.bulletclient.client.ui;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class buildzptucejjuytrjl {
   private static final int bnzbmkxwixaewirhyct = 5;
   private static final int bwfumarvnhmwzstmtgk = 22;
   private static final int bwbacnmmzdklwbfnrsb = 10133670;
   private static final List<buildzptucejjuytrjl.bkctflqpmnptkckehdv> bpoydhyhiztccvgvzsx = new CopyOnWriteArrayList();
   private static boolean bkwzkcgxizpnyvzkrsu;

   private buildzptucejjuytrjl() {
   }

   public static void bkctflqpmnptkckehdv(String var0, String var1, int var2, class_1799 var3) {
      bkctflqpmnptkckehdv(null, var0, var1, var2, var3);
   }

   public static void bkctflqpmnptkckehdv(Object var0, String var1, String var2, int var3, class_1799 var4) {
      if (bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4)) {
         bmwotcneisoiblmrzis.bpwezglgfflukthyley();
      }
   }

   public static void benumylyzzmtucdkghr(Object var0, String var1, String var2, int var3, class_1799 var4) {
      bfxqezogxjgsojjjzvw(var0, var1, var2, var3, var4);
   }

   private static boolean bfxqezogxjgsojjjzvw(Object var0, String var1, String var2, int var3, class_1799 var4) {
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()) {
         return false;
      } else if (!bkwzkcgxizpnyvzkrsu && var1 != null && com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek.bcegkuhgrmydzajylsm()) {
         bpoydhyhiztccvgvzsx.add(
            new buildzptucejjuytrjl.bkctflqpmnptkckehdv(
               System.currentTimeMillis(), var1, var2 == null ? "" : var2, var3 & 16777215, var4 == null ? class_1799.field_8037 : var4, var0
            )
         );

         while (bpoydhyhiztccvgvzsx.size() > 5) {
            bpoydhyhiztccvgvzsx.remove(0);
         }

         return true;
      } else {
         return false;
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, String var1, String var2, int var3) {
      bkctflqpmnptkckehdv(var0, var1, var2, var3, class_1799.field_8037);
   }

   public static void bsnsgoscledcgljnroo(Object var0) {
      if (var0 != null) {
         bpoydhyhiztccvgvzsx.removeIf(var1 -> var1.owner() == var0);
      }
   }

   public static void benumylyzzmtucdkghr(String var0, String var1, int var2) {
      bkctflqpmnptkckehdv(var0, var1, var2, class_1799.field_8037);
   }

   public static void bobwzwehhhdsnmvhjhg(String var0, String var1) {
      bkctflqpmnptkckehdv(var0, var1, bxlrbwggitbjmynjyzm.accent() & 16777215, class_1799.field_8037);
   }

   public static void bsxubcxqdnuuobulofm(String var0, boolean var1) {
      if (bfxqezogxjgsojjjzvw(null, var0, var1 ? "Enabled" : "Disabled", var1 ? bxlrbwggitbjmynjyzm.accent() & 16777215 : 10133670, class_1799.field_8037)) {
         bmwotcneisoiblmrzis.bgwhohbsujpuiemlvcw(var1);
      }
   }

   public static void bhcptxmfkkfatanvrjg(boolean var0) {
      bkwzkcgxizpnyvzkrsu = var0;
   }

   public static boolean btbpqcgjetqqevrfjud() {
      return bkwzkcgxizpnyvzkrsu;
   }

   public static void bupjcdexpmkvgzzrtxp() {
      bpoydhyhiztccvgvzsx.clear();
   }

   public static void bvgzgwrclrwtmyyzdmz(class_332 var0) {
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         bupjcdexpmkvgzzrtxp();
      } else if (!bpoydhyhiztccvgvzsx.isEmpty()) {
         if (!com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek.bcegkuhgrmydzajylsm()) {
            bpoydhyhiztccvgvzsx.clear();
         } else {
            long var1 = System.currentTimeMillis();
            long var3 = com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek.blwntgtyuuprdfvuvpw();
            bpoydhyhiztccvgvzsx.removeIf(var4 -> var1 - var4.time() > var3);
            if (!bpoydhyhiztccvgvzsx.isEmpty()) {
               class_327 var5 = bzymntlblsnqldtneim.bdyoawrbljahdmcyqqi(8.0F);
               float var6 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(0.82);
               int var7 = Math.max(1, (int)Math.floor(var0.method_51421() / var6));
               float var8 = 10.0F;
               var0.method_51448().pushMatrix();
               var0.method_51448().scale(var6, var6);

               try {
                  for (buildzptucejjuytrjl.bkctflqpmnptkckehdv var10 : bpoydhyhiztccvgvzsx) {
                     long var11 = var1 - var10.time();
                     float var13 = befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(
                        var11, var3, com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek.bitknbpkbmwvnlbxmcb()
                     );
                     if (!(var13 <= 0.0F)) {
                        int var14 = Math.round(var8);
                        boolean var15 = !var10.icon().method_7960();
                        boolean var16 = !var10.sub().isEmpty();
                        String var17 = Instant.ofEpochMilli(var10.time())
                           .atZone(ZoneId.systemDefault())
                           .format(DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT));
                        byte var18 = 29;
                        int var19 = var16 ? 24 : 20;
                        int var20 = var5.method_1727(var17);
                        int var21 = var18 + Math.max(var5.method_1727(var10.title()) + var20 + 10, var16 ? var5.method_1727(var10.sub()) : 0) + 8;
                        int var22 = Math.max(36, Math.min(Math.max(36, var7 - 20), Math.min(190, Math.max(116, var21))));
                        int var23 = befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(
                              var7, 10, true, var13, Math.round(com.bulletclient.client.module.modules.render.bduerghvnfxovuowvek.bxajiwxjcwuknutexoc() / var6)
                           )
                           - var22;
                        bzymntlblsnqldtneim.benumylyzzmtucdkghr(
                           var0, var23, var14, var22, var19, 10, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-15724524, 0.94F * var13)
                        );
                        bzymntlblsnqldtneim.bfxqezogxjgsojjjzvw(
                           var0, var23, var14, var22, var19, 10, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-1, 0.15F * var13)
                        );
                        if (var15) {
                           var0.method_51448().pushMatrix();

                           try {
                              var0.method_51448().translate(var23 + 14, var14 + var19 / 2.0F);
                              var0.method_51448().scale(0.8F, 0.8F);
                              bowcxqfcmiqxuqqpbbc.bkctflqpmnptkckehdv(var13, () -> var0.method_51445(var10.icon(), -8, -8));
                           } finally {
                              var0.method_51448().popMatrix();
                           }
                        } else {
                           bkctflqpmnptkckehdv(var0, var23 + 14, var14 + var19 / 2, "Enabled".equals(var10.sub()), "Disabled".equals(var10.sub()), var13);
                        }

                        if (var16) {
                           bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
                              var0,
                              var5,
                              bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var5, var10.title(), Math.max(0, var22 - var18 - var20 - 14)),
                              8.0F,
                              var23 + var18,
                              var14 + 3,
                              bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-658948, var13)
                           );
                           bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
                              var0,
                              var5,
                              bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var5, var10.sub(), Math.max(0, var22 - var18 - 8)),
                              8.0F,
                              var23 + var18,
                              var14 + 13,
                              bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-4740688, var13)
                           );
                        } else {
                           bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
                              var0,
                              var5,
                              bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var5, var10.title(), Math.max(0, var22 - var18 - var20 - 14)),
                              8.0F,
                              var23 + var18,
                              var14 + 6,
                              bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-658948, var13)
                           );
                        }

                        bzymntlblsnqldtneim.bkctflqpmnptkckehdv(
                           var0,
                           var5,
                           var17,
                           8.0F,
                           var23 + var22 - 8 - var20,
                           var14 + (var16 ? 3 : 6),
                           bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(-4740688, 0.7F * var13)
                        );
                        int var24 = Math.round((var22 - 20) * Math.max(0.0F, 1.0F - (float)var11 / (float)Math.max(1L, var3)));
                        if (var24 > 0) {
                           bzymntlblsnqldtneim.benumylyzzmtucdkghr(
                              var0,
                              var23 + 10,
                              var14 + var19 - 2,
                              var24,
                              1,
                              0,
                              bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(0xFF000000 | var10.rgb(), 0.42F * var13)
                           );
                        }

                        var8 = befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(var8, var19 + 4, var13);
                     }
                  }
               } finally {
                  var0.method_51448().popMatrix();
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, int var1, int var2, boolean var3, boolean var4, float var5) {
      int var6 = bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var4 ? -4740688 : bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk(), var5);
      bzymntlblsnqldtneim.benumylyzzmtucdkghr(
         var0, var1 - 8, var2 - 8, 16, 16, 8, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var4 ? -10923681 : bxlrbwggitbjmynjyzm.accent(), 0.16F * var5)
      );
      if (var3) {
         benumylyzzmtucdkghr(var0, var1 - 4, var2, 3.0F, 3.0F, var6);
         benumylyzzmtucdkghr(var0, var1 - 1, var2 + 3, 6.0F, -6.0F, var6);
      } else if (var4) {
         benumylyzzmtucdkghr(var0, var1 - 3, var2 - 3, 6.0F, 6.0F, var6);
         benumylyzzmtucdkghr(var0, var1 - 3, var2 + 3, 6.0F, -6.0F, var6);
      } else {
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var0, var1 - 1, var2 - 1, 2, 6, 1, var6);
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var0, var1 - 1, var2 - 5, 2, 2, 1, var6);
      }
   }

   private static void benumylyzzmtucdkghr(class_332 var0, float var1, float var2, float var3, float var4, int var5) {
      var0.method_51448().pushMatrix();

      try {
         var0.method_51448().translate(var1, var2);
         var0.method_51448().rotate((float)Math.atan2(var4, var3));
         bzymntlblsnqldtneim.benumylyzzmtucdkghr(var0, 0, -1, Math.max(1, Math.round((float)Math.hypot(var3, var4))), 2, 1, var5);
      } finally {
         var0.method_51448().popMatrix();
      }
   }

   private record bkctflqpmnptkckehdv(long time, String title, String sub, int rgb, class_1799 icon, Object owner) {
   }
}
