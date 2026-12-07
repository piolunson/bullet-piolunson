package com.bulletclient.client.util;

import java.lang.ref.WeakReference;
import net.minecraft.class_2338;
import net.minecraft.class_2350;

public final class bqkvuckocjzmvbdmkxp {
   private WeakReference<Object> bireccgxgqihaupcjsc = new WeakReference(null);
   private WeakReference<Object> beefrocldcposijvmzv = new WeakReference(null);
   private WeakReference<Object> blbiaamftpwyybouwzj = new WeakReference(null);
   private long bympmmfejkiupmgcybq;
   private Object bqvascearuqphjubpjq;
   private Object item;
   private class_2338 block;
   private class_2350 face;

   private void benumylyzzmtucdkghr(Object var1, Object var2, long var3) {
      this.bireccgxgqihaupcjsc = new WeakReference(var1);
      this.beefrocldcposijvmzv = new WeakReference(var2);
      this.bympmmfejkiupmgcybq = var3;
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, long var3, Object var5) {
      this.benumylyzzmtucdkghr(var1, var2, var3);
      this.blbiaamftpwyybouwzj = new WeakReference(var5);
      this.block = null;
      this.bqvascearuqphjubpjq = this.item = null;
      this.face = null;
   }

   public void bkctflqpmnptkckehdv(Object var1, Object var2, long var3, Object var5, class_2338 var6, class_2350 var7, Object var8) {
      this.benumylyzzmtucdkghr(var1, var2, var3);
      this.blbiaamftpwyybouwzj = new WeakReference(null);
      this.bqvascearuqphjubpjq = var5;
      this.block = var6;
      this.face = var7;
      this.item = var8;
   }

   private boolean bfxqezogxjgsojjjzvw(Object var1, Object var2, long var3) {
      return var1 != null
         && var2 != null
         && var3 > 0L
         && this.bireccgxgqihaupcjsc.get() == var1
         && this.beefrocldcposijvmzv.get() == var2
         && this.bympmmfejkiupmgcybq == var3;
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, long var3, Object var5) {
      return var5 != null && this.bfxqezogxjgsojjjzvw(var1, var2, var3) && this.blbiaamftpwyybouwzj.get() == var5;
   }

   public boolean benumylyzzmtucdkghr(Object var1, Object var2, long var3, Object var5, class_2338 var6, class_2350 var7, Object var8) {
      return this.block != null
         && this.bfxqezogxjgsojjjzvw(var1, var2, var3)
         && this.bqvascearuqphjubpjq == var5
         && this.item == var8
         && this.block.equals(var6)
         && this.face == var7;
   }
}
