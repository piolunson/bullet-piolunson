package com.bulletclient.client.compat.anubis.event;

import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bvvjsfohvxmiundfxqx {
   public static final bvvjsfohvxmiundfxqx bqxsflxqfxassmhtdkz = new bvvjsfohvxmiundfxqx();
   private final Map<Object, List<bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr<?>>> bxanmmhnpahbrczmxmt = new IdentityHashMap();
   private final ArrayBlockingQueue<Runnable> bppcmjrmxvophcgjrur = new ArrayBlockingQueue(4096);
   private volatile long bghnyqmsipbfbcztnyh;
   private static final MethodType baujssbvnzajnkdgfwt = MethodType.methodType(bhchzcpptyvoksmewkr.class, Object.class);
   private static final ClassValue<List<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv>> bdibcdiylgblhqvgqrd = new ClassValue<List<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv>>() {
      protected List<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv> bfxqezogxjgsojjjzvw(Class<?> var1) {
         return bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var1);
      }
   };
   private static final ClassValue<bvgzgwrclrwtmyyzdmz<?>> bibtpzeosqcslbgzcnv = new ClassValue<bvgzgwrclrwtmyyzdmz<?>>() {
      protected bvgzgwrclrwtmyyzdmz<?> bvvjsfohvxmiundfxqx(Class<?> var1) {
         try {
            Field var2 = var1.getField("TYPE");
            if (!bvgzgwrclrwtmyyzdmz.class.isAssignableFrom(var2.getType())) {
               throw new IllegalArgumentException(var1.getName() + ".TYPE must be an EventType instance.");
            } else {
               return (bvgzgwrclrwtmyyzdmz<?>)var2.get(null);
            }
         } catch (NoSuchFieldException var3) {
            throw new IllegalArgumentException("Event class " + var1.getName() + " must declare 'public static final EventType<...> TYPE'.", var3);
         } catch (IllegalAccessException var4) {
            throw new IllegalArgumentException("Cannot access " + var1.getName() + ".TYPE", var4);
         }
      }
   };

   public void brdmrfeixepxqautxdi() {
      int var1 = this.bppcmjrmxvophcgjrur.size();

      for (int var2 = 0; var2 < var1; var2++) {
         Runnable var3 = (Runnable)this.bppcmjrmxvophcgjrur.poll();
         if (var3 == null) {
            break;
         }

         if (var3 instanceof com.bulletclient.client.compat.anubis.event.impl.bqvfnbleutdmpguxhqn var4) {
            var4.bmmkgxmjvlxlvmqsszn();
         }
      }
   }

   public boolean benumylyzzmtucdkghr(Runnable var1) {
      return this.bppcmjrmxvophcgjrur.offer((Runnable)Objects.requireNonNull(var1));
   }

   public int bqvdvpmbaqjnapcphxm() {
      return this.bkctflqpmnptkckehdv(512, 2000000L);
   }

   public int bkctflqpmnptkckehdv(int var1, long var2) {
      if (var1 > 0 && var2 > 0L) {
         long var5 = System.nanoTime();
         int var7 = 0;

         Runnable var4;
         while (var7 < var1 && System.nanoTime() - var5 < var2 && (var4 = (Runnable)this.bppcmjrmxvophcgjrur.poll()) != null) {
            var7++;

            try {
               var4.run();
            } catch (RuntimeException var11) {
               long var9;
               if ((var9 = ++this.bghnyqmsipbfbcztnyh) <= 4L || var9 % 256L == 0L) {
                  bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("[Bullet/Donut] Async task failed (#" + var9 + "): " + var11);
               }
            }
         }

         return var7;
      } else {
         throw new IllegalArgumentException("Drain limits must be positive");
      }
   }

   public <E extends bfxqezogxjgsojjjzvw> void bkctflqpmnptkckehdv(btewvctgzwuxdhjclwb<E> var1) {
      var1.unregister();
   }

   public void bmxhdmsyyewusypwexs() {
      btktsyzjpevueiiqpxe.bobwzwehhhdsnmvhjhg();
   }

   public int bhchzcpptyvoksmewkr(Object var1) {
      List var2 = (List)bdibcdiylgblhqvgqrd.get(var1.getClass());
      if (var2.isEmpty()) {
         return 0;
      } else {
         synchronized (this) {
            return this.bkctflqpmnptkckehdv(var1, var2);
         }
      }
   }

   private int bkctflqpmnptkckehdv(Object var1, List<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv> var2) {
      if (this.bxanmmhnpahbrczmxmt.containsKey(var1)) {
         throw new IllegalStateException("Subscriber already registered: " + var1.getClass().getName());
      } else {
         List var3 = benumylyzzmtucdkghr(var1, var2);

         try {
            for (bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var11 : var3) {
               var11.register();
            }
         } catch (RuntimeException | Error var9) {
            Error var4 = var9;

            for (bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var6 : var3) {
               try {
                  var6.unregister();
               } catch (RuntimeException | Error var8) {
                  if (var4 != var8) {
                     var4.addSuppressed(var8);
                  }
               }
            }

            throw var4;
         }

         this.bxanmmhnpahbrczmxmt.put(var1, var3);
         return var3.size();
      }
   }

   public synchronized void btktsyzjpevueiiqpxe(Object var1) {
      List var2 = (List)this.bxanmmhnpahbrczmxmt.remove(var1);
      if (var2 != null) {
         for (bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr var4 : var2) {
            var4.unregister();
         }
      }
   }

   private static List<bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr<?>> benumylyzzmtucdkghr(Object var0, List<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv> var1) {
      ArrayList var2 = new ArrayList(var1.size());

      for (bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv var4 : var1) {
         bhchzcpptyvoksmewkr var5 = var4.staticListener();
         if (var5 == null) {
            try {
               var5 = bkctflqpmnptkckehdv((bhchzcpptyvoksmewkr<?>)var4.listenerFactory().invokeWithArguments(var0));
            } catch (Throwable var7) {
               throw new RuntimeException("Failed to bind listener for " + var0.getClass().getName(), var7);
            }
         }

         btewvctgzwuxdhjclwb var6 = new btewvctgzwuxdhjclwb<>(var4.type(), var4.stage(), var4.priority(), var0, var5::invoke);
         var2.add(new bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr<>(var4.type(), var6));
      }

      return var2;
   }

   private static bhchzcpptyvoksmewkr<bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(bhchzcpptyvoksmewkr<?> var0) {
      return var0;
   }

   private static List<bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(Class<?> var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();

      for (Class var4 = var0; var4 != null; var4 = var4.getSuperclass()) {
         for (Method var8 : var4.getDeclaredMethods()) {
            if (!var8.isBridge() && !var8.isSynthetic()) {
               String var9 = var8.getName() + Arrays.toString(var8.getParameterTypes());
               if ((Modifier.isPrivate(var8.getModifiers()) || var3.add(var9)) && bkctflqpmnptkckehdv(var8)) {
                  var2.add(var8);
               }
            }
         }
      }

      for (Method var14 : var2) {
         bjbuqboszjjecjhwvtr var15 = bjbuqboszjjecjhwvtr.PRE;
         bqvfnbleutdmpguxhqn var16 = bqvfnbleutdmpguxhqn.NORMAL;
         boolean var17 = false;
         bsxubcxqdnuuobulofm var18 = (bsxubcxqdnuuobulofm)var14.getAnnotation(bsxubcxqdnuuobulofm.class);
         if (var18 != null) {
            var15 = var18.stage();
            var16 = var18.priority();
            var17 = true;
         } else {
            bgwhwihbukxgcmfkmlw var10 = (bgwhwihbukxgcmfkmlw)var14.getAnnotation(bgwhwihbukxgcmfkmlw.class);
            if (var10 != null) {
               var15 = bjbuqboszjjecjhwvtr.PRE;
               var16 = bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var10.priority());
               var17 = true;
            }
         }

         if (var17) {
            Class[] var19 = var14.getParameterTypes();
            if (var19.length != 1 || !bfxqezogxjgsojjjzvw.class.isAssignableFrom(var19[0]) || var14.getReturnType() != void.class) {
               throw new IllegalArgumentException("Event handler must return void and accept one Event: " + var14);
            }

            Class var11 = var19[0];
            bvgzgwrclrwtmyyzdmz var12 = benumylyzzmtucdkghr(var11);
            if (Modifier.isStatic(var14.getModifiers())) {
               var1.add(new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(var12, var15, var16, null, bssjifcbliuubueddkh.benumylyzzmtucdkghr(var14)));
            } else {
               var1.add(
                  new bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
                     var12, var15, var16, bssjifcbliuubueddkh.bfxqezogxjgsojjjzvw(var14).asType(baujssbvnzajnkdgfwt), null
                  )
               );
            }
         }
      }

      return var1.isEmpty() ? List.of() : List.copyOf(var1);
   }

   private static boolean bkctflqpmnptkckehdv(Method var0) {
      return var0.isAnnotationPresent(bsxubcxqdnuuobulofm.class) || var0.isAnnotationPresent(bgwhwihbukxgcmfkmlw.class);
   }

   static <E extends bfxqezogxjgsojjjzvw> bvgzgwrclrwtmyyzdmz<E> benumylyzzmtucdkghr(Class<E> var0) {
      return (bvgzgwrclrwtmyyzdmz<E>)bibtpzeosqcslbgzcnv.get(var0);
   }

   @Environment(EnvType.CLIENT)
   private record benumylyzzmtucdkghr<E extends bfxqezogxjgsojjjzvw>(bvgzgwrclrwtmyyzdmz<E> type, btewvctgzwuxdhjclwb<E> handle) {
      void register() {
         this.type.benumylyzzmtucdkghr(this.handle);
      }

      void unregister() {
         this.type.bfxqezogxjgsojjjzvw(this.handle);
      }
   }

   @Environment(EnvType.CLIENT)
   private record bkctflqpmnptkckehdv(
      bvgzgwrclrwtmyyzdmz<bfxqezogxjgsojjjzvw> type,
      bjbuqboszjjecjhwvtr stage,
      bqvfnbleutdmpguxhqn priority,
      MethodHandle listenerFactory,
      bhchzcpptyvoksmewkr<bfxqezogxjgsojjjzvw> staticListener
   ) {
   }
}
