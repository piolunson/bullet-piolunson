package com.bulletclient.client.util.accounts;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.jna.platform.win32.Crypt32Util;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Locale;
import java.util.function.BooleanSupplier;

public final class bfxqezogxjgsojjjzvw implements benumylyzzmtucdkghr {
   private static final byte[] bwqsxmuldvazunzwxru = new byte[]{66, 67, 65, 67, 1};
   private static final byte[] bkwpmmpkimqednpphja = "BulletClient/account-vault/v1".getBytes(StandardCharsets.UTF_8);
   private static final int buhroetuzobwnqcvfju = 2097152;
   private final Path bdvvwrhfnxntjgtleux;

   public bfxqezogxjgsojjjzvw(Path var1) {
      this.bdvvwrhfnxntjgtleux = var1.resolve("accounts.dpapi");
   }

   private static void bzvmuhjxvcfnlelhiyx() throws IOException {
      if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows")) {
         throw new IOException("Account vault requires Windows credential protection.");
      }
   }

   @Override
   public synchronized JsonObject btbulivlcthwnrfbooq() throws IOException {
      bzvmuhjxvcfnlelhiyx();
      if (!Files.exists(this.bdvvwrhfnxntjgtleux, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         return new JsonObject();
      } else if (!Files.isSymbolicLink(this.bdvvwrhfnxntjgtleux)
         && Files.isRegularFile(this.bdvvwrhfnxntjgtleux, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})
         && Files.size(this.bdvvwrhfnxntjgtleux) <= 2097152L) {
         byte[] var1 = Files.readAllBytes(this.bdvvwrhfnxntjgtleux);
         byte[] var2 = null;

         JsonObject var3;
         try {
            if (var1.length <= bwqsxmuldvazunzwxru.length || !Arrays.equals(bwqsxmuldvazunzwxru, Arrays.copyOf(var1, bwqsxmuldvazunzwxru.length))) {
               throw new IOException("Unknown account vault version.");
            }

            var2 = Crypt32Util.cryptUnprotectData(Arrays.copyOfRange(var1, bwqsxmuldvazunzwxru.length, var1.length), bkwpmmpkimqednpphja, 1, null);
            if (var2.length > 2097152) {
               throw new IOException("Account vault is too large.");
            }

            var3 = JsonParser.parseString(new String(var2, StandardCharsets.UTF_8)).getAsJsonObject();
         } catch (RuntimeException var7) {
            throw new IOException("Could not unlock this Windows account vault.", var7);
         } finally {
            Arrays.fill(var1, (byte)0);
            if (var2 != null) {
               Arrays.fill(var2, (byte)0);
            }
         }

         return var3;
      } else {
         throw new IOException("Invalid account vault.");
      }
   }

   public void bzmjafghqhyoewxwcdt(JsonObject var1) throws IOException {
      this.bkctflqpmnptkckehdv(var1, () -> true);
   }

   @Override
   public synchronized void bkctflqpmnptkckehdv(JsonObject var1, BooleanSupplier var2) throws IOException {
      bzvmuhjxvcfnlelhiyx();
      byte[] var3 = var1.toString().getBytes(StandardCharsets.UTF_8);
      if (var3.length > 2097152) {
         throw new IOException("Account vault is too large.");
      } else {
         Path var4 = null;

         try {
            Files.createDirectories(this.bdvvwrhfnxntjgtleux.getParent());
            if (Files.isSymbolicLink(this.bdvvwrhfnxntjgtleux) || Files.isSymbolicLink(this.bdvvwrhfnxntjgtleux.getParent())) {
               throw new IOException("Refusing a linked account vault.");
            }

            byte[] var5 = Crypt32Util.cryptProtectData(var3, bkwpmmpkimqednpphja, 1, "Bullet accounts", null);
            var4 = Files.createTempFile(this.bdvvwrhfnxntjgtleux.getParent(), "accounts-", ".tmp");
            OutputStream var6 = Files.newOutputStream(var4);

            try {
               var6.write(bwqsxmuldvazunzwxru);
               var6.write(var5);
            } catch (Throwable var17) {
               if (var6 != null) {
                  try {
                     var6.close();
                  } catch (Throwable var15) {
                     var17.addSuppressed(var15);
                  }
               }

               throw var17;
            }

            if (var6 != null) {
               var6.close();
            }

            if (!var2.getAsBoolean()) {
               throw new IOException("Account operation was cancelled.");
            }

            try {
               Files.move(var4, this.bdvvwrhfnxntjgtleux, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var16) {
               Files.move(var4, this.bdvvwrhfnxntjgtleux, StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (RuntimeException var18) {
            throw new IOException("Windows credential protection is unavailable.", var18);
         } finally {
            Arrays.fill(var3, (byte)0);
            if (var4 != null) {
               Files.deleteIfExists(var4);
            }
         }
      }
   }
}
