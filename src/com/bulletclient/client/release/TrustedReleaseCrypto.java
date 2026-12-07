package com.bulletclient.client.release;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.Provider.Service;
import java.security.spec.X509EncodedKeySpec;
import java.util.Set;

public final class TrustedReleaseCrypto {
   private TrustedReleaseCrypto() {
   }

   public static MessageDigest sha256() throws GeneralSecurityException {
      return MessageDigest.getInstance("SHA-256", TrustedReleaseCrypto.benumylyzzmtucdkghr.bciaskufxnufwdhbjsz);
   }

   public static Signature ed25519() throws GeneralSecurityException {
      return Signature.getInstance("Ed25519", TrustedReleaseCrypto.bvvjsfohvxmiundfxqx.bynbsvoxffyiourvrud);
   }

   public static KeyFactory ed25519Keys() throws GeneralSecurityException {
      return KeyFactory.getInstance("Ed25519", TrustedReleaseCrypto.bfxqezogxjgsojjjzvw.butgrvlhnjrxjpwvwwp);
   }

   public static boolean verifyLease(byte[] var0, byte[] var1, byte[] var2) throws IOException, GeneralSecurityException {
      Boolean var3 = WindowsArchiveVerification.bkctflqpmnptkckehdv(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Signature var4 = ed25519();
         var4.initVerify(ed25519Keys().generatePublic(new X509EncodedKeySpec(var2)));
         var4.update(var0);
         return var4.verify(var1);
      }
   }

   private static Provider bkctflqpmnptkckehdv(String var0, String var1, String var2, String var3, Set<String> var4) {
      Provider var5 = Security.getProvider(var0);
      if (var5 != null && var5.getClass().getName().equals(var1)) {
         Module var6 = var5.getClass().getModule();
         Module var7 = Object.class.getModule();
         Module var8 = (Module)ModuleLayer.boot().findModule("jdk.crypto.ec").orElse(null);
         if (var6 == var7 || var8 != null && var6 == var8) {
            Service var9 = var5.getService(var2, var3);
            if (var9 != null
               && var9.getProvider() == var5
               && var9.getType().equalsIgnoreCase(var2)
               && var9.getAlgorithm().equalsIgnoreCase(var3)
               && var4.contains(var9.getClassName())
               && (var9.getClass().getModule() == var7 || var9.getClass().getModule() == var6)) {
               return new TrustedReleaseCrypto.bkctflqpmnptkckehdv(var9, var2, var3);
            } else {
               throw new IllegalStateException("JDK crypto service identity is invalid.");
            }
         } else {
            throw new IllegalStateException("Crypto provider is outside the boot modules.");
         }
      } else {
         throw new IllegalStateException("Required JDK crypto provider is unavailable.");
      }
   }

   private static final class benumylyzzmtucdkghr {
      static final Provider bciaskufxnufwdhbjsz = TrustedReleaseCrypto.bkctflqpmnptkckehdv(
         "SUN", "sun.security.provider.Sun", "MessageDigest", "SHA-256", Set.of("sun.security.provider.SHA2$SHA256")
      );
   }

   private static final class bfxqezogxjgsojjjzvw {
      static final Provider butgrvlhnjrxjpwvwwp = TrustedReleaseCrypto.bkctflqpmnptkckehdv(
         "SunEC",
         "sun.security.ec.SunEC",
         "KeyFactory",
         "Ed25519",
         Set.of("sun.security.ec.ed.EdDSAKeyFactory.Ed25519", "sun.security.ec.ed.EdDSAKeyFactory$Ed25519")
      );
   }

   private static final class bkctflqpmnptkckehdv extends Provider {
      private static final long bjggpzlosfwdkrsnudz = 1L;
      private final transient Service brpiaggbltstckatqzj;
      private final String blyymnwkqxlfrkvfdkk;
      private final String bvabnofnkelttsdukmh;

      bkctflqpmnptkckehdv(Service var1, String var2, String var3) {
         super("BulletBoundJdkCrypto", "1.0", "Captured genuine JDK cryptographic service");
         this.brpiaggbltstckatqzj = var1;
         this.blyymnwkqxlfrkvfdkk = var2;
         this.bvabnofnkelttsdukmh = var3;
      }

      public Service getService(String var1, String var2) {
         return this.blyymnwkqxlfrkvfdkk.equalsIgnoreCase(var1) && this.bvabnofnkelttsdukmh.equalsIgnoreCase(var2) ? this.brpiaggbltstckatqzj : null;
      }

      public Set<Service> getServices() {
         return Set.of(this.brpiaggbltstckatqzj);
      }
   }

   private static final class bvvjsfohvxmiundfxqx {
      static final Provider bynbsvoxffyiourvrud = TrustedReleaseCrypto.bkctflqpmnptkckehdv(
         "SunEC",
         "sun.security.ec.SunEC",
         "Signature",
         "Ed25519",
         Set.of("sun.security.ec.ed.EdDSASignature.Ed25519", "sun.security.ec.ed.EdDSASignature$Ed25519")
      );
   }
}
