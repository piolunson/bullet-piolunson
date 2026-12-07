package com.bulletclient.client.release;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.CodeSigner;
import java.security.CodeSource;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.ProtectionDomain;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
import net.fabricmc.loader.api.metadata.ModOrigin;
import net.fabricmc.loader.api.metadata.ModOrigin.Kind;

public final class SignedReleasePreLaunch implements PreLaunchEntrypoint {
   private static final byte[] bpmaqpcsrtjsgxkbdlz = HexFormat.of().parseHex("2b0f5c8e34063e102835c5239693eb5fe9c73acb173871c5193b43a52d5ad8b6");
   private static final Set<String> bexzjbobwekycykvoyu = Set.of("META-INF/MANIFEST.MF", "META-INF/BULLET.SF", "META-INF/BULLET.EC");
   private static volatile SignedReleasePreLaunch.bkctflqpmnptkckehdv btfrgpznalvmeratjym;
   private static final ClassValue<SignedReleasePreLaunch.benumylyzzmtucdkghr> bthfxcszffkixzevjqf = new ClassValue<SignedReleasePreLaunch.benumylyzzmtucdkghr>() {
      protected SignedReleasePreLaunch.benumylyzzmtucdkghr bqvfnbleutdmpguxhqn(Class<?> var1) {
         try {
            SignedReleasePreLaunch.bkctflqpmnptkckehdv var2 = SignedReleasePreLaunch.bcsgngusaeilkmybnyw();
            if (var1.getClassLoader() == var2.loader() && SignedReleasePreLaunch.brtrqdjaojhkiehriqq(var1).equals(var2.source())) {
               String var3 = var1.getName().replace('.', '/') + ".class";
               if (var2 instanceof SignedReleasePreLaunch.bsxubcxqdnuuobulofm var4 && !var4.entries().contains(var3)) {
                  throw new SecurityException("The executing Bullet class is absent from the authenticated archive.");
               } else {
                  return new SignedReleasePreLaunch.benumylyzzmtucdkghr(var1, var2);
               }
            } else {
               throw new SecurityException("The executing Bullet class belongs to a different artifact.");
            }
         } catch (GeneralSecurityException | IOException var5) {
            throw new SecurityException("Bullet Client runtime artifact authentication failed.", var5);
         }
      }
   };

   public static <T> SignedReleasePreLaunch.bvvjsfohvxmiundfxqx<T> brjmflnnuwtobramjjj(T var0) {
      if (var0 == null) {
         throw new SecurityException("A Bullet Client owner is required.");
      } else {
         return new SignedReleasePreLaunch.bvvjsfohvxmiundfxqx<>((T)var0, (SignedReleasePreLaunch.benumylyzzmtucdkghr)bthfxcszffkixzevjqf.get(var0.getClass()));
      }
   }

   private static SignedReleasePreLaunch.bkctflqpmnptkckehdv bcsgngusaeilkmybnyw() throws IOException, GeneralSecurityException {
      SignedReleasePreLaunch.bkctflqpmnptkckehdv var0 = btfrgpznalvmeratjym;
      if (var0 != null) {
         return var0;
      } else {
         synchronized (bthfxcszffkixzevjqf) {
            var0 = btfrgpznalvmeratjym;
            if (var0 != null) {
               return var0;
            } else {
               Path var2 = brtrqdjaojhkiehriqq(SignedReleasePreLaunch.class);
               ClassLoader var3 = SignedReleasePreLaunch.class.getClassLoader();
               Object var4;
               if (Files.isDirectory(var2, new LinkOption[0])) {
                  var4 = bkctflqpmnptkckehdv(var2, var3);
               } else {
                  if (!Files.isRegularFile(var2, new LinkOption[0])) {
                     throw new SecurityException("The executing Bullet archive is unavailable.");
                  }

                  var4 = benumylyzzmtucdkghr(var2, var3);
               }

               btfrgpznalvmeratjym = (SignedReleasePreLaunch.bkctflqpmnptkckehdv)var4;
               return (SignedReleasePreLaunch.bkctflqpmnptkckehdv)var4;
            }
         }
      }
   }

   private static Path brtrqdjaojhkiehriqq(Class<?> var0) throws IOException {
      ProtectionDomain var1 = var0.getProtectionDomain();
      CodeSource var2 = var1 == null ? null : var1.getCodeSource();
      URL var3 = var2 == null ? null : var2.getLocation();
      if (var3 != null && "file".equals(var3.getProtocol())) {
         try {
            return Path.of(var3.toURI()).toRealPath();
         } catch (IllegalArgumentException | URISyntaxException var5) {
            throw new SecurityException("The executing Bullet artifact origin is invalid.", var5);
         }
      } else {
         throw new SecurityException("The executing Bullet class has no standalone artifact origin.");
      }
   }

   private static SignedReleasePreLaunch.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(Path var0, ClassLoader var1) throws IOException {
      String var2 = String.join(".", "com", "bulletclient", "client", "release", "DevelopmentOwnerAnchor");
      Class<com.bulletclient.client.release.bkctflqpmnptkckehdv> var3 = com.bulletclient.client.release.bkctflqpmnptkckehdv.class;
      if (var3.getName().equals(var2) && var3.getClassLoader() == var1 && brtrqdjaojhkiehriqq(var3).equals(var0)) {
         FabricLoader var4 = FabricLoader.getInstance();
         ModOrigin var5 = ((ModContainer)var4.getModContainer("bc-mod").orElseThrow()).getOrigin();
         if (var4.isDevelopmentEnvironment()
            && var5.getKind() == Kind.PATH
            && !var5.getPaths().isEmpty()
            && var5.getPaths().stream().allMatch(var0x -> Files.isDirectory(var0x, new LinkOption[0]))) {
            boolean var6 = false;

            for (Path var8 : var5.getPaths()) {
               if (var8.toRealPath().equals(var0)) {
                  var6 = true;
               }
            }

            if (!var6) {
               throw new SecurityException("The development source is outside the Bullet class roots.");
            } else {
               return new SignedReleasePreLaunch.bfxqezogxjgsojjjzvw(var0, var1);
            }
         } else {
            throw new SecurityException("Explicit Bullet development classes are required.");
         }
      } else {
         throw new SecurityException("Extracted production classes cannot run as a development build.");
      }
   }

   public void onPreLaunch() {
      try {
         FabricLoader var1 = FabricLoader.getInstance();
         brjmflnnuwtobramjjj(this).bqofeivgmbrtmetlvrz();
         SignedReleasePreLaunch.bkctflqpmnptkckehdv var2 = bcsgngusaeilkmybnyw();
         ModOrigin var3 = ((ModContainer)var1.getModContainer("bc-mod").orElseThrow()).getOrigin();
         if (var3.getKind() != Kind.PATH) {
            throw new SecurityException("Expected Bullet Client to be installed as a standalone JAR.");
         } else {
            List var4 = var3.getPaths();
            if (var1.isDevelopmentEnvironment() && !var4.isEmpty() && var4.stream().allMatch(var0 -> Files.isDirectory(var0, new LinkOption[0]))) {
               if (!(var2 instanceof SignedReleasePreLaunch.bfxqezogxjgsojjjzvw)) {
                  throw new SecurityException("Expected an authenticated development artifact.");
               }
            } else if (var4.size() != 1 || !Files.isRegularFile((Path)var4.getFirst(), new LinkOption[0])) {
               throw new SecurityException("The Bullet Client JAR could not be located.");
            } else if (var2 instanceof SignedReleasePreLaunch.bsxubcxqdnuuobulofm && ((Path)var4.getFirst()).toRealPath().equals(var2.source())) {
               WindowsArchiveVerification.btewvctgzwuxdhjclwb(var2.source());
            } else {
               throw new SecurityException("The Fabric origin differs from the executing Bullet archive.");
            }
         }
      } catch (GeneralSecurityException | SecurityException | IOException var5) {
         throw new IllegalStateException("Bullet Client signature verification failed. Reinstall the approved 1.21.11 JAR.", var5);
      }
   }

   static void bssjifcbliuubueddkh(Path var0) throws IOException, GeneralSecurityException {
      benumylyzzmtucdkghr(var0, SignedReleasePreLaunch.class.getClassLoader());
   }

   public static void bkctflqpmnptkckehdv(Path var0, String var1) throws IOException, GeneralSecurityException {
      if (!(
         bcsgngusaeilkmybnyw() instanceof SignedReleasePreLaunch.bsxubcxqdnuuobulofm var2
            && var2.source().equals(var0.toRealPath())
            && var2.sha256().equals(var1)
      )) {
         throw new GeneralSecurityException("The executing archive differs from the signed startup archive.");
      }
   }

   static byte[] bkctflqpmnptkckehdv(Path var0, FileChannel var1) throws IOException, GeneralSecurityException {
      if (!(bcsgngusaeilkmybnyw() instanceof SignedReleasePreLaunch.bsxubcxqdnuuobulofm var2 && var2.source().equals(var0))) {
         throw new GeneralSecurityException("The Windows archive verifier requires the executing signed archive.");
      } else if (var2.sha256().equals(bkctflqpmnptkckehdv(var1))
         && var2.entries().contains("assets/bulletclient/native/windows-x86_64/bullet-archive-verify.dll")) {
         int var14 = 67108864;
         JarFile var4 = new JarFile(var0.toFile(), true);

         byte[] var8;
         try {
            JarEntry var5 = var4.getJarEntry("assets/bulletclient/native/windows-x86_64/bullet-archive-verify.dll");
            if (var5 == null || var5.isDirectory() || var5.getSize() <= 0L || var5.getSize() > var14) {
               throw new GeneralSecurityException("The signed Windows verifier entry is invalid.");
            }

            InputStream var7 = var4.getInputStream(var5);

            byte[] var6;
            try {
               var6 = var7.readNBytes(var14 + 1);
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

            CodeSigner[] var15 = var5.getCodeSigners();
            if (var6.length != var5.getSize() || var15 == null || var15.length != 1 || !var15[0].equals(var2.signer())) {
               throw new GeneralSecurityException("The Windows verifier entry did not match the release signer.");
            }

            var8 = var6;
         } catch (Throwable var13) {
            try {
               var4.close();
            } catch (Throwable var10) {
               var13.addSuppressed(var10);
            }

            throw var13;
         }

         var4.close();
         return var8;
      } else {
         throw new GeneralSecurityException("The executing archive has no trusted Windows verifier.");
      }
   }

   private static SignedReleasePreLaunch.bsxubcxqdnuuobulofm benumylyzzmtucdkghr(Path var0, ClassLoader var1) throws IOException, GeneralSecurityException {
      BasicFileAttributes var2 = Files.readAttributes(var0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
      if (!var2.isRegularFile()) {
         throw new GeneralSecurityException("Expected a regular Bullet release archive.");
      } else {
         HashSet var3 = new HashSet();
         CodeSigner var4 = null;
         FileChannel var6 = WindowsArchiveVerification.bzkstwxwvmfnbzwwxya(var0);

         String var5;
         try {
            JarFile var7 = new JarFile(var0.toFile(), true);

            try {
               label126: {
                  Enumeration var8 = var7.entries();

                  while (var8.hasMoreElements()) {
                     JarEntry var9 = (JarEntry)var8.nextElement();
                     String var10 = var9.getName();
                     if (!var3.add(var10)) {
                        throw new SecurityException("Duplicate JAR entry: " + var10);
                     }

                     if (!var9.isDirectory() && !bexzjbobwekycykvoyu.contains(var10)) {
                        InputStream var11 = var7.getInputStream(var9);

                        try {
                           var11.transferTo(OutputStream.nullOutputStream());
                        } catch (Throwable var17) {
                           if (var11 != null) {
                              try {
                                 var11.close();
                              } catch (Throwable var16) {
                                 var17.addSuppressed(var16);
                              }
                           }

                           throw var17;
                        }

                        if (var11 != null) {
                           var11.close();
                        }

                        CodeSigner[] var21 = var9.getCodeSigners();
                        if (var21 == null || var21.length != 1) {
                           throw new SecurityException("Missing or ambiguous JAR signature for " + var10);
                        }

                        if (var4 == null) {
                           X509Certificate var12 = (X509Certificate)var21[0].getSignerCertPath().getCertificates().getFirst();
                           var12.checkValidity();
                           byte[] var13 = TrustedReleaseCrypto.sha256().digest(var12.getEncoded());
                           if (!MessageDigest.isEqual(bpmaqpcsrtjsgxkbdlz, var13)) {
                              throw new SecurityException("Unrecognized Bullet Client signing certificate.");
                           }

                           var4 = var21[0];
                        } else if (!var4.equals(var21[0])) {
                           throw new SecurityException("Inconsistent JAR signature for " + var10);
                        }
                     }
                  }

                  if (var4 != null && var3.containsAll(bexzjbobwekycykvoyu) && var3.contains("fabric.mod.json")) {
                     var5 = bkctflqpmnptkckehdv(var6);
                     BasicFileAttributes var20 = Files.readAttributes(var0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                     if (var20.isRegularFile()
                        && Objects.equals(var2.fileKey(), var20.fileKey())
                        && var2.size() == var20.size()
                        && var20.size() == var6.size()
                        && var2.lastModifiedTime().equals(var20.lastModifiedTime())) {
                        break label126;
                     }

                     throw new GeneralSecurityException("The Bullet archive changed during startup authentication.");
                  }

                  throw new SecurityException("Incomplete Bullet Client JAR signature.");
               }
            } catch (Throwable var18) {
               try {
                  var7.close();
               } catch (Throwable var15) {
                  var18.addSuppressed(var15);
               }

               throw var18;
            }

            var7.close();
         } catch (Throwable var19) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var14) {
                  var19.addSuppressed(var14);
               }
            }

            throw var19;
         }

         if (var6 != null) {
            var6.close();
         }

         return new SignedReleasePreLaunch.bsxubcxqdnuuobulofm(var0, var1, Set.copyOf(var3), var4, var5);
      }
   }

   private static String bkctflqpmnptkckehdv(FileChannel var0) throws IOException, GeneralSecurityException {
      MessageDigest var1 = TrustedReleaseCrypto.sha256();
      var0.position(0L);
      ByteBuffer var2 = ByteBuffer.allocate(32768);

      while (var0.read(var2) >= 0) {
         var2.flip();
         var1.update(var2);
         var2.clear();
      }

      return HexFormat.of().formatHex(var1.digest());
   }

   private record benumylyzzmtucdkghr(Class<?> type, SignedReleasePreLaunch.bkctflqpmnptkckehdv artifact) {
   }

   private record bfxqezogxjgsojjjzvw(Path source, ClassLoader loader) implements SignedReleasePreLaunch.bkctflqpmnptkckehdv {
   }

   private sealed interface bkctflqpmnptkckehdv permits SignedReleasePreLaunch.bsxubcxqdnuuobulofm, SignedReleasePreLaunch.bfxqezogxjgsojjjzvw {
      Path source();

      ClassLoader loader();
   }

   private record bsxubcxqdnuuobulofm(Path source, ClassLoader loader, Set<String> entries, CodeSigner signer, String sha256)
      implements SignedReleasePreLaunch.bkctflqpmnptkckehdv {
   }

   public static final class bvvjsfohvxmiundfxqx<T> {
      private final T bkxiwwixutjyjoaccbw;
      private final SignedReleasePreLaunch.benumylyzzmtucdkghr bcfsiothjkgrglgfkee;

      private bvvjsfohvxmiundfxqx(T var1, SignedReleasePreLaunch.benumylyzzmtucdkghr var2) {
         this.bkxiwwixutjyjoaccbw = (T)var1;
         this.bcfsiothjkgrglgfkee = var2;
      }

      public T bqofeivgmbrtmetlvrz() {
         if (this.bkxiwwixutjyjoaccbw.getClass() == this.bcfsiothjkgrglgfkee.type()
            && this.bcfsiothjkgrglgfkee.artifact() == SignedReleasePreLaunch.btfrgpznalvmeratjym
            && this.bcfsiothjkgrglgfkee.type().getClassLoader() == this.bcfsiothjkgrglgfkee.artifact().loader()) {
            return this.bkxiwwixutjyjoaccbw;
         } else {
            throw new SecurityException("Missing authenticated Bullet Client ownership.");
         }
      }
   }
}
