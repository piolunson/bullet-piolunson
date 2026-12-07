package com.bulletclient.client.util;

import com.bulletclient.client.Client;
import com.bulletclient.client.config.ConfigManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.minecraft.class_310;

public final class bemadpbezbjpanvlflj {
   private static Path bllgmsqjcqbgygthyun;
   private static long bzdyoizxtiuftvumeds;

   private bemadpbezbjpanvlflj() {
   }

   public static void btpkmxecjrciiqegmmu() {
      if (Boolean.getBoolean("bullet.devReload")) {
         String var0 = System.getProperty("bullet.devReload.marker");
         if (var0 != null && !var0.isBlank()) {
            bllgmsqjcqbgygthyun = Path.of(var0);
            bzdyoizxtiuftvumeds = bzjilivfzdlsvvufuma();
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] dev reload armed on " + bllgmsqjcqbgygthyun);
         }
      }
   }

   public static void bhxmlxuulisaowrfxac() {
      if (bllgmsqjcqbgygthyun != null) {
         long var0 = bzjilivfzdlsvvufuma();
         if (var0 != 0L && var0 != bzdyoizxtiuftvumeds) {
            bzdyoizxtiuftvumeds = var0;
            bzfjpwjdktpbkrnrshf();
         }
      }
   }

   private static void bzfjpwjdktpbkrnrshf() {
      try {
         class_310 var0 = class_310.method_1551();
         if (var0.field_1755 instanceof com.bulletclient.client.ui.bqvfnbleutdmpguxhqn) {
            var0.method_1507(null);
         }

         ConfigManager.save();
         com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.btktsyzjpevueiiqpxe(Client::registerModules);
         ConfigManager.basqxdqdlvrszfjmgxh();
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo(
            "[Bullet Client] dev reload: rebuilt "
               + com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bzcgqmklwfcuxwwhrfq().size()
               + " modules"
         );
      } catch (Throwable var1) {
         bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet Client] dev reload FAILED: " + var1);
      }
   }

   private static long bzjilivfzdlsvvufuma() {
      try {
         return Files.exists(bllgmsqjcqbgygthyun, new LinkOption[0]) ? Files.getLastModifiedTime(bllgmsqjcqbgygthyun).toMillis() : 0L;
      } catch (IOException var1) {
         return 0L;
      }
   }
}
