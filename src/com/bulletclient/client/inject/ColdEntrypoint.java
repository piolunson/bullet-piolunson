package com.bulletclient.client.inject;

import com.bulletclient.client.Client;
import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bmbgtfexqjmlowzobzx;
import com.bulletclient.client.util.bsamtmpwrguqsegwtkw;
import java.io.IOException;
import java.io.InputStream;
import java.lang.instrument.ClassDefinition;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import net.minecraft.class_310;

public final class ColdEntrypoint {
   private static CompletableFuture<String> activation;
   private static CompletableFuture<Boolean> reactivation;
   private static String selectedSha;
   private static final String ENGINE = "com.bulletclient.inject.engine.EngineFacade";

   private ColdEntrypoint() {
   }

   public static void configureInjector(String var0, String var1) throws IOException {
      InjectorExecutable.register(var0, var1);
   }

   public static void configureInjector(String var0, String var1, String var2) throws IOException {
      InjectorWindowSignal.register(var2);
      configureInjector(var0, var1);
   }

   public static void releaseInjectorFileAfterReady() throws IOException {
      InjectorExecutable.releasePinAfterActivation();
   }

   public static boolean isInjectorPanicked() {
      return RuntimeGate.isPanicSuspended() && bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic();
   }

   public static boolean isInjectorRuntimeReady() {
      return RuntimeGate.isInjectedReady()
         && !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf();
   }

   public static synchronized CompletionStage<Boolean> reactivateInjector(String var0, String var1, String var2, BooleanSupplier var3) {
      if (bsamtmpwrguqsegwtkw.bxpqyruqxqzmvytsibv()) {
         return CompletableFuture.completedFuture(false);
      } else if (permitIsLive(var3) && isInjectorPanicked() && (reactivation == null || reactivation.isDone())) {
         CompletableFuture var4 = new CompletableFuture();
         reactivation = var4;
         var4.whenComplete((var1x, var2x) -> clearReactivation(var4));
         var4.orTimeout(35L, TimeUnit.SECONDS);
         bsxubcxqdnuuobulofm var5 = bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj;
         var5.bxclhtqrlyuakkvklur().whenComplete((var6, var7) -> {
            if (var7 == null && var6 != null && var6.confirmed() && !var4.isDone()) {
               class_310.method_1551().execute(() -> {
                  if (!var4.isDone() && var5.bznjkhxptcwqfojfnmk()) {
                     try {
                        bldjdlxieogqyxwrpra.bwlnkrwlkguvkysoxue();
                     } catch (RuntimeException var7x) {
                        var4.complete(false);
                        return;
                     }

                     CompletableFuture.runAsync(() -> waitForReactivationGrant(var4, var5, var0, var1, var2, var3));
                  } else {
                     var4.complete(false);
                  }
               });
            } else {
               var4.complete(false);
            }
         });
         return var4;
      } else {
         return CompletableFuture.completedFuture(false);
      }
   }

   private static synchronized void clearReactivation(CompletableFuture<Boolean> var0) {
      if (reactivation == var0) {
         reactivation = null;
      }
   }

   private static boolean permitIsLive(BooleanSupplier var0) {
      try {
         return var0 != null && var0.getAsBoolean();
      } catch (RuntimeException var2) {
         return false;
      }
   }

   private static void waitForReactivationGrant(
      CompletableFuture<Boolean> var0, bsxubcxqdnuuobulofm var1, String var2, String var3, String var4, BooleanSupplier var5
   ) {
      long var6 = System.nanoTime() + TimeUnit.SECONDS.toNanos(25L);

      while (!var0.isDone() && System.nanoTime() < var6) {
         if (bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc() && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()) {
            class_310.method_1551().execute(() -> finishReactivation(var0, var1, var2, var3, var4, var5));
            return;
         }

         try {
            Thread.sleep(100L);
         } catch (InterruptedException var9) {
            Thread.currentThread().interrupt();
            var0.complete(false);
            return;
         }
      }

      var0.complete(false);
   }

   private static void finishReactivation(
      CompletableFuture<Boolean> var0, bsxubcxqdnuuobulofm var1, String var2, String var3, String var4, BooleanSupplier var5
   ) {
      if (!var0.isDone() && var1.bznjkhxptcwqfojfnmk() && permitIsLive(var5) && bmbgtfexqjmlowzobzx.blhslmpueihbeyxeqbf()) {
         try {
            InjectorExecutable.rebindAfterPanic(var2, var3);
            InjectorWindowSignal.register(var4);
            InjectorExecutable.releasePinAfterActivation();
            Client.requestMenuAfterInjection();
            if (!var1.bdhquxqlcfgsqorvjia()) {
               throw new IllegalStateException("Injected Panic rearm was refused.");
            }

            var0.complete(true);
         } catch (RuntimeException | IOException var9) {
            InjectorExecutable.endSession();

            try {
               InjectorWindowSignal.clearAfterPanic();
            } catch (RuntimeException var8) {
            }

            var0.complete(false);
         }
      } else {
         var0.complete(false);
      }
   }

   public static synchronized CompletionStage<String> start(Instrumentation var0, String var1, String var2) {
      if (activation != null) {
         return !Objects.equals(selectedSha, var1) ? CompletableFuture.failedFuture(new IllegalStateException("COLD_STAGE_RELEASE")) : activation;
      } else {
         activation = new CompletableFuture();
         selectedSha = var1;

         try {
            if (!"26.1.2".equals(var2) || var1 == null || !var1.matches("[0-9a-f]{64}")) {
               throw new IllegalArgumentException();
            }

            ClassLoader var3 = ColdEntrypoint.class.getClassLoader();
            Class var4 = NativeMinecraftBindings.type(var3, "net.minecraft.class_310");
            Object var5 = NativeMinecraftBindings.method(var3, var4, "net.minecraft.class_310", "method_1551", "()Lnet/minecraft/class_310;").invoke(null);
            ColdEntrypoint.Owner var6 = new ColdEntrypoint.Owner(var4, var5);
            var6.requireThread();
            RuntimeGate.begin();
            Path var7 = Path.of(ColdEntrypoint.class.getProtectionDomain().getCodeSource().getLocation().toURI()).toRealPath();
            Thread var8 = new Thread(() -> prepare(var0, var3, var7, var1, var2, var6), "Bullet-Cold-Compiler");
            var8.setDaemon(true);
            var8.start();
         } catch (Throwable var9) {
            fail("BOOTSTRAP", var9);
         }

         return activation;
      }
   }

   private static void prepare(Instrumentation var0, ClassLoader var1, Path var2, String var3, String var4, ColdEntrypoint.Owner var5) {
      String var6 = "RELEASE";
      String var7 = null;
      PrivateCompiler var8 = null;

      try {
         if (!var0.isRedefineClassesSupported() || !var0.isRetransformClassesSupported() || !PrivateCompiler.hash(var2).equals(var3)) {
            throw new IllegalStateException();
         }

         var6 = "DEPENDENCIES";
         requireDependencies(var1);
         appendLibraries(var2, var3, var1);
         var6 = "COMPILER";
         var8 = PrivateCompiler.open(var2, var3, var1);
         ClassLoader var9 = Thread.currentThread().getContextClassLoader();
         Thread.currentThread().setContextClassLoader(var8);
         LinkedHashMap var11 = new LinkedHashMap();

         Class var10;
         Map var13;
         Map var14;
         try {
            var10 = Class.forName("com.bulletclient.inject.engine.EngineFacade", true, var8);
            Map var15 = (Map)invoke(var10, "discover", new Class[]{Path.class}, var2);
            var6 = "TARGETS";

            for (Entry var17 : var15.entrySet()) {
               try {
                  Class var18 = Class.forName(((String)var17.getKey()).replace('/', '.'), false, var1);
                  if (var18.getClassLoader() != var1 || !var0.isModifiableClass(var18)) {
                     throw new IllegalStateException();
                  }

                  var11.put((String)var17.getKey(), var18);
               } catch (ClassNotFoundException var51) {
                  if ((Boolean)var17.getValue()) {
                     throw var51;
                  }
               }
            }

            Map var12 = capture(var0, var1, var11);
            var6 = "HOOK_COMPILATION";
            var13 = (Map)invoke(var10, "compile", new Class[]{Path.class, Map.class, ClassLoader.class}, var2, var12, var1);
            var14 = (Map)invoke(var10, "fingerprints", new Class[]{Map.class}, var12);
         } finally {
            Thread.currentThread().setContextClassLoader(var9);
         }

         var6 = "PAYLOAD";
         var7 = "PAYLOAD_RELEASE_CHECK";
         if (!PrivateCompiler.hash(var2).equals(var3)) {
            throw new IllegalStateException();
         }

         var7 = "PAYLOAD_LOADED_CLASSES_CHECK";

         for (Class var61 : var0.getAllLoadedClasses()) {
            if (var61.getClassLoader() == var1
               && var61.getName().startsWith("com.bulletclient.")
               && !var61.getName().startsWith("com.bulletclient.client.inject.")) {
               throw new IllegalStateException();
            }
         }

         var7 = "PAYLOAD_PLAN_CHECK";
         Map var56 = (Map)var13.get("payloadClasses");
         if (!var56.containsKey("com/bulletclient/client/Client") || !var56.containsKey("com/bulletclient/client/config/ConfigManager")) {
            throw new IllegalStateException();
         }

         Map var58 = (Map)var13.get("namedClasses");
         var7 = "PAYLOAD_ADAPTER_ARCHIVE";
         Path var60 = writeGenerated(var58, var3);
         PayloadClasses var62 = new PayloadClasses(var1, var2, var56, var58, var60);
         var0.addTransformer(var62, false);
         var7 = "PAYLOAD_ADAPTER_LOAD";
         if (var60 != null) {
            addToGame(var1, var60);
         }

         for (String var20 : var58.keySet()) {
            Class var21 = Class.forName(var20.replace('/', '.'), false, var1);
            if (var21.getClassLoader() != var1 || !Path.of(var21.getProtectionDomain().getCodeSource().getLocation().toURI()).toRealPath().equals(var60)) {
               throw new IllegalStateException("Generated runtime class was shadowed.");
            }

            var21.getDeclaredMethods();
         }

         var7 = "PAYLOAD_HEALTH_CHECK";
         var62.requireHealthy();
         if (var5.execute(() -> apply(var0, var1, var2, var3, var4, var5, var10, var11, var13, var14, var62, var8))) {
            var8 = null;
         }
      } catch (Throwable var53) {
         try {
            if ("PAYLOAD".equals(var6)) {
               PayloadDiagnostics.emit(var7);
            }
         } catch (Throwable var49) {
         } finally {
            fail(var6, var53);
         }
      } finally {
         if (var8 != null) {
            try {
               var8.close();
            } catch (IOException var48) {
            }
         }
      }
   }

   private static void apply(
      Instrumentation var0,
      ClassLoader var1,
      Path var2,
      String var3,
      String var4,
      ColdEntrypoint.Owner var5,
      Class<?> var6,
      Map<String, Class<?>> var7,
      Map<String, Object> var8,
      Map<String, String> var9,
      PayloadClasses var10,
      PrivateCompiler var11
   ) {
      String var12 = "APPLY";

      try {
         var5.requireThread();
         Map var13 = capture(var0, var1, var7);
         Map var14 = (Map)invoke(var6, "fingerprints", new Class[]{Map.class}, var13);
         if (!var9.equals(var14) || !PrivateCompiler.hash(var2).equals(var3)) {
            throw new IllegalStateException("Inputs changed during compilation.");
         }

         var10.requireHealthy();
         var12 = "RESOURCES";
         Object var15 = NativeMinecraftBindings.method(var1, var5.type, "net.minecraft.class_310", "method_1520", "()Lnet/minecraft/class_3283;")
            .invoke(var5.game);
         RuntimeResources.prepare(var2, var1, var15);
         Method var16 = NativeMinecraftBindings.method(var1, var5.type, "net.minecraft.class_310", "method_1521", "()Ljava/util/concurrent/CompletableFuture;");
         if (!CompletionStage.class.isAssignableFrom(var16.getReturnType())) {
            throw new IllegalStateException("Unsupported reload completion contract.");
         }

         var12 = "APPLY";
         ColdAccess.install(var7, (Map<String, Map<String, Object>>)var8.get("plans"));
         ColdAccess.initialize();
         Map var17 = (Map)var8.get("targets");
         if (!var17.keySet().equals(var7.keySet())) {
            throw new IllegalStateException("Incomplete hook plan.");
         }

         ArrayList var18 = new ArrayList();

         for (Entry var20 : var7.entrySet()) {
            var18.add(new ClassDefinition((Class)var20.getValue(), (byte[])var17.get(var20.getKey())));
         }

         var0.redefineClasses((ClassDefinition[])var18.toArray(ClassDefinition[]::new));
         var12 = "RESOURCES";
         RuntimeGate.resources(true);
         if (!(var16.invoke(var5.game) instanceof CompletionStage var23)) {
            throw new IllegalStateException("Missing reload completion.");
         }

         var23.whenComplete((var7x, var8x) -> {
            if (var8x != null) {
               fail("RESOURCES", var8x);
               close(var11);
            } else {
               if (!var5.execute(() -> initialize(var1, var2, var3, var4, var5, var10, var11))) {
                  close(var11);
               }
            }
         });
      } catch (Throwable var21) {
         fail(var12, var21);
         close(var11);
      }
   }

   private static void initialize(ClassLoader var0, Path var1, String var2, String var3, ColdEntrypoint.Owner var4, PayloadClasses var5, PrivateCompiler var6) {
      try {
         var4.requireThread();
         if (!RuntimeResources.attached() || !PrivateCompiler.hash(var1).equals(var2)) {
            throw new IllegalStateException();
         }

         Class var7 = Class.forName("com.bulletclient.client.Client", false, var0);
         if (!Path.of(var7.getProtectionDomain().getCodeSource().getLocation().toURI()).toRealPath().equals(var1)) {
            throw new IllegalStateException();
         }

         Object var8 = var7.getConstructor().newInstance();
         var7.getMethod("onInitializeClient").invoke(var8);
         var5.requireHealthy();
         RuntimeGate.commit();
         var7.getMethod("requestMenuAfterInjection").invoke(null);
         activation.complete("CLIENT_READY|" + var3 + "|" + var2);
      } catch (Throwable var12) {
         fail("CLIENT_INIT", var12);
      } finally {
         close(var6);
      }
   }

   private static Map<String, byte[]> capture(Instrumentation var0, final ClassLoader var1, final Map<String, Class<?>> var2) throws Exception {
      final ConcurrentHashMap var3 = new ConcurrentHashMap();
      ClassFileTransformer var4 = new ClassFileTransformer() {
         public byte[] transform(ClassLoader var1x, String var2x, Class<?> var3x, ProtectionDomain var4x, byte[] var5) {
            if (var1x == var1 && var3x != null && var2.get(var2x) == var3x) {
               var3.put(var2x, (byte[])var5.clone());
            }

            return null;
         }
      };
      var0.addTransformer(var4, true);

      try {
         var0.retransformClasses((Class[])var2.values().toArray(Class[]::new));
      } finally {
         var0.removeTransformer(var4);
      }

      if (!var3.keySet().equals(var2.keySet())) {
         throw new IllegalStateException("COLD_STAGE_TARGETS");
      } else {
         LinkedHashMap var5 = new LinkedHashMap();

         for (String var7 : var2.keySet()) {
            var5.put(var7, (byte[])var3.get(var7));
         }

         return var5;
      }
   }

   private static void requireDependencies(ClassLoader var0) throws Exception {
      Class var1 = Class.forName("net.fabricmc.loader.api.FabricLoader", false, var0);
      Object var2 = var1.getMethod("getInstance").invoke(null);
      if (Boolean.TRUE.equals(var1.getMethod("isModLoaded", String.class).invoke(var2, "bc-mod"))) {
         throw new IllegalStateException("The running profile already registered Bullet as a mod.");
      } else {
         for (String var4 : List.of("fabric-lifecycle-events-v1", "fabric-rendering-v1", "fabric-message-api-v1")) {
            if (!Boolean.TRUE.equals(var1.getMethod("isModLoaded", String.class).invoke(var2, var4))) {
               throw new IllegalStateException("Fabric API is required in the running profile.");
            }
         }

         for (String var6 : List.of(
            "net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents",
            "net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry",
            "net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents"
         )) {
            Class.forName(var6, false, var0);
         }
      }
   }

   private static void appendLibraries(Path var0, String var1, ClassLoader var2) throws Exception {
      Path var3 = Path.of(System.getProperty("user.home"), ".rankmc-loader", "library-cache", var1);
      JarFile var4 = new JarFile(var0.toFile());

      try {
         Enumeration var5 = var4.entries();

         while (var5.hasMoreElements()) {
            String var6 = ((JarEntry)var5.nextElement()).getName();
            if (var6.startsWith("META-INF/jars/") && var6.endsWith(".jar")) {
               String var7 = var6.substring("META-INF/jars/".length());
               if (!var7.matches("[A-Za-z0-9._+-]+\\.jar")) {
                  throw new IOException("Invalid nested dependency path.");
               }

               Files.createDirectories(var3);
               Path var8 = Files.createTempFile(var3, "nested-", ".tmp");

               try {
                  InputStream var9 = PrivateCompiler.entry(var4, var6, 33554432L);

                  try {
                     Files.copy(var9, var8, new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
                  } catch (Throwable var20) {
                     if (var9 != null) {
                        try {
                           var9.close();
                        } catch (Throwable var19) {
                           var20.addSuppressed(var19);
                        }
                     }

                     throw var20;
                  }

                  if (var9 != null) {
                     var9.close();
                  }

                  String var23 = PrivateCompiler.hash(var8);
                  Path var10 = var3.resolve(var23 + ".jar");
                  if (!Files.isRegularFile(var10, new LinkOption[0]) || !PrivateCompiler.hash(var10).equals(var23)) {
                     Files.move(var8, var10, StandardCopyOption.REPLACE_EXISTING);
                  }

                  addToGame(var2, var10);
               } finally {
                  Files.deleteIfExists(var8);
               }
            }
         }
      } catch (Throwable var22) {
         try {
            var4.close();
         } catch (Throwable var18) {
            var22.addSuppressed(var18);
         }

         throw var22;
      }

      var4.close();
   }

   private static Path writeGenerated(Map<String, byte[]> var0, String var1) throws Exception {
      if (var0.isEmpty()) {
         return null;
      } else {
         Path var2 = Path.of(System.getProperty("user.home"), ".rankmc-loader", "adapter-cache", var1);
         Files.createDirectories(var2);
         Path var3 = Files.createTempFile(var2, "adapters-", ".jar");

         Path var17;
         try {
            JarOutputStream var4 = new JarOutputStream(Files.newOutputStream(var3));

            try {
               for (Entry var6 : var0.entrySet()) {
                  if (!((String)var6.getKey()).matches("com/bulletclient/client/inject/generated/[A-Za-z0-9_$]+")) {
                     throw new IOException("Invalid generated adapter name.");
                  }

                  JarEntry var7 = new JarEntry((String)var6.getKey() + ".class");
                  var7.setTime(0L);
                  var4.putNextEntry(var7);
                  var4.write((byte[])var6.getValue());
                  var4.closeEntry();
               }
            } catch (Throwable var13) {
               try {
                  var4.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }

               throw var13;
            }

            var4.close();
            String var15 = PrivateCompiler.hash(var3);
            Path var16 = var2.resolve(var15 + ".jar");
            if (!Files.isRegularFile(var16, new LinkOption[0]) || !PrivateCompiler.hash(var16).equals(var15)) {
               Files.move(var3, var16, StandardCopyOption.REPLACE_EXISTING);
            }

            var17 = var16.toRealPath();
         } finally {
            Files.deleteIfExists(var3);
         }

         return var17;
      }
   }

   private static void addToGame(ClassLoader var0, Path var1) throws Exception {
      Class var2 = Class.forName("net.fabricmc.loader.impl.launch.FabricLauncherBase", false, var0);
      Object var3 = var2.getMethod("getLauncher").invoke(null);
      Class var4 = Class.forName("net.fabricmc.loader.impl.launch.FabricLauncher", false, var0);
      if (var4.getMethod("getTargetClassLoader").invoke(var3) != var0) {
         throw new IllegalStateException("Unexpected game classloader.");
      } else {
         var4.getMethod("addToClassPath", Path.class, String[].class).invoke(var3, var1, new String[0]);
      }
   }

   private static Object invoke(Class<?> var0, String var1, Class<?>[] var2, Object... var3) throws Exception {
      try {
         return var0.getMethod(var1, var2).invoke(null, var3);
      } catch (InvocationTargetException var7) {
         Throwable var5 = var7.getCause();
         if (var5 instanceof Exception var8) {
            throw var8;
         } else if (var5 instanceof Error var6) {
            throw var6;
         } else {
            throw var7;
         }
      }
   }

   private static void close(PrivateCompiler var0) {
      try {
         var0.close();
      } catch (IOException var2) {
      }
   }

   private static void fail(String var0, Throwable var1) {
      RuntimeGate.fail();
      activation.completeExceptionally(new IllegalStateException("COLD_STAGE_" + var0, var1));
   }

   private record Owner(Class<?> type, Object game) {
      void requireThread() throws Exception {
         if (!Boolean.TRUE
            .equals(
               NativeMinecraftBindings.method(ColdEntrypoint.class.getClassLoader(), this.type, "net.minecraft.class_1255", "method_18854", "()Z")
                  .invoke(this.game)
            )) {
            throw new IllegalStateException("The game owner thread is required.");
         }
      }

      boolean execute(Runnable var1) {
         try {
            NativeMinecraftBindings.method(
                  ColdEntrypoint.class.getClassLoader(), this.type, "net.minecraft.class_1255", "execute", "(Ljava/lang/Runnable;)V", Runnable.class
               )
               .invoke(this.game, var1);
            return true;
         } catch (Throwable var3) {
            ColdEntrypoint.fail("OWNER_THREAD", var3);
            return false;
         }
      }
   }
}
