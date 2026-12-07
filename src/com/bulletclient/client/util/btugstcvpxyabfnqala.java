package com.bulletclient.client.util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class btugstcvpxyabfnqala {
   private static final boolean bbxihvikfnsprnxsaks = Boolean.getBoolean("bullet.devReload");
   private static final btugstcvpxyabfnqala bxscxbxzrbpsrzujuwe = new btugstcvpxyabfnqala();
   private final long bantgflxumdznlkwbwn = System.currentTimeMillis();
   private final long bltkqhvaotyitozvjnj = ProcessHandle.current().pid();
   private int bujdxdzcbjmbjqnopdv;
   private int bdavepjugtmppdfatzy;
   private static volatile String byqbuystrsspvcdiubk;

   public static void bryrhwnrjyciyljqfqb(String var0) {
      byqbuystrsspvcdiubk = var0;
   }

   private btugstcvpxyabfnqala() {
   }

   public static btugstcvpxyabfnqala bwyafmkqrjomtitjrwa() {
      return bxscxbxzrbpsrzujuwe;
   }

   public static void bhqlegnsmdmcsitwauk() {
      if (bbxihvikfnsprnxsaks) {
         bxscxbxzrbpsrzujuwe.tick();
      }
   }

   private void tick() {
      this.bujdxdzcbjmbjqnopdv++;
      if (this.bujdxdzcbjmbjqnopdv % 100 == 0) {
         String var1 = "[probe] " + this.bduprucwfvpcjeshyfe();
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo(var1);
         this.bajokeoqjahhbsxurqe(var1);
      }
   }

   private void bajokeoqjahhbsxurqe(String var1) {
      try {
         Files.writeString(Path.of("..", ".dev-probe.out"), var1 + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
      } catch (Exception var3) {
      }
   }

   private String bduprucwfvpcjeshyfe() {
      long var1 = (System.currentTimeMillis() - this.bantgflxumdznlkwbwn) / 1000L;
      this.bdavepjugtmppdfatzy++;
      return "pid="
         + this.bltkqhvaotyitozvjnj
         + " ticks="
         + this.bujdxdzcbjmbjqnopdv
         + " alive="
         + var1
         + "s "
         + this.bkbhhoenfinjdyfxazy()
         + " reports="
         + this.bdavepjugtmppdfatzy
         + " mixin="
         + (byqbuystrsspvcdiubk == null ? "-" : byqbuystrsspvcdiubk)
         + " "
         + this.bulnmtemuaoxgotytea();
   }

   private String bkbhhoenfinjdyfxazy() {
      return "[added-method ok]";
   }

   private String bulnmtemuaoxgotytea() {
      try {
         com.bulletclient.client.module.bsxubcxqdnuuobulofm var1 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj;
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = var1.bxdxhihvtwqgjhczqsu("FullBright");
         if (var2 == null) {
            return "modules=?";
         } else {
            String var3 = "?";

            for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var5 : var2.brunfjlqjtmxsooqzzx()) {
               if (var5.bbmhjtpwzmcvrguvfwy().equals("Anti Darkness")) {
                  com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var6 = (com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw)var5;
                  var3 = String.valueOf(var6.bmwcsftxhkayxvxszyk());
               }
            }

            return "modules="
               + var1.bzcgqmklwfcuxwwhrfq().size()
               + " fbSettings="
               + var2.brunfjlqjtmxsooqzzx().size()
               + " antiDarkness="
               + var3
               + " ghostProviders="
               + com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan.bfpnkqqyjwpoobfuafa.size();
         }
      } catch (Throwable var7) {
         return "modules=err:" + var7.getClass().getSimpleName();
      }
   }
}
