package com.bulletclient.client.inject;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.CodeSource;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Properties;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

final class PrivateCompiler extends URLClassLoader {
   private static final String ROOT = "META-INF/bullet/inject/";
   private static final Set<String> SERVICES = Set.of(
      "META-INF/services/org.spongepowered.asm.service.IMixinService",
      "META-INF/services/org.spongepowered.asm.service.IMixinServiceBootstrap",
      "META-INF/services/org.spongepowered.asm.service.IGlobalPropertyService"
   );

   private PrivateCompiler(URL[] var1, ClassLoader var2) {
      super(var1, var2);
   }

   static PrivateCompiler open(Path var0, String var1, ClassLoader var2) throws Exception {
      Path var3 = Path.of(System.getProperty("user.home"), ".rankmc-loader", "compiler-cache", var1);
      Files.createDirectories(var3);
      Properties var4 = new Properties();
      ArrayList var5 = new ArrayList();
      HashSet var6 = new HashSet();
      JarFile var7 = new JarFile(var0.toFile());

      try {
         InputStream var8 = entry(var7, "META-INF/bullet/inject/components.index", 16384L);

         try {
            var4.load(var8);
         } catch (Throwable var30) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var27) {
                  var30.addSuppressed(var27);
               }
            }

            throw var30;
         }

         if (var8 != null) {
            var8.close();
         }

         if (!var4.getProperty("protocol", "").equals("1")) {
            throw new IOException("Unsupported cold compiler protocol.");
         }

         int var32 = Integer.parseInt(var4.getProperty("count", "0"));
         if (var32 != 8) {
            throw new IOException("Incomplete cold compiler components.");
         }

         for (int var9 = 0; var9 < var32; var9++) {
            String var10 = var4.getProperty("jar." + var9 + ".name", "");
            String var11 = var4.getProperty("jar." + var9 + ".sha256", "");
            if (!var10.matches("[A-Za-z0-9._+-]+\\.jar") || !var11.matches("[0-9a-f]{64}") || !var6.add(var10)) {
               throw new IOException("Invalid cold compiler component identity.");
            }

            Path var12 = var3.resolve(var10);
            if (!Files.isRegularFile(var12, new LinkOption[0]) || !hash(var12).equals(var11)) {
               Path var13 = Files.createTempFile(var3, "component-", ".tmp");

               try {
                  InputStream var14 = entry(var7, "META-INF/bullet/inject/" + var10, 33554432L);

                  try {
                     Files.copy(var14, var13, new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
                  } catch (Throwable var28) {
                     if (var14 != null) {
                        try {
                           var14.close();
                        } catch (Throwable var26) {
                           var28.addSuppressed(var26);
                        }
                     }

                     throw var28;
                  }

                  if (var14 != null) {
                     var14.close();
                  }

                  if (!hash(var13).equals(var11)) {
                     throw new IOException("Cold compiler component integrity failed.");
                  }

                  Files.move(var13, var12, StandardCopyOption.REPLACE_EXISTING);
               } finally {
                  Files.deleteIfExists(var13);
               }
            }

            var5.add(var12.toUri().toURL());
         }
      } catch (Throwable var31) {
         try {
            var7.close();
         } catch (Throwable var25) {
            var31.addSuppressed(var25);
         }

         throw var31;
      }

      var7.close();
      if (!var6.contains("bullet-cold-engine.jar")) {
         throw new IOException("Missing cold compiler entrypoint.");
      } else {
         return new PrivateCompiler((URL[])var5.toArray(URL[]::new), var2);
      }
   }

   static InputStream entry(JarFile var0, String var1, long var2) throws IOException {
      JarEntry var4 = var0.getJarEntry(var1);
      if (var4 != null && var4.getSize() >= 0L && var4.getSize() <= var2) {
         InputStream var6 = var0.getInputStream(var4);

         byte[] var5;
         try {
            var5 = var6.readNBytes((int)var2 + 1);
         } catch (Throwable var10) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var6 != null) {
            var6.close();
         }

         if (var5.length > var2) {
            throw new IOException("Release component exceeds its limit: " + var1);
         } else {
            return new ByteArrayInputStream(var5);
         }
      } else {
         throw new IOException("Missing or oversized release component: " + var1);
      }
   }

   static String hash(Path var0) throws Exception {
      MessageDigest var1 = MessageDigest.getInstance("SHA-256");
      InputStream var2 = Files.newInputStream(var0);

      try {
         byte[] var3 = new byte[65536];

         int var4;
         while ((var4 = var2.read(var3)) >= 0) {
            var1.update(var3, 0, var4);
         }
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return HexFormat.of().formatHex(var1.digest());
   }

   protected Class<?> loadClass(String var1, boolean var2) throws ClassNotFoundException {
      boolean var3 = var1.startsWith("com.bulletclient.inject.engine.")
         || var1.startsWith("org.spongepowered.asm.")
         || var1.startsWith("org.objectweb.asm.")
         || var1.startsWith("com.llamalad7.mixinextras.");
      if (!var3) {
         return super.loadClass(var1, var2);
      } else {
         synchronized (this.getClassLoadingLock(var1)) {
            Class var5 = this.findLoadedClass(var1);
            if (var5 == null) {
               var5 = this.findClass(var1);
            }

            if (var2) {
               this.resolveClass(var5);
            }

            return var5;
         }
      }
   }

   protected Class<?> findClass(String var1) throws ClassNotFoundException {
      if (!var1.startsWith("org.spongepowered.asm.") && !var1.startsWith("com.llamalad7.mixinextras.")) {
         return super.findClass(var1);
      } else {
         URL var2 = this.findResource(var1.replace('.', '/') + ".class");
         if (var2 == null) {
            throw new ClassNotFoundException(var1);
         } else {
            try {
               JarURLConnection var3 = (JarURLConnection)var2.openConnection();
               var3.setUseCaches(false);
               URL var6 = var3.getJarFileURL();
               JarFile var7 = var3.getJarFile();

               byte[] var4;
               Manifest var5;
               try {
                  InputStream var8 = var7.getInputStream(var7.getJarEntry(var3.getEntryName()));

                  try {
                     var5 = var7.getManifest();
                     var4 = var8.readNBytes(8388609);
                  } catch (Throwable var13) {
                     if (var8 != null) {
                        try {
                           var8.close();
                        } catch (Throwable var12) {
                           var13.addSuppressed(var12);
                        }
                     }

                     throw var13;
                  }

                  if (var8 != null) {
                     var8.close();
                  }
               } catch (Throwable var14) {
                  if (var7 != null) {
                     try {
                        var7.close();
                     } catch (Throwable var11) {
                        var14.addSuppressed(var11);
                     }
                  }

                  throw var14;
               }

               if (var7 != null) {
                  var7.close();
               }

               if (var4.length > 8388608) {
                  throw new IOException("Compiler class exceeds its limit.");
               } else {
                  Class var18 = this.loadClass("com.bulletclient.inject.engine.CompilerPatcher");
                  var4 = (byte[])var18.getMethod("scopeProperties", byte[].class).invoke(null, var4);
                  int var19 = var1.lastIndexOf(46);
                  if (var19 > 0) {
                     String var9 = var1.substring(0, var19);
                     if (this.getDefinedPackage(var9) == null) {
                        try {
                           this.definePackage(var9, var5 == null ? new Manifest() : var5, var6);
                        } catch (IllegalArgumentException var15) {
                           if (this.getDefinedPackage(var9) == null) {
                              throw var15;
                           }
                        }
                     }
                  }

                  return this.defineClass(var1, var4, 0, var4.length, new CodeSource(var6, (Certificate[])null));
               }
            } catch (Exception var16) {
               throw new ClassNotFoundException("Cannot define isolated compiler class: " + var1, var16);
            }
         }
      }
   }

   public URL getResource(String var1) {
      return SERVICES.contains(var1) ? this.findResource(var1) : super.getResource(var1);
   }

   public Enumeration<URL> getResources(String var1) throws IOException {
      return SERVICES.contains(var1) ? this.findResources(var1) : super.getResources(var1);
   }

   static {
      registerAsParallelCapable();
   }
}
