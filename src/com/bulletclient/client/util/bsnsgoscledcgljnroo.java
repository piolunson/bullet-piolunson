package com.bulletclient.client.util;

import com.bulletclient.client.release.SignedReleasePreLaunch;
import com.bulletclient.client.release.TrustedReleaseCrypto;
import com.bulletclient.client.release.WindowsArchiveVerification;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.CodeSource;
import java.security.MessageDigest;
import java.util.HexFormat;

public final class bsnsgoscledcgljnroo {
   private bsnsgoscledcgljnroo() {
   }

   public static boolean benumylyzzmtucdkghr(String var0, String var1, String var2) {
      if (buuuwxrkhcvqfgqfdsm.bqnvbbhbajjolugjfmr(var1) && var0 != null) {
         try {
            CodeSource var3 = bsnsgoscledcgljnroo.class.getProtectionDomain().getCodeSource();
            if (var3 != null && "file".equals(var3.getLocation().getProtocol())) {
               Path var4 = Path.of(var3.getLocation().toURI());
               return Files.isDirectory(var4, new LinkOption[0])
                  ? "development".equals(var2) && "development".equals(var0)
                  : var0.matches("[0-9a-f]{64}") && var0.equals(bjbuqboszjjecjhwvtr(var4));
            } else {
               return false;
            }
         } catch (Exception var5) {
            return false;
         }
      } else {
         return false;
      }
   }

   static String bjbuqboszjjecjhwvtr(Path var0) throws Exception {
      byte[] var1 = WindowsArchiveVerification.btewvctgzwuxdhjclwb(var0);
      if (var1 != null) {
         return HexFormat.of().formatHex(var1);
      } else {
         MessageDigest var2 = TrustedReleaseCrypto.sha256();
         InputStream var3 = Files.newInputStream(var0);

         try {
            byte[] var4 = new byte[32768];

            int var5;
            while ((var5 = var3.read(var4)) >= 0) {
               if (var5 > 0) {
                  var2.update(var4, 0, var5);
               }
            }
         } catch (Throwable var7) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         if (var3 != null) {
            var3.close();
         }

         String var8 = HexFormat.of().formatHex(var2.digest());
         SignedReleasePreLaunch.bkctflqpmnptkckehdv(var0, var8);
         return var8;
      }
   }
}
