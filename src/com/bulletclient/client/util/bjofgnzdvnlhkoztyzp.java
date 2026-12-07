package com.bulletclient.client.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.UUID;

public final class bjofgnzdvnlhkoztyzp {
   private static final String bwewqykshqrszhvcbng = "HKLM\\SOFTWARE\\Microsoft\\Cryptography";
   private static final String brgahmjrrylcljqltdg = "device.id";
   private static String bipcdqhifwmcizwpmpc = null;
   private static String bkpxkdyivsjalfzlcod = null;

   private bjofgnzdvnlhkoztyzp() {
   }

   public static synchronized String bftnhtyrririhlmzfns() {
      if (bipcdqhifwmcizwpmpc == null) {
         bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv var0 = bdzydcreyvkkdbsjpnj.brdqckocfdwwcmyszmu();
         if (var0 == bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.MAC || var0 == bdzydcreyvkkdbsjpnj.bkctflqpmnptkckehdv.LINUX) {
            try {
               bipcdqhifwmcizwpmpc = byisrsvtgxhvdrxvson.deviceId();
            } catch (LinkageError | Exception var3) {
               throw new IllegalStateException("System device identity unavailable", var3);
            }

            return bipcdqhifwmcizwpmpc;
         }

         if (bzmjafghqhyoewxwcdt.bqicpcwmyxltdyluuvw()) {
            try {
               bipcdqhifwmcizwpmpc = bzmjafghqhyoewxwcdt.deviceId();
            } catch (LinkageError | Exception var2) {
               throw new IllegalStateException("Android device identity unavailable", var2);
            }

            return bipcdqhifwmcizwpmpc;
         }

         try {
            bipcdqhifwmcizwpmpc = bhvmrbkmujwamwtyjsj();
         } catch (Throwable var4) {
            bipcdqhifwmcizwpmpc = bgfegcytqjbduqoajbf();
         }
      }

      return bipcdqhifwmcizwpmpc;
   }

   public static String btnlnmeuhwfnkmrnyxd() {
      if (bkpxkdyivsjalfzlcod == null) {
         try {
            bkpxkdyivsjalfzlcod = bftnhtyrririhlmzfns().substring(0, 8).toUpperCase();
         } catch (IllegalStateException var1) {
            return "UNAVAILABLE";
         }
      }

      return bkpxkdyivsjalfzlcod;
   }

   private static String bhvmrbkmujwamwtyjsj() throws Exception {
      String var0 = bcfhnazvjqsxryfqrvj();
      if (var0 != null && !var0.isEmpty()) {
         return bjabjsvpifxsuivbkzq("bullet-device|" + var0);
      } else {
         Path var1 = bqsbrgpqilxfbilicss();
         if (var1 != null && Files.exists(var1, new LinkOption[0])) {
            String var2 = new String(Files.readAllBytes(var1), StandardCharsets.UTF_8).trim();
            if (var2.length() == 32) {
               return var2;
            }
         }

         String var5 = bgfegcytqjbduqoajbf();
         if (var1 != null) {
            try {
               Files.createDirectories(var1.getParent());
               Files.write(var1, var5.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            } catch (Throwable var4) {
            }
         }

         return var5;
      }
   }

   private static String bcfhnazvjqsxryfqrvj() {
      if (!System.getProperty("os.name", "").toLowerCase().contains("win")) {
         return null;
      } else {
         Process var0 = null;

         Object var2;
         try {
            var0 = new ProcessBuilder(new String[]{"reg", "query", "HKLM\\SOFTWARE\\Microsoft\\Cryptography", "/v", "MachineGuid"})
               .redirectErrorStream(true)
               .start();
            String var1 = null;
            BufferedReader var14 = new BufferedReader(new InputStreamReader(var0.getInputStream()));

            String var3;
            try {
               while ((var3 = var14.readLine()) != null) {
                  int var4 = var3.indexOf("REG_SZ");
                  if (var4 >= 0 && var3.contains("MachineGuid")) {
                     var1 = var3.substring(var4 + 6).trim();
                  }
               }
            } catch (Throwable var11) {
               try {
                  var14.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }

               throw var11;
            }

            var14.close();
            var0.waitFor();
            return var1;
         } catch (Throwable var12) {
            var2 = null;
         } finally {
            if (var0 != null) {
               var0.destroy();
            }
         }

         return (String)var2;
      }
   }

   private static Path bqsbrgpqilxfbilicss() {
      try {
         String var0 = System.getenv("LOCALAPPDATA");
         if (var0 == null || var0.isEmpty()) {
            var0 = System.getProperty("user.home");
         }

         return var0 != null && !var0.isEmpty() ? Paths.get(var0, ".bulletclient", "device.id") : null;
      } catch (Throwable var1) {
         return null;
      }
   }

   private static String bgfegcytqjbduqoajbf() {
      UUID var0 = UUID.randomUUID();
      return bguzchkgaerlcaaekld(var0.getMostSignificantBits()) + bguzchkgaerlcaaekld(var0.getLeastSignificantBits());
   }

   private static String bjabjsvpifxsuivbkzq(String var0) throws Exception {
      byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8));
      StringBuilder var2 = new StringBuilder(32);

      for (int var3 = 0; var3 < 16; var3++) {
         var2.append(String.format("%02x", var1[var3]));
      }

      return var2.toString();
   }

   private static String bguzchkgaerlcaaekld(long var0) {
      return String.format("%016x", var0);
   }
}
