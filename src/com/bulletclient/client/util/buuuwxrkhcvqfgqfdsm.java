package com.bulletclient.client.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Properties;

public final class buuuwxrkhcvqfgqfdsm {
   private buuuwxrkhcvqfgqfdsm() {
   }

   public static String bjihiaqmruypcxsgtcj() {
      return buuuwxrkhcvqfgqfdsm.bkctflqpmnptkckehdv.bsterfkecotxaekjdmr;
   }

   public static boolean bqnvbbhbajjolugjfmr(String var0) {
      return bjihiaqmruypcxsgtcj().equals(var0);
   }

   public static Path bxdqzobyltkxlokvcvp(Path var0) {
      return benumylyzzmtucdkghr(var0, bjihiaqmruypcxsgtcj());
   }

   static Path benumylyzzmtucdkghr(Path var0, String var1) {
      String var2 = bfbtcioyyxfaftizqqf(var1);
      return "26.1.2".equals(var2) ? var0 : var0.resolve("versions").resolve(var2);
   }

   static String bfxqezogxjgsojjjzvw(InputStream var0) {
      if (var0 == null) {
         throw new IllegalStateException("Missing artifact target metadata");
      } else {
         try {
            InputStream var1 = var0;

            String var3;
            try {
               Properties var2 = new Properties();
               var2.load(var0);
               var3 = bfbtcioyyxfaftizqqf(var2.getProperty("minecraft"));
            } catch (Throwable var5) {
               if (var0 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (var0 != null) {
               var0.close();
            }

            return var3;
         } catch (IOException var6) {
            throw new IllegalStateException("Unreadable artifact target metadata", var6);
         }
      }
   }

   private static String bfbtcioyyxfaftizqqf(String var0) {
      if (!"26.1.2".equals(var0) && !"1.21.11".equals(var0)) {
         throw new IllegalStateException("Unsupported artifact Minecraft target");
      } else {
         return var0;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      private static final String bsterfkecotxaekjdmr = buuuwxrkhcvqfgqfdsm.bfxqezogxjgsojjjzvw(
         buuuwxrkhcvqfgqfdsm.class.getResourceAsStream("/bullet-build-target.properties")
      );
   }
}
