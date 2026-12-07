package com.bulletclient.client.util;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public final class byrvqokxuminwmkfmqs {
   private static final Logger bjngxskpboomunrvguc = LogUtils.getLogger();
   private String brxuldxjbplwjamypdr;
   private String bwixsejrxlyrlppxfvs;
   private String bmaqyrumdwtsebocqyk;
   private String baosyvuocefikgkmnje;
   private String bxvrghszceievlhrloo;
   private boolean bdktnjumfehjcvzgprd;

   public void bobwzwehhhdsnmvhjhg() {
      this.brxuldxjbplwjamypdr = this.bwixsejrxlyrlppxfvs = this.bmaqyrumdwtsebocqyk = this.baosyvuocefikgkmnje = this.bxvrghszceievlhrloo = null;
      this.bdktnjumfehjcvzgprd = false;
   }

   public void bhycbvmsjclzqlyrmmk() {
      this.brxuldxjbplwjamypdr = null;
   }

   public boolean bxjghkznnnepmfnhrcp(String var1) {
      this.brxuldxjbplwjamypdr = var1;
      return false;
   }

   public void befdkyxdvwlsgqbwruu(String var1, String var2) {
      if (this.bwixsejrxlyrlppxfvs == null) {
         this.bwixsejrxlyrlppxfvs = this.brxuldxjbplwjamypdr == null ? "unknown" : this.brxuldxjbplwjamypdr;
         this.bmaqyrumdwtsebocqyk = var1;
         this.baosyvuocefikgkmnje = var2;
      }
   }

   public void bnjcsecaoskfwygvasg(String var1) {
      this.bxvrghszceievlhrloo = var1;
   }

   public String bkctflqpmnptkckehdv(String var1, String var2, String var3, String var4, boolean var5) {
      if (var2.equals("Manual action") || var2.equals("Cancelled") || var2.equals("Hotbar changed")) {
         return var2;
      } else if (this.bwixsejrxlyrlppxfvs == null && this.bxvrghszceievlhrloo == null) {
         return var2;
      } else {
         if (!this.bdktnjumfehjcvzgprd) {
            this.bdktnjumfehjcvzgprd = true;
            bjngxskpboomunrvguc.warn(
               "[{}] placement failure: {}; stage={}; firstCheck={}; firstStage={}; first={}; railUse={}; current={}",
               new Object[]{var1, var2, var3, this.bwixsejrxlyrlppxfvs, this.bmaqyrumdwtsebocqyk, this.baosyvuocefikgkmnje, this.bxvrghszceievlhrloo, var4}
            );
         }

         return var5
            ? var2
               + " ["
               + (this.bmaqyrumdwtsebocqyk == null ? var3 : this.bmaqyrumdwtsebocqyk)
               + "/"
               + (this.bwixsejrxlyrlppxfvs == null ? "native-rail" : this.bwixsejrxlyrlppxfvs)
               + "]"
            : var2;
      }
   }
}
