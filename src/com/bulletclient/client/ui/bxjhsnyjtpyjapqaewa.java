package com.bulletclient.client.ui;

import com.bulletclient.client.util.bwhsbkrnhljcyroyqlx;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import net.minecraft.class_437;

final class bxjhsnyjtpyjapqaewa {
   private static final Set<String> bysezbjqrzolxsovflf = new HashSet();
   private static final List<String> bvdcgmnfnkprfeyqgvr = new ArrayList();

   private bxjhsnyjtpyjapqaewa() {
   }

   static void bkctflqpmnptkckehdv(String var0, class_437 var1, bwhsbkrnhljcyroyqlx var2) {
      if (bysezbjqrzolxsovflf.size() < 12 && bysezbjqrzolxsovflf.add(var0)) {
         try {
            class_310 var3 = class_310.method_1551();
            String var4 = var1 == null ? "null" : var1.getClass().getName();
            String var5 = var1 == null ? "0x0" : var1.field_22789 + "x" + var1.field_22790;
            bvdcgmnfnkprfeyqgvr.add(
               var0
                  + " screen="
                  + var4
                  + " size="
                  + var5
                  + " ready="
                  + var3.method_53466()
                  + " overlay="
                  + (var3.method_18506() != null)
                  + " "
                  + var2.bdlydnnwswcginrljsp(var1)
            );
            Path var6 = FabricLoader.getInstance().getConfigDir().resolve("bclient");
            Files.createDirectories(var6);
            Files.write(var6.resolve("startup-entrance-state.txt"), bvdcgmnfnkprfeyqgvr, StandardCharsets.UTF_8);
         } catch (Exception var7) {
         }
      }
   }
}
