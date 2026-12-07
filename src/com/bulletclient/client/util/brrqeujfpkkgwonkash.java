package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.List;

public final class brrqeujfpkkgwonkash {
   private final ArrayDeque<String> bjnawsqeoawjzmxncub = new ArrayDeque();
   private final ArrayDeque<String> bwszbovuljczajxvdfz = new ArrayDeque();
   private float yaw = Float.NaN;
   private float pitch = Float.NaN;
   private float brnsyrtfqucqcztuxwo = Float.NaN;
   private float byzzobnkrbbhozowuak = Float.NaN;
   private float bemkekrrjhpzqimyrun = Float.NaN;
   private float banpdtgrzxdendgjnvh = Float.NaN;
   private String bzbvdyavcwqutpynyut = "input=unobserved";

   public void bkctflqpmnptkckehdv(boolean var1, float var2, float var3) {
      if (var1 && Float.isFinite(var2) && Float.isFinite(var3)) {
         this.bemkekrrjhpzqimyrun = this.brnsyrtfqucqcztuxwo;
         this.banpdtgrzxdendgjnvh = this.byzzobnkrbbhozowuak;
         this.brnsyrtfqucqcztuxwo = var2 - this.yaw;
         this.byzzobnkrbbhozowuak = var3 - this.pitch;
         this.yaw = var2;
         this.pitch = var3;
      }
   }

   public void bwsrtfwoupxrakocijp(String var1) {
      this.bzbvdyavcwqutpynyut = bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var1, 190);
      bkctflqpmnptkckehdv(this.bwszbovuljczajxvdfz, this.bzbvdyavcwqutpynyut);
   }

   public void bsxubcxqdnuuobulofm(String var1, String var2, String var3) {
      String var4 = " rawMove="
         + this.yaw
         + ","
         + this.pitch
         + " rawDelta="
         + this.brnsyrtfqucqcztuxwo
         + ","
         + this.byzzobnkrbbhozowuak
         + " priorDelta="
         + this.bemkekrrjhpzqimyrun
         + ","
         + this.banpdtgrzxdendgjnvh;
      bkctflqpmnptkckehdv(
         this.bjnawsqeoawjzmxncub,
         bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(
            bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var1, 180)
               + var4
               + " "
               + bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var3, 220)
               + " "
               + this.bzbvdyavcwqutpynyut
               + " "
               + bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var2, 130),
            730
         )
      );
   }

   public List<String> bczknovkvnazmiycigh() {
      return List.copyOf(this.bjnawsqeoawjzmxncub);
   }

   public List<String> bxfvsutojykcbbsytkx() {
      return List.copyOf(this.bwszbovuljczajxvdfz);
   }

   public void bupjcdexpmkvgzzrtxp() {
      this.bjnawsqeoawjzmxncub.clear();
      this.bwszbovuljczajxvdfz.clear();
      this.bzbvdyavcwqutpynyut = "input=unobserved";
      this.yaw = this.pitch = this.brnsyrtfqucqcztuxwo = this.byzzobnkrbbhozowuak = this.bemkekrrjhpzqimyrun = this.banpdtgrzxdendgjnvh = Float.NaN;
   }

   private static void bkctflqpmnptkckehdv(ArrayDeque<String> var0, String var1) {
      if (var0.size() == 16) {
         var0.removeFirst();
      }

      var0.addLast(var1);
   }
}
