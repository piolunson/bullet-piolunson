package com.bulletclient.client.util;

import com.sun.jna.platform.mac.IOKitUtil;
import com.sun.jna.platform.mac.IOKit.IOService;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Set;

final class byisrsvtgxhvdrxvson {
   private byisrsvtgxhvdrxvson() {
   }

   static String deviceId() throws Exception {
      return switch (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu()) {
         case LINUX -> bgddtomwrcttmcjrsmo();
         case MAC -> bmlpbbgkuotchdxfofx();
         default -> throw new IOException("Desktop Unix identity required");
      };
   }

   static String bvdpwmeksstpuskuqac(String var0, String var1) throws Exception {
      String var2 = var1.trim().toLowerCase(Locale.ROOT).replace("-", "");
      if (var2.matches("[0-9a-f]{32}") && !var2.equals("0".repeat(32)) && !var2.equals("f".repeat(32))) {
         byte[] var3 = MessageDigest.getInstance("SHA-256").digest(("bullet-device|" + var0 + "-v1|" + var2).getBytes(StandardCharsets.US_ASCII));
         return HexFormat.of().formatHex(var3, 0, 16);
      } else {
         throw new IOException("Machine identity unavailable");
      }
   }

   private static String bgddtomwrcttmcjrsmo() throws Exception {
      for (String var3 : new String[]{"/etc/machine-id", "/var/lib/dbus/machine-id"}) {
         Path var4 = Path.of(var3);

         try {
            if (Files.isRegularFile(var4, new LinkOption[0]) && Files.size(var4) <= 128L) {
               return bvdpwmeksstpuskuqac("linux", Files.readString(var4, StandardCharsets.US_ASCII));
            }
         } catch (IOException var6) {
         }
      }

      throw new IOException("Linux machine identity unavailable");
   }

   private static String bmlpbbgkuotchdxfofx() throws Exception {
      IOService var0 = IOKitUtil.getMatchingService("IOPlatformExpertDevice");
      if (var0 == null) {
         throw new IOException("Mac machine identity unavailable");
      } else {
         String var2;
         try {
            String var1 = var0.getStringProperty("IOPlatformUUID");
            if (var1 == null) {
               throw new IOException("Mac machine identity unavailable");
            }

            var2 = bvdpwmeksstpuskuqac("mac", var1);
         } finally {
            var0.release();
         }

         return var2;
      }
   }

   static Path bxkalhecykcvgbzmbyk() throws IOException {
      bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv var0 = bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu();
      if (var0 != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC && var0 != bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX) {
         throw new IOException("Desktop Unix storage required");
      } else {
         Path var1 = bmcrhxqphfgtfqrwrvy.bmsmrigduwqrtkllplr().home();
         return var1.resolve(".bulletclient").resolve("system-vault-v1");
      }
   }

   static Path bxqknexmvkvssqxduhe() throws IOException {
      return bxkalhecykcvgbzmbyk().resolve("state.dat");
   }

   static synchronized byte[] bvgzgwrclrwtmyyzdmz(byte[] var0) throws Exception {
      byte[] var1 = bcegkuhgrmydzajylsm(true);

      byte[] var2;
      try {
         var2 = bmokwetlxfskrvcwkdm.bkctflqpmnptkckehdv(var0, var1, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bjhqfwzgxyrxvmmtuwb());
      } finally {
         Arrays.fill(var1, (byte)0);
      }

      return var2;
   }

   static synchronized byte[] bssjifcbliuubueddkh(byte[] var0) throws Exception {
      byte[] var1 = bcegkuhgrmydzajylsm(false);

      byte[] var2;
      try {
         var2 = bmokwetlxfskrvcwkdm.benumylyzzmtucdkghr(var0, var1, bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns(), bjhqfwzgxyrxvmmtuwb());
      } finally {
         Arrays.fill(var1, (byte)0);
      }

      return var2;
   }

   private static String bjhqfwzgxyrxvmmtuwb() throws IOException {
      return switch (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu()) {
         case LINUX -> "linux-secret-service";
         case MAC -> "mac-keychain";
         default -> throw new IOException("Unsupported system credential vault");
      };
   }

   private static byte[] bcegkuhgrmydzajylsm(boolean var0) throws Exception {
      bmcrhxqphfgtfqrwrvy.bfxqezogxjgsojjjzvw var1 = bmcrhxqphfgtfqrwrvy.bmsmrigduwqrtkllplr();
      Path var2 = bxkalhecykcvgbzmbyk();
      Path var3 = var2.getParent();
      Files.createDirectories(var3, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
      bkctflqpmnptkckehdv(var3, var1.uid(), true, false);
      Files.createDirectories(var2, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------")));
      bkctflqpmnptkckehdv(var2, var1.uid(), true, true);
      String var4 = bjofgnzdvnlhkoztyzp.bftnhtyrririhlmzfns();
      Path var5 = var2.resolve("vault-" + var4 + ".lock");
      if (Files.exists(var5, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         bkctflqpmnptkckehdv(var5, var1.uid(), false, true);
      }

      FileChannel var6 = FileChannel.open(
         var5,
         Set.of(StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS),
         PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"))
      );

      byte[] var8;
      try {
         FileLock var7 = var6.lock();

         try {
            bkctflqpmnptkckehdv(var5, var1.uid(), false, true);

            var8 = switch (bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu()) {
               case LINUX -> bfvzjjfkgryvnulvsqe.btewvctgzwuxdhjclwb(var4, var0);
               case MAC -> bybgkqyjmjokooclfrn.btewvctgzwuxdhjclwb(var4, var0);
               default -> throw new IOException("Unsupported system credential vault");
            };
         } catch (Throwable var12) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var7 != null) {
            var7.close();
         }
      } catch (Throwable var13) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var10) {
               var13.addSuppressed(var10);
            }
         }

         throw var13;
      }

      if (var6 != null) {
         var6.close();
      }

      return var8;
   }

   private static void bkctflqpmnptkckehdv(Path var0, int var1, boolean var2, boolean var3) throws IOException {
      if (Files.isSymbolicLink(var0)
         || (
            var2
               ? !Files.isDirectory(var0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})
               : !Files.isRegularFile(var0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})
         )
         || ((Number)Files.getAttribute(var0, "unix:uid", LinkOption.NOFOLLOW_LINKS)).intValue() != var1
         || (((Number)Files.getAttribute(var0, "unix:mode", LinkOption.NOFOLLOW_LINKS)).intValue() & (var3 ? 63 : 18)) != 0) {
         throw new IOException("Credential storage path is not private");
      }
   }
}
