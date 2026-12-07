package com.bulletclient.client.compat.anubis.support;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_640;
import net.minecraft.class_742;
import org.joml.Matrix3x2f;

public final class brtrqdjaojhkiehriqq {
   private static final ThreadLocal<class_332> bduixqxhqwyqnnluftg = new ThreadLocal();
   private static final LinkedHashMap<Integer, class_2960> birifopkrwahjqtmbqy = new LinkedHashMap();
   private static final Map<class_2960, Integer> bboqtaurjledlgftyad = new LinkedHashMap();
   private static final Map<UUID, class_2960> bedhyilepocvdtbvvkp = new LinkedHashMap();
   private static int bpqqekgcizmwugbjhgx = 1;
   private static long bmeloikkjylijnazkbh;
   private static float bmurecbhdfnchnhouej = 0.016666668F;

   private brtrqdjaojhkiehriqq() {
   }

   public static void bzkstwxwvmfnbzwwxya(Object var0) {
      if (var0 instanceof class_332 var1) {
         if (bduixqxhqwyqnnluftg.get() != null) {
            throw new IllegalStateException("Native GUI frame is already active");
         } else {
            long var2 = System.nanoTime();
            if (bmeloikkjylijnazkbh != 0L && var2 > bmeloikkjylijnazkbh) {
               bmurecbhdfnchnhouej = (float)(var2 - bmeloikkjylijnazkbh) / 1.0E9F;
            }

            bmeloikkjylijnazkbh = var2;
            bduixqxhqwyqnnluftg.set(var1);

            try {
               com.bulletclient.client.compat.anubis.gui.bsxubcxqdnuuobulofm.bxqegnymqbwnrqvpjqo();
            } catch (Error | RuntimeException var5) {
               bduixqxhqwyqnnluftg.remove();
               throw var5;
            }
         }
      } else {
         throw new IllegalArgumentException("Wrong native GUI frame type");
      }
   }

   public static void bgouqhcggbvykbsyhaa() {
      bduixqxhqwyqnnluftg.remove();
   }

   public static boolean active() {
      return bduixqxhqwyqnnluftg.get() != null;
   }

   public static synchronized void btewvctgzwuxdhjclwb() {
      bduixqxhqwyqnnluftg.remove();
      birifopkrwahjqtmbqy.clear();
      bboqtaurjledlgftyad.clear();
      bedhyilepocvdtbvvkp.clear();
      bmeloikkjylijnazkbh = 0L;
      bmurecbhdfnchnhouej = 0.016666668F;
   }

   public static float btbwiqazehzzdrdmufi() {
      return bmurecbhdfnchnhouej;
   }

   public static float width() {
      return class_310.method_1551().method_22683().method_4486();
   }

   public static float height() {
      return class_310.method_1551().method_22683().method_4502();
   }

   public static int argb(int var0) {
      return var0 & -16711936 | var0 >>> 16 & 0xFF | (var0 & 0xFF) << 16;
   }

   private static class_327 bdyoawrbljahdmcyqqi(float var0) {
      return bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(Math.max(1, Math.round(var0)), class_310.method_1551().field_1772);
   }

   public static float bkctflqpmnptkckehdv(String var0, float var1) {
      return bdyoawrbljahdmcyqqi(var1).method_1727(var0 == null ? "" : var0);
   }

   public static void bkctflqpmnptkckehdv(float var0, float var1, int var2, String var3, float var4) {
      class_332 var5 = (class_332)bduixqxhqwyqnnluftg.get();
      if (var5 != null && var3 != null && !var3.isEmpty() && Float.isFinite(var0) && Float.isFinite(var1)) {
         var5.method_51448().pushMatrix();

         try {
            var5.method_51448().translate(var0, var1);
            bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var5, bdyoawrbljahdmcyqqi(var4), var3, 0, 0, argb(var2));
         } finally {
            var5.method_51448().popMatrix();
         }
      }
   }

   public static void bkctflqpmnptkckehdv(float var0, float var1, float var2, float var3, int var4, float var5, boolean var6, float var7) {
      class_332 var8 = (class_332)bduixqxhqwyqnnluftg.get();
      if (var8 != null && bgwhwihbukxgcmfkmlw(var0, var1, var2, var3)) {
         int var9 = Math.round(Math.min(var0, var2));
         int var10 = Math.round(Math.min(var1, var3));
         int var11 = Math.max(0, Math.round(Math.abs(var2 - var0)));
         int var12 = Math.max(0, Math.round(Math.abs(var3 - var1)));
         if (var6) {
            bdluwaykotlusfilabl.benumylyzzmtucdkghr(var8, var9, var10, var11, var12, Math.max(0, Math.round(var5)), argb(var4));
         } else {
            for (int var13 = 0; var13 < Math.max(1, (int)Math.ceil(var7)); var13++) {
               bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(
                  var8,
                  var9 + var13,
                  var10 + var13,
                  Math.max(0, var11 - var13 * 2),
                  Math.max(0, var12 - var13 * 2),
                  Math.max(0, Math.round(var5) - var13),
                  argb(var4)
               );
            }
         }
      }
   }

   public static void bvvjsfohvxmiundfxqx(float var0, float var1, float var2, float var3, int var4, float var5) {
      if (bgwhwihbukxgcmfkmlw(var0, var1, var2, var3, var5) && !(var5 <= 0.0F)) {
         double var6 = Math.hypot(var2 - var0, var3 - var1);
         if (!(var6 < 1.0E-4)) {
            float var8 = (float)((var3 - var1) / var6 * var5 * 0.5);
            float var9 = (float)(-(var2 - var0) / var6 * var5 * 0.5);
            bkctflqpmnptkckehdv(new float[]{var0 + var8, var1 + var9, var2 + var8, var3 + var9, var2 - var8, var3 - var9, var0 - var8, var1 - var9}, var4);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(float[] var0, int var1) {
      class_332 var2 = (class_332)bduixqxhqwyqnnluftg.get();
      if (var2 != null && var0.length == 8 && bgwhwihbukxgcmfkmlw(var0)) {
         var2.field_59826
            .method_70919(
               new bqvfnbleutdmpguxhqn(
                  class_10799.field_56879,
                  class_11231.method_70899(),
                  new Matrix3x2f(var2.method_51448()),
                  var0,
                  new float[8],
                  argb(var1),
                  false,
                  var2.field_44659.method_70863()
               )
            );
      }
   }

   public static void bkctflqpmnptkckehdv(float[] var0, int[] var1) {
      class_332 var2 = (class_332)bduixqxhqwyqnnluftg.get();
      if (var2 != null && var0.length == 8 && var1.length == 4 && bgwhwihbukxgcmfkmlw(var0)) {
         int[] var3 = new int[]{argb(var1[0]), argb(var1[1]), argb(var1[2]), argb(var1[3])};
         var2.field_59826
            .method_70919(
               new bqvfnbleutdmpguxhqn(
                  class_10799.field_56879,
                  class_11231.method_70899(),
                  new Matrix3x2f(var2.method_51448()),
                  var0,
                  new float[8],
                  var3,
                  false,
                  var2.field_44659.method_70863()
               )
            );
      }
   }

   public static synchronized int benumylyzzmtucdkghr(class_2960 var0) {
      Integer var1 = (Integer)bboqtaurjledlgftyad.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         if (birifopkrwahjqtmbqy.size() >= 256) {
            Integer var2 = (Integer)birifopkrwahjqtmbqy.keySet().iterator().next();
            class_2960 var3 = (class_2960)birifopkrwahjqtmbqy.remove(var2);
            bboqtaurjledlgftyad.remove(var3);
         }

         if (bpqqekgcizmwugbjhgx == Integer.MAX_VALUE) {
            bpqqekgcizmwugbjhgx = 1;
         }

         while (birifopkrwahjqtmbqy.containsKey(bpqqekgcizmwugbjhgx)) {
            bpqqekgcizmwugbjhgx++;
         }

         int var4 = bpqqekgcizmwugbjhgx++;
         birifopkrwahjqtmbqy.put(var4, var0);
         bboqtaurjledlgftyad.put(var0, var4);
         return var4;
      }
   }

   public static synchronized int benumylyzzmtucdkghr(UUID var0, boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 != null && !var1 && var2.field_1687 != null && var2.field_1687.method_18470(var0) instanceof class_742 var7) {
         class_2960 var5 = var7.method_52814().comp_1626().comp_3627();
         bkctflqpmnptkckehdv(var0, var5);
         return benumylyzzmtucdkghr(var5);
      } else {
         if (var0 != null && !var1 && var2.method_1562() != null) {
            class_640 var6 = var2.method_1562().method_2871(var0);
            if (var6 != null) {
               class_2960 var4 = var6.method_52810().comp_1626().comp_3627();
               bkctflqpmnptkckehdv(var0, var4);
               return benumylyzzmtucdkghr(var4);
            }
         }

         return !var1 && bedhyilepocvdtbvvkp.containsKey(var0)
            ? benumylyzzmtucdkghr((class_2960)bedhyilepocvdtbvvkp.get(var0))
            : benumylyzzmtucdkghr(var0 == null ? class_1068.method_4649() : class_1068.method_4648(var0).comp_1626().comp_3627());
      }
   }

   private static void bkctflqpmnptkckehdv(UUID var0, class_2960 var1) {
      if (!bedhyilepocvdtbvvkp.containsKey(var0) && bedhyilepocvdtbvvkp.size() >= 256) {
         bedhyilepocvdtbvvkp.remove(bedhyilepocvdtbvvkp.keySet().iterator().next());
      }

      bedhyilepocvdtbvvkp.put(var0, var1);
   }

   public static void bkctflqpmnptkckehdv(long var0, float[] var2, float[] var3, int var4) {
      class_332 var5 = (class_332)bduixqxhqwyqnnluftg.get();
      if (var5 != null && var2.length == 8 && var3.length == 8 && bgwhwihbukxgcmfkmlw(var2) && bgwhwihbukxgcmfkmlw(var3)) {
         class_2960 var6;
         synchronized (brtrqdjaojhkiehriqq.class) {
            var6 = (class_2960)birifopkrwahjqtmbqy.get((int)var0);
         }

         if (var6 != null) {
            class_1044 var10 = class_310.method_1551().method_1531().method_4619(var6);
            if (var10.method_71659() != null && var10.method_75484() != null) {
               var5.field_59826
                  .method_70919(
                     new bqvfnbleutdmpguxhqn(
                        class_10799.field_56883,
                        class_11231.method_70900(var10.method_71659(), var10.method_75484()),
                        new Matrix3x2f(var5.method_51448()),
                        var2,
                        var3,
                        argb(var4),
                        true,
                        var5.field_44659.method_70863()
                     )
                  );
            }
         }
      }
   }

   private static boolean bgwhwihbukxgcmfkmlw(float... var0) {
      for (float var4 : var0) {
         if (!Float.isFinite(var4) || Math.abs(var4) > 1000000.0F) {
            return false;
         }
      }

      return true;
   }
}
