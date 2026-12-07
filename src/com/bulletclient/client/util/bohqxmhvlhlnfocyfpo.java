package com.bulletclient.client.util;

public final class bohqxmhvlhlnfocyfpo {
   public static bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv bxdqzobyltkxlokvcvp(boolean var0, boolean var1) {
      return var0 && !var1 ? bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.WAIT : bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.NATIVE;
   }

   private bohqxmhvlhlnfocyfpo() {
   }

   public static bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, Boolean var3) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, false);
   }

   public static bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(boolean var0, boolean var1, boolean var2, Boolean var3, boolean var4) {
      if (var1 || !var0) {
         return bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.NATIVE;
      } else if (!bduerghvnfxovuowvek(true, var4) && var2) {
         return var3 == null
            ? bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.PROBE
            : (var3 ? bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.SCOPED : bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.WAIT);
      } else {
         return bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.WAIT;
      }
   }

   public static boolean bduerghvnfxovuowvek(boolean var0, boolean var1) {
      return var0 && var1;
   }

   public static bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv benumylyzzmtucdkghr(boolean var0, boolean var1, boolean var2, Boolean var3) {
      if (var0 && var1 && var2) {
         return var3 == null
            ? bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.PROBE
            : (var3 ? bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.SCOPED : bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.NATIVE);
      } else {
         return bohqxmhvlhlnfocyfpo.bkctflqpmnptkckehdv.NATIVE;
      }
   }

   public static boolean bzolbsywmzgaajpixvz(String var0) {
      return byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "AutoMace")
         || byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "Auto Mace")
         || byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "MaceDTap")
         || byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "AttributeSwap")
         || byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "AutoCrystal")
         || byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(var0, "CrystalAura");
   }

   public static boolean bkctflqpmnptkckehdv(
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var0,
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1,
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2,
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3,
      Object var4,
      Object var5,
      Object var6,
      double var7,
      double var9,
      double var11,
      double var13,
      Object var15,
      Object var16,
      boolean var17
   ) {
      return var17
         && var2 != null
         && var3 != null
         && var2.connection() == var4
         && var3.connection() == var4
         && var2.epoch() > 0L
         && var2.epoch() == var3.epoch()
         && var2.admittedAttackSerial() == var3.admittedAttackSerial()
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(var0, var4, var5, var6, var7, var9, var11, var13)
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(var0, var1, var15, var16);
   }

   public static enum bkctflqpmnptkckehdv {
      NATIVE,
      WAIT,
      PROBE,
      SCOPED;
   }
}
