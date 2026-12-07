package com.bulletclient.client.ui;

import com.bulletclient.client.config.ConfigManager;
import net.minecraft.class_327;
import net.minecraft.class_332;

public final class bzasaihdbjxonxhsoky {
   private static final String bssfgzjfgkbzawibnrw = "Change layout";
   private static final int bjsntbolueenizxaffk = 24;
   private static final int bvcvgdbzhmioholvpaz = 10;
   private static final int boogvrdnjlhlpiyjimq = 12;
   private static final int bpoznjelckmhfgpqpwp = 7;
   private static final int brpfdfujpqvmzurhfmv = 16;
   private static float bgwjataefewschgogad;
   private static final int bbqgaidqjxpgnadhugf = 62;
   private static float bzouxpfaziutvjvxehh;

   private bzasaihdbjxonxhsoky() {
   }

   public static String boysotszsoumjsaqsum() {
      com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0 = btynwvdoqrwnguipxcf();
      return var0 == null ? "Window" : var0.bqmoksrgifveidabijh.bftnhtyrririhlmzfns();
   }

   public static boolean bemxolhdoavlujoqnor() {
      return "Window".equals(boysotszsoumjsaqsum());
   }

   public static int bqvfnbleutdmpguxhqn(class_327 var0) {
      return 40 + var0.method_1727("Change layout") + 10 + bhchzcpptyvoksmewkr(var0) + 8 + 4;
   }

   public static int height() {
      return 24;
   }

   public static int x() {
      return 8;
   }

   public static int y(int var0) {
      return Math.max(0, var0 - 8 - 24);
   }

   public static void bsxubcxqdnuuobulofm(class_332 var0, class_327 var1, int var2, int var3, int var4) {
      benumylyzzmtucdkghr(var0, var1, var2, var3, var4, false);
   }

   public static void benumylyzzmtucdkghr(class_332 var0, class_327 var1, int var2, int var3, int var4, boolean var5) {
      if (var2 >= 40) {
         int var6 = x();
         int var7 = y(var2);
         int var8 = bqvfnbleutdmpguxhqn(var1);
         bgwhwihbukxgcmfkmlw(var0, var1, var2, var3, var4);
         boolean var9 = benumylyzzmtucdkghr(var3, var4, var2, var1);
         bgwjataefewschgogad = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(bgwjataefewschgogad, var9 ? 1.0F : 0.0F, 300.0F);
         int var10 = bxlrbwggitbjmynjyzm.accent();
         if (var5) {
            int var11 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(
               bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, bxlrbwggitbjmynjyzm.baudwcsmrlbdwdxzaec, bgwjataefewschgogad * 0.65F
            );
            bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var6, var7, var8, 24, 9, var11, var11, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
         } else {
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(var0, var6, var7 + 2, var8, 24, 7, 1140850688);
            bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
               var0,
               var6,
               var7,
               var8,
               24,
               7,
               bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(
                  bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, bxlrbwggitbjmynjyzm.baudwcsmrlbdwdxzaec, bgwjataefewschgogad * 0.65F
               ),
               bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(352321535, bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var10, 0.75F), bgwjataefewschgogad)
            );
         }

         int var19 = bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var7, 24);
         bdibcdiylgblhqvgqrd.bkctflqpmnptkckehdv(
            var0,
            var6 + 10,
            var7 + 6,
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, var10, bgwjataefewschgogad),
            bemxolhdoavlujoqnor()
         );
         int var12 = var6 + 10 + 12 + 8;
         bvkwmhzeisgjkjysjrl.brtrqdjaojhkiehriqq(var0, var1, "Change layout", var12, var19, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
         int var13 = var12 + var1.method_1727("Change layout") + 10;
         int var14 = var7 + 4;
         int var15 = bhchzcpptyvoksmewkr(var1);
         if (var5) {
            int var16 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.baudwcsmrlbdwdxzaec, var10, 0.08F + bgwjataefewschgogad * 0.08F);
            bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var13, var14, var15, 16, 5, var16, var16, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
         } else {
            bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(
               var0,
               var13,
               var14,
               var15,
               16,
               4,
               bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.baudwcsmrlbdwdxzaec, var10, 0.08F + bgwjataefewschgogad * 0.08F),
               bxlrbwggitbjmynjyzm.bkctflqpmnptkckehdv(var10, 0.2F + bgwjataefewschgogad * 0.2F)
            );
         }

         bvkwmhzeisgjkjysjrl.brtrqdjaojhkiehriqq(
            var0,
            var1,
            boysotszsoumjsaqsum(),
            var13 + 6,
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var14, 16),
            bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc, bgwjataefewschgogad)
         );
         int var20 = var13 + var15 + 8;
         int var17 = var7 + 12;
         int var18 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, var10, bgwjataefewschgogad);
         bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var0, var20, var17 - 3, var20 + 3, var17, var18);
         bdibcdiylgblhqvgqrd.bfxqezogxjgsojjjzvw(var0, var20 + 3, var17, var20, var17 + 3, var18);
      }
   }

   private static int bvgzgwrclrwtmyyzdmz(class_327 var0) {
      return x() + bqvfnbleutdmpguxhqn(var0) + 8;
   }

   static int bssjifcbliuubueddkh(class_327 var0) {
      return bvgzgwrclrwtmyyzdmz(var0) + 62;
   }

   public static boolean bkctflqpmnptkckehdv(int var0, int var1, int var2, class_327 var3) {
      return var2 >= 40 && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, bvgzgwrclrwtmyyzdmz(var3), y(var2), 62, 24);
   }

   private static void bgwhwihbukxgcmfkmlw(class_332 var0, class_327 var1, int var2, int var3, int var4) {
      int var5 = bvgzgwrclrwtmyyzdmz(var1);
      int var6 = y(var2);
      bzouxpfaziutvjvxehh = bxlrbwggitbjmynjyzm.bvgzgwrclrwtmyyzdmz(bzouxpfaziutvjvxehh, bkctflqpmnptkckehdv(var3, var4, var2, var1) ? 1.0F : 0.0F, 300.0F);
      int var7 = bxlrbwggitbjmynjyzm.bfxqezogxjgsojjjzvw(
         bxlrbwggitbjmynjyzm.bfakpgovapafljhfemt, bxlrbwggitbjmynjyzm.baudwcsmrlbdwdxzaec, bzouxpfaziutvjvxehh * 0.65F
      );
      bzmjafghqhyoewxwcdt.bkctflqpmnptkckehdv(var0, var5, var6, 62, 24, 7, var7, bvkwmhzeisgjkjysjrl.bgjhoigqladbdbpwxzc());
      bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(var0, "layout", var5 + 9, var6 + 6, 12, bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk());
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var0, var1, "HUD", var5 + 28, var6 + 8, bxlrbwggitbjmynjyzm.boyuiwclmxwlsvdkffc);
   }

   public static boolean benumylyzzmtucdkghr(int var0, int var1, int var2, class_327 var3) {
      return var2 >= 40 && bdluwaykotlusfilabl.bkctflqpmnptkckehdv(var0, var1, x(), y(var2), bqvfnbleutdmpguxhqn(var3), 24);
   }

   public static void bedesezgmlntnrpnxzb() {
      com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var0 = btynwvdoqrwnguipxcf();
      if (var0 != null) {
         bmwotcneisoiblmrzis.tick();
         var0.bqmoksrgifveidabijh.bttayomqqdisfawluxa();
         ConfigManager.save();
         com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.banellfasrjjeedahaa();
      }
   }

   private static int bhchzcpptyvoksmewkr(class_327 var0) {
      return var0.method_1727(boysotszsoumjsaqsum()) + 12;
   }

   private static com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx btynwvdoqrwnguipxcf() {
      return com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bxdxhihvtwqgjhczqsu("ClickGUI") instanceof com.bulletclient.client.module.modules.misc.bvvjsfohvxmiundfxqx var1
         ? var1
         : null;
   }
}
